package HouseView;

import HouseService.HouseService;
import Utility.Utility;
import domain.House;

public class Houseview {
    HouseService service=new HouseService(100);
    public void menu(){
        boolean sus=true;
        String choice;

        do{
            System.out.println("==============欢迎来到房屋出租系统==============");
            System.out.println("==============**1.查看房屋列表**==============");
            System.out.println("==============**2.增加房屋信息**==============");
            System.out.println("==============**3.删除房屋信息**==============");
            System.out.println("==============**4.修改房屋信息**==============");
            System.out.println("==============**5.退 出 系 统**==============");
            choice=Utility.readString(10);
            switch (choice){
                case "1":
                    Showhouselist();
                    break;
                case "2":
                    addHose();
                    break;
                case "3":
                    delHouse();
                    break;
                case "4":
                    break;
                case "5":
                    break;
            }
        }while(sus==true);
    }
    public void Showhouselist(){
        System.out.println("===== 房 屋 列 表 =====");
        System.out.println("编号\t" + '\t' + "房主\t" + '\t'+ '\t' +
                "电话\t" + '\t'+ "\t" +  "地址\t" + '\t' +
                "月租\t" +  "\t" + "状态");

        House[] list=service.getlist();
        for(int i=0;i<list.length;i++){
            if(list[i]==null){
                break;
            }
            else{
                System.out.println(list[i]);
            }
        }
    }
    public void addHose(){
        System.out.println("请输入新增房屋的房主姓名：\n");
        String name=Utility.readString(10);
        System.out.println("请输入新增房屋的房主电话：\n");
        String telephone=Utility.readString(15);
        System.out.println("请输入新增房屋的地址：\n");
        String address=Utility.readString(20);
        System.out.println("请输入新增房屋的月租金：\n");
        int price=Utility.readInt();
        System.out.println("请输入新增房屋的状态\n");
        String state=Utility.readString(10);
        House newhouse=new House(0,name,telephone,address,price,state);
        service.add(newhouse);
    }
    public void delHouse(){
        System.out.println("请选择你想要删除的房屋id号码\n");
        int delid=Utility.readInt();
        service.delete(delid);
    }
}
