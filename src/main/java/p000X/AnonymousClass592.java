package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.592 */
/* loaded from: classes4.dex */
public final class AnonymousClass592 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        AnonymousClass593 anonymousClass593 = (AnonymousClass593) interfaceC163557ke;
        C24750yX.A0G(anonymousClass593, 2);
        CharSequence charSequence = anonymousClass593.A00;
        C24750yX.A0G(charSequence, 1);
        IOK iok = new IOK();
        iok.A00 = charSequence;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iok;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass593.class;
    }
}
