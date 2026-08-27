package com.sinuca.game;
import java.util.concurrent.atomic.AtomicInteger;
public class Room {
 public final String id,name; public volatile String host; public volatile String guest;
 public final AtomicInteger players=new AtomicInteger(0);
 public Room(String id,String name,String host){this.id=id;this.name=name;this.host=host;players.set(1);}
}