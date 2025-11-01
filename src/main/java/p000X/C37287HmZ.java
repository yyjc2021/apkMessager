package p000X;

import android.graphics.drawable.Drawable;
import android.widget.EditText;

/* renamed from: X.HmZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37287HmZ extends EditText {
    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != null) {
            drawable.mutate();
        }
        super.setBackground(drawable);
    }
}
