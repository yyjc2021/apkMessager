package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XI {
    public final C7Sq A00;

    public C7XI(FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C7Sq c7Sq = new C7Sq();
        c7Sq.A01 = C1Y9.A02;
        c7Sq.A07 = C1YE.A01;
        c7Sq.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c7Sq;
    }
}
