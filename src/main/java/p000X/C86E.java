package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.86E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C86E extends C0JW {
    public final long A00;
    public final long A01;

    @NeverInline
    public C86E(long j, long j2) {
        this.A00 = j;
        this.A01 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C86E) {
                C86E c86e = (C86E) obj;
                if (this.A00 != c86e.A00 || this.A01 != c86e.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.A01;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }
}
