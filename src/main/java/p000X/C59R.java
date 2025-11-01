package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.59R */
/* loaded from: classes4.dex */
public final class C59R implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C59S c59s = (C59S) interfaceC163557ke;
        AbstractC93754aD.A1K(fbUserSession, c59s);
        C154637Ka c154637Ka = new C154637Ka();
        c154637Ka.A00 = fbUserSession;
        c154637Ka.A01 = c59s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154637Ka;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C59S.class;
    }
}
