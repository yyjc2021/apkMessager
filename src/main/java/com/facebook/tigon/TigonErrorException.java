package com.facebook.tigon;

import java.io.IOException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18140lj;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C85993zQ;

/* loaded from: classes3.dex */
public class TigonErrorException extends IOException {
    public static final C85993zQ Companion = new C85993zQ();
    public final TigonError tigonError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TigonErrorException(TigonError tigonError) {
        super(C85993zQ.A02(tigonError, ""));
        C24750yX.A0G(tigonError, 1);
        this.tigonError = tigonError;
    }

    public static final String convertErrorToRequestStatus(TigonError tigonError) {
        return C85993zQ.A01(tigonError);
    }

    public static final String convertExceptionToRequestStatus(IOException iOException) {
        if (iOException == null) {
            return "done";
        }
        TigonError tigonErrorA00 = C85993zQ.A00(iOException);
        return tigonErrorA00 == null ? "error" : C85993zQ.A01(tigonErrorA00);
    }

    public static final String formatTigonError(TigonError tigonError, String str) {
        return C85993zQ.A02(tigonError, str);
    }

    public static final String formatTigonException(IOException iOException) {
        String strA0X = null;
        if (iOException != null) {
            TigonError tigonErrorA00 = C85993zQ.A00(iOException);
            if (tigonErrorA00 != null) {
                String strSubstring = tigonErrorA00.errorDomain;
                if (AbstractC18140lj.A0d(strSubstring, "Tigon", false)) {
                    C24750yX.A0Q(0, strSubstring, "Domain");
                    if (strSubstring.endsWith("Domain")) {
                        strSubstring = strSubstring.substring(5, strSubstring.length() - 6);
                        C24750yX.A0C(strSubstring);
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(tigonErrorA00.category);
                sb.append(':');
                sb.append(strSubstring);
                sb.append(':');
                sb.append(tigonErrorA00.domainErrorCode);
                return sb.toString();
            }
            strA0X = AnonymousClass001.A0X(iOException);
            Throwable cause = iOException.getCause();
            if (cause != null) {
                return AbstractC10760Rg.A0b(strA0X, AnonymousClass001.A0X(cause), '|');
            }
        }
        return strA0X;
    }

    public static final TigonError getUnderlyingTigonError(Throwable th) {
        return C85993zQ.A00(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TigonErrorException(TigonError tigonError, String str) {
        super(C85993zQ.A02(tigonError, str));
        C18P.A1I(tigonError, str);
        this.tigonError = tigonError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TigonErrorException(String str, TigonError tigonError) {
        super(str);
        C18P.A1I(str, tigonError);
        this.tigonError = tigonError;
    }
}
