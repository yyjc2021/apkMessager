package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.Blo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24811Blo extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C57162hE A02;
    public C27134CpQ A03;
    public ViewState A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, C22452Als.A00(this, 19), new Object[]{this.A04}));
        Object objA00 = C2J4.A00(c479229a, C22452Als.A00(this, 18), new Object[]{this.A02});
        C2JG c2jgA00 = C2JB.A00(c479229a, C29305DqU.A00);
        C2JI.A00(c479229a, C22452Als.A00(c2jgA00, 17), AnonymousClass001.A1Z(this.A00));
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A05.BHB()), 2)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2a(false);
        MigColorScheme migColorScheme = this.A05;
        c93934aXA0X.A2T(migColorScheme);
        C28261DSh.A03(c93934aXA0X, this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        c93934aXA0X.A2X("");
        if (this.A07) {
            c93934aXA0X.A2P();
        }
        if (this.A0A) {
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, 2132029856);
            dbaA02.A0B(migColorScheme);
            dbaA02.A04 = "restore_skip";
            DBA.A06(dbaA02, c2h4A0V, 2132029856);
            DBA.A05(c93934aXA0X, dbaA02, this, 58);
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        c2h4A0V.A00(D0V.A01(c2h4A0V, new C29728DxL(1, this, objA00, c2jgA00, zA1U)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.FLEX_END;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0L(null, AbstractC22354AkF.A00(), 0), C0RG.A0D, "EbOneTimeCodeRestoreComponent-bottomButton", 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A06 || this.A09) {
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V2.A00);
            c22934Au6A05.A2M(!zA1U);
            c22934Au6A05.A2R(this.A05);
            C22934Au6.A08(c22934Au6A05, c2h4A0V2, 2132029566);
            C22934Au6.A07(c2h4A0V2, c22934Au6A05, this, 143);
        } else {
            C22934Au6 c22934Au6A052 = C22933Au5.A05(c2h4A0V2.A00);
            c22934Au6A052.A2M(!zA1U);
            c22934Au6A052.A2R(this.A05);
            C22934Au6.A08(c22934Au6A052, c2h4A0V2, 2132029554);
            C22934Au6.A07(c2h4A0V2, c22934Au6A052, this, 144);
        }
        return AbstractC165607oQ.A0Y(C2H5.A0K(c41681s62, c2h4A0V2, c29xA01, c28u, null, enumC49622Gn), c41681s6, c2h4A0V, c29xA0I);
    }
}
