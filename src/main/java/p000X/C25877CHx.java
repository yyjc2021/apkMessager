package p000X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* renamed from: X.CHx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25877CHx extends C25643Bzv {
    @Override // p000X.C4CK
    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(canvas, 0);
        C18P.A1I(recyclerView, c43651vw);
        float width = recyclerView.getWidth() / 2.0f;
        Iterator it = AbstractC066207a.A09(0, recyclerView.getChildCount()).iterator();
        while (it.hasNext()) {
            View childAt = recyclerView.getChildAt(AbstractC22352AkD.A03(it));
            C24750yX.A0F(childAt);
            float fAbs = 1.0f - Math.abs(((childAt.getLeft() + (childAt.getWidth() / 2.0f)) - width) / width);
            if (fAbs < 0.4f) {
                fAbs = 0.4f;
            }
            childAt.setAlpha(fAbs);
        }
    }
}
