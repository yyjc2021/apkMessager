package com.facebook.messaging.publicchats.broadcastchats.join;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC93724aA;
import p000X.C0DX;
import p000X.C179708cY;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27777D3q;

/* loaded from: classes6.dex */
public final class DiscoverablePublicBroadcastChatJoinNuxFragment extends MigBottomSheetDialogFragment {
    public static final C27777D3q A02 = new C27777D3q();
    public boolean A00 = true;
    public final C273418w A01 = C273518x.A00(68129);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1006749264);
        super.onCreate(bundle);
        A1Z(true);
        C0DX.A08(18803615, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-457537671);
        ((C179708cY) C273418w.A0D(this.A01)).A0B(AbstractC93724aA.A00(1595));
        super.onDestroy();
        C0DX.A08(-262800412, iA02);
    }
}
