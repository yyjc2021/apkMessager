package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public final class AV3 implements Runnable {
    public static final String __redex_internal_original_name = "InterstitialStartHelper$maybeStartInterstitialAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC21941Ad0 A01;
    public final /* synthetic */ C121635o5 A02;
    public final /* synthetic */ InterstitialTrigger A03;
    public final /* synthetic */ WeakReference A04;

    public AV3(FbUserSession fbUserSession, InterfaceC21941Ad0 interfaceC21941Ad0, C121635o5 c121635o5, InterstitialTrigger interstitialTrigger, WeakReference weakReference) {
        this.A04 = weakReference;
        this.A01 = interfaceC21941Ad0;
        this.A02 = c121635o5;
        this.A00 = fbUserSession;
        this.A03 = interstitialTrigger;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = (Context) this.A04.get();
        if (context == null || !this.A01.D8j()) {
            return;
        }
        C121635o5.A01(context, this.A00, this.A02, this.A03, InterfaceC58382jU.class, null);
    }
}
