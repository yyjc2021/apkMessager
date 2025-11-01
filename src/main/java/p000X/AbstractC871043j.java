package p000X;

import com.facebook.auth.credentials.SessionCookie;
import java.io.IOException;

/* renamed from: X.43j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC871043j {
    public static SessionCookie A00(AbstractC78133k5 abstractC78133k5) throws IOException {
        try {
            SessionCookie sessionCookie = new SessionCookie();
            if (abstractC78133k5.A19() != EnumC39391nP.A06) {
                abstractC78133k5.A2B();
                return null;
            }
            while (abstractC78133k5.A22() != EnumC39391nP.A02) {
                String strA1q = abstractC78133k5.A1q();
                abstractC78133k5.A22();
                if ("name".equals(strA1q)) {
                    sessionCookie.mName = AbstractC871143l.A02(abstractC78133k5);
                } else if ("value".equals(strA1q)) {
                    sessionCookie.mValue = AbstractC871143l.A02(abstractC78133k5);
                } else if ("expires".equals(strA1q)) {
                    sessionCookie.mExpires = AbstractC871143l.A02(abstractC78133k5);
                } else if ("domain".equals(strA1q)) {
                    sessionCookie.mDomain = AbstractC871143l.A02(abstractC78133k5);
                } else if ("secure".equals(strA1q)) {
                    sessionCookie.mSecure = abstractC78133k5.A1S();
                } else if ("path".equals(strA1q)) {
                    sessionCookie.mPath = AbstractC871143l.A02(abstractC78133k5);
                } else if ("HttpOnly".equals(strA1q)) {
                    sessionCookie.mHttpOnly = abstractC78133k5.A1S();
                } else if ("SameSite".equals(strA1q)) {
                    sessionCookie.mSameSite = AbstractC871143l.A02(abstractC78133k5);
                }
                abstractC78133k5.A2B();
            }
            return sessionCookie;
        } catch (Exception e) {
            throw AbstractC871143l.A01(e);
        }
    }
}
