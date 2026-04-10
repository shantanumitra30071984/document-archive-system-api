package org.acme.destination;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpectrumArchiveDocumentMetaData {
    private String documentID;
    private String contractNumber;
    private String documentSubject;
    private LocalDateTime creationDate;
    private String direction;
    private String medium;
    private String productCode;
    private String documentCategory;
    private String documentType;
    private String documentSubType;
    private String proposalID;
    private String policyHolderID;
    private String insuredID;
    private String intermediaryID;
    private String medicalFileNumber;
    private String claimsFileID;
    private String backOffice;
    private String confidentiality;
    private String isSigned;
    private String packageID;
    private String recipientID;
}
