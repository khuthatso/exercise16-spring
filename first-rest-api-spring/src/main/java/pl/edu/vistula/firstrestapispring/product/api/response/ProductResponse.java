package pl.edu.vistula.firstrestapispring.product.api.response;

public class ProductResponse {

    private final Long id;
    private final String name;

    public ProductResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // getters are required, otherwise Jackson cannot serialize the object to JSON
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
