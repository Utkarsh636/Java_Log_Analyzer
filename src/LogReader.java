import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.format.DateTimeParseException;
import java.io.IOException;
import java.util.HashMap;
import java.util.ArrayList ;

public class LogReader {

    public static void main(String[] args) {

        String filePath = "log/application.log";

        ArrayList<LogEntry> logEntries =new ArrayList<>();



        int linenumber = 0;
        HashMap<LogLevel, Integer> count = new HashMap<>();


        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                linenumber++;

                if(line.isBlank()){continue;}

                try{
                    LogEntry entry=LogParser.parse(line);
                    logEntries.add(entry);
                }
                catch(IllegalArgumentException | DateTimeParseException e){
                    System.err.println("skipping line "+linenumber+"-"+e.getMessage());


                }
            }

        }
        catch(FileNotFoundException e){
            System.err.println("File not found- "+ filePath);
            return;
        }
        catch(IOException e){
            System.err.println("Could not read the log "+e.getMessage());
            return;
        }

        for (LogEntry entry : logEntries) {

            System.out.println(entry);

            LogLevel level = entry.getLevel();

            count.put(level, count.getOrDefault(level, 0) + 1);
        }
        int total = logEntries.size();

        int errors = count.getOrDefault(LogLevel.ERROR, 0);

        double errPercent = total == 0
                ? 0.0
                : errors * 100.0 / total;

        System.out.println("Total logs = " + total);

        System.out.println(
                "INFO = " + count.getOrDefault(LogLevel.INFO, 0)
        );

        System.out.println(
                "WARN = " + count.getOrDefault(LogLevel.WARN, 0)
        );

        System.out.println("ERROR = " + errors);

        System.out.printf("Error rate = %.2f%%%n", errPercent);


    }
}
