package com.example.filehandling;

import java.io.*;

public class FileHandling{
    public static void main(String[] args) throws Exception{

        File myFile=new File("data.txt");

        //Some operations on files
        System.out.println(myFile.exists()); // returns true or fals
        System.out.println(myFile.getAbsolutePath()); // Gives full path from the root drive
        System.out.println(myFile.isFile()); // Checks whether it is a file or directory
        System.out.println(myFile.isDirectory()); //Checks whether it is a file or directory
        System.out.println(myFile.getPath()); // Gives path

        System.out.println();

        //Creating a file
        myFile.createNewFile();

        //Writing in a file
        FileWriter fileWriter=new FileWriter(myFile);
        BufferedWriter bufferedWriter=new BufferedWriter(fileWriter);
        bufferedWriter.write("Laiba Khalid>laiba@gmail.com>punjab>Pakistan");
        bufferedWriter.newLine();
        bufferedWriter.close();
        fileWriter.close();

        // Reading from a file
        FileReader fileReader=new FileReader(myFile);
        BufferedReader bufferedReader=new BufferedReader(fileReader);

        String text="";

        while((text=bufferedReader.readLine())!=null){
            String[] list=text.split(">");
            String[] firstName=list[0].split(" ");
            System.out.println(list[0]);
            System.out.println(list[1]);
            System.out.println(list[2]);
            System.out.println(list[3]);
            System.out.println(text);
        }
        bufferedReader.close();
        fileReader.close();
    }
}