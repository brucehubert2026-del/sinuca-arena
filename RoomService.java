package com.sinuca.game;
import org.springframework.stereotype.Service;
import java.util.*; import java.util.concurrent.ConcurrentHashMap;
@Service
public class RoomService {
 private final Map<String,Room> rooms=new ConcurrentHashMap<>();
 public Collection<Room> all(){return rooms.values();}
 public Room create(String name,String host){
  String id=UUID.randomUUID().toString().substring(0,8);
  Room r=new Room(id,name,host);rooms.put(id,r);return r;
 }
 public Room join(String id,String user){
  Room r=rooms.get(id); if(r==null)return null;
  if(r.guest==null && !user.equals(r.host)){r.guest=user;r.players.set(2);}
  return r;
 }
 public Room get(String id){return rooms.get(id);}
}