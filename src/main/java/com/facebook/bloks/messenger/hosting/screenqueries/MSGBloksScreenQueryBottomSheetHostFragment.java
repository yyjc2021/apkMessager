package com.facebook.bloks.messenger.hosting.screenqueries;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC26051CPu;
import p000X.AbstractC44813L6s;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C36868Hed;
import p000X.C44969LEu;
import p000X.DialogC36869Hee;
import p000X.L72;

/* loaded from: classes9.dex */
public final class MSGBloksScreenQueryBottomSheetHostFragment extends BaseMigBottomSheetDialogFragment {
    public ViewGroup A00;
    public LithoView A01;
    public boolean A02;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.A00 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(R.id._name_removed__res_0x7f0b0267);
        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(this.A00);
        linearLayout.addView(frameLayout2);
        return linearLayout;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(100);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public void A1W() {
        if (isAdded()) {
            Fragment fragment = (Fragment) AbstractC44813L6s.A0W(getChildFragmentManager());
            if (fragment instanceof C44969LEu) {
                C44969LEu c44969LEu = (C44969LEu) fragment;
                Fragment fragment2 = c44969LEu.mParentFragment;
                if ((fragment2 instanceof MSGBloksScreenQueryBottomSheetHostFragment) && fragment2 != null && fragment2.getChildFragmentManager().A0T() == 1) {
                    Fragment fragment3 = c44969LEu.mParentFragment;
                    if ((fragment3 instanceof MSGBloksScreenQueryBottomSheetHostFragment) && fragment3 != null && C44969LEu.A02(c44969LEu, new L72(fragment3, 18))) {
                        return;
                    }
                }
            }
            if (getChildFragmentManager().A0T() > 1) {
                getChildFragmentManager().A0v();
                return;
            }
        }
        A10();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public void A1X() {
        if (isAdded()) {
            Fragment fragment = (Fragment) AbstractC44813L6s.A0W(getChildFragmentManager());
            if (fragment instanceof C44969LEu) {
                C44969LEu.A02((C44969LEu) fragment, null);
            }
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public boolean A1a() {
        return true;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public boolean A1b() {
        return AbstractC44813L6s.A0W(this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()) instanceof C44969LEu;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(1850703090);
        super.onCreate(bundle);
        if (bundle == null || getChildFragmentManager().A0T() != 0) {
            getChildFragmentManager().A1J(new C36868Hed(this, 1));
            i = 565910830;
        } else {
            this.A02 = true;
            A10();
            i = -1014614547;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2136584119);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setOnKeyListener(null);
        }
        super.onDestroyView();
        this.A00 = null;
        this.A01 = null;
        C0DX.A08(1758299817, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A02) {
            return;
        }
        Dialog dialog = this.mDialog;
        if (dialog instanceof DialogC36869Hee) {
            C24750yX.A0K(dialog, AbstractC22351AkC.A00(17));
            DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
            dialogC36869Hee.A07 = true;
            dialogC36869Hee.setCancelable(true);
        }
        if (getChildFragmentManager().A0T() == 0) {
            Bundle bundleRequireArguments = requireArguments();
            String str = this.mTag;
            C44969LEu c44969LEu = new C44969LEu();
            c44969LEu.setArguments(bundleRequireArguments);
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0S(c44969LEu, str, R.id._name_removed__res_0x7f0b0267);
            c0a7A0L.A0X(str);
            c0a7A0L.A06();
        }
    }
}
