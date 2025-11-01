package p000X;

import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* renamed from: X.DdB */
/* loaded from: classes6.dex */
public final class RunnableC28583DdB implements Runnable {
    public static final String __redex_internal_original_name = "BizAiAgentThreadViewManager$showKeyboard$1";
    public final /* synthetic */ C28357DWa A00;

    public RunnableC28583DdB(C28357DWa c28357DWa) {
        this.A00 = c28357DWa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C28357DWa c28357DWa = this.A00;
        int i = C28357DWa.A0a;
        c28357DWa.A0I.ARc(FocusTextEvent.A03);
    }
}
