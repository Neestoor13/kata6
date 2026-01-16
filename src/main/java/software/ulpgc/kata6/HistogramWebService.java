package software.ulpgc.kata6;

import software.ulpgc.kata6.application.*;
import software.ulpgc.kata6.model.Movie;
import software.ulpgc.kata6.tasks.HistogramBuilder;
import software.ulpgc.kata6.viewmodel.Histogram;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.Stream;

public class HistogramWebService {
    private static File database = new File("movies.db");

    public Histogram histogramByInterval(int fromYear, int toYear) throws SQLException {
        try(Connection connection = openConnection()) {
            importFromRemoteIfRequiredWith(connection);
            Stream<Movie> movies = new DatabaseStore(connection).movies()
                    .filter(m -> m.year() > fromYear)
                    .filter(m -> m.year() < toYear);
            return HistogramBuilder.with(movies)
                    .title("Movies per year")
                    .x("Year")
                    .y("Frequency")
                    .legend("Movies")
                    .build(Movie::year);
        }
    }

    private static void importFromRemoteIfRequiredWith(Connection connection) throws SQLException {
        if(database.length() > 0) return;
        new DatabaseRecorder(connection).put(new RemoteStore(Deserializer::fromTsv).movies());

    }

    private static Connection openConnection() throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath());
        connection.setAutoCommit(false);
        return connection;
    }
}
