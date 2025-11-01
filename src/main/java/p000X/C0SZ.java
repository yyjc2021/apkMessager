package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.0SZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0SZ implements Comparable {
    public final int A00;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return C24750yX.A00(this.A00 ^ Integer.MIN_VALUE, ((C0SZ) obj).A00 ^ Integer.MIN_VALUE);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0SZ) && this.A00 == ((C0SZ) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return String.valueOf(this.A00 & KeyPairVersion.UINT32MAX);
    }
}
