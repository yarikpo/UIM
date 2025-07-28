package com.uim.map.infrastructure;

import com.uim.api.user.domain.core.model.Account;
import com.uim.map.model.AreaCode;
import com.uim.map.model.LayerCode;
import com.uim.map.model.LayerDto;
import com.uim.map.model.Point;
import com.uim.map.model.ReportDto;
import com.uim.map.model.SelectAreaDto;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class Fixtures {

  public static UUID ACCOUNT_ID = UUID.randomUUID();
  public static String AREA_CODE = "AREA_CODE";
  public static String LAYER_CODE = "LAYER_CODE";

  public static Account getAccount() {
    return new Account(
        ACCOUNT_ID,
        "name",
        "surname",
        "email@email.com",
        LocalDateTime.now(),
        LocalDateTime.now(),
        0L);
  }

  public static SelectAreaDto getSelectArea() {
    return new SelectAreaDto(
        List.of(new Point(1.0, 1.0), new Point(1.0, 2.0), new Point(2.0, 1.0)));
  }

  public static LayerDto getLayerDto() {
    Point point1 = new Point(10.5, 20.3);
    Point point2 = new Point(15.0, 25.6);
    Point point3 = new Point(12.0, 5.6);
    List<Point> points = Arrays.asList(point1, point2, point3);

    return new LayerDto()
        .name("Test Layer")
        .description("This is a test layer representing some sample intensity field.")
        .coordinates(points)
        .intensity(0.85);
  }

  public static ReportDto getReportDto() {
    // Create mock AreaCode entries
    AreaCode area1 = new AreaCode(AREA_CODE);

    // Create mock LayerCode entries
    LayerCode layer1 = new LayerCode(LAYER_CODE);

    // Assemble ReportDto
    return new ReportDto().areas(List.of(area1)).layers(List.of(layer1));
  }
}
