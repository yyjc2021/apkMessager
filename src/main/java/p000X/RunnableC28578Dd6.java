package p000X;

import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;

/* renamed from: X.Dd6 */
/* loaded from: classes6.dex */
public final class RunnableC28578Dd6 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotThreadViewManagerV2$hideKeyboard$1";
    public final /* synthetic */ C28358DWb A00;

    public RunnableC28578Dd6(C28358DWb c28358DWb) {
        this.A00 = c28358DWb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C28358DWb c28358DWb = this.A00;
        int i = C28358DWb.A0c;
        c28358DWb.A0J.ARc(DeactivatePluginsAndSoftInputEvent.A03);
    }
}
