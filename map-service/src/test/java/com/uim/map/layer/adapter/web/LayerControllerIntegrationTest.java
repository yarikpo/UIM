package com.uim.map.layer.adapter.web;

import static com.uim.map.infrastructure.Fixtures.getAccount;
import static com.uim.map.infrastructure.Fixtures.getLayerDto;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.uim.map.infrastructure.AbstractIntegrationTest;
import com.uim.map.infrastructure.client.AccountClient;
import com.uim.map.model.LayerResponse;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LayerControllerIntegrationTest extends AbstractIntegrationTest {

  @MockitoBean AccountClient accountClient;

  @Autowired ObjectMapper objectMapper;

  @Test
  @SneakyThrows
  void createLayer_success() {
    doReturn(getAccount()).when(accountClient).getAccountFromSecurityToken(any());

    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/api/v1/layers")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer token")
                .content(objectMapper.writeValueAsString(getLayerDto())))
        .andExpect(status().isCreated());
  }

  @Test
  @SneakyThrows
  void layerWorkflow_success() {
    doReturn(getAccount()).when(accountClient).getAccountFromSecurityToken(any());

    LayerResponse layerResponse =
        objectMapper.readValue(
            mockMvc
                .perform(
                    MockMvcRequestBuilders.post("/api/v1/layers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer token")
                        .content(objectMapper.writeValueAsString(getLayerDto())))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LayerResponse.class);

    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/v1/layers/{id}", layerResponse.getSelf())
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer token")
                .content(""))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.self").value(layerResponse.getSelf()));
  }
}
