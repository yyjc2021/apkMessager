package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.TSu */
/* loaded from: classes11.dex */
public final class C58566TSu {
    public final long A00;

    public /* synthetic */ C58566TSu(long j) {
        this.A00 = j;
    }

    public static final float A00(long j) {
        return AbstractC56224RyX.A03(j);
    }

    public static final long A01(long j, long j2) {
        return AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) - AbstractC36439HSu.A01(j2), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) - AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX));
    }

    public static final long A02(long j, long j2) {
        return AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) + AbstractC36439HSu.A01(j2), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) + AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C58566TSu) && this.A00 == ((C58566TSu) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        long j = this.A00;
        StringBuilder sbA10 = AbstractC56225RyY.A10();
        sbA10.append(AbstractC36440HSv.A00(j));
        AnonymousClass001.A1G(sbA10);
        sbA10.append(AbstractC56224RyX.A03(j));
        return AnonymousClass001.A0e(") px/sec", sbA10);
    }
}
