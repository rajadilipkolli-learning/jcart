/**
 *
 */
package com.sivalabs.jcart.admin.security;

/**
 * @author Siva
 *
 */
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@Configuration
@EnableMethodSecurity(prePostEnabled = false, securedEnabled = true, proxyTargetClass = true)
public class WebSecurityConfig {

	private final UserDetailsService customUserDetailsService;
	private final PasswordEncoder passwordEncoder;

	public WebSecurityConfig(UserDetailsService customUserDetailsService, PasswordEncoder passwordEncoder) {
		this.customUserDetailsService = customUserDetailsService;
		this.passwordEncoder = passwordEncoder;
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(customUserDetailsService);
		authenticationProvider.setPasswordEncoder(passwordEncoder);

		return http
				.authenticationProvider(authenticationProvider)
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(requests -> requests
						.requestMatchers("/resources/**", "/webjars/**", "/assets/**").permitAll()
						.requestMatchers("/", "/forgotPwd", "/resetPwd").permitAll()
						.anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/home")
						.failureUrl("/login?error").permitAll())
				.logout(logout -> logout
						.logoutRequestMatcher(PathPatternRequestMatcher.withDefaults().matcher("/logout"))
						.permitAll())
				.exceptionHandling(exceptions -> exceptions.accessDeniedPage("/403"))
				.build();
	}
}
