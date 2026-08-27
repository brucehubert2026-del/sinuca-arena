package com.sinuca.game;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
@Controller
public class GameController {
 private final SimpMessagingTemplate out;
 public GameController(SimpMessagingTemplate o){out=o;}
 @MessageMapping("/game")
 public void game(GameMessage m){out.convertAndSend("/topic/room/"+m.roomId,m);}
}