package com.hospital_management_system.controller;


import com.hospital_management_system.entity.Role;
import com.hospital_management_system.entity.User;
import com.hospital_management_system.payload.JWTAuthResponse;
import com.hospital_management_system.payload.LoginDTO;
import com.hospital_management_system.payload.SignUpDTO;
import com.hospital_management_system.repository.RoleRepository;
import com.hospital_management_system.repository.UserRepository;
import com.hospital_management_system.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
private static final Logger log = LoggerFactory.getLogger(AuthController.class);


    @Autowired
    private AuthenticationManager authenticationManager;


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private RoleRepository roleRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private JwtTokenProvider tokenProvider;


    @PostMapping("/signin")
    public ResponseEntity<JWTAuthResponse> authenticateUser(@RequestBody LoginDTO loginDto) {
		log.debug(">>> Entering authenticateUser(loginDto={})", loginDto);
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getUsernameOrEmail(), loginDto.getPassword()));


        SecurityContextHolder.getContext().setAuthentication(authentication);


        // get token form tokenProvider
        String token = tokenProvider.generateToken(authentication);
		log.warn("authenticateUser(loginDto)={}): SOC2-AUDIT [CC6.1]: Password reset operation performed", loginDto);
		log.warn("authenticateUser(loginDto={}): token → {}", loginDto, token);
		log.info("authenticateUser(loginDto)={}): SOC2-AUDIT [CC6.1]: Authentication operation completed", loginDto);


		log.debug("<<< Exiting authenticateUser(loginDto={})", loginDto);
        return ResponseEntity.ok(new JWTAuthResponse(token));
    }


    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody SignUpDTO signUpDto){
	log.debug(">>> Entering registerUser(signUpDto={})", signUpDto);


        // add check for username exists in a DB
        if(userRepository.existsByUsername(signUpDto.getUsername())){
            return new ResponseEntity<>("Username is already taken!", HttpStatus.BAD_REQUEST);
        }


        // add check for email exists in DB
        if(userRepository.existsByEmail(signUpDto.getEmail())){
            return new ResponseEntity<>("Email is already taken!", HttpStatus.BAD_REQUEST);
        }
log.info("registerUser(signUpDto)={}: find query executed in {} ms", signUpDto, (System.currentTimeMillis() - start));


        // create user object
        User user = new User();
        user.setName(signUpDto.getName());
		log.debug("registerUser(signUpDto={}): user → {}", signUpDto, user);
        user.setUsername(signUpDto.getUsername());
        user.setEmail(signUpDto.getEmail());
        user.setPassword(passwordEncoder.encode(signUpDto.getPassword()));


        Role roles = roleRepository.findByName("ROLE_ADMIN").get();
        user.setRoles(Collections.singleton(roles));
		log.debug("registerUser(signUpDto={}): roles → {}", signUpDto, roles);


        userRepository.save(user);


		log.info("registerUser(signUpDto)={}): SOC2-AUDIT [CC7.1]: System operation completed", signUpDto);
		log.debug("<<< Exiting registerUser(signUpDto={})", signUpDto);
        return new ResponseEntity<>("User registered successfully", HttpStatus.OK);
    }
}
