package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.2pM */
/* loaded from: classes2.dex */
public final class C60842pM {
    public Context A00;
    public ConnectivityManager A01;
    public C59952nq A02;
    public C3IZ A03;
    public InterfaceC76383fE A04;
    public InterfaceC09220Jm A05;
    public C02I A06;
    public Set A07;
    public Executor A08;

    /* JADX WARN: Removed duplicated region for block: B:409:0x02cc A[PHI: r25
      0x02cc: PHI (r25v2 boolean) = (r25v1 boolean), (r25v4 boolean) binds: [B:406:0x02c2, B:408:0x02ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x04c8 A[Catch: 3yW -> 0x05c0, 3yV -> 0x05c8, TryCatch #2 {3yV -> 0x05c8, 3yW -> 0x05c0, blocks: (B:491:0x0442, B:492:0x044a, B:494:0x0450, B:496:0x045e, B:498:0x0464, B:500:0x046a, B:506:0x0481, B:508:0x048d, B:510:0x0491, B:512:0x049c, B:514:0x04a2, B:515:0x04ac, B:517:0x04b0, B:527:0x04db, B:529:0x04ef, B:524:0x04cb, B:522:0x04c5, B:526:0x04d6, B:528:0x04e1, B:525:0x04d4, B:523:0x04c8), top: B:582:0x0442 }] */
    /* JADX WARN: Removed duplicated region for block: B:525:0x04d4 A[Catch: 3yW -> 0x05c0, 3yV -> 0x05c8, TryCatch #2 {3yV -> 0x05c8, 3yW -> 0x05c0, blocks: (B:491:0x0442, B:492:0x044a, B:494:0x0450, B:496:0x045e, B:498:0x0464, B:500:0x046a, B:506:0x0481, B:508:0x048d, B:510:0x0491, B:512:0x049c, B:514:0x04a2, B:515:0x04ac, B:517:0x04b0, B:527:0x04db, B:529:0x04ef, B:524:0x04cb, B:522:0x04c5, B:526:0x04d6, B:528:0x04e1, B:525:0x04d4, B:523:0x04c8), top: B:582:0x0442 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C60942pY A00(final C672232p c672232p) throws C85473yW, C85463yV {
        ArrayList arrayListA0t;
        Integer num;
        boolean z;
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        EnumC60892pT enumC60892pT;
        Integer num2;
        Integer numA01;
        String str;
        final C3IZ c3iz = this.A03;
        EnumC60882pR enumC60882pR = c672232p.A02;
        EnumC60882pR enumC60882pR2 = EnumC60882pR.A0A;
        if (enumC60882pR == enumC60882pR2) {
            final C60932pX c60932pX = new C60932pX();
            final int i = 1;
            c3iz.A02.DCq(new C60932pX(), new C3L3(enumC60882pR2, c672232p.A05)).A06(new InterfaceC75983eJ(i, c672232p, c60932pX, c3iz) { // from class: X.3U3

                /* renamed from: $t */
                public final int f323$t;
                public final Object A00;
                public final Object A01;
                public final Object A02;

                {
                    this.f323$t = i;
                    this.A02 = c3iz;
                    this.A01 = c672232p;
                    this.A00 = c60932pX;
                }

