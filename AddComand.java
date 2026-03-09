 class AddCommand implements Command {

    private Document document;
    private String word;

    public AddCommand(Document document, String word) {
        this.document = document;
        this.word = word;
    }

    @Override
    public void execute() {
        document.add(word);
    }

    @Override
    public void undo() {
        document.deleteLast(word.length() + 1);
    }

}