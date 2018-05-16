package de.schulprojekt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.Locale;

/**
 * Spring MVC Configuration
 *
 * @author Bastian Gessmann
 */
@EnableWebMvc
@ComponentScan(basePackages = {"de.schulprojekt"})
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * Adds resource handlers to serve static content
     *
     * @param registry the given {@link ResourceHandlerRegistry}
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/res/**", "/webjars/**")
                .addResourceLocations("/res/css", "/res/js", "/res/img", "/res/gif", "/webjars/");
    }

    /**
     * Adds a {@link LocaleChangeInterceptor} to the {@link InterceptorRegistry}
     *
     * @param registry the given {@link InterceptorRegistry}
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        LocaleChangeInterceptor localeChangeInterceptor = new LocaleChangeInterceptor();
        localeChangeInterceptor.setParamName("lang");
        registry.addInterceptor(localeChangeInterceptor);
    }

    /**
     * Configures a {@link LocaleResolver}
     *
     * @return a configured localeResolver
     * @see SessionLocaleResolver
     */
    @Bean
    public LocaleResolver localeResolver() {
        LocaleResolver localeResolver = new SessionLocaleResolver();
        ((SessionLocaleResolver) localeResolver).setDefaultLocale(Locale.GERMAN);
        return localeResolver;
    }
}