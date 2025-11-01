package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.3IZ */
/* loaded from: classes2.dex */
public final class C3IZ {
    public C59952nq A00;
    public C60862pP A01;
    public InterfaceC76383fE A02;
    public C60812pJ A03;
    public Collection A04;
    public Executor A05;

    public static final void A00(final C60912pV c60912pV, final EnumC60882pR enumC60882pR, final C672232p c672232p, final C3IZ c3iz, final C60932pX c60932pX, final Iterator it) {
        C69903Hz c69903Hz;
        if (!it.hasNext()) {
            C18960nH.A0P("RequestManager", "executeAction is called when no actions exist %s", c60912pV.A06.toString());
            if (c60932pX != null) {
                c60932pX.A01(AnonymousClass001.A0P("executeAction is called when no actions exist"));
                return;
            }
            return;
        }
        C60902pU c60902pU = (C60902pU) it.next();
        final C60932pX c60932pX2 = new C60932pX();
        C60942pY c60942pY = c60932pX2.A00;
        c60942pY.A06(new InterfaceC75983eJ() { // from class: X.3U6
            @Override // p000X.InterfaceC75983eJ
            public void Bwb(C60942pY c60942pY2) {
                C24750yX.A0G(c60942pY2, 0);
                C69903Hz c69903Hz2 = (C69903Hz) c60942pY2.A04();
                if (c69903Hz2 == null) {
                    C18960nH.A0G("RequestManager", "No action result provided - use ActionResult to pass exceptions.");
                    C60932pX c60932pX3 = c60932pX;
                    if (c60932pX3 != null) {
                        c60932pX3.A01(AnonymousClass001.A0P("No action result provided - use ActionResult to pass exceptions."));
                        return;
                    }
                    return;
                }
                C60962pa c60962pa = c69903Hz2.A00;
                C60932pX c60932pX4 = c60932pX;
                if (c60932pX4 != null && c60962pa != null) {
                    C60932pX.A00(c60932pX4, c60962pa);
                    c672232p.A00 = c69903Hz2.A01;
                }
                Iterator it2 = it;
                if (!it2.hasNext() && c60932pX4 != null && !c60932pX4.A00.A08()) {
                    C18960nH.A0P("RequestManager", "All actions executed, but task is incomplete %s", c60912pV.A06.toString());
                    c60932pX4.A01(AnonymousClass001.A0P("All actions executed, but task is incomplete"));
                } else if (c69903Hz2.A02 && it2.hasNext()) {
                    C3IZ c3iz2 = c3iz;
                    C672232p c672232p2 = c672232p;
                    EnumC60882pR enumC60882pR2 = enumC60882pR;
                    if (c60932pX4 == null || c60932pX4.A00.A08()) {
                        c60932pX4 = null;
                    }
                    C3IZ.A00(c60912pV, enumC60882pR2, c672232p2, c3iz2, c60932pX4, it2);
                }
            }
        }, c3iz.A05);
        if (c60902pU != null) {
            switch (c60902pU.A00.intValue()) {
                case 0:
                    Set set = c60902pU.A01;
                    for (AbstractC65192xK abstractC65192xK : c3iz.A04) {
                        if (abstractC65192xK instanceof C60832pL) {
                            C60832pL c60832pL = (C60832pL) abstractC65192xK;
                            C24750yX.A0G(c60912pV, 0);
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60832pL.A03;
                            int i = c60832pL.A00;
                            int i2 = c60912pV.A02;
                            lightweightQuickPerformanceLogger.markerPoint(i, i2, "download_batch_start");
                            Set set2 = c60912pV.A08;
                            long[] jArr = new long[set2.size()];
                            InterfaceC056402f interfaceC056402fA00 = c60832pL.A01.A00("AppModules::UninstallLastFinishTime");
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Iterator it2 = set2.iterator();
                            int i3 = 0;
                            while (it2.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it2);
                                if (interfaceC056402fA00.contains(strA0h)) {
                                    jArr[i3] = jCurrentTimeMillis - interfaceC056402fA00.getLong(strA0h, 0L);
                                }
                                i3++;
                            }
                            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "time_since_last_uninstall", jArr);
                        } else if (abstractC65192xK instanceof C60852pO) {
                            StringBuilder sbA02 = AbstractC65192xK.A02(c60912pV);
                            sbA02.append(" ");
                            sbA02.append("onDownloadBatchStart");
                            AbstractC65192xK.A03(c60912pV, (C60852pO) abstractC65192xK, sbA02);
                        }
                    }
                    c3iz.A02.DC3(new C3L3(enumC60882pR, set)).A06(new C3U4(3, c3iz, c60932pX2, c60912pV), c3iz.A05);
                    return;
                case 1:
                    final Set set3 = c60902pU.A01;
                    c3iz.A05.execute(new Runnable() { // from class: X.3Zr
                        public static final String __redex_internal_original_name = "RequestManager$executeLoad$1";

                        /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x00eb A[Catch: IOException -> 0x0116, all -> 0x0118, LOOP:4: B:48:0x00e5->B:50:0x00eb, LOOP_END, TryCatch #0 {IOException -> 0x0116, blocks: (B:12:0x0047, B:13:0x004b, B:15:0x0051, B:34:0x00b7, B:35:0x00bb, B:37:0x00c1, B:47:0x00df, B:48:0x00e5, B:50:0x00eb, B:51:0x00f5), top: B:69:0x0047, outer: #1 }] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            Iterator it3;
                            boolean z;
                            try {
                                C3IZ c3iz2 = c3iz;
                                Set set4 = set3;
                                C60912pV c60912pV2 = c60912pV;
                                Collection<AbstractC65192xK> collection = c3iz2.A04;
                                for (AbstractC65192xK abstractC65192xK2 : collection) {
                                    if (abstractC65192xK2 instanceof C60832pL) {
                                        C60832pL c60832pL2 = (C60832pL) abstractC65192xK2;
                                        C24750yX.A0G(c60912pV2, 0);
                                        c60832pL2.A03.markerPoint(c60832pL2.A00, c60912pV2.A02, "load_batch_start");
                                    } else if (abstractC65192xK2 instanceof C60852pO) {
                                        StringBuilder sbA022 = AbstractC65192xK.A02(c60912pV2);
                                        sbA022.append(" ");
                                        sbA022.append("onLoadBatchStart");
                                        AbstractC65192xK.A03(c60912pV2, (C60852pO) abstractC65192xK2, sbA022);
                                    }
                                }
                                try {
                                    try {
                                        Iterator it4 = set4.iterator();
                                        while (it4.hasNext()) {
                                            String strA0h2 = AnonymousClass001.A0h(it4);
                                            IOException iOException = null;
                                            try {
                                                try {
                                                    Collection<AbstractC65192xK> collection2 = c3iz2.A04;
                                                    for (AbstractC65192xK abstractC65192xK3 : collection2) {
                                                        if (abstractC65192xK3 instanceof C60832pL) {
                                                            C60832pL c60832pL3 = (C60832pL) abstractC65192xK3;
                                                            C24750yX.A0I(c60912pV2, strA0h2);
                                                            c60832pL3.A03.markerPoint(c60832pL3.A00, c60912pV2.A02, C18N.A0x(Locale.US, "%s%d_start", Arrays.copyOf(AnonymousClass001.A1a("load", C60912pV.A00(c60912pV2, strA0h2)), 2)), strA0h2);
                                                        } else if (abstractC65192xK3 instanceof C60852pO) {
                                                            C24750yX.A0I(c60912pV2, strA0h2);
                                                        }
                                                    }
                                                    Integer numA00 = c3iz2.A00.A00(strA0h2);
                                                    if (numA00 != C0RG.A01) {
                                                        z = numA00 == C0RG.A0C;
                                                    }
                                                    C60812pJ c60812pJ = c3iz2.A03;
                                                    synchronized (c60812pJ) {
                                                        C24750yX.A0G(strA0h2, 0);
                                                        c60812pJ.A00.A04(strA0h2, z);
                                                    }
                                                    Iterator it5 = collection2.iterator();
                                                    while (it5.hasNext()) {
                                                        ((AbstractC65192xK) it5.next()).A05(c60912pV2, null, strA0h2);
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    it3 = c3iz2.A04.iterator();
                                                    while (it3.hasNext()) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e) {
                                                C18960nH.A0K("RequestManager", "Exception while loading module %s", e, strA0h2);
                                                try {
                                                    throw e;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    iOException = e;
                                                    it3 = c3iz2.A04.iterator();
                                                    while (it3.hasNext()) {
                                                        ((AbstractC65192xK) it3.next()).A05(c60912pV2, iOException, strA0h2);
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        C60932pX.A00(c60932pX2, new C69903Hz(null, null, true));
                                    } catch (IOException e2) {
                                        throw e2;
                                    }
                                } finally {
                                    Iterator it6 = collection.iterator();
                                    while (it6.hasNext()) {
                                        ((AbstractC65192xK) it6.next()).A04(c60912pV2, null);
                                    }
                                }
                            } catch (IOException e3) {
                                C60932pX.A00(c60932pX2, new C69903Hz(new C60962pa(null, -1, false, false), e3, false));
                            }
                        }
                    });
                    return;
                case 2:
                    c3iz.A02.ANQ(new C3L3(enumC60882pR, c60902pU.A01));
                    c69903Hz = new C69903Hz(null, null, true);
                    break;
                case 3:
                case 7:
                default:
                    return;
                case 4:
                case 5:
                    c69903Hz = new C69903Hz(new C60962pa(null, -1, true, false), null, true);
                    break;
                case 6:
                    c69903Hz = new C69903Hz(new C60962pa(null, -2, false, true), null, true);
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                    c69903Hz = new C69903Hz(new C60962pa(null, -1, false, false), null, true);
                    break;
            }
            c60942pY.A07(c69903Hz);
        }
    }
}
