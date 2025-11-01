package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HsS */
/* loaded from: classes8.dex */
public final class C37533HsS extends C4CK {
    public int A00;
    public int A01;
    public int A02;

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC93764aE.A13(rect, view, recyclerView);
        int iA04 = RecyclerView.A04(view);
        int i = this.A01;
        int i2 = iA04 % i;
        int i3 = this.A00;
        rect.left = (i3 * i2) / i;
        rect.right = (i3 * ((i - 1) - i2)) / i;
        if (iA04 >= i) {
            rect.top = this.A02;
        }
    }
}
