package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2HJ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2HJ {
    public static final long A00(int i, int i2) {
        return (i2 & KeyPairVersion.UINT32MAX) | (i << 32);
    }
}
