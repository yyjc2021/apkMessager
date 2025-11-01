package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class HTj extends HTi {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public int[] A08;
    public int[] A09;
    public boolean[] A0A;
    public final int A0B;
    public final Drawable[] A0C;

    public HTj(Drawable[] drawableArr, int i) {
        super(drawableArr);
        this.A06 = true;
        int length = drawableArr.length;
        boolean z = length >= 1;
        if (!z) {
            C0CO.A06(z, "At least one layer required!");
            throw C0RU.createAndThrow();
        }
        this.A0C = drawableArr;
        this.A09 = new int[length];
        this.A08 = new int[length];
        this.A00 = 255;
        this.A0A = new boolean[length];
        this.A02 = 0;
        this.A0B = i;
        A00(this);
    }

    public static void A00(HTj hTj) {
        hTj.A03 = 2;
        int[] iArr = hTj.A09;
        Arrays.fill(iArr, 0);
        iArr[0] = 255;
        int[] iArr2 = hTj.A08;
        Arrays.fill(iArr2, 0);
        iArr2[0] = 255;
        boolean[] zArr = hTj.A0A;
        Arrays.fill(zArr, false);
        zArr[0] = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01(float f) {
        boolean z = true;
        for (int i = 0; i < this.A0C.length; i++) {
            boolean z2 = this.A0A[i];
            int i2 = z2 ? 1 : -1;
            int[] iArr = this.A08;
            int i3 = (int) (this.A09[i] + (i2 * 255 * f));
            iArr[i] = i3;
            if (i3 < 0) {
                iArr[i] = 0;
            }
            if (iArr[i] > 255) {
                iArr[i] = 255;
            }
            int i4 = iArr[i];
            if (z2) {
                if (i4 < 255) {
                    z = false;
                }
            } else if (i4 > 0) {
            }
        }
        return z;
    }

    public void A04() {
        this.A02--;
        invalidateSelf();
    }

    public void A05() {
        this.A03 = 2;
        for (int i = 0; i < this.A0C.length; i++) {
            int[] iArr = this.A08;
            int i2 = 0;
            if (this.A0A[i]) {
                i2 = 255;
            }
            iArr[i] = i2;
        }
        invalidateSelf();
    }

    public void A06(int i) {
        this.A0A[i] = true;
        this.A08[i] = 255;
        if (i == this.A0B) {
            this.A07 = true;
        }
        invalidateSelf();
    }

    public void D1a() {
        this.A06 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008a A[EDGE_INSN: B:106:0x008a->B:90:0x008a BREAK  A[LOOP:0: B:68:0x0021->B:77:0x0058], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008c  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean zA01;
        int i;
        Drawable[] drawableArr;
        int i2 = this.A03;
        int i3 = 0;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                int i4 = this.A01;
                if (i4 <= 0) {
                    C0CO.A04(false);
                    throw C0RU.createAndThrow();
                }
                zA01 = A01((SystemClock.uptimeMillis() - this.A04) / i4);
            }
            while (true) {
                drawableArr = this.A0C;
                if (i3 < drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i3];
                int iCeil = (int) Math.ceil((this.A08[i3] * this.A00) / 255.0d);
                if (drawable != null && iCeil > 0) {
                    this.A02++;
                    if (this.A06) {
                        drawable.mutate();
                    }
                    drawable.setAlpha(iCeil);
                    this.A02--;
                    drawable.draw(canvas);
                }
                i3++;
            }
            if (z) {
                invalidateSelf();
                return;
            }
            if (this.A05) {
                this.A05 = false;
            }
            if (this.A07 && this.A03 == 2 && this.A0A[this.A0B]) {
                this.A07 = false;
                return;
            }
            return;
        }
        System.arraycopy(this.A08, 0, this.A09, 0, this.A0C.length);
        this.A04 = SystemClock.uptimeMillis();
        zA01 = A01(this.A01 == 0 ? 1.0f : 0.0f);
        if (!this.A05 && (i = this.A0B) >= 0) {
            boolean[] zArr = this.A0A;
            if (i < zArr.length && zArr[i]) {
                this.A05 = true;
            }
        }
        this.A03 = zA01 ? 2 : 1;
        z = zA01;
        while (true) {
            drawableArr = this.A0C;
            if (i3 < drawableArr.length) {
            }
            i3++;
        }
        if (z) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.A02 == 0) {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            invalidateSelf();
        }
    }
}
