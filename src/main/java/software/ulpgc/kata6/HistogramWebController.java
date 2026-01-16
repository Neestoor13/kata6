package software.ulpgc.kata6;

import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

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
