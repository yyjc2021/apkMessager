package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public final class CG1 extends C36587HZx {
    public Drawable A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CG1) {
                Rect bounds = this.A00.getBounds();
                C24750yX.A0C(bounds);
                Rect bounds2 = ((CG1) obj).A00.getBounds();
                C24750yX.A0C(bounds2);
                if (bounds.height() != bounds2.height() || bounds.width() != bounds2.width()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Rect bounds = this.A00.getBounds();
        C24750yX.A0C(bounds);
        return ((bounds.height() + 31) * 31) + bounds.width();
    }
}
