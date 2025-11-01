package com.facebook.browser.lite.extensions.commercecheckout.models;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class ShopsLiteContentModelDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ShopsLiteContentModelDeserializer() {
        this.A00 = ShopsLiteContentModel.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ShopsLiteContentModelDeserializer.class) {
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
                    case -1857612946:
                        if (str.equals("visitToken")) {
                            fbJsonFieldA0B = C18Q.A0A(ShopsLiteContentModel.class, "visitToken");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1816387540:
                        if (str.equals("lineItems")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(ShopsLiteContentModel.class.getDeclaredField("lineItems"), ShopsLiteLineItem.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1698419884:
                        if (str.equals("sourceUrl")) {
                            fbJsonFieldA0B = C18Q.A0A(ShopsLiteContentModel.class, "sourceUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -941747028:
                        if (str.equals("merchantDomain")) {
                            fbJsonFieldA0B = C18Q.A0A(ShopsLiteContentModel.class, "merchantDomain");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -832507385:
                        if (str.equals("fallbackCheckoutUrl")) {
                            fbJsonFieldA0B = C18Q.A0A(ShopsLiteContentModel.class, "fallbackCheckoutUrl");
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
