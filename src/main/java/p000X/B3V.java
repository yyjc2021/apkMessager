package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class B3V extends C62082rd {
    public static final String __redex_internal_original_name = "MessengerAccountThemePickerLauncherBackgroundFragment";
    public LithoView A00;
    public final C273418w A01 = AbstractC22354AkF.A0V(this);

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1588509332);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(getContext());
        this.A00 = lithoViewA0N;
        if (lithoViewA0N == null) {
            C24750yX.A0O("lithoView");
        } else {
            C26u c26uA0Q = AbstractC22353AkE.A0Q(lithoViewA0N.A0A, 0);
            c26uA0Q.A2V();
            AbstractC165617oR.A1A(c26uA0Q);
            c26uA0Q.A2P(new C24936Bnp(null, EnumC45781zm.A02, AbstractC165627oS.A0o(this.A01), null));
            c26uA0Q.A15(0);
            lithoViewA0N.A10(c26uA0Q.A00);
            LithoView lithoView = this.A00;
            if (lithoView != null) {
                C0DX.A08(1108041078, iA02);
                return lithoView;
            }
            AbstractC22352AkD.A12();
        }
        throw C0RU.createAndThrow();
    }
}
