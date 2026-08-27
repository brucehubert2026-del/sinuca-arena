package com.sinuca.web;
import com.sinuca.user.*; import com.sinuca.game.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; import java.security.Principal;
@Controller
public class WebController {
 private final UserRepository users; private final PasswordEncoder enc; private final RoomService rooms;
 public WebController(UserRepository u,PasswordEncoder e,RoomService r){users=u;enc=e;rooms=r;}
 @GetMapping("/") public String home(){return "index";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/register") public String reg(){return "register";}
 @PostMapping("/register") public String create(@RequestParam String email,@RequestParam String password,Model m){
  email=email.trim().toLowerCase();
  if(password.length()<6){m.addAttribute("error","A senha precisa ter pelo menos 6 caracteres.");return "register";}
  if(users.existsByEmail(email)){m.addAttribute("error","E-mail já cadastrado.");return "register";}
  users.save(new User(email,enc.encode(password)));return "redirect:/login?registered";
 }
 @GetMapping("/lobby") public String lobby(Model m){m.addAttribute("rooms",rooms.all());return "lobby";}
 @PostMapping("/room/create") public String createRoom(@RequestParam String name,Principal p){
  Room r=rooms.create(name,p.getName());return "redirect:/room/"+r.id;
 }
 @GetMapping("/room/{id}") public String room(@PathVariable String id,Principal p,Model m){
  Room r=rooms.join(id,p.getName()); if(r==null)return "redirect:/lobby";
  m.addAttribute("room",r);m.addAttribute("me",p.getName());return "room";
 }
}