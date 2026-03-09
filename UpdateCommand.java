public class UpdateCommand implements Command {

    private Document document;
    private String newText;
    private String oldText;

    public UpdateCommand(Document document, String newText) {
        this.document = document;
        this.newText = newText;
    }

    @Override
    public void execute() {
        oldText = document.getText();
        document.update(newText);
    }

    @Override
    public void undo() {
        document.update(oldText);
    }

}