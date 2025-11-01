package com.facebook.messaging.aibot.aiplugins.subscriptions.dialog;

import android.os.Bundle;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22424AlO;
import p000X.C22532AnB;
import p000X.C22615AoZ;
import p000X.C22672ApY;
import p000X.C23118AxU;
import p000X.C24750yX;
import p000X.C4AO;
import p000X.CWT;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiSubscriptionsBottomSheetDialogFragment extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public LithoView A01;
    public CWT A02;
    public final C0K4 A03;

    public AiSubscriptionsBottomSheetDialogFragment() {
        C22424AlO c22424AlO = new C22424AlO(this, 9);
        C0K4 c0k4A00 = C22424AlO.A00(C0RG.A0C, new C22424AlO(this, 6), 7);
        this.A03 = AbstractC22352AkD.A0C(new C22424AlO(c0k4A00, 8), c22424AlO, new C22532AnB(29, null, c0k4A00), AbstractC93734aB.A1G(C23118AxU.class));
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-217851470);
        super.onDestroyView();
        this.A01 = null;
        this.A00 = null;
        CWT cwt = this.A02;
        if (cwt == null) {
            C24750yX.A0O("viewDataBridge");
            throw C0RU.createAndThrow();
        }
        C4AO c4ao = cwt.A00.A02.A00;
        if (c4ao != null) {
            c4ao.removeAllResultCallbacks();
        }
        C0DX.A08(609190340, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C23118AxU c23118AxU = (C23118AxU) this.A03.getValue();
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 3);
        C24750yX.A0G(c23118AxU, 2);
        CWT cwt = new CWT();
        cwt.A00 = c23118AxU;
        cwt.A01 = c22615AoZA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = cwt;
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b09c4);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 6);
    }
}
