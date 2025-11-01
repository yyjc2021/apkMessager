package p000X;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* loaded from: classes10.dex */
public final class QYC {
    public static final QYC A00 = new QYC();

    public final void A00(C54098Qox c54098Qox) {
        String strA03;
        try {
            String strA0W = c54098Qox.A0W("Xmp");
            if (strA0W == null || strA0W.length() == 0) {
                strA03 = "<?xpacket begin=\"\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>\n<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"XMP Core 4.4.0-Exiv2\">\n<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">\n<rdf:Description xmlns:iptcExt=\"http://iptc.org/std/Iptc4xmpExt/2008-02-29/\" iptcExt:DigitalSourceType=\"trainedAlgorithmicMedia\"/>\n</rdf:RDF>\n</x:xmpmeta>";
            } else {
                String strA0W2 = c54098Qox.A0W("Xmp");
                if (strA0W2 != null && AbstractC18130li.A0V(strA0W2, "trainedAlgorithmicMedia", false)) {
                    return;
                }
                try {
                    DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
                    StringReader stringReader = new StringReader(strA0W);
                    try {
                        Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(stringReader));
                        C24750yX.A0F(document);
                        Element elementCreateElement = document.createElement("rdf:Description");
                        elementCreateElement.setAttribute("xmlns:iptcExt", "http://iptc.org/std/Iptc4xmpExt/2008-02-29/");
                        elementCreateElement.setAttribute("iptcExt:DigitalSourceType", "trainedAlgorithmicMedia");
                        NodeList elementsByTagName = document.getElementsByTagName("rdf:RDF");
                        if (elementsByTagName.getLength() == 1) {
                            elementsByTagName.item(0).appendChild(elementCreateElement);
                        } else {
                            NodeList elementsByTagName2 = document.getElementsByTagName("x:xmpmeta");
                            if (elementsByTagName2.getLength() == 1) {
                                Node nodeItem = elementsByTagName2.item(0);
                                Element elementCreateElement2 = document.createElement("rdf:RDF");
                                elementCreateElement2.setAttribute("xmlns:rdf", "http://www.w3.org/1999/02/22-rdf-syntax-ns#");
                                elementCreateElement2.appendChild(elementCreateElement);
                                nodeItem.appendChild(elementCreateElement2);
                            }
                        }
                        TransformerFactory transformerFactoryNewInstance = TransformerFactory.newInstance();
                        StringWriter stringWriter = new StringWriter();
                        try {
                            Transformer transformerNewTransformer = transformerFactoryNewInstance.newTransformer();
                            C24750yX.A0C(transformerNewTransformer);
                            transformerNewTransformer.setOutputProperty("omit-xml-declaration", "yes");
                            transformerNewTransformer.transform(new DOMSource(document), new StreamResult(stringWriter));
                            strA03 = C24750yX.A03(stringWriter.getBuffer());
                            stringWriter.close();
                            stringReader.close();
                        } finally {
                        }
                    } catch (Exception e) {
                        throw new IOException(e);
                    }
                } finally {
                }
            }
            c54098Qox.A0Y("Xmp", strA03);
            c54098Qox.A0X();
        } catch (IOException e2) {
            C18960nH.A0H("GenAiMetadataWriter", "Failed to set XMP data", e2);
        }
    }
}
