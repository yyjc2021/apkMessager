package p000X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23189Ayh extends C4CK {
    @Override // p000X.C4CK
    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC93764aE.A13(canvas, recyclerView, c43651vw);
        float width = recyclerView.getWidth() / 2.0f;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            C24750yX.A0F(childAt);
            float fAbs = 1.0f - Math.abs(((childAt.getLeft() + (childAt.getWidth() / 2.0f)) - width) / width);
            if (fAbs < 0.4f) {
                fAbs = 0.4f;
            }
            childAt.setAlpha(fAbs);
        }
    }
}
