package com.facebook.quickpromotion.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class QuickPromotionDefinition_ActionDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionDefinition_ActionDeserializer() {
        this.A00 = QuickPromotionDefinition.Action.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionDefinition_ActionDeserializer.class) {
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
                    case 116079:
                        if (str.equals("url")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Action.class, "url");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 102976443:
                        if (str.equals("limit")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Action.class, "limit");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 109780401:
                        if (str.equals("style")) {
                            fbJsonFieldA0B = FbJsonField.jsonFieldWithCreator(QuickPromotionDefinition.Action.class.getDeclaredField("style"));
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Action.class, "title");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 856917294:
                        if (str.equals("dismiss_promotion")) {
                            fbJsonFieldA0B = C18Q.A0A(QuickPromotionDefinition.Action.class, "dismissPromotion");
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
