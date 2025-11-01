package p000X;

import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;

/* loaded from: classes7.dex */
public final class HBP implements Runnable {
    public static final String __redex_internal_original_name = "BlockUserBottomSheetPresenter$handleSuccess$1";
    public final /* synthetic */ C34408GPy A00;

    public HBP(C34408GPy c34408GPy) {
        this.A00 = c34408GPy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlockUserBottomSheetFragment blockUserBottomSheetFragment = this.A00.A0M;
        if (blockUserBottomSheetFragment != null) {
            blockUserBottomSheetFragment.A0z();
        }
    }
}
