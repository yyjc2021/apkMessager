package com.facebook.account.recovery.common.protocol;

import com.facebook.account.recovery.common.model.AccountCandidateModel;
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
public class AccountRecoverySearchAccountMethod_ResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountRecoverySearchAccountMethod_ResultDeserializer() {
        this.A00 = AccountRecoverySearchAccountMethod$Result.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountRecoverySearchAccountMethod_ResultDeserializer.class) {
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
                if (iHashCode != -1857640538) {
                    if (iHashCode == 3076010 && str.equals("data")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0E(AccountRecoverySearchAccountMethod$Result.class.getDeclaredField("mAccountCandidates"), AccountCandidateModel.class);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("summary")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountRecoverySearchAccountMethod$Result.class, "mSummary");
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
