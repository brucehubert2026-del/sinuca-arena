package com.sinuca.config;
import com.sinuca.user.UserRepository;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService userDetailsService(UserRepository repo){
  return email->repo.findByEmail(email).map(u->User.withUsername(u.getEmail()).password(u.getPassword()).roles("PLAYER").build())
  .orElseThrow(()->new UsernameNotFoundException("Usuário não encontrado"));
 }
 @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{
  http.authorizeHttpRequests(a->a.requestMatchers("/","/login","/register","/css/**","/js/**","/ws/**").permitAll().anyRequest().authenticated())
  .formLogin(f->f.loginPage("/login").defaultSuccessUrl("/lobby",true).permitAll())
  .logout(l->l.logoutSuccessUrl("/login?logout").permitAll());
  return http.build();
 }
}