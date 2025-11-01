package p000X;

import com.facebook.bugreporter.m4a.thankyou.BugReporterM4aThankYouFragment;
import java.lang.ref.SoftReference;

/* renamed from: X.OAr */
/* loaded from: classes9.dex */
public final class RunnableC50053OAr implements Runnable {
    public static final String __redex_internal_original_name = "BugReporterM4aThankYouFragment$onStart$1";
    public final /* synthetic */ BugReporterM4aThankYouFragment A00;
    public final /* synthetic */ SoftReference A01;

    public RunnableC50053OAr(BugReporterM4aThankYouFragment bugReporterM4aThankYouFragment, SoftReference softReference) {
        this.A01 = softReference;
        this.A00 = bugReporterM4aThankYouFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C09Z c09z = (C09Z) this.A01.get();
        if (c09z != null) {
            BugReporterM4aThankYouFragment bugReporterM4aThankYouFragment = this.A00;
            if (!bugReporterM4aThankYouFragment.isAdded() || bugReporterM4aThankYouFragment.isStateSaved()) {
                return;
            }
            c09z.A0z();
        }
    }
}
