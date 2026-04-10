package org.acme.mapper;



import org.acme.api.model.ApiArchiveDocumentMetaData;
import org.acme.api.model.ApiArchiveDocumentMetaDataRequest;
import org.acme.api.model.ApiArchiveDocumentMetaDataRequestInput;
import org.acme.api.model.ApiArchiveDocumentMetaDataRow;
import org.acme.spectrum.api.model.SpectrumArchiveDocumentMetaData;
import org.acme.spectrum.api.model.SpectrumArchiveDocumentMetaDataRequest;
import org.acme.spectrum.api.model.SpectrumArchiveDocumentMetaDataRequestInput;
import org.acme.spectrum.api.model.SpectrumArchiveDocumentMetaDataRow;
import org.acme.util.DocumentIdMapperHelper;
import org.mapstruct.*;

@Mapper(unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        typeConversionPolicy = ReportingPolicy.IGNORE,
        collectionMappingStrategy = CollectionMappingStrategy.SETTER_PREFERRED,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        componentModel = MappingConstants.ComponentModel.JAKARTA,
        uses = DocumentIdMapperHelper.class
)
public interface ToSpectrumConverter {

    ToSpectrumConverter INSTANCE = org.mapstruct.factory.Mappers.getMapper(ToSpectrumConverter.class);

    // Mapping for ApiArchiveDocumentMetaData to SpectrumArchiveDocumentMetaData
    @Mapping(target = "documentID",ignore = true)
    SpectrumArchiveDocumentMetaData toSpectrumArchiveDocumentMetaData(
            ApiArchiveDocumentMetaData apiArchiveDocumentMetaData);

    // Mapping for ApiArchiveDocumentMetaDataRow to SpectrumArchiveDocumentMetaDataRow
    // with special handling for documentIdPrefix -> documentID in documentArchiveMetaData
    @Mapping(source = "documentIdPrefix", 
             target = "documentArchive.documentID")
    @Mapping(source = "documentArchive",
             target = "documentArchive")
    SpectrumArchiveDocumentMetaDataRow toSpectrumArchiveDocumentMetaDataRow(
            ApiArchiveDocumentMetaDataRow apiArchiveDocumentMetaDataRow);

    // Mapping for ApiArchiveDocumentMetaDataRequestInput to SpectrumArchiveDocumentMetaDataRequestInput
    SpectrumArchiveDocumentMetaDataRequestInput toSpectrumArchiveDocumentMetaDataRequestInput(
            ApiArchiveDocumentMetaDataRequestInput apiArchiveDocumentMetaDataRequestInput);

    // Mapping for ApiArchiveDocumentMetaDataRequest to SpectrumArchiveDocumentMetaDataRequest
    SpectrumArchiveDocumentMetaDataRequest toSpectrumArchiveDocumentMetaDataRequest(
            ApiArchiveDocumentMetaDataRequest apiArchiveDocumentMetaDataRequest);
}
