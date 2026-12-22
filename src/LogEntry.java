import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogEntry {
    static final DateTimeFormatter FORMATTER=DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");

    private final LocalDateTime timestamp;
    private final LogLevel level;
    private final String message;

    public LogEntry(LocalDateTime timestamp,LogLevel level,String message){
        this.timestamp=timestamp;
        this.level=level;
        this.message=message;
    }

    public LocalDateTime getTimestamp(){
        return (this.timestamp);
    }

    public LogLevel getLevel(){
        return (this.level);
    }

    public String getMessage(){
        return(this.message);
    }

    @Override
    public String toString(){

        return timestamp.format(FORMATTER)+" "+level+" "+message;
    }

}
