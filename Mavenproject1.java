

package com.mycompany.mavenproject1;

import java.util.Arrays;
import java.util.Scanner;


public class Mavenproject1 {
 static String Username[]= new String[1];
 static String Password[]= new String[1];
 static String uname;
 static String pword;
 static String unamee;
 static String psword;
 static int option;
 static void Capture(){
     Scanner s = new Scanner(System.in);
     Scanner i = new Scanner(System.in);
     
     System.out.println("===Welcome to FNB create an Account===");
     System.out.println("---------------------------------------------");
     System.out.println("Enter your username:");
     uname = s.nextLine();
     Username[0] = uname;
     System.out.println("Enter your Password:");
     pword = s.nextLine();
     Password[0] = pword;
     System.out.println("your password and username was successfully");
     System.out.println("-----------------------------------------------");
     System.out.println("Enter 1 if you want to view your account");
     System.out.println("Enter 2 to login");
     
     option = s.nextInt();
     switch(option){
         case 1:
             System.out.println("Username:"+Arrays.toString(Username));
             System.out.println("Password:"+Arrays.toString(Password));
         break;
         case 2:
             System.out.println("Enter your Username:");
             unamee = i.nextLine();
             System.out.println("Enter your Password;");
             psword = i.nextLine();
          
          if(unamee.equals(Username[0])&& psword.equals(Password[0])){
              System.out.println("Successfully logged in!");
          }
          else{
              System.out.println("Invaild entery");
          }
          break;
     }
     
 }
    public static void main(String[] args) {
        Capture();
    }
}
