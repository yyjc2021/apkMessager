package p000X;

import android.view.View;

/* renamed from: X.ARf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21555ARf implements Runnable {
    public static final String __redex_internal_original_name = "MEmuOnboardingCtaHandler$invoke$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ InterfaceC187018r0 A01;

    public RunnableC21555ARf(View view, InterfaceC187018r0 interfaceC187018r0) {
        this.A01 = interfaceC187018r0;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC187018r0 interfaceC187018r0 = this.A01;
        if (interfaceC187018r0 != null) {
            interfaceC187018r0.Ch1(this.A00, new C209359xQ(null, null, "xma_action_open_memu_onboarding"));
        }
    }
}
