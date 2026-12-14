package io.kiota.serialization.json3.quarkus;

import io.quarkus.arc.Unremovable;
import jakarta.inject.Singleton;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;

@Singleton
@Unremovable
public class JsonParseNodeFactory extends io.kiota.serialization.json3.JsonParseNodeFactory {
    private ObjectMapper mapper;

    public JsonParseNodeFactory(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    protected ObjectReader getObjectReader() {
        return mapper.reader();
    }
}
