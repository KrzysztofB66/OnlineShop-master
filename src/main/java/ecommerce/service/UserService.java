package ecommerce.service;

import ecommerce.domain.Order;
import ecommerce.domain.User;
import ecommerce.dto.request.ChangePasswordRequest;
import ecommerce.dto.request.EditUserRequest;
import ecommerce.dto.request.SearchRequest;
import ecommerce.dto.response.MessageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    User getAuthenticatedUser();

    Page<Order> searchUserOrders(SearchRequest request, Pageable pageable);

    MessageResponse editUserInfo(EditUserRequest request);

    MessageResponse changePassword(ChangePasswordRequest request);
}
