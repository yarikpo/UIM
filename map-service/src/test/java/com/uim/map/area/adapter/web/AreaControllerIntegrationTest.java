package com.uim.map.area.adapter.web;

import static com.uim.map.infrastructure.Fixtures.getAccount;
import static com.uim.map.infrastructure.Fixtures.getSelectArea;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.uim.api.area.domain.core.model.AreaStatus;
import com.uim.map.area.adapter.persistence.entity.AreaEntity;
import com.uim.map.area.adapter.persistence.repository.AreaRepository;
import com.uim.map.infrastructure.AbstractIntegrationTest;
import com.uim.map.infrastructure.client.AccountClient;
import com.uim.map.model.AreaResponse;
import feign.FeignException;
import java.util.Optional;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class AreaControllerIntegrationTest extends AbstractIntegrationTest {

  @MockitoBean AccountClient accountClient;

  @MockitoBean AreaRepository areaRepository;

  @Autowired ObjectMapper objectMapper;

  @Test
  @SneakyThrows
  void initializeArea_success() {
    doReturn(getAccount()).when(accountClient).getAccountFromSecurityToken(any());

    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/api/v1/area")
                .contentType(MediaType.ALL_VALUE)
                .header("Authorization", "Bearer token")
                .content(""))
        .andExpect(status().isCreated());

    verify(areaRepository).save(any());
  }

  @Test
  @SneakyThrows
  void initializeArea_unauthorized() {
    doThrow(FeignException.class).when(accountClient).getAccountFromSecurityToken(any());

    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/api/v1/area")
                .contentType(MediaType.ALL_VALUE)
                .content(""))
        .andExpect(status().isUnauthorized());
  }

  @Test
  @SneakyThrows
  void areaFlow_success() {
    doReturn(getAccount()).when(accountClient).getAccountFromSecurityToken(any());
    when(areaRepository.save(any(AreaEntity.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    AreaResponse area = createArea();
    AreaEntity areaEntity =
        AreaEntity.builder()
            .self(area.getSelf().toString())
            .userId(area.getUserId().toString())
            .status(AreaStatus.CREATED)
            .build();
    doReturn(Optional.of(areaEntity)).when(areaRepository).findById(area.getSelf().toString());

    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/v1/area/{id}", area.getSelf()))
        .andExpect(status().isOk());

    mockMvc
        .perform(
            MockMvcRequestBuilders.patch("/api/v1/area/{id}/select-area", area.getSelf())
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(getSelectArea())))
        .andExpect(status().isOk())
        .andExpect(content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(jsonPath("$.self").value(area.getSelf().toString()))
        .andExpect(jsonPath("$.status").value(AreaStatus.AREA_SELECTED.toString()));
  }

  @SneakyThrows
  private AreaResponse createArea() {
    return objectMapper.readValue(
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/api/v1/area")
                    .contentType(MediaType.ALL_VALUE)
                    .header("Authorization", "Bearer token")
                    .content(""))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString(),
        AreaResponse.class);
  }
}
