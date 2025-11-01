package com.facebook.messaging.fullscreendialog;

import android.R;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import com.google.common.base.Preconditions;
import p000X.AbstractC22361AkM;
import p000X.AbstractC40711qG;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C43411vV;
import p000X.C5ET;
import p000X.DialogC39089Ig0;
import p000X.ECF;
import p000X.EnumC40731qI;
import p000X.FZ6;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class FullScreenDialogFragment extends AbstractC48312Ay {
    public MigColorScheme A00;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        int i;
        FZ6 fz6;
        DialogC39089Ig0 dialogC39089Ig0 = new DialogC39089Ig0(getContext(), this, A0w());
        C5ET.A00(dialogC39089Ig0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            i = -1;
            fz6 = new FZ6();
            fz6.A01 = -1;
            fz6.A00 = -1;
        } else {
            int i2 = bundle2.getInt("arg_dialog_width", -1);
            int i3 = bundle2.getInt("arg_dialog_height", -1);
            i = bundle2.getInt("arg_window_anim_style_res_id", -1);
            fz6 = new FZ6();
            fz6.A01 = i2;
            fz6.A00 = i3;
        }
        fz6.A03 = dialogC39089Ig0;
        fz6.A02 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Dialog dialog = fz6.A03;
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        Preconditions.checkNotNull(window);
        window.setSoftInputMode(16);
        Dialog dialog2 = fz6.A03;
        Window window2 = dialog2.getWindow();
        Preconditions.checkNotNull(window2);
        WindowManager.LayoutParams attributes = window2.getAttributes();
        int i4 = fz6.A02;
        if (i4 == -1) {
            i4 = C01942._name_removed__res_0x7f1f0719;
        }
        attributes.windowAnimations = i4;
        attributes.flags |= R.attr.transcriptMode;
        Window window3 = dialog2.getWindow();
        Preconditions.checkNotNull(window3);
        window3.setAttributes(attributes);
        if (fz6.A01 != -1 && fz6.A00 != -1) {
            Window window4 = fz6.A03.getWindow();
            Preconditions.checkNotNull(window4);
            WindowManager.LayoutParams attributes2 = window4.getAttributes();
            ((ViewGroup.LayoutParams) attributes2).width = fz6.A01;
            ((ViewGroup.LayoutParams) attributes2).height = fz6.A00;
            attributes2.gravity = 83;
            window4.setAttributes(attributes2);
        }
        if (Build.VERSION.SDK_INT >= 35 && ECF.A09(this).getApplicationInfo().targetSdkVersion >= 35 && this.A00 != null && dialog.getWindow() != null) {
            Window window5 = dialog.getWindow();
            C24750yX.A0F(window5);
            MigColorScheme migColorScheme = this.A00;
            C24750yX.A0F(migColorScheme);
            C43411vV.A02(window5, migColorScheme.BHB());
            Window window6 = dialog.getWindow();
            C24750yX.A0F(window6);
            MigColorScheme migColorScheme2 = this.A00;
            C24750yX.A0F(migColorScheme2);
            AbstractC43401vU.A03(window6, migColorScheme2.BHB());
        }
        return dialog;
    }

    public MigColorScheme A1R() {
        return AbstractC22361AkM.A0V(this);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-130893758);
        super.onCreate(bundle);
        this.A00 = A1R();
        EnumC40731qI enumC40731qI = EnumC40731qI.A03;
        EnumC40731qI enumC40731qIA00 = AbstractC40711qG.A00(getContext());
        int i = C01942._name_removed__res_0x7f1f04e5;
        if (enumC40731qI == enumC40731qIA00) {
            i = C01942._name_removed__res_0x7f1f04ea;
        }
        A0q(2, i);
        C0DX.A08(1452549874, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MigColorScheme migColorScheme;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT < 35 || ECF.A09(this).getApplicationInfo().targetSdkVersion < 35 || (migColorScheme = this.A00) == null) {
            return;
        }
        C18P.A11(view, migColorScheme);
    }
}
