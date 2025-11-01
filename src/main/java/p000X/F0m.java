package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class F0m extends EVU {
    public static final String __redex_internal_original_name = "EventCreationLocationPickerFragment";
    public F0i A00;
    public C26803Cjo A01;
    public InterfaceC55677Rme A02;
    public boolean A03;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C33731Fug A05 = new C33731Fug(this);

    @Override // p000X.EVU, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = requireArguments().getBoolean(AbstractC22351AkC.A00(10), false);
    }

    @Override // p000X.EVU, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        AbstractC51642Owp abstractC51642Owp = (AbstractC51642Owp) fragment;
        abstractC51642Owp.A00 = 0;
        abstractC51642Owp.A09 = true;
        if (fragment instanceof F0i) {
            F0i f0i = (F0i) fragment;
            this.A00 = f0i;
            if (f0i != null) {
                C33731Fug c33731Fug = this.A05;
                C24750yX.A0G(c33731Fug, 0);
                f0i.A01 = c33731Fug;
            }
        }
    }

    @Override // p000X.EVU, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        boolean z = this.A03;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
        AbstractC165617oR.A11(view, z ? migColorSchemeA0o.AlR() : migColorSchemeA0o.BHB());
    }
}
