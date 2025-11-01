package p000X;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: X.Jy9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42128Jy9 implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        C18O.A1L(charSequence, 0, spanned);
        if (charSequence.length() == 0) {
            return charSequence;
        }
        String string = spanned.toString();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = string.length();
        for (int i5 = 0; i5 < length; i5++) {
            AbstractC22364AkP.A19(string, sbA0k, i5);
        }
        int i6 = MIC.A00.A01(sbA0k.toString()).maxCardLength;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(C24750yX.A05(spanned.toString(), 0, i3));
        sbA0k2.append((Object) charSequence);
        String strA0e = AnonymousClass001.A0e(AbstractC93734aB.A18(spanned.toString(), i4), sbA0k2);
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        int length2 = strA0e.length();
        for (int i7 = 0; i7 < length2; i7++) {
            AbstractC22364AkP.A19(strA0e, sbA0k3, i7);
        }
        return sbA0k3.toString().length() > i6 ? "" : charSequence;
    }
}
