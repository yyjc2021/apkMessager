package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.7CB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7CB extends C4CK {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C41681s6 A04;

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC93764aE.A13(rect, view, recyclerView);
        int iA04 = RecyclerView.A04(view);
        int i = this.A02;
        int i2 = iA04 % i;
        int i3 = this.A01 - (this.A00 * 2);
        int i4 = i3 / i;
        int i5 = this.A03;
        int i6 = (i3 - (i5 * 3)) / (i - 1);
        if (i2 != 0) {
            rect.left = ((i5 + i6) - i4) * i2;
        }
    }
}
