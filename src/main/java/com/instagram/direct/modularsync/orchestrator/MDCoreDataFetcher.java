package com.instagram.direct.modularsync.orchestrator;

import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import java.util.Map;
import p000X.AbstractC46464M2w;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C27545Cx7;
import p000X.C29005Dkv;
import p000X.C46071LpY;
import p000X.C56632SMp;
import p000X.C58378TCe;
import p000X.InterfaceC09350Kg;
import p000X.OLQ;
import p000X.OYv;
import p000X.QLO;
import p000X.SZZ;

/* loaded from: classes9.dex */
public final class MDCoreDataFetcher {
    public MessengerMsysDbNetworkFetcher A00;
    public QLO A01;
    public OYv A02;
    public C27545Cx7 A03;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MDCoreDataFetcher mDCoreDataFetcher, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(29, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(mDCoreDataFetcher, interfaceC09350Kg, 29);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        OYv oYv = mDCoreDataFetcher.A02;
        c23000AvB.A00 = 1;
        Object objBIr = oYv.BIr(str, c23000AvB);
        return objBIr == c0ay ? c0ay : objBIr;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(MDCoreDataFetcher mDCoreDataFetcher, String str, InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        OLQ olq;
        C46071LpY c46071LpY;
        if (interfaceC09350Kg instanceof OLQ) {
            olq = (OLQ) interfaceC09350Kg;
            int i = olq.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olq.label = i - Integer.MIN_VALUE;
            } else {
                olq = new OLQ(mDCoreDataFetcher, interfaceC09350Kg);
            }
        }
        Object objA00 = olq.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olq.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            olq.L$0 = mDCoreDataFetcher;
            olq.L$1 = str;
            olq.Z$0 = z;
            olq.J$0 = j;
            olq.label = 1;
            objA00 = A00(mDCoreDataFetcher, str, olq);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    c46071LpY = (C46071LpY) olq.L$1;
                    mDCoreDataFetcher = (MDCoreDataFetcher) olq.L$0;
                    C0AX.A01(objA00);
                    return mDCoreDataFetcher.A01.A00(c46071LpY.A05);
                }
                mDCoreDataFetcher = (MDCoreDataFetcher) olq.L$0;
                C0AX.A01(objA00);
                c46071LpY = (C46071LpY) objA00;
                if (c46071LpY != null) {
                    return null;
                }
                olq.L$0 = mDCoreDataFetcher;
                olq.L$1 = c46071LpY;
                olq.label = 3;
                if (mDCoreDataFetcher.A02.DDc(c46071LpY, olq) == c0ay) {
                    return c0ay;
                }
                return mDCoreDataFetcher.A01.A00(c46071LpY.A05);
            }
            z = olq.Z$0;
            str = (String) olq.L$1;
            mDCoreDataFetcher = (MDCoreDataFetcher) olq.L$0;
            C0AX.A01(objA00);
        }
        if (objA00 != null || z) {
            return objA00;
        }
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = mDCoreDataFetcher.A00;
        olq.L$0 = mDCoreDataFetcher;
        olq.L$1 = null;
        olq.label = 2;
        objA00 = messengerMsysDbNetworkFetcher.A02(str, olq);
        if (objA00 == c0ay) {
            return c0ay;
        }
        c46071LpY = (C46071LpY) objA00;
        if (c46071LpY != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(SZZ szz, InterfaceC09350Kg interfaceC09350Kg) {
        C29005Dkv c29005Dkv;
        Map mapA0E;
        if (C29005Dkv.A01(6, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i = c29005Dkv.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 6);
            }
        }
        Object objA01 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c29005Dkv.A01;
        Object obj = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (!(szz instanceof AbstractC46464M2w)) {
                throw C18N.A16();
            }
            AbstractC46464M2w abstractC46464M2w = (AbstractC46464M2w) szz;
            long jA00 = abstractC46464M2w.A00();
            c29005Dkv.A01 = 1;
            objA01 = A01(this, abstractC46464M2w.A01(), c29005Dkv, jA00, szz instanceof C56632SMp);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    int i3 = c29005Dkv.A00;
                    C0AX.A01(objA01);
                    if (objA01 != null || i3 == 0) {
                        throw AnonymousClass001.A0R("getThreadId");
                    }
                    return null;
                }
                if (i2 == 3) {
                    obj = c29005Dkv.A02;
                    C0AX.A01(objA01);
                    mapA0E = (Map) objA01;
                } else {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA01);
                        return new C58378TCe(null, C05A.A0E(), (Map) objA01);
                    }
                    C0AX.A01(objA01);
                    mapA0E = (Map) objA01;
                    if (mapA0E == null) {
                        mapA0E = C05A.A0E();
                    }
                }
                return new C58378TCe(obj, mapA0E, C05A.A0E());
            }
            C0AX.A01(objA01);
        }
        C08540Fu c08540FuA0E = C05A.A0E();
        return new C58378TCe(objA01, c08540FuA0E, c08540FuA0E);
    }
}
