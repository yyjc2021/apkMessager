package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.596 */
/* loaded from: classes4.dex */
public final class AnonymousClass596 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        AnonymousClass597 anonymousClass597 = (AnonymousClass597) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, anonymousClass597);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        long j = anonymousClass597.A00;
        InterfaceC163557ke interfaceC163557ke2 = anonymousClass597.A01;
        MigColorScheme migColorScheme = anonymousClass597.A06;
        C30461EOj c30461EOj = anonymousClass597.A02;
        EnumC681038m enumC681038m = anonymousClass597.A07;
        C34211GCr c34211GCr = anonymousClass597.A03;
        C27543Cx4 c27543Cx4 = anonymousClass597.A04;
        C27289Cs3 c27289Cs3 = anonymousClass597.A05;
        Integer num = anonymousClass597.A09;
        Integer num2 = anonymousClass597.A08;
        C18O.A1M(interfaceC163557ke2, 3, migColorScheme);
        AbstractC93764aE.A14(c45761zkA0O, c30461EOj, enumC681038m);
        C18O.A1Q(c34211GCr, 8, c27543Cx4);
        C24750yX.A0G(c27289Cs3, 10);
        C31976Ewg c31976Ewg = new C31976Ewg();
        c31976Ewg.A01 = fbUserSession;
        c31976Ewg.A00 = j;
        c31976Ewg.A03 = interfaceC163557ke2;
        c31976Ewg.A08 = migColorScheme;
        c31976Ewg.A02 = c45761zkA0O;
        c31976Ewg.A04 = c30461EOj;
        c31976Ewg.A09 = enumC681038m;
        c31976Ewg.A05 = c34211GCr;
        c31976Ewg.A06 = c27543Cx4;
        c31976Ewg.A07 = c27289Cs3;
        c31976Ewg.A0B = num;
        c31976Ewg.A0A = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31976Ewg;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass597.class;
    }
}
