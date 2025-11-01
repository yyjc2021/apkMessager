package com.facebook.messaging.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC272018e;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C43411vV;
import p000X.C5ET;
import p000X.DialogC39087Ify;

/* loaded from: classes3.dex */
public abstract class SlidingSheetDialogFragment extends AbstractC48312Ay {
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC39087Ify dialogC39087Ify = new DialogC39087Ify(getContext(), this, A0w());
        C5ET.A00(dialogC39087Ify);
        Window window = dialogC39087Ify.getWindow();
        if (window != null) {
            window.setGravity(87);
            window.setLayout(-1, -2);
        }
        return dialogC39087Ify;
    }

    public boolean A1R() {
        return false;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2003553143);
        super.onCreate(bundle);
        A0q(2, C01942._name_removed__res_0x7f1f04ec);
        C0DX.A08(592575010, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Context context;
        ApplicationInfo applicationInfo;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT < 35 || (context = getContext()) == null || (applicationInfo = context.getApplicationInfo()) == null || applicationInfo.targetSdkVersion < 35) {
            return;
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(requireContext(), 66203);
        Dialog dialog = this.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        C43411vV.A02(window, migColorScheme.BHB());
        AbstractC43401vU.A03(window, migColorScheme.BHB());
    }
}
