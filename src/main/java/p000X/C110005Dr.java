package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Dr */
/* loaded from: classes4.dex */
public final class C110005Dr implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C110015Ds c110015Ds = (C110015Ds) interfaceC162297iV;
        AbstractC93754aD.A1K(fbUserSession, c110015Ds);
        C154657Kc c154657Kc = new C154657Kc();
        c154657Kc.A00 = fbUserSession;
        c154657Kc.A01 = c110015Ds;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154657Kc;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C110015Ds.class;
    }
}
