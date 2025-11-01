package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33667FtV {
    public final C34073G3j A00;

    public C33667FtV(FbUserSession fbUserSession, String str) {
        if (!str.equals("Lifecycle")) {
            throw C18P.A0h(str);
        }
        C34073G3j c34073G3j = new C34073G3j();
        c34073G3j.A01 = C1Y9.A02;
        c34073G3j.A03 = C1YE.A01;
        c34073G3j.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34073G3j;
    }
}
