package org.example;

import java.io.File;
import java.util.Scanner;

public class UserChoice {
    public static File scan ()
    {
        Scanner myObj = new Scanner(System.in);
        System.out.println("Введите ссылку на ваш файл");
        File file = new File(myObj.nextLine());
        myObj.close();
        return file;
    }
}
