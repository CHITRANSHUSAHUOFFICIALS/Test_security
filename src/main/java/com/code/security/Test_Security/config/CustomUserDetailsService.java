package com.code.security.Test_Security.config;

import com.code.security.Test_Security.entity.User;
import com.code.security.Test_Security.entity.UserPrinciple;
import com.code.security.Test_Security.repo.UserRepo;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUserName(username);

        if (user == null) {
            log.warn("User not found with username: {}", username);
            throw new UsernameNotFoundException("User Not Found for Username ->" + username);
        }
        return new UserPrinciple(user);
    }

}
