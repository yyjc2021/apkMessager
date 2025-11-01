package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25644Bzw extends AbstractC52212Ta {
    public int A00 = 0;

    public C25644Bzw() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC52212Ta
    public void A07(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView, Function1 function1) {
        int iA04 = RecyclerView.A04(view);
        int measuredWidth = recyclerView.getMeasuredWidth();
        if (iA04 == 0) {
            rect.left = ((measuredWidth - this.A00) / 2) - recyclerView.getPaddingLeft();
        } else if (iA04 == c43651vw.A00() - 1) {
            rect.right = ((measuredWidth - this.A00) / 2) - recyclerView.getPaddingRight();
        }
    }
}
