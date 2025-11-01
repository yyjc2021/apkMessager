package p000X;

import android.graphics.Typeface;
import android.os.Build;
import android.text.style.TextAppearanceSpan;

/* loaded from: classes11.dex */
public final class TEF {
    public Typeface A00(TextAppearanceSpan textAppearanceSpan) {
        if (Build.VERSION.SDK_INT >= 29) {
            return textAppearanceSpan.getTypeface();
        }
        return null;
    }
}
