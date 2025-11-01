package p000X;

/* renamed from: X.EMg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30418EMg implements E88 {

    /* renamed from: $t */
    public final int f1691$t;
    public final Object A00;
    public final Object A01;

    public C30418EMg(EMP emp, EMU emu, int i) {
        this.f1691$t = i;
        this.A00 = emp;
        this.A01 = emu;
    }

    @Override // p000X.E88
    public void Bum(C30246EEu c30246EEu, int i, int i2) {
        EL0 el0;
        FN5 fn5;
        int i3 = this.f1691$t;
        EMP emp = (EMP) this.A00;
        HRI hri = emp.A09;
        switch (i3) {
            case 0:
                if (hri != null) {
                    EL0 el02 = EL0.A0i;
                    FN5 fn52 = emp.A06;
                    if (fn52 == null) {
                        fn52 = FN5.A0Q;
                    }
                    hri.CSJ(fn52, el02, c30246EEu, i, 0, i, i2, ((EMU) this.A01).A00());
                    return;
                }
                return;
            case 1:
                if (hri == null) {
                    return;
                }
                el0 = EL0.A0g;
                fn5 = emp.A06;
                if (fn5 == null) {
                    fn5 = FN5.A0M;
                    break;
                }
                break;
            default:
                if (hri == null) {
                    return;
                }
                el0 = EL0.A0j;
                fn5 = emp.A06;
                if (fn5 == null) {
                    fn5 = FN5.A0Q;
                    break;
                }
                break;
        }
        hri.CSJ(fn5, el0, c30246EEu, i, -1, i2, -1, ((EMU) this.A01).A00());
    }
}
