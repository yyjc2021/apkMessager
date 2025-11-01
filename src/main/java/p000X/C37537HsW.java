package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HsW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37537HsW extends C4CK {
    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC93764aE.A13(rect, view, recyclerView);
        int iA04 = RecyclerView.A04(view);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int iA0W = abstractC882949k.A0W();
        if (iA04 / 3 != (iA0W - 1) / 3 || iA0W % 3 == 0) {
            return;
        }
        rect.left = (recyclerView.getWidth() - (view.getLayoutParams().width * (iA0W % 3))) / 2;
    }
}
