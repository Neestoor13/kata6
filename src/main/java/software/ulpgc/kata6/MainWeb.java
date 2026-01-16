package software.ulpgc.kata6;

import io.javalin.Javalin;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

public class MainWeb {
    static void main(String[] args) {
        HistogramWebController controller = new HistogramWebController();

        Javalin app = Javalin.create();
        app.get("/", MainWeb::getWorkingInfo);
        app.get("/histogram", controller::getHistogram);
        app.start(8080);
    }

    private static void getWorkingInfo(Context context) {
        context.result("Utilice /histogram y los parametros from y to para obtener el histograma deseado");
    }
}
