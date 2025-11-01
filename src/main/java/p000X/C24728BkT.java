package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BkT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24728BkT extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C57162hE A02;
    public C26835CkK A03;
    public MigColorScheme A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C29688Dwh.A01(this, 3), new Object[]{this.A02});
        C2JG c2jgA00 = C2JB.A00(c479229a, C29299DqO.A00);
        C2JI.A00(c479229a, C29688Dwh.A01(c2jgA00, 2), AnonymousClass001.A1Z(this.A00));
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC165607oQ.A0d(null, AbstractC22358AkJ.A0n(C0RG.A00, this.A04.BHB())));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2T(this.A04);
        c93934aXA0X.A2U(this.A07 ? EnumC34121dP.A02 : EnumC34121dP.A06);
        C28261DSh.A01(c2h4A0V, c93934aXA0X, this, 89);
        c2h4A0V.A00(D0V.A01(c2h4A0V, new C22549AnT(1, c2jgA00, objA00, this)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.FLEX_END;
        C29X c29xA0L = AbstractC22362AkN.A0L(null, AbstractC22354AkF.A00(), 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V2.A00);
        c22934Au6A05.A2M(!this.A06);
        c22934Au6A05.A2R(this.A04);
        C22934Au6.A08(c22934Au6A05, c2h4A0V2, 2132022312);
        C22934Au6.A07(c2h4A0V2, c22934Au6A05, this, MinidumpReader.MODULE_FULL_SIZE);
        return AbstractC165607oQ.A0Y(C2H5.A0K(c41681s62, c2h4A0V2, c29xA0L, c28u, null, enumC49622Gn), c41681s6, c2h4A0V, c29xA0I);
    }
}
