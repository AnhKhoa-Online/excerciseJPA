package murach.data;

import javax.persistence.Persistence;
import javax.persistence.EntityManagerFactory;
import java.util.HashMap;
import java.util.Map;

public final class DBUtil {
    private static final String PERSISTENCE_UNIT = "emailListPU";
    private static final EntityManagerFactory EMF = createEntityManagerFactory();

    private DBUtil() {
    }

    public static EntityManagerFactory getEmFactory() {
        return EMF;
    }

    private static EntityManagerFactory createEntityManagerFactory() {
        Map<String, Object> properties = new HashMap<>();
        String host = requiredEnvironmentVariable("DB_HOST");
        String port = environmentVariableOrDefault("DB_PORT", "5432");
        String database = requiredEnvironmentVariable("DB_NAME");
        String sslMode = environmentVariableOrDefault("DB_SSLMODE", "prefer");

        String jdbcUrl = "jdbc:postgresql://" + host + ":" + port + "/"
                + database + "?sslmode=" + sslMode;

        properties.put("javax.persistence.jdbc.driver", "org.postgresql.Driver");
        properties.put("javax.persistence.jdbc.url", jdbcUrl);
        properties.put("javax.persistence.jdbc.user", requiredEnvironmentVariable("DB_USER"));
        properties.put("javax.persistence.jdbc.password", requiredEnvironmentVariable("DB_PASSWORD"));

        return Persistence.createEntityManagerFactory(PERSISTENCE_UNIT, properties);
    }

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Required environment variable is not set: " + name);
        }
        return value.trim();
    }

    private static String environmentVariableOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value.trim();
    }
}
