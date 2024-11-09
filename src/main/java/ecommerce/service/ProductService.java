package ecommerce.service;

import ecommerce.domain.Product;
import ecommerce.dto.request.SearchRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    Product getProductById(Long perfumeId);

    List<Product> getPopularProducts();

    Page<Product> getProductsByFilterParams(SearchRequest searchRequest, Pageable pageable);

    Page<Product> searchProducts(SearchRequest searchRequest, Pageable pageable);
}
