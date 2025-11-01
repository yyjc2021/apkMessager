package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23191Ayj extends C4CK {
    public final /* synthetic */ float A00;

    public C23191Ayj(float f) {
        this.A00 = f;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        AbstractC93764aE.A13(rect, view, recyclerView);
        int iA04 = (RecyclerView.A04(view) - 1) % 3;
        float f = this.A00;
        float f2 = f / 3.0f;
        rect.left = (int) ((iA04 * f2) + 0.5d);
        rect.right = (int) ((((3 - iA04) - 1) * f2) + 0.5d);
        rect.bottom = (int) (f + 0.5d);
    }
}
