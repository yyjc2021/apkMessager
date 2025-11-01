package p000X;

import com.facebook.zero.activity.ZeroIntentInterstitialActivity;

/* loaded from: classes8.dex */
public final class K9N implements L0J {
    public static final String __redex_internal_original_name = "ZeroIntentInterstitialActivity$1";
    public final /* synthetic */ ZeroIntentInterstitialActivity A00;

    public K9N(ZeroIntentInterstitialActivity zeroIntentInterstitialActivity) {
        this.A00 = zeroIntentInterstitialActivity;
    }

    @Override // p000X.L0J
    public void Bt5() {
        ZeroIntentInterstitialActivity zeroIntentInterstitialActivity = this.A00;
        if (zeroIntentInterstitialActivity.A06) {
            zeroIntentInterstitialActivity.setResult(0);
        }
        zeroIntentInterstitialActivity.finish();
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        this.A00.A3F();
    }
}
