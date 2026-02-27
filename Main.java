/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import controllers.LCKValidation;
import java.util.ArrayList;
import objects.SalaryHistory;
import objects.Worker;

/**
 *
 * @author Admin
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//        ArrayList<Worker> lw = new ArrayList<>();
//        ArrayList<SalaryHistory> sh = new ArrayList<>();
        LCKValidation lck = new LCKValidation();
        lck.run();
    }
    
}
