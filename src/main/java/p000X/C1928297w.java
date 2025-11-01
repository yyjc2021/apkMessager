package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.97w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1928297w implements InterfaceC21880Abz {
    public final boolean A00;
    public final boolean A01;

    @NeverInline
    public C1928297w(C207049rw c207049rw) {
        this.A00 = c207049rw.A00;
        this.A01 = c207049rw.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1928297w) {
                C1928297w c1928297w = (C1928297w) obj;
                if (this.A00 != c1928297w.A00 || this.A01 != c1928297w.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A05(this.A00), this.A01);
    }
}
