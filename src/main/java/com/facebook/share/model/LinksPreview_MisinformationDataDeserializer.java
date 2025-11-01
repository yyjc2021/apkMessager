package com.facebook.share.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.share.model.LinksPreview;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class LinksPreview_MisinformationDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public LinksPreview_MisinformationDataDeserializer() {
        this.A00 = LinksPreview.MisinformationData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (LinksPreview_MisinformationDataDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2060497896:
                        if (str.equals("subtitle")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "subtitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1624275873:
                        if (str.equals("link_type")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "linkType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1161803523:
                        if (str.equals("actions")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(LinksPreview.MisinformationData.class.getDeclaredField("actions"), LinksPreview.MisinformationAction.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -815905284:
                        if (str.equals("cta_text")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "ctaText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -769188920:
                        if (str.equals("dispute_text")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "disputeText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 116079:
                        if (str.equals("url")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "url");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "title");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1180635276:
                        if (str.equals("dispute_form_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "disputeFormUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1237074329:
                        if (str.equals("alert_description")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "alertDescription");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1953509250:
                        if (str.equals("reshare_alert_title")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.MisinformationData.class, "reshareAlertTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
