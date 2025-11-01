package p000X;

/* loaded from: classes8.dex */
public final class KHQ implements InterfaceC55716RnH {
    public final int A00;
    public final Integer A01;
    public final boolean A02;

    public KHQ(Integer num, int i, boolean z) {
        C24750yX.A0G(num, 3);
        this.A02 = z;
        this.A00 = i;
        this.A01 = num;
    }

    @Override // p000X.InterfaceC55716RnH
    public InterfaceC55819RqF AJ1() {
        int i;
        boolean z = this.A02;
        if (!z || (i = this.A00) <= 0) {
            return new KHP();
        }
        Integer num = this.A01;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            C24750yX.A0G(num2, 3);
            KHP khp = new KHP();
            khp.A02 = z;
            khp.A00 = i;
            khp.A01 = num2;
            return khp;
        }
        C24750yX.A0G(num, 3);
        KHP khp2 = new KHP();
        khp2.A02 = z;
        khp2.A00 = i;
        khp2.A01 = num;
        return khp2;
    }

    public KHQ() {
        this(C0RG.A01, -1, false);
    }
}
