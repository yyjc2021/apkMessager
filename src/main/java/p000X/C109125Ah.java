package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ah */
/* loaded from: classes4.dex */
public final class C109125Ah implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C109135Ai c109135Ai = (C109135Ai) interfaceC163557ke;
        C18P.A1I(c41681s6, c109135Ai);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A0K();
        anonymousClass273A00.A0T();
        C24088Ba9 c24088Ba9 = new C24088Ba9();
        c24088Ba9.A00 = c109135Ai;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c24088Ba9);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C109135Ai.class;
    }
}
