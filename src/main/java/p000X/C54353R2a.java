package p000X;

import android.util.Log;

/* renamed from: X.R2a */
/* loaded from: classes10.dex */
public final class C54353R2a implements InterfaceC55628Rlq {
    public final /* synthetic */ R4I A00;

    public C54353R2a(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // p000X.InterfaceC55628Rlq
    public final void CE1(AbstractC52316PkX abstractC52316PkX) {
        Throwable cause;
        R4I r4i = this.A00;
        if (r4i.A0Q || (cause = abstractC52316PkX.getCause()) == null) {
            return;
        }
        if ((cause instanceof Error) || (cause instanceof RuntimeException)) {
            r4i.A0Q = true;
            String message = cause.getMessage();
            String stackTraceString = Log.getStackTraceString(cause);
            C24750yX.A0C(stackTraceString);
            R4I.A08(r4i, AbstractC10760Rg.A0x("non-recoverable error ", message, ", stacktrace: ", stackTraceString));
            if (C18N.A1X(C1CO.A08(), 36313587711352226L)) {
                r4i.A0B.BtU();
            }
        }
        abstractC52316PkX.getMessage();
        cause.getMessage();
    }
}
