package com.facebook.zero.optin.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41912Jrb;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1O2;
import p000X.C271818c;
import p000X.C39299Ild;
import p000X.C39300Ile;
import p000X.C41697Jlz;
import p000X.C62112rg;
import p000X.DialogC37024HhJ;
import p000X.ECG;
import p000X.InterfaceC12540aG;
import p000X.JG3;
import p000X.KIO;

/* loaded from: classes8.dex */
public abstract class ZeroOptinInterstitialActivityBase extends FbFragmentActivity {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public final C0M4 A05 = C271818c.A00(115180);
    public final C0M4 A03 = AbstractC93744aC.A0G();
    public final C0M4 A04 = C271818c.A00(101306);

    private void A1A(Bundle bundle, FbUserSession fbUserSession, String str, String str2, String str3, String str4) {
        ((C41697Jlz) this.A05.get()).A01(fbUserSession, new KIO(bundle, this, str3, str2), (AbstractC29281Ij.A0B(str3, "dialtone://switch_to_dialtone") || AbstractC29281Ij.A0B(str3, "fb-messenger://dialtone/switch_to_dialtone")) ? C1O2.DIALTONE : AbstractC29281Ij.A0B(str3, C18M.A00(86)) ? C1O2.NORMAL : null, str, str2, str4, 0);
    }

    public static void A1B(TextView textView, String str) {
        int i;
        if (AbstractC29281Ij.A0A(str)) {
            i = 8;
        } else {
            if (str == null) {
                str = "";
            }
            Spanned spannedFromHtml = Html.fromHtml(str);
            textView.setText(spannedFromHtml);
            textView.setContentDescription(spannedFromHtml);
            i = 0;
        }
        textView.setVisibility(i);
    }

    private CallerContext A3F() {
        return this instanceof ZeroFlexOptinReconsiderActivity ? ZeroFlexOptinReconsiderActivity.A05 : this instanceof ZeroFlexOptinInterstitialRedesignActivity ? ZeroFlexOptinInterstitialRedesignActivity.A04 : this instanceof LightswitchOptinInterstitialActivityNew ? LightswitchOptinInterstitialActivityNew.A0A : DialtoneOptinInterstitialActivityNew.A0D;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = AbstractC93744aC.A0F();
        this.A00 = C271818c.A00(16424);
        this.A02 = AbstractC36436HSr.A0Y();
    }

    public AbstractC41912Jrb A3G() {
        if (this instanceof ZeroFlexOptinReconsiderActivity) {
            ZeroFlexOptinReconsiderActivity zeroFlexOptinReconsiderActivity = (ZeroFlexOptinReconsiderActivity) this;
            return C39299Ild.A00(zeroFlexOptinReconsiderActivity, (FbSharedPreferences) ECG.A0t(zeroFlexOptinReconsiderActivity.A00));
        }
        if (!(this instanceof ZeroFlexOptinInterstitialRedesignActivity)) {
            return this instanceof LightswitchOptinInterstitialActivityNew ? ((LightswitchOptinInterstitialActivityNew) this).A04 : ((DialtoneOptinInterstitialActivityNew) this).A04;
        }
        ZeroFlexOptinInterstitialRedesignActivity zeroFlexOptinInterstitialRedesignActivity = (ZeroFlexOptinInterstitialRedesignActivity) this;
        return C39299Ild.A00(zeroFlexOptinInterstitialRedesignActivity, (FbSharedPreferences) ECG.A0t(zeroFlexOptinInterstitialRedesignActivity.A00));
    }

