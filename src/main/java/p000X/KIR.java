package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;
import com.facebook.zero.protocol.results.FetchZeroInterstitialContentResult;

/* loaded from: classes8.dex */
public final class KIR implements InterfaceC44476KxI {
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ ZeroOptinInterstitialActivity A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public KIR(Bundle bundle, ZeroOptinInterstitialActivity zeroOptinInterstitialActivity, String str, String str2) {
        this.A01 = zeroOptinInterstitialActivity;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = bundle;
    }

    @Override // p000X.InterfaceC44476KxI
    public void C5V() {
        ZeroOptinInterstitialActivity zeroOptinInterstitialActivity = this.A01;
        CallerContext callerContext = ZeroOptinInterstitialActivity.A0f;
        ((J7R) zeroOptinInterstitialActivity.A0D.get()).A03.remove(this);
        zeroOptinInterstitialActivity.finish();
    }

    @Override // p000X.InterfaceC44476KxI
    public void C5W(FetchZeroInterstitialContentResult fetchZeroInterstitialContentResult) {
        ZeroOptinInterstitialActivity zeroOptinInterstitialActivity = this.A01;
        CallerContext callerContext = ZeroOptinInterstitialActivity.A0f;
        ((J7R) zeroOptinInterstitialActivity.A0D.get()).A03.remove(this);
        String str = this.A02;
        if (AbstractC29281Ij.A0A(str)) {
            ZeroOptinInterstitialActivity.A1A(this.A00, zeroOptinInterstitialActivity, this.A03);
        } else {
            C1O2 c1o2ValueOf = C1O2.valueOf(str);
            KIH kih = new KIH(this, 2);
            C0M4 c0m4 = zeroOptinInterstitialActivity.A0d;
            ((C41771sF) c0m4.get()).A0M(kih);
            ((C41771sF) c0m4.get()).A0O(c1o2ValueOf, "optin");
        }
        C4JC c4jc = (C4JC) C18O.A0N().A0D.getValue();
        C48c c48cA0V = C18P.A0V(zeroOptinInterstitialActivity.A0A);
        c48cA0V.CkF(C18N.A0S(c4jc, "title_key"), fetchZeroInterstitialContentResult.mTitle);
        c48cA0V.CkF(C18N.A0S(c4jc, "subtitle_key"), fetchZeroInterstitialContentResult.mSubTitle);
        c48cA0V.CkF(C18N.A0S(c4jc, "description_text_key"), fetchZeroInterstitialContentResult.mDescriptionText);
        c48cA0V.CkF(C18N.A0S(c4jc, "image_url_key"), fetchZeroInterstitialContentResult.mImageUrl.toString());
        c48cA0V.putBoolean(C18N.A0S(c4jc, "should_use_default_image_key"), fetchZeroInterstitialContentResult.mShouldUseDefaultImage);
        c48cA0V.CkF(C18N.A0S(c4jc, "facepile_text_key"), fetchZeroInterstitialContentResult.mFacepileText);
        c48cA0V.CkF(C18N.A0S(c4jc, "terms_and_conditions_text_key"), fetchZeroInterstitialContentResult.mDetailText);
        c48cA0V.CkF(C18N.A0S(c4jc, "clickable_link_text_key"), fetchZeroInterstitialContentResult.mClickableLinkText);
        c48cA0V.CkF(C18N.A0S(c4jc, "clickable_link_url_key"), fetchZeroInterstitialContentResult.mClickableLinkUrl.toString());
        c48cA0V.CkF(C18N.A0S(c4jc, "primary_button_text_key"), fetchZeroInterstitialContentResult.mPrimaryButtonText);
        c48cA0V.CkF(C18N.A0S(c4jc, "primary_button_intent_key"), fetchZeroInterstitialContentResult.mPrimaryButtonIntentUrl);
        c48cA0V.CkF(C18N.A0S(c4jc, "primary_button_step_key"), fetchZeroInterstitialContentResult.mPrimaryButtonStep);
        c48cA0V.CkF(C18N.A0S(c4jc, "primary_button_action_key"), fetchZeroInterstitialContentResult.mPrimaryButtonAction);
        c48cA0V.CkF(C18N.A0S(c4jc, "secondary_button_text_key"), fetchZeroInterstitialContentResult.mSecondaryButtonText);
        c48cA0V.CkF(C18N.A0S(c4jc, "secondary_button_intent_key"), fetchZeroInterstitialContentResult.mSecondaryButtonIntentUrl);
        c48cA0V.CkF(C18N.A0S(c4jc, "secondary_button_step_key"), fetchZeroInterstitialContentResult.mSecondaryButtonStep);
        c48cA0V.CkF(C18N.A0S(c4jc, "secondary_button_action_key"), fetchZeroInterstitialContentResult.mSecondaryButtonAction);
        c48cA0V.putBoolean(C18N.A0S(c4jc, "secondary_button_override_back_only_key"), fetchZeroInterstitialContentResult.mSecondaryButtonOverrideBackOnly);
        c48cA0V.CkF(C18N.A0S(c4jc, "campaign_token_to_refresh_type_key"), fetchZeroInterstitialContentResult.mCampaignTokenToRefreshType);
        c48cA0V.CkF(C18N.A0S(c4jc, "facepile_profile_picture_urls_key"), AbstractC42371tb.A01(fetchZeroInterstitialContentResult.mProfilePictureUrls));
        c48cA0V.commit();
        ZeroOptinInterstitialActivity.A1D(zeroOptinInterstitialActivity, C39299Ild.A00(zeroOptinInterstitialActivity, C18N.A0Q(zeroOptinInterstitialActivity.A0A)));
        ZeroOptinInterstitialActivity.A1C(zeroOptinInterstitialActivity);
    }
}
