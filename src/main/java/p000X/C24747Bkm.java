package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkm */
/* loaded from: classes6.dex */
public final class C24747Bkm extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public EBA A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA09;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2X(this.A03);
        MigColorScheme migColorScheme = this.A01;
        c93934aXA0h.A2T(migColorScheme);
        c93934aXA0h.A2U(this.A05 ? EnumC34121dP.A02 : EnumC34121dP.A03);
        c93934aXA0h.A2a(false);
        if (this.A06) {
            int i = AbstractC93944aY.A00;
            FbUserSession fbUserSession = this.A00;
            boolean z = this.A04;
            C22464Am4 c22464Am4 = new C22464Am4(this, 10);
            C18P.A1J(fbUserSession, migColorScheme);
            CAe cAe = new CAe();
            cAe.A00 = fbUserSession;
            cAe.A03 = z;
            cAe.A01 = migColorScheme;
            cAe.A02 = c22464Am4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c93954aZA09 = cAe;
        } else if (this.A07) {
            int i2 = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, 2132029008);
            dbaA02.A0B(this.A01);
            dbaA02.A05 = this.A04;
            DBA.A06(dbaA02, c2h4A0V, 2132029008);
            dbaA02.A0A(new DS1(this, 5));
            c93954aZA09 = dbaA02.A09();
        } else {
            c93954aZA09 = null;
        }
        c93934aXA0h.A2W(c93954aZA09);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0h, C28260DSg.A00(this, 69));
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
