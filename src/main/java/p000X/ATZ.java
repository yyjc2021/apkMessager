package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class ATZ implements Runnable {
    public static final String __redex_internal_original_name = "PollDetailsPlanningActionsCtaHandlerImplementation$invoke$1$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C209359xQ A01;
    public final /* synthetic */ InterfaceC187018r0 A02;

    public ATZ(View view, C209359xQ c209359xQ, InterfaceC187018r0 interfaceC187018r0) {
        this.A02 = interfaceC187018r0;
        this.A01 = c209359xQ;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.Ch1(this.A00, this.A01);
    }
}
