package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Tav */
/* loaded from: classes11.dex */
public final class C58683Tav implements UBR {
    public float A00;

    @Override // p000X.UBR
    public long AHN(long j, long j2) {
        long jA0H = AbstractC56224RyX.A0H(this.A00);
        return (jA0H << 32) | (KeyPairVersion.UINT32MAX & jA0H);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58683Tav) && Float.compare(this.A00, ((C58683Tav) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("FixedScale(value=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
