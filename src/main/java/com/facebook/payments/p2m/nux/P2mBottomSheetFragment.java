package com.facebook.payments.p2m.nux;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC43371vR;
import p000X.AbstractC43401vU;
import p000X.C0DX;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C273418w;
import p000X.C43411vV;
import p000X.InterfaceC44317Kuc;

/* loaded from: classes8.dex */
public final class P2mBottomSheetFragment extends SlidingSheetDialogFragment {
    public C1GB A00;
    public InterfaceC44317Kuc A01;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public boolean A02 = true;

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2002485288);
        super.onCreate(bundle);
        C0DX.A08(-476613710, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Window window2;
        int iA02 = C0DX.A02(-910856627);
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.getWindow() != null) {
            Dialog dialog2 = this.mDialog;
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.setBackgroundDrawable(AbstractC22352AkD.A06(0));
            }
            Dialog dialog3 = this.mDialog;
            if (dialog3 != null) {
                dialog3.setCanceledOnTouchOutside(this.A02);
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            AbstractC272018e.A05(49152);
            int iBHB = AbstractC165627oS.A0o(this.A03).BHB();
            AbstractC43371vR.A00(window, 9488);
            C43411vV.A02(window, 0);
            AbstractC43401vU.A03(window, iBHB);
        }
        Context context = getContext();
        C1GB c1gb = this.A00;
        if (c1gb == null) {
            c1gb = C26D.A00(AbstractC22357AkI.A0I(this)).A00;
        }
        LithoView lithoViewA01 = LithoView.A01(context, c1gb);
        C0DX.A08(-649828311, iA02);
        return lithoViewA01;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        InterfaceC44317Kuc interfaceC44317Kuc = this.A01;
        if (interfaceC44317Kuc != null) {
            interfaceC44317Kuc.onDismiss();
        }
    }
}
