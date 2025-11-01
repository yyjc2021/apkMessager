package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.tigon.TigonErrorException;

/* renamed from: X.2ws */
/* loaded from: classes2.dex */
public final class C64952ws {
    public static boolean A00(Throwable th) {
        ApiErrorResult apiErrorResult;
        int iA00;
        int i;
        if (!(th instanceof ServiceException)) {
            if (th.getCause() != null && th.getCause().getCause() != null && (th.getCause().getCause() instanceof TigonErrorException)) {
                iA00 = ((TigonErrorException) th.getCause().getCause()).tigonError.domainErrorCode;
                i = 401;
                if (iA00 != i) {
                    return true;
                }
            }
            return false;
        }
        ServiceException serviceException = (ServiceException) th;
        if (serviceException.errorCode == EnumC37701k2.API_ERROR && (apiErrorResult = (ApiErrorResult) serviceException.result.A0A()) != null) {
            iA00 = apiErrorResult.A00();
            if (iA00 != 190) {
                i = 102;
                if (iA00 != i) {
                }
            }
            return true;
        }
        return false;
    }
}
