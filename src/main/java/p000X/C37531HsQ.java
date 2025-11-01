package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HsQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37531HsQ extends C4CK {
    public int A00;

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (abstractC882949k instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) abstractC882949k;
            int i = gridLayoutManager.A02;
            int iA04 = RecyclerView.A04(view);
            if (iA04 == 0 && gridLayoutManager.A03.A00(iA04) > 1) {
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                return;
            }
            if (gridLayoutManager.A03.A00(0) > 1) {
                iA04--;
            }
            int i2 = iA04 % i;
            int i3 = this.A00;
            int i4 = i3 / i;
            rect.left = i4 * i2;
            rect.right = ((i - i2) - 1) * i4;
            rect.bottom = i3;
        }
    }
}