    public String A3H() {
        Intent intent = getIntent();
        if (intent == null || intent.getStringExtra("location") == null) {
            return null;
        }
        return intent.getStringExtra("location");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A3I() {
        FbUserSession fbUserSession;
        DialtoneOptinInterstitialActivityNew dialtoneOptinInterstitialActivityNew;
        if (this instanceof ZeroFlexOptinReconsiderActivity) {
            ((ZeroFlexOptinReconsiderActivity) this).CMO();
            return;
        }
        if (this instanceof ZeroFlexOptinInterstitialRedesignActivity) {
            ((ZeroFlexOptinInterstitialRedesignActivity) this).CMO();
            return;
        }
        if (this instanceof LightswitchOptinInterstitialActivityNew) {
            LightswitchOptinInterstitialActivityNew lightswitchOptinInterstitialActivityNew = (LightswitchOptinInterstitialActivityNew) this;
            LightswitchOptinInterstitialActivityNew.A1A(lightswitchOptinInterstitialActivityNew);
            fbUserSession = lightswitchOptinInterstitialActivityNew.A02;
            dialtoneOptinInterstitialActivityNew = lightswitchOptinInterstitialActivityNew;
        } else {
            DialtoneOptinInterstitialActivityNew dialtoneOptinInterstitialActivityNew2 = (DialtoneOptinInterstitialActivityNew) this;
            DialtoneOptinInterstitialActivityNew.A1A(dialtoneOptinInterstitialActivityNew2);
            fbUserSession = dialtoneOptinInterstitialActivityNew2.A02;
            dialtoneOptinInterstitialActivityNew = dialtoneOptinInterstitialActivityNew2;
        }
        AnonymousClass066.A00(fbUserSession);
        dialtoneOptinInterstitialActivityNew.A3O(fbUserSession, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A3J() {
        FbUserSession fbUserSession;
        DialogC37024HhJ dialogC37024HhJ;
        DialtoneOptinInterstitialActivityNew dialtoneOptinInterstitialActivityNew;
        if (this instanceof ZeroFlexOptinReconsiderActivity) {
            ZeroFlexOptinReconsiderActivity.A1A((ZeroFlexOptinReconsiderActivity) this);
            return;
        }
        if (this instanceof ZeroFlexOptinInterstitialRedesignActivity) {
            ZeroFlexOptinInterstitialRedesignActivity.A1A((ZeroFlexOptinInterstitialRedesignActivity) this);
            return;
        }
        if (this instanceof LightswitchOptinInterstitialActivityNew) {
            LightswitchOptinInterstitialActivityNew lightswitchOptinInterstitialActivityNew = (LightswitchOptinInterstitialActivityNew) this;
            if (lightswitchOptinInterstitialActivityNew.A04.A06) {
                dialogC37024HhJ = lightswitchOptinInterstitialActivityNew.A03;
                dialogC37024HhJ.show();
                return;
            }
            LightswitchOptinInterstitialActivityNew.A1A(lightswitchOptinInterstitialActivityNew);
            fbUserSession = lightswitchOptinInterstitialActivityNew.A02;
            dialtoneOptinInterstitialActivityNew = lightswitchOptinInterstitialActivityNew;
            AnonymousClass066.A00(fbUserSession);
            dialtoneOptinInterstitialActivityNew.A3N(fbUserSession);
        }
        DialtoneOptinInterstitialActivityNew dialtoneOptinInterstitialActivityNew2 = (DialtoneOptinInterstitialActivityNew) this;
        if (dialtoneOptinInterstitialActivityNew2.A04.A09) {
            dialogC37024HhJ = dialtoneOptinInterstitialActivityNew2.A03;
            dialogC37024HhJ.show();
            return;
        }
        DialtoneOptinInterstitialActivityNew.A1A(dialtoneOptinInterstitialActivityNew2);
        fbUserSession = dialtoneOptinInterstitialActivityNew2.A02;
        dialtoneOptinInterstitialActivityNew = dialtoneOptinInterstitialActivityNew2;
        AnonymousClass066.A00(fbUserSession);
        dialtoneOptinInterstitialActivityNew.A3N(fbUserSession);
    }

    public void A3K() {
        super.onBackPressed();
    }

    public void A3L() {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) ECG.A0t(this.A02), "optin_interstitial_back_pressed");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("caller_context", A3F().toString());
            c62112rgA0A.Beo();
        }
    }

    public void A3M() {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) ECG.A0t(this.A02), "iorg_optin_interstitial_shown");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("caller_context", A3F().toString());
            c62112rgA0A.Beo();
        }
    }

    public void A3N(FbUserSession fbUserSession) {
        A3P(fbUserSession, A3G().A0A, null);
    }

    public void A3O(FbUserSession fbUserSession, String str) {
        A1A(AbstractC36440HSv.A0E(), fbUserSession, ((this instanceof ZeroFlexOptinReconsiderActivity) || (this instanceof ZeroFlexOptinInterstitialRedesignActivity) || (this instanceof LightswitchOptinInterstitialActivityNew)) ? "free_facebook" : "dialtone", "in", A3G().A08, str);
    }

    public void A3P(FbUserSession fbUserSession, String str, String str2) {
        A1A(AbstractC36440HSv.A0E(), fbUserSession, ((this instanceof ZeroFlexOptinReconsiderActivity) || (this instanceof ZeroFlexOptinInterstitialRedesignActivity) || (this instanceof LightswitchOptinInterstitialActivityNew)) ? "free_facebook" : "dialtone", "out", str, str2);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        A3L();
        AbstractC41912Jrb abstractC41912JrbA3G = A3G();
        String str = abstractC41912JrbA3G instanceof C39300Ile ? ((C39300Ile) abstractC41912JrbA3G).A01 : abstractC41912JrbA3G.A01;
        if (AbstractC29281Ij.A0A(str)) {
            C18N.A0I(this.A03).DBI("ZeroOptinInterstitialActivityBase", AbstractC10760Rg.A0x("Encountered ", str == null ? StrictModeDI.empty : LigerHttpResponseHandler.DEFAULT_REASON, " back_button_behavior string in ", A3F().A0G()));
            super.onBackPressed();
        }
        Integer numA00 = JG3.A00(str);
        if (numA00 == null) {
            super.onBackPressed();
            return;
        }
        if (numA00 == C0RG.A00) {
            finish();
            return;
        }
        if (numA00 != C0RG.A01) {
            if (numA00 == C0RG.A0C) {
                A3I();
                return;
            }
            if (numA00 == C0RG.A0N) {
                A3J();
            } else if (numA00 == C0RG.A0Y) {
                super.onBackPressed();
            } else {
                C18960nH.A0G("ZeroOptinInterstitialActivityBase", "Encountered a totally unexpected ZeroOptinInterstitialActivityBase.BackButtonBehavior");
            }
        }
    }
}
