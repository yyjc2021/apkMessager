package com.facebook.payments.paymentmethods.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.EnumSet;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C77173i9;
import p000X.ECJ;
import p000X.ECK;
import p000X.MHR;

/* loaded from: classes9.dex */
public class NewCreditCardOptionDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public NewCreditCardOptionDeserializer() {
        this.A00 = NewCreditCardOption.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (NewCreditCardOptionDeserializer.class) {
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
                    case -2091165231:
                        if (str.equals("additional_fields")) {
                            fbJsonFieldA0B = ECK.A0K(NewCreditCardOption.class, "setAdditionalFields", new Class[]{C77173i9.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1221270899:
                        if (str.equals("header")) {
                            fbJsonFieldA0B = C18Q.A0A(NewCreditCardOption.class, "mHeader");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -987494927:
                        if (str.equals("provider")) {
                            fbJsonFieldA0B = C18Q.A0A(NewCreditCardOption.class, "mProvider");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -382417611:
                        if (str.equals("available_card_categories")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(NewCreditCardOption.class.getDeclaredMethod("setAvailableCreditCardCategories", EnumSet.class), MHR.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -220262976:
                        if (str.equals("available_card_types")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(NewCreditCardOption.class.getDeclaredField("mAvailableFbPaymentCardTypes"), FbPaymentCardType.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(NewCreditCardOption.class, "mTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1481071862:
                        if (str.equals("country_code")) {
                            fbJsonFieldA0B = C18Q.A0A(NewCreditCardOption.class, "mCountryCode");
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
