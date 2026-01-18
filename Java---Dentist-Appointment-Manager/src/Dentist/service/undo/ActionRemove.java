package service.undo;

import domain.IdentifiableEntity;
import repository.IRepository;

public class ActionRemove<T extends IdentifiableEntity<Integer>> implements IAction {
    private final IRepository<T, Integer> repository;
    private final T deletedEntity;

    public ActionRemove(IRepository<T, Integer> repository, T deletedEntity) {
        this.repository = repository;
        this.deletedEntity = deletedEntity;
    }

    @Override
    public void executeUndo() {
        repository.add(deletedEntity);
    }

    @Override
    public void executeRedo() {
        repository.delete(deletedEntity.getID());
    }
}