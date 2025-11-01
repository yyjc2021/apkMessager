package com.facebook.payments.paymentmethods.model;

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
public class BankAccountDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public BankAccountDeserializer() {
        this.A00 = BankAccount.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (BankAccountDeserializer.class) {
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
                if (iHashCode == -2023318869) {
                    if (str.equals("last_four_account_number")) {
                        fbJsonFieldA0B = C18Q.A0A(BankAccount.class, "lastFourAccountNumber");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode == -1787383122) {
                    if (str.equals("bank_name")) {
                        fbJsonFieldA0B = C18Q.A0A(BankAccount.class, "bankName");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3355) {
                    if (iHashCode == 1851381234 && str.equals("last_four_routing_number")) {
                        fbJsonFieldA0B = C18Q.A0A(BankAccount.class, "lastFourRoutingNumber");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (AbstractC44810L6p.A1V(str)) {
                        fbJsonFieldA0B = C18Q.A0A(BankAccount.class, "mId");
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
