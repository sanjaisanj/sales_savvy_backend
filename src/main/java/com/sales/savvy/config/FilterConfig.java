package com.sales.savvy.config;


import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sales.savvy.filter.AuthenticationFilter;
import com.sales.savvy.repository.UserRepository;
import com.sales.savvy.service.AuthService;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<AuthenticationFilter> authenticationFilter(
            AuthService authService, UserRepository userRepository) {

        FilterRegistrationBean<AuthenticationFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new AuthenticationFilter(authService, userRepository));
        registrationBean.addUrlPatterns("/api/*", "/admin/*");
        registrationBean.setOrder(1);
        return registrationBean;
    }
}
