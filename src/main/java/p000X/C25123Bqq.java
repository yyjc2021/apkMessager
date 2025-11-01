package p000X;

import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.Bqq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25123Bqq extends C1H4 {
    public final C44101wk A00;
    public final Capabilities A01;
    public final InterfaceC875945w A02;
    public final C6ER A03;
    public final C2YN A04;
    public final C113955Wf A05;
    public final InterfaceC22078AfE A06;
    public final List A07;
    public final boolean A08;
    public final Integer A09;
    public final Integer A0A;
    public final boolean A0B;

    public C25123Bqq(C44101wk c44101wk, Capabilities capabilities, InterfaceC875945w interfaceC875945w, C6ER c6er, C2YN c2yn, C113955Wf c113955Wf, InterfaceC22078AfE interfaceC22078AfE, Integer num, Integer num2, List list, boolean z, boolean z2) {
        C24750yX.A0G(c44101wk, 1);
        AbstractC22363AkO.A1V(c113955Wf, interfaceC22078AfE, interfaceC875945w, list, c2yn);
        AbstractC22360AkL.A1Q(c6er, capabilities);
        this.A00 = c44101wk;
        this.A05 = c113955Wf;
        this.A06 = interfaceC22078AfE;
        this.A02 = interfaceC875945w;
        this.A07 = list;
        this.A04 = c2yn;
        this.A03 = c6er;
        this.A01 = capabilities;
        this.A08 = z;
        this.A0B = z2;
        this.A0A = num;
        this.A09 = num2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        E52 e52 = new E52(this, 5);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C36442HSy(e52, 1));
        C2JI.A00(c479229a, new HTR(35, e52, c2jgA00), new Object[]{e52});
        Object objA00 = c2jgA00.A00();
        Object objA002 = C2J4.A00(c479229a, new C187658sI(c479229a, 5), new Object[0]);
        Object objA003 = C2J4.A00(c479229a, new C188018sx(43, c479229a, this), new Object[]{this.A05});
        EnumC44251wz enumC44251wz = EnumC44251wz.A02;
        boolean z = this.A0B;
        Integer num = this.A0A;
        long jA05 = num != null ? AbstractC22352AkD.A05(num.intValue()) : AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19002c);
        long jA02 = AbstractC480029j.A02(c479229a);
        Integer num2 = this.A09;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(jA02), AbstractC22352AkD.A0f(jA05), AbstractC22352AkD.A0f(num2 != null ? AbstractC22352AkD.A05(num2.intValue()) : AbstractC480029j.A02(c479229a)));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(this.A07), E39.A00, new E49(24, objA003, objA00, this, objA002));
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA00, null, AnonymousClass657.A0A(c41681s6, c77983jn, enumC44251wz, 0, AbstractC165617oR.A02(c479229a, jA04), z, z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
