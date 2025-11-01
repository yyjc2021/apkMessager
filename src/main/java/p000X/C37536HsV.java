package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HsV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37536HsV extends C4CK {
    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        GridLayoutManager gridLayoutManager;
        AbstractC93764aE.A13(rect, view, recyclerView);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (!(abstractC882949k instanceof GridLayoutManager) || (gridLayoutManager = (GridLayoutManager) abstractC882949k) == null) {
            return;
        }
        int i = gridLayoutManager.A02;
        int iA04 = RecyclerView.A04(view) % i;
        if (i > 4) {
            rect.left = iA04 == 0 ? 0 : 4;
        } else {
            int i2 = 4 / i;
            rect.left = i2 * iA04;
            rect.right = ((i - iA04) - 1) * i2;
        }
        rect.bottom = 4;
    }
}
