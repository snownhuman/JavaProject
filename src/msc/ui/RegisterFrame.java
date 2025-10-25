package msc.ui;

import javax.swing.*;
//注册主页面
public class RegisterFrame extends JFrame {
    public RegisterFrame(){
        this.setSize(488,500);
        this.setTitle("注册页面");



        //实现页面居中
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        //设置关闭
        this.setDefaultCloseOperation(3);




        this.setVisible(true);
    }
}
