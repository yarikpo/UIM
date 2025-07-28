package com.uim.map.report.adapter.web;

import static com.uim.map.infrastructure.Fixtures.getAccount;
import static com.uim.map.infrastructure.Fixtures.getLayerDto;
import static com.uim.map.infrastructure.Fixtures.getSelectArea;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.uim.api.infrastructure.calculation.domain.core.model.CalculatedReport;
import com.uim.map.infrastructure.AbstractIntegrationTest;
import com.uim.map.infrastructure.client.AccountClient;
import com.uim.map.model.AreaCode;
import com.uim.map.model.AreaResponse;
import com.uim.map.model.LayerCode;
import com.uim.map.model.LayerResponse;
import com.uim.map.model.PdfInitializationDto;
import com.uim.map.model.ReportDto;
import com.uim.map.model.ReportResponse;
import com.uim.map.report.domain.application.port.spi.EventPublisher;
import java.util.List;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ReportControllerIntegrationTest extends AbstractIntegrationTest {

  @MockitoBean AccountClient accountClient;

  @MockitoBean EventPublisher<CalculatedReport> eventPublisher;

  @Autowired ObjectMapper objectMapper;

  @Test
  @SneakyThrows
  void createReport_success() {
    doReturn(getAccount()).when(accountClient).getAccountFromSecurityToken(any());

    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/api/v1/report")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer token")
                .content("{}"))
        .andExpect(status().isCreated());
  }

  @Test
  @SneakyThrows
  void initiatePdfGenerationWorkflow_success() {
    doReturn(getAccount()).when(accountClient).getAccountFromSecurityToken(any());

    // create layer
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

    // create area
    AreaResponse areaResponse =
        objectMapper.readValue(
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

    // populate area with coordinates
    areaResponse =
        objectMapper.readValue(
            mockMvc
                .perform(
                    MockMvcRequestBuilders.patch(
                            "/api/v1/area/{id}/select-area", areaResponse.getSelf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(getSelectArea())))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AreaResponse.class);

    ReportDto report = new ReportDto();
    report.setAreas(List.of(new AreaCode(areaResponse.getSelf().toString())));
    // create report
    ReportResponse reportResponse =
        objectMapper.readValue(
            mockMvc
                .perform(
                    MockMvcRequestBuilders.post("/api/v1/report")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer token")
                        .content(objectMapper.writeValueAsString(report)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ReportResponse.class);

    report.setLayers(List.of(new LayerCode(layerResponse.getSelf().toString())));
    // populate layer with areas and layers
    reportResponse =
        objectMapper.readValue(
            mockMvc
                .perform(
                    MockMvcRequestBuilders.put("/api/v1/report/{id}", reportResponse.getSelf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer token")
                        .content(objectMapper.writeValueAsString(report)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ReportResponse.class);

    // run pdf generation
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/api/v1/report/{id}/initiate", reportResponse.getSelf())
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer token")
                .content(
                    objectMapper.writeValueAsString(
                        new PdfInitializationDto(PdfInitializationDto.TypeEnum.ONE_PAGE))))
        .andExpect(status().isAccepted());
  }
}
