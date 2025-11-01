package p000X;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes6.dex */
public final class DEQ implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        C24750yX.A0G(charSequence, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i5 = i; i5 < i2; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (D0Q.A01(cCharAt)) {
                sbA0k.append(cCharAt);
            }
        }
        if (sbA0k.length() == i2 - i) {
            return null;
        }
        return sbA0k.toString();
    }
}
