package p000X;

import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class R2Z implements InterfaceC55628Rlq {
    public FbUserSession A00;
    public WeakReference A01;

    @Override // p000X.InterfaceC55628Rlq
    public void CE1(AbstractC52316PkX abstractC52316PkX) {
        Throwable cause;
        C52834PuD c52834PuD = (C52834PuD) this.A01.get();
        if (c52834PuD == null || c52834PuD.A09 || (cause = abstractC52316PkX.getCause()) == null) {
            return;
        }
        if ((cause instanceof Error) || (cause instanceof RuntimeException)) {
            c52834PuD.A09 = true;
            String message = cause.getMessage();
            String stackTraceString = Log.getStackTraceString(cause);
            C24750yX.A0C(stackTraceString);
            c52834PuD.A05.A00(AbstractC10760Rg.A0x("non-recoverable error ", message, ", stacktrace: ", stackTraceString));
            if (C18N.A1X(C1CO.A08(), 36313587711352226L)) {
                c52834PuD.A03.BtU();
            }
        }
        abstractC52316PkX.getMessage();
        cause.getMessage();
    }
}
