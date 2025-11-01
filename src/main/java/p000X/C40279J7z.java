package p000X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: X.J7z, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40279J7z {
    public Drawable A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.widget.InputBackgroundComparator");
                Drawable drawable = this.A00;
                Drawable drawable2 = ((C40279J7z) obj).A00;
                if (drawable == null) {
                    if (drawable2 != null) {
                    }
                } else if (drawable2 != null) {
                    if ((drawable instanceof ColorDrawable) && (drawable2 instanceof ColorDrawable)) {
                        if (((ColorDrawable) drawable).getColor() != ((ColorDrawable) drawable2).getColor()) {
                            return false;
                        }
                    } else if (!C24750yX.areEqual(drawable.getConstantState(), drawable2.getConstantState())) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Drawable drawable = this.A00;
        if (drawable != null) {
            return drawable.hashCode();
        }
        return 0;
    }
}
