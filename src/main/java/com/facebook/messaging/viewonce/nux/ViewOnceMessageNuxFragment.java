package com.facebook.messaging.viewonce.nux;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.nux.MigNuxBottomSheet;
import java.io.Serializable;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.C07260Aa;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EnumC93794aH;

/* loaded from: classes6.dex */
public final class ViewOnceMessageNuxFragment extends MigNuxBottomSheet {
    public final C273418w A00 = C273518x.A00(69337);

    public static final void A06(FbUserSession fbUserSession, ViewOnceMessageNuxFragment viewOnceMessageNuxFragment) {
        AbstractC22359AkK.A0W().A0D(viewOnceMessageNuxFragment.requireContext(), AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/1692866107948379?ref=ipl"), fbUserSession, EnumC93794aH.A0i);
        super.A0z();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z
    public void A0z() {
        Serializable serializable;
        Bundle bundle = this.mArguments;
        if (bundle != null && (serializable = bundle.getSerializable(AbstractC93724aA.A00(814))) != null) {
            C07260Aa.A04(serializable, 0);
            AbstractC22356AkH.A1S(serializable);
        }
        super.A0z();
    }
}
