package DAY4.ExceptionHandling;

import java.util.Scanner;

import javax.annotation.processing.Filer;

import java.io.FileNotFoundException;
import java.io.FileReader;
//Checked exception exaple
//1. IOException
//2. File not found
import java.util.*;
public class CheckedEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            FileReader fr = new FileReader("file.txt");
        }catch(FileNotFoundException e){
            System.out.println("File not found \n" + e);
        }
    }
}