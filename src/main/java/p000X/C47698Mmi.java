package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47698Mmi {
    public final C48136MuO A00;

    public C47698Mmi(FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C48136MuO c48136MuO = new C48136MuO();
        c48136MuO.A01 = C1Y9.A02;
        c48136MuO.A02 = C1YE.A01;
        c48136MuO.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c48136MuO;
    }
}
