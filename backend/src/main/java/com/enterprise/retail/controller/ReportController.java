package com.enterprise.retail.controller;
import com.enterprise.retail.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/v1/reports") @RequiredArgsConstructor
public class ReportController {
  private final ReportService reportService;
  @GetMapping public ResponseEntity<Map<String,Object>> report(@RequestParam(defaultValue="monthly")String period){return ResponseEntity.ok(reportService.getReport(period));}
  @GetMapping(value="/export",produces="text/csv") public ResponseEntity<String> export(){return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=returns.csv").body(reportService.exportCsv());}
}
