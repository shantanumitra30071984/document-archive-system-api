package org.acme.source;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiArchiveDocumentMetaDataRow {
    private String documentIdPrefix;
    private String document;
    private String fileName;
    private String fileExtension;
    private ApiArchiveDocumentMetaData documentArchiveMetaData;
}
