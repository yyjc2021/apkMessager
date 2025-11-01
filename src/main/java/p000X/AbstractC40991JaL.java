package p000X;

import android.content.res.TypedArray;

/* renamed from: X.JaL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40991JaL {
    public final C40832JUj A00 = new C40832JUj();

    public C40832JUj A00() {
        int i;
        C40832JUj c40832JUj = this.A00;
        int i2 = c40832JUj.A0C;
        int[] iArr = c40832JUj.A0L;
        if (i2 != 1) {
            i = c40832JUj.A05;
            iArr[0] = i;
            int i3 = c40832JUj.A09;
            iArr[1] = i3;
            iArr[2] = i3;
        } else {
            int i4 = c40832JUj.A09;
            iArr[0] = i4;
            iArr[1] = i4;
            i = c40832JUj.A05;
            iArr[2] = i;
        }
        iArr[3] = i;
        float[] fArr = c40832JUj.A0K;
        if (i2 == 1) {
            fArr[0] = 0.0f;
            float f = c40832JUj.A02;
            fArr[1] = Math.min(f, 1.0f);
            fArr[2] = Math.min(f + c40832JUj.A00, 1.0f);
            fArr[3] = 1.0f;
            return c40832JUj;
        }
        float f2 = c40832JUj.A02;
        float f3 = 1.0f - f2;
        float f4 = c40832JUj.A00;
        fArr[0] = Math.max((f3 - f4) / 2.0f, 0.0f);
        fArr[1] = Math.max((f3 - 0.001f) / 2.0f, 0.0f);
        float f5 = f2 + 1.0f;
        fArr[2] = Math.min((f5 + 0.001f) / 2.0f, 1.0f);
        fArr[3] = Math.min((f5 + f4) / 2.0f, 1.0f);
        return c40832JUj;
    }

    public void A01(float f) {
        int iMin = (int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f);
        C40832JUj c40832JUj = this.A00;
        c40832JUj.A05 = (iMin << 24) | (c40832JUj.A05 & 16777215);
    }

    public void A02(float f) {
        int iMin = (int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f);
        C40832JUj c40832JUj = this.A00;
        c40832JUj.A09 = (iMin << 24) | (c40832JUj.A09 & 16777215);
    }

    public void A03(int i) {
        if (i < 0) {
            throw AbstractC10760Rg.A03("Given invalid width: ", i);
        }
        this.A00.A08 = i;
    }

    public void A04(long j) {
        if (j < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0W("Given a negative duration: ", j));
        }
        this.A00.A0D = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0177 A[PHI: r0
      0x0177: PHI (r0v54 int) = (r0v53 int), (r0v55 int) binds: [B:38:0x00c3, B:40:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(TypedArray typedArray) {
        if (typedArray.hasValue(3)) {
            C40832JUj c40832JUj = this.A00;
            c40832JUj.A0I = typedArray.getBoolean(3, c40832JUj.A0I);
        }
        if (typedArray.hasValue(0)) {
            C40832JUj c40832JUj2 = this.A00;
            c40832JUj2.A0H = typedArray.getBoolean(0, c40832JUj2.A0H);
        }
        if (typedArray.hasValue(1)) {
            A01(typedArray.getFloat(1, 0.3f));
        }
        if (typedArray.hasValue(11)) {
            A02(typedArray.getFloat(11, 1.0f));
        }
        if (typedArray.hasValue(7)) {
            A04(typedArray.getInt(7, (int) this.A00.A0D));
        }
        if (typedArray.hasValue(14)) {
            C40832JUj c40832JUj3 = this.A00;
            c40832JUj3.A0A = typedArray.getInt(14, c40832JUj3.A0A);
        }
        if (typedArray.hasValue(15)) {
            C40832JUj c40832JUj4 = this.A00;
            long j = typedArray.getInt(15, (int) c40832JUj4.A0E);
            if (j < 0) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0W("Given a negative repeat delay: ", j));
            }
            c40832JUj4.A0E = j;
        }
        if (typedArray.hasValue(16)) {
            C40832JUj c40832JUj5 = this.A00;
            c40832JUj5.A0B = typedArray.getInt(16, c40832JUj5.A0B);
        }
        if (typedArray.hasValue(18)) {
            C40832JUj c40832JUj6 = this.A00;
            long j2 = typedArray.getInt(18, (int) c40832JUj6.A0F);
            if (j2 < 0) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0W("Given a negative start delay: ", j2));
            }
            c40832JUj6.A0F = j2;
        }
        if (typedArray.hasValue(5)) {
            C40832JUj c40832JUj7 = this.A00;
            int i = typedArray.getInt(5, c40832JUj7.A06);
            if (i != 1) {
                int i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        c40832JUj7.A06 = 0;
                    } else {
                        c40832JUj7.A06 = i2;
                    }
                }
            } else {
                c40832JUj7.A06 = 1;
            }
        }
        if (typedArray.hasValue(17)) {
            C40832JUj c40832JUj8 = this.A00;
            if (typedArray.getInt(17, c40832JUj8.A0C) != 1) {
                c40832JUj8.A0C = 0;
            } else {
                c40832JUj8.A0C = 1;
            }
        }
        if (typedArray.hasValue(6)) {
            C40832JUj c40832JUj9 = this.A00;
            float f = typedArray.getFloat(6, c40832JUj9.A00);
            if (f < 0.0f) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Given invalid dropoff value: ", f));
            }
            c40832JUj9.A00 = f;
        }
        if (typedArray.hasValue(9)) {
            A03(typedArray.getDimensionPixelSize(9, this.A00.A08));
        }
        if (typedArray.hasValue(8)) {
            C40832JUj c40832JUj10 = this.A00;
            int dimensionPixelSize = typedArray.getDimensionPixelSize(8, c40832JUj10.A07);
            if (dimensionPixelSize < 0) {
                throw AbstractC10760Rg.A03("Given invalid height: ", dimensionPixelSize);
            }
            c40832JUj10.A07 = dimensionPixelSize;
        }
        if (typedArray.hasValue(13)) {
            C40832JUj c40832JUj11 = this.A00;
            float f2 = typedArray.getFloat(13, c40832JUj11.A02);
            if (f2 < 0.0f) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Given invalid intensity value: ", f2));
            }
            c40832JUj11.A02 = f2;
        }
        if (typedArray.hasValue(20)) {
            C40832JUj c40832JUj12 = this.A00;
            float f3 = typedArray.getFloat(20, c40832JUj12.A04);
            if (f3 < 0.0f) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Given invalid width ratio: ", f3));
            }
            c40832JUj12.A04 = f3;
        }
        if (typedArray.hasValue(10)) {
            C40832JUj c40832JUj13 = this.A00;
            float f4 = typedArray.getFloat(10, c40832JUj13.A01);
            if (f4 < 0.0f) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Given invalid height ratio: ", f4));
            }
            c40832JUj13.A01 = f4;
        }
        if (typedArray.hasValue(19)) {
            C40832JUj c40832JUj14 = this.A00;
            c40832JUj14.A03 = typedArray.getFloat(19, c40832JUj14.A03);
        }
    }
}
