package com.facebook.messaging.threadsettings2.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC34501e4;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C30446ENl;
import p000X.C34810Gfh;
import p000X.C35541Gu4;
import p000X.C41161r5;
import p000X.C5RF;
import p000X.ECH;
import p000X.EN4;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC877446q;

/* loaded from: classes7.dex */
public final class ThreadSettingsActivity extends FbFragmentActivity implements InterfaceC83863v3 {
    public C41161r5 A00;
    public final InterfaceC877446q A02 = new EN4(this, 7);
    public final C0K4 A01 = ECH.A19(this, 33);

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        AbstractC34501e4.A00(fragment, this.A02);
        if (fragment instanceof C30446ENl) {
            C30446ENl c30446ENl = (C30446ENl) fragment;
            c30446ENl.A03 = new C35541Gu4(this);
            C30446ENl.A01(c30446ENl);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        ((C5RF) C272118f.A01(69035)).A09(fbUserSessionA0B, this);
        AbstractC22357AkI.A17(this, fbUserSessionA0B);
        View viewAVz = this.A02.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        C41161r5 c41161r5A03 = C41161r5.A03((ViewGroup) viewAVz, BH4(), new C34810Gfh(this, 5), false);
        this.A00 = c41161r5A03;
        if (bundle == null) {
            int i = C30446ENl.A0E;
            ThreadSettingsParams threadSettingsParams = (ThreadSettingsParams) this.A01.getValue();
            C24750yX.A0G(threadSettingsParams, 0);
            C30446ENl c30446ENl = new C30446ENl();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("params", threadSettingsParams);
            c30446ENl.setArguments(bundleA0G);
            c41161r5A03.DA5(c30446ENl, "thread_settings_fragment");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        C0K4 c0k4 = this.A01;
        return ((ThreadSettingsParams) c0k4.getValue()).A01.A17() ? "community_messenger_thread_settings" : ((ThreadSettingsParams) c0k4.getValue()).A01.A1K() ? "community_settings" : "messenger_thread_settings";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A07();
    }
}
