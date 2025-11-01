package p000X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.4CK */
/* loaded from: classes3.dex */
public abstract class C4CK {
    @Deprecated
    public void A03(Rect rect, int i) {
        rect.set(0, 0, 0, 0);
    }

    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
    }

    public void A05(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
    }

    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        A03(rect, ((C46R) view.getLayoutParams()).A00());
    }
}
