package p000X;

/* renamed from: X.QbB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53785QbB {
    public final int A00;
    public final int A01;
    public final double[] A02;

    public C53785QbB(int i) {
        this.A02 = new double[i << 1];
        this.A00 = i;
        this.A01 = 0;
    }

    public void A00() {
        int i = this.A01;
        int i2 = (this.A00 + i) << 1;
        while (i < i2) {
            double[] dArr = this.A02;
            double d = dArr[i];
            int i3 = i + 1;
            double d2 = dArr[i3];
            dArr[i] = (d * d) + ((-d2) * d2);
            dArr[i3] = d * 2.0d * d2;
            i += 2;
        }
    }

    public void A01(int i, double d) {
        this.A02[(i << 1) + this.A01 + 1] = d;
    }

    public void A02(int i, double d) {
        this.A02[(i << 1) + this.A01] = d;
    }

    public void A03(C53785QbB c53785QbB) {
        int i = c53785QbB.A01;
        double[] dArr = c53785QbB.A02;
        int i2 = this.A01;
        int i3 = (this.A00 + i2) << 1;
        while (i2 < i3) {
            double[] dArr2 = this.A02;
            double d = dArr2[i2];
            int i4 = i2 + 1;
            double d2 = dArr2[i4];
            double d3 = dArr[i];
            int i5 = i + 1;
            dArr2[i2] = (d * d3) + (d2 * dArr[i5]);
            dArr2[i4] = ((-d) * dArr[i5]) + (dArr[i] * d2);
            i += 2;
            i2 += 2;
        }
    }

    public void A04(C53785QbB c53785QbB) {
        int i = c53785QbB.A01;
        double[] dArr = c53785QbB.A02;
        int i2 = this.A01;
        int i3 = (this.A00 + i2) << 1;
        while (i2 < i3) {
            double[] dArr2 = this.A02;
            double d = dArr2[i2];
            dArr2[i2] = dArr[i] * d;
            dArr2[i2 + 1] = d * dArr[i + 1];
            i += 2;
            i2 += 2;
        }
    }

    public void A05(C53785QbB c53785QbB) {
        int i = c53785QbB.A01;
        double[] dArr = c53785QbB.A02;
        int i2 = this.A01;
        int i3 = (this.A00 + i2) << 1;
        while (i2 < i3) {
            double[] dArr2 = this.A02;
            double d = dArr2[i2];
            int i4 = i2 + 1;
            double d2 = dArr2[i4];
            double d3 = dArr[i];
            double d4 = dArr[i + 1];
            dArr2[i2] = (d * d3) + ((-d2) * d4);
            dArr2[i4] = (d * d4) + (d2 * d3);
            i += 2;
            i2 += 2;
        }
    }

    public void A06(QNP qnp, int i) {
        int i2 = (i << 1) + this.A01;
        int i3 = i2 + 1;
        double[] dArr = this.A02;
        double d = dArr[i2];
        double d2 = dArr[i3];
        double d3 = qnp.A01;
        double d4 = qnp.A00;
        dArr[i2] = (d * d3) + (d4 * (-d2));
        dArr[i3] = (d * d4) + (d2 * d3);
    }

    public void A07(QNP qnp, int i) {
        int i2 = (i << 1) + this.A01;
        int i3 = i2 + 1;
        double[] dArr = this.A02;
        double d = dArr[i2];
        double d2 = dArr[i3];
        double d3 = qnp.A00;
        double d4 = qnp.A01;
        dArr[i2] = ((-d) * d3) + ((-d2) * d4);
        dArr[i3] = (d * d4) + ((-d2) * d3);
    }

    public void A08(QNP qnp, int i) {
        int i2 = (i << 1) + this.A01;
        int i3 = i2 + 1;
        double[] dArr = this.A02;
        double d = dArr[i2];
        double d2 = dArr[i3];
        double d3 = qnp.A01;
        double d4 = qnp.A00;
        dArr[i2] = (d * d3) + (d2 * d4);
        dArr[i3] = ((-d) * d4) + (d3 * d2);
    }

    public void A09(QNP qnp, int i) {
        int i2 = (i << 1) + this.A01;
        int i3 = i2 + 1;
        double[] dArr = this.A02;
        double d = dArr[i2];
        double d2 = dArr[i3];
        double d3 = qnp.A00;
        double d4 = qnp.A01;
        dArr[i2] = ((-d) * d3) + (d4 * d2);
        dArr[i3] = ((-d) * d4) + ((-d2) * d3);
    }

    public C53785QbB(C53785QbB c53785QbB, int i, int i2) {
        this.A00 = i2 - i;
        this.A02 = c53785QbB.A02;
        this.A01 = i << 1;
    }
}
