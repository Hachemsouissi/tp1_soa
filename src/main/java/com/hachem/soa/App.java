package com.hachem.soa;
import java.io.File;
import java.io.IOException;
import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
public class App {
    public static void main(String[] args) {
        File xmlFile = new File("src/main/resources/centreFormation.xml");
        File xsdFile = new File("src/main/resources/centre_formation.xsd");
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(xsdFile);
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(xmlFile));
            System.out.println("validation réussi");
        } catch (Exception e) {
            System.out.println("ereur de validation " + e.getMessage());
        }
    }
}
