package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMultimap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MS extends C1H4 {
    public FbUserSession A00;
    public InterfaceC22058Aeu A01;
    public InterfaceC22221Ahy A02;
    public InterfaceC22208Ahj A03;
    public InterfaceC22060Aew A04;
    public InterfaceC22184AhD A05;
    public ImmutableMultimap A06;
    public String A07;
    public String A08;
    public Function1 A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C170777yA c170777yA;
        C24750yX.A0G(c479229a, 0);
        ImmutableMultimap immutableMultimap = this.A06;
        boolean zIsEmpty = immutableMultimap.isEmpty();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (zIsEmpty) {
            c170777yA = null;
        } else {
            FbUserSession fbUserSession = this.A00;
            boolean z = this.A0A;
            String str = this.A07;
            InterfaceC22221Ahy interfaceC22221Ahy = this.A02;
            InterfaceC22208Ahj interfaceC22208Ahj = this.A03;
            InterfaceC22184AhD interfaceC22184AhD = this.A05;
            InterfaceC22060Aew interfaceC22060Aew = this.A04;
            c170777yA = new C170777yA(fbUserSession, null, this.A01, interfaceC22221Ahy, interfaceC22208Ahj, interfaceC22060Aew, interfaceC22184AhD, immutableMultimap, str, this.A08, this.A09, z);
        }
        c2h4A0V.A00(c170777yA);
        FbUserSession fbUserSession2 = this.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 1, AbstractC165617oR.A04());
        InterfaceC22208Ahj interfaceC22208Ahj2 = this.A03;
        InterfaceC22184AhD interfaceC22184AhD2 = this.A05;
        boolean z2 = this.A0A;
        AbstractC93764aE.A0k(1, fbUserSession2, interfaceC22208Ahj2, interfaceC22184AhD2);
        IN0 in0 = new IN0();
        in0.A00 = fbUserSession2;
        in0.A01 = c29xA00;
        in0.A02 = interfaceC22208Ahj2;
        in0.A03 = interfaceC22184AhD2;
        in0.A04 = immutableMultimap;
        in0.A05 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(in0);
        return C2H5.A0V(c41681s6, c2h4A0V);
    }
}
