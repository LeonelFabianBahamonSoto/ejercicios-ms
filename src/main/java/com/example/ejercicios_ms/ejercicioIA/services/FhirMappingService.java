package com.example.ejercicios_ms.ejercicioIA.services;

import org.hl7.fhir.r4.model.Annotation;
import org.hl7.fhir.r4.model.Observation;
import org.hl7.fhir.r4.model.Reference;
import org.hl7.fhir.r4.model.StringType;
import org.springframework.stereotype.Service;

import com.example.ejercicios_ms.ejercicioIA.entities.SymptomResult;

import ca.uhn.fhir.context.FhirContext;

@Service
public class FhirMappingService {
    private final FhirContext fhirContext = FhirContext.forR4();

    public String toFhirObservation(SymptomResult result, String patientId) {
        Observation observation = new Observation();
        observation.setSubject(new Reference("Patient/" + patientId));
        observation.setValue(new StringType(result.getUrgencia()));
        observation.getCode().setText("Clasificación de urgencia por síntomas");
        observation.addNote(new Annotation().setText(result.getRazon()));

        return fhirContext.newJsonParser()
            .setPrettyPrint(true)
            .encodeResourceToString(observation);
    }
}
