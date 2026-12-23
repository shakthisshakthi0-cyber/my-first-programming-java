 public class help{
    public static void main(String[] args)
    throws java.io. IOException{
        char choice;
        System.out.println("---help to choose a conditional statement---");
        System.out.println("1.if statement");
        System.out.println("2.switch statement");
        System.out.println("choose one");
        choice = (char) System.in.read();
        System.out.println("\n");
        switch(choice){
            case '1':
                System.out.println("if statement:");
                System.out.println("condition for if statement");
                System.out.println("if (condition)statement");
                System.out.println("else statement");
                break;
            case '2' :
                System.out.println("the traditional switch:\n");
                System.out.println("switch (expression)");
                System.out.println("case constant");
                System.out.println("break;");
                break;
                



       }


    }
    

 }