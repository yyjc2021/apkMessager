package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33649FtD {
    public final C34071G3h A00;

    public C33649FtD(FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34071G3h c34071G3h = new C34071G3h();
        c34071G3h.A01 = C1Y9.A02;
        c34071G3h.A03 = C1YE.A01;
        c34071G3h.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34071G3h;
    }
}
