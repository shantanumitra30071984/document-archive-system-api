package org.acme.destination;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpectrumArchiveDocumentMetaDataRow {
    private String document;
    private String fileName;
    private String fileExtension;
    private SpectrumArchiveDocumentMetaData documentArchiveMetaData;
    private String spanID;
    private String traceID;
}
