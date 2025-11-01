package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HsX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37538HsX extends C4CK {
    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C4K7 c4k7;
        AbstractC93764aE.A13(rect, view, recyclerView);
        if ((recyclerView.A0K instanceof LinearLayoutManager) && (c4k7 = recyclerView.A0H) != null && c4k7.getItemViewType(RecyclerView.A04(view)) == 0) {
            int iA00 = C0CS.A00(AbstractC93734aB.A0B(recyclerView), AbstractC165607oQ.A02(EnumC45451zD.A05));
            rect.left = iA00;
            rect.right = iA00;
            rect.top = iA00;
        }
    }
}
