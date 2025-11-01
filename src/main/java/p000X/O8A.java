package p000X;

import android.view.View;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;

/* loaded from: classes9.dex */
public final class O8A implements Runnable {
    public static final String __redex_internal_original_name = "BaseLoadingActionDialogFragment$updateProgressView$1";
    public final /* synthetic */ BaseLoadingActionDialogFragment A00;

    public O8A(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        this.A00 = baseLoadingActionDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment = this.A00;
        if (baseLoadingActionDialogFragment.A1f()) {
            baseLoadingActionDialogFragment.A0u(false);
            View view = baseLoadingActionDialogFragment.A01;
            if (view != null) {
                view.setVisibility(4);
                View view2 = baseLoadingActionDialogFragment.A02;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                str = "loadingViewContainer";
            }
            str = "customViewContainer";
        } else {
            baseLoadingActionDialogFragment.A0u(true);
            View view3 = baseLoadingActionDialogFragment.A01;
            if (view3 != null) {
                view3.setVisibility(0);
                View view4 = baseLoadingActionDialogFragment.A02;
                if (view4 != null) {
                    view4.setVisibility(4);
                    return;
                }
                str = "loadingViewContainer";
            }
            str = "customViewContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
