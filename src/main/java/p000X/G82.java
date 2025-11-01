package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.protocol.ApiErrorResult;

/* loaded from: classes7.dex */
public final class G82 {
    public final C273418w A00 = C18N.A0L();

    public final void A00(FbUserSession fbUserSession, Exception exc) {
        C24750yX.A0G(fbUserSession, 0);
        boolean z = exc instanceof C79183m8;
        Throwable th = exc;
        if (!z) {
            if (!(exc.getCause() instanceof C79183m8)) {
                return;
            }
            Throwable cause = exc.getCause();
            C24750yX.A0K(cause, "null cannot be cast to non-null type com.facebook.http.protocol.ApiException");
            th = cause;
        }
        ApiErrorResult apiErrorResultAnZ = ((C79183m8) th).AnZ();
        C24750yX.A0C(apiErrorResultAnZ);
        if (apiErrorResultAnZ.A00() == 190) {
            AbstractC22359AkK.A1Q(C273418w.A0A(this.A00), AbstractC33587Fs5.A00);
        }
    }
}
