package com.facebook.securedaction.challenges;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class SecuredActionChallengeDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SecuredActionChallengeDataDeserializer() {
        this.A00 = SecuredActionChallengeData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SecuredActionChallengeDataDeserializer.class) {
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
                    case -846405273:
                        if (str.equals("forgot_password_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mForgotPasswordUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -131750921:
                        if (str.equals("challenge_call_to_action_text")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeCallToActionText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -3876521:
                        if (str.equals("challenge_success_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeSuccessUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 13896518:
                        if (str.equals("challenge_entry_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeEntryUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 158215229:
                        if (str.equals("challenge_explanation")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeExplanation");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 603197846:
                        if (str.equals("challenge_type")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1518791548:
                        if (str.equals("challenge_title")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2061153033:
                        if (str.equals("challenge_hint_text")) {
                            fbJsonFieldA0B = C18Q.A0A(SecuredActionChallengeData.class, "mChallengeHintText");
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
