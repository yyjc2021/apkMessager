package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class ODJ implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionOverlayController$removeMetric$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48705NLs A01;
    public final /* synthetic */ String A02;

    public ODJ(FbUserSession fbUserSession, C48705NLs c48705NLs, String str) {
        this.A01 = c48705NLs;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48705NLs c48705NLs = this.A01;
        C48705NLs.A00(c48705NLs);
        WeakReference weakReference = c48705NLs.A00;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        c48705NLs.A01(this.A00, this.A02);
    }
}
