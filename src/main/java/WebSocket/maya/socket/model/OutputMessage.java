package WebSocket.maya.socket.model;


public class OutputMessage {

    private String sender;
    private String content;
    private String time;

    public OutputMessage(String sender, String content, String time) {
        this.sender = sender;
        this.content = content;
        this.time = time;
    }

    public String getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public String getTime() {
        return time;
    }
}
