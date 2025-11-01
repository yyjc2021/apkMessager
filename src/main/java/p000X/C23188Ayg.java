package p000X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23188Ayg extends C4CK {
    public int A00;
    public int A01;
    public int A02;
    public ColorDrawable A03;

    @Override // p000X.C4CK
    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0I(canvas, recyclerView);
        int paddingLeft = recyclerView.getPaddingLeft() + this.A02;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.A01;
        int childCount = recyclerView.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC93724aA.A00(96));
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int i2 = this.A00 + bottom;
            ColorDrawable colorDrawable = this.A03;
            colorDrawable.setBounds(paddingLeft, bottom, width, i2);
            colorDrawable.draw(canvas);
        }
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(rect, 0);
        rect.set(0, 0, 0, this.A00);
    }
}
