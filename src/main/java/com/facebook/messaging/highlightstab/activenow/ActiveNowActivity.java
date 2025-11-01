package com.facebook.messaging.highlightstab.activenow;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C36453HTn;
import p000X.EVe;

/* loaded from: classes7.dex */
public final class ActiveNowActivity extends FbFragmentActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A00 = fbUserSessionA0B;
        if (fbUserSessionA0B == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ((C36453HTn) C1C7.A05(fbUserSessionA0B, 115244)).A01(this);
        setContentView(C01932._name_removed__res_0x7f1e0045);
        if (bundle == null) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            EVe eVe = new EVe();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("should_show_title_bar", true);
            bundleA0G.putString("thread_nav_trigger", "ICON_ACTIVE_NOW");
            eVe.setArguments(bundleA0G);
            c0a7A0F.A0T(eVe, EVe.__redex_internal_original_name, R.id._name_removed__res_0x7f0b0085);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1006314323);
        super.onStart();
        C0DX.A07(-1487771520, iA00);
    }
}
