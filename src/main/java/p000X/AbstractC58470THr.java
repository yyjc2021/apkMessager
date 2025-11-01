package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.THr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58470THr {
    public static final long A00(float f, long j) {
        long jA0H = j | (AbstractC56224RyX.A0H(f) & KeyPairVersion.UINT32MAX);
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        return jA0H;
    }

    public static final long A01(int i) {
        return A00(i, 4294967296L);
    }
}
