package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class QuickPromotionDefinition_ContextualFilterDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionDefinition_ContextualFilterDeserializer() {
        this.A00 = QuickPromotionDefinition.ContextualFilter.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionDefinition_ContextualFilterDeserializer.class) {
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
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(QuickPromotionDefinition.ContextualFilter.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 111972721:
                        if (str.equals("value")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ContextualFilter.class, "_value");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 747380345:
                        if (str.equals("extra_data")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ContextualFilter.class, "extraData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 952324936:
                        if (str.equals("passes_if_not_client_supported")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.ContextualFilter.class, "_passIfNotSupported");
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
