package com.facebook.messaging.search.edithistory;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22362AkN;
import p000X.AbstractC48312Ay;
import p000X.C09V;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C33889Fxe;
import p000X.C93784aG;
import p000X.DialogInterfaceC37358Hog;
import p000X.GUS;
import p000X.GUW;

/* loaded from: classes7.dex */
public final class SearchClearAllHistoryDialogFragment extends AbstractC48312Ay {
    public C33889Fxe A00;
    public MigColorScheme A01;
    public C93784aG A02;

    public SearchClearAllHistoryDialogFragment() {
        setRetainInstance(true);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String str;
        this.A01 = AbstractC22362AkN.A0k(this);
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        this.A02 = c93784aGA0l;
        if (c93784aGA0l == null) {
            str = "dialogBuilderFactory";
        } else {
            Context contextRequireContext = requireContext();
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme != null) {
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                c23061AwO.A0M(2132026037);
                c23061AwO.A05(2132026036);
                GUS.A02(c23061AwO, this, 81, 2132026035);
                c23061AwO.A0C(GUS.A00(this, 80), 2132026039);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                dialogInterfaceC37358HogA0L.setOnShowListener(new GUW(dialogInterfaceC37358HogA0L, this, 2));
                return dialogInterfaceC37358HogA0L;
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(664678183);
        super.onCreate(bundle);
        C0DX.A08(662503617, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog dialog;
        int iA02 = C0DX.A02(1065877441);
        if (this.mDialog != null) {
            C09V.A03(this);
            if (this.mRetainInstance && (dialog = this.mDialog) != null) {
                dialog.setDismissMessage(null);
            }
        }
        super.onDestroyView();
        C0DX.A08(602102903, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1560535707);
        super.onPause();
        A0z();
        C0DX.A08(-1861055801, iA02);
    }
}
