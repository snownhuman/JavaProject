package FileLearing;

import java.io.File;

class Main {
    public static void main(String[] args) {

//        String str="C:\\Users\\DELL\\Desktop\\javalearing.txt";
//        File f=new  File(str);
//        if(f.exists()){
//            System.out.println("文件存在");
//            System.out.println(f.length());//获取文件大小
//            System.out.println(f.getAbsoluteFile());
//            //可以使用获得绝对路径将相对路径转换为绝对路径
//            System.out.println(f.getPath());
//            System.out.println(f.lastModified());
//            //获取最后修改时间
//            f.delete();
//            if(!f.exists()){
//                f.createNewFile();
//            }
//        }
//        File []arr=File.listRoots();
//        System.out.println(Arrays.toString(arr));

//        String src="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\aaa";
//        File f=new File(src);
//        if(!f.exists()){
//            f.mkdirs();
//        }
//        String src1="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\aaa\\a.txt";
//        File f1=new File(src1);
//        if(!f1.exists()){
//            f1.createNewFile();
//        }
//        if(haveAVI(f)){
//            System.out.println("有AVI文件");
//        }else{
//            System.out.println("没有Avi文件");
//        };
//    }
//    public static boolean haveAVI(File e){
//        File []arr=e.listFiles();
//        for(File s:arr){
//            if(s.isFile()&&s.getName().endsWith(".avi")){
//                    return true;
//            }
//        }
//        return false;
//        File root = new File("E:\\");
//        SeekAVI(root);
        String str="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\aaa";
        File f=new File(str);
        f.delete();
        deleteDir(f);
//        String str1="E:\\JavaLearing\\JavaLearingTest\\Learing\\src\\ccc";
//        File f1=new File(str1);
//        f1.delete();

    }
    public static void deleteDir(File dir) {
        File[] arr = dir.listFiles();
        if (arr == null) {
            System.out.println("删除失败");
        } else {
            for (File s : arr) {
                if (s.isFile()) {
                    s.delete();
                } else if (s.isDirectory()) {
                    deleteDir(s);
                }
            }
        }
        System.out.println("删除成功");
    }
//
//    public static void SeekAVI(File e) {
//        // try to list files; listFiles() may return null if not accessible
//        File[] arr;
//        try {
//            arr = e.listFiles();
//        } catch (SecurityException ex) {
//            System.out.println("权限不足，无法访问：" + e.getAbsolutePath());
//            return;
//        }
//
//        if (arr == null) {
//            System.out.println("无法访问或没有内容：" + e.getAbsolutePath());
//            return;
//        }
//
//        for (File child : arr) {
//            if (child.isFile()) {
//                String name = child.getName();
//                if (name.toLowerCase().endsWith(".avi")) {
//                    System.out.println(child.getAbsolutePath());
//                }
//            } else if (child.isDirectory()) {
//                // recurse into the child directory (was incorrectly recursing on 'e')
//                SeekAVI(child);
//            }
//        }
//    }
}
