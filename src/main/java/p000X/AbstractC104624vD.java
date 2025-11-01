package p000X;

import android.content.Context;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;

/* renamed from: X.4vD */
/* loaded from: classes4.dex */
public abstract class AbstractC104624vD {
    public static final C104674vK A00(Context context, C104494uz c104494uz, InterfaceC164807mn interfaceC164807mn, C104524v2 c104524v2, C104554v5 c104554v5, C104614vC c104614vC, InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro, InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro2, OZP ozp, EAO eao, C4D0 c4d0) {
        C24750yX.A0G(c104554v5, 3);
        PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = new PurchaseHistoryControllerCoro(c104494uz, c104524v2, inAppPurchasesPrefetchCacheCoro, c4d0);
        C104634vF c104634vF = new C104634vF(c104614vC, ozp);
        C104654vH c104654vH = new C104654vH(c104494uz, c104524v2, c104634vF, eao);
        C104664vI c104664vI = new C104664vI(inAppPurchasesPrefetchCacheCoro2, purchaseHistoryControllerCoro, c104654vH, c104634vF, eao, c4d0);
        return new C104674vK(context, c104494uz, interfaceC164807mn, c104524v2, c104554v5, c104664vI, purchaseHistoryControllerCoro, new QuoteControllerCoro(c104494uz, interfaceC164807mn, c104524v2, inAppPurchasesPrefetchCacheCoro2, inAppPurchasesPrefetchCacheCoro, c104664vI, purchaseHistoryControllerCoro, c104634vF, eao, c4d0), c104654vH, c104634vF, eao);
    }
}
