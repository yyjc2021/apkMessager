package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5E9 */
/* loaded from: classes4.dex */
public final class C5E9 implements InterfaceC163567kf {
    @Override // p000X.InterfaceC163567kf
    public /* bridge */ /* synthetic */ C1GB AJj(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC162267iS interfaceC162267iS) {
        C5EA c5ea = (C5EA) interfaceC162267iS;
        C24750yX.A0J(c1gb, c5ea);
        C24146Bb5 c24146Bb5 = new C24146Bb5();
        c24146Bb5.A00 = c1gb;
        c24146Bb5.A01 = c5ea;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24146Bb5;
    }

    @Override // p000X.InterfaceC163567kf
    public Class BH9() {
        return C5EA.class;
    }
}
