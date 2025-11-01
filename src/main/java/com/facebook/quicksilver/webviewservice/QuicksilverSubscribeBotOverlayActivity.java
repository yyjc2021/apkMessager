package com.facebook.quicksilver.webviewservice;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC47356Mgl;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48177MvN;
import p000X.C48412N3v;
import p000X.EnumC46668MKu;
import p000X.InterfaceC83863v3;
import p000X.JWG;
import p000X.NFN;

/* loaded from: classes9.dex */
public final class QuicksilverSubscribeBotOverlayActivity extends FbFragmentActivity implements InterfaceC83863v3 {
    public final C273418w A00 = C273518x.A00(132789);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ((C48412N3v) C273418w.A0D(this.A00)).A09 = AbstractC44811L6q.A0p();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Window window;
        View decorView;
        super.A31(bundle);
        C0M4 c0m4 = this.A00.A00;
        ((C48412N3v) c0m4.get()).A09 = AbstractC93734aB.A1C(this);
        if (getWindow() != null && (window = getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(5894);
        }
        setContentView(C01932._name_removed__res_0x7f1e06a3);
        QuicksilverWebviewService quicksilverWebviewServiceA00 = ((C48412N3v) c0m4.get()).A00();
        if (quicksilverWebviewServiceA00 != null) {
            C48177MvN c48177MvN = quicksilverWebviewServiceA00.A0H;
            if (c48177MvN == null) {
                QuicksilverWebviewService.A00(quicksilverWebviewServiceA00).A03();
                return;
            }
            c48177MvN.A00 = this;
            NFN nfn = quicksilverWebviewServiceA00.A0C;
            if (nfn != null) {
                ((JWG) nfn.A01.get()).A00(c48177MvN);
                AbstractC44810L6p.A0Q(nfn.A02).A0A(EnumC46668MKu.A03);
            }
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return AbstractC47356Mgl.A00(C0RG.A00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        Window window;
        View decorView;
        super.onWindowFocusChanged(z);
        if (!z || getWindow() == null || (window = getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(5894);
    }
}
