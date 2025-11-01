package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.SmT */
/* loaded from: classes11.dex */
public abstract class AbstractC57389SmT {
    @NeverInline
    public static final TNO A00(long j, long j2) {
        float fA01 = AbstractC36439HSu.A01(j);
        float fA04 = AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX);
        return new TNO(fA01, fA04, fA01 + AbstractC36439HSu.A01(j2), fA04 + AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX));
    }
}
