package com.facebook.share.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.share.model.LinksPreview;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class LinksPreview_MediaDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public LinksPreview_MediaDeserializer() {
        this.A00 = LinksPreview.Media.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (LinksPreview_MediaDeserializer.class) {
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
                    case -1409097913:
                        if (str.equals("artist")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.Media.class, "artist");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1290893620:
                        if (str.equals("preview_img")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.Media.class, "previewImage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1221029593:
                        if (str.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.Media.class, Property.ICON_TEXT_FIT_HEIGHT);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 114148:
                        if (str.equals("src")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.Media.class, "src");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.Media.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 113126854:
                        if (str.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                            fbJsonFieldA0B = C18Q.A0A(LinksPreview.Media.class, Property.ICON_TEXT_FIT_WIDTH);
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
