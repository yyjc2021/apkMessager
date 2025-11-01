package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* renamed from: X.SmU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57390SmU {
    public static final TN6 A00(float f, float f2, float f3, float f4, long j) {
        long jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX));
        TN6 tn6 = new TN6();
        tn6.A01 = f;
        tn6.A03 = f2;
        tn6.A02 = f3;
        tn6.A00 = f4;
        tn6.A06 = jA0S;
        tn6.A07 = jA0S;
        tn6.A05 = jA0S;
        tn6.A04 = jA0S;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tn6;
    }
}
