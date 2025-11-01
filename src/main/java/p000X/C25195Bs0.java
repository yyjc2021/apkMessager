package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bs0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25195Bs0 extends C1H4 {
    public FbUserSession A00;
    public AbstractC27651CzM A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final boolean A05(C25195Bs0 c25195Bs0, String str, String str2, List list) {
        if (str.length() <= 0 || str2.length() <= 0) {
            return false;
        }
        return (!A06(c25195Bs0, list) && str.equals(c25195Bs0.A06) && c25195Bs0.A09 && str2.equals(c25195Bs0.A04)) ? false : true;
    }

    public static final boolean A06(C25195Bs0 c25195Bs0, List list) {
        Iterable iterableA1J = AbstractC16250gj.A1J(list);
        if (!(iterableA1J instanceof Collection) || !((Collection) iterableA1J).isEmpty()) {
            Iterator it = iterableA1J.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                if (!C24750yX.areEqual(list.get(iA03), c25195Bs0.A07.get(iA03))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0122  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29147Dnu.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22424AlO(this, 47));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C22424AlO(this, 46));
        C2JG c2jgA004 = C2JB.A00(c479229a, new C22424AlO(this, 45));
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29150Dnx.A00, new Object[0]);
        C57162hE c57162hE2 = (C57162hE) C2J4.A00(c479229a, C29149Dnw.A00, new Object[0]);
        C57162hE c57162hE3 = (C57162hE) C2J4.A00(c479229a, C29148Dnv.A00, new Object[0]);
        C2JI.A00(c479229a, new C22368AkU(c479229a, c57162hE, c2jgA002, this, 11), new Object[]{this.A06});
        C2JI.A00(c479229a, new C22368AkU(c479229a, c57162hE2, c2jgA003, this, 12), new Object[]{this.A04});
        C2JI.A00(c479229a, new C22532AnB(36, c2jgA004, this), new Object[]{this.A07});
        C29Y c29y = C29X.A02;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), C0RG.A01, 100.0f, 0);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132024575);
        MigColorScheme migColorScheme = this.A02;
        dbaA01.A0B(migColorScheme);
        dbaA01.A0A(new DSB(0, c2jgA004, c2jgA003, c2jgA002, this));
        dbaA01.A05 = AbstractC165627oS.A1Y(c2jgA00);
        C93954aZ c93954aZA09 = dbaA01.A09();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2b(false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132020951);
        c93934aXA0f.A2V(new C28254DSa(c2jgA002, c2jgA004, c2jgA003, this));
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0f, c93954aZA09);
        if (this.A09) {
            FbUserSession fbUserSession = this.A00;
            if (this.A08) {
                boolean z2 = AbstractC26264CaZ.A00(this.A03) == CK3.A05;
                C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s62);
                c24073BZuA06.A2Y(this.A04);
                c24073BZuA06.A1m(c57162hE2);
                AbstractC165617oR.A1H(c24073BZuA06, EnumC45451zD.A03);
                AbstractC93744aC.A1E(c24073BZuA06, EnumC45451zD.A05);
                AbstractC165617oR.A1G(c24073BZuA06, EnumC45451zD.A04);
                C24073BZu.A08(c24073BZuA06);
                C24073BZu.A0B(c24073BZuA06, new C22419AlJ(c2jgA002, c2jgA004, c2jgA00, c2jgA003, this, 5));
                C24073BZu.A0A(c24073BZuA06, c2h4A0V, 2132020950);
                c24073BZuA06.A2X(this.A02);
                C24073BZu.A09(c24073BZuA06, 200);
                c24073BZuA06.A2Q(10);
                c24073BZuA06.A2R(3);
                c24073BZuA06.A0L();
                AbstractC22355AkG.A1H(c24073BZuA06, new C22400Al0(3, c2h4A0V, c57162hE2, z2));
                C24073BZu.A07(c2h4A0V, c24073BZuA06);
            }
        }
        FbUserSession fbUserSession2 = this.A00;
        boolean z3 = this.A08;
        boolean z4 = z3 && AbstractC26264CaZ.A00(this.A03) == CK3.A06;
        C24073BZu c24073BZuA062 = C24073BZu.A06(fbUserSession2, c41681s62);
        c24073BZuA062.A2Y(this.A06);
        c24073BZuA062.A1m(c57162hE);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c24073BZuA062, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC93744aC.A1E(c24073BZuA062, enumC45451zD2);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
        AbstractC165617oR.A1G(c24073BZuA062, enumC45451zD3);
        c24073BZuA062.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A02;
        c24073BZuA062.A2W(enumC25925CJx);
        c24073BZuA062.A2b(true);
        C24073BZu.A0B(c24073BZuA062, new C22419AlJ(c2jgA004, c2jgA003, c2jgA00, c2jgA002, this, 6));
        C24073BZu.A0A(c24073BZuA062, c2h4A0V, 2132020952);
        c24073BZuA062.A2X(this.A02);
        C24073BZu.A09(c24073BZuA062, 200);
        c24073BZuA062.A2Q(10);
        c24073BZuA062.A2R(3);
        c24073BZuA062.A0L();
        AbstractC22355AkG.A1H(c24073BZuA062, new C22400Al0(4, c2h4A0V, c57162hE, z4));
        C24073BZu.A07(c2h4A0V, c24073BZuA062);
        if (z3) {
            z = AbstractC26264CaZ.A00(this.A03) == CK3.A03;
        }
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i2 = 0;
        for (String str : this.A07) {
            int i3 = i2 + 1;
            C57162hE c57162hE4 = null;
            if (i2 == 0) {
                c57162hE4 = c57162hE3;
            }
            C24073BZu c24073BZuA063 = C24073BZu.A06(fbUserSession2, c2h4A0V2.A00);
            c24073BZuA063.A2Y(str);
            AbstractC165617oR.A1H(c24073BZuA063, enumC45451zD);
            AbstractC22362AkN.A1N(c24073BZuA063, enumC45451zD2, enumC45451zD3);
            c24073BZuA063.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            c24073BZuA063.A2W(enumC25925CJx);
            c24073BZuA063.A2b(true);
            C24073BZu.A0B(c24073BZuA063, new C29738DxW(c2jgA003, c2jgA002, this, c2jgA004, c2jgA00, i2, 1));
            C24073BZu.A0A(c24073BZuA063, c2h4A0V2, 2132020949);
            c24073BZuA063.A2X(this.A02);
            C24073BZu.A09(c24073BZuA063, 80);
            c24073BZuA063.A2Q(5);
            c24073BZuA063.A2R(3);
            c24073BZuA063.A0L();
            c24073BZuA063.A1m(c57162hE4);
            AbstractC22355AkG.A1H(c24073BZuA063, new C22400Al0(2, c2h4A0V2, c57162hE4, z));
            C24073BZu.A07(c2h4A0V2, c24073BZuA063);
            i2 = i3;
        }
        return new C22828AsM(AbstractC165607oQ.A0Y(C2H5.A03(c41681s62, c2h4A0V2), c41681s6, c2h4A0V, c29xA002), c29xA00, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
    }
}
