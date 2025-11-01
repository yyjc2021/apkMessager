package p000X;

import android.content.res.Resources;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hti */
/* loaded from: classes8.dex */
public final class C37609Hti extends RecyclerView {
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(476121434);
        super.onSizeChanged(i, i2, i3, i4);
        Resources resources = getResources();
        HXE hxe = new HXE(4.0f, 6, 8, 48, 8, 10, 8, 10, 0);
        AbstractC22357AkI.A1P(resources);
        C36518HWv c36518HWvA00 = AbstractC36517HWu.A00(resources, hxe, getWidth(), getHeight());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), c36518HWvA00.A02);
        A1G(gridLayoutManager);
        C4K7 c4k7 = this.A0H;
        if (c4k7 instanceof C37516HsB) {
            C37516HsB c37516HsB = (C37516HsB) c4k7;
            if (c37516HsB != null) {
                c37516HsB.A00 = c36518HWvA00;
            }
            gridLayoutManager.A03 = new C37486Hre(c36518HWvA00, this, 0);
        }
        C0DX.A0C(119968598, iA06);
    }
}
