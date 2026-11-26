public class Image extends Message {
    private String imageUrl;

    public Image(Contact sender, Contact receiver, String content, String imageUrl) {
        super(sender, receiver, content);
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public String toString() {
        return super.toString() + " [Image: " + imageUrl + "]";
    }
}