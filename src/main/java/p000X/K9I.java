package p000X;

import android.content.ActivityNotFoundException;
import com.facebook.dialtone.activity.DialtoneIntentInterstitialActivity;

/* loaded from: classes8.dex */
public final class K9I implements L0J {
    public static final String __redex_internal_original_name = "DialtoneIntentInterstitialActivity$1";
    public final /* synthetic */ DialtoneIntentInterstitialActivity A00;

    public K9I(DialtoneIntentInterstitialActivity dialtoneIntentInterstitialActivity) {
        this.A00 = dialtoneIntentInterstitialActivity;
    }

    @Override // p000X.L0J
    public void Bt5() {
        this.A00.finish();
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        DialtoneIntentInterstitialActivity dialtoneIntentInterstitialActivity = this.A00;
        AbstractC93734aB.A0S(dialtoneIntentInterstitialActivity.A03).A0A(C0RG.A0u);
        try {
            if (dialtoneIntentInterstitialActivity.A02) {
                ((C10E) AbstractC36435HSq.A10(dialtoneIntentInterstitialActivity.A04).A05.get()).A0A(dialtoneIntentInterstitialActivity, dialtoneIntentInterstitialActivity.A01, dialtoneIntentInterstitialActivity.A00);
            } else {
                ((C10E) AbstractC36435HSq.A10(dialtoneIntentInterstitialActivity.A04).A05.get()).A0B(dialtoneIntentInterstitialActivity, dialtoneIntentInterstitialActivity.A01);
            }
        } catch (ActivityNotFoundException e) {
            C18960nH.A0K("DialtoneIntentInterstitialActivity", "Activity not found for intent: [%s]", e, dialtoneIntentInterstitialActivity.A01);
        }
        dialtoneIntentInterstitialActivity.finish();
    }
}
