package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class OBO implements Runnable {
    public static final String __redex_internal_original_name = "BubblesStateManager$getExpandedTimeoutRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C5RF A01;

    public OBO(FbUserSession fbUserSession, C5RF c5rf) {
        this.A01 = c5rf;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        C5RF c5rf = this.A01;
        c5rf.A02 = null;
        MSL msl = c5rf.A01;
        if (msl != null) {
            FbUserSession fbUserSession = this.A00;
            WeakReference weakReference = msl.A02;
            if (weakReference != null && (activity = (Activity) weakReference.get()) != null && (activity instanceof InterfaceC50415ORq)) {
                activity.finish();
            }
            C5RF.A03(fbUserSession, msl, c5rf);
        }
        c5rf.A01 = null;
    }
}
