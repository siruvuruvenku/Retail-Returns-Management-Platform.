package com.enterprise.retail.service;
import java.util.Map;
public interface ReportService {Map<String,Object> getReport(String period);String exportCsv();}
