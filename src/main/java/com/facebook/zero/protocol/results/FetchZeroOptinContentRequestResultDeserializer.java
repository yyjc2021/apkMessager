package com.facebook.zero.protocol.results;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class FetchZeroOptinContentRequestResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FetchZeroOptinContentRequestResultDeserializer() {
        this.A00 = FetchZeroOptinContentRequestResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:79:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FetchZeroOptinContentRequestResultDeserializer.class) {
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
                    case -1957286624:
                        if (str.equals("learn_more_url")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mLearnMoreUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1723074613:
                        if (str.equals("legal_disclaimer_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mLegalDisclaimerText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1536887620:
                        if (str.equals("optin_decline_confirm_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mOptinDeclineConfirmText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -546384996:
                        if (str.equals("learn_more_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mLearnMoreText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -356491579:
                        if (str.equals("friends_profile_picture_urls")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(FetchZeroOptinContentRequestResult.class.getDeclaredField("mProfilePictureUrls"), String.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 310568885:
                        if (str.equals("optin_decline_button_cancel_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mOptinDeclineButtonCancelText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 315994057:
                        if (str.equals("optin_decline_button_confirm_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mOptinDeclineButtonConfirmText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 507156368:
                        if (str.equals("description_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mDescriptionText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 639461783:
                        if (str.equals("friends_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mFriendsText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1864135338:
                        if (str.equals("optin_decline_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mOptinDeclineButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2023069556:
                        if (str.equals("optin_confirm_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mOptinConfirmButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2027875547:
                        if (str.equals("logo_url")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mLogoUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2116008680:
                        if (str.equals("optin_decline_title")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroOptinContentRequestResult.class, "mOptinDeclineTitle");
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
