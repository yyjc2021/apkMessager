package p000X;

import android.telephony.PhoneNumberUtils;
import com.facebook.phonenumbers.PhoneNumberUtil;

/* renamed from: X.6E5 */
/* loaded from: classes4.dex */
public final class C6E5 {
    public final C1D3 A00 = (C1D3) C272118f.A01(16469);
    public final PhoneNumberUtil A01 = (PhoneNumberUtil) C272118f.A01(131168);

    public static final String A00(C6E5 c6e5, String str) {
        int iIntValue;
        int length = str.length();
        if (length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            int iDigit = Character.digit((int) cCharAt, 10);
            Integer numValueOf = Integer.valueOf(iDigit);
            if (iDigit >= 0 && numValueOf != null && (iIntValue = numValueOf.intValue()) != -1) {
                sb.append(iIntValue);
            } else if (i == 0 && cCharAt == '+') {
                sb.append(cCharAt);
            } else if ((C24750yX.A00(cCharAt, 97) >= 0 && C24750yX.A00(cCharAt, 122) <= 0) || (C24750yX.A00(cCharAt, 65) >= 0 && C24750yX.A00(cCharAt, 90) <= 0)) {
                String strConvertKeypadLettersToDigits = PhoneNumberUtils.convertKeypadLettersToDigits(str);
                C24750yX.A0C(strConvertKeypadLettersToDigits);
                return A00(c6e5, strConvertKeypadLettersToDigits);
            }
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
