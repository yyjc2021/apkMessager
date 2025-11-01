package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class BR6 extends C0JW {

    /* renamed from: $t */
    public final int f1056$t;
    public final long A00;
    public final long A01;
    public final boolean A02;

    @NeverInline
    public BR6(long j, long j2, boolean z, int i) {
        this.f1056$t = i;
        this.A01 = j;
        this.A00 = j2;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (1 - this.f1056$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BR6)) {
            return false;
        }
        BR6 br6 = (BR6) obj;
        return br6.f1056$t == 1 && this.A01 == br6.A01 && this.A00 == br6.A00 && this.A02 == br6.A02;
    }

    public int hashCode() {
        if (1 - this.f1056$t != 0) {
            return super.hashCode();
        }
        return AbstractC93734aB.A00(AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A01)), this.A02);
    }
}
