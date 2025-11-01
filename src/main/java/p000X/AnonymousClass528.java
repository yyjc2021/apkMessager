package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;

/* renamed from: X.528, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass528 extends ProgressBar {
    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getHeight());
        }
        super.setIndeterminateDrawable(drawable);
    }
}
