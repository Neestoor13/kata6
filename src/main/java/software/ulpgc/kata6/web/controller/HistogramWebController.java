package software.ulpgc.kata6.web.controller;

import io.javalin.http.Context;
import software.ulpgc.kata6.web.adapter.HistogramWebAdapter;

import java.sql.SQLException;

public class HistogramWebController {
    private String from;
    private String to;

    public void getHistogram(Context context) {
        HistogramWebAdapter adapter = new HistogramWebAdapter();

        try {
            getInputParametersFromQuery(context);
            context.json(adapter.getHistogramByInterval(from, to));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void getInputParametersFromQuery(Context context) {
        from = context.queryParam("from");
        to = context.queryParam("to");
    }
}
