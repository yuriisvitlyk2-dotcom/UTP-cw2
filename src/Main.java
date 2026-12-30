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
}
