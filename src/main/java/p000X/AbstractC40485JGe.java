package p000X;

import android.icu.text.BreakIterator;
import android.text.SpannableStringBuilder;
import redex.C$StoreFenceHelper;

/* renamed from: X.JGe */
/* loaded from: classes8.dex */
public abstract class AbstractC40485JGe {
    public static final J9N A00(CharSequence charSequence, int i, boolean z) {
        J9N j9n;
        if (charSequence.length() <= i) {
            j9n = new J9N();
            j9n.A00 = charSequence;
            j9n.A01 = false;
        } else {
            BreakIterator wordInstance = BreakIterator.getWordInstance();
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequence);
            wordInstance.setText(spannableStringBuilderA0A.toString());
            int iFirst = wordInstance.first();
            int i2 = iFirst;
            while (iFirst != -1 && iFirst <= i) {
                i2 = iFirst;
                iFirst = wordInstance.next();
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilderA0A, 0, i2);
            if (z) {
                spannableStringBuilder.append((CharSequence) "...");
            }
            j9n = new J9N();
            j9n.A00 = spannableStringBuilder;
            j9n.A01 = true;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j9n;
    }
}
