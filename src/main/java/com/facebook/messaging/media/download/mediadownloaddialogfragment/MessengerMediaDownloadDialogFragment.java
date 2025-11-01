package com.facebook.messaging.media.download.mediadownloaddialogfragment;

import android.os.Bundle;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import p000X.C0DX;
import p000X.ECF;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class MessengerMediaDownloadDialogFragment extends ConfirmActionDialogFragment {
    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2067187361);
        super.onCreate(bundle);
        G5D g5d = new G5D(getString(2132026257), getString(2132026255));
        g5d.A02 = getString(2132026254);
        g5d.A03 = getString(2132026256);
        ECF.A1S(this, g5d);
        C0DX.A08(624921187, iA02);
    }
}
