package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.JoD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41820JoD {
    public static final long A00(float f, float f2) {
        long jFloatToIntBits = (Float.floatToIntBits(f2) & KeyPairVersion.UINT32MAX) | (Float.floatToIntBits(f) << 32);
        long j = JJ2.A00;
        return jFloatToIntBits;
    }

    public static long A01(HTZ htz, long j) {
        return A00(JBT.A00(htz.A0E(), 0.0f, Float.intBitsToFloat((int) (j >> 32))), JBT.A00(htz.A0G(), 0.0f, C41735Jmg.A00(j)));
    }

    public static long A02(String str, float f, float f2) {
        return A00(f2, JBT.A00(str, 0.0f, f));
    }
}
