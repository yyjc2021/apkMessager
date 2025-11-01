package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KED implements InterfaceC75843di {
    public FbUserSession A00;

    @Override // p000X.InterfaceC75843di
    public C1GB AM9(FbUserSession fbUserSession, C127155yw c127155yw) {
        C24750yX.A0G(fbUserSession, 0);
        float f = c127155yw.A02.A09;
        C38406IKd c38406IKd = new C38406IKd();
        c38406IKd.A01 = fbUserSession;
        c38406IKd.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38406IKd;
    }
}
