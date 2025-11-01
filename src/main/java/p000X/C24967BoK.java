package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BoK */
/* loaded from: classes6.dex */
public final class C24967BoK extends C1H4 {
    public static final long A04 = AbstractC165627oS.A0E();
    public FbUserSession A00;
    public C1GB A01;
    public E7H A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        long j = A04;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, Double.doubleToRawLongBits(50.0d)), 0, j);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C79063lu c79063luA05 = C79053lt.A05(c41681s62);
        c79063luA05.A2R(this.A00);
        c79063luA05.A2Y(this.A03);
        AbstractC22353AkE.A1P(c79063luA05, c2h4A0V, 2132020102);
        c79063luA05.A2W(EnumC84673wg.A03);
        c79063luA05.A2S(EnumC34141dR.A16);
        c79063luA05.A2P();
        AbstractC22361AkM.A1D(c79063luA05, C61682qx.A00(AbstractC165637oT.A0J(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), 10.0d, 1), C0RG.A0N, 1, j), C0RG.A1G, C29960E3b.A00(this, 49), 2);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(c79063luA05.A2O(), c41681s62, c2h4A0V);
        c2h4A0P.A00(this.A01);
        c2h4A0V.A00(C2H5.A0i(c41681s62, c2h4A0P, null, c28u));
        return C2H5.A0l(c41681s6, c2h4A0V, c29xA0L, c28u, enumC49622Gn);
    }
}
