package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bnu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24941Bnu extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;

    private final AnonymousClass271 A05(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, int i, long j) {
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        MigColorScheme migColorScheme = this.A01;
        Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, migColorScheme.BCP());
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, C18O.A05(enumC45451zD)), 0, j);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24750yX.A0F(drawableA0A);
        long jA05 = C18O.A05(EnumC45451zD.A04);
        C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC22354AkF.A0o(0, jA05), 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22363AkO.A0w(drawableA0A, c41681s6, c2h4A0V, c29xA0M, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
        AbstractC22356AkH.A1N(c2heA0p, i);
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A0t(24.0f);
        AbstractC165627oS.A1G(c2heA0p.A2N(), c41681s6, c2h4A0V2, c2h4A0V);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0Y);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2h(2132021656);
        c2heA05.A2D(true);
        c2heA05.A2a();
        c2heA05.A2U();
        c2heA05.A2p(this.A01);
        c2heA05.A2Q();
        c2heA05.A0s(48.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD);
        c2heA05.A0r(24.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A30;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        c2h4A0V.A00(A05(enumC34131dQ, c2h4A0V, 2132021657, C18O.A05(enumC45451zD2)));
        c2h4A0V.A00(A05(EnumC34131dQ.A6q, c2h4A0V, 2132021652, C18O.A05(enumC45451zD2)));
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(A05(EnumC34131dQ.A4s, c2h4A0V, 2132021655, AbstractC22357AkI.A07()), c41681s6, c2h4A0V);
        C41681s6 c41681s62 = c2h4A0P.A00;
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        MigColorScheme migColorScheme = this.A01;
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2P(2132021653);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        long jA05 = C18O.A05(enumC45451zD3);
        long jA052 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A0G;
        AbstractC49322Fi.A00(c24067BZoA05, AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num, 0, jA052), 0, jA05));
        c2h4A0P.A00(C24067BZo.A06(DFG.A00(this, 55), c24067BZoA05));
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
        c22934Au6A05.A2R(migColorScheme);
        c22934Au6A05.A2P(2132021654);
        AbstractC49322Fi.A00(c22934Au6A05, C61682qx.A00(AbstractC22362AkN.A0c(null, enumC45451zD, num, 0), C0RG.A0D, 0, C18O.A05(enumC45451zD3)));
        AbstractC165627oS.A1G(C22934Au6.A06(c22934Au6A05, this, 56), c41681s6, c2h4A0P, c2h4A0V);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
