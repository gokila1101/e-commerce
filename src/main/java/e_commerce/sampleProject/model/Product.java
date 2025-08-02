package e_commerce.sampleProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Product {

    @Id
    @GeneratedValue
    private long id;
    private String prodName;
    private String desc;
    private BigDecimal price;
    private boolean available;

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", prodName='" + prodName + '\'' +
                ", desc='" + desc + '\'' +
                ", price=" + price +
                ", available=" + available +
                '}';
    }
}
