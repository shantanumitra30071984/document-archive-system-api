package org.acme.util;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

@ApplicationScoped
public class DefaultDocumentIdGenerator implements DocumentIdGenerator {
    private static final DateTimeFormatter ID_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    @Override
    public String generateDocumentId(String prefix) {
        return "%s%s%s".formatted(prefix,ID_FORMATTER.format(ZonedDateTime.now(ZoneOffset.UTC)),
                String.format("%06d", ThreadLocalRandom.current().nextInt(0,999_999)));
    }
}
