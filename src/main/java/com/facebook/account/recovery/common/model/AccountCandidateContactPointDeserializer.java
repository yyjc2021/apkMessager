package com.facebook.account.recovery.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class AccountCandidateContactPointDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountCandidateContactPointDeserializer() {
        this.A00 = AccountCandidateContactPoint.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountCandidateContactPointDeserializer.class) {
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
                if (iHashCode == 3355) {
                    if (str.equals("id")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountCandidateContactPoint.class, "id");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3575610) {
                    if (iHashCode == 1671764162 && str.equals("display")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountCandidateContactPoint.class, "displayContactInfo");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("type")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountCandidateContactPoint.class, "contactType");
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
