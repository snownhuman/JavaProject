package msc.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.OutputStream;
import java.sql.SQLOutput;
import java.util.Random;

//游戏主页面
public class GameFrame extends JFrame implements KeyListener , ActionListener {
    int sum=0;
    public GameFrame() {

        //初始化页面
        InitalFrame();
        //初始化上部菜单
        InitalMenu();

        //初始化图片
        InitImage(arr);

        //刷新内容并使页面显示
        this.getContentPane().revalidate();
        this.getContentPane().repaint();
        this.setVisible(true);
    }

    //获取随机数一维数组以获得随机位置坐标
    private int[] RandomArray() {
        Random random = new Random();
        int[] array = new int[16];
        for (int i = 0; i < 16; i++) {
            array[i] = i;
        }
        for (int i = 0; i < 16; i++) {
            int RandomIndex = random.nextInt(16);
            int num = array[i];
            array[i] = array[RandomIndex];
            array[RandomIndex] = num;
        }
        return array;
    }

    int[] arr = RandomArray();

    private void InitImage(int[] arr) {
        this.getContentPane().removeAll();
        for (int i = 0; i < 16; i++) {
            JLabel jLabel = new JLabel(new ImageIcon("E:\\JavaLearing\\JavaLearingTest\\JavaLearing01\\images\\img" + (i + 1) + ".png"));
            jLabel.setBounds((arr[i] % 4) * 105 + 83, (arr[i] / 4) * 105 + 134, 105, 105);
            jLabel.setBorder(new BevelBorder(1));
//            this.getContentPane().setBackground(Color.yellow);
            this.getContentPane().add(jLabel);
            JLabel sum=new JLabel("步数:"+this.sum);
            this.getContentPane().add(sum);
            sum.setBounds(0,30,100,30);
            sum.setFont(new Font("微软雅黑",Font.BOLD,20));
            this.getContentPane().repaint();
        }
    }


    //实现页面数据初始化
    private void InitalFrame() {
        this.addKeyListener(this);
        this.setSize(603, 680);
        this.setTitle("拼图单机版v1.0");


        //实现页面居中
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        //设置关闭
        this.getContentPane().setBackground(Color.gray);
        //设置页面背景色
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
    }

    //实现上部菜单初始化
    private void InitalMenu() {
        //实现上部菜单功能
        JMenuBar menu = new JMenuBar();

        //创建菜单两个功能的对象
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

//        JMenuItem ChangePictureItem=new JMenuItem("更换图片");
        JMenuItem RgameItem = new JMenuItem("重新游戏");
        RgameItem.addActionListener(this);
        JMenuItem RloginItem = new JMenuItem("重新登录");
        JMenuItem ExitGameItem = new JMenuItem("关闭游戏");
        ExitGameItem.addActionListener(this);
        JMenuItem accountItem = new JMenuItem("公众号");

        //将菜单项添加到菜单中
        functionJMenu.add(RgameItem);
        functionJMenu.add(RloginItem);
        functionJMenu.add(ExitGameItem);
        aboutJMenu.add(accountItem);

        //将菜单添加到菜单栏中
        menu.add(functionJMenu);
        menu.add(aboutJMenu);

        //将菜单栏添加到页面中
        this.setJMenuBar(menu);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println("敲击了键盘");
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("一直按下了键盘");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        boolean flag=true;
        char code=e.getKeyChar();
        if(code=='w'||code=='s'||code=='a'||code=='d'){
            sum++;
        }
        if(code=='w'){
            int topindex=-1;
            int index=arr[15];
            for(int i=0;i<16;i++){
                if(arr[i]==index-4){
                    topindex=i;
                }
            }
            if(topindex!=-1){
                arr[topindex]=index;
                arr[15]=index-4;
                InitImage(arr);
            }
        }else if(code=='s'){
            int butindex=-1;
            int index=arr[15];
            for(int i=0;i<16;i++){
                if(arr[i]==index+4){
                    butindex=i;
                }
            }
            if(butindex!=-1){
                arr[butindex]=index;
                arr[15]=index+4;
                InitImage(arr);
            }
        }else if(code=='a'){
            int leftindex=-1;
            int index=arr[15];
            for(int i=0;i<16;i++){
                if(arr[i]==index-1){
                    leftindex=i;
                }
            }
            if(leftindex!=-1&&(index-1)/4==index/4){
                arr[leftindex]=index;
                arr[15]=index-1;
                InitImage(arr);
            }
        }else if(code=='d') {
            int righindex=-1;
            int index=arr[15];
            for(int i=0;i<16;i++){
                if(arr[i]==index+1){
                    righindex=i;
                }
            }
            if(righindex!=-1&&(index+1)/4==index/4){
                arr[righindex]=index;
                arr[15]=index+1;
                InitImage(arr);
            }
        }else if(code=='r'){
            for(int i=0;i<16;i++){
                arr[i]=i;
            }
            InitImage(arr);
        }
        for(int i=0;i<15;i++){
            if(arr[i]!=i){
                flag=false;
                break;
            }
        }
        if(flag){
            sum=0;
            JOptionPane.showMessageDialog(this,"恭喜你，拼图成功！");
            InitImage(arr);
            return;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("重新游戏")) {
            arr = RandomArray();
            sum=0;
            InitImage(arr);
        }else if(e.getActionCommand().equals("关闭游戏")){
            System.exit(0);
        }
    }
}
