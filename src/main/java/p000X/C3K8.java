package p000X;

import android.os.Bundle;
import android.util.Log;
import com.facebook.http.protocol.ApiErrorResult;
import java.io.IOException;
import java.util.concurrent.CancellationException;

/* renamed from: X.3K8 */
/* loaded from: classes2.dex */
public abstract class C3K8 {
    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle A00(Throwable th) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("originalExceptionMessage", AbstractC10760Rg.A0k(AnonymousClass001.A0X(th), ":", th.getMessage()));
        bundleA0G.putString("originalExceptionStack", Log.getStackTraceString(th));
        if (th instanceof InterfaceC75633dN) {
            bundleA0G.putParcelable("result", ((InterfaceC75633dN) th).AnZ());
        }
        return bundleA0G;
    }

    public static EnumC37701k2 A01(Throwable th) {
        if (AbstractC70493Lg.A02(th)) {
            return EnumC37701k2.HTTP_400_AUTHENTICATION;
        }
        if (AbstractC70493Lg.A00(th)) {
            return EnumC37701k2.HTTP_400_OTHER;
        }
        if (AbstractC70493Lg.A01(th)) {
            return EnumC37701k2.HTTP_500_CLASS;
        }
        if (th instanceof C79183m8) {
            ApiErrorResult apiErrorResult = ((C79183m8) th).result;
            int i = apiErrorResult.mErrorSubCode;
            EnumC37701k2 enumC37701k2 = EnumC37701k2.LASSO_LOGIN_UNAVAILABLE_IN_COUNTRY;
            if (i == enumC37701k2.mAsInt) {
                return enumC37701k2;
            }
            int iA00 = apiErrorResult.A00();
            EnumC37701k2 enumC37701k22 = EnumC37701k2.API_EC_USER_CHECKPOINT;
            return iA00 != enumC37701k22.mAsInt ? EnumC37701k2.API_ERROR : enumC37701k22;
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (IOException.class.isInstance(cause)) {
                if (th != null) {
                    if (th.getMessage() != null && th.getMessage().contains("Could not validate certificate")) {
                        return EnumC37701k2.DATE_ERROR;
                    }
                    if (th.getMessage() != null && th.getMessage().contains("GraphQLException: [code] 1610003")) {
                        return EnumC37701k2.TAGGING_ERROR;
                    }
                    if (th.getCause() != null && th.getCause().getMessage() != null && th.getCause().getMessage().contains("StaleWebDataException")) {
                        return EnumC37701k2.ORCA_STALE_WEB_DATA;
                    }
                }
                return EnumC37701k2.CONNECTION_FAILURE;
            }
        }
        for (Throwable cause2 = th; cause2 != null; cause2 = cause2.getCause()) {
            if (OutOfMemoryError.class.isInstance(cause2)) {
                return EnumC37701k2.OUT_OF_MEMORY;
            }
        }
        return ((th instanceof CancellationException) || (th instanceof InterruptedException)) ? EnumC37701k2.CANCELLED : EnumC37701k2.OTHER;
    }
}
