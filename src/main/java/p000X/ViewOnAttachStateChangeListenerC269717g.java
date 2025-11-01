package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: X.17g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC269717g implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f46$t;
    public final Object A00;
    public final Object A01;

    public ViewOnAttachStateChangeListenerC269717g(Object obj, Object obj2, int i) {
        this.f46$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (this.f46$t != 0) {
            View view2 = (View) this.A01;
            view2.removeOnAttachStateChangeListener(this);
            view2.requestApplyInsets();
        } else {
            C069408q c069408q = (C069408q) this.A01;
            Fragment fragmentA04 = c069408q.A04();
            c069408q.A07();
            AbstractC07570Bk.A02((ViewGroup) fragmentA04.mView.getParent(), ((C07M) this.A00).A00).A0A();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
