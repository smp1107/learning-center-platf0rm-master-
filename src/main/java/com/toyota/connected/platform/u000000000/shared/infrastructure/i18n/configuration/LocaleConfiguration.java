package com.toyota.connected.platform.u000000000.shared.infrastructure.i18n.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

/**
 * Configures locale resolution through the Accept-Language request header.
 *
 * @author Sebastian
 */
@Configuration
public class LocaleConfiguration {

    /**
     * Creates the locale resolver for English and Spanish responses.
     *
     * @return locale resolver configured for accepted languages
     */
    @Bean
    public LocaleResolver localeResolver() {
        var resolver = new AcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        resolver.setSupportedLocales(List.of(Locale.ENGLISH, Locale.US, Locale.forLanguageTag("es"), Locale.forLanguageTag("es-PE")));
        return resolver;
    }
}
