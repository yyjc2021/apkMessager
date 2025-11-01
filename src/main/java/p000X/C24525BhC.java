package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BhC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24525BhC extends C1H4 {
    public FbUserSession A00;
    public EAH A01;
    public MigColorScheme A02;
    public BQR A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58G c58gA0Y;
        C58G c58gA0Y2;
        C58G c58gA0Y3;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29X c29xA0E = AbstractC22362AkN.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A03.A01.A00) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C58H c58hA05 = C58G.A05(c41681s62);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132031117);
            MigColorScheme migColorScheme = this.A02;
            c1083656wA0c.A05(migColorScheme);
            AbstractC22364AkP.A0j(C41681s6.A00(c41681s62), C5D0.A05, c1083656wA0c, migColorScheme, c45761zkA0K.A04(EnumC34131dQ.A6J));
            c58gA0Y = AbstractC22360AkL.A0Y(c58hA05, DRS.A00(this, 155), c1083656wA0c);
        } else {
            c58gA0Y = null;
        }
        c2h4A0V.A00(c58gA0Y);
        if (this.A03.A01.A02) {
            C41681s6 c41681s63 = c2h4A0V.A00;
            C58H c58hA052 = C58G.A05(c41681s63);
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c2, c2h4A0V, this.A04 ? 2132031598 : 2132034947);
            MigColorScheme migColorScheme2 = this.A02;
            c1083656wA0c2.A05(migColorScheme2);
            c1083656wA0c2.A03 = C5D0.A05.A02(C41681s6.A00(c41681s63), "", c45761zkA0K.A01(), migColorScheme2.Ajl());
            c1083656wA0c2.A04(EnumC1083756x.DESTRUCTIVE);
            c58gA0Y2 = AbstractC22360AkL.A0Y(c58hA052, DRS.A00(this, 154), c1083656wA0c2);
        } else {
            c58gA0Y2 = null;
        }
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c58gA0Y2, c2h4A0V);
        C58H c58hA053 = C58G.A05(c41681s6A0M);
        C1083656w c1083656wA0c3 = AbstractC22352AkD.A0c();
        AbstractC22354AkF.A1U(c1083656wA0c3, c2h4A0V, 2132021068);
        MigColorScheme migColorScheme3 = this.A02;
        c1083656wA0c3.A05(migColorScheme3);
        C158027b5 c158027b5 = C5D0.A05;
        Context contextA00 = C41681s6.A00(c41681s6A0M);
        c1083656wA0c3.A03 = c158027b5.A02(contextA00, "", c45761zkA0K.A04(EnumC34131dQ.A2H), migColorScheme3.B7P());
        c1083656wA0c3.A01();
        DRS.A02(c1083656wA0c3, this, 153);
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c3.A00(), c58hA053);
        if (this.A03.A01.A01) {
            C58H c58hA054 = C58G.A05(c41681s6A0M);
            C1083656w c1083656wA0c4 = AbstractC22352AkD.A0c();
            AbstractC22354AkF.A1U(c1083656wA0c4, c2h4A0V, 2132031644);
            MigColorScheme migColorScheme4 = this.A02;
            c1083656wA0c4.A05(migColorScheme4);
            C24750yX.A0C(contextA00);
            c1083656wA0c4.A03 = c158027b5.A02(contextA00, "", c45761zkA0K.A04(EnumC34131dQ.A1h), migColorScheme4.B7P());
            c1083656wA0c4.A01();
            c58gA0Y3 = AbstractC22360AkL.A0Y(c58hA054, DRS.A00(this, 156), c1083656wA0c4);
        } else {
            c58gA0Y3 = null;
        }
        return AbstractC165607oQ.A0Y(c58gA0Y3, c41681s6, c2h4A0V, c29xA0E);
    }
}
