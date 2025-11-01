package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26534CfI {
    public static final CYM A00(C1D3 c1d3, PhoneNumberUtil phoneNumberUtil, String str) {
        AbstractC93764aE.A13(str, phoneNumberUtil, c1d3);
        int countryCodeForRegion = phoneNumberUtil.getCountryCodeForRegion(str);
        Locale locale = new Locale(c1d3.A04().getLanguage(), str);
        String strValueOf = String.valueOf(countryCodeForRegion);
        C2N6.A07(strValueOf, "countryCode");
        String displayCountry = locale.getDisplayCountry();
        C2N6.A07(displayCountry, "displayCountry");
        CYM cym = new CYM();
        C2N6.A07(strValueOf, "countryCode");
        cym.A00 = strValueOf;
        cym.A01 = str;
        C2N6.A07(displayCountry, "displayCountry");
        cym.A02 = displayCountry;
        if (!C24750yX.areEqual(cym.A00, ConstantsKt.CAMERA_ID_FRONT)) {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return cym;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Country Iso %s is invalid", cym.A01);
        C24750yX.A0C(strLocaleSafe);
        throw AnonymousClass001.A0P(strLocaleSafe);
    }
}
