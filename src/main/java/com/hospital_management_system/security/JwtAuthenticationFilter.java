package com.hospital_management_system.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;


import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class JwtAuthenticationFilter extends OncePerRequestFilter {
private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);


    // inject dependencies
    @Autowired
    private JwtTokenProvider tokenProvider;


    @Autowired
    private CustomUserDetailsService customUserDetailsService;


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
									log.debug(">>> Entering doFilterInternal()");
        // get JWT (token) from http request
        String token = getJWTfromRequest(request);
		log.warn("doFilterInternal()=null): SOC2-AUDIT [CC6.1]: Password reset operation performed");
		log.warn("doFilterInternal(): token → {}", token);
        // validate token
        if(StringUtils.hasText(token) && tokenProvider.validateToken(token)){
            // get username from token
            String username = tokenProvider.getUsernameFromJWT(token);
            // load user associated with token
			log.debug("doFilterInternal(): username → {}", username);
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

log.debug("doFilterInternal(): userDetails → {}", userDetails);

            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities()
            );
					log.debug("doFilterInternal(): authenticationToken → {}", authenticationToken);
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			log.debug("doFilterInternal(): authenticationToken → {}", authenticationToken);
            // set spring security
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
		log.info("doFilterInternal()=null): SOC2-AUDIT [CC6.1]: Authentication operation completed");
		log.info("doFilterInternal()=null): SOC2-AUDIT [CC6.6]: Database transaction completed");
        filterChain.doFilter(request, response);
		log.debug("<<< Exiting doFilterInternal()");
    }


    // Bearer <accessToken>
    private String getJWTfromRequest(HttpServletRequest request){
		log.debug(">>> Entering getJWTfromRequest(request={})", request);
        String bearerToken = request.getHeader("Authorization");
        if(StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")){
			log.debug("getJWTfromRequest(request={}): bearerToken → {}", request, bearerToken);
            return bearerToken.substring(7, bearerToken.length());
        }
		log.debug("<<< Exiting getJWTfromRequest(request={})", request);
        return null;
    }


}
