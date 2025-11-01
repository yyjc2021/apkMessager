package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1iS */
/* loaded from: classes2.dex */
public final class C36841iS {
    public void A00(String str) {
        C272118f.A01(16535);
        if (((FbUserSessionImpl) C28681Ft.A00()).A04) {
            return;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Object objA01 = C272118f.A01(131141);
        if (objA01 == C02P.A0Q) {
            if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(2342160183222743132L)) {
                return;
            }
        } else if (objA01 != C02P.A0D) {
            return;
        }
        ((C1VQ) C272118f.A01(65939)).A00().execute(new Runnable() { // from class: X.1iU
            public static final String __redex_internal_original_name = "DgwInitProviderModule$$ExternalSyntheticLambda0";
            public final /* synthetic */ String A00;

            public /* synthetic */ RunnableC36861iU(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Set setA02;
                String str2 = str;
                try {
                    C02M.A07("DGWInitProviderModuleInit%s", str2, -1705088320);
                    ((C1VO) C272118f.A01(65938)).A01();
                    synchronized (AbstractC37401jS.class) {
                        setA02 = AbstractC37401jS.A00;
                        if (setA02 == null) {
                            setA02 = C272118f.A02(89);
                            AbstractC37401jS.A00 = setA02;
                        }
                    }
                    if (setA02 != null && !setA02.isEmpty()) {
                        Iterator it = setA02.iterator();
                        while (it.hasNext()) {
                            ((C47M) it.next()).C9D(str2);
                        }
                    }
                    C02M.A00(-696800187);
                } catch (Throwable th) {
                    C02M.A00(2089899205);
                    throw th;
                }
            }
        });
    }
}
