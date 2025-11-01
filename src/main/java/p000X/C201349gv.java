package p000X;

/* renamed from: X.9gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201349gv {
    public C137236bs A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201349gv)) {
                C201349gv c201349gv = (C201349gv) obj;
                if (C24750yX.areEqual(this.A01, c201349gv.A01)) {
                    C137236bs c137236bs = this.A00;
                    C137236bs c137236bs2 = c201349gv.A00;
                    if (c137236bs != null) {
                        if (!c137236bs.equals(c137236bs2)) {
                        }
                    } else if (c137236bs2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
