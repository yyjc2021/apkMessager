package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BoS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24975BoS extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("TimelineViewCardComponent");
    public float A00;
    public float A01;
    public BQT A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        c6g4A05.A0V(this.A00);
        c6g4A05.A0q(80.0f);
        c6g4A05.A1o(c28u);
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2P(this.A02.A04);
        AbstractC165617oR.A1A(c53eA06);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        MigColorScheme migColorScheme = this.A03;
        c53gA0E.A03(migColorScheme.Az7());
        c53gA0E.A0M = true;
        AbstractC165607oQ.A1J(c53gA0E, AbstractC165637oT.A05(c2h4A0V, this.A01));
        c53gA0E.A01(InterfaceC84623wX.A0A);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T(A04);
        c6g4A05.A2d(AbstractC165617oR.A0E(c53eA06));
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme);
        c6g4A05.A2X(migColorScheme.AlR());
        c6g4A05.A2S(16.0f);
        c6g4A05.A2U(4.0f);
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme);
        return AbstractC22354AkF.A0Y(c6g4A05.A2N(), c41681s6, c2h4A0V);
    }
}
