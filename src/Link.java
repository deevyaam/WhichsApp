public class Link extends Message {
    private String url;

    public Link(Contact sender, Contact receiver, String content, String url) {
        super(sender, receiver, content);
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String toString() {
        return super.toString() + " [Link: " + url + "]";
    }
}