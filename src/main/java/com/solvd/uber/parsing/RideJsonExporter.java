package com.solvd.uber.parsing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.solvd.uber.models.Ride;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class RideJsonExporter {

    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        mapper.registerModule(new JavaTimeModule());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public static void toJson(List<Ride> rides, String fileName) {
        try {
            mapper.writeValue(new File(fileName), rides);
            System.out.println(fileName + " is saved");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Ride> fromJson(File file) {
        try {
            return mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(List.class, Ride.class));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
