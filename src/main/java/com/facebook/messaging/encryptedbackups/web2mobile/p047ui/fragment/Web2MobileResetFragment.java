package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC26372CcO;
import p000X.AbstractC93744aC;
import p000X.C06I;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22832AsQ;
import p000X.C24750yX;
import p000X.C26167CVp;
import p000X.C273418w;
import p000X.C27582Cy0;
import p000X.D0S;
import p000X.DGL;
import p000X.E3Z;
import p000X.EnumC25999CMt;

/* loaded from: classes6.dex */
public final class Web2MobileResetFragment extends BaseFragment {
    public C26167CVp A00;
    public C06I A01;
    public final C0K4 A02 = C22832AsQ.A00(C0RG.A0C, this, 9);

    public static final void A07(Web2MobileResetFragment web2MobileResetFragment) {
        Intent intentA00 = AbstractC26372CcO.A00(web2MobileResetFragment.requireContext(), EnumC25999CMt.A0g, false, false, true);
        C06I c06i = web2MobileResetFragment.A01;
        if (c06i == null) {
            C24750yX.A0O("secureContextHelper");
            throw C0RU.createAndThrow();
        }
        AbstractC22353AkE.A18(intentA00, web2MobileResetFragment, c06i.A06());
        FragmentActivity activity = web2MobileResetFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = AbstractC22359AkK.A0q();
        C26167CVp c26167CVpA00 = D0S.A00(requireContext(), BaseFragment.A02(this, 164184), true);
        this.A00 = c26167CVpA00;
        ((C27582Cy0) C273418w.A0D(c26167CVpA00.A06)).A01("WEB_EOTR_RESET_CH_MOBILE_IMPRESSION");
        C27582Cy0 c27582Cy0 = (C27582Cy0) C273418w.A0D(c26167CVpA00.A06);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27582Cy0.A01);
        long j = c27582Cy0.A00;
        AbstractC22359AkK.A1R(userFlowLoggerA0O, "PUSH_NOTIFICATION", j);
        AbstractC93744aC.A0O(c27582Cy0.A01).flowAnnotate(j, "experience", "WEB_EOTR");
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
        DGL.A00(this, c26167CVp.A02, E3Z.A00(this, 0), 82);
    }
}
