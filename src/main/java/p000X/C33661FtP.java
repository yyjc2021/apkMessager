package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33661FtP {
    public final C32726FaB A00;

    public C33661FtP(FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32726FaB c32726FaB = new C32726FaB();
        c32726FaB.A01 = C1Y9.A02;
        c32726FaB.A03 = C1YE.A01;
        c32726FaB.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32726FaB;
    }
}
