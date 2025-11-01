package p000X;

import android.os.CancellationSignal;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.logging.PaymentsFlowStep;

/* loaded from: classes9.dex */
public final class NRP implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ MWA A00;

    public NRP(MWA mwa) {
        this.A00 = mwa;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public void onCancel() throws Throwable {
        MWA mwa = this.A00;
        AuthenticationParams authenticationParams = mwa.A08;
        if (authenticationParams != null) {
            mwa.A07.A03(PaymentsFlowStep.A2a, authenticationParams.A03);
        }
        mwa.A09.onCancel();
        C48701NLn c48701NLn = mwa.A02;
        if (c48701NLn != null) {
            c48701NLn.A01();
        }
    }
}
