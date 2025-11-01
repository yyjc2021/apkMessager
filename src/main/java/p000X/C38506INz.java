package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.INz */
/* loaded from: classes8.dex */
public final class C38506INz extends C1H4 {
    public float A00;
    public int A01;
    public C29X A02;
    public C29X A03;
    public C27806D5g A04;
    public String A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function2 A09;
    public InterfaceC60216UDy A0A;
    public InterfaceC60216UDy A0B;
    public boolean A0C;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C38505INy c38505INy;
        C24750yX.A0G(c479229a, 0);
        DAK dak = (DAK) C2J4.A00(c479229a, C29628Dvj.A00, new Object[]{"autoplayCoordinator"});
        Object objA00 = C2J4.A00(c479229a, C43759Kkh.A01(this, 47), new Object[]{this.A0A});
        C2JG c2jgA00 = C2JB.A00(c479229a, C43751KkZ.A00(objA00, this, 4));
        C2JG c2jgA002 = C2JB.A00(c479229a, C43759Kkh.A01(this, 46));
        C2JG c2jgA003 = C2JB.A00(c479229a, C43751KkZ.A00(objA00, this, 5));
        int i = this.A01;
        C2JI.A00(c479229a, new C22534AnD(37, c2jgA00, c2jgA002, objA00, this, c2jgA003), new Object[]{Integer.valueOf(i), objA00});
        C39451IpF c39451IpF = (C39451IpF) c2jgA00.A00();
        if (c39451IpF == null) {
            return C2H5.A00(c479229a.A06);
        }
        JZP jzp = c39451IpF.A00;
        C29X c29x = this.A03;
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 9);
        Integer num = C0RG.A00;
        C50192Ix c50192Ix = new C50192Ix(num, c43983KoaA00);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c50192Ix);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC60216UDy interfaceC60216UDy = this.A0B;
        String str = this.A05;
        C29X c29x2 = this.A02;
        Function2 function2 = this.A09;
        C27806D5g c27806D5g = this.A04;
        c2h4A0V.A00(new C38542IPj(c29x2, c27806D5g, str, function2, interfaceC60216UDy, i));
        EnumC39956Ixd enumC39956Ixd = jzp.A00;
        if (enumC39956Ixd == EnumC39956Ixd.A04) {
            C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 1.0f, 1);
            IKD ikd = new IKD();
            ikd.A00 = c29xA0S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38505INy = ikd;
        } else {
            float f = this.A00;
            C39451IpF c39451IpF2 = (C39451IpF) c2jgA00.A00();
            if (!C24750yX.areEqual(c39451IpF2 != null ? c39451IpF2.A00.A02 : null, "RECENTS_SECTION_ID")) {
                boolean z = jzp.A03;
                C39451IpF c39451IpF3 = (C39451IpF) c2jgA00.A00();
                InterfaceC60216UDy interfaceC60216UDy2 = c39451IpF3 != null ? c39451IpF3.A01 : U5H.A01;
                boolean z2 = this.A0C;
                C29X c29xA0S2 = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 1.0f, 1);
                Function1 function1 = this.A07;
                Function1 function12 = this.A08;
                C43751KkZ c43751KkZA00 = C43751KkZ.A00(jzp, this, 3);
                AbstractC93744aC.A1L(function1, 8, c27806D5g);
                C38505INy c38505INy2 = new C38505INy();
                c38505INy2.A00 = f;
                c38505INy2.A05 = enumC39956Ixd;
                c38505INy2.A0C = z;
                c38505INy2.A0A = interfaceC60216UDy2;
                c38505INy2.A0B = z2;
                c38505INy2.A06 = str;
                c38505INy2.A02 = c29xA0S2;
                c38505INy2.A08 = function1;
                c38505INy2.A01 = i;
                c38505INy2.A04 = c27806D5g;
                c38505INy2.A07 = c43751KkZA00;
                c38505INy2.A03 = dak;
                c38505INy2.A09 = function12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38505INy = c38505INy2;
            }
        }
        return AbstractC165607oQ.A0Y(c38505INy, c41681s6, c2h4A0V, c29xA0d);
    }
}
