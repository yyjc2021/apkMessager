package p000X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.OvP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51557OvP extends StaggeredGridLayoutManager {
    public WeakReference A00;
    public int[] A01;

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, p000X.AbstractC882949k
    public C46R A1O(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof C2Rn)) {
            return super.A1O(layoutParams);
        }
        C2Rn c2Rn = (C2Rn) layoutParams;
        C24750yX.A0G(c2Rn, 1);
        C51556OvO c51556OvO = new C51556OvO(c2Rn);
        ((C51541Ov7) c51556OvO).A01 = c2Rn.A02;
        c51556OvO.A01 = c2Rn.A01;
        c51556OvO.A00 = c2Rn.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51556OvO;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        super.A1e(c43651vw);
        final RecyclerView recyclerView = (RecyclerView) this.A00.get();
        if (recyclerView != null) {
            recyclerView.getHandler().postAtFrontOfQueue(new Runnable() { // from class: X.4XY
                public static final String __redex_internal_original_name = "StaggeredGridLayoutInfo$LithoStaggeredGridLayoutManager$onLayoutCompleted$1";

                @Override // java.lang.Runnable
                public void run() {
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2.A04 <= 0) {
                        recyclerView2.A0q();
                    }
                }
            });
            this.A00.clear();
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, p000X.AbstractC882949k
    public void A1g(RecyclerView recyclerView, int i, int i2) {
        super.A1g(recyclerView, i, i2);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, p000X.AbstractC882949k
    public void A1h(RecyclerView recyclerView, int i, int i2) {
        super.A1h(recyclerView, i, i2);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, p000X.AbstractC882949k
    public void A1i(RecyclerView recyclerView, int i, int i2) {
        super.A1i(recyclerView, i, i2);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public int[] A1t() {
        int[] iArr = this.A01;
        if (iArr == null) {
            iArr = new int[((StaggeredGridLayoutManager) this).A06];
            this.A01 = iArr;
        }
        return super.A1v(iArr);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public int[] A1u(int[] iArr) {
        int[] iArr2 = this.A01;
        if (iArr2 == null) {
            iArr2 = new int[((StaggeredGridLayoutManager) this).A06];
            this.A01 = iArr2;
        }
        return super.A1u(iArr2);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public int[] A1v(int[] iArr) {
        int[] iArr2 = this.A01;
        if (iArr2 == null) {
            iArr2 = new int[((StaggeredGridLayoutManager) this).A06];
            this.A01 = iArr2;
        }
        return super.A1v(iArr2);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public int[] A1w(int[] iArr) {
        int[] iArr2 = this.A01;
        if (iArr2 == null) {
            iArr2 = new int[((StaggeredGridLayoutManager) this).A06];
            this.A01 = iArr2;
        }
        return super.A1w(iArr2);
    }
}
