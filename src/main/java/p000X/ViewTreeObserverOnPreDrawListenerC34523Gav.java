package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* renamed from: X.Gav, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewTreeObserverOnPreDrawListenerC34523Gav implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ Runnable A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ WeakReference A02;

    public ViewTreeObserverOnPreDrawListenerC34523Gav(Runnable runnable, String str, WeakReference weakReference) {
        this.A02 = weakReference;
        this.A01 = str;
        this.A00 = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        WeakReference weakReference = this.A02;
        View view = (View) weakReference.get();
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        Q7Y.A00(this.A00, this.A01, weakReference);
        return true;
    }
}
