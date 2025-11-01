package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.bubbles.activity.StaxThreadViewBubblesActivity;

/* loaded from: classes7.dex */
public final class GnJ implements InterfaceC76203ef {
    public final /* synthetic */ StaxThreadViewBubblesActivity A00;

    public GnJ(StaxThreadViewBubblesActivity staxThreadViewBubblesActivity) {
        this.A00 = staxThreadViewBubblesActivity;
    }

    @Override // p000X.InterfaceC76203ef
    public /* synthetic */ void CZd(ThreadKey threadKey) {
        this.A00.onBackPressed();
    }

    @Override // p000X.InterfaceC76203ef
    public void CZr(ThreadKey threadKey) {
        this.A00.onBackPressed();
    }
}
