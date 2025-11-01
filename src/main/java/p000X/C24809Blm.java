package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Blm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24809Blm extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C26834CkJ A04;
    public MigColorScheme A05;
    public String A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA03;
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C29687Dwg.A01(this, 40), new Object[]{null});
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29298DqN.A00);
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A05)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0A) {
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, 2132030531);
            dbaA02.A0B(this.A05);
            dbaA02.A04 = "HsmPinSetupComponent-skip";
            DBA.A06(dbaA02, c2h4A0V, 2132030531);
            dbaA02.A05 = true;
            c93954aZA03 = DBA.A03(dbaA02, this, 51);
        } else {
            c93954aZA03 = null;
        }
        EnumC34121dP enumC34121dP = this.A09 ? EnumC34121dP.A02 : EnumC34121dP.A03;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        MigColorScheme migColorScheme = this.A05;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(false);
        c93934aXA05.A2U(enumC34121dP);
        c93934aXA05.A2W(c93954aZA03);
        AbstractC22353AkE.A1Q(migColorScheme, c93934aXA05);
        C28261DSh.A01(c2h4A0V, c93934aXA05, this, 87);
        c2h4A0V.A00(D0V.A01(c2h4A0V, new C22549AnT(0, c2jgA0T, objA00, this)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.FLEX_END;
        C29X c29xA0L = AbstractC22362AkN.A0L(null, AbstractC22354AkF.A00(), 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V2.A00);
        c22934Au6A05.A2M(!this.A08);
        c22934Au6A05.A2L("");
        c22934Au6A05.A2R(this.A05);
        C22934Au6.A08(c22934Au6A05, c2h4A0V2, this.A01);
        C22934Au6.A07(c2h4A0V2, c22934Au6A05, this, 102);
        return AbstractC165607oQ.A0Y(C2H5.A0K(c41681s62, c2h4A0V2, c29xA0L, c28u, null, enumC49622Gn), c41681s6, c2h4A0V, c29xA0I);
    }
}
