package service.undo;

import domain.IdentifiableEntity;
import repository.IRepository;

public class ActionUpdate<T extends IdentifiableEntity<Integer>> implements IAction {
    private final IRepository<T, Integer> repository;
    private final T oldEntity;
    private final T newEntity;

    public ActionUpdate(IRepository<T, Integer> repository, T oldEntity, T newEntity) {
        this.repository = repository;
        this.oldEntity = oldEntity;
        this.newEntity = newEntity;
    }

    @Override
    public void executeUndo() {
        repository.update(oldEntity);
    }

    @Override
    public void executeRedo() {
        repository.update(newEntity);
    }
}