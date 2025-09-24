
public class Main {
    public static void main(String[] args) {
    String[] str={"abc.txt","abc1.txt","abc2.txt","abc3.txt","abc4.txt","abc5.txt"};
    for(String s : str){
        FileDownload fd=new FileDownload(s);
        fd.start();
    }

    }
}