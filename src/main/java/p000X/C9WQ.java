package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9WQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9WQ extends AnonymousClass794 {
    public FbUserSession A00;

    public C9WQ(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        A1B a1b = (A1B) AbstractC272018e.A05(69383);
        FbUserSession fbUserSession = this.A00;
        C190138xS c190138xS = new C190138xS(this, 1);
        C24750yX.A0G(fbUserSession, 0);
        a1b.A04 = false;
        a1b.A02 = c190138xS;
        AbstractC42681u7.A02(null, null, new C29046Dm8(fbUserSession, a1b, null, 24), AbstractC93754aD.A10(), 3);
    }
}
