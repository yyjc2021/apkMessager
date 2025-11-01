package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.INi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38489INi extends C1H4 {
    public int A00;
    public C29X A01;
    public C27806D5g A02;
    public C37448Hqp A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function2 A07;
    public InterfaceC60216UDy A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C37448Hqp c37448Hqp = this.A03;
        InterfaceC60216UDy interfaceC60216UDy = this.A08;
        int i = this.A00;
        Function1 function1 = this.A05;
        Function2 function2 = this.A07;
        Function1 function12 = this.A06;
        Function1 function13 = this.A04;
        C29X c29x = this.A01;
        C27806D5g c27806D5g = this.A02;
        C24750yX.A0G(c37448Hqp, 1);
        AbstractC22363AkO.A0u(2, interfaceC60216UDy, function1, function2, function12);
        AbstractC22362AkN.A1U(function13, c29x, c27806D5g);
        C38490INj c38490INj = new C38490INj();
        c38490INj.A03 = c37448Hqp;
        c38490INj.A08 = interfaceC60216UDy;
        c38490INj.A00 = i;
        c38490INj.A05 = function1;
        c38490INj.A07 = function2;
        c38490INj.A06 = function12;
        c38490INj.A04 = function13;
        c38490INj.A01 = c29x;
        c38490INj.A02 = c27806D5g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38490INj;
    }
}
