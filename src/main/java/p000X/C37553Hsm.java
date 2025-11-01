package p000X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;

/* renamed from: X.Hsm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37553Hsm extends AbstractC89334Eq {
    public final GridLayoutManager A00;
    public final /* synthetic */ MontageViewerSwipeableMediaPickerContainerView A01;

    public C37553Hsm(GridLayoutManager gridLayoutManager, MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView) {
        this.A01 = montageViewerSwipeableMediaPickerContainerView;
        this.A00 = gridLayoutManager;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        InterfaceC44577Kyx interfaceC44577Kyx;
        C24750yX.A0G(recyclerView, 0);
        GridLayoutManager gridLayoutManager = this.A00;
        int iA0V = gridLayoutManager.A0V();
        int iA0W = gridLayoutManager.A0W();
        int iA1r = gridLayoutManager.A1r();
        if (iA0V + iA1r < iA0W - 9 || iA1r < 0 || (interfaceC44577Kyx = this.A01.A04) == null) {
            return;
        }
        interfaceC44577Kyx.CCX();
    }
}
