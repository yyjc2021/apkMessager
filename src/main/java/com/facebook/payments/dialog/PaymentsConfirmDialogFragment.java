package com.facebook.payments.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionParams;
import p000X.C0DX;
import p000X.C18N;
import p000X.EK2;
import p000X.G5D;
import p000X.HQK;

/* loaded from: classes7.dex */
public class PaymentsConfirmDialogFragment extends ConfirmActionDialogFragment {
    public HQK A00;

    @Deprecated
    public static PaymentsConfirmDialogFragment A06(String str, String str2, String str3, String str4) {
        G5D g5d = new G5D(str, str3);
        g5d.A03 = str2;
        g5d.A04 = str4;
        g5d.A05 = true;
        ConfirmActionParams confirmActionParams = new ConfirmActionParams(g5d);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("confirm_action_params", confirmActionParams);
        bundleA0G.putBoolean("is_cancelable_extra", true);
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragment = new PaymentsConfirmDialogFragment();
        paymentsConfirmDialogFragment.setArguments(bundleA0G);
        return paymentsConfirmDialogFragment;
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        boolean z = requireArguments().getBoolean("is_cancelable_extra");
        dialogA0y.setCanceledOnTouchOutside(z);
        dialogA0y.setCancelable(z);
        if (!z) {
            dialogA0y.setOnKeyListener(new EK2(this, 2));
        }
        return dialogA0y;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        HQK hqk = this.A00;
        if (hqk != null) {
            hqk.BtE();
        }
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1231048786);
        super.onCreate(bundle);
        super.A00 = (ConfirmActionParams) requireArguments().getParcelable("confirm_action_params");
        C0DX.A08(216511596, iA02);
    }
}
