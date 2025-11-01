package p000X;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes6.dex */
public final class DER implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (charSequence == null) {
            return null;
        }
        C066307b c066307bA09 = AbstractC066207a.A09(i, i2);
        String strA0u = AbstractC22356AkH.A0u(charSequence, c066307bA09.A00, c066307bA09.A01 + 1);
        if (strA0u == null) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = strA0u.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = strA0u.charAt(i5);
            if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\u0085') {
                sbA0k.append(cCharAt);
            }
        }
        return sbA0k.toString();
    }
}
