package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AV */
/* loaded from: classes4.dex */
public final class C5AV implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AW c5aw = (C5AW) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, c5aw);
        C1083956z c1083956zA00 = AbstractC1083856y.A00(c5aw.A05);
        if (c1083956zA00 == null) {
            throw AnonymousClass001.A0O();
        }
        UserKey userKeyA0a = C18N.A0a(c5aw.A06);
        InterfaceC60216UDy interfaceC60216UDy = c5aw.A07;
        String str = c5aw.A04;
        BTM btm = c5aw.A00;
        BTM btm2 = c5aw.A01;
        EAX eax = c5aw.A02;
        MigColorScheme migColorScheme = c5aw.A03;
        C24750yX.A0G(btm, 7);
        C18O.A1Q(btm2, 8, eax);
        C24750yX.A0G(migColorScheme, 10);
        C24794BlX c24794BlX = new C24794BlX();
        c24794BlX.A03 = c41681s6;
        c24794BlX.A00 = fbUserSession;
        c24794BlX.A05 = c1083956zA00;
        c24794BlX.A07 = userKeyA0a;
        c24794BlX.A09 = interfaceC60216UDy;
        c24794BlX.A08 = str;
        c24794BlX.A01 = btm;
        c24794BlX.A02 = btm2;
        c24794BlX.A04 = eax;
        c24794BlX.A06 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24794BlX;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AW.class;
    }
}
