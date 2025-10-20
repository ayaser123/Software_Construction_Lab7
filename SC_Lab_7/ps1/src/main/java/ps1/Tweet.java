package ps1;

import java.util.Date;

public class Tweet {
    private final long id;
    private final String author;
    private final String text;
    private final Date time;

    public Tweet(long id, String author, String text, Date time) {
        this.id = id;
        this.author = author;
        this.text = text;
        this.time = time;
    }

    public long getId() { return id; }
    public String getAuthor() { return author; }
    public String getText() { return text; }
    public Date getTimestamp() { return time; }
}
