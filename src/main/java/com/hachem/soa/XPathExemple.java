package com.hachem.soa;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.xpath.*;
import java.io.File;

public class XPathExemple {

    public static void main(String[] args) {
        try {
            File inputFile = new File("src/main/resources/centreFormation.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(inputFile);
            doc.getDocumentElement().normalize();
            XPath xpath = XPathFactory.newInstance().newXPath();
            System.out.println("Informations sur le centre de formation ");
            String centreNom = doc.getDocumentElement().getAttribute("nom");
            String centreAdresse = doc.getDocumentElement().getAttribute("adresse");
            System.out.println("Nom du centre : " + centreNom);
            System.out.println("Adresse : " + centreAdresse);
            System.out.println("Liste des formations disponibles");
            NodeList titres = (NodeList) xpath.compile("/CentreFormation/Formations/Formation/Titre").evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < titres.getLength(); i++) {
                System.out.println("• " + titres.item(i).getTextContent());
            }
            System.out.println("Liste des formateurs");
            NodeList formateurs = (NodeList) xpath.compile("/CentreFormation/Formateurs/Formateur/Nom").evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < formateurs.getLength(); i++) {
                System.out.println("- " + formateurs.item(i).getTextContent());
            }
            System.out.println("Participants de la formation F1");
            NodeList participantRefs = (NodeList) xpath.compile("/CentreFormation/Formations/Formation[@id='F1']/Participants/Participant/@ref").evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < participantRefs.getLength(); i++) {
                String ref = participantRefs.item(i).getTextContent();
                String participantNom = (String) xpath.compile("/CentreFormation/Participants/Participant[@id='" + ref + "']/Nom/text()").evaluate(doc, XPathConstants.STRING);
                System.out.println("- " + participantNom);
            }
            System.out.println("Formateur de la formation F2");
            String formateurRef = (String) xpath.compile("/CentreFormation/Formations/Formation[@id='F2']/Formateur/@ref").evaluate(doc, XPathConstants.STRING);
            String formateurNom = (String) xpath.compile("/CentreFormation/Formateurs/Formateur[@id='" + formateurRef + "']/Nom/text()").evaluate(doc, XPathConstants.STRING);
            System.out.println("Formateur de F2 : " + formateurNom);



        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
