package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.5vV */
/* loaded from: classes4.dex */
public abstract class AbstractC125515vV {
    public static final Drawable A00(Drawable drawable) {
        Drawable drawable2;
        C24750yX.A0G(drawable, 0);
        while ((drawable instanceof AbstractC45871zv) && (drawable2 = ((AbstractC45871zv) drawable).A00) != null) {
            drawable2.setCallback(drawable.getCallback());
            drawable = drawable2;
        }
        return drawable;
    }

    public static final Drawable A01(Drawable drawable) {
        Drawable drawable2;
        while ((drawable instanceof AbstractC45871zv) && (drawable2 = ((AbstractC45871zv) drawable).A00) != null) {
            drawable2.setCallback(drawable.getCallback());
            drawable = drawable2;
        }
        return drawable;
    }
}
