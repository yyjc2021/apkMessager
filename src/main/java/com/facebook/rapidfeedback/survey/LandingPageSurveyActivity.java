package com.facebook.rapidfeedback.survey;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC55342df;
import p000X.C18960nH;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes9.dex */
public final class LandingPageSurveyActivity extends FbFragmentActivity {
    public final C273418w A01 = C273518x.A00(98608);
    public final C273418w A00 = C273518x.A00(98607);
    public final C273418w A04 = C273518x.A00(98611);
    public final C273418w A02 = C273518x.A00(98609);
    public final C273418w A03 = C273518x.A00(98610);
    public final C273418w A05 = C273518x.A00(98612);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C273418w c273418w;
        AbstractC55342df.A00(this, 7);
        if (getIntent().getBooleanExtra("no_transition_override", false)) {
            overridePendingTransition(0, 0);
        }
        String stringExtra = getIntent().getStringExtra("landing_page_survey_type");
        if (stringExtra == null) {
            C18960nH.A0G("LandingPageSurveyActivity", "The surveyType is null!");
            return;
        }
        switch (stringExtra.hashCode()) {
            case -678905080:
                if (stringExtra.equals("watch_player_survey")) {
                    c273418w = this.A05;
                    C273418w.A0G(c273418w);
                    break;
                }
                break;
            case -479849531:
                if (stringExtra.equals("user_pay_survey")) {
                    c273418w = this.A03;
                    C273418w.A0G(c273418w);
                    break;
                }
                break;
            case 5611422:
                if (stringExtra.equals("video_survey")) {
                    c273418w = this.A04;
                    C273418w.A0G(c273418w);
                    break;
                }
                break;
            case 775371510:
                if (stringExtra.equals("ad_survey")) {
                    c273418w = this.A01;
                    C273418w.A0G(c273418w);
                    break;
                }
                break;
            case 862048539:
                if (stringExtra.equals("feed_survey")) {
                    c273418w = this.A00;
                    C273418w.A0G(c273418w);
                    break;
                }
                break;
            case 1125641700:
                if (stringExtra.equals("surface_ad_survey")) {
                    c273418w = this.A02;
                    C273418w.A0G(c273418w);
                    break;
                }
                break;
        }
        C18960nH.A0G("LandingPageSurveyActivity", "Can't get architect!");
        finish();
    }
}
