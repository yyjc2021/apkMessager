package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Tax */
/* loaded from: classes11.dex */
public final class C58685Tax implements UBR {
    @Override // p000X.UBR
    public long AHN(long j, long j2) {
        long jA0H = AbstractC56224RyX.A0H(Math.min(AbstractC36439HSu.A01(j2) / AbstractC36439HSu.A01(j), AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX) / AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX)));
        return (jA0H << 32) | (KeyPairVersion.UINT32MAX & jA0H);
    }
}
