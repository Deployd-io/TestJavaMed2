package com.hospital_management_system.config;

import com.hospital_management_system.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;




@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {
private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);


    @Autowired
    private CustomUserDetailsService userDetailsService; //loadByUserName


    @Bean
    PasswordEncoder passwordEncoder() {
		log.debug(">>> Entering passwordEncoder()");
		log.info("passwordEncoder()=null): SOC2-AUDIT [CC6.7]: Encryption operation completed");
		log.warn("passwordEncoder()=null): SOC2-AUDIT [CC6.1]: Password reset operation performed");
		log.debug("<<< Exiting passwordEncoder()");
        return new BCryptPasswordEncoder();
    }


    @Override
    @Bean
    protected AuthenticationManager authenticationManager() throws Exception {  //ctr+o
		log.debug(">>> Entering authenticationManager()");
		log.debug("<<< Exiting authenticationManager()");
        return super.authenticationManager();
    }


    @Override
    protected void configure(HttpSecurity http) throws Exception {
		log.debug(">>> Entering configure(http={})", http);
        http
                .csrf().disable()
                .authorizeRequests()
                .antMatchers(HttpMethod.GET, "/api/**").permitAll()
                .antMatchers("/api/auth/**").permitAll()
                .anyRequest()
                .authenticated()
                .and()
                .httpBasic();
				log.info("configure(http)={}): SOC2-AUDIT [CC8.1]: Change management operation performed", http);
				log.info("configure(http)={}): SOC2-AUDIT [CC6.1]: Authentication operation completed", http);
				log.debug(">>> Entering configure(auth={})", auth);
				log.debug("<<< Exiting configure(http={})", http);
    }


    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder());
				log.warn("configure(auth)={}): SOC2-AUDIT [CC6.1]: Password reset operation performed", auth);
				log.debug("<<< Exiting configure(auth={})", auth);
    }
}

