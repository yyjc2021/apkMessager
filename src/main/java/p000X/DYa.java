package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DYa implements InterfaceC164507mI {
    public final C0X0 A00;
    public final ThreadKey A01;
    public final C147966v7 A02;
    public final NavigationTrigger A03;
    public final MontageComposerFragmentParams A04;

    @NeverInline
    public DYa(C0X0 c0x0, ThreadKey threadKey, MontageComposerFragmentParams montageComposerFragmentParams, C147966v7 c147966v7, NavigationTrigger navigationTrigger) {
        AbstractC22361AkM.A0y(2, navigationTrigger, c147966v7, threadKey);
        this.A00 = c0x0;
        this.A03 = navigationTrigger;
        this.A04 = montageComposerFragmentParams;
        this.A02 = c147966v7;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC164507mI
    public int BAI() {
        return 7376;
    }

    @Override // p000X.InterfaceC164507mI
    public void BdM(C137236bs c137236bs) {
        AbstractC157367Zs.A01(this.A00, this.A04, this.A03, 0);
    }

    @Override // p000X.InterfaceC164507mI
    public void BdN(Bundle bundle, C137236bs c137236bs) {
        C24750yX.A0G(bundle, 1);
        MontageComposerFragmentParams montageComposerFragmentParams = (MontageComposerFragmentParams) bundle.getParcelable(AbstractC76793hO.A00(165));
        if (montageComposerFragmentParams == null) {
            montageComposerFragmentParams = this.A04;
        }
        MontageComposerFragmentParams.Builder builderA00 = montageComposerFragmentParams.A00();
        builderA00.A0D = C6HY.A03;
        AbstractC157367Zs.A01(this.A00, builderA00.A00(), this.A03, 0);
    }

    @Override // p000X.InterfaceC164507mI
    public void C6l(Fragment fragment, C137236bs c137236bs) {
        if (fragment instanceof MontageComposerFragment) {
            MontageComposerFragment montageComposerFragment = (MontageComposerFragment) fragment;
            montageComposerFragment.A07 = new GmJ(fragment, this, c137236bs);
            Context context = c137236bs.A00;
            montageComposerFragment.A05 = new DOS(AbstractC93754aD.A0M(context), this, AbstractC93734aB.A1C(context));
        }
    }
}
