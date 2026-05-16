package com.example.demo;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    // 1) Кладём в кэш результат по ключу = id (по умолчанию)
    @Cacheable(cacheNames = "products", key = "#id")
    public Product getById(Long id) {
        // имитация долгого запроса (БД/HTTP)
        sleep(500);
        return new Product(id, "Product-" + id);
    }

    // 2) Обновляем значение в кэше (и возвращаем новое)
    @CachePut(cacheNames = "products", key = "#product.id")
    public Product update(Product product) {
        // тут обычно сохранение в БД
        return product;
    }

    // 3) Удаляем конкретный ключ из кэша
    @CacheEvict(cacheNames = "products", key = "#id")
    public void delete(Long id) {
        // тут обычно удаление из БД
    }

    // 4) Очистить весь кэш
    @CacheEvict(cacheNames = "products", allEntries = true)
    public void clearCache() {
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
