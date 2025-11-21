package test;

public class NameExpection extends RuntimeException{
    public NameExpection(){}
    public NameExpection(String message){
        super(message);
    }
}
