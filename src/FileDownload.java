import java.io.FileWriter;

public class FileDownload extends Thread{
    private String fileName;
    FileDownload(String fileName){
        this.fileName=fileName;
    }
    @Override
    public void run() {
        try  {
            FileWriter fw = new FileWriter("download_log.txt", true);
            fw.write("Thread " + getName() + " started downloading: " + fileName + "\n");
            Thread.sleep(2000);
            fw.write("Thread " + getName() + " finished downloading: " + fileName + "\n");
            fw.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
