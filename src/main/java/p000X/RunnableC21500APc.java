package p000X;

import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener;

/* renamed from: X.APc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21500APc implements Runnable {
    public static final String __redex_internal_original_name = "ScheduledBreaksMailboxLifecycleListener$onMailboxBootstrapCompletion$1";
    public final /* synthetic */ ScheduledBreaksMailboxLifecycleListener A00;

    public RunnableC21500APc(ScheduledBreaksMailboxLifecycleListener scheduledBreaksMailboxLifecycleListener) {
        this.A00 = scheduledBreaksMailboxLifecycleListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScheduledBreaksMailboxLifecycleListener scheduledBreaksMailboxLifecycleListener = this.A00;
        ScheduledBreaksMailboxLifecycleListener.A00(scheduledBreaksMailboxLifecycleListener, true);
        ((C23K) C273418w.A0D(scheduledBreaksMailboxLifecycleListener.A02)).A00(scheduledBreaksMailboxLifecycleListener.A03);
    }
}
