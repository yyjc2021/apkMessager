package com.facebook.securedaction;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import com.facebook.securedaction.challenges.SecuredActionChallengeData;
import java.io.IOException;
import p000X.AbstractC08940Hq;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C1C7;
import p000X.C37991kY;
import p000X.DHT;
import p000X.InterfaceC33671cR;

/* loaded from: classes9.dex */
public class SecuredActionChallengeActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public C37991kY A00;
    public SecuredActionChallengeData A01;
    public DHT A02;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        isFinishing();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        Intent intent = getIntent();
        if (intent.hasExtra("intent_extra_fragment_factory") && intent.hasExtra("intent_extra_challenge_data")) {
            intent.getParcelableExtra("intent_extra_fragment_factory");
            try {
                this.A01 = (SecuredActionChallengeData) this.A00.A0S(intent.getStringExtra("intent_extra_challenge_data"), SecuredActionChallengeData.class);
            } catch (IOException unused) {
                finish();
            }
            setContentView(C01932._name_removed__res_0x7f1e010a);
            throw AnonymousClass001.A0R("createFragmentForChallengeType");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
        this.A00 = (C37991kY) AbstractC272018e.A05(98420);
        this.A02 = (DHT) C1C7.A04(fbUserSessionA0Z, 82474);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        IBinder windowToken;
        AbstractC08940Hq.A01(this);
        Object systemService = getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (windowToken = currentFocus.getWindowToken()) != null) {
            AnonymousClass066.A00(systemService);
            ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
        }
        super.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
    }
}
