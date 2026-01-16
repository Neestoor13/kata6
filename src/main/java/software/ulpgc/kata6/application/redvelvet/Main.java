package software.ulpgc.kata6.application.redvelvet;

import software.ulpgc.kata6.application.Deserializer;
import software.ulpgc.kata6.application.MainFrame;
import software.ulpgc.kata6.application.RemoteStore;
import software.ulpgc.kata6.model.Movie;
import software.ulpgc.kata6.tasks.HistogramBuilder;
import software.ulpgc.kata6.viewmodel.Histogram;

import java.util.stream.Stream;

public class Main {
    static void main(String[] args) {
        Stream<Movie> movies = new RemoteStore(Deserializer::fromTsv).movies()
                .filter(m -> m.year() > 1900)
                .filter(m -> m.year() < 2025)
                .limit(10_000);
        Histogram histogram = HistogramBuilder.with(movies)
                .title("Movies per year")
                .x("Year")
                .y("Frequency")
                .legend("Movies")
                .build(Movie::year);
        MainFrame.create().
                display(histogram)
                .setVisible(true);
    }

}
