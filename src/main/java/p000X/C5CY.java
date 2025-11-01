package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5CY */
/* loaded from: classes4.dex */
public final class C5CY implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5CZ c5cz = (C5CZ) e7d;
        AbstractC93764aE.A0j(0, fbUserSession, c5cz, c79793nF);
        C24290BdP c24290BdP = new C24290BdP();
        c24290BdP.A00 = fbUserSession;
        c24290BdP.A02 = c5cz;
        c24290BdP.A01 = c79793nF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24290BdP;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5CZ.class;
    }
}
