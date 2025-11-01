package p000X;

import android.view.ViewTreeObserver;

/* renamed from: X.K0y, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42267K0y implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C36585HZv A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ String A02;

    public ViewTreeObserverOnGlobalLayoutListenerC42267K0y(C36585HZv c36585HZv, C118825ig c118825ig, String str) {
        this.A00 = c36585HZv;
        this.A02 = str;
        this.A01 = c118825ig;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C36585HZv c36585HZv = this.A00;
        AbstractC36436HSr.A1B(c36585HZv, this);
        String str = this.A02;
        C40339JAi c40339JAiA00 = C36822Hdq.A00(str);
        if (c40339JAiA00 == null && (c40339JAiA00 = (C40339JAi) C36822Hdq.A02.get(str)) == null) {
            return;
        }
        c40339JAiA00.A01(this.A01);
        c36585HZv.postOnAnimation(new RunnableC42897KQa(c40339JAiA00));
    }
}
