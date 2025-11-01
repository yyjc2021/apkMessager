package p000X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;

/* renamed from: X.Dfh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28720Dfh implements Runnable {
    public static final String __redex_internal_original_name = "HsmPinCodeSetupBaseFragment$hideSoftKeyboard$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ HsmPinCodeSetupBaseFragment A01;

    public RunnableC28720Dfh(View view, HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment) {
        this.A01 = hsmPinCodeSetupBaseFragment;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = this.A01;
        if (hsmPinCodeSetupBaseFragment.A1V()) {
            InputMethodManager inputMethodManager = hsmPinCodeSetupBaseFragment.A00;
            if (inputMethodManager == null) {
                C24750yX.A0O("inputMethodManager");
                throw C0RU.createAndThrow();
            }
            inputMethodManager.hideSoftInputFromWindow(this.A00.getWindowToken(), 2);
        }
    }
}
