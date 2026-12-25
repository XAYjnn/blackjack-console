package com.blackjack.util;

import java.util.Scanner;



 // 控制台输入工具，输入不合法时提示并重新输入
public class InputUtil {
    private final Scanner scanner;

    public InputUtil(Scanner scanner) {
        this.scanner = scanner;
    }

    // 读取 min 到 max
    public int readInt(String prompt,int min,int max){
        while (true){
            System.out.print(prompt);
            String line =scanner.nextLine().trim();

            if(line.isEmpty()){
                System.out.println("输入不能为空，请重新输入");
                continue;
            }


            try{
                int value=Integer.parseInt(line);
                if(value<min||value>max){
                    System.out.println("请输入 " + min + " 到 " + max + " 之间的整数");
                    continue;
                }
                return value;
            } catch (NumberFormatException e){
                System.out.println("输入的不是整数，请重新输入");
            }


        }
    }

    //读选项
    public String readChoice(String prompt,String option1,String option2){
        while (true){
            System.out.print(prompt);
            String line=scanner.nextLine().toLowerCase();

            if(line.equals(option1)||line.equals(option2)){
                return line;
            }

            System.out.println("只能输入 " + option1 + " 或 " + option2  );

        }
    }



}
