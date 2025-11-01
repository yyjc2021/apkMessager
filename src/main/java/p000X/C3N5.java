package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3N5 */
/* loaded from: classes2.dex */
public final class C3N5 implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f297$t;
    public final Object A00;

    @NeverInline
    public C3N5(Object obj, int i) {
        this.f297$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        int i = this.f297$t;
        C24750yX.A0G(view, 0);
        if (i != 0) {
            C44291x3.A07((RecyclerView) view, (C44291x3) this.A00);
        } else {
            ((C51612Qg) this.A00).A04();
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
