package service.undo;

import domain.IdentifiableEntity;
import repository.IRepository;

public class ActionAdd<T extends IdentifiableEntity<Integer>> implements IAction {
    private final IRepository<T, Integer> repository;
    private final T addedEntity;

    public ActionAdd(IRepository<T, Integer> repository, T addedEntity) {
        this.repository = repository;
        this.addedEntity = addedEntity;
    }

    @Override
    public void executeUndo() {
        repository.delete(addedEntity.getID());
    }

    @Override
    public void executeRedo() {
        repository.add(addedEntity);
    }
}