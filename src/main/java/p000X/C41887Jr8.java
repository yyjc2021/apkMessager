package p000X;

/* renamed from: X.Jr8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41887Jr8 {
    public C42027Ju7 A01;
    public final int[] A07;
    public final float[] A05 = new float[2];
    public final float[] A06 = new float[2];
    public final float[] A03 = new float[2];
    public final float[] A04 = new float[2];
    public boolean A02 = false;
    public int A00 = 0;

    public C41887Jr8() {
        int[] iArr = new int[2];
        this.A07 = iArr;
        int i = 0;
        do {
            iArr[i] = -1;
            i++;
        } while (i < 2);
    }

    public static final float A00(float[] fArr, int i) {
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f += fArr[i2];
        }
        if (i > 0) {
            return f / i;
        }
        return 0.0f;
    }

    public static final void A01(C41887Jr8 c41887Jr8) {
        if (c41887Jr8.A02) {
            return;
        }
        C42027Ju7 c42027Ju7 = c41887Jr8.A01;
        if (c42027Ju7 != null) {
            C42027Ju7.A04(c42027Ju7);
            c42027Ju7.A0A.set(c42027Ju7.A08);
        }
        c41887Jr8.A02 = true;
    }

    public final void A02() {
        if (this.A02) {
            this.A02 = false;
            int i = 0;
            do {
                this.A05[i] = this.A03[i];
                this.A06[i] = this.A04[i];
                i++;
            } while (i < 2);
            A01(this);
        }
    }
}
