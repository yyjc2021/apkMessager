package p000X;

import android.view.View;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;

/* renamed from: X.Dfi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28721Dfi implements Runnable {
    public static final String __redex_internal_original_name = "HsmPinCodeSetupBaseFragment$showSoftKeyboard$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ HsmPinCodeSetupBaseFragment A01;

    public RunnableC28721Dfi(View view, HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment) {
        this.A00 = view;
        this.A01 = hsmPinCodeSetupBaseFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        if (view.requestFocus()) {
            HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = this.A01;
            if (hsmPinCodeSetupBaseFragment.A1V()) {
                new C11670Vf(view, hsmPinCodeSetupBaseFragment.requireActivity().getWindow()).A00.A02(8);
            }
        }
    }
}
