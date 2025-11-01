package com.facebook.payments.paymentmethods.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PayPalBillingAgreementDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PayPalBillingAgreementDeserializer() {
        this.A00 = PayPalBillingAgreement.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PayPalBillingAgreementDeserializer.class) {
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
                    case -2060000524:
                        if (str.equals("cib_terms_url")) {
                            fbJsonFieldA0B = C18Q.A0A(PayPalBillingAgreement.class, "cibTermsUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1388431147:
                        if (str.equals("cib_consent_text")) {
                            fbJsonFieldA0B = C18Q.A0A(PayPalBillingAgreement.class, "cibConsentText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -350614726:
                        if (str.equals("ba_type")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(PayPalBillingAgreement.class, "baType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(PayPalBillingAgreement.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 96619420:
                        if (str.equals("email")) {
                            fbJsonFieldA0B = C18Q.A0A(PayPalBillingAgreement.class, "emailId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 827387451:
                        if (str.equals("cib_conversion_needed")) {
                            fbJsonFieldA0B = C18Q.A0A(PayPalBillingAgreement.class, "isCibConversionNeeded");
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
