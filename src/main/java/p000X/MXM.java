package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.payments.auth.fingerprint.FingerprintNuxDialogFragment;
import com.facebook.payments.auth.model.NuxFollowUpAction;

/* loaded from: classes9.dex */
public final class MXM {
    public Context A00;
    public C0X0 A01;
    public C46866MTq A02;

    public void A00(NuxFollowUpAction nuxFollowUpAction) {
        C0X0 c0x0;
        if (nuxFollowUpAction.A02 && (c0x0 = this.A01) != null) {
            boolean z = nuxFollowUpAction.A00;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("is_pin_present", z);
            FingerprintNuxDialogFragment fingerprintNuxDialogFragment = new FingerprintNuxDialogFragment();
            fingerprintNuxDialogFragment.setArguments(bundleA0G);
            fingerprintNuxDialogFragment.A0x(c0x0, "nux_fingerprint_dialog");
            return;
        }
        if (nuxFollowUpAction.A03) {
            C46866MTq c46866MTq = this.A02;
            C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(c46866MTq.A00);
            c37893HzjA0T.A03(2132029416);
            c37893HzjA0T.A02(2132029414);
            DialogInterfaceOnClickListenerC48749NQv.A03(c37893HzjA0T, c46866MTq, 44, 2132029412);
            c37893HzjA0T.A04(DialogInterfaceOnClickListenerC48749NQv.A01(c46866MTq, 43), 2132021611);
            AbstractC44810L6p.A1E(c37893HzjA0T);
        }
    }
}
