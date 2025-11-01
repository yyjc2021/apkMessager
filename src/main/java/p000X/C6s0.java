package p000X;

/* renamed from: X.6s0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6s0 extends C0JW {
    public final float A00;
    public final int A01;
    public final int A02;
    public final Integer A03;

    public C6s0(Integer num, float f, int i, int i2) {
        C24750yX.A0G(num, 1);
        this.A03 = num;
        this.A00 = f;
        this.A02 = i;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6s0) {
                C6s0 c6s0 = (C6s0) obj;
                if (this.A03 != c6s0.A03 || Float.compare(this.A00, c6s0.A00) != 0 || this.A02 != c6s0.A02 || this.A01 != c6s0.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A03.intValue();
        return ((C18N.A01(((1 != iIntValue ? "CENTER" : "END").hashCode() + iIntValue) * 31, this.A00) + this.A02) * 31) + this.A01;
    }

    public C6s0() {
        this(C0RG.A00, 36.0f, EnumC45451zD.A06.A00(), EnumC45451zD.A03.A00());
    }
}
