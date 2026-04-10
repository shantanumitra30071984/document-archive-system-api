package org.acme.mapper;

import org.acme.api.model.ApiArchiveMetaDataResponse;
import org.acme.api.model.ApiArchiveMetaDataResponseRow;
import org.acme.spectrum.api.model.SpectrumArchiveDocumentMetaData;
import org.acme.spectrum.api.model.SpectrumArchiveMetaDataResponse;
import org.acme.spectrum.api.model.SpectrumArchiveMetaDataResponseRow;
import org.acme.util.DocumentIdMapperHelper;
import org.mapstruct.*;

import java.util.List;

@Mapper(unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        typeConversionPolicy = ReportingPolicy.IGNORE,
        collectionMappingStrategy = CollectionMappingStrategy.SETTER_PREFERRED,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        uses = DocumentIdMapperHelper.class
)
public interface FromSpectrumMapper {
    ApiArchiveMetaDataResponse toApiResponse(
            SpectrumArchiveMetaDataResponse source,
             SpectrumArchiveDocumentMetaData meta
    );

    /*List<ApiArchiveMetaDataResponseRow> mapRows(
            List<SpectrumArchiveMetaDataResponseRow> rows,
             SpectrumArchiveDocumentMetaData meta
    );*/

    @Mapping(target = "vaultID", source = "row.vaultID")
    @Mapping(target = "documentID", expression = "java(mapDocumentId(meta))")
    ApiArchiveMetaDataResponseRow mapRow(
            SpectrumArchiveMetaDataResponseRow row, SpectrumArchiveDocumentMetaData meta
    );
    default String mapDocumentId(SpectrumArchiveDocumentMetaData meta) {
        return meta != null ? meta.getDocumentID() : null;
    }
}
