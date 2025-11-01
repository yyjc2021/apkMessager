package com.facebook.account.recovery.common.protocol;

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
public class OpenIDConnectAccountRecoveryMethodResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public OpenIDConnectAccountRecoveryMethodResultDeserializer() {
        this.A00 = OpenIDConnectAccountRecoveryMethodResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (OpenIDConnectAccountRecoveryMethodResultDeserializer.class) {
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
                    case -1268695380:
                        if (str.equals("redesign_logout_view")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mRedesignLogoutView");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -10113839:
                        if (str.equals("smartlock_save_after_pw_reset")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mSmartLockSaveAfterPwResetGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (AbstractC44810L6p.A1V(str)) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 105002991:
                        if (str.equals("nonce")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mNonce");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 459049265:
                        if (str.equals("has_other_sessions")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mHasOtherSessions");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 480765740:
                        if (str.equals("redesign_logout_view_group")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mRedesignLogoutViewGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 922559396:
                        if (str.equals("smartlock_save_cp")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mSmartLockSaveCp");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2071511770:
                        if (str.equals("oauth_skip_pw_reset_after_incorrect_cp")) {
                            fbJsonFieldA0B = C18Q.A0A(OpenIDConnectAccountRecoveryMethodResult.class, "mOauthSkipPwResetAfterIncorrectCp");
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
