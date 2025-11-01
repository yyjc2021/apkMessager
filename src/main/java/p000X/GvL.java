package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GvL implements HPZ {
    public final /* synthetic */ F4I A00;

    public GvL(F4I f4i) {
        this.A00 = f4i;
    }

    @Override // p000X.HPZ
    public void C50() {
    }

    @Override // p000X.HPZ
    public void onSuccess() {
        F4I f4i = this.A00;
        f4i.A1e();
        C93834aM c93834aMA0X = AbstractC22361AkM.A0X(f4i);
        View viewRequireView = f4i.requireView();
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(f4i);
        C273418w.A0G(f4i.A0J);
        AbstractC22359AkK.A17(f4i.requireContext(), viewRequireView, migColorSchemeA0k, c93834aMA0X, 2132019764);
    }
}
