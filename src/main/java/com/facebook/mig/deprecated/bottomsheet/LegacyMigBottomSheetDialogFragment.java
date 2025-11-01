package com.facebook.mig.deprecated.bottomsheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36436HSr;
import p000X.AbstractC48312Ay;
import p000X.AbstractC50172Iv;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.DialogC36869Hee;
import p000X.DialogInterfaceOnShowListenerC42109Jvc;
import p000X.ECI;

/* loaded from: classes8.dex */
public class LegacyMigBottomSheetDialogFragment extends AbstractC48312Ay {
    public DialogInterface.OnDismissListener A00;
    public View A01;
    public C1GB A02;
    public MigColorScheme A03;
    public LithoView A04;
    public boolean A05;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC36869Hee dialogC36869Hee = new DialogC36869Hee(requireContext(), C01942._name_removed__res_0x7f1f01fc);
        if (this.A05) {
            dialogC36869Hee.setOnShowListener(new DialogInterfaceOnShowListenerC42109Jvc());
            dialogC36869Hee.A06().A0W = true;
        }
        return dialogC36869Hee;
    }

    public final void A1R(C1GB c1gb) {
        this.A02 = c1gb;
        LithoView lithoView = this.A04;
        if (lithoView != null) {
            ECI.A1N(c1gb, lithoView.A0A, lithoView);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-133430119);
        super.onCreate(bundle);
        if (this.A02 == null) {
            A10();
            i = -1131235419;
        } else {
            Bundle bundleRequireArguments = requireArguments();
            Parcelable parcelable = bundleRequireArguments.getParcelable("COLOR_SCHEME_ARG");
            if (parcelable == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-569766613, iA02);
                throw illegalStateExceptionA0O;
            }
            this.A03 = (MigColorScheme) parcelable;
            this.A05 = bundleRequireArguments.getBoolean("SKIP_COLLAPSED_STATE_ARG");
            i = -1332576853;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1239797360);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0385, false);
        C0DX.A08(516948437, iA02);
        return viewA0F;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-781856507);
        super.onDestroyView();
        this.A01 = null;
        this.A04 = null;
        C0DX.A08(846911875, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.A00;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = view.requireViewById(R.id._name_removed__res_0x7f0b09b7);
        LithoView lithoView = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b0ca1);
        lithoView.A11(this.A02);
        this.A04 = lithoView;
        float fA03 = AbstractC165627oS.A03(requireContext());
        float[] fArr = new float[8];
        fArr[0] = fA03;
        AbstractC22360AkL.A1U(fArr, fA03);
        AbstractC165637oT.A1U(fArr, 0.0f);
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme != null) {
            view.setBackground(AbstractC50172Iv.A06(fArr, migColorScheme.AlR()));
            View view2 = this.A01;
            if (view2 == null) {
                throw AnonymousClass001.A0O();
            }
            MigColorScheme migColorScheme2 = this.A03;
            if (migColorScheme2 != null) {
                view2.setBackground(AbstractC50172Iv.A05(AbstractC36436HSr.A09(AbstractC93744aC.A05(this)), migColorScheme2.AbF()));
                return;
            }
        }
        C24750yX.A0O("colorScheme");
        throw C0RU.createAndThrow();
    }
}
