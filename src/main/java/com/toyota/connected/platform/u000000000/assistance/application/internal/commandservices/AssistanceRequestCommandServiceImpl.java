package com.toyota.connected.platform.u000000000.assistance.application.internal.commandservices;

import com.toyota.connected.platform.u000000000.assistance.application.commands.CreateAssistanceRequestCommand;
import com.toyota.connected.platform.u000000000.assistance.application.commandservices.AssistanceRequestCommandService;
import com.toyota.connected.platform.u000000000.assistance.application.internal.outboundservices.acl.ExternalSubscriptionService;
import com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates.AssistanceRequest;
import com.toyota.connected.platform.u000000000.assistance.domain.model.events.AssistanceRequestCreatedEvent;
import com.toyota.connected.platform.u000000000.assistance.domain.repositories.AssistanceRequestRepository;
import com.toyota.connected.platform.u000000000.shared.domain.exceptions.ApplicationException;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.valueobjects.SubscriptionStatus;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default implementation of assistance request command operations.
 *
 * @author Sebastian
 */
@Service
public class AssistanceRequestCommandServiceImpl implements AssistanceRequestCommandService {
    private final AssistanceRequestRepository assistanceRequestRepository;
    private final ExternalSubscriptionService externalSubscriptionService;
    private final ApplicationEventPublisher applicationEventPublisher;

    /**
     * Creates the command service.
     *
     * @param assistanceRequestRepository assistance request repository
     * @param externalSubscriptionService subscription ACL service
     * @param applicationEventPublisher Spring event publisher
     */
    public AssistanceRequestCommandServiceImpl(
            AssistanceRequestRepository assistanceRequestRepository,
            ExternalSubscriptionService externalSubscriptionService,
            ApplicationEventPublisher applicationEventPublisher
    ) {
        this.assistanceRequestRepository = assistanceRequestRepository;
        this.externalSubscriptionService = externalSubscriptionService;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    /**
     * Creates an assistance request after validating subscription status and eligibility.
     *
     * @param command creation command
     * @return created assistance request
     */
    @Override
    @Transactional
    public AssistanceRequest handle(CreateAssistanceRequestCommand command) {
        var subscriptionStatus = externalSubscriptionService.fetchSubscriptionStatusById(command.subscriptionId());
        if (subscriptionStatus == SubscriptionStatus.EXPIRED) {
            throw new ApplicationException("SUBSCRIPTION_EXPIRED", "Subscription is expired.", command.subscriptionId());
        }
        if (!externalSubscriptionService.isEligibleForAssistance(command.subscriptionId())) {
            throw new ApplicationException("SUBSCRIPTION_NOT_ELIGIBLE", "Subscription has an assistance request in progress.", command.subscriptionId());
        }
        var assistanceRequest = new AssistanceRequest(
                null,
                command.subscriptionId(),
                command.issueDescription(),
                command.assistanceStatus(),
                command.requestedAt()
        );
        var savedAssistanceRequest = assistanceRequestRepository.save(assistanceRequest);
        applicationEventPublisher.publishEvent(new AssistanceRequestCreatedEvent(
                savedAssistanceRequest.getSubscriptionId(),
                savedAssistanceRequest.getId(),
                savedAssistanceRequest.getRequestedAt()
        ));
        return savedAssistanceRequest;
    }
}
