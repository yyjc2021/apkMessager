package p000X;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F0i extends F0p {
    public static final String __redex_internal_original_name = "AddressPickerLocationSearchResultsWrapperFragment";
    public LithoView A00;
    public C33731Fug A01;
    public View A02;
    public FbUserSession A03;
    public boolean A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    @Override // p000X.F0p, p000X.AbstractC51642Owp, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A04 = requireArguments().getBoolean(AbstractC22351AkC.A00(10), false);
        this.A03 = C18P.A0L(this);
    }

    @Override // p000X.AbstractC51642Owp, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(486356876);
        C24750yX.A0G(layoutInflater, 0);
        LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
        this.A00 = lithoView;
        lithoView.setTag("online_location_view");
        this.A02 = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0651, viewGroup, false);
        float f = NestedScrollView.A0T;
        NestedScrollView nestedScrollView = new NestedScrollView(requireContext(), null);
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        AbstractC22359AkK.A19(linearLayout);
        LithoView lithoView2 = this.A00;
        if (lithoView2 == null) {
            str = "lithoView";
        } else {
            linearLayout.addView(lithoView2);
            View view = this.A02;
            if (view != null) {
                linearLayout.addView(view);
                nestedScrollView.addView(linearLayout);
                C0DX.A08(1942170530, iA02);
                return nestedScrollView;
            }
            str = "searchResultsView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC51642Owp, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            FbUserSession fbUserSession = this.A03;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
                boolean z = this.A04;
                C33731Fug c33731Fug = this.A01;
                if (c33731Fug == null) {
                    str = "onlineLocationComponentListener";
                } else {
                    C24750yX.A0G(migColorSchemeA0o, 2);
                    C24343BeG c24343BeG = new C24343BeG();
                    c24343BeG.A00 = fbUserSession;
                    c24343BeG.A02 = migColorSchemeA0o;
                    c24343BeG.A03 = z;
                    c24343BeG.A01 = c33731Fug;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24343BeG);
                    View view2 = this.A02;
                    if (view2 != null) {
                        super.onViewCreated(view2, bundle);
                        return;
                    }
                    str = "searchResultsView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
