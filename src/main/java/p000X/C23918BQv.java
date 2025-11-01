package p000X;

/* renamed from: X.BQv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23918BQv extends C0JW {

    /* renamed from: $t */
    public final int f1054$t;
    public final String A00;

    public C23918BQv(String str, int i) {
        this.f1054$t = i;
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f1054$t != 0) {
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
        if (!(obj instanceof C23918BQv)) {
            return false;
        }
        C23918BQv c23918BQv = (C23918BQv) obj;
        return c23918BQv.f1054$t == i && C24750yX.areEqual(this.A00, c23918BQv.A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
