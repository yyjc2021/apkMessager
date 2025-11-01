package p000X;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;

/* loaded from: classes10.dex */
public abstract class QSY {
    public static void A00(Spannable spannable, float f, int i, int i2) {
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannable.getSpans(i, i2, RelativeSizeSpan.class)) {
            if (spannable.getSpanStart(relativeSizeSpan) <= i && spannable.getSpanEnd(relativeSizeSpan) >= i2) {
                f *= relativeSizeSpan.getSizeChange();
            }
            if (spannable.getSpanStart(relativeSizeSpan) == i && spannable.getSpanEnd(relativeSizeSpan) == i2 && spannable.getSpanFlags(relativeSizeSpan) == 33) {
                spannable.removeSpan(relativeSizeSpan);
            }
        }
        spannable.setSpan(new RelativeSizeSpan(f), i, i2, 33);
    }

    public static void A01(Spannable spannable, Object obj, int i, int i2) {
        for (Object obj2 : spannable.getSpans(i, i2, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i && spannable.getSpanEnd(obj2) == i2 && spannable.getSpanFlags(obj2) == 33) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i, i2, 33);
    }
}
