package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5E0 */
/* loaded from: classes4.dex */
public final class C5E0 implements InterfaceC163567kf {
    public static C5EL A00(FbUserSession fbUserSession, C1GB c1gb, C57A c57a) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(c57a, 3);
        return new C5EL(fbUserSession, c1gb, c57a);
    }

    @Override // p000X.InterfaceC163567kf
    public /* bridge */ /* synthetic */ C1GB AJj(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC162267iS interfaceC162267iS) {
        return A00(fbUserSession, c1gb, (C57A) interfaceC162267iS);
    }

    @Override // p000X.InterfaceC163567kf
    public Class BH9() {
        return C57A.class;
    }
}
