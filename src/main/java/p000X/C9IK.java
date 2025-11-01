package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IK extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f681$t;
    public final long A00;

    @NeverInline
    public C9IK(long j, int i) {
        this.f681$t = i;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f681$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C9IK)) {
            return false;
        }
        C9IK c9ik = (C9IK) obj;
        return c9ik.f681$t == i && this.A00 == c9ik.A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }
}
