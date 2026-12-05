package pl.edu.vistula.firstrestapispring.product.repository;

import pl.edu.vistula.firstrestapispring.product.domain.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The first version of the repository (Task 2.A - 2.F): a HashMap pretending to be a database.
 * It is NOT annotated with @Repository any more, so Spring ignores it. Kept only for reference.
 */
public class OldProductRepository {

    protected final Map<Long, Product> map = new HashMap<>();
    protected long counter = 1;

    public Product save(Product entity) {
        setId(entity);
        return entity;
    }

    private Product setId(Product entity) {
        if (entity.getId() != null) {
            map.put(entity.getId(), entity);   // has id -> update
        } else {
            entity.setId(counter);             // no id -> create
            map.put(counter, entity);
            counter++;
        }
        return entity;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(map.values());
    }

    public void deleteById(Long id) {
        map.remove(id);
    }
}
