package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class GwG implements S2B {

    /* renamed from: $t */
    public final int f1944$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    public GwG(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3, int i4, int i5) {
        this.f1944$t = i5;
        this.A04 = obj3;
        this.A06 = obj2;
        this.A05 = obj;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = i4;
        this.A07 = obj4;
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        HRI hri;
        C30246EEu c30246EEu;
        InterfaceC36423HSd interfaceC36423HSd;
        FN5 fn5;
        if (this.f1944$t != 0) {
            C35347GqU c35347GqU = (C35347GqU) this.A04;
            hri = c35347GqU.A0C;
            if (hri == null) {
                return;
            }
            c30246EEu = (C30246EEu) this.A06;
            interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
            fn5 = c35347GqU.A09;
        } else {
            EMP emp = (EMP) this.A04;
            hri = emp.A09;
            if (hri == null) {
                return;
            }
            c30246EEu = (C30246EEu) this.A06;
            interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
            fn5 = emp.A06;
            if (fn5 == null) {
                fn5 = FN5.A0Q;
            }
        }
        hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, this.A00, this.A02, this.A01, this.A03, ((EMU) this.A07).A00());
    }
}
