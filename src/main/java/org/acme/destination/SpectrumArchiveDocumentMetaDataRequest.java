package org.acme.destination;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpectrumArchiveDocumentMetaDataRequest {
    private SpectrumArchiveDocumentMetaDataRequestInput apiArchiveDocumentMetaDataRequestInput;
}
