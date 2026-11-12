import java.util.*;
public class EmployeeHash{
    public static void main(String[] args){
        Hashtable<String,Integer> ht  = new Hashtable<>();

        ht.put("yash",89000);
        ht.put("Amit",57000);
        ht.put("rajas",34000);
        ht.put("Aman",50000);

        System.out.println("Employee Details:");
        System.out.println(ht);

        String name ="Amit";
        if(ht.contains(name)){
            System.out.println("emloyee details:"+name);
            System.out.println("salary"+ht.get(name));
        
        }else{
            System.out.println("emp not found:");
        }

    }

}