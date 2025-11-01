package p000X;

import android.view.ViewManager;
import com.facebook.litho.LithoView;

/* renamed from: X.KQq */
/* loaded from: classes8.dex */
public final class RunnableC42912KQq implements Runnable {
    public static final String __redex_internal_original_name = "QPLOverlayUiController$detach$1";
    public final /* synthetic */ C40219J5i A00;

    public RunnableC42912KQq(C40219J5i c40219J5i) {
        this.A00 = c40219J5i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C40219J5i c40219J5i = this.A00;
        LithoView lithoView = c40219J5i.A05;
        lithoView.A10(c40219J5i.A04);
        ((ViewManager) C273418w.A0D(c40219J5i.A03)).removeView(lithoView);
    }
}
