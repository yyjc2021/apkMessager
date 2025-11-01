package p000X;

import android.widget.TextView;

/* renamed from: X.Ata, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22902Ata {
    public static final int A00(TextView textView) {
        return textView.getHighlightColor();
    }

    public static final void A01(TextView textView, int i) {
        if (textView.getHighlightColor() != i) {
            textView.setHighlightColor(i);
        }
    }
}
