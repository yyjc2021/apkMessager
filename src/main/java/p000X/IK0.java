package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IK0 extends C1H4 {
    public Function1 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43419KfA.A00);
        Class<?> cls = c479229a.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        CallerContext callerContextA0B = CallerContext.A0B(AbstractC069208n.A01(cls));
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I1D i1d = new I1D(c41681s62);
        i1d.A04 = true;
        i1d.A03 = AbstractC165627oS.A1Y(c2jgA00);
        i1d.A01 = EnumC39874IwJ.A02;
        i1d.A0k(AbstractC480029j.A08(c2h4A0V, 2132019462));
        I1F i1fA00 = JCK.A00(c41681s62);
        i1fA00.A0u(AbstractC480029j.A08(c2h4A0V, 2132019462));
        i1fA00.A0t(AbstractC480029j.A08(c2h4A0V, 2132019461));
        i1d.A00 = i1fA00;
        i1d.A02 = AbstractC165607oQ.A0b(new C43772Kku(47, this, c2jgA00));
        AbstractC42040JuP.A0C(callerContextA0B, i1d, c2h4A0V);
        return C2H5.A0H(c41681s6, c2h4A0V, null, null, null, null, null, enumC25949CKv, false);
    }
}
