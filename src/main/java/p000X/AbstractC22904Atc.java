package p000X;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Atc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22904Atc {
    @NeverInline
    public static final void A00(Drawable drawable, TextView textView) {
        if (textView.getTextCursorDrawable() != drawable) {
            textView.setTextCursorDrawable(drawable);
        }
    }
}
