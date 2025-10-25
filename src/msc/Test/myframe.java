package msc.Test;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class myframe extends JFrame implements MouseListener {
    JLabel jLabel=new JLabel(new ImageIcon("E:\\JavaLearing\\JavaLearingTest\\JavaLearing01\\images\\img1.png"));
    myframe(){
        JFrame jframe=new JFrame("测试界面");
        jframe.setBounds(0,0,400,300);
        jLabel.setBounds(0,0,50,50);
        jLabel.setBackground(Color.yellow);
        jLabel.addMouseListener(this);






        jframe.getContentPane().add(jLabel);
        jframe.setLayout(null);
        jframe.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("鼠标点击");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("鼠标按下不松");
        jLabel.setLocation(40,40);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("鼠标释放");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("鼠标进入");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("鼠标退出");
    }
}
