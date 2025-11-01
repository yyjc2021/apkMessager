package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.api.FQLFetchInterstitialResult;
import com.facebook.interstitial.api.GraphQLInterstitialsResult;
import com.facebook.interstitial.configuration.InterstitialConfigurationComponent;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ArrayListMultimap;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: X.2jQ */
/* loaded from: classes2.dex */
public final class C58342jQ implements CallerContextable {
    public static final String __redex_internal_original_name = "InterstitialManager";
    public int A00;
    public int A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public N1k A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D = C273318u.A00(131101);
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;

    public C58342jQ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0A = C273318u.A01(contextA00, 16989);
        this.A0C = C273518x.A00(65663);
        this.A0B = C273518x.A00(65727);
        this.A09 = C273518x.A00(131160);
        this.A07 = C273518x.A00(65933);
        this.A0E = C273518x.A00(131128);
        this.A0F = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
        this.A0G = C273318u.A00(131102);
        this.A06 = C273518x.A00(131672);
        this.A08 = C273318u.A00(131655);
        this.A00 = Integer.MIN_VALUE;
        this.A01 = Integer.MIN_VALUE;
        this.A02 = "";
    }

    private final int A00() {
        A01(this).A00();
        try {
            int iAtr = this.A01;
            if (iAtr == Integer.MIN_VALUE) {
                iAtr = ((FbSharedPreferences) this.A0C.A00.get()).Atr(AbstractC58442ja.A01, 0);
                this.A01 = iAtr;
            }
            A01(this).A01();
            return iAtr;
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    public static final C58352jR A01(C58342jQ c58342jQ) {
        return (C58352jR) c58342jQ.A0G.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0086 A[Catch: all -> 0x013a, TryCatch #1 {all -> 0x013a, blocks: (B:67:0x000a, B:69:0x0029, B:71:0x003b, B:72:0x0044, B:83:0x005b, B:85:0x005f, B:86:0x0086, B:89:0x009a, B:91:0x009e, B:93:0x00a2, B:94:0x00b6, B:95:0x00b7, B:103:0x00dc, B:104:0x00dd, B:105:0x00e1, B:107:0x00e7, B:109:0x0119), top: B:122:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC58382jU A02(FbUserSession fbUserSession, C58342jQ c58342jQ, InterstitialTrigger interstitialTrigger, Class cls) {
        ArrayList arrayList;
        int i;
        C58412jX c58412jX;
        C02M.A07("InterstitialManager#getBestInterstitialForTrigger(%s)", interstitialTrigger, -1293156697);
        try {
            c58342jQ.A0D.A00.get();
            C24750yX.A0G(fbUserSession, 0);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158469529872191L)) {
                Map map = ((C58402jW) C1C7.A01(null, null, fbUserSession, 16838)).A00;
                if (map.containsKey(C58412jX.class)) {
                    c58412jX = (C58412jX) map.get(C58412jX.class);
                    c58412jX.getClass();
                } else {
                    c58412jX = null;
                }
                int i2 = interstitialTrigger.A00;
                if ((i2 == 118 || i2 == 157 || i2 == 21 || i2 == 332) && c58412jX != null && c58412jX.A00) {
                    C48626NDa c48626NDa = (C48626NDa) C273418w.A0D(((C58422jY) C1C7.A01(null, null, fbUserSession, 131103)).A00);
                    ((HashSet) c48626NDa.A04.getValue()).add(interstitialTrigger);
                    C48626NDa.A00(c48626NDa);
                    c58342jQ.A0H(fbUserSession, interstitialTrigger, null, false);
                    i = 1236365572;
                } else {
                    c58342jQ.A0F(fbUserSession, interstitialTrigger);
                    c58342jQ.A0E(fbUserSession, interstitialTrigger);
                    C58432jZ c58432jZ = (C58432jZ) A09(fbUserSession).get(interstitialTrigger);
                    if (c58432jZ == null) {
                        i = 78412421;
                    } else {
                        if (!c58432jZ.A05 && !c58432jZ.A05) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Trigger ");
                            sbA0k.append(c58432jZ.A00);
                            throw AnonymousClass001.A0Q(" is not know to be fully restored!", sbA0k);
                        }
                        synchronized (c58432jZ) {
                            try {
                                SortedSet sortedSet = c58432jZ.A04;
                                arrayList = new ArrayList(sortedSet.size());
                                Iterator it = sortedSet.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C119355jx) it.next()).A01);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i = 1713837559;
                                break;
                            }
                            C119105jB c119105jB = (C119105jB) it2.next();
                            InterfaceC58382jU interfaceC58382jUA00 = c119105jB.A00();
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c58342jQ.A0E.A00.get();
                            lightweightQuickPerformanceLogger.markerStart(196627);
                            lightweightQuickPerformanceLogger.markerTag(196627, interstitialTrigger.toString());
                            String str = c119105jB.A02;
                            lightweightQuickPerformanceLogger.markerTag(196627, str);
                            Integer numA06 = A06(fbUserSession, c58342jQ, c119105jB, interstitialTrigger);
                            lightweightQuickPerformanceLogger.markerEnd(196627, (short) 2);
                            if (numA06 == C0RG.A00) {
                                c58342jQ.A0G(fbUserSession, interstitialTrigger, str, "getBestInterstitialForTrigger", null);
                                c58342jQ.A0H(fbUserSession, interstitialTrigger, str, true);
                                interfaceC58382jU = cls.isInstance(interfaceC58382jUA00) ? interfaceC58382jUA00 : null;
                                i = -1438733813;
                            }
                        }
                    }
                }
            }
            C02M.A00(i);
            return interfaceC58382jU;
        } catch (Throwable th2) {
            C02M.A00(-1180907847);
            throw th2;
        }
    }

    private final InterfaceC58382jU A03(FbUserSession fbUserSession, Class cls, String str, String str2) {
        C02M.A05("InterstitialManager#getInterstitialControllerForId", 1141085578);
        try {
            InterfaceC58382jU interfaceC58382jUA00 = ((MZ8) this.A0A.A00.get()).A00(fbUserSession, str);
            if (cls.isInstance(interfaceC58382jUA00)) {
                C24750yX.A0K(interfaceC58382jUA00, "null cannot be cast to non-null type T of com.facebook.interstitial.manager.InterstitialControllersHolder.getController");
                if (interfaceC58382jUA00 != null) {
                    A01(this).A00();
                    try {
                        C02M.A05("InterstitialManager#restoreControllersIfNeeded", -1875856461);
                        try {
                            String strAuD = interfaceC58382jUA00.AuD();
                            if (!A0R(fbUserSession, strAuD)) {
                                List listSingletonList = Collections.singletonList(strAuD);
                                C24750yX.A0C(listSingletonList);
                                A0K(fbUserSession, str2, listSingletonList);
                            }
                            C02M.A00(172885040);
                            A01(this).A01();
                        } catch (Throwable th) {
                            C02M.A00(936831642);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        A0M(this);
                        throw th2;
                    }
                }
            } else {
                interfaceC58382jUA00 = null;
            }
            C02M.A00(1252327427);
            return interfaceC58382jUA00;
        } catch (Throwable th3) {
            C02M.A00(-641335168);
            throw th3;
        }
    }

    public static final C119105jB A04(FbUserSession fbUserSession, C58342jQ c58342jQ, InterstitialTrigger interstitialTrigger, Class cls, String str) {
        A0N(c58342jQ);
        try {
            C119105jB c119105jB = null;
            c58342jQ.A0F(fbUserSession, interstitialTrigger);
            if (cls != null) {
                c58342jQ.A0E(fbUserSession, interstitialTrigger);
            }
            C58432jZ c58432jZ = (C58432jZ) A09(fbUserSession).get(interstitialTrigger);
            if (c58432jZ != null) {
                if (!c58432jZ.A05) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Trigger ");
                    sbA0k.append(c58432jZ.A00);
                    throw AnonymousClass001.A0Q(" is not know to be fully restored!", sbA0k);
                }
                synchronized (c58432jZ) {
                    try {
                        C24750yX.A0G(str, 0);
                        if (!c58432jZ.A05) {
                            throw AnonymousClass001.A0P("Before checking contain trigger controllers must be known to be fully restored!");
                        }
                        C119355jx c119355jx = (C119355jx) c58432jZ.A03.get(str);
                        c119105jB = c119355jx == null ? null : c119355jx.A01;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return c119105jB;
        } finally {
            A0M(c58342jQ);
        }
    }

    @NeverInline
    public static final C58432jZ A05(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, String str) {
        Map mapA09 = A09(fbUserSession);
        C58432jZ c58432jZ = (C58432jZ) mapA09.get(interstitialTrigger);
        if (c58432jZ != null) {
            return c58432jZ;
        }
        C58432jZ c58432jZ2 = new C58432jZ(interstitialTrigger, str);
        mapA09.put(interstitialTrigger, c58432jZ2);
        return c58432jZ2;
    }

    public static final Integer A06(FbUserSession fbUserSession, C58342jQ c58342jQ, C119105jB c119105jB, InterstitialTrigger interstitialTrigger) {
        InterfaceC76453fL interfaceC76453fL;
        if (c119105jB != null) {
            InterfaceC58382jU interfaceC58382jUA00 = c119105jB.A00();
            synchronized (c119105jB) {
                interfaceC76453fL = c119105jB.A00;
            }
            if (interfaceC58382jUA00 == null) {
                C18960nH.A0B(C58342jQ.class, "Interstitial with id %s is not initialized!", c119105jB.A02);
                return C0RG.A0j;
            }
            if (interfaceC76453fL != null) {
                long jB0Y = interfaceC58382jUA00.B0Y();
                if (jB0Y > 0) {
                    if (C273418w.A00(c58342jQ.A09) < C273418w.A0B(c58342jQ.A0C).AxM(((C58452jb) C1C7.A05(fbUserSession, 131100)).A03(interfaceC58382jUA00.AuD()), 0L) + jB0Y) {
                        return C0RG.A0Y;
                    }
                }
                int iAy6 = interfaceC76453fL.Ay6();
                return (iAy6 <= 0 || ((C100884nR) C273418w.A0D(c58342jQ.A0F)).A03("interstitial_views", c119105jB.A02) < iAy6) ? interfaceC58382jUA00.BFQ(interstitialTrigger) != EnumC1288965i.A02 ? C0RG.A0C : C0RG.A00 : C0RG.A0N;
            }
        }
        return C0RG.A01;
    }

    private final String A07() {
        String strA01;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323577804378446L)) {
            A01(this).A00();
            try {
                strA01 = new C64352vo(20).A01();
                if (strA01 == null) {
                    strA01 = "";
                }
                A01(this).A01();
            } catch (Throwable th) {
                A0M(this);
                throw th;
            }
        } else {
            strA01 = new C64352vo(20).A01();
            if (strA01 == null) {
                return "";
            }
        }
        return strA01;
    }

    private final String A08(FbUserSession fbUserSession) {
        A01(this).A00();
        try {
            String str = this.A02;
            if ("".equals(str)) {
                String strBGH = ((FbSharedPreferences) this.A0C.A00.get()).BGH((C28051Cd) ((C58452jb) C1C7.A01(null, null, fbUserSession, 131100)).A08.getValue());
                String str2 = strBGH != null ? strBGH : "";
                this.A02 = str2;
                str = str2;
            }
            A01(this).A01();
            return str;
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    public static final Map A09(FbUserSession fbUserSession) {
        return ((C58422jY) C1C7.A01(null, null, fbUserSession, 131103)).A02;
    }

    public static final Set A0A(FbUserSession fbUserSession, C58342jQ c58342jQ, String str, List list) {
        InterfaceC58382jU interfaceC58382jUA00;
        if (list.isEmpty()) {
            return C18170lm.A00;
        }
        HashSet hashSet = new HashSet();
        C02M.A05("InterstitialManager#forceRestoreTriggerStateFromInsterstitialResult", 2082071834);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c58342jQ.A0E.A00.get();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC76453fL interfaceC76453fL = (InterfaceC76453fL) it.next();
                String strB2s = interfaceC76453fL.B2s();
                lightweightQuickPerformanceLogger.markerStart(196628);
                if (strB2s != null) {
                    try {
                        lightweightQuickPerformanceLogger.markerTag(196628, strB2s);
                    } finally {
                    }
                }
                if (strB2s != null && (interfaceC58382jUA00 = ((MZ8) c58342jQ.A0A.A00.get()).A00(fbUserSession, strB2s)) != null) {
                    A01(c58342jQ).A00();
                    try {
                        String strAuD = interfaceC58382jUA00.AuD();
                        Map map = ((C58422jY) C1C7.A01(null, null, fbUserSession, 131103)).A01;
                        C119105jB c119105jB = (C119105jB) map.get(strAuD);
                        if (c119105jB == null) {
                            c119105jB = new C119105jB(interfaceC58382jUA00);
                            map.put(strAuD, c119105jB);
                        }
                        A01(c58342jQ).A01();
                        if (c119105jB.A01((C0NH) c58342jQ.A0B.A00.get(), interfaceC76453fL, str)) {
                            C4GG it2 = interfaceC58382jUA00.BLB().iterator();
                            C24750yX.A0C(it2);
                            while (it2.hasNext()) {
                                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) it2.next();
                                C24750yX.A0F(interstitialTrigger);
                                C58432jZ c58432jZA05 = A05(fbUserSession, interstitialTrigger, strB2s);
                                c58432jZA05.A01(c119105jB, interfaceC76453fL.B8S());
                                hashSet.add(c58432jZA05);
                            }
                        }
                    } finally {
                    }
                }
                lightweightQuickPerformanceLogger.markerEnd(196628, (short) 2);
            }
            C02M.A00(-722049777);
            return hashSet;
        } catch (Throwable th) {
            C02M.A00(15341603);
            throw th;
        }
    }

    private final void A0B(FbUserSession fbUserSession) {
        int i;
        A01(this).A00();
        try {
            if (!this.A03) {
                C02M.A05("InterstitialManager#maybeClearStaleData", -2043746848);
                try {
                    if (A0c(fbUserSession)) {
                        A00();
                        A08(fbUserSession);
                        A07();
                        C48c c48cEdit = ((FbSharedPreferences) this.A0C.A00.get()).edit();
                        ((C59882nj) C1C7.A01(null, null, fbUserSession, 131099)).A03(c48cEdit);
                        A0P(c48cEdit);
                        A0I(fbUserSession, c48cEdit);
                        C24750yX.A0G(c48cEdit, 0);
                        FbInjector.A00();
                        C4JC c4jcA06 = ((C43I) AbstractC272018e.A05(32918)).A01().A06(InterstitialConfigurationComponent.class.getName());
                        C24750yX.A0C(c4jcA06);
                        c48cEdit.Co4((C28051Cd) c4jcA06);
                        c48cEdit.commit();
                        this.A03 = true;
                        i = 1838438105;
                    } else {
                        this.A03 = true;
                        i = 317705019;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(-916573290);
                    throw th;
                }
            }
            A01(this).A01();
        } catch (Throwable th2) {
            A0M(this);
            throw th2;
        }
    }

    public static final void A0C(FbUserSession fbUserSession, C58342jQ c58342jQ, C48c c48c, List list, Map map) {
        int i;
        String strA0T;
        C02M.A05("InterstitialManager#cacheInterstitialData", 1694566569);
        try {
            C59882nj c59882nj = (C59882nj) C1C7.A05(fbUserSession, 131099);
            synchronized (c59882nj) {
                C24750yX.A0G(c48c, 0);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC76453fL interfaceC76453fL = (InterfaceC76453fL) it.next();
                    String strB2s = interfaceC76453fL.B2s();
                    if (strB2s != null) {
                        C28051Cd c28051CdA01 = C59882nj.A01(c59882nj).A01(strB2s);
                        C28051Cd c28051CdA02 = C59882nj.A01(c59882nj).A02(strB2s);
                        try {
                            if (interfaceC76453fL instanceof FQLFetchInterstitialResult) {
                                i = 0;
                            } else {
                                if (!(interfaceC76453fL instanceof GraphQLInterstitialsResult)) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    AnonymousClass001.A1D(interfaceC76453fL, "Unknown Interstitial Result type: ", sbA0k);
                                    throw AnonymousClass001.A0H(sbA0k.toString());
                                }
                                i = 1;
                            }
                            try {
                                strA0T = ((C47P) C273418w.A0D(c59882nj.A04)).A0T(interfaceC76453fL);
                            } catch (Exception e) {
                                C273418w.A06(c59882nj.A02).softReport("UserInterstitialRepository", "Failed to serialize interstitial data", e);
                            }
                            if (strA0T != null) {
                                c48c.CkF(c28051CdA01, strA0T);
                                c48c.Ck8(c28051CdA02, i);
                            } else {
                                c48c.Co4(c28051CdA01);
                                c48c.Co4(c28051CdA02);
                            }
                        } catch (IOException e2) {
                            C273418w.A06(c59882nj.A02).softReport("UserInterstitialRepository", "Failed to serialize interstitial data", e2);
                            c48c.Co4(c28051CdA01);
                            c48c.Co4(c28051CdA02);
                        }
                    }
                }
            }
            A0J(fbUserSession, c48c, map);
            c58342jQ.A0P(c48c);
            c58342jQ.A0Q(c48c);
            c58342jQ.A0I(fbUserSession, c48c);
            C02M.A00(1681233162);
        } catch (Throwable th) {
            C02M.A00(-1726798279);
            throw th;
        }
    }

    public static final void A0D(FbUserSession fbUserSession, C58342jQ c58342jQ, String str) {
        A01(c58342jQ).A00();
        try {
            C02M.A05("InterstitialManager#RestoreInterstitialDataFromPreferences", 1124443830);
            try {
                c58342jQ.A0L(fbUserSession, str, ((MZ8) c58342jQ.A0A.A00.get()).A01());
                A01(c58342jQ).A00();
                try {
                    Iterator it = A09(fbUserSession).values().iterator();
                    while (it.hasNext()) {
                        ((C58432jZ) it.next()).A05 = true;
                    }
                    A01(c58342jQ).A01();
                    C02M.A00(557252038);
                    A01(c58342jQ).A01();
                } finally {
                }
            } catch (Throwable th) {
                C02M.A00(1553864231);
                throw th;
            }
        } finally {
        }
    }

    private final void A0E(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger) {
        Collection<String> collectionAWR;
        C0M4 c0m4 = this.A0A.A00;
        MZ8 mz8 = (MZ8) c0m4.get();
        int i = interstitialTrigger.A00;
        C59902nl c59902nl = (C59902nl) mz8;
        synchronized (c59902nl) {
            if (c59902nl.A00 == null) {
                ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
                c59902nl.A00 = arrayListMultimap;
                arrayListMultimap.Cjv(1088, "6972");
                c59902nl.A00.Cjv(561, "8435");
                c59902nl.A00.Cjv(562, "8435");
                c59902nl.A00.Cjv(563, "8435");
                c59902nl.A00.Cjv(1091, "12180");
                c59902nl.A00.Cjv(1086, "12256");
                c59902nl.A00.Cjv(1097, "12211");
                c59902nl.A00.Cjv(1124, "12371");
                c59902nl.A00.Cjv(798, "9821");
                c59902nl.A00.Cjv(21, "11365");
                c59902nl.A00.Cjv(1155, "12279");
                c59902nl.A00.Cjv(901, "10508");
                c59902nl.A00.Cjv(911, "10508");
                c59902nl.A00.Cjv(37, "4828");
                c59902nl.A00.Cjv(48, "7004");
                c59902nl.A00.Cjv(49, "7615");
                c59902nl.A00.Cjv(18, "4745");
                c59902nl.A00.Cjv(17, "4744");
                c59902nl.A00.Cjv(16, "4743");
                c59902nl.A00.Cjv(15, "2415");
                c59902nl.A00.Cjv(19, "2415");
                c59902nl.A00.Cjv(593, "2415");
                c59902nl.A00.Cjv(594, "2415");
                c59902nl.A00.Cjv(24, "2415");
                c59902nl.A00.Cjv(1087, "2415");
                c59902nl.A00.Cjv(1151, "2415");
                c59902nl.A00.Cjv(21, "2415");
                c59902nl.A00.Cjv(901, "2415");
                c59902nl.A00.Cjv(925, "2415");
                c59902nl.A00.Cjv(934, "2415");
                c59902nl.A00.Cjv(940, "2415");
                c59902nl.A00.Cjv(941, "2415");
                c59902nl.A00.Cjv(798, "2415");
                c59902nl.A00.Cjv(23, "4408");
                c59902nl.A00.Cjv(30, "8470");
                c59902nl.A00.Cjv(28, "8470");
                c59902nl.A00.Cjv(24, "3545");
                c59902nl.A00.Cjv(25, "3545");
                c59902nl.A00.Cjv(27, "3545");
                c59902nl.A00.Cjv(29, "3545");
                c59902nl.A00.Cjv(1011, "3545");
                c59902nl.A00.Cjv(1025, "3545");
                c59902nl.A00.Cjv(26, "3545");
                c59902nl.A00.Cjv(1021, "3545");
                c59902nl.A00.Cjv(1127, "3545");
                c59902nl.A00.Cjv(949, "3545");
                c59902nl.A00.Cjv(1049, "3545");
                c59902nl.A00.Cjv(1050, "3545");
                c59902nl.A00.Cjv(1151, "3545");
                c59902nl.A00.Cjv(24, "10896");
                c59902nl.A00.Cjv(799, "10896");
                c59902nl.A00.Cjv(1151, "10896");
                c59902nl.A00.Cjv(37, "5579");
                c59902nl.A00.Cjv(21, "3543");
                c59902nl.A00.Cjv(22, "3543");
                c59902nl.A00.Cjv(21, "5411");
                c59902nl.A00.Cjv(22, "5411");
                c59902nl.A00.Cjv(989, "11105");
                c59902nl.A00.Cjv(1084, "12115");
                c59902nl.A00.Cjv(1082, "12057");
                c59902nl.A00.Cjv(161, "9054");
                c59902nl.A00.Cjv(1057, "11213");
                c59902nl.A00.Cjv(21, "11480");
            }
            collectionAWR = c59902nl.A00.AWR(Integer.valueOf(i));
        }
        for (String str : collectionAWR) {
            MZ8 mz82 = (MZ8) c0m4.get();
            C24750yX.A0G(str, 1);
            InterfaceC58382jU interfaceC58382jUA00 = mz82.A00(fbUserSession, str);
            if (InterfaceC59942np.class.isInstance(interfaceC58382jUA00)) {
                C24750yX.A0K(interfaceC58382jUA00, "null cannot be cast to non-null type T of com.facebook.interstitial.manager.InterstitialControllersHolder.getController");
            }
        }
    }

    private final void A0F(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger) {
        ArrayList arrayList;
        String string;
        String string2;
        int i;
        String strA0e;
        A01(this).A00();
        try {
            C02M.A05("InterstitialManager#restoreLazyTriggerIds", 1354038373);
            try {
                Map mapA09 = A09(fbUserSession);
                C58432jZ c58432jZ = (C58432jZ) mapA09.get(interstitialTrigger);
                if (c58432jZ == null || !c58432jZ.A05) {
                    A0a(fbUserSession);
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) this.A0E.A00.get();
                    lightweightQuickPerformanceLogger.markerStart(196630);
                    C59882nj c59882nj = (C59882nj) C1C7.A01(null, null, fbUserSession, 131099);
                    synchronized (c59882nj) {
                        try {
                            String strBGH = ((FbSharedPreferences) c59882nj.A03.A00.get()).BGH(C59882nj.A01(c59882nj).A00(interstitialTrigger));
                            if (strBGH == null) {
                                strBGH = "";
                            }
                            C0M4 c0m4 = c59882nj.A05.A00;
                            ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(196631);
                            if (strBGH.length() == 0) {
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList();
                                String[] strArr = (String[]) new C03L("~").A04(strBGH, 0).toArray(new String[0]);
                                arrayList.addAll(AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length)));
                            }
                            ((LightweightQuickPerformanceLogger) c0m4.get()).markerTag(196631, strBGH);
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) c0m4.get();
                            if (arrayList == null || (string = arrayList.toString()) == null) {
                                string = "[]";
                            }
                            lightweightQuickPerformanceLogger2.markerTag(196631, string);
                            ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(196631, (short) 2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    lightweightQuickPerformanceLogger.markerTag(196630, interstitialTrigger.toString());
                    if (arrayList == null || (string2 = arrayList.toString()) == null) {
                        string2 = "[]";
                    }
                    lightweightQuickPerformanceLogger.markerTag(196630, string2);
                    if (arrayList == null) {
                        C58432jZ c58432jZ2 = (C58432jZ) mapA09.get(interstitialTrigger);
                        if (c58432jZ2 == null || c58432jZ2.A05) {
                            lightweightQuickPerformanceLogger.markerEnd(196630, (short) 4);
                            i = 76199120;
                        } else {
                            C0NH c0nhA06 = C273418w.A06(this.A0B);
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Inconsistent Interstitial Trigger ");
                            sbA0k.append(interstitialTrigger);
                            sbA0k.append(" state on disk. Debug Info: ");
                            synchronized (c58432jZ2) {
                                try {
                                    SortedSet sortedSet = c58432jZ2.A04;
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(sortedSet);
                                    Iterator it = sortedSet.iterator();
                                    while (it.hasNext()) {
                                        arrayListA1R.add(((C119355jx) it.next()).A01.A02);
                                    }
                                    StringBuilder sbA0o = AnonymousClass001.A0o("[Debug cause: ");
                                    sbA0o.append(c58432jZ2.A01);
                                    sbA0o.append(", currentInterstitials: ");
                                    sbA0o.append(arrayListA1R);
                                    strA0e = AnonymousClass001.A0e("]", sbA0o);
                                    C24750yX.A0C(strA0e);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            c0nhA06.softReport("InterstitialManagerBadTriggerMapping", AnonymousClass001.A0e(strA0e, sbA0k), new Throwable(AnonymousClass001.A0Z(interstitialTrigger, "Could not restore trigger ", AnonymousClass001.A0k()), c58432jZ2.A02));
                            A0D(fbUserSession, this, null);
                            lightweightQuickPerformanceLogger.markerEnd(196630, (short) 3);
                            i = -1798780381;
                        }
                    } else {
                        C58432jZ c58432jZA05 = A05(fbUserSession, interstitialTrigger, "FromTriggerIds");
                        A0L(fbUserSession, null, arrayList);
                        c58432jZA05.A05 = true;
                        lightweightQuickPerformanceLogger.markerEnd(196630, (short) 2);
                        i = -966693606;
                    }
                } else {
                    i = 918874976;
                }
                C02M.A00(i);
                A01(this).A01();
            } catch (Throwable th3) {
                C02M.A00(2081107662);
                throw th3;
            }
        } catch (Throwable th4) {
            A0M(this);
            throw th4;
        }
    }

    private final void A0G(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, String str, String str2, String str3) {
        N1k n1kA00 = this.A05;
        if (n1kA00 == null) {
            n1kA00 = ((C118995iy) this.A08.A00.get()).A00(fbUserSession);
            this.A05 = n1kA00;
        }
        if (n1kA00 != null) {
            n1kA00.A01("TRIGGER", str3, C05A.A0D(C18N.A17("trigger_id", interstitialTrigger != null ? C23Z.A0A(interstitialTrigger.A00) : StrictModeDI.empty), C18N.A17("trigger_api", str2)), null, Long.parseLong(str));
        }
    }

    @NeverInline
    private final void A0H(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, String str, boolean z) {
        N1k n1kA00 = this.A05;
        if (n1kA00 == null) {
            n1kA00 = ((C118995iy) C273418w.A0D(this.A08)).A00(fbUserSession);
            this.A05 = n1kA00;
        }
        if (n1kA00 != null) {
            n1kA00.A00(str, C23Z.A0A(interstitialTrigger.A00), "getBestInterstitialForTrigger", null, z);
        }
    }

    private final void A0I(FbUserSession fbUserSession, C48c c48c) {
        A01(this).A00();
        try {
            c48c.CkF((C28051Cd) ((C58452jb) C1C7.A01(null, null, fbUserSession, 131100)).A08.getValue(), A07());
            this.A02 = "";
            A01(this).A01();
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0J(FbUserSession fbUserSession, C48c c48c, Map map) {
        ArrayList arrayList;
        String strA0j;
        ArrayList arrayListA0u;
        Set<InterstitialTrigger> setKeySet = map.keySet();
        Object objA01 = C1C7.A01(null, null, fbUserSession, 131099);
        C59882nj c59882nj = (C59882nj) objA01;
        synchronized (objA01) {
            C24750yX.A0G(c48c, 0);
            C24750yX.A0G(setKeySet, 1);
            synchronized (objA01) {
                String strBGH = ((FbSharedPreferences) c59882nj.A03.A00.get()).BGH((C28051Cd) C59882nj.A01(c59882nj).A02.getValue());
                if (strBGH == null) {
                    strBGH = "";
                }
                arrayList = new ArrayList();
                if (strBGH.length() != 0) {
                    for (String str : C18N.A1b(new C03L("~").A04(strBGH, 0), 0)) {
                        InterstitialTrigger interstitialTriggerA00 = InterstitialTrigger.A03.A00(str);
                        if (interstitialTriggerA00 != null) {
                            arrayList.add(interstitialTriggerA00);
                        }
                    }
                }
            }
            synchronized (objA01) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterstitialTrigger interstitialTrigger = (InterstitialTrigger) it.next();
                    synchronized (objA01) {
                        c48c.Co4(C59882nj.A01(c59882nj).A00(interstitialTrigger));
                    }
                }
            }
            synchronized (objA01) {
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it2);
                    InterstitialTrigger interstitialTrigger2 = (InterstitialTrigger) entryA13.getKey();
                    C58432jZ c58432jZ = (C58432jZ) entryA13.getValue();
                    synchronized (c58432jZ) {
                        try {
                            SortedSet sortedSet = c58432jZ.A04;
                            arrayListA0u = AnonymousClass001.A0u(sortedSet.size());
                            Iterator it3 = sortedSet.iterator();
                            while (it3.hasNext()) {
                                arrayListA0u.add(((C119355jx) it3.next()).A01.A02);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (objA01) {
                        try {
                            String strA0j2 = arrayListA0u.isEmpty() ? null : C18O.A0j("~", arrayListA0u, null);
                            C28051Cd c28051CdA00 = C59882nj.A01(c59882nj).A00(interstitialTrigger2);
                            if (strA0j2 != null) {
                                c48c.CkF(c28051CdA00, strA0j2);
                            } else {
                                c48c.Co4(c28051CdA00);
                            }
                        } finally {
                        }
                    }
                }
                return;
            }
        }
        if (setKeySet.isEmpty()) {
            strA0j = null;
        } else {
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(setKeySet.size());
            for (InterstitialTrigger interstitialTrigger3 : setKeySet) {
                arrayListA0u2.add(interstitialTrigger3 != null ? interstitialTrigger3.toString() : null);
            }
            strA0j = C18O.A0j("~", arrayListA0u2, null);
        }
        Object value = C59882nj.A01(c59882nj).A02.getValue();
        if (strA0j != null) {
            c48c.CkF((C28051Cd) value, strA0j);
        } else {
            c48c.Co4((C28051Cd) value);
        }
        arrayList.removeAll(setKeySet);
        synchronized (objA01) {
        }
    }

    private final void A0K(FbUserSession fbUserSession, String str, Collection collection) {
        InterfaceC76453fL interfaceC76453fLA02;
        A01(this).A00();
        try {
            if (!collection.isEmpty()) {
                A0B(fbUserSession);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                lightweightQuickPerformanceLogger.markerStart(196632);
                C59882nj c59882nj = (C59882nj) C1C7.A01(null, null, fbUserSession, 131099);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    C24750yX.A0G(str2, 0);
                    C28051Cd c28051CdA01 = C59882nj.A01(c59882nj).A01(str2);
                    C28051Cd c28051CdA02 = C59882nj.A01(c59882nj).A02(str2);
                    C0M4 c0m4 = c59882nj.A03.A00;
                    String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(c28051CdA01);
                    if (strBGH == null) {
                        strBGH = "";
                    }
                    int iAtr = ((FbSharedPreferences) c0m4.get()).Atr(c28051CdA02, 0);
                    if (strBGH.length() == 0 || (interfaceC76453fLA02 = c59882nj.A02(str2, strBGH, iAtr)) == null || !interfaceC76453fLA02.isValid()) {
                        arrayList2.add(str2);
                    } else {
                        arrayList.add(interfaceC76453fLA02);
                    }
                }
                lightweightQuickPerformanceLogger.markerEnd(196632, (short) 2);
                arrayList2.isEmpty();
                A0A(fbUserSession, this, str, arrayList);
            }
            A01(this).A01();
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    private final void A0L(FbUserSession fbUserSession, String str, Collection collection) {
        A01(this).A00();
        if (collection != null) {
            try {
                if (!collection.isEmpty()) {
                    C02M.A05("InterstitialManager#restoreControllerIdsIfNeeded", -821048588);
                    try {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (!A0R(fbUserSession, str2)) {
                                arrayList.add(str2);
                            }
                        }
                        A0K(fbUserSession, str, arrayList);
                        C02M.A00(208961529);
                    } catch (Throwable th) {
                        C02M.A00(-1665589313);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                A0M(this);
                throw th2;
            }
        }
        A01(this).A01();
    }

    @NeverInline
    public static void A0M(C58342jQ c58342jQ) {
        A01(c58342jQ).A01();
    }

    @NeverInline
    public static void A0N(C58342jQ c58342jQ) {
        A01(c58342jQ).A00();
    }

    public static final void A0O(C58342jQ c58342jQ, Collection collection) {
        A0N(c58342jQ);
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((C58432jZ) it.next()).A05 = true;
            }
        } finally {
            A0M(c58342jQ);
        }
    }

    private final void A0P(C48c c48c) {
        A01(this).A00();
        try {
            c48c.Ck8(AbstractC58442ja.A01, 3);
            this.A01 = Integer.MIN_VALUE;
            A01(this).A01();
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    private final void A0Q(C48c c48c) {
        A01(this).A00();
        try {
            C28051Cd c28051Cd = AbstractC58442ja.A00;
            this.A07.A00.get();
            c48c.Ck8(c28051Cd, BuildConstants.A00());
            this.A00 = Integer.MIN_VALUE;
            A01(this).A01();
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0R(FbUserSession fbUserSession, String str) {
        boolean z;
        boolean z2;
        A01(this).A00();
        try {
            C119105jB c119105jB = (C119105jB) ((C58422jY) C1C7.A01(null, null, fbUserSession, 131103)).A01.get(str);
            if (c119105jB != null) {
                synchronized (c119105jB) {
                    z2 = c119105jB.A01;
                }
                z = z2;
            }
            A01(this).A01();
            return z;
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    public final InterfaceC58382jU A0S(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger) {
        C24750yX.A0G(fbUserSession, 0);
        A01(this).A00();
        try {
            InterfaceC58382jU interfaceC58382jUA0T = A0T(fbUserSession, interstitialTrigger, InterfaceC58382jU.class);
            A01(this).A01();
            return interfaceC58382jUA0T;
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    public final InterfaceC58382jU A0T(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, Class cls) {
        C24750yX.A0G(fbUserSession, 0);
        A01(this).A00();
        try {
            InterfaceC58382jU interfaceC58382jUA02 = A02(fbUserSession, this, interstitialTrigger, cls);
            if (interfaceC58382jUA02 != null) {
                String strAuD = interfaceC58382jUA02.AuD();
                long jA00 = C273418w.A00(this.A09);
                A0N(this);
                try {
                    C28051Cd c28051CdA03 = ((C58452jb) C1C7.A05(fbUserSession, 131100)).A03(strAuD);
                    C48c c48cA0A = C273418w.A0A(this.A0C);
                    c48cA0A.CkB(c28051CdA03, jA00);
                    c48cA0A.commit();
                    A0M(this);
                } finally {
                    A0M(this);
                }
            }
            A01(this).A01();
            return interfaceC58382jUA02;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final InterfaceC58382jU A0U(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, Class cls) {
        C24750yX.A0G(interstitialTrigger, 1);
        A0N(this);
        try {
            return A02(fbUserSession, this, interstitialTrigger, cls);
        } finally {
            A0M(this);
        }
    }

    public final InterfaceC58382jU A0V(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        A01(this).A00();
        try {
            A0G(fbUserSession, interstitialTrigger, str, "getInterstitialControllerForId", str2);
            InterfaceC58382jU interfaceC58382jUA03 = A03(fbUserSession, AbstractC120575mF.class, str, str2);
            A01(this).A01();
            return interfaceC58382jUA03;
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    public final InterfaceC58382jU A0W(FbUserSession fbUserSession, Class cls, String str) {
        C24750yX.A0I(fbUserSession, str);
        A0N(this);
        try {
            return A03(fbUserSession, cls, str, "non_qp_trigger-session_not_tracked");
        } finally {
            A0M(this);
        }
    }

    public final InterfaceC58382jU A0X(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        A0N(this);
        try {
            return A0W(fbUserSession, InterfaceC58382jU.class, str);
        } finally {
            A0M(this);
        }
    }

    public final NjE A0Y() {
        A0N(this);
        try {
            return (NjE) C273418w.A0D(this.A06);
        } finally {
            A0M(this);
        }
    }

    public final void A0Z(FbUserSession fbUserSession) {
        A0N(this);
        try {
            C48626NDa c48626NDa = (C48626NDa) C273418w.A0D(((C58422jY) C1C7.A05(fbUserSession, 131103)).A00);
            ((HashSet) c48626NDa.A04.getValue()).clear();
            C48626NDa.A00(c48626NDa);
        } finally {
            A0M(this);
        }
    }

    public final void A0a(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A01(this).A00();
        try {
            A0B(fbUserSession);
            A01(this).A00();
            if (!this.A04) {
                A01(this).A00();
                try {
                    int iAtr = this.A00;
                    if (iAtr == Integer.MIN_VALUE) {
                        iAtr = ((FbSharedPreferences) this.A0C.A00.get()).Atr(AbstractC58442ja.A00, Integer.MIN_VALUE);
                        this.A00 = iAtr;
                    }
                    A01(this).A01();
                    this.A07.A00.get();
                    if (iAtr != BuildConstants.A00()) {
                        C02M.A05("InterstitialManager#forceOnAppUpgrade", -1510863511);
                        try {
                            C48c c48cEdit = ((FbSharedPreferences) this.A0C.A00.get()).edit();
                            A0D(fbUserSession, this, null);
                            A0J(fbUserSession, c48cEdit, A09(fbUserSession));
                            A0Q(c48cEdit);
                            c48cEdit.commit();
                            C02M.A00(1055859861);
                        } catch (Throwable th) {
                            C02M.A00(844736740);
                            throw th;
                        }
                    }
                    this.A04 = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            A01(this).A01();
            A01(this).A01();
        } catch (Throwable th3) {
            throw th3;
        } finally {
            A0M(this);
        }
    }

    public final void A0b(FbUserSession fbUserSession, String str, List list) {
        C24750yX.A0I(fbUserSession, list);
        A0N(this);
        try {
            C02M.A05("InterstitialManager#resetEligibleInterstitialsWithFetchResults", -1965979518);
            try {
                C48c c48cA0A = C273418w.A0A(this.A0C);
                A0N(this);
                try {
                    ((C59882nj) C1C7.A05(fbUserSession, 131099)).A03(c48cA0A);
                    A0M(this);
                    Map mapA09 = A09(fbUserSession);
                    mapA09.clear();
                    A0O(this, A0A(fbUserSession, this, str, list));
                    A0C(fbUserSession, this, c48cA0A, list, mapA09);
                    c48cA0A.commit();
                    C02M.A00(-334484871);
                } finally {
                }
            } catch (Throwable th) {
                C02M.A00(-1056047342);
                throw th;
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0c(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A01(this).A00();
        try {
            boolean z = false;
            if (!this.A03) {
                int iA00 = A00();
                String strA08 = A08(fbUserSession);
                if (iA00 == 3) {
                    if (!C24750yX.areEqual(A07(), strA08)) {
                        z = true;
                    }
                }
            }
            A01(this).A01();
            return z;
        } catch (Throwable th) {
            A0M(this);
            throw th;
        }
    }

    public final boolean A0d(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        A0N(this);
        try {
            return ((C58422jY) C1C7.A05(fbUserSession, 131103)).A01.containsKey(str);
        } finally {
            A0M(this);
        }
    }
}
