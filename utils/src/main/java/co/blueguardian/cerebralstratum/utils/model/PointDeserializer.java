package co.blueguardian.cerebralstratum.utils.model;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ValueDeserializer;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;

public class PointDeserializer extends ValueDeserializer<Point> {

    @Override
    public Point deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonNode node = deserializationContext.readTree(jsonParser);

        double latitude = node.get(0).asDouble();
        double longitude = node.get(1).asDouble();

        GeometryFactory geometryFactory = new GeometryFactory();
        Coordinate coordinate = node.size() == 3
                ? new Coordinate(longitude, latitude, node.get(2).asDouble())
                : new Coordinate(longitude, latitude);

        return geometryFactory.createPoint(coordinate);
    }
}
