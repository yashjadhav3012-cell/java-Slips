//
//(Q.2) Write a program to create link list of integer objects. Do the following: 
//i. Add element at first position 
//ii. Delete last element  
//iii. Display the size of link list 

import java.util.*;

public class linkedListS17 {
    public static void main(String[] args) {

        LinkedList<Integer> li = new LinkedList<Integer>();

        li.push(10);
        li.push(20);
        li.push(30);
        li.push(40);

        System.out.println("Original List: " + li);

        li.addFirst(5);
        System.out.println("After Adding First: " + li);

        li.removeLast();
        System.out.println("After Deleting Last: " + li);

        System.out.println("Size of LinkedList: " + li.size());
    }
}
