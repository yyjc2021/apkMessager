package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.BQw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23919BQw extends C0JW {
    public int A00 = 0;
    public int A01 = 0;

    public C23919BQw() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23919BQw) {
                C23919BQw c23919BQw = (C23919BQw) obj;
                if (this.A00 != c23919BQw.A00 || this.A01 != c23919BQw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }
}
