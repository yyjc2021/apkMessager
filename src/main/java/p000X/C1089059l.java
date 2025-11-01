package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.59l */
/* loaded from: classes4.dex */
public final class C1089059l implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1089159m c1089159m = (C1089159m) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, c1089159m);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A0K();
        MigColorScheme migColorScheme = c1089159m.A00;
        CharSequence charSequence = c1089159m.A03;
        CharSequence charSequence2 = c1089159m.A02;
        CharSequence charSequence3 = c1089159m.A01;
        Function1 function1 = c1089159m.A05;
        Integer num = c1089159m.A04;
        C18P.A1J(migColorScheme, charSequence);
        C24750yX.A0G(function1, 7);
        C154757Km c154757Km = new C154757Km();
        c154757Km.A01 = migColorScheme;
        c154757Km.A00 = fbUserSession;
        c154757Km.A04 = charSequence;
        c154757Km.A03 = charSequence2;
        c154757Km.A02 = charSequence3;
        c154757Km.A05 = num;
        c154757Km.A06 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c154757Km);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1089159m.class;
    }
}
