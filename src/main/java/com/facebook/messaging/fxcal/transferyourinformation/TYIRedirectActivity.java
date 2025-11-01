package com.facebook.messaging.fxcal.transferyourinformation;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import java.util.Collections;
import java.util.HashMap;
import p000X.AbstractC36438HSt;
import p000X.AbstractC76793hO;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C3K5;
import p000X.C49946O5f;
import p000X.EnumC44982LFw;
import p000X.HXU;
import p000X.KKF;
import p000X.L7U;
import p000X.L7Y;
import p000X.LFq;
import p000X.LG4;
import p000X.MJ6;
import p000X.MJA;

/* loaded from: classes8.dex */
public final class TYIRedirectActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        HXU.A00(this);
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        LFq lFq = LFq.A04;
        C49946O5f c49946O5fA0a = AbstractC36438HSt.A0a(L7U.A02(mja, mj6, EnumC44982LFw.A05, new CdsOpenScreenCallerDismissCallback(new KKF(this, 2)), num));
        Uri data = getIntent().getData();
        if (data == null) {
            throw AnonymousClass001.A0P(AbstractC76793hO.A00(170));
        }
        HashMap mapA01 = C3K5.A01(AbstractC93754aD.A0y("code", data.getQueryParameter("code"), C18N.A17("state", data.getQueryParameter("state"))));
        L7Y.A03(this, c49946O5fA0a, "com.bloks.www.fx.settings.tyi.oauth_loading_page", AnonymousClass001.A0t(), AnonymousClass001.A0w(), Collections.emptyMap(), mapA01);
    }
}
