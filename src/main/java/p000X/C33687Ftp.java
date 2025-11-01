package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftp */
/* loaded from: classes7.dex */
public final class C33687Ftp {
    public final C32728FaD A00;

    public C33687Ftp(FbUserSession fbUserSession, String str) {
        if (!str.equals("Delta")) {
            throw C18P.A0h(str);
        }
        C32728FaD c32728FaD = new C32728FaD();
        c32728FaD.A02 = C1Y9.A02;
        c32728FaD.A00 = -1;
        c32728FaD.A03 = C1YE.A01;
        c32728FaD.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32728FaD;
    }
}
