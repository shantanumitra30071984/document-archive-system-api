package org.acme.destination;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpectrumArchiveDocumentMetaDataRequestInput {
    private List<SpectrumArchiveDocumentMetaDataRow> row;
}
