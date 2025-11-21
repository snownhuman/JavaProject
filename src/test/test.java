package test;

import java.sql.Array;
import java.sql.SQLOutput;
import java.text.CollationElementIterator;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class test {
    public static void main(String[] args) {
//        ArrayList<String> list=new ArrayList<>();
//        Collections .addAll(list,"A-12","B-31","C-321","D-342","E-3211","F-3231","G-5323","H-32131","I-42432","J-321321");
//        list.stream().map(new Function<String, Integer>() {
//            @Override
//            public Integer apply(String s) {
//                String[] arr= s.split("-");
//                String number=arr[1];
//                int number1=Integer.parseInt(number);
//                return number1;
//            }
//        }).forEach(s-> System.out.println(s));
//        list.stream().map(s->Integer.parseInt(s.split("-")[1])).forEach(s-> System.out.println(s));
//        list.stream().skip(3).limit(3).toArray();
//
//
//        Object[]arr1=list.stream().toArray(value -> new String[value]);
//        for (Object s:arr1) {
//            System.out.println(s);
//        }
//        List<String> collect = list.stream().collect(Collectors.toList());
//        for(String s:collect){
//            System.out.println(s);
//        }
//        Map<String, String> collect1 = list.stream().collect(Collectors.toMap(new Function<String, String>() {
//            @Override
//            public String apply(String s) {
//                return s.split("-")[0];
//            }
//        }, new Function<String, String>() {
//            @Override
//            public String apply(String s) {
//                return s.split("-")[1];
//            }
//        }));
////        System.out.println(collect1);
//        ArrayList<Integer> list=new ArrayList<>();
//        Collections.addAll(list,1,2,3,4,5,6,7,8,9,10);
//        Set<Integer> collect = list.stream().filter(s->s%2==0).collect(Collectors.toSet());
//        for(Integer s:collect){
//            System.out.println(s);
////        }
//        ArrayList<String> list=new ArrayList<>();
//        Collections.addAll(list,"zhangsan,23","lisi,24","wangwu,25");
//        Map<String, String> collect = list.stream().filter(s -> Integer.parseInt(s.split(",")[1]) >= 24).collect(Collectors.toMap(s -> s.split(",")[0], s -> s.split(",")[1]));
//        System.out.println(collect);
//        ArrayList<String> ManList=new ArrayList<>();
//        Collections.addAll(ManList,"张三,23","李四风,24","王五擦,25","赵六的,26","钱七,27","孙八,28");
//        ArrayList<String> WomanList=new ArrayList<>();
//        Collections.addAll(WomanList,"小红,22","小丽,23","杨柳,24","杨翠,25","小芳,26","杨梅,27");
//        Charters lisi=new Charters("张三",23);
//        Stream<String> stream1 = ManList.stream()
//                .filter(s -> s.split(",")[0]
//                        .length() == 3).limit(2);
//        Stream<String> stream2   = WomanList.stream()
//                .filter(s -> s.split(",")[0].startsWith("杨"))
//                .skip(1);
////        Stream.concat(stream1,stream2)
////                .map(new Function<String, Charters>() {
////                    @Override
////                    public Charters apply(String s) {
////                        String name=s.split(",")[0];
////                        int age=Integer.parseInt(s.split(",")[1]);
////                        return new Charters(name,age);
////                    }
////                });
//        List<Charters> list = Stream.concat(stream1, stream2)
//                .map(s -> new Charters(s.split(",")[0], Integer.parseInt(s.split(",")[1])))
//                .collect(Collectors.toList());
//        list.forEach(s-> System.out.println(s));
//        ArrayList<String> list=new ArrayList<>();
//        Collections.addAll(list,"张三,23","李四,24","王五,36");
//        List<Student> newlist = list.stream().map(Student::new).collect(Collectors.toList());
//        System.out.println(newlist);
//        ArrayList<Integer> list=new ArrayList<>();
//        Collections.addAll(list,1,2,3,4,5,6,7);
//        Integer[] arr=list.stream().toArray(Integer[]::new);
//        for(Integer s:arr){
//            System.out.println(s);
//        }
//        //forEach遍历集合
//        ArrayList<Student> list=new ArrayList<>();
        //引用规则为参数一致返回值类型相同
//        ArrayList<String> list=new ArrayList<>();
//        int a=8;
//        int b=0;
//        int arr[]={1,2,4,5};
//        try{
//            System.out.println(arr[10]);
//            System.out.println(a/b);
//        }catch(ArithmeticException e){
//            System.out.println("除数不能为0");
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("数组越界");
//            System.out.println(e.getMessage());
//            System.out.println(e.toString());
//            e.printStackTrace();
//        }
//        System.out.println(123);
//        System.err.println(123);
        try{

        }
        catch (NameExpection e){
            new NameExpection("名字出错");
        }
    }
    
}
