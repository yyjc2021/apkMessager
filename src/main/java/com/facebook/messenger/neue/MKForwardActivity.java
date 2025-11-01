package com.facebook.messenger.neue;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import p000X.AbstractC36438HSt;
import p000X.C0C4;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C33651cP;
import p000X.C34367GKd;

/* loaded from: classes9.dex */
public class MKForwardActivity extends FbFragmentActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        C271918d c271918dA00 = C271918d.A00(82249);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0j, "messenger_me_tab");
        c271918dA00.get();
        FbUserSession fbUserSession = this.A00;
        Uri uriA04 = C0C4.A04(strLocaleSafe);
        C24750yX.A0H(fbUserSession, 0, uriA04);
        C34367GKd.A00(this, uriA04, fbUserSession, false);
        finish();
    }
}
