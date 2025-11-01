package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.32w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672532w extends C0JW implements InterfaceC881848y {
    public final long A00;
    public final long A01;

    @NeverInline
    public C672532w(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C672532w) {
                C672532w c672532w = (C672532w) obj;
                if (this.A01 != c672532w.A01 || this.A00 != c672532w.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.A00;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }
}
