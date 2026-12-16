package io.kiota.serialization.json3.quarkus;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import java.io.InputStream;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class InjectionTests {

    @Inject JsonSerializationWriterFactory serializationWriterFactory;

    @Inject JsonParseNodeFactory parseNodeFactory;

    @Test
    public void injectedFactoriesRoundTripAString() {
        SerializationWriter writer =
                serializationWriterFactory.getSerializationWriter("application/json");
        writer.writeStringValue(null, "foo");
        InputStream content = writer.getSerializedContent();

        ParseNode node = parseNodeFactory.getParseNode("application/json", content);

        assertEquals("foo", node.getStringValue());
    }
}
