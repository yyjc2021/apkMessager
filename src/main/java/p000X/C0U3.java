package p000X;

import android.text.TextUtils;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.0U3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0U3 {
    public Integer A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (obj instanceof C0U3) {
            return this.A02.equals(((C0U3) obj).A02);
        }
        return false;
    }

    public int hashCode() {
        return this.A02.hashCode();
    }

    public String toString() {
        return this.A02;
    }

    public static C0U3 A00(String str) throws NumberFormatException {
        Integer num;
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("rawKeyID cannot be empty");
        }
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length != 4) {
            throw AnonymousClass001.A0L("rawKeyID wrong format");
        }
        String str2 = strArrSplit[0];
        if (TextUtils.isEmpty(str2.trim())) {
            throw AnonymousClass001.A0L("appID must not be empty");
        }
        String str3 = strArrSplit[1];
        String str4 = strArrSplit[2];
        String str5 = strArrSplit[3];
        try {
            try {
                String upperCase = str3.toUpperCase(Locale.US);
                if (upperCase.equals("RS256")) {
                    num = C0RG.A00;
                } else {
                    if (!upperCase.equals("ES256")) {
                        throw AnonymousClass001.A0L(upperCase);
                    }
                    num = C0RG.A01;
                }
            } catch (IllegalArgumentException unused) {
                if (str3.equals("SHA256withRSA")) {
                    num = C0RG.A00;
                } else {
                    if (!str3.equals("SHA256withECDSA")) {
                        throw AnonymousClass001.A0L("Unrecognized JCA algorithm");
                    }
                    num = C0RG.A01;
                }
            }
            try {
                Long.parseLong(str4, 10);
                try {
                    Long.parseLong(str5, 10);
                    C0U3 c0u3 = new C0U3();
                    c0u3.A02 = str;
                    c0u3.A01 = str2;
                    c0u3.A00 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c0u3;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unable to parse createdTime ", str5), e);
                }
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unable to parse keyID ", str4), e2);
            }
        } catch (IllegalArgumentException unused2) {
            throw AbstractC10760Rg.A04("Unknown SignatureAlgorithm name or JCA value", str3);
        }
    }
}
