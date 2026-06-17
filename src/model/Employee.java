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
public class Employee {

    private int ID;
    private String type;
    private String name;
    private String user;
    private String password;
    private static ArrayList<Employee> employees = new ArrayList<Employee>();

    public Employee(String t, String n, String u, String p) {
        type = t;
        name = n;
        user = u;
        password = p;
        ID = employees.size() + 1;

        employees.add(this);
        JOptionPane.showMessageDialog(null, "User has been added", "DONE", JOptionPane.PLAIN_MESSAGE);

    }

    public Employee(int id, String t, String n, String u, String p) {
        type = t;
        name = n;
        user = u;
        password = p;
        ID = id;

        employees.add(this);

    }

    public int getID() {
        return ID;
    }

    public static int getAllEmployees() {
        return employees.size();
    }

    public static boolean loginManager(String u, String pass) {

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).user.equals(u) && employees.get(i).password.equals(pass) && employees.get(i).type.equals("Manager")) {
                return true;
            }
        }

        return false;
    }

    public static boolean loginReceiption(String u, String pass) {

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).user.equals(u) && employees.get(i).password.equals(pass) && employees.get(i).type.equals("Receiption")) {
                return true;
            }
        }

        return false;
    }

    public static boolean loginNurse(String u, String pass) {

        for (int i = 0; i < employees.size(); i++) {
            System.err.println(employees.get(i).type);
            if (employees.get(i).user.equals(u) && employees.get(i).password.equals(pass) && employees.get(i).type.equals("Nurse")) {
                return true;
            }
        }

        return false;
    }

}
