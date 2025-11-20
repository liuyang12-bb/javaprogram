package SomeDetails;

import java.util.Scanner;

public class TestScanner {
    public static void main(String[] args) {
        Scanner xt=new Scanner(System.in);
        String name="";
        System.out.print("请输入你的名字是？");
        name=xt.next();
        System.out.print("现在我知道了你的名字叫做："+name);
    }
}
