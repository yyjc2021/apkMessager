package com.facebook.account.recovery.common.protocol;

import com.facebook.account.simplerecovery.flashcall.model.FlashCallCliFilter;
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
public class AccountRecoverySendConfirmationCodeMethod_ResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public AccountRecoverySendConfirmationCodeMethod_ResultDeserializer() {
        this.A00 = AccountRecoverySendConfirmationCodeMethod$Result.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (AccountRecoverySendConfirmationCodeMethod_ResultDeserializer.class) {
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
                    case -1867169789:
                        if (str.equals("success")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mSuccess");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1553404262:
                        if (str.equals("auto_conf_auth_server_start_message")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mAutoConfAuthServerStartMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -166251913:
                        if (str.equals("auto_conf_auth_challenge")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mAutoConfAuthChallenge");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 459049265:
                        if (str.equals("has_other_sessions")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mHasOtherSessions");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 480765740:
                        if (str.equals("redesign_logout_view_group")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mRedesignLogoutViewGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 591353690:
                        if (str.equals("auto_conf_metadata")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mAutoConfMetadata");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 717389024:
                        if (str.equals("auto_conf_flow_type")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mAutoConfFlowType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 737891782:
                        if (str.equals("flash_call_cli_filter_map")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(AccountRecoverySendConfirmationCodeMethod$Result.class.getDeclaredField("mFlashCallCliFilters"), FlashCallCliFilter.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 960140315:
                        if (str.equals("auto_conf_contactpoint")) {
                            fbJsonFieldA0B = C18Q.A0A(AccountRecoverySendConfirmationCodeMethod$Result.class, "mAutoConfVerifiedContactPoint");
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
