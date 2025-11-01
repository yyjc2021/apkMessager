package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186268pi extends C0JW {

    /* renamed from: $t */
    public final int f406$t;
    public final boolean A00;
    public final boolean A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186268pi(int i) {
        this(false, false, 1);
        this.f406$t = i;
        this.f406$t = 1;
    }

    public boolean equals(Object obj) {
        if (1 - this.f406$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C186268pi)) {
            return false;
        }
        C186268pi c186268pi = (C186268pi) obj;
        return c186268pi.f406$t == 1 && this.A00 == c186268pi.A00 && this.A01 == c186268pi.A01;
    }

    public int hashCode() {
        return 1 - this.f406$t != 0 ? super.hashCode() : AbstractC93734aB.A00(AbstractC93734aB.A06(this.A00), this.A01);
    }

    @NeverInline
    public C186268pi(boolean z, boolean z2, int i) {
        this.f406$t = i;
        this.A00 = z;
        this.A01 = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186268pi() {
        this(false, true, 1);
        this.f406$t = 1;
    }
}
