package p000X;

import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MWZ {
    public C47811Moe A00;

    public void A00(boolean z) {
        PaymentsPreferenceActivity paymentsPreferenceActivity = this.A00.A00;
        for (InterfaceC50557OYl interfaceC50557OYl : paymentsPreferenceActivity.A0F) {
            C46956MYa c46956MYa = new C46956MYa();
            c46956MYa.A00 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC50557OYl.CJY(c46956MYa);
        }
        PaymentsPreferenceActivity.A06(paymentsPreferenceActivity, true);
    }
}
