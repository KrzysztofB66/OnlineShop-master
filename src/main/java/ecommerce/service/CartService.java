package ecommerce.service;

import ecommerce.domain.Product;

import java.util.List;

public interface CartService {

    List<Product> getProductsInCart();

    void addProductToCart(Long productId);

    void removeProductFromCart(Long productId);
}
