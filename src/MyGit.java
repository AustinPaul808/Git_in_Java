import java.util.Scanner;
import java.util.List;


public class MyGit {
    public static void main(String[]args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        commands commands = new commands();
        List<String> command_list = List.of("init", "add", "commit", "status", 
        "log", "checkout", "branch", "merge", "rebase", "reset", 
        "diff", "tag", "fetch", "pull", "push");
        boolean running = true;
        
        while(running){
            System.out.println("Enter the command ");
            String user_command = sc.nextLine();
            switch(user_command){
                case "init":
                    commands.init("/home/austin2007/Documents/Git_in_Java");
                    break;
                case "add":
                    break;
                case "commit":
                    break;
                case "status":
                    break;
                case "log":
                    break;
                case "checkout":
                    break;
                case "branch":
                    break;
                case "merge":
                    break;
                case "rebase":
                    break;
                case "reset":
                    break;
                case "diff":
                    break;
                case "tag":
                    break;
                case "fetch":
                    break;
                case "pull":
                    break;
                case "push":
                    break;
                case "exit":
                    System.out.println("Exiting the program ...");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    running = false;
                    break;
                default:
                    System.out.println("Invalid command !!");
                    break;

            }


        }
        sc.close();


    }
    
}
