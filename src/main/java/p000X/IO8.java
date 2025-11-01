package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IO8 extends C1H4 {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public C45441zC A05;
    public C29X A06;
    public C27806D5g A07;
    public C37448Hqp A08;
    public String A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function2 A0E;
    public Function2 A0F;
    public Function2 A0G;
    public InterfaceC60216UDy A0H;
    public InterfaceC60216UDy A0I;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43535Kh2.A00, AbstractC22352AkD.A1b(c479229a));
        InterfaceC60216UDy interfaceC60216UDy = this.A0H;
        Object objA00 = C43757Kkf.A00(c479229a, this, new Object[]{interfaceC60216UDy}, 10);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A0I, 0, AbstractC165627oS.A0B()), C0RG.A0Y, this.A01, 1);
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(c29xA002, num2, 100.0f, 0);
        Object objA002 = C2J4.A00(c479229a, C43757Kkf.A01(c479229a, 11), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43533Kh0.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43757Kkf.A01(this, 9));
        C2JG c2jgA003 = C2JB.A00(c479229a, C43534Kh1.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C43532Kgz.A00);
        C2JI.A00(c479229a, new C22687Apn(42, c120855mo, this, c2jgA00, c479229a), new Object[]{this.A09, Integer.valueOf(this.A02), c2jgA00.A00(), interfaceC60216UDy});
        C2JI.A00(c479229a, new C29126DnZ(c2jgA002, c2jgA004, this, c2jgA00, c120855mo, c2jgA003, -400, 2), AnonymousClass001.A1Z(this.A04));
        float f = AbstractC22356AkH.A0D().heightPixels * 0.75f;
        C37558Hsr c37558Hsr = new C37558Hsr(C5EN.A00(c479229a, C43536Kh3.A00), c2jgA00, c2jgA003, c2jgA002, this, f);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43983Koa.A00(this, 16));
        C29X c29x = this.A06;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0O = AbstractC22361AkM.A0O(C61672qw.A00(null, num2, 100.0f, 0), num, 1);
        C43757Kkf c43757KkfA01 = C43757Kkf.A01(c2jgA00, 8);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s62);
        C37448Hqp c37448Hqp = this.A08;
        int i = this.A03;
        Function1 function1 = this.A0B;
        Function2 function2 = this.A0E;
        Function1 function12 = this.A0C;
        Function1 function13 = this.A0A;
        C29X c29xA0i = AbstractC36438HSt.A0i(C61672qw.A00(null, num2, 100.0f, 0), 0, AbstractC165617oR.A07((int) f));
        C27806D5g c27806D5g = this.A07;
        C24750yX.A0G(c37448Hqp, 1);
        C24750yX.A0G(interfaceC60216UDy, 2);
        C24750yX.A0G(function1, 4);
        AbstractC93764aE.A14(function2, function12, function13);
        C24750yX.A0G(c27806D5g, 9);
        C38489INi c38489INi = new C38489INi();
        c38489INi.A03 = c37448Hqp;
        c38489INi.A08 = interfaceC60216UDy;
        c38489INi.A00 = i;
        c38489INi.A05 = function1;
        c38489INi.A07 = function2;
        c38489INi.A06 = function12;
        c38489INi.A04 = function13;
        c38489INi.A01 = c29xA0i;
        c38489INi.A02 = c27806D5g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C120895ms.A00(c38489INi, c120895ms);
        C120895ms.A00(new C38542IPj(AbstractC22362AkN.A0J(null, 16.0d, 0), c27806D5g, null, new C36627Hac(21, c2jgA003, this), this.A0I, AbstractC165627oS.A08(c2jgA002)), c120895ms);
        C120895ms.A03(c120895ms, interfaceC60216UDy, C43865Kmb.A00, C43866Kmc.A00, null, new E4C(6, objA002, this, objA00, c29xA003, function1A01));
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, c37558Hsr, null, c29xA0O, null, AnonymousClass657.A02(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120895ms.A01, c120855mo, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, c43757KkfA01, null, null, true, true, true, false, true, false, false), c41681s6, c2h4A0V, c29x);
    }
}
