package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;

/* loaded from: classes7.dex */
public final class HED implements Runnable {
    public static final String __redex_internal_original_name = "MeSettingsQpInterstitialHelper$refreshQp$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C33909Fxy A02;

    public HED(Context context, FbUserSession fbUserSession, C33909Fxy c33909Fxy) {
        this.A02 = c33909Fxy;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterstitialTrigger interstitialTrigger = new InterstitialTrigger(901, (String) null);
        C121635o5 c121635o5 = (C121635o5) C272118f.A01(131670);
        if (this.A02.A00) {
            C121635o5.A01(this.A00, this.A01, c121635o5, interstitialTrigger, InterfaceC58382jU.class, null);
        }
    }
}
