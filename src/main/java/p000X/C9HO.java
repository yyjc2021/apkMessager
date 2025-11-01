package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9HO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HO extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;

    @NeverInline
    public C9HO(int i, int i2, int i3) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HO) {
                C9HO c9ho = (C9HO) obj;
                if (this.A01 != c9ho.A01 || this.A00 != c9ho.A00 || this.A02 != c9ho.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A01 * 31) + this.A00) * 31) + this.A02;
    }
}
