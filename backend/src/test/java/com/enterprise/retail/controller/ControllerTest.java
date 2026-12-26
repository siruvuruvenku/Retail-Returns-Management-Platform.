package com.enterprise.retail.controller;
import com.enterprise.retail.RetailReturnsApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(classes=RetailReturnsApplication.class)
@AutoConfigureMockMvc
class ControllerTest {
  @Autowired MockMvc mvc;
  @Test void tenantIsRequiredForInventory() throws Exception{
    mvc.perform(get("/api/v1/inventory")).andExpect(status().isBadRequest());
  }
  @Test void tenantIsolatedInventoryQuery() throws Exception{
    mvc.perform(get("/api/v1/inventory").header("X-Tenant-ID","NORTH")).andExpect(status().isOk());
  }
  @Test void loginCreatesToken() throws Exception{
    mvc.perform(post("/api/v1/auth/login").contentType("application/json").content("{\"username\":\"admin\",\"password\":\"admin\",\"tenant\":\"NORTH\"}")).andExpect(status().isOk()).andExpect(jsonPath("$.token").isNotEmpty());
  }
}
