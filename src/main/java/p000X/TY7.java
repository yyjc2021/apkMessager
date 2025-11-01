package p000X;

import android.view.View;
import android.widget.AbsListView;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class TY7 implements AbsListView.OnScrollListener {
    public WeakReference A00;
    public WeakReference A01;
    public int A02;
    public int A03;

    private final void A00(AbsListView absListView) {
        if (absListView.getChildCount() > 0) {
            View childAt = absListView.getChildAt(absListView.getChildCount() / 2);
            C24750yX.A0C(childAt);
            this.A01 = AbstractC93734aB.A1C(childAt);
            this.A03 = childAt.getTop();
            this.A02 = absListView.getPositionForView(childAt);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        C24750yX.A0G(absListView, 0);
        View viewA0h = AbstractC36435HSq.A0h(this.A01);
        if (viewA0h != null) {
            if (viewA0h.getParent() != absListView || absListView.getPositionForView(viewA0h) != this.A02) {
                this.A01 = AbstractC93734aB.A1C(null);
                return;
            }
            int top = viewA0h.getTop();
            TB4 tb4 = (TB4) this.A00.get();
            if (tb4 != null) {
                tb4.A00.A01((int) (-(top - this.A03)));
            }
        }
        A00(absListView);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        C24750yX.A0G(absListView, 0);
        if ((i == 1 || i == 2) && this.A01.get() == null) {
            A00(absListView);
        }
        TB4 tb4 = (TB4) this.A00.get();
        if (tb4 != null) {
            tb4.A00.A02(i);
        }
    }
}
