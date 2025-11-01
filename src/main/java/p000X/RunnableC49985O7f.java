package p000X;

import com.facebook.common.keyguard.KeyguardPendingIntentActivity;

/* renamed from: X.O7f */
/* loaded from: classes9.dex */
public final class RunnableC49985O7f implements Runnable {
    public static final String __redex_internal_original_name = "KeyguardPendingIntentActivity$3$1";
    public final /* synthetic */ RunnableC49986O7g A00;

    public RunnableC49985O7f(RunnableC49986O7g runnableC49986O7g) {
        this.A00 = runnableC49986O7g;
    }

    @Override // java.lang.Runnable
    public void run() {
        KeyguardPendingIntentActivity keyguardPendingIntentActivity = this.A00.A00;
        keyguardPendingIntentActivity.finish();
        keyguardPendingIntentActivity.overridePendingTransition(0, 0);
    }
}
