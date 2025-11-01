package com.facebook.ipc.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class FacebookUserDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FacebookUserDeserializer() {
        this.A00 = FacebookUser.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FacebookUserDeserializer.class) {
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
                    case -1776772926:
                        if (str.equals("pic_cover")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUser.class, "mCoverPhoto");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -160985414:
                        if (str.equals("first_name")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUser.class, "mFirstName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUser.class, "mUserId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUser.class, "mDisplayName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1214494066:
                        if (str.equals("pic_square")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUser.class, "mImageUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2013122196:
                        if (str.equals("last_name")) {
                            fbJsonFieldA0B = C18Q.A0A(FacebookUser.class, "mLastName");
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
