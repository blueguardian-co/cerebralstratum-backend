package co.blueguardian.cerebralstratum.utils.model;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

import org.locationtech.jts.geom.Point;

public class PointSerializer extends ValueSerializer<Point> {

    @Override
    public void serialize(Point point, JsonGenerator jsonGenerator, SerializationContext serializationContext) {
        double altitude = point.getCoordinate().getZ();

        jsonGenerator.writeStartArray();
        jsonGenerator.writeNumber(point.getY());
        jsonGenerator.writeNumber(point.getX());
        if (!Double.isNaN(altitude)) {
            jsonGenerator.writeNumber(altitude);
        }
        jsonGenerator.writeEndArray();
    }
}
