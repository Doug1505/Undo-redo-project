 class Document {

    private String text = "";

    public void add(String word) {
        text += word + " ";
    }

    public void deleteLast(int length) {
        if (text.length() >= length) {
            text = text.substring(0, text.length() - length);
        }
    }

    public void update(String newText) {
        text = newText;
    }

    public String getText() {
        return text;
    }

}