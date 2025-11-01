package p000X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.facebook.payments.auth.settings.PaymentPinSettingsActivity;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;

/* loaded from: classes9.dex */
public final class O11 implements OV0 {

    /* renamed from: $t */
    public final int f2973$t;
    public final Object A00;

    public O11(Object obj, int i) {
        this.f2973$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OV0
    public void onBackPressed() {
        Activity activityA1Q;
        switch (this.f2973$t) {
            case 0:
                ((LTX) this.A00).Bqr();
                return;
            case 1:
                PaymentPinSettingsActivity paymentPinSettingsActivity = (PaymentPinSettingsActivity) this.A00;
                paymentPinSettingsActivity.setResult(0);
                paymentPinSettingsActivity.finish();
                return;
            case 2:
                activityA1Q = ((C62082rd) this.A00).A1Q();
                if (activityA1Q != null) {
                    activityA1Q.setResult(0);
                    break;
                } else {
                    return;
                }
            case 3:
            case 7:
            default:
                AbstractC44812L6r.A07(((Fragment) this.A00).getContext()).onBackPressed();
                return;
            case 4:
                ((PaymentPhaseActivity) this.A00).onBackPressed();
                return;
            case 5:
                C47814Moh c47814Moh = ((C46908MVv) this.A00).A05;
                if (c47814Moh != null) {
                    c47814Moh.A00.onBackPressed();
                    return;
                }
                return;
            case 6:
                C47821Moo c47821Moo = ((C48632NDi) this.A00).A00;
                if (c47821Moo != null) {
                    c47821Moo.A00.onBackPressed();
                    return;
                }
                return;
            case 8:
                LTC ltc = (LTC) this.A00;
                LTC.A01(ltc, "payflows_cancel");
                ltc.A1Q().setResult(0);
                activityA1Q = ltc.A1Q();
                break;
        }
        activityA1Q.finish();
    }
}
