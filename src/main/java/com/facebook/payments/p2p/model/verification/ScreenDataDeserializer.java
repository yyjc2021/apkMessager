package com.facebook.payments.p2p.model.verification;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class ScreenDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ScreenDataDeserializer() {
        this.A00 = ScreenData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ScreenDataDeserializer.class) {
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
                    case -2039419587:
                        if (str.equals("verification_succeeded")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mVerificationSucceeded");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2011636195:
                        if (str.equals("has_thrown_exception")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mHasThrownException");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1938755376:
                        if (str.equals("error_message")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mErrorMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -573504136:
                        if (str.equals("dob_month")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mDobMonth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -441923862:
                        if (str.equals("is_sender")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mIsSender");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -160985414:
                        if (str.equals("first_name")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mFirstName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 433808072:
                        if (str.equals("card_issuer")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mCardIssuer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 813131333:
                        if (str.equals("dob_year")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mDobYear");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 918901944:
                        if (str.equals("sender_short_name")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mSenderShortName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1312446327:
                        if (str.equals("intro_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mIntroReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1716581431:
                        if (str.equals("previous_attempt_failed")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mPreviousAttemptFailed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1827325076:
                        if (str.equals("dob_day")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mDobDay");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1847018176:
                        if (str.equals("card_last_four")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mCardLastFour");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2013122196:
                        if (str.equals("last_name")) {
                            fbJsonFieldA0B = C18Q.A0A(ScreenData.class, "mLastName");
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
