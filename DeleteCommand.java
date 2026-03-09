public class DeleteCommand implements Command {

    private Document document;
    private String deletedText;

    public DeleteCommand(Document document) {
        this.document = document;
    }

    @Override
    public void execute() {
        deletedText = document.getText();
        document.update("");
    }

    @Override
    public void undo() {
        document.update(deletedText);
    }

}