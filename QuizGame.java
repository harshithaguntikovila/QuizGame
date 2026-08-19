// MCQs
// Score
// Result


import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int count = 0;
        System.out.println("Enter name: ");
        String name = sc.next();
        System.out.println("Welcome "+name);
        System.out.println();
        System.out.println("1. Which language is platform independent?");
System.out.println("A. C");
System.out.println("B. Java");
System.out.println("C. Python");
System.out.println("D. C++");
      System.out.println();
        String A1="B";
        System.out.print("Enter your answer: ");
        String a1=sc.next();
        if(a1.equals(A1) || a1.equals("b")){
            System.out.println("Correct answer");
            count++;
        }
        else
            System.out.println("Wrong answer");
        System.out.println();

        System.out.println("2. Which keyword is used to create an object in Java?");
System.out.println("A. object");
System.out.println("B. create");
System.out.println("C. new");
System.out.println("D. class");
        System.out.println();

        String B1="C";
        System.out.print("Enter your answer: ");
        String b1=sc.next();
        if(b1.equals(B1) || b1.equals("c")){
            System.out.println("Correct answer");
            count++;
            
        }
        else
            System.out.println("Wrong answer");
                System.out.println();


        System.out.println("3. Which company developed Java?");
System.out.println("A. Microsoft");
System.out.println("B. Sun Microsystems");
System.out.println("C. Google");
System.out.println("D. IBM");

 System.out.println();

            String C1="B";
        System.out.print("Enter your answer: ");
        String c1=sc.next();
        if(c1.equals(C1) || c1.equals("b")){
            System.out.println("Correct answer");
            count++;
            
        }
        else
            System.out.println("Wrong answer");
        System.out.println();

        System.out.println("4. Which loop executes at least once?");
System.out.println("A. for");
System.out.println("B. while");
System.out.println("C. do-while");
System.out.println("D. foreach");

System.out.println();
            
            String D1="C";
        System.out.print("Enter your answer: ");
        String d1=sc.next();
        if(d1.equals(D1) || d1.equals("c")){
            System.out.println("Correct answer");
            count++;
            
        }
        else
            System.out.println("Wrong answer");
        System.out.println();

       System.out.println("5. Which data type stores decimal values?");
System.out.println("A. int");
System.out.println("B. char");
System.out.println("C. double");
System.out.println("D. boolean");
System.out.println();
        
        String E1="C";
        System.out.print("Enter your answer: ");
        String e1=sc.next();
        if(e1.equals(E1) || e1.equals("c")){
            System.out.println("Correct answer");
            count++;
            
        }
        else
            System.out.println("Wrong answer");
        System.out.println();
        System.out.println();

        System.out.println("Quiz completed");
        System.out.println("Correct Answers: "+count);
        System.out.println("Score : "+count+"/"+ "5");
        int percentage = (count*100)/5;
        System.out.println("Percentage : "+percentage);
        System.out.println("RESULT: ");

        if(percentage >= 90)
            System.out.println("Excellent ");
        else if(percentage >=75 && percentage <=89)
            System.out.println("Very Good");
        else if(percentage >=60 && percentage <=74)
            System.out.println("Good");
        else if(percentage >=40 && percentage <=59)
            System.out.println("Average");
        else
        System.out.println("Needs Improvement");



    }
    
}
