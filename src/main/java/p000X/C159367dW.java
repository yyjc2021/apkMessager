package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.7dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159367dW implements InterfaceC164507mI {
    public C0X0 A00;
    public MontageComposerFragmentParams A01;
    public NavigationTrigger A02;

    @Override // p000X.InterfaceC164507mI
    public int BAI() {
        return 7378;
    }

    @Override // p000X.InterfaceC164507mI
    public void BdM(C137236bs c137236bs) {
        AbstractC157367Zs.A01(this.A00, this.A01, this.A02, 0);
    }

    @Override // p000X.InterfaceC164507mI
    public void BdN(Bundle bundle, C137236bs c137236bs) {
        C24750yX.A0G(bundle, 1);
        MontageComposerFragmentParams montageComposerFragmentParams = (MontageComposerFragmentParams) bundle.getParcelable("fragment_params");
        if (montageComposerFragmentParams == null) {
            C18P.A0X().ACl("wtf_launch_fragment_without_params", 868548609);
            return;
        }
        MontageComposerFragmentParams.Builder builderA00 = montageComposerFragmentParams.A00();
        builderA00.A0D = C6HY.A09;
        AbstractC157367Zs.A01(this.A00, builderA00.A00(), this.A02, 0);
    }

    @Override // p000X.InterfaceC164507mI
    public void C6l(Fragment fragment, C137236bs c137236bs) {
    }
}
