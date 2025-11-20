import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner op=new Scanner(System.in);
        String choose;
        boolean key=true;
        String str="------------零钱通明细-----------------\n";

        double money=0;
        double balance=0;
        double cost=0;
        Date date=null;
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm");

        do{
            System.out.print("\n***********************************\n");
            System.out.print("============1.零钱通明细==========\n");
            System.out.print("============2.收益入账============\n");
            System.out.print("============3.消   费============\n");
            System.out.print("============4.退   出============\n");
            System.out.print("------------请  选  择------------\n");
            choose=op.next();
            switch(choose){
                case "1":
                    System.out.print(str);
                    break;
                case "2":
                    System.out.print("收益入账金额：");
                    money=op.nextDouble();
                    balance+=money;
                    date=new Date();
                    str+="\n收益入账\t"+money+"\t"+sdf.format(date)+"\t"+balance;
                    break;
                case "3":
                    System.out.print("消费金额：");
                    cost=op.nextDouble();
                    balance-=cost;
                    date=new Date();
                    str+="\n消费金额\t"+money+"\t"+sdf.format(date)+"\t"+balance;
                    break;
                case "4":
                     key=false;
                    break;
            }
        }while(key==true);
    }
}
