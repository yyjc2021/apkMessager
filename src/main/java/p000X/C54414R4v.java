package p000X;

import com.facebook.zero.upsell.activity.ZeroUpsellBuyConfirmInterstitialActivity;

/* renamed from: X.R4v */
/* loaded from: classes10.dex */
public final class C54414R4v implements L0J {
    public static final String __redex_internal_original_name = "ZeroUpsellBuyConfirmInterstitialActivity$1";
    public final /* synthetic */ ZeroUpsellBuyConfirmInterstitialActivity A00;

    public C54414R4v(ZeroUpsellBuyConfirmInterstitialActivity zeroUpsellBuyConfirmInterstitialActivity) {
        this.A00 = zeroUpsellBuyConfirmInterstitialActivity;
    }

    @Override // p000X.L0J
    public void Bt5() {
        ZeroUpsellBuyConfirmInterstitialActivity zeroUpsellBuyConfirmInterstitialActivity = this.A00;
        zeroUpsellBuyConfirmInterstitialActivity.setResult(0);
        zeroUpsellBuyConfirmInterstitialActivity.finish();
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        ZeroUpsellBuyConfirmInterstitialActivity zeroUpsellBuyConfirmInterstitialActivity = this.A00;
        zeroUpsellBuyConfirmInterstitialActivity.setResult(-1);
        zeroUpsellBuyConfirmInterstitialActivity.finish();
    }
}
