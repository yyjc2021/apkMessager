package p000X;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import com.facebook.orca.R;

/* loaded from: classes9.dex */
public final class LLB extends C09Z {
    public static final String __redex_internal_original_name = "SSLDialogFragment";
    public LLK A00;

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(requireActivity()).setTitle(R.string._name_removed__res_0x7f14006c).setMessage(R.string._name_removed__res_0x7f14006a).setPositiveButton(R.string._name_removed__res_0x7f14006b, DialogInterfaceOnClickListenerC48749NQv.A01(this, 5)).create();
        C24750yX.A0C(alertDialogCreate);
        return alertDialogCreate;
    }
}
