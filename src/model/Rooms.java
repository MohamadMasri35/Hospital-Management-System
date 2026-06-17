/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class Rooms {
    
    private int ID;
    private String department;
    private int beds;
    private ArrayList<Patient> patients;
    private static ArrayList<Rooms> rooms = new ArrayList<Rooms>();
    
    
    public Rooms(){}
    
    public Rooms(String dep, int bed)
    {
        department = dep;
        beds = bed;
        ID = Rooms.createID(dep);
        patients = new ArrayList<Patient>();
        
        rooms.add(this);
        JOptionPane.showMessageDialog(null, "Room has been added", "DONE", JOptionPane.PLAIN_MESSAGE);

    }
    
    public Rooms(int id, String dep, int bed){
        department = dep;
        beds = bed;
        ID = id;
        
        rooms.add(this);
    }
    
    public static int createID(String dep){
        int id = countRooms(dep);
        if(dep.equals("Operations Department"))
            id += 1000;
        else if(dep.equals("Emergency department"))
            id += 2000;
        else
            id += 3000;
        return id;
    }
    
    public static int countRooms(String dep){
        int count = 0;
        for(int i = 0; i< rooms.size(); i++)
            if(rooms.get(i).department.equals(dep))
                count ++;
        return count;
    }
    
    public int getID(){return ID;}
    public static int getAllRooms(){return rooms.size();}
    
    public static Rooms getRoomID(int id){
        Rooms r = new Rooms();
        for(int i = 0; i<rooms.size(); i++)
            if(rooms.get(i).ID==id)
                r = rooms.get(i);
        return r;
    }
    
}
