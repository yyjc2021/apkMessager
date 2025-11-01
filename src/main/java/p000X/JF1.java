package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes8.dex */
public abstract class JF1 {
    public static final long A00(float f, float f2) {
        return (Float.floatToIntBits(f2) & KeyPairVersion.UINT32MAX) | (Float.floatToIntBits(f) << 32);
    }
}
