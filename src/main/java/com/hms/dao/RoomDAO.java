package com.hms.dao;
import com.hms.model.Room;
import com.hms.util.DBConnection;
import java.sql.*;
import java.util.*;
public class RoomDAO {
 public boolean addRoom(Room r){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO room(number,activate,roomStatus) VALUES(?,?,'Not Booked')")){p.setString(1,r.getNumber());p.setString(2,r.getActivate());return p.executeUpdate()>0;}catch(SQLException e){e.printStackTrace();return false;}}
 public List<Room> getAllRooms(){List<Room> out=new ArrayList<>();String q="SELECT r.number,r.activate,r.roomStatus, (SELECT COUNT(*) FROM student s WHERE s.roomNo=r.number AND s.status='living') occupancy FROM room r ORDER BY r.number";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet rs=p.executeQuery()){while(rs.next())out.add(new Room(rs.getString("number"),rs.getString("activate"),rs.getString("roomStatus"),rs.getInt("occupancy")));}catch(SQLException e){e.printStackTrace();}return out;}
 public Room getRoomByNumber(String n){for(Room r:getAllRooms())if(r.getNumber().equals(n))return r;return null;}
 public boolean updateRoom(Room r){Room existing=getRoomByNumber(r.getNumber());if(existing==null)return false;if("NO".equals(r.getActivate()) && existing.getOccupancy()>0)return false;try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE room SET activate=? WHERE number=?")){p.setString(1,r.getActivate());p.setString(2,r.getNumber());return p.executeUpdate()>0;}catch(SQLException e){e.printStackTrace();return false;}}
 public boolean deleteRoom(String n){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM room WHERE number=? AND NOT EXISTS(SELECT 1 FROM student WHERE roomNo=? AND status='living')")){p.setString(1,n);p.setString(2,n);return p.executeUpdate()>0;}catch(SQLException e){e.printStackTrace();return false;}}
 public int getTotalRooms(){return count("SELECT COUNT(*) FROM room");}
 public int getAvailableRooms(){return count("SELECT COUNT(*) FROM room r WHERE r.activate='Yes' AND (SELECT COUNT(*) FROM student s WHERE s.roomNo=r.number AND s.status='living')<3");}
 public int getBookedRooms(){return count("SELECT COUNT(*) FROM room r WHERE (SELECT COUNT(*) FROM student s WHERE s.roomNo=r.number AND s.status='living')>=3");}
 private int count(String q){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet rs=p.executeQuery()){return rs.next()?rs.getInt(1):0;}catch(SQLException e){e.printStackTrace();return 0;}}
}
