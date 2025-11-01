package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3Z {
    public LithoView A00;
    public InterfaceC187048r6 A01;
    public InterfaceC30119E9f A02;
    public String A03;
    public List A04;
    public final C273418w A05;
    public final Integer A06;
    public final FbUserSession A07;
    public final Function1 A08;
    public final Function2 A09;

    public D3Z(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(num, 2);
        this.A07 = fbUserSession;
        this.A06 = num;
        this.A05 = C273518x.A00(69345);
        this.A01 = (C866641o) C271918d.A00(32913).get();
        this.A03 = "";
        this.A04 = C17700kr.A00;
        this.A08 = C22404Al4.A0B(this, 2);
        this.A09 = C22595AoE.A00(this, 17);
    }

    public static final void A00(D3Z d3z) {
        LithoView lithoView;
        C24521Bh8 c24521Bh8;
        if (d3z.A03.length() == 0) {
            lithoView = d3z.A00;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession = d3z.A07;
            C17700kr c17700kr = C17700kr.A00;
            E4Y e4y = E4Y.A00;
            C29896E0p c29896E0p = C29896E0p.A00;
            AbstractC22361AkM.A0y(2, c17700kr, e4y, c29896E0p);
            c24521Bh8 = new C24521Bh8();
            c24521Bh8.A01 = fbUserSession;
            c24521Bh8.A02 = c17700kr;
            c24521Bh8.A00 = 0;
            c24521Bh8.A04 = e4y;
            c24521Bh8.A03 = c29896E0p;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            List<C200949g7> list = d3z.A04;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (C200949g7 c200949g7 : list) {
                String str = d3z.A03;
                InterfaceC187048r6 interfaceC187048r6 = d3z.A01;
                EnumC113145Sj enumC113145SjA00 = c200949g7.A00();
                Integer num = d3z.A06;
                Integer num2 = C0RG.A01;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(num == num2 ? "avatar_power_up_tag_" : "regular_power_up_tag_");
                sbA0k.append(enumC113145SjA00);
                sbA0k.append('_');
                sbA0k.append(str.hashCode());
                arrayListA1R.add(new C36550HYd(interfaceC187048r6, c200949g7, str, sbA0k.toString()));
            }
            Integer num3 = d3z.A06;
            if (num3 == C0RG.A01 && !arrayListA1R.isEmpty()) {
                ((A24) C273418w.A0D(d3z.A05)).A01(C9WX.A00);
            }
            lithoView = d3z.A00;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession2 = d3z.A07;
            int i = num3.intValue() != 0 ? 0 : 12;
            Function2 function2 = d3z.A09;
            Function1 function1 = d3z.A08;
            AbstractC22361AkM.A0y(2, arrayListA1R, function2, function1);
            c24521Bh8 = new C24521Bh8();
            c24521Bh8.A01 = fbUserSession2;
            c24521Bh8.A02 = arrayListA1R;
            c24521Bh8.A00 = i;
            c24521Bh8.A04 = function2;
            c24521Bh8.A03 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        lithoView.A10(c24521Bh8);
    }
}
