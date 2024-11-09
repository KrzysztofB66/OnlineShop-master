package ecommerce.controller;

import ecommerce.constants.Pages;
import ecommerce.constants.PathConstants;
import ecommerce.dto.request.SearchRequest;
import ecommerce.service.ProductService;
import ecommerce.utils.ControllerUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping(PathConstants.PRODUCT)
public class ProductController {

    private final ProductService productService;
    private final ControllerUtils controllerUtils;

    @GetMapping("/{productID}")
    public String getProductById(@PathVariable Long productID, Model model) {
        model.addAttribute("product", productService.getProductById(productID));
        return Pages.PRODUCT;
    }

    @GetMapping
    public String getProductsByFilterParams(SearchRequest request, Model model, Pageable pageable) {
        controllerUtils.addPagination(request, model, productService.getProductsByFilterParams(request, pageable));
        return Pages.PRODUCTS;
    }

    @GetMapping("/search")
    public String searchProducts(SearchRequest request, Model model, Pageable pageable) {
        controllerUtils.addPagination(request, model, productService.searchProducts(request, pageable));
        return Pages.PRODUCTS;
    }
}
