package com.facebook.messaging.readymadecontent.components;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22361AkM;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MimicryBottomSheetFragment extends MigBottomSheetDialogFragment {
    public DialogInterface.OnDismissListener A00;
    public View.OnClickListener A01;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2125216619);
        super.onCreate(bundle);
        this.overrideColorScheme = AbstractC22361AkM.A0W(this);
        C0DX.A08(-660689180, iA02);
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
}
