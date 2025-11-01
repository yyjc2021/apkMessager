package com.facebook.auth.credentials;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class DBLFacebookCredentialsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public DBLFacebookCredentialsDeserializer() {
        this.A00 = DBLFacebookCredentials.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (DBLFacebookCredentialsDeserializer.class) {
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
                    case -1677176261:
                        if (str.equals("full_name")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mFullName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1467672186:
                        if (str.equals("is_primary_test_user")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mIsPrimaryTestUser");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -578367174:
                        if (str.equals("pic_url")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mPicUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -265713450:
                        if (str.equals("username")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mUsername");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mUserId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3560141:
                        if (str.equals("time")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 105002991:
                        if (str.equals("nonce")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mNonce");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 932099235:
                        if (str.equals("is_pin_set")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mIsPinSet");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1602296496:
                        if (str.equals("alternative_access_token")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mAlternativeAccessToken");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1687801981:
                        if (str.equals("lop_nonce")) {
                            fbJsonFieldA0B = C18Q.A0A(DBLFacebookCredentials.class, "mLopNonce");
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
