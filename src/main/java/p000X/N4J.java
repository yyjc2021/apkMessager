package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;

/* loaded from: classes9.dex */
public abstract class N4J {
    public static final int A00(Exception exc) {
        ApiErrorResult apiErrorResultA0A;
        if (!(exc instanceof ServiceException) || (apiErrorResultA0A = AbstractC44811L6q.A0A((ServiceException) exc)) == null) {
            return 0;
        }
        return apiErrorResultA0A.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[PHI: r2
      0x0023: PHI (r2v1 java.lang.Throwable) = (r2v3 java.lang.Throwable), (r2v4 java.lang.Throwable) binds: [B:15:0x002c, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(Exception exc) {
        Throwable th;
        ApiErrorResult apiErrorResultA0A;
        String message = null;
        if ((exc instanceof ServiceException) && (apiErrorResultA0A = AbstractC44811L6q.A0A((ServiceException) exc)) != null) {
            message = apiErrorResultA0A.A03();
        } else if (exc.getCause() != null) {
            Throwable cause = exc.getCause();
            th = cause;
            if (cause != null) {
                message = th.getMessage();
            }
        } else {
            String message2 = exc.getMessage();
            th = exc;
            if (message2 == null) {
                message = "";
            }
        }
        return String.valueOf(message);
    }
}
