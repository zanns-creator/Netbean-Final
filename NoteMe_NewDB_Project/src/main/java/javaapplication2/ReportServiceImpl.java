package javaapplication2;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportServiceImpl implements ReportService {

    @Override
    public void cetakLaporanCatatan(String username, List<Note> notes) {
        try {
            InputStream reportStream = getClass().getResourceAsStream("/reports/notes_report.jrxml");
            if (reportStream == null) {
                throw new RuntimeException("Template laporan JRXML tidak ditemukan!");
            }
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("REPORT_TITLE", "LAPORAN DAFTAR CATATAN NOTEME");
            parameters.put("USERNAME", username);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(notes);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            JasperViewer.viewReport(jasperPrint, false);
        } catch (Exception e) {
            throw new RuntimeException("Gagal mencetak laporan JasperReports: " + e.getMessage(), e);
        }
    }
}
