package p000X;

import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes8.dex */
public final class KX1 implements Runnable {
    public static final String __redex_internal_original_name = "FavoriteStickerGridPageView$fetchStickers$1$onSuccess$1$1";
    public final /* synthetic */ C39061IfX A00;
    public final /* synthetic */ StickerGridView A01;
    public final /* synthetic */ List A02;

    public KX1(C39061IfX c39061IfX, StickerGridView stickerGridView, List list) {
        this.A02 = list;
        this.A01 = stickerGridView;
        this.A00 = c39061IfX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.A02);
        if (immutableListCopyOf.isEmpty()) {
            this.A01.A0a(null, C18N.A0t(this.A00.A00, 2132033438), null);
        } else {
            this.A01.A0i(immutableListCopyOf, null, null, ((AbstractC57340Slf) this.A00).A00);
        }
    }
}
