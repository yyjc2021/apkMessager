package p000X;

import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;

/* loaded from: classes5.dex */
public final class AO3 implements OV5 {
    public A2L A00;

    @Override // p000X.OV5
    public String AVS(String str, String str2) throws NumberFormatException {
        Phonenumber$PhoneNumber andKeepRawInput;
        C24750yX.A0G(str2, 1);
        A2L a2l = this.A00;
        if (str2.length() == 0) {
            C18960nH.A0E("FbPhoneNumberUtils", "Country code not available");
            andKeepRawInput = null;
        } else {
            try {
                andKeepRawInput = ((PhoneNumberUtil) C273418w.A0D(a2l.A00)).parseAndKeepRawInput(str, str2);
            } catch (NumberParseException unused) {
                andKeepRawInput = null;
            }
        }
        if (andKeepRawInput == null || !a2l.A03(andKeepRawInput)) {
            return null;
        }
        return ((PhoneNumberUtil) C273418w.A0D(a2l.A00)).format(andKeepRawInput, PhoneNumberUtil.PhoneNumberFormat.E164);
    }
}
