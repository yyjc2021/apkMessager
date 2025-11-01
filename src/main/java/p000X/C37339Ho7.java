package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;

/* renamed from: X.Ho7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37339Ho7 extends ProgressBar {
    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getHeight());
        }
        super.setIndeterminateDrawable(drawable);
    }
}
