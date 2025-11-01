package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* renamed from: X.K0s, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42261K0s implements ViewTreeObserver.OnGlobalLayoutListener {
    public WeakReference A00;
    public WeakReference A01;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C42016Jtr c42016Jtr = (C42016Jtr) this.A00.get();
        View viewA0h = AbstractC36435HSq.A0h(this.A01);
        if (c42016Jtr == null || viewA0h == null) {
            return;
        }
        c42016Jtr.A07();
        AbstractC36436HSr.A1B(viewA0h, this);
    }
}
