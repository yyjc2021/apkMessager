package com.facebook.zero.optin.activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.protocol.params.FetchZeroOptinContentRequestParams;
import com.facebook.zero.protocol.results.FetchZeroOptinContentRequestResult;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.C0CS;
import p000X.C0M4;
import p000X.C177588Vv;
import p000X.C18M;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C37893Hzj;
import p000X.C49Y;
import p000X.C57422hk;
import p000X.C5ER;
import p000X.C5H9;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.ECG;
import p000X.K07;
import p000X.KJX;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class NativeOptinInterstitialActivity extends FbFragmentActivity implements CallerContextable {
    public static final CallerContext A0I = CallerContext.A08(NativeOptinInterstitialActivity.class, "zero_optin_interstitial");
    public ImageView A00;
    public LinearLayout A01;
    public ProgressBar A02;
    public ScrollView A03;
    public C49Y A04;
    public C49Y A05;
    public FacepileView A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public FbButton A0A;
    public FbButton A0B;
    public FbTextView A0C;
    public FbTextView A0D;
    public FbTextView A0E;
    public FbTextView A0F;
    public FetchZeroOptinContentRequestResult A0G;
    public final C177588Vv A0H = (C177588Vv) C272118f.A01(66526);

    public static void A1A(NativeOptinInterstitialActivity nativeOptinInterstitialActivity) {
        if (nativeOptinInterstitialActivity.A0G != null) {
            C37893Hzj c37893Hzj = new C37893Hzj(new C5ER(nativeOptinInterstitialActivity), 1);
            FetchZeroOptinContentRequestResult fetchZeroOptinContentRequestResult = nativeOptinInterstitialActivity.A0G;
            c37893Hzj.A0B(fetchZeroOptinContentRequestResult.mOptinDeclineTitle);
            c37893Hzj.A0A(fetchZeroOptinContentRequestResult.mOptinDeclineConfirmText);
            c37893Hzj.A08(DialogInterfaceOnClickListenerC42096JvP.A00(nativeOptinInterstitialActivity, 46), fetchZeroOptinContentRequestResult.mOptinDeclineButtonConfirmText);
            c37893Hzj.A06(DialogInterfaceOnClickListenerC42096JvP.A00(nativeOptinInterstitialActivity, 45), nativeOptinInterstitialActivity.A0G.mOptinDeclineButtonCancelText);
            c37893Hzj.A01();
        }
    }

    public static void A1B(NativeOptinInterstitialActivity nativeOptinInterstitialActivity) {
        nativeOptinInterstitialActivity.A01.setVisibility(8);
        nativeOptinInterstitialActivity.A03.setVisibility(8);
        nativeOptinInterstitialActivity.A02.setVisibility(0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A09 = AbstractC22352AkD.A0J(this, 16826);
        this.A04 = (C49Y) C28231Dh.A01(this, 65622);
        this.A05 = (C49Y) C28231Dh.A01(this, 65619);
        this.A08 = C271818c.A00(16429);
        this.A07 = AbstractC22352AkD.A0J(this, 49262);
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        setContentView(C01932._name_removed__res_0x7f1e0523);
        this.A02 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b1003);
        this.A03 = (ScrollView) A2e(R.id._name_removed__res_0x7f0b1001);
        this.A0F = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b1008);
        this.A0E = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0ff9);
        this.A00 = (ImageView) A2e(R.id._name_removed__res_0x7f0b1000);
        this.A0D = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0ffd);
        this.A06 = (FacepileView) A2e(R.id._name_removed__res_0x7f0b0ffc);
        this.A0C = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0ffa);
        this.A01 = (LinearLayout) A2e(R.id._name_removed__res_0x7f0b0ff3);
        FbButton fbButton = (FbButton) A2e(R.id._name_removed__res_0x7f0b0ff4);
        this.A0A = fbButton;
        K07.A01(fbButton, this, 88);
        FbButton fbButton2 = (FbButton) A2e(R.id._name_removed__res_0x7f0b0ff6);
        this.A0B = fbButton2;
        K07.A01(fbButton2, this, 89);
        this.A0G = null;
        A1B(this);
        C5H9 c5h9 = (C5H9) ECG.A0t(this.A07);
        A2g();
        CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) ECG.A0t(this.A09)).A00();
        C0M4 c0m4 = this.A09;
        Preconditions.checkNotNull(c0m4);
        String strA0v = AbstractC36438HSt.A0v(c0m4);
        String strA07 = C0CS.A07(getResources());
        FetchZeroOptinContentRequestParams fetchZeroOptinContentRequestParams = new FetchZeroOptinContentRequestParams(carrierAndSimMccMncA00, strA0v);
        fetchZeroOptinContentRequestParams.A00 = strA07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5H9.A01(RequestPriority.INTERACTIVE, c5h9, fetchZeroOptinContentRequestParams, KJX.A01(this, 36), C18M.A00(430), true);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        A1A(this);
    }
}
