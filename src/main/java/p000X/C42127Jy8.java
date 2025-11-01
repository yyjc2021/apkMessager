package p000X;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: X.Jy8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42127Jy8 implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int iIntValue;
        Integer numA0e;
        int iIntValue2;
        Integer numA0e2;
        int iA0A = AbstractC165627oS.A0A(charSequence, spanned, 0);
        if (charSequence.length() == 0) {
            return charSequence;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = charSequence.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (Character.isDigit(cCharAt) || cCharAt == '/') {
                sbA0k.append(cCharAt);
            }
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(C24750yX.A05(spanned.toString(), 0, i3));
        sbA0k2.append((Object) sbA0k);
        String strA0e = AnonymousClass001.A0e(AbstractC93734aB.A18(spanned.toString(), i4), sbA0k2);
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        int length2 = strA0e.length();
        for (int i6 = 0; i6 < length2; i6++) {
            AbstractC22364AkP.A19(strA0e, sbA0k3, i6);
        }
        String string = sbA0k3.toString();
        int length3 = string.length();
        if (length3 != 0) {
            if (length3 == 1) {
                char cCharAt2 = string.charAt(0);
                return ('0' > cCharAt2 || cCharAt2 >= '2') ? "" : sbA0k;
            }
            if (length3 == 2) {
                Integer numA0e3 = AbstractC18180ln.A0e(string);
                return (numA0e3 == null || 1 > (iIntValue = numA0e3.intValue()) || iIntValue >= 13) ? "" : sbA0k;
            }
            if ((length3 != iA0A && length3 != 4) || (numA0e = AbstractC18180ln.A0e(C24750yX.A05(string, 0, 2))) == null || 1 > (iIntValue2 = numA0e.intValue()) || iIntValue2 >= 13 || (numA0e2 = AbstractC18180ln.A0e(AbstractC93734aB.A18(string, 2))) == null || numA0e2.intValue() < 0) {
                return "";
            }
        }
        return sbA0k;
    }
}
