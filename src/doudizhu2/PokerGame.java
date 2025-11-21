package doudizhu2;

import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.SortedMap;

public class PokerGame {
    private ArrayList<String> player1=new ArrayList<>();
    private ArrayList<String> player2=new ArrayList<>();
    private ArrayList<String> player3=new ArrayList<>();
    private ArrayList<Integer> playerNumber1=new ArrayList<>();
    private ArrayList<Integer> playerNumber2=new ArrayList<>();
    private ArrayList<Integer> playerNumber3=new ArrayList<>();
    private ArrayList<Integer> numbers=new ArrayList<>();
    static HashMap<Integer,String> map=new HashMap<>();
    static ArrayList<String> list=new ArrayList<>();
    private ArrayList<String> DiPais=new ArrayList<>();
    static{
        String[] colors={"♦","♠","♥","♣"};
        String[] numbers={"3","4","5","6","7","8","9","10","J","Q","K","A","2"};
        for(String  number:numbers){
            for(String  color:colors){
                String element=color+number;
                list.add(element);
            }
        }
        list.add("小王");
        list.add("大王");
        int index=0;
        while(!list.isEmpty()){
            map.put(index,list.get(0));
            list.remove(0);
            index++;
        }

//        System.out.println(map);
    }
    public PokerGame(){
        for(int i=0;i<54;i++){
            numbers.add(i);
        }
        Collections.shuffle(numbers);
        ArrayList<Integer> DiNumber=new ArrayList<>();
        for(int i=0;i<3;i++){
            DiNumber.add(numbers.get(0));
            numbers.remove(0);
        }
        Collections.sort(DiNumber);
//        System.out.println(map);
        while(!DiNumber.isEmpty()){
            DiPais.add(map.get(DiNumber.get(0)));
            DiNumber.remove(0);
        }
        while(!numbers.isEmpty()){
            playerNumber1.add(numbers.get(0));
            numbers.remove(0);
            playerNumber2.add(numbers.get(0));
            numbers.remove(0);
            playerNumber3.add(numbers.get(0));
            numbers.remove(0);
        }
        Collections.sort(playerNumber1);
        Collections.sort(playerNumber2);
        Collections.sort(playerNumber3);
        Insert(player1,playerNumber1);
        Insert(player2,playerNumber2);
        Insert(player3,playerNumber3);
//        System.out.println(player1);
//        System.out.println(player2);
//        System.out.println(player3);
//        System.out.println(DiPais);
    }
    private void Insert(ArrayList<String> list,ArrayList<Integer> NumberList){
        while(!NumberList.isEmpty()){
            list.add(map.get(NumberList.get(0)));
            NumberList.remove(0);
        }
    }
}
