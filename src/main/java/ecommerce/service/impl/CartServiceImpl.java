package ecommerce.service.impl;

import ecommerce.domain.Product;
import ecommerce.domain.User;
import ecommerce.repository.ProductRepository;
import ecommerce.service.CartService;
import ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final UserService userService;
    private final ProductRepository productRepository;

    @Override
    public List<Product> getProductsInCart() {
        User user = userService.getAuthenticatedUser();
        return user.getProductList();
    }

    @Override
    @Transactional
    public void addProductToCart(Long productId) {
        User user = userService.getAuthenticatedUser();
        Product product = productRepository.getOne(productId);
        user.getProductList().add(product);
    }

    @Override
    @Transactional
    public void removeProductFromCart(Long productId) {
        User user = userService.getAuthenticatedUser();
        Product product = productRepository.getOne(productId);
        user.getProductList().remove(product);
    }
}
