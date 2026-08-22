package co.edu.unipiloto.mymessenger;

public class ChatMessage {
    public String sender;
    public String text;
    public long timestamp;

    public ChatMessage(String sender, String text, long timestamp) {
        this.sender = sender;
        this.text = text;
        this.timestamp = timestamp;
    }
}