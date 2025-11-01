package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class J9D {
    public int A00;
    public Drawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9D) {
                J9D j9d = (J9D) obj;
                if (this.A00 != j9d.A00 || !C24750yX.areEqual(this.A01, j9d.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpinnerStyleValues(sizeDp=");
        sbA0k.append(this.A00);
        sbA0k.append(", indeterminateDrawable=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
