package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IN6 extends C1H4 {
    public float A00;
    public C29X A01;
    public C27806D5g A02;
    public C37445Hqm A03;
    public String A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        JZX jzx = (JZX) AbstractC51082Nu.A00(c479229a, this.A03.A05);
        C2JI.A00(c479229a, C43544KhB.A00, AbstractC22352AkD.A1a());
        C29X c29x = this.A01;
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3J, null);
        Integer num = C0RG.A00;
        C61692qy c61692qyA0n = AbstractC22358AkJ.A0n(num, iA03);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0n);
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 29);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0d, num2, c43983KoaA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        float f = this.A00;
        InterfaceC60216UDy interfaceC60216UDy = jzx.A04;
        InterfaceC60216UDy interfaceC60216UDy2 = jzx.A03;
        int i = jzx.A00;
        boolean z = jzx.A05;
        String str = this.A04;
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0);
        C29X c29x2 = jzx.A01;
        C43983Koa c43983KoaA002 = C43983Koa.A00(this, 30);
        C43983Koa c43983KoaA003 = C43983Koa.A00(this, 31);
        C27806D5g c27806D5g = this.A02;
        C36628Had c36628HadA00 = C36628Had.A00(this, 18);
        C43983Koa c43983KoaA004 = C43983Koa.A00(this, 32);
        C18O.A1L(interfaceC60216UDy, 2, interfaceC60216UDy2);
        AbstractC165617oR.A1V(c29x2, 8, c27806D5g);
        C38506INz c38506INz = new C38506INz();
        c38506INz.A00 = f;
        c38506INz.A0B = interfaceC60216UDy;
        c38506INz.A0A = interfaceC60216UDy2;
        c38506INz.A01 = i;
        c38506INz.A0C = z;
        c38506INz.A05 = str;
        c38506INz.A03 = c29xA0Q;
        c38506INz.A02 = c29x2;
        c38506INz.A07 = c43983KoaA002;
        c38506INz.A06 = c43983KoaA003;
        c38506INz.A04 = c27806D5g;
        c38506INz.A09 = c36628HadA00;
        c38506INz.A08 = c43983KoaA004;
        return AbstractC22358AkJ.A0S(c38506INz, c41681s6, c2h4A0V, c29xA0Y);
    }
}
