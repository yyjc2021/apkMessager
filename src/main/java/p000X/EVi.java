package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.CustomRelativeLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVi extends C62082rd {
    public static final String __redex_internal_original_name = "MessengerBubblesNavigationFragment";
    public FbUserSession A00;
    public FYa A01;
    public final C273418w A02 = C273518x.A00(82835);

    public static final void A01(EVi eVi) {
        CharSequence charSequenceA00;
        LithoView lithoView;
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(eVi);
        if (((BubblesSettingsManager) C272118f.A01(98885)).A00() == 2) {
            charSequenceA00 = eVi.getString(2132023267);
        } else {
            C0DK c0dkA0H = AbstractC165637oT.A0H(eVi.requireContext());
            c0dkA0H.A03(eVi.getString(2132019429));
            c0dkA0H.A04(eVi.getString(2132034708), "[[turn on]]", new Object[]{new C22580Anz(eVi, migColorSchemeA0V, 6)}, 33);
            charSequenceA00 = c0dkA0H.A00();
        }
        CharSequence charSequence = charSequenceA00;
        FbUserSession fbUserSession = eVi.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C49332Fj c49332Fj = new C49332Fj(new C22557Anc(eVi, 35));
        C18O.A1L(migColorSchemeA0V, 2, charSequence);
        C31897EvO c31897EvO = new C31897EvO();
        c31897EvO.A00 = fbUserSession;
        c31897EvO.A02 = migColorSchemeA0V;
        c31897EvO.A03 = charSequence;
        c31897EvO.A01 = c49332Fj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FYa fYa = eVi.A01;
        if (fYa == null || (lithoView = fYa.A02) == null) {
            return;
        }
        lithoView.A11(c31897EvO);
    }

    public static final void A02(EVi eVi) {
        LithoView lithoView;
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(eVi);
        FbUserSession fbUserSession = eVi.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        GwU gwUA00 = GwU.A00(eVi, 5);
        C24750yX.A0G(migColorSchemeA0V, 2);
        C24181Bbe c24181Bbe = new C24181Bbe();
        c24181Bbe.A00 = fbUserSession;
        c24181Bbe.A01 = migColorSchemeA0V;
        c24181Bbe.A02 = gwUA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FYa fYa = eVi.A01;
        if (fYa == null || (lithoView = fYa.A03) == null) {
            return;
        }
        lithoView.A11(c24181Bbe);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        GwR.A00(this, ECI.A0a(), 0);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof C667430c) {
            ((C667430c) fragment).A0A = new F0e(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1357573274);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        LithoView lithoView = new LithoView(contextRequireContext, (AttributeSet) null);
        lithoView.setId(R.id._name_removed__res_0x7f0b0e3b);
        LithoView lithoView2 = new LithoView(contextRequireContext, (AttributeSet) null);
        lithoView2.setId(R.id._name_removed__res_0x7f0b0e39);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        lithoView2.setLayoutParams(layoutParams);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(contextRequireContext);
        customLinearLayout.setBackgroundResource(C01872._name_removed__res_0x7f180003);
        customLinearLayout.setOrientation(1);
        customLinearLayout.addView(lithoView);
        CustomRelativeLayout customRelativeLayout = new CustomRelativeLayout(contextRequireContext);
        customRelativeLayout.setBackgroundResource(C01872._name_removed__res_0x7f180003);
        CustomFrameLayout customFrameLayout = new CustomFrameLayout(contextRequireContext);
        customFrameLayout.setId(R.id._name_removed__res_0x7f0b0e3a);
        customFrameLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        customRelativeLayout.addView(customFrameLayout);
        customRelativeLayout.addView(lithoView2);
        customRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        customLinearLayout.addView(customRelativeLayout);
        FYa fYa = new FYa();
        fYa.A01 = customLinearLayout;
        fYa.A03 = lithoView;
        fYa.A00 = R.id._name_removed__res_0x7f0b0e3a;
        fYa.A02 = lithoView2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = fYa;
        C0DX.A08(428652693, iA02);
        return customLinearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1157409140);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1748035281, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A02(this);
        C667430c c667430c = new C667430c();
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        FYa fYa = this.A01;
        if (fYa != null) {
            c0a7A0L.A0S(c667430c, "inbox", fYa.A00);
            c0a7A0L.A06();
        }
        A01(this);
    }
}
