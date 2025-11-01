package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Smg */
/* loaded from: classes11.dex */
public abstract class AbstractC57402Smg {
    public static final boolean A00(C57329SlT c57329SlT, long j, long j2) {
        boolean zA1P = AnonymousClass001.A1P(c57329SlT.A01, 1);
        long j3 = c57329SlT.A04;
        float fA01 = AbstractC36439HSu.A01(j3);
        float fA04 = AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX);
        float fA012 = AbstractC36439HSu.A01(j2);
        float f = zA1P ? 1.0f : 0.0f;
        float f2 = fA012 * f;
        float fA042 = AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX) * f;
        return C18O.A1T((fA01 > (((int) (j >> 32)) + f2) ? 1 : (fA01 == (((int) (j >> 32)) + f2) ? 0 : -1))) | AbstractC93754aD.A1S((fA01 > (-f2) ? 1 : (fA01 == (-f2) ? 0 : -1))) | AbstractC93754aD.A1S((fA04 > (-fA042) ? 1 : (fA04 == (-fA042) ? 0 : -1))) | (fA04 > ((int) (j & KeyPairVersion.UINT32MAX)) + fA042);
    }
}
