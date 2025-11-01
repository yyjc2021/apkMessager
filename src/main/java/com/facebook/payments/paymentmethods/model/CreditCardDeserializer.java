package com.facebook.payments.paymentmethods.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class CreditCardDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CreditCardDeserializer() {
        this.A00 = CreditCard.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CreditCardDeserializer.class) {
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
                    case -1123939282:
                        if (str.equals("cardholder_name")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mCardholderName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -516244944:
                        if (str.equals("billing_address")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mAddress");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -245025015:
                        if (str.equals("card_type")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(CreditCard.class, "mFbPaymentCardType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -217408055:
                        if (str.equals("saved_with_auth")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mIsSavedWithAuth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -73782977:
                        if (str.equals("verify_fields")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(CreditCard.class.getDeclaredField("mVerifyFields"), VerifyField.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (AbstractC44810L6p.A1V(str)) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 295465566:
                        if (str.equals("card_association_image_url")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mCardAssociationImageURL");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 476548041:
                        if (str.equals("expiry_year")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mExpiryYear");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 824862198:
                        if (str.equals("last_four_digits")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mLastFour");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1877315700:
                        if (str.equals("expiry_month")) {
                            fbJsonFieldA0B = C18Q.A0A(CreditCard.class, "mExpiryMonth");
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
