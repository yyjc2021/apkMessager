package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2HK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HK {
    public static final long A01 = C2HJ.A00(-1, -1);
    public long A00;

    public static final int A00(long j) {
        return (int) ((j >> 32) & KeyPairVersion.UINT32MAX);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2HK) && this.A00 == ((C2HK) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        long j = this.A00;
        return j != A01 ? AbstractC10760Rg.A0g("Size[width = ", ", height = ", ']', A00(j), (int) (j & KeyPairVersion.UINT32MAX)) : "Size[Invalid]";
    }
}
