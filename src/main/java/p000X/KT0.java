package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;

/* loaded from: classes8.dex */
public final class KT0 implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedStickerSearchFragment$GeneratedStickersFetchCallback$onSuccessfulResult$1";
    public final /* synthetic */ GeneratedStickerSearchFragment A00;

    public KT0(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        this.A00 = generatedStickerSearchFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        StickerGridView stickerGridView = this.A00.A0B;
        if (stickerGridView == null || (recyclerView = stickerGridView.A02) == null) {
            return;
        }
        recyclerView.A0w(0);
    }
}
