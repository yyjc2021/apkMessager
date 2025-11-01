package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.72X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72X implements InterfaceC21900AcK {
    public final int A00;
    public final ImmutableList A01;
    public final boolean A02;

    public C72X(ImmutableList immutableList, int i, boolean z) {
        this.A02 = z;
        C2N6.A07(immutableList, "options");
        this.A01 = immutableList;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C72X) {
                C72X c72x = (C72X) obj;
                if (this.A02 != c72x.A02 || !C24750yX.areEqual(this.A01, c72x.A01) || this.A00 != c72x.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A01, C2N6.A05(this.A02)) * 31) + this.A00;
    }
}
