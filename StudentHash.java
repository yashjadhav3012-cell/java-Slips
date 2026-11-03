 
//(Q.2) Write a Java Program to create the hash table that will maintain the 
  //      mobile number and student name. Display the details of students using  
   //       enumeration interface. 
//
import java.util.*;

public class StudentHash {
    public static void main(String[] args) {

        Hashtable<String, String> ht = new Hashtable<String, String>();

        ht.put("9876543210", "Amit");
        ht.put("9876543211", "Rahul");
        ht.put("9876543212", "Priya");
        ht.put("9876543213", "Sneha");

        Enumeration<String> e = ht.keys();

        System.out.println("Student Details:");

        while (e.hasMoreElements()) {
            String mobile = e.nextElement();
            System.out.println("Mobile Number: " + mobile);
            System.out.println("Student Name: " + ht.get(mobile));
        }
    }
}
