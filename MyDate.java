//(Q.2) Write a Java program to create a class MyDate with data members dd,  
     //     mm, and yy. Implement default and parameterized constructors. Display 
       //   the date in dd-mm-yy format using this keyword. slip no 9

       class MyDate
{
    int dd, mm, yy;

    MyDate()
    {
        this.dd = 17;
        this.mm = 10;
        this.yy = 2026;
    }

    MyDate(int dd, int mm, int yy)
    {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }

    void display()
    {
        System.out.println(dd + "-" + mm + "-" + yy);
    }

    public static void main(String[] args)
    {
        MyDate d1 = new MyDate();
        MyDate d2 = new MyDate(15, 8, 2025);

        System.out.println("Default Date:");
        d1.display();

        System.out.println("Parameterized Date:");
        d2.display();
    }
} 
    

