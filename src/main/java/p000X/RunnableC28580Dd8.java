package p000X;

import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;

/* renamed from: X.Dd8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28580Dd8 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotThreadViewManagerV3$hideKeyboard$1";
    public final /* synthetic */ DWZ A00;

    public RunnableC28580Dd8(DWZ dwz) {
        this.A00 = dwz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DWZ dwz = this.A00;
        int i = DWZ.A0Z;
        dwz.A0J.ARc(DeactivatePluginsAndSoftInputEvent.A03);
    }
}
