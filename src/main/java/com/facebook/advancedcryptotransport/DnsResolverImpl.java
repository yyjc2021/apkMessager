package com.facebook.advancedcryptotransport;

import com.facebook.simplejni.NativeHolder;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC54442bk;
import p000X.AbstractC63262tc;
import p000X.C02M;
import p000X.C1W7;
import p000X.C1X5;
import p000X.C24750yX;
import p000X.C54452bl;
import p000X.C54462bm;
import p000X.C62002rU;

/* loaded from: classes2.dex */
public class DnsResolverImpl {
    public static final DnsResolverImpl $redex_init_class = null;

    static {
        C1X5.A00();
    }

    public static void dnsResolveAsync(String str, NativeHolder nativeHolder, int i) {
        C02M.A05("dnsResolveAsync", -176517551);
        C54452bl c54452blA00 = AbstractC54442bk.A00();
        C24750yX.A0G(str, 0);
        List list = c54452blA00.A03;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC63262tc abstractC63262tc = ((C1W7) it.next()).A00;
                AbstractC63262tc.A02(abstractC63262tc, new C62002rU(str, abstractC63262tc, 0));
            }
        }
        new Thread(new C54462bm(str, nativeHolder, i)).start();
        C02M.A00(1508151821);
    }

    public static native void dnsResolveAsyncCompletionHandler(List list, int i, NativeHolder nativeHolder);
}
