package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.Ayd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23185Ayd extends C4CK {
    public int A00;
    public boolean A01;

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        int i;
        ?? A1a = AbstractC22361AkM.A1a(rect, view, recyclerView);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (abstractC882949k instanceof GridLayoutManager) {
            i = ((GridLayoutManager) abstractC882949k).A02;
        } else if (!(abstractC882949k instanceof StaggeredGridLayoutManager)) {
            return;
        } else {
            i = ((StaggeredGridLayoutManager) abstractC882949k).A06;
        }
        if (i >= A1a) {
            int iA04 = RecyclerView.A04(view);
            int i2 = iA04 % i;
            int i3 = this.A00;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (this.A01 && iA04 < i) {
                rect.top = i3;
            }
            rect.bottom = i3;
        }
    }
}
