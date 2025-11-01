package p000X;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.QbZ */
/* loaded from: classes10.dex */
public abstract class AbstractC53803QbZ {
    /* JADX WARN: Code restructure failed: missing block: B:188:0x00fe, code lost:
    
        if (r2 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0100, code lost:
    
        android.net.Uri.parse(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0108, code lost:
    
        p000X.AbstractC54086QoK.A08(r3);
        android.net.Uri.fromFile(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x010e, code lost:
    
        p000X.C06D.A02(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0115, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x015e A[Catch: Exception -> 0x01f4, all -> 0x0277, TryCatch #1 {all -> 0x0277, blocks: (B:145:0x0006, B:149:0x0014, B:151:0x0026, B:155:0x004e, B:157:0x0054, B:159:0x0065, B:196:0x011d, B:198:0x0123, B:202:0x012e, B:203:0x0136, B:205:0x013c, B:206:0x0144, B:208:0x014a, B:214:0x015e, B:216:0x0166, B:218:0x0174, B:222:0x0180, B:224:0x0186, B:227:0x01a0, B:229:0x01a6, B:231:0x01aa, B:234:0x01ba, B:237:0x01df, B:235:0x01c5, B:236:0x01dd, B:225:0x0193, B:239:0x01e5, B:241:0x01ee, B:238:0x01e1, B:240:0x01ea, B:242:0x01ef, B:245:0x01f6, B:249:0x01ff, B:250:0x0203, B:248:0x01fc, B:255:0x0274, B:160:0x0077, B:161:0x0082, B:163:0x0088, B:164:0x00a3, B:166:0x00a9, B:189:0x0100, B:191:0x010e, B:192:0x0115, B:190:0x0108, B:169:0x00b0, B:172:0x00ba, B:174:0x00c0, B:177:0x00c6, B:179:0x00d4, B:182:0x00ec, B:180:0x00e1, B:187:0x00fb, B:193:0x0116, B:254:0x0271, B:257:0x0276, B:152:0x0039, B:148:0x0012), top: B:263:0x0006, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53733QZw A00(InterfaceC56077RvR interfaceC56077RvR, InterfaceC56077RvR interfaceC56077RvR2, C54044Qmv c54044Qmv, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws Exception {
        HashMap map;
        PfR pfR;
        C53733QZw c53733QZw;
        C53733QZw c53733QZwAT3;
        boolean z6;
        int i;
        C53733QZw c53733QZwAT32;
        long jMax;
        AbstractC53794QbQ.A01("MediaCompositionMetadataExtractor.extractVideoMetadata");
        try {
            PfR pfR2 = PfR.A05;
            PfR pfR3 = c54044Qmv.A0E(pfR2) != null ? pfR2 : PfR.A02;
            long jA03 = AbstractC54082QoB.A03(interfaceC56077RvR2, pfR3, c54044Qmv, z4);
            HashMap mapA0w = AnonymousClass001.A0w();
            if (z5) {
                map = mapA0w;
                A02(interfaceC56077RvR, interfaceC56077RvR2, pfR2, c54044Qmv, map, z4);
                pfR = PfR.A02;
                A02(interfaceC56077RvR, interfaceC56077RvR2, pfR, c54044Qmv, map, z4);
            } else {
                map = mapA0w;
                A01(interfaceC56077RvR, interfaceC56077RvR2, pfR2, c54044Qmv, map, z4);
                pfR = PfR.A02;
                A01(interfaceC56077RvR, interfaceC56077RvR2, pfR, c54044Qmv, map, z4);
            }
            Long lValueOf = null;
            if (pfR3 != pfR) {
                try {
                    HashMap mapA0E = c54044Qmv.A0E(pfR3);
                    mapA0E.getClass();
                    c53733QZw = null;
                    int i2 = -1;
                    int i3 = 0;
                    while (true) {
                        if (i3 < mapA0E.size()) {
                            C53778Qax c53778Qax = (C53778Qax) AbstractC50863Ofy.A0o(mapA0E, i3);
                            c53778Qax.getClass();
                            C52891PvD c52891PvD = (C52891PvD) AnonymousClass001.A0v(c53778Qax.A04).get(0);
                            C52857Pud c52857Pud = c52891PvD.A04;
                            File file = c52857Pud.A01;
                            URL url = c52857Pud.A02;
                            if (c52857Pud.A00 != PeT.A04) {
                                if (c52891PvD.A02()) {
                                    break;
                                }
                                InterfaceC56077RvR interfaceC56077RvR3 = interfaceC56077RvR2;
                                if (c52891PvD.A04(z4)) {
                                    interfaceC56077RvR3 = interfaceC56077RvR;
                                }
                                C52857Pud c52857Pud2 = c52891PvD.A04;
                                if (c52857Pud2.A01 == null) {
                                    boolean z7 = c52857Pud2.A02 != null;
                                    AbstractC54086QoK.A09(z7, "file, url and drawable is null");
                                    C06D.A02(interfaceC56077RvR3);
                                    C52857Pud c52857Pud3 = c52891PvD.A04;
                                    File file2 = c52857Pud3.A01;
                                    if (file2 != null) {
                                        c53733QZwAT3 = interfaceC56077RvR3.AT2(AbstractC50864Ofz.A0S(file2.getCanonicalPath()));
                                    } else {
                                        URL url2 = c52857Pud3.A02;
                                        AbstractC54086QoK.A08(url2);
                                        c53733QZwAT3 = interfaceC56077RvR3.AT3(url2);
                                    }
                                    if (c53733QZwAT3 != null) {
                                        int iMin = Math.min(c53733QZwAT3.A05, c53733QZwAT3.A03);
                                        if (iMin > i2) {
                                            c53733QZw = c53733QZwAT3;
                                            i2 = iMin;
                                        }
                                        if (!z) {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i3++;
                        }
                    }
                    try {
                        c53733QZw.getClass();
                        break;
                    } catch (NullPointerException e) {
                        AbstractC059703u.A00(e);
                        throw e;
                    }
                } catch (IOException | IllegalArgumentException | NullPointerException | RuntimeException e2) {
                    throw e2;
                }
            }
            c53733QZw = (mapA0w.get(pfR) == null || ((HashMap) mapA0w.get(pfR)).get(0) == null) ? null : (C53733QZw) AbstractC50863Ofy.A14(0, (HashMap) mapA0w.get(pfR)).get(0);
            if (z2) {
                try {
                    HashMap mapA0E2 = c54044Qmv.A0E(pfR3);
                    int size = mapA0E2 != null ? mapA0E2.size() : 0;
                    if (z3) {
                        Iterator itA10 = AnonymousClass001.A10(c54044Qmv.A0C(pfR3));
                        loop0: while (itA10.hasNext()) {
                            Iterator itA102 = AbstractC22353AkE.A10(C18P.A0g(itA10));
                            while (itA102.hasNext()) {
                                if (C53906QiN.A00(itA102).A06()) {
                                    z6 = false;
                                    break loop0;
                                }
                            }
                        }
                        z6 = true;
                        long j = 0;
                        for (i = 0; i < size; i++) {
                            List listA0F = c54044Qmv.A0F(pfR3, i);
                            if (listA0F == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C52891PvD c52891PvD2 = (C52891PvD) listA0F.get(0);
                            if (c52891PvD2.A04.A00 != PeT.A04) {
                                InterfaceC56077RvR interfaceC56077RvR4 = interfaceC56077RvR2;
                                if (c52891PvD2.A04(z4)) {
                                    interfaceC56077RvR4 = interfaceC56077RvR;
                                }
                                if (interfaceC56077RvR4 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                File file3 = c52891PvD2.A04.A01;
                                if (file3 != null) {
                                    c53733QZwAT32 = InterfaceC56077RvR.A00(interfaceC56077RvR4, AnonymousClass001.A0G(file3.getCanonicalPath()));
                                } else {
                                    URL url3 = c52891PvD2.A04.A02;
                                    AbstractC54086QoK.A08(url3);
                                    c53733QZwAT32 = interfaceC56077RvR4.AT3(url3);
                                }
                                if (c53733QZwAT32 != null) {
                                    if (c52891PvD2.A04(z4)) {
                                        long j2 = c53733QZwAT32.A08;
                                        if (z6) {
                                            long j3 = c52891PvD2.A02;
                                            int i4 = c52891PvD2.A00;
                                            jMax = j2 * (((int) ((0 < j3 - QVD.A01 ? r17 : 0L) / QVD.A00(i4, j3, z3))) + 2);
                                        } else {
                                            jMax = (long) (j2 * Math.max(TimeUnit.SECONDS.convert(c52891PvD2.A02, TimeUnit.MICROSECONDS), 1.0d) * 30.0d);
                                        }
                                    } else {
                                        jMax = c53733QZwAT32.A08;
                                    }
                                    j += jMax;
                                }
                            }
                        }
                        lValueOf = Long.valueOf(j);
                    } else {
                        z6 = false;
                        long j4 = 0;
                        while (i < size) {
                        }
                        lValueOf = Long.valueOf(j4);
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            }
            c53733QZw.getClass();
            long jLongValue = lValueOf != null ? lValueOf.longValue() : c53733QZw.A08;
            return new C53733QZw(c53733QZw.A09, c53733QZw.A0E, c53733QZw.A0J, c53733QZw.A0C, c53733QZw.A0H, c53733QZw.A0F, c53733QZw.A0B, c53733QZw.A0A, c53733QZw.A0D, c53733QZw.A0G, c53733QZw.A0I, map, c53733QZw.A0L, c53733QZw.A05, c53733QZw.A03, c53733QZw.A04, c53733QZw.A02, c53733QZw.A01, c53733QZw.A00, jA03 / 1000, (((8 * jLongValue) * 1000) * 1000) / jA03, jLongValue, false);
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    public static void A01(InterfaceC56077RvR interfaceC56077RvR, InterfaceC56077RvR interfaceC56077RvR2, PfR pfR, C54044Qmv c54044Qmv, HashMap map, boolean z) {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            map.put(pfR, mapA0w);
            Iterator itA10 = AnonymousClass001.A10(mapA0E);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                mapA0w.put(entryA13.getKey(), arrayListA0t);
                entryA13.getValue();
                Iterator itA00 = C53778Qax.A00((C53778Qax) entryA13.getValue());
                while (itA00.hasNext()) {
                    C52891PvD c52891PvD = (C52891PvD) itA00.next();
                    C52857Pud c52857Pud = c52891PvD.A04;
                    File file = c52857Pud.A01;
                    URL url = c52857Pud.A02;
                    try {
                        if (c52891PvD.A02()) {
                            if (file == null && url == null) {
                                throw AnonymousClass001.A0L("both source file and url are empty");
                            }
                            C06D.A02(null);
                            throw C0RU.createAndThrow();
                        }
                        if (c52891PvD.A04(z)) {
                            AbstractC54086QoK.A09(AnonymousClass001.A1S(file), "Segment source file is null");
                            C06D.A02(interfaceC56077RvR);
                            AbstractC54086QoK.A08(file);
                            arrayListA0t.add(interfaceC56077RvR.AT2(Uri.fromFile(file)));
                        } else {
                            C06D.A02(interfaceC56077RvR2);
                            if (file != null) {
                                arrayListA0t.add(interfaceC56077RvR2.AT2(Uri.fromFile(file)));
                            } else if (url != null) {
                                arrayListA0t.add(interfaceC56077RvR2.AT3(url));
                            }
                        }
                    } catch (IOException | IllegalArgumentException | NullPointerException | RuntimeException e) {
                        throw e;
                    }
                }
            }
        }
    }

    public static void A02(InterfaceC56077RvR interfaceC56077RvR, InterfaceC56077RvR interfaceC56077RvR2, PfR pfR, C54044Qmv c54044Qmv, HashMap map, boolean z) {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            map.put(pfR, mapA0w);
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator itA10 = AnonymousClass001.A10(mapA0E);
            while (itA10.hasNext()) {
                arrayListA0t.add(executorServiceNewFixedThreadPool.submit(new CallableC55035RXx(1, interfaceC56077RvR2, interfaceC56077RvR, itA10.next(), z)));
            }
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                AbstractC93754aD.A1P(mapA0w, (Map.Entry) ((Future) it.next()).get());
            }
        }
    }
}
