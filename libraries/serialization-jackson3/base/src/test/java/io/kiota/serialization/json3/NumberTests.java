package io.kiota.serialization.json3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.microsoft.kiota.serialization.ParseNode;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class NumberTests {

    private ParseNode field(String json, String name) {
        return new JsonParseNodeFactory()
                .getParseNode(
                        "application/json",
                        new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8)))
                .getChildNode(name);
    }

    @Test
    void shortOutOfRangeIsNull() {
        String json = "{\"fits\":300,\"overflow\":100000}";
        assertEquals((short) 300, field(json, "fits").getShortValue());
        assertNull(field(json, "overflow").getShortValue());
    }

    @Test
    void fractionIsNotCoercedToIntegral() {
        String json = "{\"a\":1.5}";
        assertNull(field(json, "a").getIntegerValue());
        assertNull(field(json, "a").getLongValue());
        assertNull(field(json, "a").getShortValue());
    }
}
