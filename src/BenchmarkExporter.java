import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class BenchmarkExporter {
    public static void exportCsv(String filePath, int n, int warmup, long[] extTimes, long[] runTimes) {
        int count = Math.min(extTimes.length, runTimes.length);
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filePath, StandardCharsets.UTF_8))) {
            writer.write("N,WARMUP,iteration,extTimes_ns,runTimes_ns");
            writer.newLine();
            for (int i = 0; i < count; i++) {
                writer.write(n + "," + warmup + "," + i + "," + extTimes[i] + "," + runTimes[i]);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи CSV: " + filePath, e);
        }
    }
}