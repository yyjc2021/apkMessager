package p000X;

import androidx.lifecycle.ProcessLifecycleOwner;

/* renamed from: X.Del, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28662Del implements Runnable {
    public static final String __redex_internal_original_name = "RtcNotificationController$stopServiceAndHideNotification$2";
    public final /* synthetic */ C185578o2 A00;

    public RunnableC28662Del(C185578o2 c185578o2) {
        this.A00 = c185578o2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner.newInstance.getLifecycle().removeObserver(this.A00.A0A);
    }
}
