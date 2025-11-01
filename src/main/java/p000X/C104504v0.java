package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;

/* renamed from: X.4v0 */
/* loaded from: classes4.dex */
public final class C104504v0 {
    public final C104794vW A00;

    public C104504v0(Context context) {
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro;
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro2;
        C104794vW c104794vW;
        C24750yX.A0G(context, 1);
        C104494uz c104494uz = (C104494uz) AbstractC272018e.A05(83194);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36314262024495329L)) {
            C48046Msg c48046Msg = new C48046Msg();
            c104794vW = new C104794vW(c48046Msg.A00, Mg1.A00(c48046Msg));
        } else {
            AbstractC272018e.A05(68934);
            ComponentCallbacks2 componentCallbacks2 = (Activity) AnonymousClass039.A00(context, Activity.class);
            C1BN.A0A();
            C43081up c43081upA01 = (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314262021677249L) || !(componentCallbacks2 instanceof LifecycleOwner)) ? AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)) : AbstractC43061un.A00((LifecycleOwner) componentCallbacks2, AbstractC43031uk.A01());
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
            FbUserSession fbUserSession = C19p.A07;
            final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            C104524v2 c104524v2 = new C104524v2(context, (InterfaceC12540aG) C272118f.A01(16518), c104494uz);
            C104544v4 c104544v4 = new C104544v4();
            C104554v5 c104554v5 = (C104554v5) AbstractC272018e.A05(131221);
            if (c104494uz.A04()) {
                inAppPurchasesPrefetchCacheCoro = C7LV.A00;
            } else {
                inAppPurchasesPrefetchCacheCoro = (InAppPurchasesPrefetchCacheCoro) AbstractC29061Hl.A06(fbUserSessionA06, 131254);
                inAppPurchasesPrefetchCacheCoro.A01 = c104524v2;
                ((InAppPurchasesPrefetchCache) inAppPurchasesPrefetchCacheCoro).A00 = c104544v4;
            }
            if (c104494uz.A04()) {
                inAppPurchasesPrefetchCacheCoro2 = C7LU.A00;
            } else {
                inAppPurchasesPrefetchCacheCoro2 = (InAppPurchasesPrefetchCacheCoro) AbstractC29061Hl.A06(fbUserSessionA06, 131253);
                inAppPurchasesPrefetchCacheCoro2.A01 = c104524v2;
                ((InAppPurchasesPrefetchCache) inAppPurchasesPrefetchCacheCoro2).A00 = c104544v4;
            }
            c104794vW = new C104794vW(context, AbstractC104624vD.A00(context, c104494uz, c104544v4, c104524v2, c104554v5, new C104614vC(), inAppPurchasesPrefetchCacheCoro, inAppPurchasesPrefetchCacheCoro2, new OZP() { // from class: X.4v9
                @Override // p000X.OZP
                public final MZR AW6() {
                    return (MZR) AbstractC29061Hl.A06(fbUserSessionA06, 131854);
                }
            }, new C104594vA(context), c43081upA01));
        }
        this.A00 = c104794vW;
    }
}
