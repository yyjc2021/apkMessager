package com.facebook.messaging.authapplock.setting;

import android.os.Bundle;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import p000X.AbstractC165607oQ;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C273318u;
import p000X.C273418w;
import p000X.ECF;
import p000X.FKF;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class SendToSettingsDialogFragment extends ConfirmActionDialogFragment {
    public final C273418w A00 = C273318u.A00(101069);

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(170013252);
        super.onCreate(bundle);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        String string = getString(2132026105);
        c0m4A0I.get();
        G5D g5d = new G5D(string, getString(2132026103));
        c0m4A0I.get();
        g5d.A02 = getString(2132026102);
        c0m4A0I.get();
        g5d.A03 = getString(2132026104);
        g5d.A01 = FKF.NORMAL;
        ECF.A1S(this, g5d);
        C0DX.A08(388664141, iA02);
    }
}
