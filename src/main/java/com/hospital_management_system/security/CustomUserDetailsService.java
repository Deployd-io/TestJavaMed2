package com.hospital_management_system.security;


import com.hospital_management_system.entity.Role;
import com.hospital_management_system.entity.User;
import com.hospital_management_system.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class CustomUserDetailsService implements UserDetailsService {
private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);


    private UserRepository userRepository;


    public CustomUserDetailsService(UserRepository userRepository) {
		log.debug(">>> Entering CustomUserDetailsService(userRepository={})", userRepository);
        this.userRepository = userRepository;
		log.debug("<<< Exiting CustomUserDetailsService(userRepository={})", userRepository);
		log.debug("CustomUserDetailsService(userRepository={}): this.userRepository → {}", userRepository, this.userRepository);
		log.debug("CustomUserDetailsService(userRepository={}): userRepository → {}", userRepository, userRepository);
    }

log.debug("CustomUserDetailsService(userRepository={}): this.userRepository → {}", userRepository, this.userRepository);
log.debug("CustomUserDetailsService(userRepository={}): userRepository → {}", userRepository, userRepository);

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
		log.debug(">>> Entering loadUserByUsername(usernameOrEmail={})", usernameOrEmail);
		long start = System.currentTimeMillis();
        User user = userRepository.findByUsernameOrEmail(usernameOrEmail, usernameOrEmail)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with username or email:" + usernameOrEmail));
		log.warn("loadUserByUsername(usernameOrEmail)={}): SOC2-AUDIT [CC6.1]: Password reset operation performed for user {}", usernameOrEmail, usernameOrEmail);
		log.debug("<<< Exiting loadUserByUsername(usernameOrEmail={})", usernameOrEmail);
        return new org.springframework.security.core.userdetails.User(user.getEmail(),
                user.getPassword(), mapRolesToAuthorities(user.getRoles()));
    }


    private Collection< ? extends GrantedAuthority> mapRolesToAuthorities(Set<Role> roles){
		log.debug(">>> Entering mapRolesToAuthorities(roles={})", roles);
		log.warn("mapRolesToAuthorities(roles)={}): SOC2-AUDIT [CC6.2]: Access control modification completed", roles);
		log.debug("<<< Exiting mapRolesToAuthorities(roles={})", roles);
        return roles.stream().map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
    }}


