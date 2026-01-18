package repository;
import domain.IdentifiableEntity;
import exception.ServiceException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Repository<T extends IdentifiableEntity<Integer>> implements IRepository<T,Integer> {
    protected Map<Integer,T> elements = new HashMap<>();
    protected int id=0;


    @Override
    public T add(T entity) {
        if (entity.getID() == null || (Integer) entity.getID() == 0) {
            entity.setID(this.id++);
        }

        if (elements.containsKey(entity.getID())) {}

        if ((Integer) entity.getID() >= this.id) {
            this.id = (Integer) entity.getID() + 1;
        }
        elements.put(entity.getID(), entity);
        return entity;
    }

    @Override
    public boolean delete(int id) {
        if(elements.containsKey(id)) {
            elements.remove(id);
            return true;
        }
        throw new ServiceException("Error: Entity with ID " + id + " not found, cannot delete.");
    }

    @Override
    public void update(T updatedEntity) {
        if (!elements.containsKey(updatedEntity.getID())) {
            throw new ServiceException("Error: Entity with ID " + updatedEntity.getID() + " not found, cannot update.");
        }
        elements.put(updatedEntity.getID(), updatedEntity);
    }

    @Override
    public int getSize(){
        return elements.size();
    }

    @Override
    public Collection<T> getAll(){
        return elements.values();
    }

    @Override
    public T getById(int id) {
        if(elements.containsKey(id)) {
        return elements.get(id);
        }
        throw new ServiceException("Error: Entity with ID " + id + " not found.");
    }

}