package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.BsG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25204BsG extends C1H4 {
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final C57162hE A03;
    public final E6X A04;
    public final MigColorScheme A05;
    public final Integer A06;
    public final Integer A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final int A0F;
    public final boolean A0G;

    public C25204BsG(FbUserSession fbUserSession, C57162hE c57162hE, E6X e6x, MigColorScheme migColorScheme, Integer num, Integer num2, String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        AbstractC165637oT.A1P(fbUserSession, num, migColorScheme);
        C24750yX.A0G(e6x, 5);
        this.A02 = fbUserSession;
        this.A07 = num;
        this.A0F = i;
        this.A05 = migColorScheme;
        this.A04 = e6x;
        this.A01 = i2;
        this.A00 = i3;
        this.A09 = z;
        this.A0B = z2;
        this.A06 = num2;
        this.A08 = str;
        this.A03 = c57162hE;
        this.A0D = z3;
        this.A0A = z4;
        this.A0C = z5;
        this.A0E = z6;
        this.A0G = z7;
    }

    public static final String A05(C25204BsG c25204BsG) {
        Integer num = c25204BsG.A07;
        return AbstractC10760Rg.A0P(num != null ? 1 - num.intValue() != 0 ? "Initial" : "Confirmation" : StrictModeDI.empty, '_', c25204BsG.A0F);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00df  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C26T c26tA0K;
        DBA dbaA02;
        S2B ds3;
        C93954aZ c93954aZA09;
        String strA0q;
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C29688Dwh.A01(this, 7), new Object[]{this.A03});
        C2JG c2jgA00 = C2JB.A00(c479229a, C29301DqQ.A00);
        C2JI.A00(c479229a, C29688Dwh.A01(c2jgA00, 6), new Object[]{A05(this)});
        boolean z = (this.A0B || (strA0q = AbstractC22352AkD.A0q(c2jgA00)) == null || strA0q.length() != 6) ? false : true;
        if (this.A0G) {
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
            C28u c28u = C28u.FLEX_END;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, AbstractC22359AkK.A07());
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V.A00);
            c22934Au6A05.A2L("");
            c22934Au6A05.A27("HsmPinSetupComponent-moreOptions");
            c22934Au6A05.A2R(this.A05);
            C22934Au6.A08(c22934Au6A05, c2h4A0V, 2132018838);
            C22934Au6.A07(c2h4A0V, c22934Au6A05, this, 110);
            c26tA0K = C2H5.A0K(c41681s6, c2h4A0V, c29xA00, c28u, null, enumC49622Gn);
        } else {
            c26tA0K = null;
        }
        MigColorScheme migColorScheme = this.A05;
        if (this.A07 != C0RG.A00) {
            int i = AbstractC93944aY.A00;
            int i2 = this.A00;
            dbaA02 = DBA.A02(c479229a, i2);
            dbaA02.A0B(migColorScheme);
            dbaA02.A04 = "HsmPinSetupComponent-submit";
            DBA.A06(dbaA02, c479229a, i2);
            dbaA02.A05 = z;
            ds3 = new DS3(c2jgA00, this, 21);
        } else {
            if (!this.A0E) {
                c93954aZA09 = null;
                C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c479229a.A06, false);
                c93934aXA0X.A2a(false);
                c93934aXA0X.A2T(migColorScheme);
                c93934aXA0X.A2W(c93954aZA09);
                C28261DSh.A03(c93934aXA0X, this, 91);
                c93934aXA0X.A2X("");
                c93934aXA0X.A2U(!this.A0D ? this.A0A ? EnumC34121dP.A03 : EnumC34121dP.A02 : EnumC34121dP.A06);
                return D0V.A00(c93934aXA0X.A2N(), c26tA0K, c479229a, migColorScheme, new C22549AnT(2, c2jgA00, objA00, this));
            }
            int i3 = AbstractC93944aY.A00;
            dbaA02 = DBA.A02(c479229a, 2132030531);
            dbaA02.A0B(migColorScheme);
            dbaA02.A04 = "HsmPinSetupComponent-skip";
            DBA.A06(dbaA02, c479229a, 2132030531);
            dbaA02.A05 = true;
            ds3 = DSI.A01(this, 53);
        }
        dbaA02.A01 = ds3;
        c93954aZA09 = dbaA02.A09();
        C93934aX c93934aXA0X2 = AbstractC22355AkG.A0X(c479229a.A06, false);
        c93934aXA0X2.A2a(false);
        c93934aXA0X2.A2T(migColorScheme);
        c93934aXA0X2.A2W(c93954aZA09);
        C28261DSh.A03(c93934aXA0X2, this, 91);
        c93934aXA0X2.A2X("");
        c93934aXA0X2.A2U(!this.A0D ? this.A0A ? EnumC34121dP.A03 : EnumC34121dP.A02 : EnumC34121dP.A06);
        return D0V.A00(c93934aXA0X2.A2N(), c26tA0K, c479229a, migColorScheme, new C22549AnT(2, c2jgA00, objA00, this));
    }
}
