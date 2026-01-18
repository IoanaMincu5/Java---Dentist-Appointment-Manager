package service.undo;

import java.util.Stack;

public class UndoRedoManager {
    private final Stack<IAction> undoStack = new Stack<>();
    private final Stack<IAction> redoStack = new Stack<>();

    public void addAction(IAction action) {
        undoStack.push(action);
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            IAction action = undoStack.pop();
            action.executeUndo();
            redoStack.push(action);
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            IAction action = redoStack.pop();
            action.executeRedo();
            undoStack.push(action);
        }
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}