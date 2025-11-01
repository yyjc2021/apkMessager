package p000X;

import android.view.ViewParent;

/* loaded from: classes8.dex */
public final class KQO implements Runnable {
    public static final String __redex_internal_original_name = "ForwardingListener$DisallowIntercept";
    public final /* synthetic */ AbstractViewOnTouchListenerC42257K0o A00;

    public KQO(AbstractViewOnTouchListenerC42257K0o abstractViewOnTouchListenerC42257K0o) {
        this.A00 = abstractViewOnTouchListenerC42257K0o;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewParent parent = this.A00.A07.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
