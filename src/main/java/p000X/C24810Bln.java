package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bln, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24810Bln extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C57162hE A03;
    public C26835CkK A04;
    public AbstractC26031CPa A05;
    public MigColorScheme A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA03;
        int i;
        C24750yX.A0G(c479229a, 0);
        Object objA01 = C272118f.A01(69450);
        Object objA00 = C2J4.A00(c479229a, C29688Dwh.A01(this, 5), new Object[]{this.A03});
        C2JG c2jgA00 = C2JB.A00(c479229a, C29300DqP.A00);
        C2JI.A00(c479229a, C29688Dwh.A01(c2jgA00, 4), AnonymousClass001.A1Z(this.A01));
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A06)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A09) {
            int i2 = AbstractC93944aY.A00;
            int i3 = this.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, i3);
            dbaA02.A0B(this.A06);
            dbaA02.A04 = "HsmPinRestoreComponent-skip";
            DBA.A06(dbaA02, c2h4A0V, i3);
            dbaA02.A05 = !this.A08;
            c93954aZA03 = DBA.A03(dbaA02, this, 52);
        } else {
            c93954aZA03 = null;
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2T(this.A06);
        c93934aXA0X.A2U(this.A0A ? EnumC34121dP.A02 : EnumC34121dP.A06);
        c93934aXA0X.A2W(c93954aZA03);
        C28261DSh.A03(c93934aXA0X, this, 90);
        c93934aXA0X.A2X("");
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        c2h4A0V.A00(D0V.A01(c2h4A0V, C29979E3u.A00(objA01, c2jgA00, this, objA00, 26)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.FLEX_END;
        C29X c29xA0L = AbstractC22362AkN.A0L(null, AbstractC22354AkF.A00(), 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V2.A00);
        c22934Au6A05.A2M(!this.A08);
        c22934Au6A05.A27("HsmPinRestoreComponent-bottomCta");
        c22934Au6A05.A2R(this.A06);
        AbstractC26031CPa abstractC26031CPa = this.A05;
        if (C24750yX.areEqual(abstractC26031CPa, C25680C3n.A00)) {
            i = 2132031791;
        } else if (C24750yX.areEqual(abstractC26031CPa, C25681C3o.A00)) {
            i = 2132031792;
        } else if (C24750yX.areEqual(abstractC26031CPa, C3p.A00)) {
            i = 2132031794;
        } else if (C24750yX.areEqual(abstractC26031CPa, C25679C3m.A00)) {
            i = 2132031790;
        } else {
            if (!(abstractC26031CPa instanceof C25678C3l)) {
                throw C18N.A16();
            }
            i = 2132031793;
        }
        C22934Au6.A08(c22934Au6A05, c2h4A0V2, i);
        C22934Au6.A07(c2h4A0V2, c22934Au6A05, this, 109);
        return AbstractC165607oQ.A0Y(C2H5.A0K(c41681s62, c2h4A0V2, c29xA0L, c28u, null, enumC49622Gn), c41681s6, c2h4A0V, c29xA0I);
    }
}
