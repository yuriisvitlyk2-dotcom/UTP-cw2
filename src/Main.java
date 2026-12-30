import java.util.Arrays;

public class Main {
    static final int WARMUP = 5000;
    static final int N = 5000;
     static void main(){
        for (int i = 0; i < WARMUP; i++){
            measureExt();
            measureRun();
        }
        long[] extTime = new long[N];
        long[] runTimes = new long[N];

         for (int i = 0; i < WARMUP; i++){
             extTime[i] = measureExt();
             runTimes[i] = measureRun();
         }
         long avg_ext = avg(extTime);
         long avg_run = avg(runTimes);

         long med_ext = median(extTime);
         long med_run = median(runTimes);


     }
    static long measureExt(){
         ExtThread extThread = new ExtThread();
         extThread.start();
         try{
             extThread.join();
         } catch (InterruptedException e) {
             System.out.println("Main thread interrupted");
         }
         return extThread.getTime();
    }
    static long measureRun(){
        RunTask task = new RunTask();
        Thread thread_2 = new Thread(task);
        thread_2.start();
        try{
            thread_2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        return task.getTime();
    }
    static long median(long[] numArray){
         Arrays.sort(numArray);
        if (numArray.length % 2 == 0)
            return (numArray[numArray.length/2] + numArray[numArray.length/2 - 1])/2;
        else
            return  numArray[numArray.length/2];
    }

    static long avg(long[] tab){
         long sum = 0;
        for (long element : tab) {
            sum += element;
        }
        return sum / tab.length;
    }


}
