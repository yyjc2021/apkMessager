package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Bu */
/* loaded from: classes4.dex */
public final class C109515Bu implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C109525Bv c109525Bv = (C109525Bv) interfaceC162277iT;
        AbstractC93754aD.A1K(fbUserSession, c109525Bv);
        C24138Bax c24138Bax = new C24138Bax();
        c24138Bax.A00 = fbUserSession;
        c24138Bax.A01 = c109525Bv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24138Bax;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109525Bv.class;
    }
}
