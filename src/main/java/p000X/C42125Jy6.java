package p000X;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: X.Jy6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42125Jy6 implements InputFilter {
    public String A00;

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) throws NumberFormatException {
        AbstractC93754aD.A1L(charSequence, spanned);
        if (charSequence.length() == 0) {
            return charSequence;
        }
        String str = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            AbstractC22364AkP.A19(str, sbA0k, i5);
        }
        int i6 = Integer.parseInt(MIC.A00.A01(sbA0k.toString()).securityCodeLength);
        String string = charSequence.toString();
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        int length2 = string.length();
        for (int i7 = 0; i7 < length2; i7++) {
            AbstractC22364AkP.A19(string, sbA0k2, i7);
        }
        String string2 = sbA0k2.toString();
        return (spanned.length() - (i4 - i3)) + string2.length() > i6 ? "" : string2;
    }
}
