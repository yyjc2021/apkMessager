package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.2S7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2S7 extends C4CK {
    public final int A00;
    public final int A01;
    public final int A02;
    public final boolean A03;

    public C2S7(int i, int i2, boolean z, int i3) {
        this.A02 = i;
        this.A00 = i2;
        this.A03 = z;
        this.A01 = i3;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(rect, 0);
        C24750yX.A0G(view, 1);
        C24750yX.A0G(recyclerView, 2);
        C24750yX.A0G(c43651vw, 3);
        super.A06(rect, view, c43651vw, recyclerView);
        int iA05 = RecyclerView.A05(view);
        int i = this.A02;
        if (iA05 == 0) {
            i = this.A00;
        }
        int i2 = iA05 == c43651vw.A00() - 1 ? this.A00 : 0;
        int i3 = this.A01;
        boolean z = this.A03;
        if (i3 == 1) {
            int i4 = i;
            if (z) {
                i4 = i2;
            }
            rect.top = i4;
            if (!z) {
                i = i2;
            }
            rect.bottom = i;
            return;
        }
        int i5 = i;
        if (z) {
            i5 = i2;
        }
        rect.left = i5;
        if (!z) {
            i = i2;
        }
        rect.right = i;
    }
}
