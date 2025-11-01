package p000X;

/* loaded from: classes10.dex */
public final class QPU {
    public InterfaceC55647RmA A00;
    public float A01;
    public int A02;

    private final void A00(float f, int i) {
        if (f == 0.0f || i == 0) {
            return;
        }
        int i2 = i;
        float f2 = i;
        if (f > 1.0f) {
            i = (int) (f2 / f);
        } else {
            i2 = (int) (f2 * f);
        }
        if (i2 <= 0 || i <= 0) {
            return;
        }
        this.A00.BsW(i2, i);
    }

    public final void A01(int i) {
        if (this.A02 != i) {
            A00(this.A01, i);
            this.A02 = i;
        }
    }

    public final void A02(int i, int i2) {
        float f = i / i2;
        if (Float.isNaN(f) || this.A01 == f) {
            return;
        }
        A00(f, this.A02);
        this.A01 = f;
    }
}
