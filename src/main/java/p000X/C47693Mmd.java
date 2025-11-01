package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47693Mmd {
    public final C48135MuN A00;

    public C47693Mmd(FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C48135MuN c48135MuN = new C48135MuN();
        c48135MuN.A01 = C1Y9.A02;
        c48135MuN.A02 = C1YE.A01;
        c48135MuN.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c48135MuN;
    }
}
