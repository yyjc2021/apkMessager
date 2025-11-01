package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.TUn */
/* loaded from: classes11.dex */
public final class C58570TUn {
    public final long A00;

    public /* synthetic */ C58570TUn(long j) {
        this.A00 = j;
    }

    public static final long A00(float f, long j) {
        return AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) * f, AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) * f);
    }

    public static final long A01(long j, long j2) {
        return AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) - AbstractC36439HSu.A01(j2), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) - AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX));
    }

    public static final long A02(long j, long j2) {
        return AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j) + AbstractC36439HSu.A01(j2), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) + AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX));
    }

    public static String A03(long j) {
        return (9223372034707292159L & j) != 9205357640488583168L ? AbstractC10760Rg.A0y("Offset(", C4T9.A00(AbstractC36440HSv.A00(j)), ", ", C4T9.A00(AbstractC56224RyX.A03(j)), ')') : "Offset.Unspecified";
    }

    public static void A04(long j, StringBuilder sb) {
        sb.append((Object) A03(j));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C58570TUn) && this.A00 == ((C58570TUn) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A03(this.A00);
    }
}
