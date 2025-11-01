package p000X;

import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.DgH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28756DgH implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapComposerFragment$showProductTourScreen$1";
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ MsgrQuicksnapComposerFragment A01;

    public RunnableC28756DgH(ViewGroup viewGroup, MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment) {
        this.A00 = viewGroup;
        this.A01 = msgrQuicksnapComposerFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.A00;
        LithoView lithoViewA0R = AbstractC22352AkD.A0R(viewGroup, R.id._name_removed__res_0x7f0b0efa);
        lithoViewA0R.setVisibility(0);
        MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = this.A01;
        MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(msgrQuicksnapComposerFragment.A0M);
        DS7 ds7 = new DS7(16, viewGroup, lithoViewA0R, msgrQuicksnapComposerFragment);
        C24750yX.A0G(migColorSchemeA0d, 1);
        C24124Baj c24124Baj = new C24124Baj();
        c24124Baj.A01 = migColorSchemeA0d;
        c24124Baj.A00 = ds7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0R.A10(c24124Baj);
    }
}
