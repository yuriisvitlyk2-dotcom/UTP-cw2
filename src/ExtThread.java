public class ExtThread extends Thread{
    long objCreationTime;
    long firstInstruction;

    public ExtThread(){
        objCreationTime = System.nanoTime();
    }
    public void run(){
        firstInstruction = System.nanoTime();
    }
    public long getTime(){
        return firstInstruction - objCreationTime;
    }
}
