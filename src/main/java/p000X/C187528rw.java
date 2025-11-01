package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187528rw extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f506$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187528rw(Object obj, Object obj2, int i, boolean z, boolean z2, boolean z3) {
        super(1);
        this.f506$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = z;
        this.A03 = z2;
        this.A04 = z3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f506$t != 0) {
            C1508770g c1508770g = (C1508770g) obj;
            C24750yX.A0G(c1508770g, 0);
            C168197tp c168197tp = new C168197tp(new C168167tm(), this.A04);
            C140626hx c140626hx = (C140626hx) this.A00;
            Object objA08 = c140626hx.A08();
            InterfaceC22152Agc interfaceC22152Agc = (InterfaceC22152Agc) this.A01;
            boolean z = this.A02;
            boolean z2 = this.A03;
            InterfaceC22255Aib interfaceC22255Aib = (InterfaceC22255Aib) objA08;
            InterfaceC21903AcN interfaceC21903AcNB9o = interfaceC22152Agc.B9o();
            InterfaceC165467o1 interfaceC165467o1Ayb = c140626hx.Ayb();
            EnumC149266xR enumC149266xR = EnumC149266xR.A0C;
            c1508770g.A00(interfaceC21903AcNB9o, AbstractC12100Xa.A0e(interfaceC22255Aib.B24(), AbstractC061004r.A0C(new InterfaceC165467o1[]{interfaceC165467o1Ayb, C186848qi.A01(enumC149266xR, c168197tp, new C187258rT(c140626hx, 48)), C186848qi.A01(enumC149266xR, new C168197tp(c168197tp, z), new C187258rT(c140626hx, 49)), interfaceC22255Aib.AcV(), z2 ? interfaceC22255Aib.AkR() : interfaceC22255Aib.AzA()})));
        } else {
            C49412Fr c49412Fr = (C49412Fr) obj;
            C24750yX.A0G(c49412Fr, 0);
            C38590IRg c38590IRg = (C38590IRg) this.A01;
            Integer numValueOf = Integer.valueOf(c38590IRg.A00);
            D50 d50 = c38590IRg.A02;
            C41601rw c41601rw = (C41601rw) this.A00;
            EnumC25909CJh enumC25909CJh = c38590IRg.A03;
            boolean z3 = this.A02;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean z4 = this.A03;
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            boolean z5 = this.A04;
            c49412Fr.A02(new C43999Kou(c41601rw, c38590IRg, z3, z4, z5), new Object[]{numValueOf, d50, c41601rw, enumC25909CJh, boolValueOf, boolValueOf2, Boolean.valueOf(z5)});
        }
        return C0Es.A00;
    }
}
