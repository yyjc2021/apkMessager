package p000X;

import android.app.Dialog;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModRestyleFragment;

/* loaded from: classes6.dex */
public final class DOV implements InterfaceC30078E7p {
    public final /* synthetic */ MontageMagicModRestyleFragment A00;

    public DOV(MontageMagicModRestyleFragment montageMagicModRestyleFragment) {
        this.A00 = montageMagicModRestyleFragment;
    }

    @Override // p000X.InterfaceC30078E7p
    public void C1C() {
        Dialog dialog = this.A00.mDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
