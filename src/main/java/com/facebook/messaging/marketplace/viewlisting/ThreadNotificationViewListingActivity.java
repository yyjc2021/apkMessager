package com.facebook.messaging.marketplace.viewlisting;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import p000X.AbstractC187008qz;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C28231Dh;
import p000X.C32846FdE;
import p000X.C62112rg;
import p000X.HRL;
import p000X.InterfaceC55562e3;

/* loaded from: classes7.dex */
public final class ThreadNotificationViewListingActivity extends FbFragmentActivity implements HRL, InterfaceC55562e3 {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws NumberFormatException {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A00 = fbUserSessionA0B;
        C24750yX.A0F(fbUserSessionA0B);
        String stringExtra = getIntent().getStringExtra("marketplace_for_sale_item_id");
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), AbstractC93724aA.A00(90));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("surface", "NOTIFICATION");
            c62112rgA0A.A7f(AbstractC93724aA.A00(10), "MARKETPLACE_NOTIF_VIEW_LISTING_ACTION");
            c62112rgA0A.Beo();
        }
        ((C32846FdE) C28231Dh.A01(this, 99756)).A00(this, fbUserSessionA0B, stringExtra == null ? "https://www.facebook.com/marketplace/" : StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/marketplace/item/%s/?referralSurface=%s&referralCode=%s", stringExtra, "NOTIFICATION", C18N.A0g(), "NOTIFICATION"));
    }
}
