package org.example;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.sql.SQLException;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserTableCreator {
    private final DataSource dataSource;
    private final ResourceLoader resourceLoader;

    void createTable() throws IOException {
        final var sql = resourceLoader.getResource("classpath:db/table.sql")
                .getContentAsString(Charset.defaultCharset());

        try (final var conn = dataSource.getConnection();
             final var stmt = conn.prepareStatement(sql)
        ) {
            stmt.execute();
        } catch (SQLException e) {
            log.error("Error creating users table", e);
        }
    }
}
