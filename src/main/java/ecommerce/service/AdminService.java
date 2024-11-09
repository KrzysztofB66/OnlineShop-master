package ecommerce.service;

import ecommerce.domain.Order;
import ecommerce.domain.Product;
import ecommerce.domain.User;
import ecommerce.dto.request.ProductRequest;
import ecommerce.dto.request.SearchRequest;
import ecommerce.dto.response.MessageResponse;
import ecommerce.dto.response.UserInfoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface AdminService {

    Page<Product> getProducts(Pageable pageable);

    Page<Product> searchProducts(SearchRequest request, Pageable pageable);

    Page<User> getUsers(Pageable pageable);

    Page<User> searchUsers(SearchRequest request, Pageable pageable);

    Order getOrder(Long orderId);

    Page<Order> getOrders(Pageable pageable);

    Page<Order> searchOrders(SearchRequest request, Pageable pageable);

    Product getProductById(Long productId);

    MessageResponse editProduct(ProductRequest productRequest, MultipartFile file);

    MessageResponse addProduct(ProductRequest productRequest, MultipartFile file);

    UserInfoResponse getUserById(Long userId, Pageable pageable);
}
