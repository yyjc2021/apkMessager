package p000X;

import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.3zQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85993zQ {
    @NeverInline
    public static final TigonError A00(Throwable th) {
        while (true) {
            if (!(th instanceof IOException)) {
                break;
            }
            if (th instanceof TigonErrorException) {
                TigonErrorException tigonErrorException = (TigonErrorException) th;
                if (tigonErrorException != null) {
                    return tigonErrorException.tigonError;
                }
            } else {
                th = th.getCause();
            }
        }
        return null;
    }

    @NeverInline
    public static final String A01(TigonError tigonError) {
        C24750yX.A0G(tigonError, 0);
        int iOrdinal = tigonError.category.ordinal();
        return iOrdinal != 1 ? iOrdinal != 0 ? "error" : "done" : "cancelled";
    }

    public static final String A02(TigonError tigonError, String str) {
        C24750yX.A0G(tigonError, 0);
        C24750yX.A0G(str, 1);
        StringBuilder sb = new StringBuilder();
        sb.append("TigonError(");
        sb.append("error=");
        sb.append(tigonError.category.toString());
        sb.append(", ");
        sb.append("errorDomain=");
        sb.append(tigonError.errorDomain);
        sb.append(", ");
        sb.append("domainErrorCode=");
        sb.append(tigonError.domainErrorCode);
        if (str.length() != 0) {
            sb.append(", tigonErrorClassname=");
            sb.append(str);
        }
        String str2 = tigonError.analyticsDetail;
        if (str2.length() != 0) {
            sb.append(", analyticsDetail=\"");
            sb.append(str2);
            sb.append("\"");
        }
        sb.append(")");
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
