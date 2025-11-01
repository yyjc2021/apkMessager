package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner;
import redex.C$StoreFenceHelper;

/* renamed from: X.MeP, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47216MeP {
    public static BusinessInboxOrdersUpsellBanner A00(Context context, FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE) {
        C18Q.A0W(context, interfaceC165037nE, fbUserSession);
        BusinessInboxOrdersUpsellBanner businessInboxOrdersUpsellBanner = new BusinessInboxOrdersUpsellBanner();
        businessInboxOrdersUpsellBanner.A00 = context;
        businessInboxOrdersUpsellBanner.A03 = interfaceC165037nE;
        businessInboxOrdersUpsellBanner.A01 = fbUserSession;
        businessInboxOrdersUpsellBanner.A02 = C273318u.A00(82279);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return businessInboxOrdersUpsellBanner;
    }
}
