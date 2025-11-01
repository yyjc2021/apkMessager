package p000X;

import android.preference.Preference;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;

/* renamed from: X.MyU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48277MyU {
    public final /* synthetic */ PaymentsPreferenceActivity A00;

    public C48277MyU(PaymentsPreferenceActivity paymentsPreferenceActivity) {
        this.A00 = paymentsPreferenceActivity;
    }

    public void A00(Preference preference) {
        PaymentsPreferenceActivity paymentsPreferenceActivity = this.A00;
        C40371pX c40371pX = paymentsPreferenceActivity.A0K;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(ECE.A00(299));
        c40371pX.A00(AnonymousClass001.A0b(preference.getTitle(), sbA0k), C0RG.A0j);
        if (preference.getKey() == null || !preference.getKey().equals(M2S.__redex_internal_original_name)) {
            return;
        }
        paymentsPreferenceActivity.A08.get();
    }
}
