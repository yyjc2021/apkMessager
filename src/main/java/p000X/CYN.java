package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public final class CYN {
    public int A00;
    public Drawable A01;
    public CharSequence A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYN) {
                CYN cyn = (CYN) obj;
                if (!C24750yX.areEqual(this.A02, cyn.A02) || !C24750yX.areEqual(this.A01, cyn.A01) || this.A00 != cyn.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A01, C2N6.A03(this.A02)) * 31) + this.A00;
    }
}
