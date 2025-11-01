package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DSF implements S2B {

    /* renamed from: $t */
    public final int f1307$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public DSF(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, int i2, int i3) {
        this.f1307$t = i3;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A04 = obj;
        this.A06 = str;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        DAH dah = this.f1307$t != 0 ? ((Bs5) this.A05).A06 : ((C25189Bru) this.A05).A01;
        InterfaceC30048E6l interfaceC30048E6l = (InterfaceC30048E6l) this.A03;
        CLL cll = (CLL) this.A02;
        EnumC81763qp enumC81763qp = (EnumC81763qp) this.A04;
        String str = this.A06;
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0I(interfaceC30048E6l, cll);
        if (interfaceC30048E6l instanceof C23976BVw) {
            DAH.A03(dah, cll, ((C23976BVw) interfaceC30048E6l).A02);
        } else if (interfaceC30048E6l instanceof BVv) {
            DAH.A01(((BVv) interfaceC30048E6l).A01, dah, cll);
        }
        DAH.A00(null, EnumC81693qi.A1D, enumC81763qp, C2KS.A06, dah, interfaceC30048E6l, cll, str, i, i2);
    }
}
