package com.facebook.payments.paymentmethods.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;
import p000X.ECK;

/* loaded from: classes9.dex */
public class BillingAddressDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public BillingAddressDeserializer() {
        this.A00 = BillingAddress.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (BillingAddressDeserializer.class) {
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
                    case 120609:
                        if (str.equals(ServerW3CShippingAddressConstants.POSTAL_CODE)) {
                            fbJsonFieldA0B = C18Q.A0A(BillingAddress.class, "mZip");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3053931:
                        if (str.equals(ServerW3CShippingAddressConstants.CITY)) {
                            fbJsonFieldA0B = ECK.A0K(BillingAddress.class, "setCity", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 109757585:
                        if (str.equals("state")) {
                            fbJsonFieldA0B = ECK.A0K(BillingAddress.class, "setState", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 315347599:
                        if (str.equals("card_holder_name")) {
                            fbJsonFieldA0B = ECK.A0K(BillingAddress.class, "setCardHolderName", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 957831062:
                        if (str.equals("country")) {
                            fbJsonFieldA0B = ECK.A0K(BillingAddress.class, "setCountry", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1791059701:
                        if (str.equals("street_1")) {
                            fbJsonFieldA0B = ECK.A0K(BillingAddress.class, "setStreet1", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1791059702:
                        if (str.equals("street_2")) {
                            fbJsonFieldA0B = ECK.A0K(BillingAddress.class, "setStreet2", new Class[]{String.class});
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
