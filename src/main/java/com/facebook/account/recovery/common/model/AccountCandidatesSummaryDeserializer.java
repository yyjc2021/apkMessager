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
public class AccountCandidatesSummaryDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountCandidatesSummaryDeserializer() {
        this.A00 = AccountCandidatesSummary.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountCandidatesSummaryDeserializer.class) {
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
                if (iHashCode != -407761836) {
                    if (iHashCode == -54160336 && str.equals("is_shared_phone_no_signal")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountCandidatesSummary.class, "isSharedPhoneNoSignal");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("total_count")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountCandidatesSummary.class, "totalCount");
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
