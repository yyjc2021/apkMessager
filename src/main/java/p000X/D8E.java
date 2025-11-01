package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D8E {
    public static final /* synthetic */ D8E A0a = new D8E();
    public static final EBC A0Z = A00("username");
    public static final EBC A00 = A00("password");
    public static final EBC A0G = A00("emailAddress");
    public static final EBC A0J = A00("newUsername");
    public static final EBC A0I = A00("newPassword");
    public static final EBC A0V = A00("postalAddress");
    public static final EBC A0W = A00("postalCode");
    public static final EBC A0E = A00("creditCardNumber");
    public static final EBC A0F = A00("creditCardSecurityCode");
    public static final EBC A0A = A00("creditCardExpirationDate");
    public static final EBC A0C = A00("creditCardExpirationMonth");
    public static final EBC A0D = A00("creditCardExpirationYear");
    public static final EBC A0B = A00("creditCardExpirationDay");
    public static final EBC A02 = A00("addressCountry");
    public static final EBC A04 = A00("addressRegion");
    public static final EBC A03 = A00("addressLocality");
    public static final EBC A05 = A00("streetAddress");
    public static final EBC A01 = A00("extendedAddress");
    public static final EBC A0X = A00("extendedPostalCode");
    public static final EBC A0L = A00("personName");
    public static final EBC A0K = A00("personGivenName");
    public static final EBC A0M = A00("personFamilyName");
    public static final EBC A0O = A00("personMiddleName");
    public static final EBC A0N = A00("personMiddleInitial");
    public static final EBC A0P = A00("personNamePrefix");
    public static final EBC A0Q = A00("personNameSuffix");
    public static final EBC A0S = A00("phoneNumber");
    public static final EBC A0T = A00("phoneNumberDevice");
    public static final EBC A0R = A00("phoneCountryCode");
    public static final EBC A0U = A00("phoneNational");
    public static final EBC A0H = A00("gender");
    public static final EBC A07 = A00("birthDateFull");
    public static final EBC A06 = A00("birthDateDay");
    public static final EBC A08 = A00("birthDateMonth");
    public static final EBC A09 = A00("birthDateYear");
    public static final EBC A0Y = A00("smsOTPCode");

    public static final C27945DFt A00(String str) {
        Set setA13 = C18N.A13(str);
        C27945DFt c27945DFt = new C27945DFt();
        c27945DFt.A00 = setA13;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27945DFt;
    }
}
