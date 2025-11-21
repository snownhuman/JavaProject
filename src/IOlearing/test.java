package IOlearing;

import javax.print.DocFlavor;
import java.io.*;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class test {
    public static void main(String[] args) throws IOException {
//        String str="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\file1";
//        FileOutputStream fos=new FileOutputStream(str,true);
////        fos.write(97);
////        fos.close();
//        FileInputStream fis=new FileInputStream(str);
//
//        int b;
//        while((b=fis.read())!=-1){
//            System.out.print((char) b);
//        }
//        while (fis.read()!=-1){
//            System.out.print((char) fis.read());
//        }
//        fis.close();
//        String ReadStr="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\file1";
//        String WriteStr="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\file2";
//        FileInputStream fis=new FileInputStream(ReadStr);
//        FileOutputStream fos=new FileOutputStream(WriteStr,true);
//        byte []bytes=new byte[5];
//        int len;
//        while( (len=fis.read(bytes))!=-1){
//            String worlds=new String(bytes,0,len);
//            System.out.println(worlds);
//        }
//        fis.close();
////        fos.close();
//        String src="hello世界";
//        byte[] bytes= src.getBytes("GBK");
//        System.out.println(Arrays.toString(bytes));
//        String worlds=new String(bytes,"GBK");
//        System.out.println(worlds);
//        FileInputStream fis=null;
//        try {
//            fis=new FileInputStream(src);
//                fis.read();
//        }catch (IOException e){
//            e.printStackTrace();
//        }finally {
//                fis.close();
//        }
//
         //字符流
//        String src="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\file1";
//        FileReader fis=new FileReader(src);
//        char[]arr=new char[2];
//        int len;
//        while((len=fis.read(arr))!=-1){
//            System.out.print(new String(arr,0,len));
//        }
//        FileWriter fos=new FileWriter("E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\file2",true);
//        fos.write("\n你好世界");
//        fos.close();
////        fis.close();
//        FileInputStream fis=new FileInputStream("E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\test");
//        byte bytes[]=new byte[5];
//        int len;
//        ArrayList<Integer> list=new ArrayList<>();
//        while((len=fis.read(bytes))!=-1){
//            String  wrolds=new String(bytes,0,len);
////            for(int i=0;i<bytes.length;i++){
////                if((char)bytes[i]!='-'){
////                    Collections.addAll(list,(int)(char)bytes[i]);
////                }
////            }
//            for(int i=0;i<bytes.length;i++){
//                char world=(char)bytes[i];
//                System.out.println(world);
//                int number=Integer.parseInt("6");
////                System.out.println(number);
//            }//            System.out.print(wrolds);
////    }
//        FileReader fis=new FileReader("E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\out\\test");
//        StringBuilder sb=new StringBuilder();
//        int ch;
//        ArrayList<Character> list=new ArrayList<>();
//        while((ch=fis.read())!=-1) {
//            sb.append((char) ch);
//        }
//        fis.close();
//        Integer[] number=Arrays.stream(sb.toString().split("-"))
//        System.out.println(sb);
    }
}
