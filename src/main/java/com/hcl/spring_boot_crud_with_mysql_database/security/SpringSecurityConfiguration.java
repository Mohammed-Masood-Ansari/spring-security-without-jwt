package com.hcl.spring_boot_crud_with_mysql_database.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfiguration {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpRequest) {

		httpRequest.csrf(c -> c.disable())
				.authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.POST).permitAll()
						.requestMatchers("/product/**").hasAnyRole("ADMIN", "USER")
						.requestMatchers("/users/**").hasRole("USER")
						.anyRequest().authenticated())
						
				.httpBasic(Customizer.withDefaults());

		return httpRequest.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(
			AuthenticationConfiguration authenticationConfiguration)throws Exception {
		
		return authenticationConfiguration.getAuthenticationManager();
		
	}
}
