package com.facebook.messaging.bubbles.dialogs;

import android.os.Bundle;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionParams;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes7.dex */
public final class NotificationPermissionAlertDialog extends ConfirmActionDialogFragment {
    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1335386620);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        C24750yX.A0F(bundle2);
        ConfirmActionParams confirmActionParams = (ConfirmActionParams) bundle2.getParcelable("confirmActionParams");
        C24750yX.A0F(confirmActionParams);
        this.A00 = confirmActionParams;
        C0DX.A08(-182937562, iA02);
    }
}
