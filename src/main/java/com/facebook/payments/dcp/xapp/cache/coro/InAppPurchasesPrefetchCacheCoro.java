package com.facebook.payments.dcp.xapp.cache.coro;

import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC26547CfV;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C104524v2;
import p000X.C18O;
import p000X.C22471AmB;
import p000X.C28995Dkl;
import p000X.C2C4;
import p000X.C4D0;
import p000X.ECD;
import p000X.InterfaceC09350Kg;
import p000X.MJX;

/* loaded from: classes6.dex */
public abstract class InAppPurchasesPrefetchCacheCoro extends InAppPurchasesPrefetchCache {
    public ECD A00;

    /* JADX WARN: Removed duplicated region for block: B:40:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A00(InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(25, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(inAppPurchasesPrefetchCacheCoro, interfaceC09350Kg, 25);
            }
        }
        Object obj = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            ECD ecd = inAppPurchasesPrefetchCacheCoro.A00;
            if (ecd == null) {
                return null;
            }
            c28995Dkl.A01 = inAppPurchasesPrefetchCacheCoro;
            c28995Dkl.A00 = 1;
            Object objAAi = ecd.AAi(c28995Dkl);
            return objAAi == c0ay ? c0ay : objAAi;
        } catch (Exception e) {
            inAppPurchasesPrefetchCacheCoro.A02();
            throw e;
        }
    }

    public final void A03(Object obj, Function2 function2, C4D0 c4d0) {
        C104524v2 c104524v2 = this.A01;
        if (c104524v2 != null) {
            AbstractC26547CfV.A00(c104524v2, C0RG.A15, C18O.A0x(MJX.A0G.value, this.A03));
        }
        this.A02 = obj;
        this.A00 = new C2C4();
        AbstractC42681u7.A02(null, null, new C22471AmB(obj, function2, this, null, 21), c4d0, 3);
    }
}
