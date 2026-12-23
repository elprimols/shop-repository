package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {
    ShopRepository repository = new ShopRepository();

    Product product1 = new Product(1, "Телефон", 30000);
    Product product2 = new Product(2, "Ноутбук", 70000);
    Product product3 = new Product(3, "Наушники", 5000);

    @Test
    public void shouldRemoveExistingProduct() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        repository.removeById(2);

        Product[] expected = {product1, product3};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionWhenRemovingNonExistingProduct() {
        repository.add(product1);

        Assertions.assertThrows(NotFoundException.class, () -> {
            repository.removeById(999);
        });

        Assertions.assertArrayEquals(
                new Product[]{product1}, repository.findAll());
    }

    @Test
    public void shouldAddProduct() {
        repository.add(product1);
        repository.add(product2);

        Product[] expected = {product1, product2};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionWhenAddingDuplicateId() {
        repository.add(product1);

        Product duplicate = new Product(1, "Планшет", 25000);

        Assertions.assertThrows(AlreadyExistsException.class, () -> {
            repository.add(duplicate);
        });

        Assertions.assertArrayEquals(
                new Product[]{product1}, repository.findAll());
    }
}