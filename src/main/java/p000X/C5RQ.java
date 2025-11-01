package p000X;

import java.util.Arrays;

/* renamed from: X.5RQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5RQ extends C0JW {
    public final int A00;
    public final int A01;

    public C5RQ(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5RQ) {
                C5RQ c5rq = (C5RQ) obj;
                if (this.A01 != c5rq.A01 || this.A00 != c5rq.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC93744aC.A0v("%08x-0-%x", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(this.A01), this.A00), 2));
    }
}
