package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.INl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38492INl extends C1H4 {
    public NG9 A00;
    public Integer A01;
    public String A02;
    public String A03;
    public List A04;
    public Map A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        NG9 ng9 = this.A00;
        List list = this.A04;
        Function1 function1 = this.A06;
        Integer num = this.A01;
        Function1 function12 = this.A08;
        String str = this.A03;
        String str2 = this.A02;
        boolean z = this.A09;
        Function1 function13 = this.A07;
        Map map = this.A05;
        C18Q.A0W(ng9, list, function1);
        C24750yX.A0G(function12, 5);
        AbstractC93744aC.A1L(function13, 9, map);
        C38495INo c38495INo = new C38495INo();
        c38495INo.A00 = ng9;
        c38495INo.A05 = list;
        c38495INo.A07 = function1;
        c38495INo.A02 = num;
        c38495INo.A09 = function12;
        c38495INo.A04 = str;
        c38495INo.A03 = str2;
        c38495INo.A0A = z;
        c38495INo.A08 = function13;
        c38495INo.A06 = map;
        c38495INo.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c38495INo, c41681s6A0I, c2h4A0V);
    }
}
