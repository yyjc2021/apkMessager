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
public class AccountRecoveryValidateCodeMethod_ResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountRecoveryValidateCodeMethod_ResultDeserializer() {
        this.A00 = AccountRecoveryValidateCodeMethod$Result.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountRecoveryValidateCodeMethod_ResultDeserializer.class) {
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
                    case -2078017092:
                        if (str.equals("nonce_type_is_csl")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mNonceTypeIsCsl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2041153245:
                        if (str.equals("ar_contact_point")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mArContactPoint");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1886445999:
                        if (str.equals("auto_conf_decrypted_nonce")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mAutoConfNonce");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1516468819:
                        if (str.equals("auto_conf_show_v2_content")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mAutoConfShouldShowV2Content");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1323941262:
                        if (str.equals("logout_other_session_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mLogoutOtherSessionGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1268695380:
                        if (str.equals("redesign_logout_view")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mRedesignLogoutView");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -877661525:
                        if (str.equals("skip_password_reset_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mSkipPasswordResetGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -829203729:
                        if (str.equals("pw_reset_hint_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mPasswordResetHintGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -554056893:
                        if (str.equals("msgr_growth_android_show_skip_password_reset")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mMsgrGrowthAndroidShowSkipPasswordReset");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -10113839:
                        if (str.equals("smartlock_save_after_pw_reset")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mSmartLockSaveAfterPwResetGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (AbstractC44810L6p.A1V(str)) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 459049265:
                        if (str.equals("has_other_sessions")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mHasOtherSessions");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 480765740:
                        if (str.equals("redesign_logout_view_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mRedesignLogoutViewGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 926996720:
                        if (str.equals("pw_education_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mPasswordEducationGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1470481785:
                        if (str.equals("auto_conf_register_start_message")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mAutoConfRegisterStartMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1898319600:
                        if (str.equals("auto_conf_consent_content_type")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mAutoConfConsentContentType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1993985753:
                        if (str.equals("auto_conf_should_show_consent")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mAutoConfShouldShowConsent");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2104687126:
                        if (str.equals("sp_after_ar_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mSpAfterArGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2107717056:
                        if (str.equals("nonce_is_password")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoveryValidateCodeMethod$Result.class, "mNonceIsPassword");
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
