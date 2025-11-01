package com.facebook.payments.p2p.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class P2pCreditCardDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public P2pCreditCardDeserializer() {
        this.A00 = P2pCreditCard.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (P2pCreditCardDeserializer.class) {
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
                    case -1485040125:
                        if (str.equals("credential_id")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCard.class, "mCredentialId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1147692044:
                        if (str.equals("address")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCard.class, "mAddress");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1034364087:
                        if (str.equals("number")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCard.class, "mLastFourDigits");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -96034979:
                        if (str.equals("expire_year")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCard.class, "mExpirationYear");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -87499647:
                        if (str.equals("association")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCard.class, "mAssociation");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1307111264:
                        if (str.equals("expire_month")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCard.class, "mExpirationMonth");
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
