package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.HsR */
/* loaded from: classes8.dex */
public final class C37532HsR extends C4CK {
    public int A00;
    public int A01;
    public boolean A02;

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) throws Resources.NotFoundException {
        boolean zA1a = AbstractC22361AkM.A1a(rect, view, recyclerView);
        int i = this.A00;
        rect.top = i;
        rect.bottom = i;
        if (!this.A02) {
            List list = C44C.A0J;
            Resources resourcesA08 = AbstractC165607oQ.A08(view);
            int measuredWidth = recyclerView.getMeasuredWidth();
            int dimensionPixelSize = resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
            int dimensionPixelSize2 = resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
            this.A01 = Math.max(dimensionPixelSize2, (Math.max((int) (measuredWidth / (Math.round((r2 / r4) + 0.25f) - 0.75f)), (dimensionPixelSize2 * 2) + dimensionPixelSize) - dimensionPixelSize) / 2);
            this.A02 = zA1a;
        }
        int i2 = this.A01;
        rect.left = i2;
        rect.right = i2;
    }
}
