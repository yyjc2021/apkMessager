package com.facebook.widget.snaprecyclerview;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p000X.C43651vw;
import p000X.C4O7;

/* loaded from: classes8.dex */
public class SnapLinearLayoutManager extends LinearLayoutManager {
    public C4O7 A00;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        C4O7 c4o7 = this.A00;
        c4o7.A00 = i;
        A11(c4o7);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public boolean A1m() {
        if (((LinearLayoutManager) this).A01 == 0) {
            return false;
        }
        return super.A1m();
    }
}
