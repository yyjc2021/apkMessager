package p000X;

import androidx.lifecycle.ViewModel;

/* renamed from: X.Hr6 */
/* loaded from: classes8.dex */
public final class C37461Hr6 extends ViewModel {
    public C42021Jtx A00;
    public C27550CxI A01;
    public JSL A02;
    public C0WC A03;
    public C0WF A04;

    public final void A00(String str) {
        Object value;
        C41777JnN c41777JnN;
        boolean z;
        boolean z2;
        C40302J8x c40302J8x;
        Integer num;
        C40303J8y c40303J8y;
        InterfaceC60216UDy interfaceC60216UDy;
        boolean z3;
        C0WC c0wc = this.A03;
        do {
            value = c0wc.getValue();
            c41777JnN = (C41777JnN) value;
            z = c41777JnN.A09;
            z2 = c41777JnN.A08;
            c40302J8x = c41777JnN.A00;
            num = c41777JnN.A03;
            c40303J8y = c41777JnN.A01;
            interfaceC60216UDy = c41777JnN.A07;
            z3 = c41777JnN.A0A;
        } while (!c0wc.AH4(value, new C41777JnN(c40302J8x, c40303J8y, c41777JnN.A02, num, str, c41777JnN.A05, c41777JnN.A06, interfaceC60216UDy, z, z2, z3)));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A01.A00();
    }
}
