package p000X;

import androidx.fragment.app.FragmentActivity;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;

/* loaded from: classes9.dex */
public final class O9N implements Runnable {
    public static final String __redex_internal_original_name = "MsgCdsBottomSheetFragment$onCreateView$1";
    public final /* synthetic */ MsgCdsBottomSheetFragment A00;

    public O9N(MsgCdsBottomSheetFragment msgCdsBottomSheetFragment) {
        this.A00 = msgCdsBottomSheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity activity = this.A00.getActivity();
        if (activity != null) {
            activity.startPostponedEnterTransition();
        }
    }
}
