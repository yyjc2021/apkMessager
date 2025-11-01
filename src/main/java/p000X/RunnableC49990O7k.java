package p000X;

import com.facebook.conditionalworker.ConditionalWorkerManager;

/* renamed from: X.O7k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49990O7k implements Runnable {
    public static final String __redex_internal_original_name = "ConditionalWorkerManager$1";
    public final /* synthetic */ ConditionalWorkerManager A00;

    public RunnableC49990O7k(ConditionalWorkerManager conditionalWorkerManager) {
        this.A00 = conditionalWorkerManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A01("auth_complete");
    }
}
