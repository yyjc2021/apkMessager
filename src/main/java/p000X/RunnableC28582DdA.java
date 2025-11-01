package p000X;

import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;

/* renamed from: X.DdA */
/* loaded from: classes6.dex */
public final class RunnableC28582DdA implements Runnable {
    public static final String __redex_internal_original_name = "BizAiAgentThreadViewManager$hideKeyboard$1";
    public final /* synthetic */ C28357DWa A00;

    public RunnableC28582DdA(C28357DWa c28357DWa) {
        this.A00 = c28357DWa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C28357DWa c28357DWa = this.A00;
        int i = C28357DWa.A0a;
        c28357DWa.A0I.ARc(DeactivatePluginsAndSoftInputEvent.A03);
    }
}