                /* JADX WARN: Removed duplicated region for block: B:139:0x0219 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:141:0x021d A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:153:0x0120 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:154:0x0120 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:50:0x019d  */
                @Override // p000X.InterfaceC75983eJ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void Bwb(C60942pY c60942pY) {
                    short s;
                    EnumC60882pR enumC60882pR3;
                    String string;
                    C06F c06fA0E;
                    boolean z2;
                    String str2;
                    if (this.f323$t != 0) {
                        C24750yX.A0G(c60942pY, 0);
                        boolean zA09 = c60942pY.A09();
                        if (zA09) {
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            C672232p c672232p2 = (C672232p) this.A01;
                            Set set = c672232p2.A05;
                            arrayListA0t2.add(new C60902pU(C0RG.A0N, set));
                            for (AbstractC65192xK abstractC65192xK : ((C3IZ) this.A02).A04) {
                                C60912pV c60912pV = new C60912pV(EnumC60882pR.A0A, null, null, arrayListA0t2, set, set, -1);
                                boolean zEquals = "AUTO_UNINSTALL".equals(c672232p2.A04);
                                if (abstractC65192xK instanceof C2pN) {
                                    C056302e c056302e = ((C2pN) abstractC65192xK).A00;
                                    InterfaceC056402f interfaceC056402fA00 = c056302e.A00("AppModules::UninstallInitialRequestTime");
                                    C06F c06fAQD = interfaceC056402fA00.AQD();
                                    C06F c06fA0E2 = C18O.A0E(c056302e, "AppModules::Uninstall");
                                    C06F c06fA0E3 = C18O.A0E(c056302e, "AppModules::PrevDownload");
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Iterator it = c60912pV.A09.iterator();
                                    while (it.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it);
                                        if (!interfaceC056402fA00.contains(strA0h)) {
                                            c06fAQD.A09(strA0h, jCurrentTimeMillis);
                                        }
                                        c06fA0E2.A0C(strA0h, true);
                                        c06fA0E3.A07(strA0h);
                                    }
                                    c06fAQD.A05();
                                    c06fA0E2.A05();
                                    c06fA0E3.A05();
                                } else if (abstractC65192xK instanceof C60832pL) {
                                    C60832pL c60832pL = (C60832pL) abstractC65192xK;
                                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60832pL.A03;
                                    int i2 = c60832pL.A00;
                                    int i3 = c60912pV.A02;
                                    lightweightQuickPerformanceLogger.markerStart(i2, i3);
                                    lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "downloader", c60832pL.A04.getName());
                                    lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "use_case", c60912pV.A03.toString());
                                    lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "auto_uninstalled", zEquals);
                                    Set set2 = c60912pV.A09;
                                    String[] strArr = new String[set2.size()];
                                    long[] jArr = new long[set2.size()];
                                    InterfaceC056402f interfaceC056402fA002 = c60832pL.A01.A00("AppModules::LastLoadTimestamp");
                                    Iterator it2 = set2.iterator();
                                    int i4 = 0;
                                    while (it2.hasNext()) {
                                        String strA0h2 = AnonymousClass001.A0h(it2);
                                        strArr[i4] = strA0h2;
                                        jArr[i4] = interfaceC056402fA002.getLong(strA0h2, 0L);
                                        i4++;
                                    }
                                    lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "modules", strArr);
                                    lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "last_load_times", jArr);
                                    lightweightQuickPerformanceLogger.markerEnd(i2, i3, (short) 2);
                                }
                            }
                        }
                        C60932pX.A00((C60932pX) this.A00, new C60962pa(null, -1, zA09, false));
                        return;
                    }
                    C24750yX.A0G(c60942pY, 0);
                    for (AbstractC65192xK abstractC65192xK2 : ((C3IZ) this.A02).A04) {
                        C60912pV c60912pV2 = (C60912pV) this.A01;
                        C60962pa c60962pa = (C60962pa) c60942pY.A04();
                        Exception exc = ((C672232p) this.A00).A00;
                        if (abstractC65192xK2 instanceof C60832pL) {
                            C60832pL c60832pL2 = (C60832pL) abstractC65192xK2;
                            int i5 = c60912pV2.A02;
                            List list = c60912pV2.A06;
                            if (list.size() == 1 && ((C60902pU) list.get(0)).A00 == C0RG.A0Y && ((enumC60882pR3 = c60912pV2.A03) == EnumC60882pR.A09 || enumC60882pR3 == EnumC60882pR.A03)) {
                                c60832pL2.A03.markerDrop(i5);
                            } else {
                                if (exc != null) {
                                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c60832pL2.A03;
                                    int i6 = c60832pL2.A00;
                                    String message = exc.getMessage();
                                    if (message == null) {
                                        message = AnonymousClass001.A0X(exc);
                                        C24750yX.A0C(message);
                                    }
                                    lightweightQuickPerformanceLogger2.markerAnnotate(i6, i5, "exception", message);
                                } else if (c60962pa != null && !c60962pa.A04) {
                                    c60832pL2.A03.markerAnnotate(c60832pL2.A00, i5, AbstractC76793hO.A00(16), c60962pa.A00);
                                }
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = c60832pL2.A03;
                                int i7 = c60832pL2.A00;
                                lightweightQuickPerformanceLogger3.markerAnnotate(i7, i5, "is_app_foregrounded_on_complete", !c60832pL2.A05.A00.A0I());
                                if (exc != null || c60962pa == null) {
                                    s = 3;
                                    lightweightQuickPerformanceLogger3.markerEnd(i7, i5, s);
                                } else {
                                    s = 2;
                                    if (!c60962pa.A04) {
                                    }
                                    lightweightQuickPerformanceLogger3.markerEnd(i7, i5, s);
                                }
                            }
                        } else if (abstractC65192xK2 instanceof C60852pO) {
                            C60852pO c60852pO = (C60852pO) abstractC65192xK2;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(c60912pV2.A02);
                            sbA0k.append(" ");
                            sbA0k.append("onTaskComplete");
                            sbA0k.append(" ");
                            sbA0k.append("[");
                            if (c60962pa != null) {
                                sbA0k.append(c60962pa.A04);
                                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                sbA0k.append(c60962pa.A03);
                                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                Throwable th = c60962pa.A02;
                                if (th == null || (string = th.toString()) == null) {
                                    string = "";
                                }
                                sbA0k.append(string);
                            }
                            sbA0k.append("]");
                            AbstractC65192xK.A03(c60912pV2, c60852pO, sbA0k);
                        } else if (abstractC65192xK2 instanceof C60792pH) {
                            C60792pH c60792pH = (C60792pH) abstractC65192xK2;
                            if (exc != null) {
                                if (c60962pa != null) {
                                    if (!c60962pa.A03) {
                                    }
                                }
                                if (c60792pH.A01) {
                                }
                            } else if (c60962pa == null) {
                                if (c60792pH.A01) {
                                    c06fA0E = C18O.A0E(c60792pH.A00, AbstractC93724aA.A00(588));
                                    c06fA0E.A0C(AbstractC93724aA.A00(1268), true);
                                    c06fA0E.A05();
                                }
                            } else if (!c60962pa.A04) {
                                if (!c60962pa.A03) {
                                    if (c60792pH.A01) {
                                    }
                                }
                            }
                        } else if (abstractC65192xK2 instanceof C60822pK) {
                            C60822pK c60822pK = (C60822pK) abstractC65192xK2;
                            if (exc instanceof C0Ej) {
                                c60822pK.A00.DBT("App module security exception", exc);
                            }
                        } else {
                            C2pN c2pN = (C2pN) abstractC65192xK2;
                            boolean z3 = false;
                            if (exc == null && c60962pa != null && c60962pa.A04) {
                                z2 = true;
                                str2 = "success";
                            } else {
                                z2 = false;
                                str2 = "fail";
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C056302e c056302e2 = c2pN.A00;
                            InterfaceC056402f interfaceC056402fA003 = c056302e2.A00("AppModules::InitialInstallRequestTs-1");
                            InterfaceC056402f interfaceC056402fA004 = c056302e2.A00("AppModules::InstallLatency-1");
                            c06fA0E = interfaceC056402fA004.AQD();
                            Iterator it3 = c60912pV2.A08.iterator();
                            while (it3.hasNext()) {
                                String strA0h3 = AnonymousClass001.A0h(it3);
                                if (c60912pV2.A03 == EnumC60882pR.A04) {
                                    c2pN.A01.A05(strA0h3, "last_fg_result", str2);
                                }
                                if (z2 && interfaceC056402fA003.contains(strA0h3) && !interfaceC056402fA004.contains(strA0h3)) {
                                    c06fA0E.A09(strA0h3, jCurrentTimeMillis2 - interfaceC056402fA003.getLong(strA0h3, 0L));
                                    z3 = true;
                                }
                            }
                            if (c60912pV2.A03 == EnumC60882pR.A04) {
                                C60802pI c60802pI = c2pN.A01;
                                c60802pI.A03.execute(new AnonymousClass515(c60802pI));
                            }
                            if (z3) {
                                c06fA0E.A05();
                            }
                        }
                    }
                }
            }, c3iz.A05);
            return c60932pX.A00;
        }
        Set set = c672232p.A05;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        LinkedList linkedList = new LinkedList(set);
        C02B c02b = C02A.A03;
        C02A c02aA00 = c02b.A00();
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.removeFirst();
            C24750yX.A0F(str2);
            hashSetA0x.add(str2);
            int i2 = 0;
            if (c02aA00.A06(str2)) {
                hashSetA0x2.add(str2);
            }
            while (true) {
                int i3 = i2 + 1;
                String strA1V = AbstractC066707j.A1V(str2, i2);
                if (strA1V != null) {
                    linkedList.addLast(strA1V);
                    i2 = i3;
                }
            }
        }
        hashSetA0x.removeAll(hashSetA0x2);
        C60862pP c60862pP = c3iz.A01;
        final int i4 = 0;
        C24750yX.A0G(enumC60882pR, 0);
        C02A c02aA002 = c02b.A00();
        Context context = c60862pP.A00;
        if (c02aA002.A04(context)) {
            HashSet hashSetA0y = C18N.A0y(hashSetA0x);
            Iterator it = hashSetA0x.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!AbstractC08190Eb.A01(AnonymousClass001.A0h(it))) {
                        arrayListA0t = AnonymousClass001.A0t();
                        num = C0RG.A15;
                        break;
                    }
                } else {
                    Iterator it2 = hashSetA0y.iterator();
                    while (it2.hasNext()) {
                        if (c02b.A00().A06(AnonymousClass001.A0h(it2))) {
                            it2.remove();
                        }
                    }
                    try {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        Iterator it3 = hashSetA0y.iterator();
                        while (it3.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it3);
                            C02A c02aA003 = c02b.A00();
                            if (c02aA003.A07(strA0h)) {
                                enumC60892pT = EnumC60892pT.A02;
                            } else if (c02aA003.A08(strA0h) || !C066607i.A00(context)) {
                                enumC60892pT = EnumC60892pT.A03;
                            } else {
                                Integer numA012 = AbstractC066707j.A01(strA0h);
                                C59952nq c59952nq = c60862pP.A02;
                                c59952nq.A00(strA0h);
                                int iIntValue = numA012.intValue();
                                if (iIntValue != 1) {
                                    if (iIntValue != 2) {
                                        if (iIntValue == 0) {
                                            C18960nH.A0P("ActionQueryCalculator", "Failed to retrieve packaging for module %s", strA0h);
                                            throw new C85463yV();
                                        }
                                        Integer numA00 = c02b.A00().A00(strA0h);
                                        Integer num3 = C0RG.A01;
                                        if (numA00 != num3 && numA00 != (num2 = C0RG.A0C)) {
                                            C02I c02i = c60862pP.A03;
                                            C24750yX.A0G(strA0h, 0);
                                            File fileA01 = c02i.A01(strA0h);
                                            if (fileA01 != null && fileA01.exists()) {
                                                numA00 = num2;
                                                C02C.A06.A00().A01(strA0h, num2);
                                            }
                                        }
                                        Integer num4 = C0RG.A0C;
                                        if (numA00 != num4) {
                                            if (((C1A9) C273418w.A0D(c59952nq.A02)).A06(15, true)) {
                                                enumC60892pT = EnumC60892pT.A04;
                                            } else {
                                                if (numA012 != num3 && numA012 != num4) {
                                                    throw new C85473yW();
                                                }
                                                C18960nH.A0P("ActionQueryCalculator", "Downloads are disabled, but the preference is to download module: %s - using built in", strA0h);
                                                enumC60892pT = EnumC60892pT.A03;
                                            }
                                        }
                                    }
                                }
                            }
                            mapA0w.put(strA0h, enumC60892pT);
                        }
                        HashSet hashSetA0x3 = AnonymousClass001.A0x();
                        Iterator itA10 = AnonymousClass001.A10(mapA0w);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            Object key = entryA13.getKey();
                            if (entryA13.getValue() == EnumC60892pT.A04) {
                                hashSetA0x3.add(key);
                            }
                        }
                        if (enumC60882pR == EnumC60882pR.A05 && !hashSetA0x3.isEmpty()) {
                            arrayListA0t = AnonymousClass001.A0t();
                            num = C0RG.A02;
                        } else if (hashSetA0x3.isEmpty() || !((connectivityManager = c60862pP.A01) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting())) {
                            HashSet hashSetA0x4 = AnonymousClass001.A0x();
                            if (enumC60882pR != EnumC60882pR.A08 && enumC60882pR != EnumC60882pR.A09 && enumC60882pR != EnumC60882pR.A03) {
                                Iterator itA102 = AnonymousClass001.A10(mapA0w);
                                while (itA102.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                    Object key2 = entryA132.getKey();
                                    Object value = entryA132.getValue();
                                    if (value == EnumC60892pT.A03 || value == EnumC60892pT.A04) {
                                        hashSetA0x4.add(key2);
                                    }
                                }
                            }
                            arrayListA0t = AnonymousClass001.A0t();
                            if (hashSetA0x3.isEmpty() || enumC60882pR != EnumC60882pR.A07) {
                                z = false;
                            } else {
                                arrayListA0t.add(new C60902pU(C0RG.A02, hashSetA0x));
                                z = true;
                            }
                            if (!hashSetA0x3.isEmpty()) {
                                arrayListA0t.add(new C60902pU(C0RG.A00, hashSetA0x3));
                            }
                            if (!hashSetA0x4.isEmpty()) {
                                arrayListA0t.add(new C60902pU(C0RG.A01, hashSetA0x4));
                            }
                            if (!z) {
                                num = C0RG.A0Y;
                            }
                        } else {
                            arrayListA0t = AnonymousClass001.A0t();
                            arrayListA0t.add(new C60902pU(C0RG.A0C, hashSetA0x3));
                            num = C0RG.A0u;
                        }
                    } catch (C85463yV unused) {
                        arrayListA0t = AnonymousClass001.A0t();
                        num = C0RG.A1G;
                    } catch (C85473yW unused2) {
                        arrayListA0t = AnonymousClass001.A0t();
                        num = C0RG.A1O;
                    }
                }
            }
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            num = C0RG.A03;
        }
        arrayListA0t.add(new C60902pU(num, hashSetA0x));
        final C60912pV c60912pV = new C60912pV(enumC60882pR, c672232p.A03, c672232p.A04, arrayListA0t, set, hashSetA0x, c672232p.A01);
        for (AbstractC65192xK abstractC65192xK : c3iz.A04) {
            if (abstractC65192xK instanceof C60852pO) {
                StringBuilder sb = new StringBuilder();
                sb.append(c60912pV.A02);
                sb.append(" ");
                sb.append("onTaskStart");
                sb.append(" ");
                sb.append(c60912pV.A03);
                sb.append(" ");
                C60852pO.A00(c60912pV, sb);
                C60852pO.A01((C60852pO) abstractC65192xK, sb);
            } else if (abstractC65192xK instanceof C60832pL) {
                C60832pL c60832pL = (C60832pL) abstractC65192xK;
                Set<String> set2 = c60912pV.A08;
                C02A c02aA004 = c02b.A00();
                int size = set2.size();
                String[] strArr = new String[size];
                String[] strArr2 = new String[size];
                String[] strArr3 = new String[size];
                InterfaceC056402f interfaceC056402fA00 = c60832pL.A01.A00("AppModules::InitialInstallRequestTs-1");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jMax = Long.MIN_VALUE;
                boolean z2 = true;
                boolean z3 = false;
                int i5 = 0;
                boolean z4 = true;
                for (String str3 : set2) {
                    String strA00 = C0Ei.A00(c02aA004.A00(str3));
                    long j = interfaceC056402fA00.getLong(str3, jCurrentTimeMillis);
                    boolean zA07 = c02aA004.A07(str3);
                    Integer numA002 = c60832pL.A02.A00(str3);
                    Integer num5 = C0RG.A01;
                    if ((numA002 == num5 || numA002 == C0RG.A0C) && ((numA01 = AbstractC066707j.A01(str3)) == num5 || numA01 == C0RG.A0C)) {
                        str = "built_in";
                    } else {
                        C02I c02i2 = c60832pL.A06;
                        C24750yX.A0G(str3, 0);
                        Context context2 = c02i2.A00;
                        str = C0DU.A01(context2, str3) ? "installed_split" : AnonymousClass027.A02(c02i2.A01.A03(context2, str3)) ? "data_file" : "none";
                    }
                    strArr3[i5] = str;
                    boolean zEquals = "none".equals(str);
                    boolean z5 = !zEquals;
                    C24750yX.A0G(str3, 0);
                    boolean z6 = AbstractC066707j.A01(str3) == C0RG.A0N;
                    strArr[i5] = str3;
                    strArr2[i5] = strA00;
                    if (z6 && (zEquals || interfaceC056402fA00.contains(str3))) {
                        jMax = (long) Math.max(j, jMax);
                    }
                    z4 &= zA07;
                    z2 &= z5;
                    z3 |= z6;
                    i5++;
                }
                int i6 = c60912pV.A02;
                EnumC60882pR enumC60882pR3 = c60912pV.A03;
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60832pL.A03;
                String str4 = c60912pV.A04;
                String str5 = c60912pV.A05;
                int i7 = c60912pV.A01;
                int i8 = c60832pL.A00;
                lightweightQuickPerformanceLogger.markerStart(i8, i6);
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "total_module_count", set2.size());
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "use_case", enumC60882pR3.toString());
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "downloader", c60832pL.A04.getName());
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "is_app_foregrounded_on_start", !c60832pL.A05.A00.A0I());
                if (str4 != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, AbstractC76793hO.A00(58), str4);
                }
                if (str5 != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "entry_component_name", str5);
                }
                if (i7 >= 0) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "entry_fragment_id", i7);
                }
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "modules", strArr);
                if (jMax > 0) {
                    lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "max_initial_download_request_time", jMax);
                }
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "requested_modules", (String[]) c60912pV.A09.toArray(new String[0]));
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "download_state_cache", strArr2);
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "all_loaded", z4);
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "all_local", z2);
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "any_downloadable", z3);
                lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "module_location", strArr3);
                if (enumC60882pR3 == EnumC60882pR.A09) {
                    List<C60902pU> list = c60912pV.A06;
                    String[] strArr4 = new String[list.size()];
                    int i9 = 0;
                    for (C60902pU c60902pU : list) {
                        Integer num6 = c60902pU.A00;
                        if (num6 == C0RG.A00 || num6 == C0RG.A01) {
                            lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, AbstractC69043Ec.A00(num6), (String[]) c60902pU.A01.toArray(new String[0]));
                        } else {
                            strArr4[i9] = AbstractC69043Ec.A00(num6);
                            i9++;
                        }
                        lightweightQuickPerformanceLogger.markerAnnotate(i8, i6, "actions", strArr4);
                    }
                }
            } else if (abstractC65192xK instanceof C2pN) {
                C2pN c2pN = (C2pN) abstractC65192xK;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strValueOf = String.valueOf(jCurrentTimeMillis2);
                C056302e c056302e = c2pN.A00;
                InterfaceC056402f interfaceC056402fA002 = c056302e.A00("AppModules::InitialInstallRequestTs-1");
                C06F c06fAQD = interfaceC056402fA002.AQD();
                EnumC60882pR enumC60882pR4 = c60912pV.A03;
                boolean z7 = false;
                boolean z8 = true;
                if (enumC60882pR4 != EnumC60882pR.A04) {
                    z8 = false;
                    boolean z9 = enumC60882pR4 == EnumC60882pR.A02;
                    InterfaceC056402f interfaceC056402fA003 = c056302e.A00("AppModules::InitialPrefetchTime");
                    C06F c06fAQD2 = c056302e.A00("AppModules::LastPrefetchTime").AQD();
                    C06F c06fAQD3 = interfaceC056402fA003.AQD();
                    boolean z10 = false;
                    boolean z11 = false;
                    boolean z12 = false;
                    for (String str6 : c60912pV.A08) {
                        C24750yX.A0G(str6, 0);
                        if (c60912pV.A07.contains(str6) && !interfaceC056402fA002.contains(str6)) {
                            c06fAQD.A09(str6, jCurrentTimeMillis2);
                            z10 = true;
                        }
                        if (z8) {
                            C60802pI c60802pI = c2pN.A01;
                            c60802pI.A05(str6, "last_fg_ver", c2pN.A02);
                            c60802pI.A05(str6, "last_fg_time", strValueOf);
                            z7 = true;
                        }
                        if (z9) {
                            C60802pI c60802pI2 = c2pN.A01;
                            c60802pI2.A05(str6, "last_entry_time", strValueOf);
                            if (c60802pI2.A04(str6, "first_entry_time") == null) {
                                c60802pI2.A05(str6, "first_entry_time", strValueOf);
                            }
                            z7 = true;
                        }
                        EnumC60882pR enumC60882pR5 = EnumC60882pR.A08;
                        if (enumC60882pR4 == enumC60882pR5 || enumC60882pR4 == EnumC60882pR.A09) {
                            C60802pI c60802pI3 = c2pN.A01;
                            if (c60802pI3.A04(str6, "first_request_was_prefetch") == null && c60802pI3.A04(str6, "first_entry_time") == null) {
                                c60802pI3.A05(str6, "first_request_was_prefetch", "true");
                                z7 = true;
                            }
                        }
                        if (enumC60882pR4 == enumC60882pR5 || enumC60882pR4 == EnumC60882pR.A09) {
                            if (!interfaceC056402fA003.contains(str6)) {
                                c06fAQD3.A09(str6, jCurrentTimeMillis2);
                                z11 = true;
                            }
                            c06fAQD2.A09(str6, jCurrentTimeMillis2);
                            z12 = true;
                        }
                    }
                    if (z7) {
                        C60802pI c60802pI4 = c2pN.A01;
                        c60802pI4.A03.execute(new AnonymousClass515(c60802pI4));
                    }
                    if (z10) {
                        c06fAQD.A05();
                    }
                    if (z11) {
                        c06fAQD3.A05();
                    }
                    if (z12) {
                        c06fAQD2.A05();
                    }
                    for (C60902pU c60902pU2 : c60912pV.A06) {
                        Integer num7 = c60902pU2.A00;
                        if (num7 == C0RG.A01 || num7 == C0RG.A00 || num7 == C0RG.A0C) {
                            C06F c06fA0E = C18O.A0E(c056302e, "AppModules::Uninstall");
                            Iterator it4 = c60902pU2.A01.iterator();
                            while (it4.hasNext()) {
                                c06fA0E.A07(AnonymousClass001.A0h(it4));
                            }
                            c06fA0E.A0D();
                        }
                        if (num7 == C0RG.A00 || num7 == C0RG.A0C) {
                            if (enumC60882pR4 != EnumC60882pR.A08 && enumC60882pR4 != EnumC60882pR.A09 && enumC60882pR4 != EnumC60882pR.A03) {
                                C06F c06fA0E2 = C18O.A0E(c056302e, "AppModules::PrevDownload");
                                Iterator it5 = c60902pU2.A01.iterator();
                                while (it5.hasNext()) {
                                    c06fA0E2.A0C(AnonymousClass001.A0h(it5), true);
                                }
                                c06fA0E2.A0D();
                            }
                        }
                    }
                }
            }
        }
        C60932pX c60932pX2 = new C60932pX();
        C3IZ.A00(c60912pV, enumC60882pR, c672232p, c3iz, c60932pX2, c60912pV.A06.iterator());
        C60942pY c60942pY = c60932pX2.A00;
        c60942pY.A06(new InterfaceC75983eJ(i4, c60912pV, c672232p, c3iz) { // from class: X.3U3

            /* renamed from: $t */
            public final int f323$t;
            public final Object A00;
            public final Object A01;
            public final Object A02;

            {
                this.f323$t = i4;
                this.A02 = c3iz;
                this.A01 = c60912pV;
                this.A00 = c672232p;
            }

            /* JADX WARN: Removed duplicated region for block: B:139:0x0219 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:141:0x021d A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0120 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0120 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x019d  */
            @Override // p000X.InterfaceC75983eJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void Bwb(C60942pY c60942pY2) {
                short s;
                EnumC60882pR enumC60882pR32;
                String string;
                C06F c06fA0E3;
                boolean z22;
                String str22;
                if (this.f323$t != 0) {
                    C24750yX.A0G(c60942pY2, 0);
                    boolean zA09 = c60942pY2.A09();
                    if (zA09) {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        C672232p c672232p2 = (C672232p) this.A01;
                        Set set3 = c672232p2.A05;
                        arrayListA0t2.add(new C60902pU(C0RG.A0N, set3));
                        for (AbstractC65192xK abstractC65192xK2 : ((C3IZ) this.A02).A04) {
                            C60912pV c60912pV2 = new C60912pV(EnumC60882pR.A0A, null, null, arrayListA0t2, set3, set3, -1);
                            boolean zEquals2 = "AUTO_UNINSTALL".equals(c672232p2.A04);
                            if (abstractC65192xK2 instanceof C2pN) {
                                C056302e c056302e2 = ((C2pN) abstractC65192xK2).A00;
                                InterfaceC056402f interfaceC056402fA004 = c056302e2.A00("AppModules::UninstallInitialRequestTime");
                                C06F c06fAQD4 = interfaceC056402fA004.AQD();
                                C06F c06fA0E22 = C18O.A0E(c056302e2, "AppModules::Uninstall");
                                C06F c06fA0E32 = C18O.A0E(c056302e2, "AppModules::PrevDownload");
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                Iterator it6 = c60912pV2.A09.iterator();
                                while (it6.hasNext()) {
                                    String strA0h2 = AnonymousClass001.A0h(it6);
                                    if (!interfaceC056402fA004.contains(strA0h2)) {
                                        c06fAQD4.A09(strA0h2, jCurrentTimeMillis3);
                                    }
                                    c06fA0E22.A0C(strA0h2, true);
                                    c06fA0E32.A07(strA0h2);
                                }
                                c06fAQD4.A05();
                                c06fA0E22.A05();
                                c06fA0E32.A05();
                            } else if (abstractC65192xK2 instanceof C60832pL) {
                                C60832pL c60832pL2 = (C60832pL) abstractC65192xK2;
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c60832pL2.A03;
                                int i22 = c60832pL2.A00;
                                int i32 = c60912pV2.A02;
                                lightweightQuickPerformanceLogger2.markerStart(i22, i32);
                                lightweightQuickPerformanceLogger2.markerAnnotate(i22, i32, "downloader", c60832pL2.A04.getName());
                                lightweightQuickPerformanceLogger2.markerAnnotate(i22, i32, "use_case", c60912pV2.A03.toString());
                                lightweightQuickPerformanceLogger2.markerAnnotate(i22, i32, "auto_uninstalled", zEquals2);
                                Set set22 = c60912pV2.A09;
                                String[] strArr5 = new String[set22.size()];
                                long[] jArr = new long[set22.size()];
                                InterfaceC056402f interfaceC056402fA0022 = c60832pL2.A01.A00("AppModules::LastLoadTimestamp");
                                Iterator it22 = set22.iterator();
                                int i42 = 0;
                                while (it22.hasNext()) {
                                    String strA0h22 = AnonymousClass001.A0h(it22);
                                    strArr5[i42] = strA0h22;
                                    jArr[i42] = interfaceC056402fA0022.getLong(strA0h22, 0L);
                                    i42++;
                                }
                                lightweightQuickPerformanceLogger2.markerAnnotate(i22, i32, "modules", strArr5);
                                lightweightQuickPerformanceLogger2.markerAnnotate(i22, i32, "last_load_times", jArr);
                                lightweightQuickPerformanceLogger2.markerEnd(i22, i32, (short) 2);
                            }
                        }
                    }
                    C60932pX.A00((C60932pX) this.A00, new C60962pa(null, -1, zA09, false));
                    return;
                }
                C24750yX.A0G(c60942pY2, 0);
                for (AbstractC65192xK abstractC65192xK22 : ((C3IZ) this.A02).A04) {
                    C60912pV c60912pV22 = (C60912pV) this.A01;
                    C60962pa c60962pa = (C60962pa) c60942pY2.A04();
                    Exception exc = ((C672232p) this.A00).A00;
                    if (abstractC65192xK22 instanceof C60832pL) {
                        C60832pL c60832pL22 = (C60832pL) abstractC65192xK22;
                        int i52 = c60912pV22.A02;
                        List list2 = c60912pV22.A06;
                        if (list2.size() == 1 && ((C60902pU) list2.get(0)).A00 == C0RG.A0Y && ((enumC60882pR32 = c60912pV22.A03) == EnumC60882pR.A09 || enumC60882pR32 == EnumC60882pR.A03)) {
                            c60832pL22.A03.markerDrop(i52);
                        } else {
                            if (exc != null) {
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger22 = c60832pL22.A03;
                                int i62 = c60832pL22.A00;
                                String message = exc.getMessage();
                                if (message == null) {
                                    message = AnonymousClass001.A0X(exc);
                                    C24750yX.A0C(message);
                                }
                                lightweightQuickPerformanceLogger22.markerAnnotate(i62, i52, "exception", message);
                            } else if (c60962pa != null && !c60962pa.A04) {
                                c60832pL22.A03.markerAnnotate(c60832pL22.A00, i52, AbstractC76793hO.A00(16), c60962pa.A00);
                            }
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = c60832pL22.A03;
                            int i72 = c60832pL22.A00;
                            lightweightQuickPerformanceLogger3.markerAnnotate(i72, i52, "is_app_foregrounded_on_complete", !c60832pL22.A05.A00.A0I());
                            if (exc != null || c60962pa == null) {
                                s = 3;
                                lightweightQuickPerformanceLogger3.markerEnd(i72, i52, s);
                            } else {
                                s = 2;
                                if (!c60962pa.A04) {
                                }
                                lightweightQuickPerformanceLogger3.markerEnd(i72, i52, s);
                            }
                        }
                    } else if (abstractC65192xK22 instanceof C60852pO) {
                        C60852pO c60852pO = (C60852pO) abstractC65192xK22;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(c60912pV22.A02);
                        sbA0k.append(" ");
                        sbA0k.append("onTaskComplete");
                        sbA0k.append(" ");
                        sbA0k.append("[");
                        if (c60962pa != null) {
                            sbA0k.append(c60962pa.A04);
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0k.append(c60962pa.A03);
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            Throwable th = c60962pa.A02;
                            if (th == null || (string = th.toString()) == null) {
                                string = "";
                            }
                            sbA0k.append(string);
                        }
                        sbA0k.append("]");
                        AbstractC65192xK.A03(c60912pV22, c60852pO, sbA0k);
                    } else if (abstractC65192xK22 instanceof C60792pH) {
                        C60792pH c60792pH = (C60792pH) abstractC65192xK22;
                        if (exc != null) {
                            if (c60962pa != null) {
                                if (!c60962pa.A03) {
                                }
                            }
                            if (c60792pH.A01) {
                            }
                        } else if (c60962pa == null) {
                            if (c60792pH.A01) {
                                c06fA0E3 = C18O.A0E(c60792pH.A00, AbstractC93724aA.A00(588));
                                c06fA0E3.A0C(AbstractC93724aA.A00(1268), true);
                                c06fA0E3.A05();
                            }
                        } else if (!c60962pa.A04) {
                            if (!c60962pa.A03) {
                                if (c60792pH.A01) {
                                }
                            }
                        }
                    } else if (abstractC65192xK22 instanceof C60822pK) {
                        C60822pK c60822pK = (C60822pK) abstractC65192xK22;
                        if (exc instanceof C0Ej) {
                            c60822pK.A00.DBT("App module security exception", exc);
                        }
                    } else {
                        C2pN c2pN2 = (C2pN) abstractC65192xK22;
                        boolean z32 = false;
                        if (exc == null && c60962pa != null && c60962pa.A04) {
                            z22 = true;
                            str22 = "success";
                        } else {
                            z22 = false;
                            str22 = "fail";
                        }
                        long jCurrentTimeMillis22 = System.currentTimeMillis();
                        C056302e c056302e22 = c2pN2.A00;
                        InterfaceC056402f interfaceC056402fA0032 = c056302e22.A00("AppModules::InitialInstallRequestTs-1");
                        InterfaceC056402f interfaceC056402fA0042 = c056302e22.A00("AppModules::InstallLatency-1");
                        c06fA0E3 = interfaceC056402fA0042.AQD();
                        Iterator it32 = c60912pV22.A08.iterator();
                        while (it32.hasNext()) {
                            String strA0h3 = AnonymousClass001.A0h(it32);
                            if (c60912pV22.A03 == EnumC60882pR.A04) {
                                c2pN2.A01.A05(strA0h3, "last_fg_result", str22);
                            }
                            if (z22 && interfaceC056402fA0032.contains(strA0h3) && !interfaceC056402fA0042.contains(strA0h3)) {
                                c06fA0E3.A09(strA0h3, jCurrentTimeMillis22 - interfaceC056402fA0032.getLong(strA0h3, 0L));
                                z32 = true;
                            }
                        }
                        if (c60912pV22.A03 == EnumC60882pR.A04) {
                            C60802pI c60802pI5 = c2pN2.A01;
                            c60802pI5.A03.execute(new AnonymousClass515(c60802pI5));
                        }
                        if (z32) {
                            c06fA0E3.A05();
                        }
                    }
                }
            }
        }, c3iz.A05);
        return c60942pY;
    }
}
