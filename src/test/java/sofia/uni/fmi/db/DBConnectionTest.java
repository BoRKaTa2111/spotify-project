package sofia.uni.fmi.db;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class DBConnectionTest {

    @Test
    void testValidConnection() {
        assertDoesNotThrow(DBConnection::connect);
    }
}
