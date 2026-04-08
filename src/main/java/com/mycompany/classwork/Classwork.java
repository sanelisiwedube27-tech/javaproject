/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classwork;

/**
 *
 * @author Student
 */
public class Classwork {

    public static void main(String[] args) {
       DisplayStudents("John",20);
    
       double result = CalculateAverage(10, 20, 30);
       System.out.println("Average: " + result);
    }
     public static void DisplayStudents(String Name,int Age)
     {
         System.out.println("Student Name;" + Name);
         System.out.println("Student Age;" + Age);
     }
     
     public static double CalculateAverage(int a,int b,int c)
     {
       double average = (a + b + c)/3.0;
       return average;
         
     }
}
