
package com.solvd.uber.models;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateAdapter extends XmlAdapter<String, Date> {

    
    private static final String PATTERN = "yyyy-MM-dd";
    private static final ThreadLocal<SimpleDateFormat> F =
            ThreadLocal.withInitial(() -> new SimpleDateFormat(PATTERN));

    @Override
    public Date unmarshal(String v) throws Exception {
        if (v == null || v.isBlank()) return null;
        try {
            return F.get().parse(v.trim());
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date: " + v + " (expected " + PATTERN + ")", e);
        }
    }

    @Override
    public String marshal(Date v) {
        if (v == null) return null;
        return F.get().format(v);
    }
}
