package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C066807l;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C26167CVp;
import p000X.C273418w;
import p000X.C29690Dwj;
import p000X.D0S;
import p000X.DGL;
import p000X.E3Y;
import p000X.InterfaceC50462OTv;
import p000X.THD;

/* loaded from: classes6.dex */
public final class EndOfTheRoadNoBackupsFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C26167CVp A00;
    public final C0K4 A01 = AnonymousClass016.A01(C29690Dwj.A01(this, 19));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C26167CVp c26167CVpA00 = D0S.A00(requireContext(), BaseFragment.A02(this, 164184), false);
        this.A00 = c26167CVpA00;
        Context contextRequireContext = requireContext();
        if (((C066807l) C273418w.A0D(c26167CVpA00.A03)).A00(contextRequireContext) && c26167CVpA00.A00 == null) {
            c26167CVpA00.A00 = (THD) AbstractC29061Hl.A04(contextRequireContext, c26167CVpA00.A01, 163940);
        }
        C26167CVp c26167CVp = this.A00;
        if (c26167CVp == null) {
            C24750yX.A0O("viewData");
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(c26167CVp.A07).A08("RESTORE_END_OF_ROAD_NO_BACKUPS_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C26167CVp c26167CVp = this.A00;
        if (c26167CVp == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, c26167CVp.A02, E3Y.A00(this, 40), 77);
    }
}
