package doudizhu3;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

//此处为登陆界面
public class login {
    public login() {
        JFrame frame = new JFrame("斗地主登录界面");
        frame.setSize(595, 398);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // 将窗口放置在屏幕中央
        frame.setVisible(true);
        HashMap<String,String> map=new HashMap<>();
        map.put("admin","123456");
        map.put("user","654321");
        //Map.ofEntries();可将集合转化为不可变集合参数为entry类型数组
        Set<Map.Entry<String,String>> entries=map.entrySet();
        Map.Entry[] arr= entries.toArray(new Map.Entry[0]);
        Map map1=Map.ofEntries(arr);
        Stream.of(11,2,3,41254,41).filter(num->num>10).forEach(System.out::println);
    }

}
