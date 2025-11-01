package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5C8 */
/* loaded from: classes4.dex */
public final class C5C8 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5C9 c5c9 = (C5C9) interfaceC162277iT;
        AbstractC93754aD.A1K(fbUserSession, c5c9);
        C24147Bb6 c24147Bb6 = new C24147Bb6();
        c24147Bb6.A00 = fbUserSession;
        c24147Bb6.A01 = c5c9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24147Bb6;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5C9.class;
    }
}
