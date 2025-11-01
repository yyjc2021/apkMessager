package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.66F */
/* loaded from: classes4.dex */
public final class C66F {
    public final C66G A00;

    public C66F(FbUserSession fbUserSession, String str) {
        if (!str.equals("BadgeHandler")) {
            throw C18P.A0h(str);
        }
        C66G c66g = new C66G();
        c66g.A01 = C1Y9.A02;
        c66g.A03 = C1YE.A01;
        c66g.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c66g;
    }
}
