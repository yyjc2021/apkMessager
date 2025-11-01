package com.facebook.payments.p2p.service.model.transactions;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PostTransactionScreenDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PostTransactionScreenDataDeserializer() {
        this.A00 = PostTransactionScreenData.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PostTransactionScreenDataDeserializer.class) {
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
                if (iHashCode == -1126520037) {
                    if (str.equals("confirm_button_text")) {
                        fbJsonFieldA0B = C18Q.A0A(PostTransactionScreenData.class, "confirmButtonText");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3029410) {
                    if (iHashCode == 110371416 && str.equals("title")) {
                        fbJsonFieldA0B = C18Q.A0A(PostTransactionScreenData.class, "title");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("body")) {
                        fbJsonFieldA0B = C18Q.A0A(PostTransactionScreenData.class, "body");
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
