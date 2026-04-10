package org.acme.source;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiArchiveDocumentMetaDataRequestInput {
    private List<ApiArchiveDocumentMetaDataRow>row;
}
