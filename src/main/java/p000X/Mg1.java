package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Mg1 {
    public static final NvA A00(C48046Msg c48046Msg) {
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro;
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro2;
        C104634vF c104634vF = new C104634vF(new C104614vC(), new Nv5(c48046Msg));
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        Context context = c48046Msg.A00;
        C47944Mqv c47944Mqv = c48046Msg.A02;
        C104494uz c104494uz = c47944Mqv.A01;
        C104524v2 c104524v2 = new C104524v2(context, interfaceC12540aGA0K, c104494uz);
        C104544v4 c104544v4 = c47944Mqv.A00;
        FbUserSession fbUserSession = c48046Msg.A01;
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        C4JT c4jt = (C4JT) AbstractC29061Hl.A06(fbUserSession, 16586);
        C24750yX.A0G(c4jt, 2);
        NvJ nvJ = new NvJ();
        nvJ.A01 = str;
        nvJ.A00 = c4jt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C104654vH c104654vH = new C104654vH(c104494uz, c104524v2, c104634vF, nvJ);
        C24750yX.A0G(fbUserSession, 0);
        if (c104494uz.A04()) {
            inAppPurchasesPrefetchCacheCoro = C7LV.A00;
        } else {
            inAppPurchasesPrefetchCacheCoro = (InAppPurchasesPrefetchCacheCoro) C1C7.A05(fbUserSession, 131254);
            C24750yX.A0G(c104544v4, 0);
            ((InAppPurchasesPrefetchCache) inAppPurchasesPrefetchCacheCoro).A00 = c104544v4;
        }
        Integer num = C0RG.A00;
        PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = new PurchaseHistoryControllerCoro(c104494uz, c104524v2, inAppPurchasesPrefetchCacheCoro, AbstractC43031uk.A06(num));
        if (c104494uz.A04()) {
            inAppPurchasesPrefetchCacheCoro2 = C7LU.A00;
        } else {
            inAppPurchasesPrefetchCacheCoro2 = (InAppPurchasesPrefetchCacheCoro) C1C7.A05(fbUserSession, 131253);
            C24750yX.A0G(c104544v4, 0);
            ((InAppPurchasesPrefetchCache) inAppPurchasesPrefetchCacheCoro2).A00 = c104544v4;
        }
        C104664vI c104664vI = new C104664vI(inAppPurchasesPrefetchCacheCoro2, purchaseHistoryControllerCoro, c104654vH, c104634vF, nvJ, AbstractC43031uk.A06(num));
        C104674vK c104674vK = new C104674vK(context, c104494uz, c104544v4, c104524v2, (C104554v5) AbstractC272018e.A05(131221), c104664vI, purchaseHistoryControllerCoro, new QuoteControllerCoro(c104494uz, c104544v4, c104524v2, inAppPurchasesPrefetchCacheCoro2, inAppPurchasesPrefetchCacheCoro, c104664vI, purchaseHistoryControllerCoro, c104634vF, nvJ, AbstractC43031uk.A06(num)), c104654vH, c104634vF, nvJ);
        NvA nvA = new NvA();
        nvA.A00 = c48046Msg;
        nvA.A01 = c104674vK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nvA;
    }
}
