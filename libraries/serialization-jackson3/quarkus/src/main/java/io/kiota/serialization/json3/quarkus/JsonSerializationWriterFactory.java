package io.kiota.serialization.json3.quarkus;

import io.quarkus.arc.Unremovable;
import jakarta.inject.Singleton;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectWriter;

@Singleton
@Unremovable
/** Creates new Json serialization writers. */
public class JsonSerializationWriterFactory
        extends io.kiota.serialization.json3.JsonSerializationWriterFactory {
    private ObjectMapper mapper;

    public JsonSerializationWriterFactory(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    protected ObjectWriter getObjectWriter() {
        return mapper.writer();
    }
}
