package org.acme.util;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Named;

@ApplicationScoped
@RequiredArgsConstructor
public class DocumentIdMapperHelper {
    private final DocumentIdGenerator documentIdGenerator;

    @Named("generateDocumentId")
    public String generateDocumentId(String prefix) {
        return documentIdGenerator.generateDocumentId(prefix);
    }
}
