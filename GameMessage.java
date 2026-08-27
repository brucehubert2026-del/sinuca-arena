package com.sinuca.game;
public class GameMessage {
 public String roomId,type,payload;
 public GameMessage(){} public GameMessage(String r,String t,String p){roomId=r;type=t;payload=p;}
 public String getRoomId(){return roomId;} public String getType(){return type;} public String getPayload(){return payload;}
}