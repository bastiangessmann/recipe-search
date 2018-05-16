package de.schulprojekt.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

/**
 * Root configuration class of the Application
 *
 * @author Bastian Gessmann
 */
@Configuration
@ComponentScan(basePackages = {"de.schulprojekt"})
@PropertySource({"classpath:db.properties"})
public class RootConfig {

    /**
     * Configures a Bean that accesses resource bundles
     *
     * @return a Bean that accesses resource bundles
     */
    @Bean
    public ReloadableResourceBundleMessageSource messageSource() {
        final ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setFallbackToSystemLocale(false);
        messageSource.setUseCodeAsDefaultMessage(true);
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setBasenames("/WEB-INF/messages/messages", "/WEB-INF/messages/errors");
        return messageSource;
    }

    /**
     * Configures the {@code DriverManagerDataSource}
     *
     * @param driver   specifies the driver class
     * @param url      database url
     * @param username database username
     * @param password database password
     * @return a configured dataSource bean
     */
    @Bean
    public DriverManagerDataSource dataSource(
            @Value("${db.driver}") String driver,
            @Value("${db.url}") String url,
            @Value("${db.username}") String username,
            @Value("${db.password}") String password) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource(url, username, password);
        dataSource.setDriverClassName(driver);
        return dataSource;
    }

}