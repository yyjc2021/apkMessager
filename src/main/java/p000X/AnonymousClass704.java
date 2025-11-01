package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.704, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass704 implements InterfaceC21900AcK {
    public final int A00;
    public final ImmutableList A01;
    public final boolean A02;

    public AnonymousClass704(ImmutableList immutableList, int i, boolean z) {
        this.A02 = z;
        if (immutableList == null) {
            C2N6.A07(immutableList, "options");
            throw C0RU.createAndThrow();
        }
        this.A01 = immutableList;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass704) {
                AnonymousClass704 anonymousClass704 = (AnonymousClass704) obj;
                if (this.A02 != anonymousClass704.A02 || !C24750yX.areEqual(this.A01, anonymousClass704.A01) || this.A00 != anonymousClass704.A00) {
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
