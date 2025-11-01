package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HsT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37534HsT extends C4CK {
    public int A00;
    public Context A01;
    public Drawable A02;

    @Override // p000X.C4CK
    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0I(canvas, recyclerView);
        int paddingLeft = recyclerView.getPaddingLeft();
        int iA0G = AbstractC36438HSt.A0G(recyclerView);
        int childCount = recyclerView.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC93724aA.A00(96));
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.A02.setBounds(paddingLeft, bottom, iA0G, this.A00 + bottom);
            this.A02.draw(canvas);
        }
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(rect, 0);
        rect.set(0, 0, 0, this.A02.getIntrinsicHeight());
    }
}
