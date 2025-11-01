package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: X.Aye, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23186Aye extends C4CK {
    public int A00;
    public List A01;

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C51541Ov7 c51541Ov7;
        boolean zA0V = C24750yX.A0V(rect, view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C51541Ov7) || (c51541Ov7 = (C51541Ov7) layoutParams) == null) {
            return;
        }
        C54002QlP c54002QlP = c51541Ov7.A00;
        int i = c54002QlP == null ? -1 : c54002QlP.A04;
        int i2 = this.A00;
        int i3 = i2 / 2;
        if (i == 0) {
            rect.right = i3;
        } else {
            rect.left = i3;
        }
        if (C18O.A1Y(AbstractC12100Xa.A0a(this.A01, c51541Ov7.A00()), zA0V)) {
            i2 = 0;
        }
        rect.bottom = i2;
    }
}
