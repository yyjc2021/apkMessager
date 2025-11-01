package p000X;

import android.app.Dialog;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;

/* loaded from: classes6.dex */
public final class DOU implements InterfaceC30078E7p {
    public final /* synthetic */ MontageMagicModBackdropFragment A00;

    public DOU(MontageMagicModBackdropFragment montageMagicModBackdropFragment) {
        this.A00 = montageMagicModBackdropFragment;
    }

    @Override // p000X.InterfaceC30078E7p
    public void C1C() {
        MontageMagicModBackdropFragment montageMagicModBackdropFragment = this.A00;
        Dialog dialog = montageMagicModBackdropFragment.mDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        montageMagicModBackdropFragment.A06.invoke();
    }
}
