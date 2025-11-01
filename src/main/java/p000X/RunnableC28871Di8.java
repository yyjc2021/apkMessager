package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;

/* renamed from: X.Di8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28871Di8 implements Runnable {
    public static final String __redex_internal_original_name = "StaxAICharactersThreadViewQPTriggerHandler$maybeShowInterstitial$1";
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ InterstitialTrigger A01;
    public final /* synthetic */ InterstitialTriggerContext A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ Da4 A04;

    public RunnableC28871Di8(C0X0 c0x0, InterstitialTrigger interstitialTrigger, InterstitialTriggerContext interstitialTriggerContext, C273418w c273418w, Da4 da4) {
        this.A04 = da4;
        this.A00 = c0x0;
        this.A01 = interstitialTrigger;
        this.A02 = interstitialTriggerContext;
        this.A03 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C119645kW c119645kW = (C119645kW) C273418w.A0D(this.A03);
        Da4 da4 = this.A04;
        FbUserSession fbUserSession = da4.A01;
        c119645kW.A02(da4.A00, this.A00, fbUserSession, DJ5.A00, new InterstitialTrigger(this.A01, this.A02));
    }
}
