package p000X;

import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.DeQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28641DeQ implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumBottomSheetFragment$onVideoSizeExceeded$1";
    public final /* synthetic */ SharedAlbumBottomSheetFragment A00;

    public RunnableC28641DeQ(SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment) {
        this.A00 = sharedAlbumBottomSheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        ((C32993Fgs) C273418w.A0D(sharedAlbumBottomSheetFragment.A0F)).A01(new DO5(2), C5QV.A1I.toString());
        sharedAlbumBottomSheetFragment.A0I.invoke();
    }
}
