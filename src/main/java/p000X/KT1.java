package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;

/* loaded from: classes8.dex */
public final class KT1 implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedStickerSearchFragment$showLoadingGeneratedStickersView$1";
    public final /* synthetic */ StickerGridView A00;

    public KT1(StickerGridView stickerGridView) {
        this.A00 = stickerGridView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.A00.A02;
        if (recyclerView != null) {
            recyclerView.A0w(0);
        }
    }
}
