package com.facebook.zero.optin.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41912Jrb;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass066;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1BN;
import p000X.C37893Hzj;
import p000X.C39297Ilb;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.ECG;
import p000X.InterfaceC90234Iy;
import p000X.JG3;
import p000X.K07;

/* loaded from: classes8.dex */
public class LightswitchOptinInterstitialActivityNew extends ZeroOptinInterstitialActivityBase implements CallerContextable {
    public static final CallerContext A0A = CallerContext.A08(LightswitchOptinInterstitialActivityNew.class, "lightswitch_optin_interstitial");
    public View A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public DialogC37024HhJ A03;
    public C39297Ilb A04;
    public TextView A05;
    public TextView A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;

    public static void A1A(LightswitchOptinInterstitialActivityNew lightswitchOptinInterstitialActivityNew) {
        lightswitchOptinInterstitialActivityNew.A00.setVisibility(8);
        lightswitchOptinInterstitialActivityNew.A03.dismiss();
        lightswitchOptinInterstitialActivityNew.A01.setVisibility(0);
    }

    @Override // com.facebook.zero.optin.activity.ZeroOptinInterstitialActivityBase, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A02 = AbstractC36438HSt.A0Z(this);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) ECG.A0t(super.A01);
        C1BN.A06((InterfaceC90234Iy) AbstractC76803hP.A0G(this));
        C39297Ilb c39297Ilb = new C39297Ilb(fbSharedPreferences);
        c39297Ilb.A00 = this;
        c39297Ilb.A03("image_url_key");
        c39297Ilb.A06 = ((AbstractC41912Jrb) c39297Ilb).A00.Ac7(C18N.A0S(c39297Ilb.A02(), "should_show_confirmation_key"), true);
        c39297Ilb.A05 = c39297Ilb.A03("confirmation_title_key");
        c39297Ilb.A02 = c39297Ilb.A03("confirmation_description_key");
        c39297Ilb.A03 = c39297Ilb.A03("confirmation_primary_button_text_key");
        c39297Ilb.A04 = c39297Ilb.A03("confirmation_secondary_button_text_key");
        c39297Ilb.A01 = c39297Ilb.A03("confirmation_back_button_behavior_key");
        this.A04 = c39297Ilb;
        if (AbstractC29281Ij.A0A(((AbstractC41912Jrb) c39297Ilb).A02)) {
            C18960nH.A0N("LightswitchOptinInterstitialActivityNew", "Tried to show %s, but didn't find a campaign ID", "LightswitchOptinInterstitialActivityNew");
            finish();
            return;
        }
        setTheme(C01942._name_removed__res_0x7f1f04b2);
        setContentView(C01932._name_removed__res_0x7f1e0388);
        this.A00 = A2e(R.id._name_removed__res_0x7f0b0c84);
        this.A01 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b0c86);
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0c89);
        this.A09 = textViewA0m;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m, this.A04.A0D);
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0c83);
        this.A05 = textViewA0m2;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m2, ((AbstractC41912Jrb) this.A04).A06);
        TextView textViewA0m3 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0c88);
        this.A08 = textViewA0m3;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m3, this.A04.A0C);
        if (this.A08.getVisibility() == 0) {
            K07.A01(this.A08, this, 85);
        }
        TextView textViewA0m4 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0c85);
        this.A06 = textViewA0m4;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m4, this.A04.A09);
        K07.A01(this.A06, this, 86);
        C37893Hzj c37893Hzj = new C37893Hzj(this);
        C39297Ilb c39297Ilb2 = this.A04;
        c37893Hzj.A0B(c39297Ilb2.A05);
        c37893Hzj.A0A(c39297Ilb2.A02);
        c37893Hzj.A08(DialogInterfaceOnClickListenerC42096JvP.A00(this, 44), c39297Ilb2.A03);
        c37893Hzj.A07(null, this.A04.A04);
        this.A03 = c37893Hzj.A00();
        TextView textViewA0m5 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0c87);
        this.A07 = textViewA0m5;
        ZeroOptinInterstitialActivityBase.A1B(textViewA0m5, this.A04.A0B);
        K07.A01(this.A07, this, 87);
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
        String str = this.A04.A01;
        if (AbstractC29281Ij.A0A(str)) {
            C18N.A0I(super.A03).DBI("LightswitchOptinInterstitialActivityNew", AbstractC10760Rg.A0x("Encountered ", str == null ? StrictModeDI.empty : LigerHttpResponseHandler.DEFAULT_REASON, " back_button_behavior string in ", "LightswitchOptinInterstitialActivityNew"));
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
                C18960nH.A0G("LightswitchOptinInterstitialActivityNew", "Encountered a totally unexpected ZeroOptinInterstitialActivityBase.BackButtonBehavior");
            } else {
                super.A3K();
            }
        }
    }
}
