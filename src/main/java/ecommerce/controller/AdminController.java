package ecommerce.controller;

import ecommerce.constants.Pages;
import ecommerce.constants.PathConstants;
import ecommerce.dto.request.ProductRequest;
import ecommerce.dto.request.SearchRequest;
import ecommerce.dto.response.UserInfoResponse;
import ecommerce.service.AdminService;
import ecommerce.utils.ControllerUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping(PathConstants.ADMIN)
@PreAuthorize("hasAuthority('ADMIN')")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final ControllerUtils controllerUtils;

    @GetMapping("/products")
    public String getProducts(Pageable pageable, Model model) {
        controllerUtils.addPagination(model, adminService.getProducts(pageable));
        return Pages.ADMIN_PRODUCTS;
    }

    @GetMapping("/perfumes/search")
    public String searchPerfumes(SearchRequest request, Pageable pageable, Model model) {
        controllerUtils.addPagination(request, model, adminService.searchProducts(request, pageable));
        return Pages.ADMIN_PRODUCTS;
    }

    @GetMapping("/users")
    public String getUsers(Pageable pageable, Model model) {
        controllerUtils.addPagination(model, adminService.getUsers(pageable));
        return Pages.ADMIN_ALL_USERS;
    }

    @GetMapping("/users/search")
    public String searchUsers(SearchRequest request, Pageable pageable, Model model) {
        controllerUtils.addPagination(request, model, adminService.searchUsers(request, pageable));
        return Pages.ADMIN_ALL_USERS;
    }

    @GetMapping("/order/{orderId}")
    public String getOrder(@PathVariable Long orderId, Model model) {
        model.addAttribute("order", adminService.getOrder(orderId));
        return Pages.ORDER;
    }

    @GetMapping("/orders")
    public String getOrders(Pageable pageable, Model model) {
        controllerUtils.addPagination(model, adminService.getOrders(pageable));
        return Pages.ORDERS;
    }

    @GetMapping("/orders/search")
    public String searchOrders(SearchRequest request, Pageable pageable, Model model) {
        controllerUtils.addPagination(request, model, adminService.searchOrders(request, pageable));
        return Pages.ORDERS;
    }

    @GetMapping("/perfume/{perfumeId}")
    public String getPerfume(@PathVariable Long perfumeId, Model model) {
        model.addAttribute("perfume", adminService.getProductById(perfumeId));
        return Pages.ADMIN_EDIT_PRODUCT;
    }

    @PostMapping("/edit/perfume")
    public String editPerfume(@Valid ProductRequest perfume, BindingResult bindingResult, Model model,
                              @RequestParam("file") MultipartFile file, RedirectAttributes attributes) {
        if (controllerUtils.validateInputFields(bindingResult, model, "perfume", perfume)) {
            return Pages.ADMIN_EDIT_PRODUCT;
        }
        return controllerUtils.setAlertFlashMessage(attributes, "/admin/perfumes", adminService.editProduct(perfume, file));
    }

    @GetMapping("/add/perfume")
    public String addPerfume() {
        return Pages.ADMIN_ADD_PRODUCT;
    }

    @PostMapping("/add/perfume")
    public String addPerfume(@Valid ProductRequest perfume, BindingResult bindingResult, Model model,
                             @RequestParam("file") MultipartFile file, RedirectAttributes attributes) {
        if (controllerUtils.validateInputFields(bindingResult, model, "perfume", perfume)) {
            return Pages.ADMIN_ADD_PRODUCT;
        }
        return controllerUtils.setAlertFlashMessage(attributes, "/admin/perfumes", adminService.addProduct(perfume, file));
    }

    @GetMapping("/user/{userId}")
    public String getUserById(@PathVariable Long userId, Model model, Pageable pageable) {
        UserInfoResponse userResponse = adminService.getUserById(userId, pageable);
        model.addAttribute("user", userResponse.getUser());
        controllerUtils.addPagination(model, userResponse.getOrders());
        return Pages.ADMIN_USER_DETAIL;
    }
}
