package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.DfT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28706DfT implements Runnable {
    public static final String __redex_internal_original_name = "CommunityTabIntentHandlerDelegate$fetchCommunityFromServer$2";
    public final /* synthetic */ E7T A00;
    public final /* synthetic */ AtomicBoolean A01;

    public RunnableC28706DfT(E7T e7t, AtomicBoolean atomicBoolean) {
        this.A01 = atomicBoolean;
        this.A00 = e7t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A01.compareAndSet(false, true)) {
            this.A00.CQG(null);
        }
    }
}
