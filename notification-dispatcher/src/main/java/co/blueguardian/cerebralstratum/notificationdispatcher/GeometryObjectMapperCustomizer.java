package co.blueguardian.cerebralstratum.notificationdispatcher;

import co.blueguardian.cerebralstratum.utils.model.GeometryJacksonModule;
import io.quarkus.jackson.JsonMapperBuilderCustomizer;
import tools.jackson.databind.json.JsonMapper;
import jakarta.inject.Singleton;

@Singleton
public class GeometryObjectMapperCustomizer implements JsonMapperBuilderCustomizer {

    @Override
    public void customize(JsonMapper.Builder builder) {
        builder.addModule(new GeometryJacksonModule());
    }
}