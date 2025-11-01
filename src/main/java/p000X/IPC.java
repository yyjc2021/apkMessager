package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPC extends C1H4 {
    public String A00;
    public String A01;
    public String A02;
    public Function0 A03;

    private final C26T A05(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA0N = AbstractC22362AkN.A0N(null, 10.0d, 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(this.A00, null);
        long jA0D = AbstractC165627oS.A0D();
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0D);
        Integer num2 = C0RG.A0C;
        c2h4A0V2.A00(new IPE(interfaceC162197iLA02, C61672qw.A00(C61682qx.A00(c29xA00, num2, 0, jA0D), num2, 0.0f, 1), null, null));
        Integer num3 = C0RG.A01;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22361AkM.A0O(null, num3, 1), 14.0d, 0);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A01;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A02;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V3.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 1, 0, false));
        String str2 = this.A02;
        AbstractC165627oS.A1I(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0E, c39687ItF, str2, null, null, null, 1, 0, false), c41681s62, c2h4A0V3, c2h4A0V2, c29xA0Q);
        AbstractC22359AkK.A1J(new IQN(AbstractC165647oU.A0Q(null, num3, num2, 0.0f, 1), EnumC40032Iyw.A0m, null, null, AbstractC42038JuL.A0B(c2h4A0V2, EnumC40033Iyx.A2u, null), str, null, 12, true), c41681s6, c2h4A0V2, c2h4A0V, c29xA0N);
        return AbstractC165607oQ.A0Y(C2H5.A0Q(c41681s6, AbstractC22362AkN.A0f(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num2, 0, AbstractC22356AkH.A07()), num, 100.0f, 0), num, AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A3B, null))), c41681s6AgU, c2h4A0V, c29xA0d);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function0 function0 = this.A03;
        if (function0 == null) {
            return A05(c479229a);
        }
        C26T c26tA05 = A05(c479229a);
        Integer num = C0RG.A01;
        return AbstractC36435HSq.A16(c26tA05, C29X.A02, new KKZ(num, C0RG.A00, num), function0, null);
    }
}
