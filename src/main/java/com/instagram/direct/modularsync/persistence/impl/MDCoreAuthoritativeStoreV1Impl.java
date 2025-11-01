package com.instagram.direct.modularsync.persistence.impl;

import com.facebook.messaging.modularsync.models.MessengerMessageModel;
import com.instagram.direct.modularsync.persistence.impl.AuthStoreInfoData;
import java.nio.charset.Charset;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.BTO;
import p000X.C03G;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C22550AnU;
import p000X.C22712AqD;
import p000X.C22715AqH;
import p000X.C22775ArS;
import p000X.C23944BRv;
import p000X.C24750yX;
import p000X.C27545Cx7;
import p000X.C28997Dkn;
import p000X.C29011Dl1;
import p000X.C29049DmB;
import p000X.C36497HVq;
import p000X.C40177J3r;
import p000X.C43307Kcp;
import p000X.C45843Ll8;
import p000X.C46070LpX;
import p000X.C46071LpY;
import p000X.C46095Lq4;
import p000X.C46115Lqi;
import p000X.C46959MYd;
import p000X.C47R;
import p000X.C4D0;
import p000X.C50251OIn;
import p000X.C50309OLe;
import p000X.C5I4;
import p000X.C5I5;
import p000X.ECE;
import p000X.HHO;
import p000X.HIZ;
import p000X.InterfaceC09350Kg;
import p000X.NOC;
import p000X.OLR;
import p000X.OLU;
import p000X.OLX;
import p000X.OLY;
import p000X.OLZ;
import p000X.OYv;
import p000X.QLO;
import p000X.TBQ;
import p000X.U6v;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MDCoreAuthoritativeStoreV1Impl implements OYv {
    public QLO A00;
    public U6v A01;
    public NOC A02;
    public C46959MYd A03;
    public String A04;
    public String A05;
    public ConcurrentHashMap A06;
    public ConcurrentHashMap A07;
    public ConcurrentHashMap A08;
    public ConcurrentHashMap A09;
    public ConcurrentLinkedQueue A0A;
    public ConcurrentLinkedQueue A0B;
    public ConcurrentLinkedQueue A0C;
    public ConcurrentLinkedQueue A0D;
    public CoroutineExceptionHandler A0E;
    public C4D0 A0F;
    public C0WC A0G;
    public C0WC A0H;
    public volatile C22775ArS A0I;
    public volatile boolean A0J;

    private final MessengerMessageModel A00(String str, String str2, byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        C5I5 c5i5 = C5I4.A03;
        String strA0v = AbstractC44810L6p.A0v(bArr);
        C47R[] c47rArr = MessengerMessageModel.A06;
        MessengerMessageModel messengerMessageModel = (MessengerMessageModel) c5i5.A00(strA0v, HHO.A00);
        if (messengerMessageModel == null) {
            String strA08 = A08(this);
            String strA0x = AbstractC10760Rg.A0x("Failed to deserialize blob to message model with threadId=", str, ECE.A00(1), str2);
            C24750yX.A0I(strA08, strA0x);
            C18960nH.A0E(strA08, strA0x);
        }
        return messengerMessageModel;
    }

    private final C45843Ll8 A01(String str, byte[] bArr) {
        C45843Ll8 c45843Ll8A00 = this.A00.A00(bArr);
        if (c45843Ll8A00 == null) {
            String strA08 = A08(this);
            String strA0Z = AbstractC10760Rg.A0Z("Failed to deserialize blob to thread model with threadId=", str);
            C24750yX.A0I(strA08, strA0Z);
            C18960nH.A0E(strA08, strA0Z);
        }
        return c45843Ll8A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C46071LpY c46071LpY, MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Iterator it;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl2 = mDCoreAuthoritativeStoreV1Impl;
        if (C22712AqD.A02(33, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg, 33);
            }
        }
        Object obj = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            String str = c46071LpY.A03;
            C45843Ll8 c45843Ll8A01 = mDCoreAuthoritativeStoreV1Impl.A01(str, c46071LpY.A05);
            if (c45843Ll8A01 != null) {
                long j = c46071LpY.A00;
                String str2 = c46071LpY.A01;
                String str3 = c46071LpY.A02;
                c22712AqD.A01 = mDCoreAuthoritativeStoreV1Impl;
                c22712AqD.A02 = c46071LpY;
                c22712AqD.A00 = 1;
                if (A03(mDCoreAuthoritativeStoreV1Impl2, c45843Ll8A01, str, str2, str3, c22712AqD, j, false) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                it = (Iterator) c22712AqD.A03;
                C0AX.A01(obj);
                if (it.hasNext()) {
                    return C0Es.A00;
                }
                it.next();
                throw AnonymousClass001.A0R("getMessageId");
            }
            c46071LpY = (C46071LpY) c22712AqD.A02;
            mDCoreAuthoritativeStoreV1Impl2 = (MDCoreAuthoritativeStoreV1Impl) c22712AqD.A01;
            C0AX.A01(obj);
        }
        String str4 = c46071LpY.A03;
        mDCoreAuthoritativeStoreV1Impl2.A07.put(str4, new C23944BRv(str4, null, 3, false));
        it = c46071LpY.A04.iterator();
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, Object obj, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        OLX olx;
        String str4 = str;
        String str5 = str2;
        Object obj2 = obj;
        String str6 = str3;
        long j2 = j;
        boolean z2 = z;
        if (interfaceC09350Kg instanceof OLX) {
            olx = (OLX) interfaceC09350Kg;
            if (olx.f3040$t == 1) {
                int i = olx.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    olx.A00 = i - Integer.MIN_VALUE;
                } else {
                    olx = new OLX(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg, 1);
                }
            }
        }
        Object objA06 = olx.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = olx.A00;
        if (i2 == 0) {
            C0AX.A01(objA06);
            olx.A02 = mDCoreAuthoritativeStoreV1Impl;
            olx.A03 = str;
            olx.A04 = str5;
            olx.A05 = obj;
            olx.A06 = str6;
            olx.A01 = j2;
            olx.A08 = z2;
            olx.A00 = 1;
            objA06 = A06(mDCoreAuthoritativeStoreV1Impl, olx);
            if (objA06 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z2 = olx.A08;
            j2 = olx.A01;
            str6 = (String) olx.A06;
            obj2 = olx.A05;
            str5 = (String) olx.A04;
            str4 = (String) olx.A03;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) olx.A02;
            C0AX.A01(objA06);
        }
        AbstractMap abstractMap = (AbstractMap) objA06;
        if (str6 == null) {
            str6 = "";
        }
        abstractMap.put(str4, new C46115Lqi(obj2, str4, str5, str6, j2));
        if (z2) {
            while (!A0A(mDCoreAuthoritativeStoreV1Impl, mDCoreAuthoritativeStoreV1Impl.A0H)) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, Object obj, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        OLR olr;
        String str3;
        String str4;
        C0Es c0Es;
        Object value;
        Map mapA0A;
        if (interfaceC09350Kg instanceof OLR) {
            olr = (OLR) interfaceC09350Kg;
            int i = olr.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olr.label = i - Integer.MIN_VALUE;
            } else {
                olr = new OLR(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg);
            }
        }
        Object objA05 = olr.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olr.label;
        if (i2 == 0) {
            C0AX.A01(objA05);
            olr.L$0 = mDCoreAuthoritativeStoreV1Impl;
            olr.L$1 = str;
            olr.L$2 = str2;
            olr.L$3 = obj;
            olr.Z$0 = z;
            olr.Z$1 = z2;
            olr.label = 1;
            objA05 = A05(mDCoreAuthoritativeStoreV1Impl, str, olr);
            str4 = str;
            str3 = str2;
            if (objA05 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z2 = olr.Z$1;
            z = olr.Z$0;
            obj = olr.L$3;
            Object obj2 = olr.L$2;
            Object obj3 = olr.L$1;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) olr.L$0;
            C0AX.A01(objA05);
            str4 = obj3;
            str3 = obj2;
        }
        AbstractMap abstractMap = (AbstractMap) objA05;
        if (!z2 && !abstractMap.containsKey(str3)) {
            return C0Es.A00;
        }
        ConcurrentHashMap concurrentHashMap = mDCoreAuthoritativeStoreV1Impl.A08;
        synchronized (concurrentHashMap) {
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(abstractMap);
            concurrentHashMap2.put(str3, obj);
            concurrentHashMap.put(str4, concurrentHashMap2);
            if (z) {
                C0WC c0wc = mDCoreAuthoritativeStoreV1Impl.A0G;
                do {
                    value = c0wc.getValue();
                    ConcurrentHashMap concurrentHashMap3 = mDCoreAuthoritativeStoreV1Impl.A08;
                    synchronized (concurrentHashMap3) {
                        mapA0A = C05A.A0A(concurrentHashMap3);
                    }
                } while (!c0wc.AH4(value, mapA0A));
            }
            c0Es = C0Es.A00;
        }
        return c0Es;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        AbstractMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        if (C22712AqD.A02(32, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg, 32);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c22712AqD.A01 = mDCoreAuthoritativeStoreV1Impl;
            c22712AqD.A02 = str;
            c22712AqD.A00 = 1;
            if (A06(mDCoreAuthoritativeStoreV1Impl, c22712AqD) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                concurrentHashMap = (AbstractMap) c22712AqD.A03;
                str = (String) c22712AqD.A02;
                mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c22712AqD.A01;
                C0AX.A01(objA00);
                List<C46095Lq4> list = (List) objA00;
                concurrentHashMap2 = mDCoreAuthoritativeStoreV1Impl.A08;
                synchronized (concurrentHashMap2) {
                    for (C46095Lq4 c46095Lq4 : list) {
                        String str2 = c46095Lq4.A03;
                        String str3 = c46095Lq4.A02;
                        MessengerMessageModel messengerMessageModelA00 = mDCoreAuthoritativeStoreV1Impl.A00(str2, str3, (byte[]) c46095Lq4.A01);
                        if (messengerMessageModelA00 != null) {
                            concurrentHashMap.put(str3, messengerMessageModelA00);
                        }
                    }
                }
                AbstractMap abstractMap = (AbstractMap) concurrentHashMap2.get(str);
                if (abstractMap != null) {
                    C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), AbstractC10760Rg.A0I(abstractMap.size(), "loaded ", " existing message models for threadId: ", str, " due to possible race condition"));
                    return abstractMap;
                }
                concurrentHashMap2.put(str, concurrentHashMap);
                C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), AbstractC10760Rg.A0F(concurrentHashMap.size(), "Successfully hydrated ", " messages from DB into messageCache for threadId: ", str));
                return concurrentHashMap;
            }
            str = (String) c22712AqD.A02;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        Object obj = mDCoreAuthoritativeStoreV1Impl.A08.get(str);
        if (obj != null) {
            return obj;
        }
        C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), AbstractC10760Rg.A0Z("Loading messages from DB for threadId: ", str));
        concurrentHashMap = new ConcurrentHashMap();
        C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
        if (c46959MYd == null) {
            C24750yX.A0O("diskSerialCoroutineExecutor");
            throw C0RU.createAndThrow();
        }
        C50309OLe c50309OLe = new C50309OLe(mDCoreAuthoritativeStoreV1Impl, str, null, 1);
        C22712AqD.A00(mDCoreAuthoritativeStoreV1Impl, str, concurrentHashMap, c22712AqD, 2);
        objA00 = c46959MYd.A00(c22712AqD, c50309OLe);
        if (objA00 == c0ay) {
            return c0ay;
        }
        List<C46095Lq4> list2 = (List) objA00;
        concurrentHashMap2 = mDCoreAuthoritativeStoreV1Impl.A08;
        synchronized (concurrentHashMap2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A06(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        AbstractMap concurrentHashMap;
        if (C28997Dkn.A00(21, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg, 21);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (mDCoreAuthoritativeStoreV1Impl.A0J) {
                return mDCoreAuthoritativeStoreV1Impl.A09;
            }
            C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), "Loading threads from DB..");
            concurrentHashMap = new ConcurrentHashMap();
            C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
            if (c46959MYd == null) {
                C24750yX.A0O("diskSerialCoroutineExecutor");
                throw C0RU.createAndThrow();
            }
            C29011Dl1 c29011Dl1 = new C29011Dl1(mDCoreAuthoritativeStoreV1Impl, null, 3);
            c28997Dkn.A01 = mDCoreAuthoritativeStoreV1Impl;
            c28997Dkn.A02 = concurrentHashMap;
            c28997Dkn.A00 = 1;
            objA00 = c46959MYd.A00(c28997Dkn, c29011Dl1);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            concurrentHashMap = (AbstractMap) c28997Dkn.A02;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        Iterator itA10 = AbstractC22353AkE.A10(objA00);
        while (itA10.hasNext()) {
            C46115Lqi c46115Lqi = (C46115Lqi) itA10.next();
            String str = c46115Lqi.A04;
            C45843Ll8 c45843Ll8A01 = mDCoreAuthoritativeStoreV1Impl.A01(str, (byte[]) c46115Lqi.A01);
            if (c45843Ll8A01 != null) {
                concurrentHashMap.put(str, new C46115Lqi(c45843Ll8A01, str, c46115Lqi.A02, c46115Lqi.A03, c46115Lqi.A00));
            }
        }
        ConcurrentHashMap concurrentHashMap2 = mDCoreAuthoritativeStoreV1Impl.A09;
        synchronized (concurrentHashMap2) {
            if (mDCoreAuthoritativeStoreV1Impl.A0J) {
                String strA08 = A08(mDCoreAuthoritativeStoreV1Impl);
                C24750yX.A0G(strA08, 0);
                C18960nH.A0F(strA08, "Race conditiion detected when loading threads from DB");
            } else {
                concurrentHashMap2.clear();
                Iterator itA102 = AnonymousClass001.A10(concurrentHashMap);
                while (itA102.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                    concurrentHashMap2.put(AnonymousClass001.A0j(entryA13), (C46115Lqi) entryA13.getValue());
                }
                mDCoreAuthoritativeStoreV1Impl.A0J = true;
                C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), AbstractC10760Rg.A0i("Successfully hydrated ", " threads from DB into threadCache", concurrentHashMap.size()));
            }
        }
        return concurrentHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A07(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl2;
        if (C28997Dkn.A00(22, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg, 22);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (mDCoreAuthoritativeStoreV1Impl.A0I == null) {
                C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), "Loading auth store info from DB");
                C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
                if (c46959MYd != null) {
                    C29011Dl1 c29011Dl1 = new C29011Dl1(mDCoreAuthoritativeStoreV1Impl, null, 4);
                    c28997Dkn.A01 = mDCoreAuthoritativeStoreV1Impl;
                    c28997Dkn.A02 = mDCoreAuthoritativeStoreV1Impl;
                    c28997Dkn.A00 = 1;
                    objA00 = c46959MYd.A00(c28997Dkn, c29011Dl1);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    mDCoreAuthoritativeStoreV1Impl2 = mDCoreAuthoritativeStoreV1Impl;
                }
                C24750yX.A0O("diskSerialCoroutineExecutor");
                throw C0RU.createAndThrow();
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        mDCoreAuthoritativeStoreV1Impl2 = (MDCoreAuthoritativeStoreV1Impl) c28997Dkn.A02;
        mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c28997Dkn.A01;
        C0AX.A01(objA00);
        mDCoreAuthoritativeStoreV1Impl2.A0I = (C22775ArS) objA00;
        C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), "Successfully hydrated auth store info from DB!");
        if (mDCoreAuthoritativeStoreV1Impl.A0I != null) {
            C22775ArS c22775ArS = mDCoreAuthoritativeStoreV1Impl.A0I;
            BTO bto = new BTO(c22775ArS != null ? c22775ArS.A01 : null, "INBOX", "all", 17);
            C46959MYd c46959MYd2 = mDCoreAuthoritativeStoreV1Impl.A03;
            if (c46959MYd2 != null) {
                c46959MYd2.A01(new C36497HVq(bto, mDCoreAuthoritativeStoreV1Impl, (InterfaceC09350Kg) null, 16));
            }
            C24750yX.A0O("diskSerialCoroutineExecutor");
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static final String A08(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl) {
        String strA0O;
        String str = mDCoreAuthoritativeStoreV1Impl.A04;
        if (str == null || (strA0O = AbstractC10760Rg.A0O(str, '[', ']')) == null) {
            strA0O = "";
        }
        return AbstractC10760Rg.A0Z("MDCoreAuthoritativeStoreV1", strA0O);
    }

    private final Map A09() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(this.A09);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            C46115Lqi c46115Lqi = (C46115Lqi) entryA13.getValue();
            String str = c46115Lqi.A02;
            Map map = (Map) linkedHashMapA10.get(str);
            if (map != null) {
                map.put(key, c46115Lqi);
            } else {
                linkedHashMapA10.put(str, C05A.A07(AbstractC93754aD.A1b(key, c46115Lqi)));
            }
        }
        return C05A.A0A(linkedHashMapA10);
    }

    public static boolean A0A(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, C0WC c0wc) {
        return c0wc.AH4(c0wc.getValue(), mDCoreAuthoritativeStoreV1Impl.A09());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0B(InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        Long lValueOf;
        C40177J3r c40177J3r;
        if (C43307Kcp.A01(22, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 22);
            }
        }
        Object obj = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            if (A07(this, c43307Kcp) == c0ay) {
                return c0ay;
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c43307Kcp.A01;
            C0AX.A01(obj);
        }
        C22775ArS c22775ArS = mDCoreAuthoritativeStoreV1Impl.A0I;
        if (c22775ArS != null) {
            long j = c22775ArS.A00;
            byte[] bArr = (byte[]) c22775ArS.A01;
            if (bArr != null) {
                AuthStoreInfoData.Companion companion = AuthStoreInfoData.Companion;
                AuthStoreInfoData authStoreInfoData = (AuthStoreInfoData) AuthStoreInfoData.A04.A00(AbstractC44810L6p.A0v(bArr), C50251OIn.A00);
                lValueOf = authStoreInfoData != null ? Long.valueOf(authStoreInfoData.A00) : null;
                Long l = new Long(j);
                c40177J3r = new C40177J3r();
                c40177J3r.A00 = l;
            }
        } else {
            lValueOf = null;
            c40177J3r = new C40177J3r();
            c40177J3r.A00 = null;
        }
        c40177J3r.A01 = lValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40177J3r;
    }

    @Override // p000X.OYv
    public void ANh(Long l, String str) {
        synchronized (this) {
            this.A09.remove(str);
            this.A08.remove(str);
            do {
            } while (!A0A(this, this.A0H));
        }
        String strA08 = A08(this);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("delete thread: ");
        sbA0k.append(str);
        C24750yX.A0I(strA08, AnonymousClass001.A0Z(l, " with sequenceId: ", sbA0k));
        C46959MYd c46959MYd = this.A03;
        if (c46959MYd == null) {
            C24750yX.A0O("diskSerialCoroutineExecutor");
            throw C0RU.createAndThrow();
        }
        c46959MYd.A01(new C22550AnU(this, str, null, 46));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x006b  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object BIr(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        Object obj;
        if (C28997Dkn.A00(20, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 20);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C46115Lqi c46115Lqi = (C46115Lqi) this.A09.get(str);
            if (c46115Lqi != null && (obj = c46115Lqi.A01) != null) {
                return obj;
            }
            C46959MYd c46959MYd = this.A03;
            if (c46959MYd == null) {
                C24750yX.A0O("diskSerialCoroutineExecutor");
                throw C0RU.createAndThrow();
            }
            C50309OLe c50309OLe = new C50309OLe(this, str, null, 0);
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = str;
            c28997Dkn.A00 = 1;
            objA00 = c46959MYd.A00(c28997Dkn, c50309OLe);
            if (objA00 == c0ay) {
                return c0ay;
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str = (String) c28997Dkn.A02;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        byte[] bArr = (byte[]) objA00;
        if (bArr != null) {
            return mDCoreAuthoritativeStoreV1Impl.A01(str, bArr);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0041  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object BJD(InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        if (C43307Kcp.A01(23, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 23);
            }
        }
        Object obj = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            if (A06(this, c43307Kcp) == c0ay) {
                return c0ay;
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c43307Kcp.A01;
            C0AX.A01(obj);
        }
        C0WC c0wc = mDCoreAuthoritativeStoreV1Impl.A0H;
        while (!A0A(mDCoreAuthoritativeStoreV1Impl, c0wc)) {
        }
        return c0wc;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x007f A[Catch: Exception -> 0x0207, TryCatch #3 {Exception -> 0x0207, blocks: (B:169:0x01f6, B:170:0x01ff, B:130:0x00a8, B:131:0x00ab, B:125:0x0079, B:127:0x007f, B:135:0x00ef, B:137:0x010a, B:139:0x015a, B:140:0x0163, B:141:0x0164, B:133:0x00e5, B:134:0x00ee, B:124:0x0063), top: B:200:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00e5 A[Catch: Exception -> 0x0207, TryCatch #3 {Exception -> 0x0207, blocks: (B:169:0x01f6, B:170:0x01ff, B:130:0x00a8, B:131:0x00ab, B:125:0x0079, B:127:0x007f, B:135:0x00ef, B:137:0x010a, B:139:0x015a, B:140:0x0163, B:141:0x0164, B:133:0x00e5, B:134:0x00ee, B:124:0x0063), top: B:200:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00ef A[Catch: Exception -> 0x0207, TRY_LEAVE, TryCatch #3 {Exception -> 0x0207, blocks: (B:169:0x01f6, B:170:0x01ff, B:130:0x00a8, B:131:0x00ab, B:125:0x0079, B:127:0x007f, B:135:0x00ef, B:137:0x010a, B:139:0x015a, B:140:0x0163, B:141:0x0164, B:133:0x00e5, B:134:0x00ee, B:124:0x0063), top: B:200:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01de  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x00a4 -> B:131:0x00ab). Please report as a decompilation issue!!! */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DDX(C46070LpX c46070LpX, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) throws Exception {
        OLY oly;
        Object value;
        C08540Fu c08540FuA0E;
        List listA0t;
        Object objA0t;
        List listA0t2;
        C03G c03gA0x;
        Iterator it;
        Object value2;
        Map mapA0A;
        C46070LpX c46070LpX2 = c46070LpX;
        Function1 function12 = function1;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = this;
        if (interfaceC09350Kg instanceof OLY) {
            oly = (OLY) interfaceC09350Kg;
            int i = oly.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                oly.label = i - Integer.MIN_VALUE;
            } else {
                oly = new OLY(mDCoreAuthoritativeStoreV1Impl, interfaceC09350Kg);
            }
        }
        Object obj = oly.result;
        C0AY c0ay = C0AY.A02;
        int i2 = oly.label;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                listA0t = AnonymousClass001.A0t();
                objA0t = AnonymousClass001.A0t();
                listA0t2 = AnonymousClass001.A0t();
                c03gA0x = AbstractC22352AkD.A0x();
                it = c46070LpX2.A03.iterator();
                if (it.hasNext()) {
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        C0AX.A01(obj);
                        throw AnonymousClass001.A0R("getMessageId");
                    }
                    if (i2 == 3) {
                        Throwable th = (Throwable) oly.L$0;
                        C0AX.A01(obj);
                        throw th;
                    }
                    if (i2 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C46071LpY c46071LpY = (C46071LpY) oly.L$8;
                it = (Iterator) oly.L$7;
                c03gA0x = (C03G) oly.L$6;
                listA0t2 = (List) oly.L$5;
                objA0t = oly.L$4;
                listA0t = (List) oly.L$3;
                function12 = (Function1) oly.L$2;
                c46070LpX2 = (C46070LpX) oly.L$1;
                mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) oly.L$0;
                C0AX.A01(obj);
                String str = c46071LpY.A03;
                listA0t2.add(new C23944BRv(str, null, 3, false));
                listA0t.add(new C46115Lqi(c46071LpY.A00, str, c46071LpY.A01, c46071LpY.A05, c46071LpY.A02));
                Iterator it2 = c46071LpY.A04.iterator();
                if (it2.hasNext()) {
                    it2.next();
                    throw AnonymousClass001.A0R("getMessageId");
                }
                if (it.hasNext()) {
                    c46071LpY = (C46071LpY) it.next();
                    oly.L$0 = mDCoreAuthoritativeStoreV1Impl;
                    oly.L$1 = c46070LpX2;
                    oly.L$2 = function12;
                    oly.L$3 = listA0t;
                    oly.L$4 = objA0t;
                    oly.L$5 = listA0t2;
                    oly.L$6 = c03gA0x;
                    oly.L$7 = it;
                    oly.L$8 = c46071LpY;
                    oly.L$9 = null;
                    oly.L$10 = null;
                    oly.label = 1;
                    if (A02(c46071LpY, mDCoreAuthoritativeStoreV1Impl, oly) == c0ay) {
                        return c0ay;
                    }
                    String str2 = c46071LpY.A03;
                    listA0t2.add(new C23944BRv(str2, null, 3, false));
                    listA0t.add(new C46115Lqi(c46071LpY.A00, str2, c46071LpY.A01, c46071LpY.A05, c46071LpY.A02));
                    Iterator it22 = c46071LpY.A04.iterator();
                    if (it22.hasNext()) {
                    }
                    if (it.hasNext()) {
                        AuthStoreInfoData.Companion companion = AuthStoreInfoData.Companion;
                        long j = c46070LpX2.A00;
                        Long l = (Long) c03gA0x.element;
                        Boolean bool = c46070LpX2.A02;
                        AuthStoreInfoData authStoreInfoData = new AuthStoreInfoData();
                        authStoreInfoData.A00 = j;
                        authStoreInfoData.A03 = null;
                        authStoreInfoData.A02 = l;
                        authStoreInfoData.A01 = bool;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String str3 = mDCoreAuthoritativeStoreV1Impl.A05;
                        long j2 = c46070LpX2.A01;
                        C5I5 c5i5 = C5I4.A03;
                        C50251OIn c50251OIn = C50251OIn.A00;
                        String strA01 = c5i5.A01(authStoreInfoData, c50251OIn);
                        Charset charset = AnonymousClass062.A05;
                        C22775ArS c22775ArS = new C22775ArS(str3, AbstractC93744aC.A1Z(strA01, charset), j2);
                        BTO bto = new BTO(AbstractC93744aC.A1Z(c5i5.A01(authStoreInfoData, c50251OIn), charset), "INBOX", "all", 17);
                        mDCoreAuthoritativeStoreV1Impl.A0I = c22775ArS;
                        mDCoreAuthoritativeStoreV1Impl.A06.put(AbstractC10760Rg.A0b("INBOX", "all", ':'), bto);
                        C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
                        if (c46959MYd == null) {
                            C24750yX.A0O("diskSerialCoroutineExecutor");
                            throw C0RU.createAndThrow();
                        }
                        c46959MYd.A01(new C22715AqH(mDCoreAuthoritativeStoreV1Impl, bto, c22775ArS, listA0t2, listA0t, objA0t, (InterfaceC09350Kg) null, 14));
                        Iterator it3 = mDCoreAuthoritativeStoreV1Impl.A0D.iterator();
                        while (it3.hasNext()) {
                            C27545Cx7 c27545Cx7 = ((TBQ) it3.next()).A00.A04;
                            synchronized (c27545Cx7) {
                                c27545Cx7.A01.clear();
                                c27545Cx7.A02.clear();
                            }
                        }
                        while (!A0A(mDCoreAuthoritativeStoreV1Impl, mDCoreAuthoritativeStoreV1Impl.A0H)) {
                        }
                        C0WC c0wc = mDCoreAuthoritativeStoreV1Impl.A0G;
                        do {
                            value2 = c0wc.getValue();
                            ConcurrentHashMap concurrentHashMap = mDCoreAuthoritativeStoreV1Impl.A08;
                            synchronized (concurrentHashMap) {
                                mapA0A = C05A.A0A(concurrentHashMap);
                            }
                        } while (!c0wc.AH4(value2, mapA0A));
                        oly.L$0 = null;
                        oly.L$1 = null;
                        oly.L$2 = null;
                        oly.L$3 = null;
                        oly.L$4 = null;
                        oly.L$5 = null;
                        oly.L$6 = null;
                        oly.L$7 = null;
                        oly.L$8 = null;
                        oly.L$9 = null;
                        oly.L$10 = null;
                        oly.label = 4;
                        if (function12.invoke(oly) == c0ay) {
                            return c0ay;
                        }
                        return C0Es.A00;
                    }
                }
            }
        } catch (Exception e) {
            String strA08 = A08(mDCoreAuthoritativeStoreV1Impl);
            boolean zA1X = AbstractC165627oS.A1X(1, strA08, "Failed to store inbox snapshot");
            C18960nH.A0H(strA08, "Failed to store inbox snapshot", e);
            oly.L$0 = e;
            oly.L$1 = null;
            oly.L$2 = null;
            oly.L$3 = null;
            oly.L$4 = null;
            oly.L$5 = null;
            oly.L$6 = null;
            oly.L$7 = null;
            oly.L$8 = null;
            oly.L$9 = null;
            oly.L$10 = null;
            oly.label = 3;
            C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), "Resetting in-memory store and flags..");
            synchronized (mDCoreAuthoritativeStoreV1Impl) {
                mDCoreAuthoritativeStoreV1Impl.A09.clear();
                mDCoreAuthoritativeStoreV1Impl.A08.clear();
                mDCoreAuthoritativeStoreV1Impl.A0I = null;
                mDCoreAuthoritativeStoreV1Impl.A06.clear();
                mDCoreAuthoritativeStoreV1Impl.A07.clear();
                C0WC c0wc2 = mDCoreAuthoritativeStoreV1Impl.A0H;
                do {
                    value = c0wc2.getValue();
                    c08540FuA0E = C05A.A0E();
                } while (!c0wc2.AH4(value, c08540FuA0E));
                C0WC c0wc3 = mDCoreAuthoritativeStoreV1Impl.A0G;
                while (!c0wc3.AH4(c0wc3.getValue(), c08540FuA0E)) {
                }
                mDCoreAuthoritativeStoreV1Impl.A0J = zA1X;
                C24750yX.A0I(A08(mDCoreAuthoritativeStoreV1Impl), "Successfully reset in-memory store and flags!");
                throw e;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DDZ(Long l, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr, long j, boolean z) {
        OLX olx;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        String str3 = str;
        String str4 = str2;
        byte[] bArr2 = bArr;
        Object obj = l;
        long j2 = j;
        boolean z2 = z;
        if (interfaceC09350Kg instanceof OLX) {
            olx = (OLX) interfaceC09350Kg;
            if (olx.f3040$t == 0) {
                int i = olx.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    olx.A00 = i - Integer.MIN_VALUE;
                } else {
                    olx = new OLX(this, interfaceC09350Kg, 0);
                }
            }
        }
        Object obj2 = olx.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = olx.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            MessengerMessageModel messengerMessageModelA00 = A00(str3, str4, bArr2);
            if (messengerMessageModelA00 != null) {
                olx.A02 = this;
                olx.A03 = str3;
                olx.A04 = str4;
                olx.A05 = bArr2;
                olx.A06 = obj;
                olx.A01 = j2;
                olx.A08 = z2;
                olx.A00 = 1;
                if (A04(this, messengerMessageModelA00, str3, str4, olx, true, z2) == c0ay) {
                    return c0ay;
                }
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z2 = olx.A08;
            j2 = olx.A01;
            obj = olx.A06;
            bArr2 = (byte[]) olx.A05;
            str4 = (String) olx.A04;
            str3 = (String) olx.A03;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) olx.A02;
            C0AX.A01(obj2);
        }
        String strA08 = A08(mDCoreAuthoritativeStoreV1Impl);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("update message: ");
        sbA0k.append(str4);
        C24750yX.A0I(strA08, AnonymousClass001.A0Z(obj, " with sequenceId: ", sbA0k));
        C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
        if (c46959MYd == null) {
            C24750yX.A0O("diskSerialCoroutineExecutor");
            throw C0RU.createAndThrow();
        }
        c46959MYd.A01(new MDCoreAuthoritativeStoreV1Impl$storeOrUpdateMessage$3(mDCoreAuthoritativeStoreV1Impl, str4, str3, null, bArr2, j2, z2));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DDa(Long l, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr, long j) {
        OLU olu;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        C46959MYd c46959MYd;
        String str4 = str;
        String str5 = str2;
        byte[] bArr2 = bArr;
        Long l2 = l;
        String str6 = str3;
        long j2 = j;
        if (interfaceC09350Kg instanceof OLU) {
            olu = (OLU) interfaceC09350Kg;
            int i = olu.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olu.label = i - Integer.MIN_VALUE;
            } else {
                olu = new OLU(this, interfaceC09350Kg);
            }
        }
        Object obj = olu.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olu.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            String strA08 = A08(this);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1F("Attempting to update thread ", str4, " with delta[seqId=", sbA0k);
            sbA0k.append(l2);
            C24750yX.A0I(strA08, AnonymousClass001.A0g(sbA0k, ']'));
            C45843Ll8 c45843Ll8A01 = A01(str4, bArr2);
            if (c45843Ll8A01 == null) {
                mDCoreAuthoritativeStoreV1Impl = this;
                c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
                if (c46959MYd != null) {
                    C24750yX.A0O("diskSerialCoroutineExecutor");
                    throw C0RU.createAndThrow();
                }
                c46959MYd.A01(new MDCoreAuthoritativeStoreV1Impl$storeThread$3(mDCoreAuthoritativeStoreV1Impl, l2, str4, str5, str6, null, bArr2, j2));
                return C0Es.A00;
            }
            olu.L$0 = this;
            olu.L$1 = str4;
            olu.L$2 = str5;
            olu.L$3 = bArr2;
            olu.L$4 = l2;
            olu.L$5 = str6;
            olu.J$0 = j2;
            olu.label = 1;
            if (A03(this, c45843Ll8A01, str4, str5, str6, olu, j2, true) == c0ay) {
                return c0ay;
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j2 = olu.J$0;
            str6 = (String) olu.L$5;
            l2 = (Long) olu.L$4;
            bArr2 = (byte[]) olu.L$3;
            str5 = (String) olu.L$2;
            str4 = (String) olu.L$1;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) olu.L$0;
            C0AX.A01(obj);
        }
        String strA082 = A08(mDCoreAuthoritativeStoreV1Impl);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        AnonymousClass001.A1F("Successfully updated cache for thread ", str4, " with delta[seqId=", sbA0k2);
        sbA0k2.append(l2);
        C24750yX.A0I(strA082, AnonymousClass001.A0g(sbA0k2, ']'));
        c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
        if (c46959MYd != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0180  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DDb(Long l, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr, byte[] bArr2, long j, long j2, boolean z) {
        OLZ olz;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        C46959MYd c46959MYd;
        String str5 = str2;
        String str6 = str3;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        String str7 = str;
        Long l2 = l;
        long j3 = j;
        String str8 = str4;
        long j4 = j2;
        boolean z2 = z;
        if (interfaceC09350Kg instanceof OLZ) {
            olz = (OLZ) interfaceC09350Kg;
            int i = olz.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olz.label = i - Integer.MIN_VALUE;
            } else {
                olz = new OLZ(this, interfaceC09350Kg);
            }
        }
        Object obj = olz.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olz.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            String strA08 = A08(this);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1F("Attempting to update cache with message ", str5, " for thread ", sbA0k);
            sbA0k.append(str7);
            sbA0k.append(" with delta[seqId=");
            sbA0k.append(l2);
            C24750yX.A0I(strA08, C18P.A0p(sbA0k));
            C45843Ll8 c45843Ll8A01 = A01(str7, bArr3);
            if (c45843Ll8A01 != null) {
                olz.L$0 = this;
                olz.L$1 = str7;
                olz.L$2 = str5;
                olz.L$3 = str6;
                olz.L$4 = bArr3;
                olz.L$5 = bArr4;
                olz.L$6 = l2;
                olz.L$7 = str8;
                olz.J$0 = j3;
                olz.J$1 = j4;
                olz.Z$0 = z2;
                olz.label = 1;
                if (A03(this, c45843Ll8A01, str7, str6, str8, olz, j3, true) == c0ay) {
                    return c0ay;
                }
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                z2 = olz.Z$0;
                j4 = olz.J$1;
                j3 = olz.J$0;
                str8 = (String) olz.L$7;
                l2 = (Long) olz.L$6;
                bArr4 = (byte[]) olz.L$5;
                bArr3 = (byte[]) olz.L$4;
                str6 = (String) olz.L$3;
                str5 = (String) olz.L$2;
                str7 = (String) olz.L$1;
                mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) olz.L$0;
                C0AX.A01(obj);
                String strA082 = A08(mDCoreAuthoritativeStoreV1Impl);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                AnonymousClass001.A1F("Successfully updated cache with message ", str5, " for thread ", sbA0k2);
                sbA0k2.append(str7);
                sbA0k2.append(" with delta[seqId=");
                sbA0k2.append(l2);
                C24750yX.A0I(strA082, C18P.A0p(sbA0k2));
                C46115Lqi c46115Lqi = new C46115Lqi(j3, str7, str6, bArr3, str8);
                C46095Lq4 c46095Lq4 = new C46095Lq4(str5, j4, str7, bArr4);
                c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
                if (c46959MYd != null) {
                    C24750yX.A0O("diskSerialCoroutineExecutor");
                    throw C0RU.createAndThrow();
                }
                c46959MYd.A01(new MDCoreAuthoritativeStoreV1Impl$storeThreadMessage$4(c46095Lq4, c46115Lqi, mDCoreAuthoritativeStoreV1Impl, l2, str5, str7, null, z2));
                return C0Es.A00;
            }
            z2 = olz.Z$0;
            j4 = olz.J$1;
            j3 = olz.J$0;
            str8 = (String) olz.L$7;
            l2 = (Long) olz.L$6;
            bArr4 = (byte[]) olz.L$5;
            bArr3 = (byte[]) olz.L$4;
            str6 = (String) olz.L$3;
            str5 = (String) olz.L$2;
            str7 = (String) olz.L$1;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) olz.L$0;
            C0AX.A01(obj);
        }
        MessengerMessageModel messengerMessageModelA00 = mDCoreAuthoritativeStoreV1Impl.A00(str7, str5, bArr4);
        if (messengerMessageModelA00 != null) {
            olz.L$0 = mDCoreAuthoritativeStoreV1Impl;
            olz.L$1 = str7;
            olz.L$2 = str5;
            olz.L$3 = str6;
            olz.L$4 = bArr3;
            olz.L$5 = bArr4;
            olz.L$6 = l2;
            olz.L$7 = str8;
            olz.J$0 = j3;
            olz.J$1 = j4;
            olz.Z$0 = z2;
            olz.label = 2;
            if (A04(mDCoreAuthoritativeStoreV1Impl, messengerMessageModelA00, str7, str5, olz, true, z2) == c0ay) {
                return c0ay;
            }
        }
        String strA0822 = A08(mDCoreAuthoritativeStoreV1Impl);
        StringBuilder sbA0k22 = AnonymousClass001.A0k();
        AnonymousClass001.A1F("Successfully updated cache with message ", str5, " for thread ", sbA0k22);
        sbA0k22.append(str7);
        sbA0k22.append(" with delta[seqId=");
        sbA0k22.append(l2);
        C24750yX.A0I(strA0822, C18P.A0p(sbA0k22));
        C46115Lqi c46115Lqi2 = new C46115Lqi(j3, str7, str6, bArr3, str8);
        C46095Lq4 c46095Lq42 = new C46095Lq4(str5, j4, str7, bArr4);
        c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
        if (c46959MYd != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x004a  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DDc(C46071LpY c46071LpY, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        Object obj;
        Object value;
        Map mapA0A;
        if (C28997Dkn.A00(23, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 23);
            }
        }
        Object obj2 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = c46071LpY;
            c28997Dkn.A00 = 1;
            if (A02(c46071LpY, this, c28997Dkn) == c0ay) {
                return c0ay;
            }
            mDCoreAuthoritativeStoreV1Impl = this;
            obj = c46071LpY;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj3 = c28997Dkn.A02;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) c28997Dkn.A01;
            C0AX.A01(obj2);
            obj = obj3;
        }
        C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
        if (c46959MYd == null) {
            C24750yX.A0O("diskSerialCoroutineExecutor");
            throw C0RU.createAndThrow();
        }
        c46959MYd.A01(new C29049DmB(mDCoreAuthoritativeStoreV1Impl, obj, null, 35));
        while (!A0A(mDCoreAuthoritativeStoreV1Impl, mDCoreAuthoritativeStoreV1Impl.A0H)) {
        }
        C0WC c0wc = mDCoreAuthoritativeStoreV1Impl.A0G;
        do {
            value = c0wc.getValue();
            ConcurrentHashMap concurrentHashMap = mDCoreAuthoritativeStoreV1Impl.A08;
            synchronized (concurrentHashMap) {
                mapA0A = C05A.A0A(concurrentHashMap);
            }
        } while (!c0wc.AH4(value, mapA0A));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x005e  */
    @Override // p000X.OYv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DJ8(InterfaceC09350Kg interfaceC09350Kg, long j) {
        HIZ hiz;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl;
        if (HIZ.A01(6, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(this, interfaceC09350Kg, 6);
            }
        }
        Object obj = hiz.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            hiz.A02 = this;
            hiz.A01 = j;
            hiz.A00 = 1;
            if (A07(this, hiz) == c0ay) {
                return c0ay;
            }
            mDCoreAuthoritativeStoreV1Impl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j = hiz.A01;
            mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) hiz.A02;
            C0AX.A01(obj);
        }
        C22775ArS c22775ArS = mDCoreAuthoritativeStoreV1Impl.A0I;
        if (c22775ArS != null) {
            String str = c22775ArS.A02;
            byte[] bArr = (byte[]) c22775ArS.A01;
            C24750yX.A0G(str, 0);
            C22775ArS c22775ArS2 = new C22775ArS(str, bArr, j);
            mDCoreAuthoritativeStoreV1Impl.A0I = c22775ArS2;
            C46959MYd c46959MYd = mDCoreAuthoritativeStoreV1Impl.A03;
            if (c46959MYd == null) {
                C24750yX.A0O("diskSerialCoroutineExecutor");
                throw C0RU.createAndThrow();
            }
            c46959MYd.A01(new C36497HVq(c22775ArS2, mDCoreAuthoritativeStoreV1Impl, (InterfaceC09350Kg) null, 17));
        }
        return C0Es.A00;
    }
}
