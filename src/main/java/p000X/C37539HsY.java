package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.HsY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37539HsY extends C4CK {
    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) throws Resources.NotFoundException {
        AbstractC93764aE.A13(rect, view, recyclerView);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (abstractC882949k instanceof GridLayoutManager) {
            C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int i = ((GridLayoutManager) abstractC882949k).A02;
            int iA04 = RecyclerView.A04(view) % i;
            int dimensionPixelOffset = AbstractC36437HSs.A0S(recyclerView).getDimensionPixelOffset(C01882._name_removed__res_0x7f190014);
            int i2 = dimensionPixelOffset / i;
            rect.left = i2 * iA04;
            rect.right = ((i - iA04) - 1) * i2;
            rect.bottom = dimensionPixelOffset;
        }
    }
}
