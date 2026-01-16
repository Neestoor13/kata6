package software.ulpgc.kata6.web.adapter;

import software.ulpgc.kata6.application.HistogramWebService;
import software.ulpgc.kata6.viewmodel.Histogram;
import software.ulpgc.kata6.web.dto.HistogramWebDto;

import java.sql.SQLException;

public class HistogramWebAdapter {
    private int fromYear;
    private int toYear;

    public HistogramWebDto getHistogramByInterval(String from, String to) throws SQLException {
        HistogramWebService service = new HistogramWebService();

        parseInputValuesToInt(from, to);
        Histogram histogram = service.histogramByInterval(fromYear, toYear);
        return HistogramWebDto.of(histogram);
        }

    private void parseInputValuesToInt(String from, String to) {
        fromYear = parseToIntOrDefaultValue(from, 1990);
        toYear = parseToIntOrDefaultValue(to, 2025);
    }

    private int parseToIntOrDefaultValue(String inputValue, int defaultValue) {
        try {
            return Integer.parseInt(inputValue);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
