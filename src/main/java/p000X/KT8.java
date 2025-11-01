package p000X;

import android.view.View;
import com.facebook.stickers.store.StickerStoreListView;

/* loaded from: classes8.dex */
public final class KT8 implements Runnable {
    public static final String __redex_internal_original_name = "DragSortListView$ScrollHandler$1";
    public final /* synthetic */ JTT A00;

    public KT8(JTT jtt) {
        this.A00 = jtt;
    }

    @Override // java.lang.Runnable
    public void run() {
        JTT jtt = this.A00;
        if (jtt.A00 == 0.0f) {
            jtt.A02 = false;
            return;
        }
        StickerStoreListView stickerStoreListView = jtt.A04;
        stickerStoreListView.postOnAnimation(this);
        long jNow = stickerStoreListView.A0P.now();
        int i = (int) (((jNow - jtt.A01) / 10) * jtt.A00);
        jtt.A01 = jNow;
        int iPointToPosition = stickerStoreListView.pointToPosition(0, stickerStoreListView.A0A / 2);
        if (iPointToPosition == -1) {
            iPointToPosition = stickerStoreListView.pointToPosition(0, (stickerStoreListView.A0A / 2) + stickerStoreListView.getDividerHeight() + 64);
        }
        View viewA0F = AbstractC36440HSv.A0F(stickerStoreListView, iPointToPosition);
        if (viewA0F != null) {
            stickerStoreListView.setSelectionFromTop(iPointToPosition, viewA0F.getTop() - i);
            StickerStoreListView.A03(stickerStoreListView);
        }
    }
}
