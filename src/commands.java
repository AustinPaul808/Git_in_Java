import java.nio.file.*;
import java.io.IOException;
public class commands {
    public void init(String pathString) {
        // Implementation for init command
        System.out.println("Initializing a new Git repository...");
        // Code logic here :)
        Path projectpath = Paths.get(pathString);
        if(!Files.exists(projectpath)){
            try {
                Files.createDirectory(projectpath);
                System.out.println("Git repository initialized.");
            } catch (IOException e) {
                System.out.println("Error initializing Git repository: " + e.getMessage());
            }
        }
        if (!Files.exists(projectpath.resolve(".mygit"))) {
            try {
                Files.createDirectory(projectpath.resolve(".mygit"));
                System.out.println("Git repository initialized.");
            } catch (IOException e) {
                System.out.println("Error initializing Git repository: " + e.getMessage());
            }
        } else {
            System.out.println("Git repository already exists.");
        }
        try{
            Files.createFile(projectpath.resolve(".mygit/HEAD.txt"));
            Files.createFile(projectpath.resolve(".mygit/config.txt"));
            Files.createDirectories(projectpath.resolve(".mygit/objects"));
            Files.createDirectories(projectpath.resolve(".mygit/refs"));
            Files.createDirectories(projectpath.resolve(".mygit/refs/heads"));
            Files.createDirectories(projectpath.resolve(".mygit/refs/tags"));

            //Head file contents
            String headContents = "ref: refs/heads/master";
            Path headFilePath = projectpath.resolve(".mygit/HEAD.txt");
            Files.writeString(headFilePath, headContents);
            //Config file contents
            String configContents = "[core]\n"+
                    "\trepositoryformatversion = 0\n" +
                    "\tfilemode = true\n" +
                    "\tbare = false\n" +
                    "\tlogallrefupdates = true\n";

            Path configFilePath = projectpath.resolve(".mygit/config.txt");
            Files.writeString(configFilePath, configContents);

        } catch (IOException e) {
            System.out.println("Error creating directories: " + e.getMessage());

        }
        System.out.println("MyGit repository initialized successfully gang UwU .");
        



    }

}