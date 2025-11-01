package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class J9C {
    public int A00;
    public Drawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9C) {
                J9C j9c = (J9C) obj;
                if (!C24750yX.areEqual(this.A01, j9c.A01) || this.A00 != j9c.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IconStyleValues(drawable=");
        sbA0k.append(this.A01);
        sbA0k.append(", sizeDp=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
