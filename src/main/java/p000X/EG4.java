package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class EG4 implements UBW {

    /* renamed from: $t */
    public final int f1644$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    public EG4(InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, C35347GqU c35347GqU, EMU emu, int i, int i2, int i3, int i4, int i5) {
        this.f1644$t = i5;
        this.A04 = c35347GqU;
        if (4 - i5 != 0) {
            this.A06 = c30246EEu;
            this.A05 = interfaceC36423HSd;
            this.A00 = i;
            this.A02 = i2;
            this.A01 = i3;
            this.A03 = i4;
            this.A07 = emu;
        } else {
            this.A07 = c30246EEu;
            this.A05 = interfaceC36423HSd;
            this.A00 = i;
            this.A02 = i2;
            this.A01 = i3;
            this.A03 = i4;
            this.A06 = emu;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[PHI: r2 r3 r4 r5 r6 r7 r8
      0x001d: PHI (r2v7 X.HRI) = (r2v3 X.HRI), (r2v8 X.HRI) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r3v9 X.FN5) = (r3v5 X.FN5), (r3v10 X.FN5) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r4v11 X.HSd) = (r4v6 X.HSd), (r4v12 X.HSd) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r5v11 X.EEu) = (r5v6 X.EEu), (r5v12 X.EEu) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r6v4 int) = (r6v1 int), (r6v5 int) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r7v8 int) = (r7v4 int), (r7v9 int) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r8v4 int) = (r8v1 int), (r8v5 int) binds: [B:42:0x00aa, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        HRI hri;
        C30246EEu c30246EEu;
        InterfaceC36423HSd interfaceC36423HSd;
        FN5 fn5;
        int i;
        int i2;
        int i3;
        int iIntValue;
        Object obj;
        switch (this.f1644$t) {
            case 0:
            case 1:
                EMP emp = (EMP) this.A04;
                hri = emp.A09;
                if (hri != null) {
                    c30246EEu = (C30246EEu) this.A06;
                    interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
                    fn5 = emp.A06;
                    if (fn5 == null) {
                        fn5 = FN5.A0Q;
                    }
                    i = this.A00;
                    i2 = this.A02;
                    i3 = this.A01;
                    obj = this.A07;
                    hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, ((EMU) obj).A00());
                    break;
                }
                break;
            case 2:
            case 3:
                EMP emp2 = (EMP) this.A04;
                hri = emp2.A09;
                if (hri != null) {
                    c30246EEu = (C30246EEu) this.A06;
                    interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
                    fn5 = emp2.A06;
                    if (fn5 == null) {
                        fn5 = FN5.A0Q;
                    }
                    i = this.A00;
                    i2 = !EMB.A00(interfaceC36423HSd) ? this.A02 : -1;
                    i3 = this.A01;
                    iIntValue = EMB.A00(interfaceC36423HSd) ? -1 : this.A03;
                    obj = this.A07;
                    hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, ((EMU) obj).A00());
                    break;
                }
                break;
            case 4:
                C35347GqU c35347GqU = (C35347GqU) this.A04;
                hri = c35347GqU.A0C;
                if (hri != null) {
                    c30246EEu = (C30246EEu) this.A07;
                    interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
                    fn5 = c35347GqU.A09;
                    i = this.A00;
                    i2 = (!EMB.A00(interfaceC36423HSd) || C1070551c.A02(c30246EEu.A08)) ? -1 : this.A02;
                    i3 = this.A01;
                    if (!EMB.A00(interfaceC36423HSd) || C1070551c.A02(c30246EEu.A08)) {
                        iIntValue = -1;
                    } else {
                        Integer num = c35347GqU.A0G;
                        iIntValue = num != null ? num.intValue() : this.A03;
                    }
                    obj = this.A06;
                    hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, ((EMU) obj).A00());
                    break;
                }
                break;
            case 5:
                C35347GqU c35347GqU2 = (C35347GqU) this.A04;
                hri = c35347GqU2.A0C;
                if (hri != null) {
                    c30246EEu = (C30246EEu) this.A06;
                    interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
                    fn5 = c35347GqU2.A09;
                    i = this.A00;
                    if (!EMB.A00(interfaceC36423HSd)) {
                    }
                    i3 = this.A01;
                    if (EMB.A00(interfaceC36423HSd)) {
                    }
                    obj = this.A07;
                    hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, ((EMU) obj).A00());
                    break;
                }
                break;
            default:
                C35347GqU c35347GqU3 = (C35347GqU) this.A04;
                hri = c35347GqU3.A0C;
                if (hri != null) {
                    c30246EEu = (C30246EEu) this.A06;
                    interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
                    fn5 = c35347GqU3.A09;
                    i = this.A00;
                    i2 = this.A02;
                    i3 = this.A01;
                    obj = this.A07;
                    hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, ((EMU) obj).A00());
                    break;
                }
                break;
        }
    }

    public EG4(InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, EMP emp, EMU emu, int i, int i2, int i3, int i4, int i5) {
        this.f1644$t = i5;
        this.A04 = emp;
        this.A06 = c30246EEu;
        this.A05 = interfaceC36423HSd;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = i4;
        this.A07 = emu;
    }
}
