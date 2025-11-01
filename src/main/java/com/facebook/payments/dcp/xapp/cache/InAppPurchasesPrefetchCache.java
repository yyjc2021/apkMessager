package com.facebook.payments.dcp.xapp.cache;

import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import java.util.LinkedHashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC26547CfV;
import p000X.AbstractC48715NMr;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C104524v2;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C29007Dkx;
import p000X.COU;
import p000X.COV;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC162687jB;
import p000X.InterfaceC164807mn;
import p000X.MJX;

/* loaded from: classes6.dex */
public abstract class InAppPurchasesPrefetchCache {
    public static final Companion A04 = new Companion();
    public InterfaceC164807mn A00;
    public C104524v2 A01;
    public Object A02;
    public final String A03;

    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00cc A[Catch: all -> 0x012a, TRY_LEAVE, TryCatch #1 {all -> 0x012a, blocks: (B:47:0x00c5, B:48:0x00c8, B:50:0x00cc, B:44:0x00b7), top: B:114:0x0030, outer: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0168  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x018b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object A00(InAppPurchasesPrefetchCache inAppPurchasesPrefetchCache, InterfaceC162687jB interfaceC162687jB, Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C29007Dkx c29007Dkx;
            InterfaceC164807mn interfaceC164807mn;
            C104524v2 c104524v2;
            C104524v2 c104524v22;
            InterfaceC164807mn interfaceC164807mn2;
            InterfaceC164807mn interfaceC164807mn3;
            InAppPurchasesPrefetchCache inAppPurchasesPrefetchCache2 = inAppPurchasesPrefetchCache;
            InterfaceC162687jB interfaceC162687jB2 = interfaceC162687jB;
            if (C29007Dkx.A03(48, interfaceC09350Kg)) {
                c29007Dkx = (C29007Dkx) interfaceC09350Kg;
                int i = c29007Dkx.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c29007Dkx.A00 = i - Integer.MIN_VALUE;
                } else {
                    c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 48);
                }
            }
            Object objCQF = c29007Dkx.A03;
            C0AY c0ay = C0AY.A02;
            int i2 = c29007Dkx.A00;
            try {
                try {
                    try {
                        try {
                        } finally {
                            th = th;
                            InterfaceC164807mn interfaceC164807mn4 = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn4 != null) {
                                interfaceC164807mn4.BiQ("prefetch_finish_end");
                            }
                            interfaceC164807mn = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn == null) {
                            }
                            interfaceC164807mn.BiQ("prefetch_fetch_end");
                            throw th;
                        }
                    } catch (Throwable th) {
                        th = th;
                        interfaceC164807mn = inAppPurchasesPrefetchCache2.A00;
                        if (interfaceC164807mn == null) {
                            throw th;
                        }
                        interfaceC164807mn.BiQ("prefetch_fetch_end");
                        throw th;
                    }
                } catch (Throwable th2) {
                    InterfaceC164807mn interfaceC164807mn5 = inAppPurchasesPrefetchCache2.A00;
                    if (interfaceC164807mn5 != null) {
                        interfaceC164807mn5.A8f("prefetch_error_stage", "finishRequest");
                    }
                    C104524v2 c104524v23 = inAppPurchasesPrefetchCache2.A01;
                    if (c104524v23 != null) {
                        String str = inAppPurchasesPrefetchCache2.A03;
                        Integer num = C0RG.A0u;
                        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(MJX.A0G.value, str));
                        AbstractC48715NMr.A02(th2, linkedHashMapA07);
                        AbstractC26547CfV.A00(c104524v23, num, linkedHashMapA07);
                    }
                    c29007Dkx.A01 = inAppPurchasesPrefetchCache2;
                    c29007Dkx.A02 = null;
                    c29007Dkx.A00 = 2;
                    objCQF = interfaceC162687jB2.CQF(null, c29007Dkx);
                    if (objCQF == c0ay) {
                        return c0ay;
                    }
                }
            } catch (Throwable th3) {
                InterfaceC164807mn interfaceC164807mn6 = inAppPurchasesPrefetchCache2.A00;
                if (interfaceC164807mn6 != null) {
                    interfaceC164807mn6.A8f("prefetch_error_stage", "runWithCacheResult");
                }
                C104524v2 c104524v24 = inAppPurchasesPrefetchCache2.A01;
                if (c104524v24 != null) {
                    String str2 = inAppPurchasesPrefetchCache2.A03;
                    Integer num2 = C0RG.A0u;
                    LinkedHashMap linkedHashMapA072 = C05A.A07(AbstractC93754aD.A1b(MJX.A0G.value, str2));
                    AbstractC48715NMr.A02(th3, linkedHashMapA072);
                    AbstractC26547CfV.A00(c104524v24, num2, linkedHashMapA072);
                }
                c29007Dkx.A01 = inAppPurchasesPrefetchCache2;
                c29007Dkx.A02 = null;
                c29007Dkx.A00 = 4;
                objCQF = interfaceC162687jB2.CQF(null, c29007Dkx);
                if (objCQF == c0ay) {
                    return c0ay;
                }
            }
            if (i2 == 0) {
                C0AX.A01(objCQF);
                if (obj != null && inAppPurchasesPrefetchCache != null) {
                    if (obj.equals(inAppPurchasesPrefetchCache2.A02)) {
                        boolean z = ((InAppPurchasesPrefetchCacheCoro) inAppPurchasesPrefetchCache2).A00 != null;
                        if (z) {
                            C104524v2 c104524v25 = inAppPurchasesPrefetchCache2.A01;
                            if (c104524v25 != null) {
                                AbstractC26547CfV.A00(c104524v25, C0RG.A0N, C18O.A0x(MJX.A0G.value, inAppPurchasesPrefetchCache2.A03));
                            }
                            InterfaceC164807mn interfaceC164807mn7 = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn7 != null) {
                                interfaceC164807mn7.A8f("prefetch_cache_used", inAppPurchasesPrefetchCache2.A03);
                            }
                            InterfaceC164807mn interfaceC164807mn8 = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn8 != null) {
                                interfaceC164807mn8.BiQ("prefetch_fetch_start");
                            }
                            InterfaceC164807mn interfaceC164807mn9 = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn9 != null) {
                                interfaceC164807mn9.BiQ("prefetch_finish_start");
                            }
                            c29007Dkx.A01 = inAppPurchasesPrefetchCache2;
                            c29007Dkx.A02 = interfaceC162687jB2;
                            c29007Dkx.A00 = 1;
                            objCQF = inAppPurchasesPrefetchCache2.A01(obj, c29007Dkx);
                            if (objCQF == c0ay) {
                                return c0ay;
                            }
                            c104524v22 = inAppPurchasesPrefetchCache2.A01;
                            if (c104524v22 != null) {
                            }
                            interfaceC164807mn2 = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn2 != null) {
                            }
                            interfaceC164807mn3 = inAppPurchasesPrefetchCache2.A00;
                            if (interfaceC164807mn3 != null) {
                            }
                            c29007Dkx.A01 = inAppPurchasesPrefetchCache2;
                            c29007Dkx.A02 = interfaceC162687jB2;
                            c29007Dkx.A00 = 3;
                            objCQF = interfaceC162687jB2.CQF(objCQF, c29007Dkx);
                            if (objCQF == c0ay) {
                            }
                        }
                    }
                }
                if (inAppPurchasesPrefetchCache != null && (c104524v2 = inAppPurchasesPrefetchCache2.A01) != null) {
                    AbstractC26547CfV.A00(c104524v2, C0RG.A0Y, C18O.A0x(MJX.A0G.value, inAppPurchasesPrefetchCache2.A03));
                }
                c29007Dkx.A00 = 5;
                objCQF = interfaceC162687jB2.CQF(null, c29007Dkx);
                return objCQF == c0ay ? c0ay : objCQF;
            }
            if (i2 == 1) {
                interfaceC162687jB2 = (InterfaceC162687jB) c29007Dkx.A02;
                inAppPurchasesPrefetchCache2 = (InAppPurchasesPrefetchCache) c29007Dkx.A01;
                C0AX.A01(objCQF);
                c104524v22 = inAppPurchasesPrefetchCache2.A01;
                if (c104524v22 != null) {
                    AbstractC26547CfV.A00(c104524v22, C0RG.A0j, C18O.A0x(MJX.A0G.value, inAppPurchasesPrefetchCache2.A03));
                }
                interfaceC164807mn2 = inAppPurchasesPrefetchCache2.A00;
                if (interfaceC164807mn2 != null) {
                    interfaceC164807mn2.BiQ("prefetch_finish_end");
                }
                interfaceC164807mn3 = inAppPurchasesPrefetchCache2.A00;
                if (interfaceC164807mn3 != null) {
                    interfaceC164807mn3.BiQ("prefetch_fetch_end");
                }
                c29007Dkx.A01 = inAppPurchasesPrefetchCache2;
                c29007Dkx.A02 = interfaceC162687jB2;
                c29007Dkx.A00 = 3;
                objCQF = interfaceC162687jB2.CQF(objCQF, c29007Dkx);
                if (objCQF == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 == 2) {
                    inAppPurchasesPrefetchCache2 = (InAppPurchasesPrefetchCache) c29007Dkx.A01;
                    C0AX.A01(objCQF);
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            C0AX.A01(objCQF);
                        }
                        throw AnonymousClass001.A0N();
                    }
                    inAppPurchasesPrefetchCache2 = (InAppPurchasesPrefetchCache) c29007Dkx.A01;
                    C0AX.A01(objCQF);
                    if (r0 != null) {
                        inAppPurchasesPrefetchCache2.A00.BiQ("prefetch_fetch_end");
                        return objCQF;
                    }
                }
                interfaceC162687jB2 = (InterfaceC162687jB) c29007Dkx.A02;
                inAppPurchasesPrefetchCache2 = (InAppPurchasesPrefetchCache) c29007Dkx.A01;
                C0AX.A01(objCQF);
            }
        }
    }

    public InAppPurchasesPrefetchCache(String str) {
        this.A03 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29007Dkx c29007Dkx;
        InAppPurchasesPrefetchCache inAppPurchasesPrefetchCache;
        if (C29007Dkx.A03(49, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (!C24750yX.areEqual(obj, this.A02)) {
                String strValueOf = String.valueOf(obj);
                C24750yX.A0G(strValueOf, 1);
                throw new COU(AbstractC10760Rg.A0Z("Wrong key used to finish cached request: ", strValueOf));
            }
            C29007Dkx.A00(this, obj, c29007Dkx, 1);
            objA00 = InAppPurchasesPrefetchCacheCoro.A00((InAppPurchasesPrefetchCacheCoro) this, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
            inAppPurchasesPrefetchCache = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj = c29007Dkx.A02;
            inAppPurchasesPrefetchCache = (InAppPurchasesPrefetchCache) c29007Dkx.A01;
            C0AX.A01(objA00);
        }
        if (objA00 != null) {
            inAppPurchasesPrefetchCache.A02();
            return objA00;
        }
        String strValueOf2 = String.valueOf(obj);
        C24750yX.A0G(strValueOf2, 1);
        throw new COV(AbstractC10760Rg.A0Z("Result is missing from cache for ", strValueOf2));
    }

    public final void A02() {
        this.A02 = null;
        C104524v2 c104524v2 = this.A01;
        if (c104524v2 != null) {
            AbstractC26547CfV.A00(c104524v2, C0RG.A02, C18O.A0x(MJX.A0G.value, this.A03));
        }
        ((InAppPurchasesPrefetchCacheCoro) this).A00 = null;
    }
}
