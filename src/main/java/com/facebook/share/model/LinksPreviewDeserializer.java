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
public class LinksPreviewDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public LinksPreviewDeserializer() {
        this.A00 = LinksPreview.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (LinksPreviewDeserializer.class) {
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
                    case -1724546052:
                        if (str.equals("description")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "description");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -926053069:
                        if (str.equals("properties")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "properties");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -711350476:
                        if (str.equals("misinformation_data")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "misinformationData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3211051:
                        if (str.equals("href")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "href");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "name");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 103772132:
                        if (str.equals("media")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(LinksPreview.class.getDeclaredField("media"), LinksPreview.Media.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 159473141:
                        if (str.equals("share_scrape_data")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "shareScrapeData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 552573414:
                        if (str.equals("caption")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.class, "caption");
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
