package p000X;

import android.telephony.PhoneNumberUtils;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import dalvik.annotation.optimization.NeverInline;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public final class A2L {
    public static final Pattern A01 = Pattern.compile("^[0-9+\\(\\)#,;\\.\\s\\*\\-]+$");
    public static final Pattern A02 = Pattern.compile("(?:55[02-8]|99[0-9])\\d{7}");
    public final C273418w A00 = C273518x.A00(131168);

    public final Phonenumber$PhoneNumber A00(String str) {
        String str2 = (String) AbstractC93754aD.A0l(115533);
        if (str2 == null || str2.length() == 0) {
            C18960nH.A0E("FbPhoneNumberUtils", "Country code not available");
            return null;
        }
        try {
            return ((PhoneNumberUtil) C273418w.A0D(this.A00)).parseAndKeepRawInput(str, str2);
        } catch (NumberParseException unused) {
            return null;
        }
    }

    public final String A01(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (!AbstractC18130li.A0V(str, "*", false) && !AbstractC18130li.A0V(str, "#", false)) {
            Phonenumber$PhoneNumber phonenumber$PhoneNumberA00 = A00(str);
            if (phonenumber$PhoneNumberA00 == null) {
                return str;
            }
            Object objA0l = AbstractC93754aD.A0l(115533);
            C0M4 c0m4 = this.A00.A00;
            return ((PhoneNumberUtil) c0m4.get()).format(phonenumber$PhoneNumberA00, C24750yX.areEqual(objA0l, ((PhoneNumberUtil) c0m4.get()).data.getRegionCodeForCountryCallingCode(phonenumber$PhoneNumberA00.countryCode_)) ^ true ? PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL : PhoneNumberUtil.PhoneNumberFormat.NATIONAL);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (PhoneNumberUtils.isDialable(cCharAt)) {
                sbA0k.append(cCharAt);
            }
        }
        String string = sbA0k.toString();
        return string == null ? "" : string;
    }

    public final String A02(String str) {
        Phonenumber$PhoneNumber phonenumber$PhoneNumberA00;
        if (str == null || str.length() == 0 || (phonenumber$PhoneNumberA00 = A00(str)) == null) {
            return null;
        }
        return ((PhoneNumberUtil) C273418w.A0D(this.A00)).format(phonenumber$PhoneNumberA00, PhoneNumberUtil.PhoneNumberFormat.E164);
    }

    @NeverInline
    public final boolean A03(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) C273418w.A0D(this.A00);
        return phoneNumberUtil.isValidNumberForRegion(phonenumber$PhoneNumber, phoneNumberUtil.getRegionCodeForNumber(phonenumber$PhoneNumber));
    }
}
