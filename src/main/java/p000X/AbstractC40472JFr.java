package p000X;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ParagraphStyle;

/* renamed from: X.JFr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40472JFr {
    public static CharSequence A00(int i, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            ParagraphStyle[] paragraphStyleArr = (ParagraphStyle[]) spanned.getSpans(0, i, ParagraphStyle.class);
            int length = paragraphStyleArr.length;
            if (length != 0) {
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(spanned);
                boolean z = false;
                int i2 = 0;
                boolean z2 = false;
                do {
                    int spanStart = spanned.getSpanStart(paragraphStyleArr[i2]);
                    int spanEnd = spanned.getSpanEnd(paragraphStyleArr[i2]);
                    if (spanStart < 0 && 0 < spanEnd) {
                        spannableStringBuilderA0A.replace(0, 1, (CharSequence) "\n");
                        z = true;
                    }
                    if (!z2 && spanStart < i && i < spanEnd) {
                        spannableStringBuilderA0A.replace(i - 1, i, (CharSequence) "\n");
                        z2 = true;
                    }
                    if (spanEnd >= i) {
                        spannableStringBuilderA0A.setSpan(paragraphStyleArr[i2], spanStart, spanEnd, 33);
                    }
                    i2++;
                    if (z) {
                        break;
                    }
                } while (i2 < length);
                return spannableStringBuilderA0A.subSequence(0, i);
            }
        }
        return charSequence.subSequence(0, i);
    }
}
