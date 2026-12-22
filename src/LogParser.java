import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class LogParser {
    private  static final DateTimeFormatter FORMATTER = LogEntry.FORMATTER.withResolverStyle(ResolverStyle.STRICT);

    public static LogEntry parse(String line){

        String[] parts=line.strip().split("\\s+",4);

        if(parts.length != 4){
            throw new IllegalArgumentException("Invalid log line: " + line);
        }

        LogLevel level=LogLevel.valueOf(parts[2]);

        LocalDateTime dateTime = LocalDateTime.parse(parts[0] + " " + parts[1], FORMATTER);

        String message=parts[3];

        LogEntry entry=new LogEntry(dateTime,level,message);
        return entry;
    }
}
