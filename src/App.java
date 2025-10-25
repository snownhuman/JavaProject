import msc.ui.GameFrame;
import msc.ui.LoginFrame;
import msc.ui.RegisterFrame;

public class App {
    public static void main(String[] args) {
        System.out.println("[App] starting, workingDir=" + System.getProperty("user.dir"));
        //程序启动入口
            new GameFrame();

//
//        new  LoginFrame();
//
//
//        new RegisterFrame();
        System.out.println("[App] finished creating frames");
    }
}
