package com.bloks.stdlib.components.bkcomponentscollection;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes6.dex */
public final class BloksStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    public boolean A00;

    private final boolean A00(View view) {
        Object parent = view.getParent();
        if (parent instanceof RecyclerView) {
            return true;
        }
        if (parent instanceof View) {
            return A00((View) parent);
        }
        return false;
    }

    @Override // p000X.AbstractC882949k
    public void A18(RecyclerView recyclerView) {
        if (this.A00) {
            this.A00 = false;
        } else if (A00(recyclerView)) {
            recyclerView.requestLayout();
        }
    }
}
