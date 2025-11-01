package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.05p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC063205p {
    public static final long A01 = A00(Integer.MAX_VALUE, 3, 1);
    public static final long A00 = A00(1, 7, 1);

    public static long A00(int i, int i2, int i3) {
        return (i2 << 48) | (i & KeyPairVersion.UINT32MAX) | (i3 << 32);
    }
}
