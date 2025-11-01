package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import java.lang.ref.WeakReference;

/* renamed from: X.5o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC121645o6 implements Runnable {
    public static final String __redex_internal_original_name = "M4MainActivityDelegate$MaybeStartInterstitialAsyncRunnable";
    public FbUserSession A00;
    public C121635o5 A01;
    public WeakReference A02;

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference = this.A02;
        if (weakReference.get() != null) {
            this.A01.A02(this.A00, new InterfaceC21941Ad0() { // from class: X.5qn
                @Override // p000X.InterfaceC21941Ad0
                public final boolean D8j() {
                    return this.A00.A02.get() != null;
                }
            }, new InterstitialTrigger(15, (String) null), weakReference);
        }
    }
}
