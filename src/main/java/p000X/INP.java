package p000X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INP extends C1H4 {
    public C29X A00;
    public EnumC39811IvI A01;
    public List A02;
    public List A03;
    public Function0 A04;
    public Function2 A05;
    public Function2 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A02;
        C2S1.A01(c479229a, C43930Kne.A00, new Object[]{list});
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(null, num, 100.0f, 0);
        long jA06 = AbstractC22356AkH.A06();
        C29X c29xA00 = C61682qx.A00(AbstractC36438HSt.A0i(null, 0, jA06), C0RG.A0u, 0, jA06);
        long jA0P = AbstractC36437HSs.A0P();
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V2, it);
        }
        c2h4A0V.A00(new BtZ(C2H5.A0U(c41681s62, c2h4A0V2), c29xA00, null, null, null, 1, jA04, jA0P, false, true));
        EnumC39811IvI enumC39811IvI = this.A01;
        Function2 function2 = this.A05;
        Function2 function22 = this.A06;
        Function0 function0 = this.A04;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0X(c41681s62, c29xA0Q, EnumC51922Rv.GLOBAL, "suggestions_visibility"), num, C43931Knf.A00);
        C24750yX.A0G(enumC39811IvI, 1);
        AbstractC22361AkM.A0y(2, list, function2, function22);
        INA ina = new INA();
        ina.A01 = enumC39811IvI;
        ina.A02 = list;
        ina.A03 = function0;
        ina.A04 = function2;
        ina.A05 = function22;
        ina.A00 = c29xA0Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0a(ina, c41681s6, c2h4A0V, c29x);
    }
}
