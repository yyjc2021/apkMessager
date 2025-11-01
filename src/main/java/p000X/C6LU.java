package p000X;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: X.6LU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6LU {
    public final int A00;
    public final int[] A01;
    public final long[] A02;

    @Deprecated
    public final Uri[] A03;
    public final C6LV[] A04;
    public final String[] A05;

    public C6LU(int[] iArr, long[] jArr, C6LV[] c6lvArr, String[] strArr, int i) {
        Uri uri;
        int length = iArr.length;
        int length2 = c6lvArr.length;
        int i2 = 0;
        if (length != length2) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A00 = i;
        this.A01 = iArr;
        this.A04 = c6lvArr;
        this.A02 = jArr;
        this.A03 = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.A03;
            if (i2 >= uriArr.length) {
                this.A05 = strArr;
                return;
            }
            C6LV c6lv = c6lvArr[i2];
            if (c6lv == null) {
                uri = null;
            } else {
                C132496Lc c132496Lc = c6lv.A03;
                AbstractC116205dI.A01(c132496Lc);
                uri = c132496Lc.A01;
            }
            uriArr[i2] = uri;
            i2++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6LU c6lu = (C6LU) obj;
                if (this.A00 != c6lu.A00 || !Arrays.equals(this.A04, c6lu.A04) || !Arrays.equals(this.A01, c6lu.A01) || !Arrays.equals(this.A02, c6lu.A02) || !Arrays.equals(this.A05, c6lu.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = (int) (0 >>> 32);
        return ((((((((((((((this.A00 * 31) - 1) * 31) + i) * 31) + Arrays.hashCode(this.A04)) * 31) + Arrays.hashCode(this.A01)) * 31) + Arrays.hashCode(this.A02)) * 31) + i) * 31 * 31) + Arrays.hashCode(this.A05)) * 31;
    }
}
