package service.undo;

public interface IAction {
    void executeUndo();
    void executeRedo();
}