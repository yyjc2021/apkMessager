package com.facebook.quickpromotion.sdk.fetcher.ondemand;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BSM;
import p000X.BTO;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22550AnU;
import p000X.C22797Arp;
import p000X.C26125CSw;
import p000X.C27187CqI;
import p000X.C27317CsX;
import p000X.C28989Dkf;
import p000X.C29053DmF;
import p000X.C2C4;
import p000X.ECD;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50469OUg;
import p000X.InterfaceC50847OfJ;
import p000X.MPM;
import p000X.U0N;

/* loaded from: classes6.dex */
public final class OnDemandSurfaceTriggerCache {
    public boolean A02;
    public long A03;
    public final BTO A05;
    public final C27317CsX A06;
    public final InterfaceC50469OUg A07;
    public final String A08;
    public ImmutableList A00 = ImmutableList.m410of();
    public final ArrayList A04 = AnonymousClass001.A0t();
    public Integer A01 = C0RG.A00;

    public OnDemandSurfaceTriggerCache(BTO bto, C27317CsX c27317CsX, InterfaceC50469OUg interfaceC50469OUg, String str) {
        this.A05 = bto;
        this.A07 = interfaceC50469OUg;
        this.A06 = c27317CsX;
        this.A08 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MPM mpm, OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache, InterfaceC50469OUg interfaceC50469OUg, Object obj, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        boolean z2;
        C28989Dkf c28989Dkf;
        Object objA0u;
        InterfaceC50469OUg interfaceC50469OUg2;
        OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache2 = onDemandSurfaceTriggerCache;
        Object obj2 = obj;
        if (interfaceC09350Kg instanceof C28989Dkf) {
            z2 = ((C28989Dkf) interfaceC09350Kg).f1413$t == 1;
        }
        if (z2) {
            c28989Dkf = (C28989Dkf) interfaceC09350Kg;
            int i = c28989Dkf.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28989Dkf.A00 = i - Integer.MIN_VALUE;
            } else {
                c28989Dkf = new C28989Dkf(onDemandSurfaceTriggerCache2, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c28989Dkf.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c28989Dkf.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C26125CSw c26125CSw = onDemandSurfaceTriggerCache2.A06.A03;
                String str = onDemandSurfaceTriggerCache2.A08;
                c28989Dkf.A01 = onDemandSurfaceTriggerCache2;
                c28989Dkf.A02 = obj;
                c28989Dkf.A03 = mpm;
                c28989Dkf.A04 = interfaceC50469OUg;
                c28989Dkf.A06 = z;
                c28989Dkf.A00 = 1;
                objA00 = AbstractC42681u7.A00(c28989Dkf, AbstractC93754aD.A10().getCoroutineContext(), new C22550AnU(c26125CSw, str, null, 44));
                interfaceC50469OUg = interfaceC50469OUg;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                z = c28989Dkf.A06;
                Object obj3 = c28989Dkf.A04;
                mpm = (MPM) c28989Dkf.A03;
                obj2 = c28989Dkf.A02;
                onDemandSurfaceTriggerCache2 = (OnDemandSurfaceTriggerCache) c28989Dkf.A01;
                C0AX.A01(objA00);
                interfaceC50469OUg = obj3;
            }
            objA0u = (BSM) objA00;
            interfaceC50469OUg2 = interfaceC50469OUg;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
            interfaceC50469OUg2 = interfaceC50469OUg;
        }
        if (C0AW.A00(objA0u) != null) {
            onDemandSurfaceTriggerCache2.A06.A00.DBI("OnDemandSurfaceTriggerCache", AbstractC10760Rg.A0Z("Error deserializing for stash key ", onDemandSurfaceTriggerCache2.A08));
        }
        if (!(objA0u instanceof C0AK)) {
            BSM bsm = (BSM) objA0u;
            onDemandSurfaceTriggerCache2.A03 = bsm.A00;
            C27187CqI c27187CqI = (C27187CqI) bsm.A01;
            onDemandSurfaceTriggerCache2.A00 = c27187CqI != null ? c27187CqI.A00 : ImmutableList.m410of();
        }
        synchronized (onDemandSurfaceTriggerCache2) {
            onDemandSurfaceTriggerCache2.A01 = C0RG.A0C;
            if (A02(onDemandSurfaceTriggerCache2, z)) {
                onDemandSurfaceTriggerCache2.A02 = true;
                AbstractC42681u7.A02(null, null, new C22797Arp(onDemandSurfaceTriggerCache2, mpm, obj2, interfaceC50469OUg2, null, 6, z), mpm.A00, 3);
            } else {
                ArrayList arrayList = onDemandSurfaceTriggerCache2.A04;
                Iterator itA0z = C18N.A0z(arrayList);
                while (itA0z.hasNext()) {
                    ((C2C4) ((ECD) C18N.A0o(itA0z))).A0U(onDemandSurfaceTriggerCache2.A00);
                }
                arrayList.clear();
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache, InterfaceC50469OUg interfaceC50469OUg, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        U0N u0n;
        Object objA0u;
        Object obj;
        long jNow;
        Object objA0u2;
        C0Es c0Es;
        Throwable thA00;
        if (interfaceC09350Kg instanceof U0N) {
            z = ((U0N) interfaceC09350Kg).f3461$t == 0;
        }
        if (z) {
            u0n = (U0N) interfaceC09350Kg;
            int i = u0n.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0n.A00 = i - Integer.MIN_VALUE;
            } else {
                u0n = new U0N(onDemandSurfaceTriggerCache, interfaceC09350Kg, 0);
            }
        }
        Object objATn = u0n.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = u0n.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objATn);
            OnDemandFetcher onDemandFetcher = onDemandSurfaceTriggerCache.A06.A04;
            BTO bto = onDemandSurfaceTriggerCache.A05;
            u0n.A02 = onDemandSurfaceTriggerCache;
            u0n.A00 = 1;
            objATn = onDemandFetcher.ATn(bto, interfaceC50469OUg, u0n);
            if (objATn == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                jNow = u0n.A01;
                obj = u0n.A03;
                onDemandSurfaceTriggerCache = (OnDemandSurfaceTriggerCache) u0n.A02;
                try {
                    C0AX.A01(objATn);
                    objA0u2 = C0Es.A00;
                } catch (Throwable th2) {
                    th = th2;
                    objA0u2 = AbstractC22352AkD.A0u(th);
                    thA00 = C0AW.A00(objA0u2);
                    if (thA00 != null) {
                    }
                    synchronized (onDemandSurfaceTriggerCache) {
                    }
                }
                thA00 = C0AW.A00(objA0u2);
                if (thA00 != null) {
                    onDemandSurfaceTriggerCache.A06.A00.softReport("OnDemandSurfaceTriggerCache", "Error serializing fetched promotions", thA00);
                }
                synchronized (onDemandSurfaceTriggerCache) {
                    onDemandSurfaceTriggerCache.A03 = jNow;
                    if (obj instanceof C0AK) {
                        obj = null;
                    }
                    C27187CqI c27187CqI = (C27187CqI) obj;
                    onDemandSurfaceTriggerCache.A00 = c27187CqI != null ? c27187CqI.A00 : ImmutableList.m410of();
                    ArrayList arrayList = onDemandSurfaceTriggerCache.A04;
                    Iterator itA0z = C18N.A0z(arrayList);
                    while (itA0z.hasNext()) {
                        ((C2C4) ((ECD) C18N.A0o(itA0z))).A0U(onDemandSurfaceTriggerCache.A00);
                    }
                    arrayList.clear();
                    onDemandSurfaceTriggerCache.A02 = false;
                    c0Es = C0Es.A00;
                }
                return c0Es;
            }
            onDemandSurfaceTriggerCache = (OnDemandSurfaceTriggerCache) u0n.A02;
            C0AX.A01(objATn);
        }
        objA0u = (C27187CqI) objATn;
        obj = objA0u;
        Throwable thA002 = C0AW.A00(objA0u);
        if (thA002 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Error fetching promotions for ");
            String strA0b = AnonymousClass001.A0b(onDemandSurfaceTriggerCache.A05, sbA0k);
            C18960nH.A0H("OnDemandSurfaceTriggerCache", strA0b, thA002);
            onDemandSurfaceTriggerCache.A06.A00.softReport("OnDemandSurfaceTriggerCache", strA0b, thA002);
        }
        boolean z2 = !(objA0u instanceof C0AK);
        jNow = z2 ? onDemandSurfaceTriggerCache.A06.A01.now() : onDemandSurfaceTriggerCache.A03;
        if (z2) {
            try {
                C26125CSw c26125CSw = onDemandSurfaceTriggerCache.A06.A03;
                String str = onDemandSurfaceTriggerCache.A08;
                BSM bsm = new BSM(jNow, objA0u, 3);
                u0n.A02 = onDemandSurfaceTriggerCache;
                u0n.A03 = objA0u;
                u0n.A04 = objA0u;
                u0n.A01 = jNow;
                u0n.A00 = 2;
                Object objA00 = AbstractC42681u7.A00(u0n, AbstractC93754aD.A10().getCoroutineContext(), C29053DmF.A01(c26125CSw, bsm, str, null, 42));
                if (objA00 != c0ay) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == c0ay) {
                    return c0ay;
                }
                objA0u2 = C0Es.A00;
            } catch (Throwable th3) {
                th = th3;
                objA0u2 = AbstractC22352AkD.A0u(th);
                thA00 = C0AW.A00(objA0u2);
                if (thA00 != null) {
                }
                synchronized (onDemandSurfaceTriggerCache) {
                }
            }
            thA00 = C0AW.A00(objA0u2);
            if (thA00 != null) {
            }
        }
        synchronized (onDemandSurfaceTriggerCache) {
        }
    }

    public static final boolean A02(OnDemandSurfaceTriggerCache onDemandSurfaceTriggerCache, boolean z) {
        Long lAd2;
        if (z || onDemandSurfaceTriggerCache.A03 == 0) {
            return true;
        }
        long jNow = onDemandSurfaceTriggerCache.A06.A01.now();
        long j = onDemandSurfaceTriggerCache.A03;
        InterfaceC50469OUg interfaceC50469OUg = onDemandSurfaceTriggerCache.A07;
        long jLongValue = 2;
        if ((interfaceC50469OUg instanceof InterfaceC50847OfJ) && (lAd2 = ((InterfaceC50847OfJ) interfaceC50469OUg).Ad2()) != null) {
            jLongValue = lAd2.longValue();
        }
        return jNow > j + TimeUnit.HOURS.toMillis(jLongValue);
    }
}
