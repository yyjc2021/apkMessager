package com.facebook.zero.optin.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1286864n;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41912Jrb;
import p000X.AbstractC42371tb;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass066;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1BN;
import p000X.C37893Hzj;
import p000X.C39298Ilc;
import p000X.C5LL;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.ECG;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC90234Iy;
import p000X.JG3;
import p000X.K07;

/* loaded from: classes8.dex */
public class DialtoneOptinInterstitialActivityNew extends ZeroOptinInterstitialActivityBase implements CallerContextable {
    public static final CallerContext A0D = CallerContext.A08(DialtoneOptinInterstitialActivityNew.class, "dialtone_optin_interstitial");
    public View A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public DialogC37024HhJ A03;
    public C39298Ilc A04;
    public ImageView A05;
    public TextView A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public TextView A0B;
    public FacepileView A0C;

    public static void A1A(DialtoneOptinInterstitialActivityNew dialtoneOptinInterstitialActivityNew) {
        dialtoneOptinInterstitialActivityNew.A00.setVisibility(8);
        dialtoneOptinInterstitialActivityNew.A03.dismiss();
        dialtoneOptinInterstitialActivityNew.A01.setVisibility(0);
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A02 = AbstractC36438HSt.A0Z(this);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) ECG.A0t(super.A01);
        C1BN.A06((InterfaceC90234Iy) AbstractC76803hP.A0G(this));
        C39298Ilc c39298Ilc = new C39298Ilc(fbSharedPreferences);
        c39298Ilc.A00 = this;
        c39298Ilc.A08 = c39298Ilc.A03("image_url_key");
        c39298Ilc.A07 = c39298Ilc.A03("facepile_text_key");
        c39298Ilc.A09 = ((AbstractC41912Jrb) c39298Ilc).A00.Ac7(C18N.A0S(c39298Ilc.A02(), "should_show_confirmation_key"), true);
        c39298Ilc.A06 = c39298Ilc.A03("confirmation_title_key");
        c39298Ilc.A03 = c39298Ilc.A03("confirmation_description_key");
        c39298Ilc.A04 = c39298Ilc.A03("confirmation_primary_button_text_key");
        c39298Ilc.A05 = c39298Ilc.A03("confirmation_secondary_button_text_key");
        c39298Ilc.A02 = c39298Ilc.A03("confirmation_back_button_behavior_key");
        c39298Ilc.A01 = ImmutableList.m410of();
        try {
            c39298Ilc.A01 = AbstractC42371tb.A00(c39298Ilc.A03("facepile_profile_picture_urls_key"));
        } catch (IOException e) {
            C18960nH.A06(C39298Ilc.class, "Failed to read zero optin facepile URLs from shared prefs", e);
        }
        this.A04 = c39298Ilc;
        if (AbstractC29281Ij.A0A(((AbstractC41912Jrb) c39298Ilc).A02)) {
            C18960nH.A0N("DialtoneOptinInterstitialActivityNew", "Tried to show %s, but didn't find a campaign ID", "DialtoneOptinInterstitialActivityNew");
            finish();
            return;
        }
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        setContentView(C01932._name_removed__res_0x7f1e01a5);
        this.A00 = A2e(R.id._name_removed__res_0x7f0b06b9);
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b06be);
        this.A0B = textViewA0m;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m, this.A04.A0D);
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b06b5);
        this.A06 = textViewA0m2;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m2, ((AbstractC41912Jrb) this.A04).A06);
        this.A0C = (FacepileView) A2e(R.id._name_removed__res_0x7f0b06b7);
        boolean zIsEmpty = this.A04.A01.isEmpty();
        FacepileView facepileView = this.A0C;
        if (zIsEmpty) {
            facepileView.setVisibility(8);
        } else {
            facepileView.A06(this.A04.A01);
        }
        TextView textViewA0m3 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b06b6);
        this.A07 = textViewA0m3;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m3, this.A04.A07);
        TextView textViewA0m4 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b06bd);
        this.A0A = textViewA0m4;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m4, this.A04.A0C);
        if (this.A0A.getVisibility() == 0 && !AbstractC29281Ij.A0A(((AbstractC41912Jrb) this.A04).A05)) {
            K07.A01(this.A0A, this, 80);
        }
        this.A05 = (ImageView) A2e(R.id._name_removed__res_0x7f0b06b8);
        if (AbstractC29281Ij.A0A(this.A04.A08)) {
            this.A05.setVisibility(8);
        } else {
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(this.A04.A08, null);
            AbstractC1286864n.A05(this.A05, AbstractC22352AkD.A0G(AbstractC165627oS.A0Q()), interfaceC162197iLA02, A0D);
        }
        TextView textViewA0m5 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b06ba);
        this.A08 = textViewA0m5;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m5, ((AbstractC41912Jrb) this.A04).A09);
        K07.A01(this.A08, this, 81);
        TextView textViewA0m6 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b06bc);
        this.A09 = textViewA0m6;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m6, this.A04.A0B);
        K07.A01(this.A09, this, 82);
        this.A01 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b06bb);
        C37893Hzj c37893Hzj = new C37893Hzj(this);
        C39298Ilc c39298Ilc2 = this.A04;
        c37893Hzj.A0B(c39298Ilc2.A06);
        c37893Hzj.A0A(c39298Ilc2.A03);
        c37893Hzj.A08(DialogInterfaceOnClickListenerC42096JvP.A00(this, 43), c39298Ilc2.A04);
        c37893Hzj.A07(null, this.A04.A05);
        this.A03 = c37893Hzj.A00();
        A3M();
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (!this.A03.isShowing()) {
            super.onBackPressed();
            return;
        }
        A3L();
        String str = this.A04.A02;
        if (AbstractC29281Ij.A0A(str)) {
            C18N.A0I(super.A03).DBI("DialtoneOptinInterstitialActivityNew", AbstractC10760Rg.A0x("Encountered ", str == null ? StrictModeDI.empty : LigerHttpResponseHandler.DEFAULT_REASON, " back_button_behavior string in ", "DialtoneOptinInterstitialActivityNew"));
            super.A3K();
            return;
        }
        Integer numA00 = JG3.A00(str);
        if (numA00 == null) {
            super.A3K();
            return;
        }
        int iIntValue = numA00.intValue();
        if (iIntValue == 0) {
            finish();
            return;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                A1A(this);
                FbUserSession fbUserSession = this.A02;
                AnonymousClass066.A00(fbUserSession);
                A3N(fbUserSession);
                return;
            }
            if (iIntValue == 3) {
                this.A03.dismiss();
            } else if (iIntValue != 4) {
                C18960nH.A0G("DialtoneOptinInterstitialActivityNew", "Encountered a totally unexpected ZeroOptinInterstitialActivityBase.BackButtonBehavior");
            } else {
                super.A3K();
            }
        }
    }
}
