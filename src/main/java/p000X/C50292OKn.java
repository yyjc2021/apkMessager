package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.OKn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50292OKn extends WeakReference {
    public int A00;

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (this != obj) {
                C50292OKn c50292OKn = (C50292OKn) obj;
                if (this.A00 != c50292OKn.A00 || get() != c50292OKn.get()) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.A00;
    }
}
