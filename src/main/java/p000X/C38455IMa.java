package p000X;

import com.facebook.orca.R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IMa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38455IMa extends C1H4 {
    public NG9 A00;
    public Integer A01;
    public List A02;
    public Map A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43415Kf6.A00);
        C43985Koc c43985Koc = new C43985Koc(c2jgA00, 35);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        NG9 ng9 = this.A00;
        List list = this.A02;
        Integer num = this.A01;
        Function1 function1 = this.A04;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        Map map = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V, R.string._name_removed__res_0x7f14018d);
        String strA082 = AbstractC480029j.A08(c2h4A0V, R.string._name_removed__res_0x7f1400f6);
        C43985Koc c43985Koc2 = new C43985Koc(this, 34);
        C24750yX.A0H(ng9, 1, list);
        AbstractC93744aC.A1L(function1, 5, map);
        C38492INl c38492INl = new C38492INl();
        c38492INl.A00 = ng9;
        c38492INl.A04 = list;
        c38492INl.A06 = c43985Koc2;
        c38492INl.A01 = num;
        c38492INl.A08 = function1;
        c38492INl.A03 = strA08;
        c38492INl.A02 = strA082;
        c38492INl.A09 = zA1Y;
        c38492INl.A07 = c43985Koc;
        c38492INl.A05 = map;
        return AbstractC22358AkJ.A0S(c38492INl, c41681s6, c2h4A0V, c29xA00);
    }
}
