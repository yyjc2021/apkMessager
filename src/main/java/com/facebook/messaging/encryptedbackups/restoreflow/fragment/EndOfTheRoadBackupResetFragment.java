package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C26167CVp;
import p000X.C29690Dwj;
import p000X.D0S;
import p000X.D0U;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EndOfTheRoadBackupResetFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C26167CVp A00;
    public D0U A01;
    public final C0K4 A02 = AnonymousClass016.A01(C29690Dwj.A01(this, 16));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = (D0U) AbstractC272018e.A05(69401);
        C26167CVp c26167CVpA00 = D0S.A00(requireContext(), BaseFragment.A02(this, 164184), false);
        this.A00 = c26167CVpA00;
        AbstractC22356AkH.A0T(c26167CVpA00.A07).A08("RESTORE_END_OF_ROAD_TROUBLESHOOTING_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        C26167CVp c26167CVp = this.A00;
        if (c26167CVp == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(c26167CVp.A07).A08("RESTORE_END_OF_ROAD_TROUBLESHOOTING_BACK_BUTTON_CLICK");
        return false;
    }
}
