package com.facebook.messaging.highlightstab.xsharelibraries.composer.common;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.HighlightsTabComposerBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.LithoAwareNestedScrollView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22950AuN;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0LR;
import p000X.C0RU;
import p000X.C137236bs;
import p000X.C145196qB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C33291be;
import p000X.C33331bj;
import p000X.CHI;
import p000X.D20;
import p000X.DialogC36869Hee;
import p000X.DialogC39306Ime;
import p000X.DialogInterfaceOnShowListenerC22880AtC;

/* loaded from: classes6.dex */
public abstract class BaseHTBottomSheetDialogFragment extends AbstractC48312Ay implements C0LR {
    public static final C33331bj A05;
    public MigColorScheme A00;
    public BottomSheetBehavior A01;
    public boolean A02;
    public boolean A03;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);

    static {
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01942._name_removed__res_0x7f1f01c2);
        A05 = AbstractC22359AkK.A0S(c33291beA0Z, C01942._name_removed__res_0x7f1f01c1);
    }

    public static final void A06(BaseHTBottomSheetDialogFragment baseHTBottomSheetDialogFragment, boolean z) {
        if (z) {
            super.A10();
        } else {
            super.A0z();
        }
    }

    private final boolean A08(boolean z) {
        Dialog dialog = this.mDialog;
        if (dialog instanceof DialogC36869Hee) {
            C24750yX.A0K(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
            if (A1R().A0R && dialogC36869Hee.A07) {
                if (A1R().A0G == 5) {
                    A06(this, z);
                    return true;
                }
                A1R().A0G(new CHI(0, this, z));
                A1R().A0B(5);
                return true;
            }
        }
        return false;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public final Dialog A0y(Bundle bundle) {
        MigColorScheme migColorSchemeA0o = this.A00;
        if (migColorSchemeA0o == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
        }
        DialogC39306Ime dialogC39306Ime = new DialogC39306Ime(requireContext(), this, AbstractC22359AkK.A02(A05, migColorSchemeA0o));
        BottomSheetBehavior bottomSheetBehaviorA06 = dialogC39306Ime.A06();
        C24750yX.A0G(bottomSheetBehaviorA06, 0);
        this.A01 = bottomSheetBehaviorA06;
        A1R().A0F = -1;
        A1R().A0H(true);
        A1R().A0D((int) (AbstractC22950AuN.A00(requireContext()) * (70.0f / 100.0f)), false);
        if (this.A02) {
            dialogC39306Ime.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(this, 0));
            A1R().A0W = true;
        }
        A1R().A0B = -1;
        return dialogC39306Ime;
    }

    @Override // p000X.C09Z
    public void A0z() {
        if (!isAdded() || isStateSaved() || A08(false)) {
            return;
        }
        super.A0z();
    }

    @Override // p000X.C09Z
    public void A10() {
        if (!isAdded() || isStateSaved() || A08(true)) {
            return;
        }
        super.A10();
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1O() {
        return true;
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1P() {
        return true;
    }

    public final BottomSheetBehavior A1R() {
        BottomSheetBehavior bottomSheetBehavior = this.A01;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        C24750yX.A0O("bottomSheetBehavior");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-373574508);
        super.onCreate(bundle);
        if (bundle != null) {
            this.A00 = (MigColorScheme) bundle.getParcelable("OVERRIDE_COLOR_SCHEME_KEY");
            this.A02 = bundle.getBoolean("SKIP_COLLAPSED_STATE_KEY");
            this.A03 = bundle.getBoolean("ADD_NESTED_SCROLL_CONTAINER_KEY");
        }
        C0DX.A08(1134167148, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1746576239);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0287, viewGroup, false);
        if (this.A03) {
            float f = NestedScrollView.A0T;
            LithoAwareNestedScrollView lithoAwareNestedScrollView = new LithoAwareNestedScrollView(layoutInflater.getContext(), null);
            lithoAwareNestedScrollView.addView(viewInflate);
            viewInflate = lithoAwareNestedScrollView;
        } else {
            C24750yX.A0F(viewInflate);
        }
        C0DX.A08(150290231, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("OVERRIDE_COLOR_SCHEME_KEY", this.A00);
        bundle.putBoolean("SKIP_COLLAPSED_STATE_KEY", this.A02);
        bundle.putBoolean("ADD_NESTED_SCROLL_CONTAINER_KEY", this.A03);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int i;
        Window window;
        int iA02 = C0DX.A02(1140169887);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            i = 427710927;
        } else {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                i = -443781202;
            } else {
                attributes.dimAmount = 0.0f;
                attributes.flags |= 2;
                window.setAttributes(attributes);
                i = 1189714915;
            }
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialogA0o = A0o();
        MigColorScheme migColorSchemeA0o = this.A00;
        if (migColorSchemeA0o == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
        }
        C24750yX.A0G(migColorSchemeA0o, 1);
        Window window = dialogA0o.getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        D20.A00(window, migColorSchemeA0o);
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b09fa);
        if (viewFindViewById != null) {
            viewFindViewById.getLayoutParams().height = -1;
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b058b);
        HighlightsTabComposerBottomSheetFragment highlightsTabComposerBottomSheetFragment = (HighlightsTabComposerBottomSheetFragment) this;
        highlightsTabComposerBottomSheetFragment.A01 = new C137236bs(highlightsTabComposerBottomSheetFragment.requireContext());
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(highlightsTabComposerBottomSheetFragment);
        lithoViewA0Q.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        highlightsTabComposerBottomSheetFragment.A00 = lithoViewA0Q;
        C137236bs c137236bs = highlightsTabComposerBottomSheetFragment.A01;
        if (c137236bs == null) {
            C24750yX.A0O("composerContext");
            throw C0RU.createAndThrow();
        }
        C145196qB c145196qB = new C145196qB(c137236bs);
        c145196qB.setOrientation(1);
        c145196qB.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        c145196qB.addView(lithoViewA0Q);
        viewGroup.addView(c145196qB);
    }
}
