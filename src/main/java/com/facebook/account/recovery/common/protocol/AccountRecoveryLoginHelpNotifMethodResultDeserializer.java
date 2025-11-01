package com.facebook.account.recovery.common.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class AccountRecoveryLoginHelpNotifMethodResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountRecoveryLoginHelpNotifMethodResultDeserializer() {
        this.A00 = AccountRecoveryLoginHelpNotifMethodResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountRecoveryLoginHelpNotifMethodResultDeserializer.class) {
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
                    case -803333011:
                        if (str.equals("account_id")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryLoginHelpNotifMethodResult.class, "mAccountId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3181:
                        if (str.equals("cp")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryLoginHelpNotifMethodResult.class, "mContactpoint");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryLoginHelpNotifMethodResult.class, "mName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 100743639:
                        if (str.equals("eligible")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryLoginHelpNotifMethodResult.class, "mEligible");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1782139041:
                        if (str.equals("profile_pic_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryLoginHelpNotifMethodResult.class, "mProfilePicUri");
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
