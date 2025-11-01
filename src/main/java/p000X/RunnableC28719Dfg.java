package p000X;

import android.view.View;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;

/* renamed from: X.Dfg */
/* loaded from: classes6.dex */
public final class RunnableC28719Dfg implements Runnable {
    public static final String __redex_internal_original_name = "HsmPinCodeRestoreFragment$showSoftKeyboard$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ HsmPinCodeRestoreFragment A01;

    public RunnableC28719Dfg(View view, HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment) {
        this.A00 = view;
        this.A01 = hsmPinCodeRestoreFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        if (view.requestFocus()) {
            HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = this.A01;
            if (hsmPinCodeRestoreFragment.A1V()) {
                new C11670Vf(view, hsmPinCodeRestoreFragment.requireActivity().getWindow()).A00.A02(8);
            }
        }
    }
}
