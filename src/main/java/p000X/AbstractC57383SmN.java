package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.SmN */
/* loaded from: classes11.dex */
public abstract class AbstractC57383SmN {
    public static final boolean A00(S6M s6m, long j) {
        if (!s6m.A03.A09) {
            return false;
        }
        S80 s80 = TVU.A02(s6m).A0a.A05;
        if (!s80.A0h().A09) {
            return false;
        }
        long jBef = s80.Bef(0L);
        float fA01 = AbstractC36439HSu.A01(jBef);
        float fA04 = AbstractC56224RyX.A04(jBef, KeyPairVersion.UINT32MAX);
        long j2 = s6m.A00;
        float f = ((int) (j2 >> 32)) + fA01;
        float f2 = ((int) (j2 & KeyPairVersion.UINT32MAX)) + fA04;
        float fA012 = AbstractC36439HSu.A01(j);
        if (fA01 > fA012 || fA012 > f) {
            return false;
        }
        float fA042 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        return fA04 <= fA042 && fA042 <= f2;
    }
}
