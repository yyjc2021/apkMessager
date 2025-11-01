package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Lv */
/* loaded from: classes5.dex */
public final class C196009Lv extends C1H4 {
    public int A00;
    public int A01;
    public C0X0 A02;
    public FbUserSession A03;
    public BRP A04;
    public MigColorScheme A05;
    public String A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        ILV ilv;
        C46116Lqj c46116Lqj;
        C24750yX.A0G(c479229a, 0);
        int iIntValue = this.A04.A02.intValue();
        if (iIntValue == 0) {
            f = 0.6666667f;
        } else if (iIntValue == 1) {
            f = 1.0f;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            f = 1.3333334f;
        }
        int iA01 = C09670Ly.A01(this.A01 * f);
        BRP brp = this.A04;
        int iIntValue2 = brp.A04.intValue();
        if (iIntValue2 == 0) {
            MigColorScheme migColorScheme = this.A05;
            int i = this.A00;
            C24750yX.A0G(migColorScheme, 1);
            ILV ilv2 = new ILV();
            ilv2.A02 = migColorScheme;
            ilv2.A01 = i;
            ilv2.A00 = 18.0f;
            ilv = ilv2;
        } else if (iIntValue2 == 1) {
            FbUserSession fbUserSession = this.A03;
            MigColorScheme migColorScheme2 = this.A05;
            List list = brp.A0C;
            String str = (list == null || (c46116Lqj = (C46116Lqj) AbstractC12100Xa.A0V(list)) == null) ? null : c46116Lqj.A02;
            Integer num = brp.A02;
            String str2 = brp.A07;
            String str3 = brp.A06;
            String str4 = brp.A09;
            Integer num2 = brp.A03;
            Long l = brp.A05;
            int i2 = C9ON.A0A;
            C24750yX.A0H(fbUserSession, 1, migColorScheme2);
            C24750yX.A0G(num, 5);
            C9ON c9on = new C9ON();
            c9on.A01 = fbUserSession;
            c9on.A02 = migColorScheme2;
            c9on.A08 = str;
            c9on.A00 = 18.0f;
            c9on.A03 = num;
            c9on.A07 = str2;
            c9on.A06 = str3;
            c9on.A09 = str4;
            c9on.A04 = num2;
            c9on.A05 = l;
            ilv = c9on;
        } else if (iIntValue2 == 2) {
            FbUserSession fbUserSession2 = this.A03;
            MigColorScheme migColorScheme3 = this.A05;
            Integer num3 = brp.A02;
            String str5 = brp.A07;
            String str6 = brp.A06;
            String str7 = brp.A09;
            Integer num4 = brp.A03;
            Long l2 = brp.A05;
            C24750yX.A0G(fbUserSession2, 1);
            C18O.A1L(migColorScheme3, 2, num3);
            C9M9 c9m9 = new C9M9();
            c9m9.A00 = fbUserSession2;
            c9m9.A01 = migColorScheme3;
            c9m9.A02 = num3;
            c9m9.A06 = str5;
            c9m9.A05 = str6;
            c9m9.A07 = str7;
            c9m9.A03 = num4;
            c9m9.A04 = l2;
            ilv = c9m9;
        } else {
            if (iIntValue2 != 3) {
                throw C18N.A16();
            }
            FbUserSession fbUserSession3 = this.A03;
            MigColorScheme migColorScheme4 = this.A05;
            List list2 = brp.A0C;
            if (list2 == null) {
                list2 = C17700kr.A00;
            }
            String str8 = brp.A07;
            String str9 = brp.A06;
            Integer num5 = brp.A03;
            Long l3 = brp.A05;
            int i3 = this.A01;
            C24750yX.A0G(fbUserSession3, 1);
            C24750yX.A0G(migColorScheme4, 2);
            C24750yX.A0G(list2, 3);
            C196429Nl c196429Nl = new C196429Nl();
            c196429Nl.A02 = fbUserSession3;
            c196429Nl.A03 = migColorScheme4;
            c196429Nl.A08 = list2;
            c196429Nl.A07 = str8;
            c196429Nl.A06 = str9;
            c196429Nl.A04 = num5;
            c196429Nl.A05 = l3;
            c196429Nl.A01 = i3;
            c196429Nl.A00 = iA01;
            ilv = c196429Nl;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c479229a.A06);
        c22594AoDA05.A2S(this.A05.BHB());
        c22594AoDA05.A2P();
        c22594AoDA05.A2R(18.0f);
        c22594AoDA05.A1J(this.A01);
        c22594AoDA05.A19(iA01);
        AbstractC165617oR.A1L(c22594AoDA05, new C29971E3m(47, c479229a, this));
        c22594AoDA05.A2Y(ilv);
        return c22594AoDA05.A2N();
    }
}
