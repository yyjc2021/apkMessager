package com.facebook.bloks.messenger.bottomsheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC26051CPu;
import p000X.AbstractC47010Mad;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C22951AuO;
import p000X.C22961AuY;
import p000X.C24750yX;
import p000X.C36868Hed;
import p000X.DialogC36869Hee;
import p000X.OT7;

/* loaded from: classes9.dex */
public final class MSGBloksBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public OT7 A00;
    public int A02;
    public Bundle A04;
    public FbFrameLayout A05;
    public boolean A09;
    public int A01 = 100;
    public int A03 = 100;
    public boolean A06 = true;
    public boolean A07 = true;
    public boolean A08 = true;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() {
        FbFrameLayout fbFrameLayout = new FbFrameLayout(requireContext());
        this.A05 = fbFrameLayout;
        fbFrameLayout.setId(R.id._name_removed__res_0x7f0b0267);
        FbFrameLayout fbFrameLayout2 = this.A05;
        if (fbFrameLayout2 != null) {
            AbstractC22359AkK.A19(fbFrameLayout2);
            FbFrameLayout fbFrameLayout3 = this.A05;
            if (fbFrameLayout3 != null) {
                return fbFrameLayout3;
            }
        }
        C24750yX.A0O("fragmentContainer");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return this.A09 ? new C22951AuO(this.A03) : new C22961AuY(this.A02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(382663885);
        super.onCreate(bundle);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("MSG_BLOKS_BOTTOM_SHEET_BUNDLE_KEY");
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1229056652;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            this.A04 = (Bundle) parcelable;
            this.A02 = bundle.getInt("MSG_BLOKS_BOTTOM_SHEET_FIXED_HEIGHT_KEY");
            this.A09 = bundle.getBoolean("MSG_BLOKS_BOTTOM_SHEET_SHOULD_FIT_TO_CONTENT_KEY");
            this.A01 = bundle.getInt("MSG_BLOKS_BOTTOM_SHEET_DEFAULT_HEIGHT_KEY");
            this.A03 = bundle.getInt("MSG_BLOKS_BOTTOM_SHEET_FIT_TO_PEEK_HEIGHT_KEY");
            this.A06 = bundle.getBoolean("MSG_BLOKS_IS_CANCELLABLE_KEY");
            this.A07 = bundle.getBoolean("MSG_BLOKS_IS_DRAGGABLE_KEY");
            this.A08 = bundle.getBoolean("MSG_BLOKS_IS_HIDEABLE_KEY");
            getChildFragmentManager().A1J(new C36868Hed(this, 0));
            C0DX.A08(-1283898217, iA02);
        }
        Parcelable parcelable2 = requireArguments().getParcelable("MSG_BLOKS_BOTTOM_SHEET_BUNDLE_KEY");
        if (parcelable2 == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1777602256;
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A04 = (Bundle) parcelable2;
        this.A02 = requireArguments().getInt("MSG_BLOKS_BOTTOM_SHEET_FIXED_HEIGHT_KEY");
        this.A09 = requireArguments().getBoolean("MSG_BLOKS_BOTTOM_SHEET_SHOULD_FIT_TO_CONTENT_KEY");
        this.A01 = requireArguments().getInt("MSG_BLOKS_BOTTOM_SHEET_DEFAULT_HEIGHT_KEY");
        this.A03 = requireArguments().getInt("MSG_BLOKS_BOTTOM_SHEET_FIT_TO_PEEK_HEIGHT_KEY");
        this.A06 = requireArguments().getBoolean("MSG_BLOKS_IS_CANCELLABLE_KEY");
        this.A07 = requireArguments().getBoolean("MSG_BLOKS_IS_DRAGGABLE_KEY");
        bundle = requireArguments();
        this.A08 = bundle.getBoolean("MSG_BLOKS_IS_HIDEABLE_KEY");
        getChildFragmentManager().A1J(new C36868Hed(this, 0));
        C0DX.A08(-1283898217, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        OT7 ot7;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (!isAdded() || isStateSaved() || (ot7 = this.A00) == null) {
            return;
        }
        ot7.onDismiss();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        Bundle bundle2 = this.A04;
        if (bundle2 == null) {
            C24750yX.A0O("bloksBundle");
            throw C0RU.createAndThrow();
        }
        bundle.putBundle("MSG_BLOKS_BOTTOM_SHEET_BUNDLE_KEY", bundle2);
        bundle.putInt("MSG_BLOKS_BOTTOM_SHEET_FIXED_HEIGHT_KEY", this.A02);
        bundle.putBoolean("MSG_BLOKS_BOTTOM_SHEET_SHOULD_FIT_TO_CONTENT_KEY", this.A09);
        bundle.putInt("MSG_BLOKS_BOTTOM_SHEET_DEFAULT_HEIGHT_KEY", this.A01);
        bundle.putInt("MSG_BLOKS_BOTTOM_SHEET_FIT_TO_PEEK_HEIGHT_KEY", this.A03);
        bundle.putBoolean("MSG_BLOKS_IS_CANCELLABLE_KEY", this.A06);
        bundle.putBoolean("MSG_BLOKS_IS_DRAGGABLE_KEY", this.A07);
        bundle.putBoolean("MSG_BLOKS_IS_HIDEABLE_KEY", this.A08);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog instanceof DialogC36869Hee) {
            C24750yX.A0K(dialog, AbstractC22351AkC.A00(17));
            DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
            dialogC36869Hee.A06().A0I(this.A08);
            dialogC36869Hee.A06().A0O = this.A07;
            dialogC36869Hee.setCancelable(this.A06);
        }
        if (getChildFragmentManager().A0a("MSGBloksScreenFragment_default_screen_id") == null) {
            int i = this.A09 ? this.A01 : 100;
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            Bundle bundle2 = this.A04;
            if (bundle2 == null) {
                C24750yX.A0O("bloksBundle");
                throw C0RU.createAndThrow();
            }
            c0a7A0L.A0S(AbstractC47010Mad.A00(bundle2, i, true), "MSGBloksScreenFragment_default_screen_id", R.id._name_removed__res_0x7f0b0267);
            c0a7A0L.A0X("MSGBloksScreenFragment_default_screen_id");
            c0a7A0L.A06();
        }
    }
}
