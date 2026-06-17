/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package youness_hospital;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import model.Employee;
import model.Rooms;
import view.Welcome;

/**
 *
 * @author user
 */
public class YOUNESS_Hospital {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException, IOException {
        // TODO code application logic here
        
        
        //get all rooms
        File file = new File("rooms.txt");

        BufferedReader br = new BufferedReader(new FileReader(file));

        String st, dep = "";
        int id = 0, bed = 0;
        int i = 0;
        while ((st = br.readLine()) != null) {
            switch (i) {
                case 0:
                    id = Integer.parseInt(st);
                    i++;
                    break;
                case 1:
                    dep = st;
                    i++;
                    break;
                case 2:
                    bed = Integer.parseInt(st);
                    Rooms room = new Rooms(id,dep,bed);
                    i = 0;
                    break;
                default:
            }

        }
        System.out.println(Rooms.getAllRooms());
        
        
        //get all employees
        file = new File("employees.txt");

        br = new BufferedReader(new FileReader(file));

        String type = "", name = "", user = "", pass = "";
        id = 0;
        i = 0;
        while ((st = br.readLine()) != null) {
            switch (i) {
                case 0:
                    id = Integer.parseInt(st);
                    i++;
                    break;
                case 1:
                    type = st;
                    i++;
                    break;
                case 2:
                    name = st;
                    i++;
                    break;
                case 3:
                    user = st;
                    i++;
                    break;
                case 4:
                    pass = st;
                    Employee employee = new Employee(id, type, name, user, pass);
                    i = 0;
                    break;
                default:
            }

        }
        System.out.println(Employee.getAllEmployees());
        
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new Welcome();
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            }
        });
    }
    
}
