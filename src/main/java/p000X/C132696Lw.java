package p000X;

import android.util.SparseBooleanArray;

/* renamed from: X.6Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132696Lw {
    public final SparseBooleanArray A00;

    public C132696Lw(SparseBooleanArray sparseBooleanArray) {
        this.A00 = sparseBooleanArray;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C132696Lw) {
            return this.A00.equals(((C132696Lw) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
