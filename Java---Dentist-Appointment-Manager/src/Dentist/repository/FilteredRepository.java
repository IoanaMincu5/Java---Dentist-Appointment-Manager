package repository;
import domain.AbstractFilter;
import domain.IdentifiableEntity;
import java.util.Collection;
import java.util.stream.Collectors;

public class FilteredRepository <T extends IdentifiableEntity<ID>,ID> implements IRepository<T,ID> {
    private IRepository<T,ID> repository;
    private AbstractFilter<T> filter;
    public FilteredRepository(IRepository<T,ID> repository, AbstractFilter<T> filter) {
        this.repository = repository;
        this.filter = filter;
    }

    @Override
    public T add(T entity) {
        return repository.add(entity);
    }

    @Override
    public boolean delete(int id) {
        return  repository.delete(id);
    }

    @Override
    public void update(T entity) {
        repository.update(entity);
    }

    @Override
    public Collection<T> getAll() {
        return repository.getAll().stream()
                .filter(filter::accept)
                .collect(Collectors.toList());
    }

    @Override
    public T getById(int id) {
        return repository.getById(id);
    }

    @Override
    public int getSize() {
        return Math.toIntExact(repository.getAll().stream().filter(filter::accept).count());
    }

}
