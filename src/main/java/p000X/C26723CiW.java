package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26723CiW {
    public final C26135CTi A00;

    public C26723CiW(FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C26135CTi c26135CTi = new C26135CTi();
        c26135CTi.A02 = C1Y9.A02;
        c26135CTi.A00 = -1;
        c26135CTi.A03 = C1YE.A01;
        c26135CTi.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c26135CTi;
    }
}
