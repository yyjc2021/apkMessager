package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bok, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24993Bok extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function1 A02;
    public Function1 A03;
    public C0WF A04;

    private final C58G A05(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, String str, Function1 function1, boolean z) {
        C58H c58hA05 = C58G.A05(interfaceC881248q.AgU());
        c58hA05.A2L(str);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme = this.A01;
        c1083656wA0c.A03 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme, "", 0);
        c1083656wA0c.A08(str);
        c1083656wA0c.A05(migColorScheme);
        return AbstractC22360AkL.A0Y(c58hA05, new DRE(4, function1, z), c1083656wA0c);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC34131dQ enumC34131dQ;
        int i;
        EnumC34131dQ enumC34131dQ2;
        int i2;
        C24750yX.A0G(c479229a, 0);
        BSk bSk = (BSk) AbstractC51082Nu.A00(c479229a, this.A04);
        C29Y c29y = C29X.A02;
        C29X c29xA0g = AbstractC22362AkN.A0g(C61682qx.A00(AbstractC165637oT.A0V(C0RG.A00, C28u.FLEX_START, 1), C0RG.A1G, 0, AbstractC165617oR.A06()), C0RG.A0u, false);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = bSk.A02;
        if (z) {
            enumC34131dQ = EnumC34131dQ.A14;
            i = 2132034707;
        } else {
            enumC34131dQ = EnumC34131dQ.A15;
            i = 2132034706;
        }
        c2h4A0V.A00(A05(enumC34131dQ, c2h4A0V, AbstractC480029j.A08(c2h4A0V, i), this.A03, !z));
        boolean z2 = bSk.A01;
        if (z2) {
            enumC34131dQ2 = EnumC34131dQ.A30;
            i2 = 2132033153;
        } else {
            enumC34131dQ2 = EnumC34131dQ.A31;
            i2 = 2132023537;
        }
        return AbstractC165607oQ.A0Y(A05(enumC34131dQ2, c2h4A0V, AbstractC480029j.A08(c2h4A0V, i2), this.A02, !z2), c41681s6, c2h4A0V, c29xA0g);
    }
}
