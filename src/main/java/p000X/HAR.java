package p000X;

import android.view.View;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class HAR implements Runnable {
    public static final String __redex_internal_original_name = "IGCrossPostFromSelfPOGFragment$showCustomToast$1";
    public final /* synthetic */ F1Z A00;

    public HAR(F1Z f1z) {
        this.A00 = f1z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        F1Z f1z = this.A00;
        if (!f1z.isAdded() || (view = f1z.mView) == null) {
            return;
        }
        try {
            View viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b05f8);
            viewA02.animate().alpha(0.0f).setDuration(300L).withEndAction(new HCR(viewA02, f1z)).start();
        } catch (IllegalStateException e) {
            C18960nH.A0I(F1Z.__redex_internal_original_name, "Failed to hide custom toast - view may have been destroyed", e);
        }
    }
}
