package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.J8v, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40300J8v {
    public Drawable A00;

    public boolean equals(Object obj) {
        return (obj instanceof C40300J8v) && C24750yX.areEqual(this.A00, ((C40300J8v) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        Drawable drawable = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CachedDrawable(wrappedDrawable=");
        return AnonymousClass001.A0a(drawable, sbA0k);
    }
}
