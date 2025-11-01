package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingFragment;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C21n;
import p000X.C22832AsQ;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36453HTn;
import p000X.C462121l;
import p000X.DMU;
import p000X.EnumC25999CMt;

/* loaded from: classes6.dex */
public final class Web2MobileOnboardingActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C273418w A02 = AbstractC22354AkF.A0C();
    public final C273418w A01 = C273518x.A00(67915);
    public final C273418w A03 = C273518x.A00(82193);
    public final C0K4 A04 = C22832AsQ.A00(C0RG.A0C, this, 0);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01ce);
        this.A00 = AbstractC22360AkL.A0J(this, this.A02);
        ((C36453HTn) this.A04.getValue()).A01(this);
        if (bundle == null) {
            if (((C462121l) C273418w.A0D(this.A01)).A01() != C21n.A06) {
                finish();
                return;
            }
            C0M4 c0m4 = this.A03.A00;
            DMU dmuA0b = AbstractC22353AkE.A0b(c0m4);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            DMU.A01(fbUserSession, dmuA0b, EnumC25999CMt.A0h, null, null);
            AbstractC22353AkE.A0b(c0m4).AV3("WEB_TO_MOBILE_ONBOARDING_FLOW_INTRO_SCREEN_IMPRESSION");
            AbstractC22364AkP.A0s(new Web2MobileOnboardingFragment(), this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (BH4().A0T() <= 0) {
            AbstractC22357AkI.A0T(this.A03).A07("WEB_TO_MOBILE_ONBOARDING_FLOW_INTRO_SCREEN_TAP_BACK_BUTTON");
        }
        super.onBackPressed();
    }
}
