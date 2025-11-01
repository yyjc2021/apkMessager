package com.facebook.messaging.bubbles.dialogs;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionParams;
import p000X.AbstractC10200Or;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.GPT;

/* loaded from: classes7.dex */
public final class BubblePermissionAlertDialog extends ConfirmActionDialogFragment {
    public final C273418w A00 = C273518x.A00(82921);

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment
    public void A1S() {
        Context context = getContext();
        if (context != null) {
            C273418w.A0G(this.A00);
            AbstractC10200Or.A0B(context, GPT.A00(context));
        }
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-238846235);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            i = 1269433114;
        } else {
            ConfirmActionParams confirmActionParams = (ConfirmActionParams) bundle2.getParcelable("confirmActionParams");
            C24750yX.A0F(confirmActionParams);
            super.A00 = confirmActionParams;
            i = -1735124558;
        }
        C0DX.A08(i, iA02);
    }
}
