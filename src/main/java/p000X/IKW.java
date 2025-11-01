package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKW extends C1H4 {
    public C40122J1l A00;
    public Function1 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA0V;
        C24750yX.A0G(c479229a, 0);
        C40122J1l c40122J1l = this.A00;
        if (c40122J1l == null) {
            objA0V = this.A01.invoke(c479229a.A06);
        } else {
            C03R[] c03rArrA1b = AbstractC93754aD.A1b(C40122J1l.class, c40122J1l);
            Function1 function1 = this.A01;
            C24750yX.A0G(function1, 1);
            IK2 ik2 = new IK2();
            ik2.A00 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA0V = AbstractC22352AkD.A0V(ik2, c03rArrA1b, null);
        }
        return (C1GB) objA0V;
    }
}
