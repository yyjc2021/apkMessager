package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.1Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class RunnableC31511Ub implements Runnable {
    public static final String __redex_internal_original_name = "FbBlockForColdStartAnalyticsLock$$ExternalSyntheticLambda0";
    public final /* synthetic */ CountDownLatch A00;

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.countDown();
    }
}
