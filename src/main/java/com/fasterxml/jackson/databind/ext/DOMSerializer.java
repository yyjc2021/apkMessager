package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.StringWriter;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4N8;
import p000X.C79333mP;

/* loaded from: classes10.dex */
public class DOMSerializer extends StdSerializer {
    public final TransformerFactory transformerFactory;

    public DOMSerializer() throws TransformerConfigurationException, TransformerFactoryConfigurationError {
        super(Node.class);
        try {
            TransformerFactory transformerFactoryNewInstance = TransformerFactory.newInstance();
            this.transformerFactory = transformerFactoryNewInstance;
            transformerFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            try {
                transformerFactoryNewInstance.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
            } catch (Exception unused) {
                System.err.println(AbstractC10760Rg.A0Z("[DOMSerializer] Failed to set TransformerFactory attribute: ", "http://javax.xml.XMLConstants/property/accessExternalDTD"));
            }
            try {
                transformerFactoryNewInstance.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
            } catch (Exception unused2) {
                System.err.println(AbstractC10760Rg.A0Z("[DOMSerializer] Failed to set TransformerFactory attribute: ", "http://javax.xml.XMLConstants/property/accessExternalStylesheet"));
            }
        } catch (Exception e) {
            throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A1C("Could not instantiate `TransformerFactory`: ", e), e);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws TransformerException, IllegalArgumentException, C79333mP {
        Node node = (Node) obj;
        try {
            Transformer transformerNewTransformer = this.transformerFactory.newTransformer();
            transformerNewTransformer.setOutputProperty("omit-xml-declaration", "yes");
            transformerNewTransformer.setOutputProperty("indent", "no");
            StreamResult streamResult = new StreamResult(new StringWriter());
            transformerNewTransformer.transform(new DOMSource(node), streamResult);
            c4mk.A1A(streamResult.getWriter().toString());
        } catch (TransformerConfigurationException e) {
            throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A1C("Could not create XML Transformer for writing DOM `Node` value: ", e), e);
        } catch (TransformerException e2) {
            throw new C79333mP(((C4N8) abstractC90784Lo).A00, String.format("DOM `Node` value serialization failed: %s", AbstractC50863Ofy.A1a(e2)), e2);
        }
    }
}
