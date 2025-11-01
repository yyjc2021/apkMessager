package p000X;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: X.JyA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42129JyA implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        AbstractC93754aD.A1L(charSequence, spanned);
        if (charSequence.length() == 0) {
            return charSequence;
        }
        if ((spanned.length() - (i4 - i3)) + (i2 - i) > EnumC39906Iwp.A0C.value) {
            return "";
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i5 = 0;
        int i6 = 0;
        while (i5 < charSequenceSubSequence.length()) {
            char cCharAt = charSequenceSubSequence.charAt(i5);
            int i7 = i6 + 1;
            if (Character.isDigit(cCharAt) || (cCharAt == '+' && i3 == 0 && i6 == 0)) {
                sbA0k.append(cCharAt);
            }
            i5++;
            i6 = i7;
        }
        return sbA0k;
    }
}
