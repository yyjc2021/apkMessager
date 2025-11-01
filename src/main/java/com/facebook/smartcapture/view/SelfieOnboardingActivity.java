package com.facebook.smartcapture.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.flow.SelfieCaptureConfig;
import com.facebook.smartcapture.logging.SelfieCaptureStep;
import com.facebook.smartcapture.p109ui.consent.ResolvedConsentTextsProvider;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165627oS;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39019Ier;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53209Q7a;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C39021Iet;
import p000X.C40242J6f;
import p000X.C53398QFp;
import p000X.InterfaceC44340Kv1;
import p000X.O03;
import p000X.Pds;
import p000X.Q7W;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SelfieOnboardingActivity extends BaseSelfieCaptureActivity implements InterfaceC44340Kv1 {
    public C53398QFp A00;
    public AbstractC39019Ier A01;

    public static final void A03(SelfieOnboardingActivity selfieOnboardingActivity) {
        C53398QFp c53398QFp = selfieOnboardingActivity.A00;
        C24750yX.A0F(c53398QFp);
        c53398QFp.A00.edit().putBoolean("onboarding_has_seen", true).apply();
        selfieOnboardingActivity.A2h(AbstractC53209Q7a.A00(selfieOnboardingActivity, selfieOnboardingActivity.A2e(), SelfieCaptureStep.ONBOARDING), SelfieCaptureStep.CAPTURE);
    }

    @Override // p000X.InterfaceC44340Kv1
    public void CUP(C40242J6f c40242J6f) {
        SelfieCaptureConfig selfieCaptureConfigA2e = A2e();
        C24750yX.A0F(c40242J6f);
        C24750yX.A0G(c40242J6f, 2);
        Intent intent = new Intent(this, (Class<?>) SelfieDataInformationActivity.class);
        intent.putExtra("selfie_capture_config", selfieCaptureConfigA2e);
        ResolvedConsentTextsProvider resolvedConsentTextsProvider = new ResolvedConsentTextsProvider();
        resolvedConsentTextsProvider.A00 = c40242J6f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        intent.putExtra("texts_provider", resolvedConsentTextsProvider);
        startActivity(intent);
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            setResult(i2, intent);
            finish();
        }
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC39019Ier abstractC39019Ier = this.A01;
        if (abstractC39019Ier != null) {
            C39021Iet c39021Iet = (C39021Iet) abstractC39019Ier;
            ViewPager viewPager = c39021Iet.A04;
            C24750yX.A0F(viewPager);
            if (viewPager.getVisibility() == 0) {
                ViewPager viewPager2 = c39021Iet.A04;
                C24750yX.A0F(viewPager2);
                if (viewPager2.A0I() > 0) {
                    ViewPager viewPager3 = c39021Iet.A04;
                    C24750yX.A0F(viewPager3);
                    ViewPager viewPager4 = c39021Iet.A04;
                    C24750yX.A0F(viewPager4);
                    viewPager3.A0M(viewPager4.A0I() - 1);
                    return;
                }
            }
        }
        super.onBackPressed();
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        int iA00 = C0DX.A00(1998299601);
        if (AbstractC44815L6u.A1T(this)) {
            super.onCreate(bundle);
            setContentView(C01932._name_removed__res_0x7f1e0711);
            this.A00 = new C53398QFp(this);
            if (bundle == null) {
                if (this.A06 == null) {
                    A2j("SmartCaptureUi is null", null);
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("SmartCaptureUi must not be null");
                    C0DX.A07(797039746, iA00);
                    throw illegalStateExceptionA0P;
                }
                try {
                    String str = A2e().A0S;
                    C24750yX.A0C(str);
                    O03 o03 = super.A01;
                    boolean zA1V = o03 != null ? AbstractC165627oS.A1V(o03.A01(str, false) ? 1 : 0) : false;
                    AbstractC39019Ier abstractC39019Ier = (AbstractC39019Ier) C39021Iet.class.newInstance();
                    this.A01 = abstractC39019Ier;
                    C24750yX.A0F(abstractC39019Ier);
                    Pds pds = A2e().A08;
                    ResolvedConsentTextsProvider resolvedConsentTextsProvider = A2e().A0H;
                    String str2 = A2e().A0T;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putBoolean(AbstractC36434HSp.A00(361), zA1V);
                    bundleA0G.putSerializable(AbstractC36434HSp.A00(423), pds);
                    bundleA0G.putParcelable("texts_provider", resolvedConsentTextsProvider);
                    bundleA0G.putString("IgSessionManager.SESSION_TOKEN_KEY", str2);
                    abstractC39019Ier.setArguments(bundleA0G);
                    C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                    AbstractC39019Ier abstractC39019Ier2 = this.A01;
                    C24750yX.A0F(abstractC39019Ier2);
                    c0a7A0F.A0P(abstractC39019Ier2, R.id._name_removed__res_0x7f0b08f6);
                    c0a7A0F.A06();
                } catch (IllegalAccessException | InstantiationException e) {
                    A2j(e.getMessage(), e);
                }
            }
            SelfieCaptureConfig selfieCaptureConfigA2e = A2e();
            C53398QFp c53398QFp = this.A00;
            C24750yX.A0F(c53398QFp);
            if (Q7W.A00(selfieCaptureConfigA2e, c53398QFp)) {
                A2g();
                i = 2100728533;
            } else {
                A03(this);
                i = 1469084819;
            }
        } else {
            finish();
            i = -637762949;
        }
        C0DX.A07(i, iA00);
    }
}
