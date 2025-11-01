package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bzv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C25643Bzv extends AbstractC52212Ta {
    @Override // p000X.AbstractC52212Ta
    public void A07(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView, Function1 function1) {
        C24750yX.A0G(function1, 4);
        int iA04 = RecyclerView.A04(view);
        int measuredWidth = recyclerView.getMeasuredWidth();
        if (iA04 == 0) {
            function1.invoke(view);
            rect.left = ((measuredWidth - view.getMeasuredWidth()) / 2) - recyclerView.getPaddingLeft();
        } else if (iA04 == c43651vw.A00() - 1) {
            function1.invoke(view);
            rect.right = ((measuredWidth - view.getMeasuredWidth()) / 2) - recyclerView.getPaddingRight();
        }
    }
}
