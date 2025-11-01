package com.facebook.messaging.muteng.scheduler;

import com.facebook.messaging.muteng.engine.logger.MutationEngineLoggerImpl;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.quicklog.QuickPerformanceLogger;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C105304x1;
import p000X.C1519078v;
import p000X.C18960nH;
import p000X.C22380Akg;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29004Dku;
import p000X.C43081up;
import p000X.EnumC105334x5;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class DefaultMutationEngineScheduler {
    public final C273418w A00;
    public final DefaultMutationEngineQueue A01;
    public final C105304x1 A02;

    public DefaultMutationEngineScheduler(C105304x1 c105304x1, DefaultMutationEngineQueue defaultMutationEngineQueue) {
        C24750yX.A0G(defaultMutationEngineQueue, 2);
        C24750yX.A0G(c105304x1, 3);
        this.A01 = defaultMutationEngineQueue;
        this.A02 = c105304x1;
        this.A00 = C273518x.A00(81937);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C1519078v c1519078v, DefaultMutationEngineScheduler defaultMutationEngineScheduler, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C1519078v c1519078v2;
        DefaultMutationEngineQueue defaultMutationEngineQueue;
        String str;
        EnumC105334x5 enumC105334x5;
        DefaultMutationEngineQueue defaultMutationEngineQueue2;
        String str2;
        String str3;
        C1519078v c1519078v3 = c1519078v;
        DefaultMutationEngineScheduler defaultMutationEngineScheduler2 = defaultMutationEngineScheduler;
        if (C22712AqD.A02(23, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(defaultMutationEngineScheduler, interfaceC09350Kg, 23);
            }
        }
        Object objA01 = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 != 0) {
            try {
            } catch (Exception e) {
                e = e;
            }
            if (i2 == 1) {
                c1519078v3 = (C1519078v) c22712AqD.A02;
                defaultMutationEngineScheduler2 = (DefaultMutationEngineScheduler) c22712AqD.A01;
                C0AX.A01(objA01);
                try {
                    C105304x1 c105304x1 = defaultMutationEngineScheduler2.A02;
                    c22712AqD.A01 = defaultMutationEngineScheduler2;
                    c22712AqD.A02 = c1519078v3;
                    c22712AqD.A00 = 2;
                    objA01 = C105304x1.A00((C1519078v) objA01, c105304x1, c22712AqD);
                    if (objA01 == obj) {
                        return obj;
                    }
                    C1519078v c1519078v4 = (C1519078v) objA01;
                    C24750yX.A0G(c1519078v3, 0);
                    defaultMutationEngineQueue2 = defaultMutationEngineScheduler2.A01;
                    str2 = c1519078v4.A06;
                    str3 = c1519078v4.A07;
                    c22712AqD.A01 = defaultMutationEngineScheduler2;
                    c22712AqD.A02 = c1519078v3;
                    c22712AqD.A03 = c1519078v4;
                    c22712AqD.A00 = 3;
                    c1519078v2 = c1519078v4;
                    if (defaultMutationEngineQueue2.A02(null, str3, str2, c22712AqD) == obj) {
                    }
                    defaultMutationEngineQueue = defaultMutationEngineScheduler2.A01;
                    str = c1519078v2.A07;
                    enumC105334x5 = EnumC105334x5.A02;
                    c22712AqD.A01 = defaultMutationEngineScheduler2;
                    c22712AqD.A02 = c1519078v3;
                    c22712AqD.A03 = null;
                    c22712AqD.A00 = 4;
                    if (defaultMutationEngineQueue.A02(enumC105334x5, str, null, c22712AqD) == obj) {
                    }
                    C0M4 c0m4 = defaultMutationEngineScheduler2.A00.A00;
                    ((MutationEngineLoggerImpl) c0m4.get()).A02(c1519078v3);
                    MutationEngineLoggerImpl mutationEngineLoggerImpl = (MutationEngineLoggerImpl) c0m4.get();
                    C24750yX.A0G(c1519078v3, 0);
                    MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl).markerEnd(935401723, c1519078v3.A07.hashCode(), (short) 2);
                } catch (Exception e2) {
                    e = e2;
                }
            } else if (i2 == 2) {
                c1519078v3 = (C1519078v) c22712AqD.A02;
                defaultMutationEngineScheduler2 = (DefaultMutationEngineScheduler) c22712AqD.A01;
                C0AX.A01(objA01);
                try {
                    C1519078v c1519078v42 = (C1519078v) objA01;
                    C24750yX.A0G(c1519078v3, 0);
                    defaultMutationEngineQueue2 = defaultMutationEngineScheduler2.A01;
                    str2 = c1519078v42.A06;
                    str3 = c1519078v42.A07;
                    c22712AqD.A01 = defaultMutationEngineScheduler2;
                    c22712AqD.A02 = c1519078v3;
                    c22712AqD.A03 = c1519078v42;
                    c22712AqD.A00 = 3;
                    c1519078v2 = c1519078v42;
                    try {
                        if (defaultMutationEngineQueue2.A02(null, str3, str2, c22712AqD) == obj) {
                            return obj;
                        }
                        defaultMutationEngineQueue = defaultMutationEngineScheduler2.A01;
                        str = c1519078v2.A07;
                        enumC105334x5 = EnumC105334x5.A02;
                        c22712AqD.A01 = defaultMutationEngineScheduler2;
                        c22712AqD.A02 = c1519078v3;
                        c22712AqD.A03 = null;
                        c22712AqD.A00 = 4;
                        if (defaultMutationEngineQueue.A02(enumC105334x5, str, null, c22712AqD) == obj) {
                        }
                        C0M4 c0m42 = defaultMutationEngineScheduler2.A00.A00;
                        ((MutationEngineLoggerImpl) c0m42.get()).A02(c1519078v3);
                        MutationEngineLoggerImpl mutationEngineLoggerImpl2 = (MutationEngineLoggerImpl) c0m42.get();
                        C24750yX.A0G(c1519078v3, 0);
                        MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl2).markerEnd(935401723, c1519078v3.A07.hashCode(), (short) 2);
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } else if (i2 == 3) {
                c1519078v2 = (C1519078v) c22712AqD.A03;
                c1519078v3 = (C1519078v) c22712AqD.A02;
                defaultMutationEngineScheduler2 = (DefaultMutationEngineScheduler) c22712AqD.A01;
                try {
                    C0AX.A01(objA01);
                    defaultMutationEngineQueue = defaultMutationEngineScheduler2.A01;
                    str = c1519078v2.A07;
                    enumC105334x5 = EnumC105334x5.A02;
                    c22712AqD.A01 = defaultMutationEngineScheduler2;
                    c22712AqD.A02 = c1519078v3;
                    c22712AqD.A03 = null;
                    c22712AqD.A00 = 4;
                    if (defaultMutationEngineQueue.A02(enumC105334x5, str, null, c22712AqD) == obj) {
                        return obj;
                    }
                    C0M4 c0m422 = defaultMutationEngineScheduler2.A00.A00;
                    ((MutationEngineLoggerImpl) c0m422.get()).A02(c1519078v3);
                    MutationEngineLoggerImpl mutationEngineLoggerImpl22 = (MutationEngineLoggerImpl) c0m422.get();
                    C24750yX.A0G(c1519078v3, 0);
                    MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl22).markerEnd(935401723, c1519078v3.A07.hashCode(), (short) 2);
                } catch (Exception e5) {
                    e = e5;
                }
            } else if (i2 == 4) {
                c1519078v3 = (C1519078v) c22712AqD.A02;
                defaultMutationEngineScheduler2 = (DefaultMutationEngineScheduler) c22712AqD.A01;
                C0AX.A01(objA01);
                C0M4 c0m4222 = defaultMutationEngineScheduler2.A00.A00;
                ((MutationEngineLoggerImpl) c0m4222.get()).A02(c1519078v3);
                MutationEngineLoggerImpl mutationEngineLoggerImpl222 = (MutationEngineLoggerImpl) c0m4222.get();
                C24750yX.A0G(c1519078v3, 0);
                MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl222).markerEnd(935401723, c1519078v3.A07.hashCode(), (short) 2);
            } else {
                if (i2 != 5) {
                    throw AnonymousClass001.A0N();
                }
                c1519078v3 = (C1519078v) c22712AqD.A02;
                defaultMutationEngineScheduler2 = (DefaultMutationEngineScheduler) c22712AqD.A01;
                C0AX.A01(objA01);
                if (!AnonymousClass001.A1U(objA01)) {
                    MutationEngineLoggerImpl mutationEngineLoggerImpl3 = (MutationEngineLoggerImpl) C273418w.A0D(defaultMutationEngineScheduler2.A00);
                    C24750yX.A0G(c1519078v3, 0);
                    MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl3).markerEnd(935401723, c1519078v3.A07.hashCode(), (short) 3);
                }
            }
        } else {
            C0AX.A01(objA01);
            C24750yX.A0G(c1519078v, 0);
            try {
                QuickPerformanceLogger quickPerformanceLoggerA00 = MutationEngineLoggerImpl.A00((MutationEngineLoggerImpl) C273418w.A0D(defaultMutationEngineScheduler.A00));
                String str4 = c1519078v3.A07;
                quickPerformanceLoggerA00.markerPoint(935401723, str4.hashCode(), AbstractC10760Rg.A0i("execution_", "_start", c1519078v3.A00));
                EnumC105334x5 enumC105334x52 = EnumC105334x5.A04;
                EnumC105334x5 enumC105334x53 = EnumC105334x5.A05;
                if (AbstractC16250gj.A1H(enumC105334x52, enumC105334x53, EnumC105334x5.A06).contains(c1519078v3.A04)) {
                    DefaultMutationEngineQueue defaultMutationEngineQueue3 = defaultMutationEngineScheduler2.A01;
                    c22712AqD.A01 = defaultMutationEngineScheduler2;
                    c22712AqD.A02 = c1519078v3;
                    c22712AqD.A00 = 1;
                    try {
                        objA01 = defaultMutationEngineQueue3.A02(enumC105334x53, str4, null, c22712AqD);
                        if (objA01 == obj) {
                            return obj;
                        }
                        C105304x1 c105304x12 = defaultMutationEngineScheduler2.A02;
                        c22712AqD.A01 = defaultMutationEngineScheduler2;
                        c22712AqD.A02 = c1519078v3;
                        c22712AqD.A00 = 2;
                        objA01 = C105304x1.A00((C1519078v) objA01, c105304x12, c22712AqD);
                        if (objA01 == obj) {
                        }
                        C1519078v c1519078v422 = (C1519078v) objA01;
                        C24750yX.A0G(c1519078v3, 0);
                        defaultMutationEngineQueue2 = defaultMutationEngineScheduler2.A01;
                        str2 = c1519078v422.A06;
                        str3 = c1519078v422.A07;
                        c22712AqD.A01 = defaultMutationEngineScheduler2;
                        c22712AqD.A02 = c1519078v3;
                        c22712AqD.A03 = c1519078v422;
                        c22712AqD.A00 = 3;
                        c1519078v2 = c1519078v422;
                        if (defaultMutationEngineQueue2.A02(null, str3, str2, c22712AqD) == obj) {
                        }
                        defaultMutationEngineQueue = defaultMutationEngineScheduler2.A01;
                        str = c1519078v2.A07;
                        enumC105334x5 = EnumC105334x5.A02;
                        c22712AqD.A01 = defaultMutationEngineScheduler2;
                        c22712AqD.A02 = c1519078v3;
                        c22712AqD.A03 = null;
                        c22712AqD.A00 = 4;
                        if (defaultMutationEngineQueue.A02(enumC105334x5, str, null, c22712AqD) == obj) {
                        }
                        C0M4 c0m42222 = defaultMutationEngineScheduler2.A00.A00;
                        ((MutationEngineLoggerImpl) c0m42222.get()).A02(c1519078v3);
                        MutationEngineLoggerImpl mutationEngineLoggerImpl2222 = (MutationEngineLoggerImpl) c0m42222.get();
                        C24750yX.A0G(c1519078v3, 0);
                        MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl2222).markerEnd(935401723, c1519078v3.A07.hashCode(), (short) 2);
                    } catch (Exception e6) {
                        e = e6;
                    }
                } else {
                    try {
                        obj = C0Es.A00;
                        return obj;
                    } catch (Exception e7) {
                        e = e7;
                    }
                }
            } catch (Exception e8) {
                e = e8;
            }
            ((MutationEngineLoggerImpl) C273418w.A0D(defaultMutationEngineScheduler2.A00)).A02(c1519078v3);
            C18960nH.A0H("DefaultMutationEngineScheduler", "Error executing mutation", e);
            c22712AqD.A01 = defaultMutationEngineScheduler2;
            c22712AqD.A02 = c1519078v3;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 5;
            objA01 = A01(c1519078v3, defaultMutationEngineScheduler2, c22712AqD);
            if (objA01 == obj) {
                return obj;
            }
            if (!AnonymousClass001.A1U(objA01)) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C1519078v c1519078v, DefaultMutationEngineScheduler defaultMutationEngineScheduler, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004Dku;
        if (C29004Dku.A02(27, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(defaultMutationEngineScheduler, interfaceC09350Kg, 27);
            }
        }
        Object obj = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(obj);
            DefaultMutationEngineQueue defaultMutationEngineQueue = defaultMutationEngineScheduler.A01;
            String str = c1519078v.A07;
            EnumC105334x5 enumC105334x5 = EnumC105334x5.A03;
            c29004Dku.A00 = 2;
            if (defaultMutationEngineQueue.A02(enumC105334x5, str, null, c29004Dku) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 == 1) {
                Object obj2 = c29004Dku.A01;
                C0AX.A01(obj);
                C43081up c43081upA10 = AbstractC93754aD.A10();
                C24750yX.A0G(obj, 1);
                AbstractC42681u7.A02(null, null, new C22380Akg(obj, obj2, (InterfaceC09350Kg) null, 34), c43081upA10, 3);
                return Boolean.valueOf(z);
            }
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
