package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class EMT implements InterfaceC22004Ae1 {

    /* renamed from: $t */
    public final int f1689$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    public EMT(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3, int i4, int i5) {
        this.f1689$t = i5;
        this.A04 = obj3;
        this.A05 = obj2;
        this.A06 = obj;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A07 = obj4;
    }

    @Override // p000X.InterfaceC22004Ae1
    public final void CDU(View view) {
        C30246EEu c30246EEu;
        InterfaceC36423HSd interfaceC36423HSd;
        int i;
        int i2;
        int iIntValue;
        HRI hri;
        FN5 fn5;
        if (this.f1689$t != 0) {
            C35347GqU c35347GqU = (C35347GqU) this.A04;
            c30246EEu = (C30246EEu) this.A05;
            interfaceC36423HSd = (InterfaceC36423HSd) this.A06;
            i = this.A01;
            i2 = this.A02;
            iIntValue = this.A03;
            EMU emu = (EMU) this.A07;
            hri = c35347GqU.A0C;
            if (hri == null) {
                return;
            }
            fn5 = c35347GqU.A09;
            Integer num = c35347GqU.A0G;
            if (num != null) {
                iIntValue = num.intValue();
            }
            emu.A00();
        } else {
            EMP emp = (EMP) this.A04;
            c30246EEu = (C30246EEu) this.A05;
            interfaceC36423HSd = (InterfaceC36423HSd) this.A06;
            i = this.A01;
            i2 = this.A02;
            iIntValue = this.A03;
            EMU emu2 = (EMU) this.A07;
            hri = emp.A09;
            if (hri == null) {
                return;
            }
            fn5 = emp.A06;
            if (fn5 == null) {
                fn5 = FN5.A0Q;
            }
            emu2.A00();
        }
        hri.CSK(view, fn5, interfaceC36423HSd, c30246EEu, i, i2, iIntValue);
    }
}
