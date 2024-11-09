package ecommerce.controller;

import ecommerce.constants.ErrorMessage;
import ecommerce.constants.Pages;
import ecommerce.constants.PathConstants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static ecommerce.util.TestConstants.*;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource("/application-test.properties")
@Sql(value = {"/sql/create-products-before.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(value = {"/sql/create-products-after.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("[200] GET /product/1 - Get Products")
    public void getProductById() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT + "/{perfumeId}", PERFUME_ID))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCT))
                .andExpect(model().attribute("product", hasProperty("id", is(PERFUME_ID))))
                .andExpect(model().attribute("product", hasProperty("productTitle", is(PERFUME_TITLE))))
                .andExpect(model().attribute("product", hasProperty("manufacturer", is(PERFUMER))))
                .andExpect(model().attribute("product", hasProperty("year", is(YEAR))))
                .andExpect(model().attribute("product", hasProperty("country", is(COUNTRY))))
                .andExpect(model().attribute("product", hasProperty("filename", is(FILENAME))))
                .andExpect(model().attribute("product", hasProperty("price", is(PRICE))))
                .andExpect(model().attribute("product", hasProperty("volume", is(VOLUME))))
                .andExpect(model().attribute("product", hasProperty("type", is(TYPE))));
    }

    @Test
    @DisplayName("[404] GET /product/111 - Get Product By Id NotFound")
    public void getProductById_NotFound() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT + "/{perfumeId}", 111))
                .andExpect(status().isNotFound())
                .andExpect(status().reason(ErrorMessage.PERFUME_NOT_FOUND));
    }

    @Test
    @DisplayName("[200] GET /product - Get products By Filter Params")
    public void getProductsByFilterParams() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(12))));
    }

    @Test
    @DisplayName("[200] GET /perfume - Get Perfumes By Filter Params: perfumers")
    public void getProductsByFilterParams_Perfumers() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT)
                        .param("perfumers", "Creed"))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(7))));
    }

    @Test
    @DisplayName("[200] GET /perfume - Get Perfumes By Filter Params: perfumers, genders")
    public void getProductsByFilterParams_PerfumersAndGenders() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT)
                        .param("perfumers", "Creed")
                        .param("genders", "male"))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(3))));
    }

    @Test
    @DisplayName("[200] GET /perfume - Get Perfumes By Filter Params: perfumers, genders, price")
    public void getPerfumesByFilterParams_PerfumersAndGendersAndPrice() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT)
                        .param("perfumers", "Creed", "Dior")
                        .param("genders", "male")
                        .param("price", "60"))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(5))));
    }

    @Test
    @DisplayName("[200] GET /perfume/search - Search Perfumes By Perfumer")
    public void searchProducts_ByPerfumer() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT + "/search")
                        .param("searchType", "perfumer")
                        .param("text", "Creed"))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(7))));
    }

    @Test
    @DisplayName("[200] GET /perfume/search - Search Perfumes By Country")
    public void searchProducts_ByCountry() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT + "/search")
                        .param("searchType", "country")
                        .param("text", "Spain"))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(2))));
    }

    @Test
    @DisplayName("[200] GET /perfume/search - Search Perfumes By Perfume Title")
    public void searchProducts_PerfumeTitle() throws Exception {
        mockMvc.perform(get(PathConstants.PRODUCT + "/search")
                        .param("searchType", "perfumeTitle")
                        .param("text", "Aventus"))
                .andExpect(status().isOk())
                .andExpect(view().name(Pages.PRODUCTS))
                .andExpect(model().attribute("page", hasProperty("content", hasSize(2))));
    }
}
