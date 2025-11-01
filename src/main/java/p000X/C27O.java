package p000X;

import java.util.Arrays;

/* renamed from: X.27O */
/* loaded from: classes2.dex */
public final class C27O implements C4BZ {
    public static final int A03 = AbstractC478228o.A00.size();
    public static final int A04 = AnonymousClass277.ALL.mIntValue;
    public static final int A05 = AnonymousClass277.HORIZONTAL.mIntValue;
    public static final int A06 = AnonymousClass277.VERTICAL.mIntValue;
    public long A00 = -1;
    public boolean A01;
    public float[] A02;

    public final float A00(int i) {
        byte b = (byte) ((this.A00 >> (i * 4)) & 15);
        if (b == 15) {
            return Float.NaN;
        }
        float[] fArr = this.A02;
        if (fArr != null) {
            return fArr[b];
        }
        throw AnonymousClass001.A0O();
    }

    public final float A01(AnonymousClass277 anonymousClass277) {
        float[] fArr;
        if (this.A00 != -1) {
            byte b = (byte) ((r1 >> (anonymousClass277.mIntValue * 4)) & 15);
            if (b != 15) {
                fArr = this.A02;
                if (fArr == null) {
                    throw AnonymousClass001.A0O();
                }
            } else if (this.A01) {
                b = (byte) ((r1 >> (((anonymousClass277 == AnonymousClass277.TOP || anonymousClass277 == AnonymousClass277.BOTTOM) ? A06 : A05) * 4)) & 15);
                if (b != 15 || (b = (byte) ((r1 >> (A04 * 4)) & 15)) != 15) {
                    fArr = this.A02;
                    if (fArr == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
            }
            return fArr[b];
        }
        return 0.0f;
    }

    public final void A02(AnonymousClass277 anonymousClass277, float f) {
        float[] fArr;
        int i = anonymousClass277.mIntValue;
        float fA00 = A00(i);
        boolean zIsNaN = Float.isNaN(fA00);
        boolean zIsNaN2 = Float.isNaN(f);
        if (zIsNaN) {
            if (zIsNaN2) {
                return;
            }
        } else if (!zIsNaN2 && Math.abs(f - fA00) < 1.0E-5f) {
            return;
        }
        long j = this.A00;
        int i2 = i * 4;
        byte b = (byte) ((j >> i2) & 15);
        if (AbstractC478528r.A00(f)) {
            long j2 = (15 << i2) | j;
            this.A00 = j2;
            j = j2;
            fArr = this.A02;
            if (fArr == null) {
                throw AnonymousClass001.A0O();
            }
            f = Float.NaN;
        } else {
            if (b == 15) {
                float[] fArr2 = this.A02;
                int i3 = 0;
                if (fArr2 == null) {
                    this.A02 = new float[]{Float.NaN, Float.NaN};
                    b = 0;
                } else {
                    int length = fArr2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            int iMin = Math.min(length * 2, A03);
                            float[] fArr3 = new float[iMin];
                            while (i3 < iMin) {
                                fArr3[i3] = (i3 < 0 || i3 >= length) ? Float.NaN : fArr2[i3];
                                i3++;
                            }
                            this.A02 = fArr3;
                            b = (byte) length;
                        } else {
                            if (AbstractC478528r.A00(fArr2[i4])) {
                                b = (byte) i4;
                                break;
                            }
                            i4++;
                        }
                    }
                }
                if (b >= A03) {
                    throw AnonymousClass001.A0P("The newIndex for the array cannot be bigger than the amount of Yoga Edges.");
                }
                long j3 = (((15 << i2) ^ (-1)) & j) | (b << i2);
                this.A00 = j3;
                j = j3;
            }
            fArr = this.A02;
            if (fArr == null) {
                throw AnonymousClass001.A0O();
            }
        }
        fArr[b] = f;
        this.A01 = ((((int) (j >> 24)) ^ (-1)) & 4095) != 0;
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C27O c27o = (C27O) obj;
        return this == c27o || (c27o != null && this.A00 == c27o.A00 && this.A01 == c27o.A01 && Arrays.equals(this.A02, c27o.A02));
    }
}
