package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableMultimap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MU */
/* loaded from: classes5.dex */
public final class C9MU extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C1GB A02;
    public InterfaceC22058Aeu A03;
    public InterfaceC22059Aev A04;
    public InterfaceC22221Ahy A05;
    public InterfaceC22208Ahj A06;
    public InterfaceC22060Aew A07;
    public InterfaceC22184AhD A08;
    public ImmutableMultimap A09;
    public String A0A;
    public String A0B;
    public Function1 A0C;
    public boolean A0D;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableMultimap immutableMultimap = this.A09;
        boolean zIsEmpty = immutableMultimap.isEmpty();
        boolean z = this.A0D;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0P = AbstractC165637oT.A0P(C61672qw.A00(null, num, 1.0f, 1), C0RG.A0N, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GO c2goA00 = C2GL.A00(c41681s62);
        c2goA00.A2P(this.A02);
        c2goA00.A20(AnonymousClass277.BOTTOM, zIsEmpty ? 0 : AbstractC165617oR.A02(c2h4A0V, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014)));
        c2h4A0V.A00(c2goA00.A2N());
        C29X c29xA00 = C61672qw.A00(null, num, 0.0f, 1);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61692qy.A01(c29xA00, num2, c2gd, 1), num2, 1, AbstractC165617oR.A07(this.A00)), C0RG.A0j, 1, AbstractC480029j.A05(c2h4A0V, 2132344911));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A01;
        String str = this.A0A;
        InterfaceC22221Ahy interfaceC22221Ahy = this.A05;
        InterfaceC22208Ahj interfaceC22208Ahj = this.A06;
        InterfaceC22184AhD interfaceC22184AhD = this.A08;
        InterfaceC22060Aew interfaceC22060Aew = this.A07;
        InterfaceC22058Aeu interfaceC22058Aeu = this.A03;
        Function1 function1 = this.A0C;
        String str2 = this.A0B;
        C18O.A1M(fbUserSession, 1, str);
        AbstractC93764aE.A14(interfaceC22221Ahy, interfaceC22208Ahj, interfaceC22184AhD);
        AbstractC165637oT.A1O(interfaceC22060Aew, interfaceC22058Aeu);
        C9MS c9ms = new C9MS();
        c9ms.A00 = fbUserSession;
        c9ms.A06 = immutableMultimap;
        c9ms.A0A = z;
        c9ms.A07 = str;
        c9ms.A02 = interfaceC22221Ahy;
        c9ms.A03 = interfaceC22208Ahj;
        c9ms.A05 = interfaceC22184AhD;
        c9ms.A04 = interfaceC22060Aew;
        c9ms.A01 = interfaceC22058Aeu;
        c9ms.A09 = function1;
        c9ms.A08 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(AbstractC165607oQ.A0c(c9ms, c41681s62, c2h4A0V2, c29xA002), c41681s6, c2h4A0V, c29xA0P);
    }
}
