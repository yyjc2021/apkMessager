package com.facebook.xapp.messaging.actiondrawer.listener.paidpartnership;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.C0DX;
import p000X.InterfaceC21908AcS;

/* loaded from: classes5.dex */
public final class PaidPartnershipFragment extends MigBottomSheetDialogFragment {
    public ThreadKey A00;
    public InterfaceC21908AcS A01;
    public boolean A02;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1187863745);
        super.onCreate(bundle);
        C0DX.A08(1290212467, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1367038153);
        super.onDestroy();
        C0DX.A08(177604750, iA02);
    }
}
