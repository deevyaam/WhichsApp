public abstract class Message {
    private Contact sender;
    private Contact receiver;
    private String content;

    public Message(Contact sender, Contact receiver, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
    }

    public Contact getSender() {
        return sender;
    }

    public Contact getReceiver() {
        return receiver;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "From: " + sender.getfName() + " To: " + receiver.getfName() + " - " + content;
    }
}