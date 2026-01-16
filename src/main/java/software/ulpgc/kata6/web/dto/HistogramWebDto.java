package software.ulpgc.kata6.web.dto;

import software.ulpgc.kata6.viewmodel.Histogram;

import java.util.HashMap;
import java.util.Map;

public class HistogramWebDto {
    public String title;
    public String x;
    public String y;
    public String legend;
    public Map<Integer, Integer> values;

    public static HistogramWebDto of(Histogram histogram) {
        HistogramWebDto dto = new HistogramWebDto();

        dto.title = histogram.title();
        dto.x = histogram.x();
        dto.y = histogram.y();
        dto.legend = histogram.legend();

        Map<Integer, Integer> map = new HashMap<>();
        histogram.forEach(bin -> map.put(bin, histogram.count(bin)));
        dto.values = map;

        return dto;
    }
}
