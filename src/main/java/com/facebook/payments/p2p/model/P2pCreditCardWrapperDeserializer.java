package com.facebook.payments.p2p.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class P2pCreditCardWrapperDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public P2pCreditCardWrapperDeserializer() {
        this.A00 = P2pCreditCardWrapper.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (P2pCreditCardWrapperDeserializer.class) {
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
                    case -1766290788:
                        if (str.equals("method_category")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mMethodCategory");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1669436564:
                        if (str.equals("personal_transfer_eligible")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mPersonalTransferEligible");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1649164271:
                        if (str.equals("mobile_csc_verified")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mIsMobileCSCVerified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1009658227:
                        if (str.equals("is_default_receiving")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mIsDefaultReceiving");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -303793002:
                        if (str.equals("credit_card")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mP2pCreditCard");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (AbstractC44810L6p.A1V(str)) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 723316262:
                        if (str.equals("zip_verified")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mIsZipVerified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 725677727:
                        if (str.equals("web_csc_verified")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mIsWebCSCVerified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 820660436:
                        if (str.equals("commerce_payment_eligible")) {
                            fbJsonFieldA0B = C18Q.A0A(P2pCreditCardWrapper.class, "mCommercePaymentEligible");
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
