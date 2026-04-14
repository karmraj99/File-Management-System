import java.util.*;
import java.io.*;

public class FileManagementSystem {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception{
        System.out.println(" ");
        System.out.println("Welcome to File Management System.");
        System.out.println(" ");
        
        int choice=-1;
        while(choice!=0){
            System.out.println("Choose:");
            System.out.println("Form Create New File Entre 1");
            System.out.println("Form Delete File Entre 2");
            System.out.println("Form Copy File Entre 3");
            System.out.println("Form Print Information of File Entre 4");
            System.out.println("Form Read File Entre 5");
            System.out.println("Form Write in File Entre 6");
            System.out.println("Form Close System Enter 0");

            System.out.println(" ");

            System.out.print("Enter your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            System.out.println(" ");

            switch(choice){
                case 1:
                    CreateFile();
                    break;
                case 2:
                    DeleteFile();
                    break;
                case 3:
                    CopyFile();
                    break;
                case 4:
                    fileInfo();
                    break;
                case 5:
                    readFile();
                    break;
                case 6:
                    writeFile();
                    break;
            }
        }

        System.out.print("It feel sad to see you are going.\nHope to see you again");
        sc.close();
    }

    public static void CreateFile()throws Exception {
        System.out.print("Enter the Path: ");
        String path = sc.nextLine();

        System.out.print("Enter the File Name with Type: ");
        String name = sc.nextLine();

        File newFile = new File(path,name);

        if(newFile.createNewFile()){
            System.out.println("The File is Created");
        }else{
            System.out.println("File already exists");
        }
        System.out.println(" ");
    }

    public static void DeleteFile(){
        System.out.print("Enter the File Path: ");
        String path = sc.nextLine();

        File DeleteFile = new File(path);

        if(DeleteFile.delete()){
            System.out.println("File deleted");
        }else{
            System.out.println("Try again!");
        }
    }

    public static void CopyFile() throws Exception{
        System.out.print("Enter the Old File Path: ");
        String oldPath = sc.nextLine();

        System.out.print("Enter the New Path for Copy File: ");
        String newPath = sc.nextLine();

        System.out.print("Enter the Name for File with Type: ");
        String name = sc.nextLine();

        FileInputStream oldFile = new FileInputStream(oldPath);
        FileOutputStream newFile = new FileOutputStream(new File(newPath,name));

        int i;
        while((i=oldFile.read())!=-1){
            newFile.write(i);
        }
        
        System.out.println(" ");
        oldFile.close();
        newFile.close();
    }

    public static void fileInfo()throws Exception{
        System.out.print("Enter the File Path: ");
        String path = sc.nextLine();

        File infoFile = new File(path);

        if(infoFile.exists()){
            System.out.println("File Readable: "+infoFile.canRead());
            System.out.println("File Writable: "+infoFile.canWrite());
            System.out.println("File Size: "+infoFile.length());
            System.out.println("File Name: "+infoFile.getName());
            System.out.println("File Path: "+infoFile.getAbsolutePath());
        }else{
            System.out.println("File do not Exists");
        }
        System.out.println(" ");
    }

    public static void readFile()throws Exception{
        System.out.print("Enter the File Path: ");
        String path = sc.nextLine();

        FileReader readFile = new FileReader(path);

        int i;
        while((i=readFile.read())!=-1){
            System.out.print((char)i);
        }

        System.out.println(" ");
        System.out.println(" ");
        readFile.close();
    }

    public static void writeFile()throws Exception{
        System.out.print("Enter the File Path: ");
        String path = sc.nextLine();

        FileWriter writeFile = new FileWriter(path);

        System.out.println("Write here:");
        String write = sc.nextLine();

        writeFile.write(write);

        System.out.println(" ");

        writeFile.close();
    }
}