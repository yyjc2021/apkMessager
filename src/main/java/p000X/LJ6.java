package p000X;

import android.view.View;
import android.view.autofill.AutofillManager;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class LJ6 extends AutofillManager.AutofillCallback {
    public WeakReference A00;

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(View view, int i, int i2) {
        OXX oxx;
        LVK lvk = (LVK) this.A00.get();
        if (lvk == null || !lvk.A0Q || (oxx = lvk.A0J) == null) {
            return;
        }
        oxx.BqZ(i2);
    }
}
