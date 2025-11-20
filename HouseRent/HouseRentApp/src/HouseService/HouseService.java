package HouseService;

import domain.House;

public class HouseService {
    private House[] houses;
    public int id=5;
    public int housenum=5;

    public HouseService(int size){
        houses=new House[size];
        houses[0]=new House(1,"Bob","15606725830","海淀区",2000,"未出租");
        houses[1]=new House(2,"jeg","15606725830","昌平区",5000,"未出租");
        houses[2]=new House(3,"feg","15606725830","东城区",8000,"未出租");
        houses[3]=new House(4,"wef","15606725830","西城区",5200,"未出租");
        houses[4]=new House(5,"egb","15606725830","朝阳区",6000,"未出租");
    }
    public House[] getlist(){
        return houses;
    }
    public void add(House newhouse){
        newhouse.setId(++id);
        houses[housenum++]=newhouse;

    }
    public void delete(int id){
        for(int i=0;i<housenum;i++){

            if(id==houses[i].getId()){
                for(int j=i;j<houses.length-1;j++){
                    houses[j]=houses[j+1];
                }
                housenum--;
            }
        }
    }
}
