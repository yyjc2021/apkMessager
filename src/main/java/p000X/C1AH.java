package p000X;

import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.1AH, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1AH {
    public static int A00(int i) {
        int iMax = Math.max(i, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (1.0d * iHighestOneBit))) {
            return iHighestOneBit;
        }
        int i2 = iHighestOneBit << 1;
        return i2 > 0 ? i2 : Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
    }

    public static int A01(int hashCode) {
        return (int) (Integer.rotateLeft((int) (hashCode * (-862048943)), 15) * 461845907);
    }

    public static int A02(Object o) {
        return A01(o == null ? 0 : o.hashCode());
    }
}
