package com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C23081Awm;
import p000X.C24750yX;
import p000X.C26828CkD;
import p000X.C29054DmG;
import p000X.C29677DwW;
import p000X.C29687Dwg;

/* loaded from: classes6.dex */
public final class EbUpsellBsIntroFragment extends BaseFragment {
    public C23081Awm A00;
    public C26828CkD A01;

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        ((BaseFragment) this).A00 = fbUserSessionA0L;
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(this, 14);
        C29687Dwg c29687DwgA012 = C29687Dwg.A01(this, 15);
        C0K4 c0k4A00 = C29687Dwg.A00(C0RG.A0C, c29687DwgA01, 12);
        C23081Awm c23081Awm = (C23081Awm) AbstractC22358AkJ.A0w(C29687Dwg.A01(c0k4A00, 13), c29687DwgA012, C29677DwW.A00(c0k4A00, null, 17), AbstractC93734aB.A1G(C23081Awm.class));
        this.A00 = c23081Awm;
        this.A01 = new C26828CkD(this);
        if (c23081Awm == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        A1b();
        if (bundle == null) {
            c23081Awm.A03.A09("DEFAULT_EB_UPSELL_FACEPILE_IMPRESSION");
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C29054DmG.A04(this, null, AbstractC22355AkG.A0D(this), 37);
    }
}
