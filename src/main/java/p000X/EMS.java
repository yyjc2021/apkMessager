package p000X;

/* loaded from: classes7.dex */
public final class EMS implements InterfaceC36301HNc {

    /* renamed from: $t */
    public final int f1688$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    public EMS(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3, int i4, int i5) {
        this.f1688$t = i5;
        this.A04 = obj3;
        this.A05 = obj2;
        this.A06 = obj;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A07 = obj4;
    }

    @Override // p000X.InterfaceC36301HNc
    public final void CXF(long j) {
        C30246EEu c30246EEu;
        InterfaceC36423HSd interfaceC36423HSd;
        int i;
        int i2;
        int iIntValue;
        EMU emu;
        HRI hri;
        FN5 fn5;
        switch (this.f1688$t) {
            case 2:
                C35347GqU c35347GqU = (C35347GqU) this.A04;
                c30246EEu = (C30246EEu) this.A05;
                interfaceC36423HSd = (InterfaceC36423HSd) this.A06;
                i = this.A01;
                i2 = this.A02;
                iIntValue = this.A03;
                emu = (EMU) this.A07;
                hri = c35347GqU.A0C;
                if (hri != null) {
                    fn5 = c35347GqU.A09;
                    Integer num = c35347GqU.A0G;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    emu.A00();
                    hri.CXG(fn5, interfaceC36423HSd, c30246EEu, i, i2, iIntValue, j);
                }
                return;
            case 3:
                C35347GqU c35347GqU2 = (C35347GqU) this.A04;
                c30246EEu = (C30246EEu) this.A05;
                interfaceC36423HSd = (InterfaceC36423HSd) this.A06;
                i = this.A01;
                i2 = this.A02;
                iIntValue = this.A03;
                emu = (EMU) this.A07;
                hri = c35347GqU2.A0C;
                if (hri == null) {
                    return;
                }
                break;
            default:
                EMP emp = (EMP) this.A04;
                c30246EEu = (C30246EEu) this.A05;
                interfaceC36423HSd = (InterfaceC36423HSd) this.A06;
                i = this.A01;
                i2 = this.A02;
                iIntValue = this.A03;
                emu = (EMU) this.A07;
                hri = emp.A09;
                if (hri != null) {
                    fn5 = emp.A06;
                    if (fn5 == null) {
                    }
                    emu.A00();
                    hri.CXG(fn5, interfaceC36423HSd, c30246EEu, i, i2, iIntValue, j);
                }
                return;
        }
        fn5 = FN5.A0Q;
        emu.A00();
        hri.CXG(fn5, interfaceC36423HSd, c30246EEu, i, i2, iIntValue, j);
    }
}
