package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKR {
    public final JTD A00;

    public JKR(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        JTD jtd = new JTD();
        jtd.A01 = C1Y9.A02;
        jtd.A03 = C1YE.A01;
        jtd.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = jtd;
    }
}
