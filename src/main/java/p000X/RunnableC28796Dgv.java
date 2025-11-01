package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

/* renamed from: X.Dgv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28796Dgv implements Runnable {
    public static final String __redex_internal_original_name = "CommunityTabIntentHandlerDelegate$scheduleThreadSummaryObserverTimeoutRemoval$1";
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ Observer A01;
    public final /* synthetic */ C27558CxX A02;

    public RunnableC28796Dgv(LiveData liveData, Observer observer, C27558CxX c27558CxX) {
        this.A00 = liveData;
        this.A01 = observer;
        this.A02 = c27558CxX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.removeObserver(this.A01);
        this.A02.A00(null);
    }
}
