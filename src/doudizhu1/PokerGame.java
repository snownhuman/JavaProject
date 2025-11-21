package doudizhu1;

import java.lang.reflect.Array;
import java.util.*;

public class PokerGame {
    //准备牌静态代码块
    static ArrayList<String> list=new ArrayList<>();
    private ArrayList<String> DiPais=new ArrayList<>();
    private ArrayList<String> player1=new ArrayList<>();
    private ArrayList<String> player2=new ArrayList<>();
    private ArrayList<String> player3=new ArrayList<>();
    static HashMap<Integer,String> map=new HashMap<>();
    static {
        String[] colors={"♦","♠","♥","♣"};
        String[] numbers={"3","4","5","6","7","8","9","10","J","Q","K","A","2"};
        for(String color:colors){
            for(String  number:numbers){
                String element=color+number;
                list.add(element);
            }
        }
        list.add("小王");
        list.add("大王");
        int index=0;
        while(!list.isEmpty()){
            //权值排序从零开始
            map.put(index,list.get(0));
            index++;
            list.remove(0);
        }
    }



    public  PokerGame(){
         //准备牌
//        System.out.println(list);
         //洗牌
        Random ra=new Random();
        int  sc=ra.nextInt(55);
//        System.out.println(list);
         //发牌
        //抽取三张牌作为底牌
        for(int i=0;i<3;i++){
            String DiPai=list.get(0);
            DiPais.add(i,DiPai);
            list.remove(0);
        }
//        System.out.println(DiPais);
        while(!list.isEmpty()){
            player1.add(list.get(0));
            list.remove(0);
            player2.add(list.get(0));
            list.remove(0);
            player3.add(list.get(0));
            list.remove(0);
        }
//        System.out.println(player1);
//        System.out.println(player2);
//        System.out.println(player3);
         //看牌
        lookPoker("小王",player1);
        lookPoker("小刚",player2);
        lookPoker("小美",player3);
        lookPoker("底牌",DiPais);
        //对牌进行排序

    }

    public void lookPoker(String name,ArrayList<String> list){
        System.out.println(name+"的牌是");
        for(String pai:list){
            System.out.print(pai+" ");
        }
        System.out.println();
    }

    /**
     * 获取
     * @return list
     */
    public static ArrayList<String> getList() {
        return list;
    }

    /**
     * 设置
     * @param list
     */
    public static void setList(ArrayList<String> list) {
        PokerGame.list = list;
    }

    /**
     * 获取
     * @return DiPai
     */
    public ArrayList<String> getDiPai() {
        return DiPais;
    }

    /**
     * 设置
     * @param DiPai
     */
    public void setDiPai(ArrayList<String> DiPai) {
        this.DiPais = DiPai;
    }

    public String toString() {
        return "PokerGame{list = " + list + ", DiPai = " + DiPais + "}";
    }

    /**
     * 获取
     * @return DiPais
     */
    public ArrayList<String> getDiPais() {
        return DiPais;
    }

    /**
     * 设置
     * @param DiPais
     */
    public void setDiPais(ArrayList<String> DiPais) {
        this.DiPais = DiPais;
    }

    /**
     * 获取
     * @return player1
     */
    public ArrayList<String> getPlayer1() {
        return player1;
    }

    /**
     * 设置
     * @param player1
     */
    public void setPlayer1(ArrayList<String> player1) {
        this.player1 = player1;
    }

    /**
     * 获取
     * @return player2
     */
    public ArrayList<String> getPlayer2() {
        return player2;
    }

    /**
     * 设置
     * @param player2
     */
    public void setPlayer2(ArrayList<String> player2) {
        this.player2 = player2;
    }

    /**
     * 获取
     * @return player3
     */
    public ArrayList<String> getPlayer3() {
        return player3;
    }

    /**
     * 设置
     * @param player3
     */
    public void setPlayer3(ArrayList<String> player3) {
        this.player3 = player3;
    }
}
