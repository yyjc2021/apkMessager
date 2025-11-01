package p000X;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* renamed from: X.3bl */
/* loaded from: classes2.dex */
public final class RunnableC74773bl extends AbstractOwnableSynchronizer implements Runnable {
    public static final String __redex_internal_original_name = "InterruptibleTask$Blocker";
    public final AbstractRunnableC63302th task;

    public RunnableC74773bl(AbstractRunnableC63302th task) {
        this.task = task;
    }

    public static void A00(RunnableC74773bl runnableC74773bl, Thread thread) {
        super.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    public String toString() {
        return this.task.toString();
    }
}
