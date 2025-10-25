package msc.ui;

import javax.swing.*;
//登陆主页面
public class LoginFrame extends JFrame {
    public LoginFrame(){
        //空参构造实现登陆界面
        this.setSize(488,430);
        this.setTitle("登陆页面");



        //实现页面居中
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        //设置关闭
        this.setDefaultCloseOperation(3);





        this.setVisible(true);
    }
}
