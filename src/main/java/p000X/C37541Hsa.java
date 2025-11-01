package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hsa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37541Hsa extends C4CK {
    public float A01 = AbstractC41930Jrv.A02(EnumC40031Iyv.A0v, null);
    public float A00 = AbstractC41930Jrv.A02(EnumC40031Iyv.A0A, null);

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC93764aE.A13(rect, view, recyclerView);
        if (recyclerView.A0H != null) {
            int iA04 = RecyclerView.A04(view);
            C4K7 c4k7 = recyclerView.A0H;
            if (c4k7 != null) {
                int itemCount = c4k7.getItemCount();
                Context contextA0B = AbstractC93734aB.A0B(recyclerView);
                int iA00 = C0CS.A00(contextA0B, this.A01);
                int iA002 = C0CS.A00(contextA0B, this.A00);
                boolean zA00 = AbstractC49292Ff.A00(contextA0B);
                int i = iA002 / 2;
                int i2 = i;
                if (itemCount == 1) {
                    i2 = iA00;
                } else if (iA04 != 0) {
                    if (iA04 == itemCount - 1) {
                        i2 = iA00;
                    }
                    iA00 = i;
                }
                if (zA00) {
                    int i3 = iA00 + i2;
                    i2 = i3 - i2;
                    iA00 = i3 - i2;
                }
                rect.set(iA00, 0, i2, 0);
            }
        }
    }
}
