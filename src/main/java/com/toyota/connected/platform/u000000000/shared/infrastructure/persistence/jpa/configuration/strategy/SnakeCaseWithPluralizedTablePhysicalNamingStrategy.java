package com.toyota.connected.platform.u000000000.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

/**
 * Hibernate physical naming strategy that applies snake_case columns and plural table names.
 *
 * @author Sebastian
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {

    /**
     * Converts catalog names.
     *
     * @param name catalog identifier
     * @param jdbcEnvironment JDBC environment
     * @return converted catalog identifier
     */
    @Override
    public Identifier toPhysicalCatalogName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    /**
     * Converts schema names.
     *
     * @param name schema identifier
     * @param jdbcEnvironment JDBC environment
     * @return converted schema identifier
     */
    @Override
    public Identifier toPhysicalSchemaName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    /**
     * Converts table names to plural snake_case.
     *
     * @param name table identifier
     * @param jdbcEnvironment JDBC environment
     * @return converted table identifier
     */
    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(toPlural(name));
    }

    /**
     * Converts sequence names.
     *
     * @param name sequence identifier
     * @param jdbcEnvironment JDBC environment
     * @return converted sequence identifier
     */
    @Override
    public Identifier toPhysicalSequenceName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    /**
     * Converts column names to snake_case.
     *
     * @param name column identifier
     * @param jdbcEnvironment JDBC environment
     * @return converted column identifier
     */
    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(name);
    }

    private Identifier toSnakeCase(Identifier identifier) {
        if (identifier == null) return null;
        var snakeCaseName = identifier.getText()
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toLowerCase();
        return Identifier.toIdentifier(snakeCaseName, identifier.isQuoted());
    }

    private Identifier toPlural(Identifier identifier) {
        if (identifier == null) return null;
        return Identifier.toIdentifier(pluralize(identifier.getText()), identifier.isQuoted());
    }
}
