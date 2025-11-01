package com.facebook.browser.lite.extensions.commercecheckout.models;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class ShopsLiteLineItemDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ShopsLiteLineItemDeserializer() {
        this.A00 = ShopsLiteLineItem.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ShopsLiteLineItemDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == -1285004149) {
                    if (str.equals("quantity")) {
                        fbJsonFieldA0B = C18Q.A0A(ShopsLiteLineItem.class, "quantity");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -238100612) {
                    if (iHashCode == -82113408 && str.equals("variantId")) {
                        fbJsonFieldA0B = C18Q.A0A(ShopsLiteLineItem.class, "variantId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("requiresShipping")) {
                        fbJsonFieldA0B = C18Q.A0A(ShopsLiteLineItem.class, "requiresShipping");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
