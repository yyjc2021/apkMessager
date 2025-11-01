package p000X;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HgI */
/* loaded from: classes8.dex */
public abstract class AbstractC36968HgI extends J0D {
    public RecyclerView A00;
    public Scroller A01;
    public final AbstractC89334Eq A02 = new C22964Aub(this);

    @NeverInline
    public AbstractC36968HgI() {
    }

    public C4O7 A02(AbstractC882949k abstractC882949k) {
        if (abstractC882949k instanceof InterfaceC90654Kx) {
            return new C51532Ouw(this.A00.getContext(), this, 1);
        }
        return null;
    }

    public void A03() {
        AbstractC882949k abstractC882949k;
        View viewA07;
        RecyclerView recyclerView = this.A00;
        if (recyclerView == null || (abstractC882949k = recyclerView.A0K) == null || (viewA07 = A07(abstractC882949k)) == null) {
            return;
        }
        int[] iArrA08 = A08(viewA07, abstractC882949k);
        int i = iArrA08[0];
        if (i == 0 && iArrA08[1] == 0) {
            return;
        }
        this.A00.A13(i, iArrA08[1]);
    }

    public void A04(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.A00;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.A1K(this.A02);
                this.A00.A0L = null;
            }
            this.A00 = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.A0L != null) {
                    throw AnonymousClass001.A0P("An instance of OnFlingListener already set.");
                }
                recyclerView.A1J(this.A02);
                RecyclerView recyclerView3 = this.A00;
                recyclerView3.A0L = this;
                this.A01 = new Scroller(recyclerView3.getContext(), new DecelerateInterpolator());
                A03();
            }
        }
    }

    public int[] A05(int i, int i2) {
        this.A01.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.A01.getFinalX(), this.A01.getFinalY()};
    }

    public abstract int A06(AbstractC882949k abstractC882949k, int i, int i2);

    public abstract View A07(AbstractC882949k abstractC882949k);

    public abstract int[] A08(View view, AbstractC882949k abstractC882949k);
}
