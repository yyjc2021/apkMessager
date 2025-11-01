package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;

/* loaded from: classes8.dex */
public final class KT6 implements Runnable {
    public static final String __redex_internal_original_name = "StickerGridView$updateStickersWithCustomEntry$1";
    public final /* synthetic */ StickerGridView A00;

    public KT6(StickerGridView stickerGridView) {
        this.A00 = stickerGridView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StickerGridView stickerGridView = this.A00;
        int iA0D = AbstractC36437HSs.A0D(stickerGridView.A08);
        FbLinearLayout fbLinearLayout = stickerGridView.A04;
        if (fbLinearLayout != null) {
            fbLinearLayout.setVisibility(iA0D);
        }
        FbLinearLayout fbLinearLayout2 = stickerGridView.A03;
        if (fbLinearLayout2 != null) {
            fbLinearLayout2.setVisibility(iA0D);
        }
        RecyclerView recyclerView = stickerGridView.A02;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }
}
