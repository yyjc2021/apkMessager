package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzh */
/* loaded from: classes10.dex */
public final class C54287Qzh implements InterfaceC165217nY, InterfaceC55605RlS, InterfaceC55558RkR {
    public static final Pattern A0R = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern A0S = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC55897Rrz A03;
    public C6M5 A04;
    public C6N2 A05;
    public C6N3 A06;
    public InterfaceC55603RlQ A07;
    public InterfaceC56111RwB A08;
    public C6N1 A09;
    public InterfaceC55948Rt3 A0A;
    public C6M2 A0B;
    public InterfaceC163387kN A0C;
    public InterfaceC55610RlX A0D;
    public InterfaceC55611RlY A0E;
    public C7ZD A0F;
    public C52539Pp8 A0G;
    public C53892Qi8 A0H;
    public InterfaceC55559RkS A0I;
    public C54135Qpy A0J;
    public C6NL A0K;
    public IdentityHashMap A0L;
    public List A0M;
    public boolean A0N;
    public C54301Qzv[] A0O;
    public C53493QKa[] A0P;
    public C54293Qzn[] A0Q;

    public static C52821Pu0 A00(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            C52821Pu0 c52821Pu0 = (C52821Pu0) list.get(i);
            if (str.equals(c52821Pu0.A01)) {
                return c52821Pu0;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:345:0x0367, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0080 A[Catch: Pcm -> 0x03d6, TryCatch #0 {Pcm -> 0x03d6, blocks: (B:219:0x0057, B:221:0x005f, B:223:0x0064, B:226:0x0080, B:227:0x00b9, B:229:0x00c2, B:231:0x00ce, B:232:0x00d6, B:234:0x00e8, B:236:0x0105, B:237:0x0128, B:238:0x012a, B:240:0x0132, B:246:0x014c, B:247:0x0150, B:249:0x0156, B:251:0x0162, B:253:0x0173, B:255:0x0179, B:257:0x017f, B:259:0x0185, B:261:0x018b, B:263:0x0195, B:264:0x019b, B:266:0x01a2, B:267:0x01a6, B:269:0x01b1, B:270:0x01b5, B:278:0x01e5, B:342:0x035e, B:344:0x0362, B:345:0x0367, B:348:0x036d, B:349:0x036f, B:351:0x037b, B:346:0x0368, B:347:0x036a, B:283:0x0200, B:287:0x021f, B:289:0x0223, B:350:0x0371, B:293:0x0230, B:294:0x0238, B:295:0x025d, B:297:0x0283, B:299:0x028b, B:301:0x0297, B:303:0x02a6, B:305:0x02ac, B:307:0x02b2, B:309:0x02b8, B:311:0x02be, B:313:0x02c8, B:314:0x02cc, B:316:0x02d3, B:317:0x02d7, B:319:0x02e2, B:320:0x02e6, B:328:0x0317, B:332:0x0331, B:334:0x0335, B:352:0x039e, B:355:0x03b0, B:357:0x03b6, B:356:0x03b2, B:354:0x03ab, B:335:0x033b, B:339:0x0354, B:341:0x0358, B:353:0x03a2, B:358:0x03bb, B:360:0x03c3, B:362:0x03c9, B:364:0x03cf, B:365:0x03d3), top: B:385:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0132 A[Catch: Pcm -> 0x03d6, TryCatch #0 {Pcm -> 0x03d6, blocks: (B:219:0x0057, B:221:0x005f, B:223:0x0064, B:226:0x0080, B:227:0x00b9, B:229:0x00c2, B:231:0x00ce, B:232:0x00d6, B:234:0x00e8, B:236:0x0105, B:237:0x0128, B:238:0x012a, B:240:0x0132, B:246:0x014c, B:247:0x0150, B:249:0x0156, B:251:0x0162, B:253:0x0173, B:255:0x0179, B:257:0x017f, B:259:0x0185, B:261:0x018b, B:263:0x0195, B:264:0x019b, B:266:0x01a2, B:267:0x01a6, B:269:0x01b1, B:270:0x01b5, B:278:0x01e5, B:342:0x035e, B:344:0x0362, B:345:0x0367, B:348:0x036d, B:349:0x036f, B:351:0x037b, B:346:0x0368, B:347:0x036a, B:283:0x0200, B:287:0x021f, B:289:0x0223, B:350:0x0371, B:293:0x0230, B:294:0x0238, B:295:0x025d, B:297:0x0283, B:299:0x028b, B:301:0x0297, B:303:0x02a6, B:305:0x02ac, B:307:0x02b2, B:309:0x02b8, B:311:0x02be, B:313:0x02c8, B:314:0x02cc, B:316:0x02d3, B:317:0x02d7, B:319:0x02e2, B:320:0x02e6, B:328:0x0317, B:332:0x0331, B:334:0x0335, B:352:0x039e, B:355:0x03b0, B:357:0x03b6, B:356:0x03b2, B:354:0x03ab, B:335:0x033b, B:339:0x0354, B:341:0x0358, B:353:0x03a2, B:358:0x03bb, B:360:0x03c3, B:362:0x03c9, B:364:0x03cf, B:365:0x03d3), top: B:385:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0200 A[Catch: Pcm -> 0x03d6, TryCatch #0 {Pcm -> 0x03d6, blocks: (B:219:0x0057, B:221:0x005f, B:223:0x0064, B:226:0x0080, B:227:0x00b9, B:229:0x00c2, B:231:0x00ce, B:232:0x00d6, B:234:0x00e8, B:236:0x0105, B:237:0x0128, B:238:0x012a, B:240:0x0132, B:246:0x014c, B:247:0x0150, B:249:0x0156, B:251:0x0162, B:253:0x0173, B:255:0x0179, B:257:0x017f, B:259:0x0185, B:261:0x018b, B:263:0x0195, B:264:0x019b, B:266:0x01a2, B:267:0x01a6, B:269:0x01b1, B:270:0x01b5, B:278:0x01e5, B:342:0x035e, B:344:0x0362, B:345:0x0367, B:348:0x036d, B:349:0x036f, B:351:0x037b, B:346:0x0368, B:347:0x036a, B:283:0x0200, B:287:0x021f, B:289:0x0223, B:350:0x0371, B:293:0x0230, B:294:0x0238, B:295:0x025d, B:297:0x0283, B:299:0x028b, B:301:0x0297, B:303:0x02a6, B:305:0x02ac, B:307:0x02b2, B:309:0x02b8, B:311:0x02be, B:313:0x02c8, B:314:0x02cc, B:316:0x02d3, B:317:0x02d7, B:319:0x02e2, B:320:0x02e6, B:328:0x0317, B:332:0x0331, B:334:0x0335, B:352:0x039e, B:355:0x03b0, B:357:0x03b6, B:356:0x03b2, B:354:0x03ab, B:335:0x033b, B:339:0x0354, B:341:0x0358, B:353:0x03a2, B:358:0x03bb, B:360:0x03c3, B:362:0x03c9, B:364:0x03cf, B:365:0x03d3), top: B:385:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0238 A[Catch: Pcm -> 0x03d6, TryCatch #0 {Pcm -> 0x03d6, blocks: (B:219:0x0057, B:221:0x005f, B:223:0x0064, B:226:0x0080, B:227:0x00b9, B:229:0x00c2, B:231:0x00ce, B:232:0x00d6, B:234:0x00e8, B:236:0x0105, B:237:0x0128, B:238:0x012a, B:240:0x0132, B:246:0x014c, B:247:0x0150, B:249:0x0156, B:251:0x0162, B:253:0x0173, B:255:0x0179, B:257:0x017f, B:259:0x0185, B:261:0x018b, B:263:0x0195, B:264:0x019b, B:266:0x01a2, B:267:0x01a6, B:269:0x01b1, B:270:0x01b5, B:278:0x01e5, B:342:0x035e, B:344:0x0362, B:345:0x0367, B:348:0x036d, B:349:0x036f, B:351:0x037b, B:346:0x0368, B:347:0x036a, B:283:0x0200, B:287:0x021f, B:289:0x0223, B:350:0x0371, B:293:0x0230, B:294:0x0238, B:295:0x025d, B:297:0x0283, B:299:0x028b, B:301:0x0297, B:303:0x02a6, B:305:0x02ac, B:307:0x02b2, B:309:0x02b8, B:311:0x02be, B:313:0x02c8, B:314:0x02cc, B:316:0x02d3, B:317:0x02d7, B:319:0x02e2, B:320:0x02e6, B:328:0x0317, B:332:0x0331, B:334:0x0335, B:352:0x039e, B:355:0x03b0, B:357:0x03b6, B:356:0x03b2, B:354:0x03ab, B:335:0x033b, B:339:0x0354, B:341:0x0358, B:353:0x03a2, B:358:0x03bb, B:360:0x03c3, B:362:0x03c9, B:364:0x03cf, B:365:0x03d3), top: B:385:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x033b A[Catch: Pcm -> 0x03d6, TryCatch #0 {Pcm -> 0x03d6, blocks: (B:219:0x0057, B:221:0x005f, B:223:0x0064, B:226:0x0080, B:227:0x00b9, B:229:0x00c2, B:231:0x00ce, B:232:0x00d6, B:234:0x00e8, B:236:0x0105, B:237:0x0128, B:238:0x012a, B:240:0x0132, B:246:0x014c, B:247:0x0150, B:249:0x0156, B:251:0x0162, B:253:0x0173, B:255:0x0179, B:257:0x017f, B:259:0x0185, B:261:0x018b, B:263:0x0195, B:264:0x019b, B:266:0x01a2, B:267:0x01a6, B:269:0x01b1, B:270:0x01b5, B:278:0x01e5, B:342:0x035e, B:344:0x0362, B:345:0x0367, B:348:0x036d, B:349:0x036f, B:351:0x037b, B:346:0x0368, B:347:0x036a, B:283:0x0200, B:287:0x021f, B:289:0x0223, B:350:0x0371, B:293:0x0230, B:294:0x0238, B:295:0x025d, B:297:0x0283, B:299:0x028b, B:301:0x0297, B:303:0x02a6, B:305:0x02ac, B:307:0x02b2, B:309:0x02b8, B:311:0x02be, B:313:0x02c8, B:314:0x02cc, B:316:0x02d3, B:317:0x02d7, B:319:0x02e2, B:320:0x02e6, B:328:0x0317, B:332:0x0331, B:334:0x0335, B:352:0x039e, B:355:0x03b0, B:357:0x03b6, B:356:0x03b2, B:354:0x03ab, B:335:0x033b, B:339:0x0354, B:341:0x0358, B:353:0x03a2, B:358:0x03bb, B:360:0x03c3, B:362:0x03c9, B:364:0x03cf, B:365:0x03d3), top: B:385:0x0057 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C6NL c6nl, int i) throws C52138Pcm {
        long j;
        long j2;
        long j3;
        long jBCe;
        C52138Pcm c52138Pcm;
        long j4;
        QS4 qs4;
        long jBCe2;
        long jBCe3;
        long j5;
        this.A0K = c6nl;
        this.A01 = i;
        C54135Qpy c54135Qpy = this.A0J;
        c54135Qpy.A07 = false;
        c54135Qpy.A04 = c6nl;
        Iterator itA10 = AnonymousClass001.A10(c54135Qpy.A05);
        while (itA10.hasNext()) {
            if (AnonymousClass001.A07(AbstractC50864Ofz.A0x(itA10)) < c54135Qpy.A04.A0B) {
                itA10.remove();
            }
        }
        C54301Qzv[] c54301QzvArr = this.A0O;
        if (c54301QzvArr != null) {
            for (C54301Qzv c54301Qzv : c54301QzvArr) {
                RDO rdo = (RDO) ((InterfaceC56112RwC) c54301Qzv.A0F);
                try {
                    C7ZD c7zd = rdo.A0R;
                    if (!c7zd.A0N || rdo.A07 != 3) {
                        rdo.A06++;
                        rdo.A0b = c6nl;
                        rdo.A05 = i;
                        rdo.A0E = System.currentTimeMillis();
                        HashMap mapA06 = rdo.A06();
                        rdo.A07(mapA06);
                        rdo.A0Q.BfW("update_manifest", "DefaultDashChunkSource", mapA06);
                        long jA02 = rdo.A0b.A02(rdo.A05);
                        ArrayList arrayListA05 = rdo.A05();
                        long jA03 = -1;
                        int i2 = 0;
                        while (true) {
                            QS4[] qs4Arr = rdo.A0p;
                            int length = qs4Arr.length;
                            int i3 = i2;
                            if (i3 < length) {
                                int iAsu = rdo.A0L.Asu(i3);
                                if (c7zd.A0U) {
                                    iAsu = Math.min(iAsu, ECF.A06(arrayListA05));
                                }
                                AbstractC54000QlN abstractC54000QlN = (AbstractC54000QlN) arrayListA05.get(iAsu);
                                if (c7zd.A0S) {
                                    QS4 qs42 = qs4Arr[i2];
                                    boolean z = c7zd.A0I;
                                    int i4 = rdo.A00;
                                    int i5 = rdo.A07;
                                    j = jA03;
                                    AbstractC54000QlN abstractC54000QlN2 = qs42.A03;
                                    InterfaceC56096Rvl interfaceC56096RvlA03 = abstractC54000QlN2.A03();
                                    InterfaceC56096Rvl interfaceC56096RvlA032 = abstractC54000QlN.A03();
                                    PM9 pm9 = (PM9) abstractC54000QlN2;
                                    if (interfaceC56096RvlA03 == null) {
                                        qs4 = new QS4(qs42.A05, qs42.A06, interfaceC56096RvlA03, qs42.A07, abstractC54000QlN, qs42.A04, jA02, qs42.A01, qs42.A08);
                                    } else {
                                        if (interfaceC56096RvlA03.BXI()) {
                                            long jBCc = interfaceC56096RvlA03.BCc(jA02);
                                            if (jBCc != 0) {
                                                long jAow = interfaceC56096RvlA03.Aow();
                                                long j6 = (jBCc + jAow) - 1;
                                                long jAow2 = interfaceC56096RvlA032.Aow();
                                                long j7 = qs42.A01;
                                                if (z) {
                                                    AbstractC54000QlN abstractC54000QlN3 = qs42.A03;
                                                    if ((abstractC54000QlN3 instanceof PM9) && (abstractC54000QlN instanceof PM9) && abstractC54000QlN3.A0A() && abstractC54000QlN.A0A()) {
                                                        PMD pmd = ((PM9) abstractC54000QlN).A00;
                                                        long jA00 = pmd instanceof PMB ? pmd.A00(jAow2) : -1;
                                                        long jA002 = (pm9.A00 instanceof PMB ? r3.A00(j6) : -1) + i4;
                                                        PMD pmd2 = pm9.A00;
                                                        long jA003 = pmd2 instanceof PMB ? pmd2.A00(jAow) : -1;
                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                        AbstractC93734aB.A1T("old_last_segment_num", mapA0w, j6);
                                                        AbstractC93734aB.A1T("old_end_predictive_num", mapA0w, jA002);
                                                        AbstractC93734aB.A1T("old_start_predictive_num", mapA0w, jA003);
                                                        AbstractC93734aB.A1T("new_start_predictive_num", mapA0w, jA00);
                                                        AnonymousClass001.A1E("future_segment_count", mapA0w, i4);
                                                        mapA0w.put("track", i5 == 2 ? "video" : "audio");
                                                        qs42.A06.BfW("update_representation", "DefaultDashChunkSource", mapA0w);
                                                        if (jA002 != jA00) {
                                                            if (jA002 < jA00) {
                                                                if (!qs42.A08) {
                                                                    c52138Pcm = new C52138Pcm();
                                                                    break;
                                                                }
                                                            } else {
                                                                j5 = jA00 - jA003;
                                                                jBCe3 = j7 + j5;
                                                                qs4 = new QS4(qs42.A05, qs42.A06, interfaceC56096RvlA032, qs42.A07, abstractC54000QlN, qs42.A04, jA02, jBCe3, qs42.A08);
                                                            }
                                                        }
                                                        jBCe2 = j6 + 1;
                                                    } else {
                                                        long jBJk = interfaceC56096RvlA03.BJk(jAow);
                                                        long jBJk2 = interfaceC56096RvlA03.BJk(j6) + interfaceC56096RvlA03.Akt(j6, jA02);
                                                        long jBJk3 = interfaceC56096RvlA032.BJk(jAow2);
                                                        if (jBJk2 == jBJk3) {
                                                            jBCe2 = j6 + 1;
                                                        } else if (jBJk2 < jBJk3) {
                                                            if (!qs42.A08) {
                                                                c52138Pcm = new C52138Pcm();
                                                                break;
                                                            }
                                                            jBCe2 = j6 + 1;
                                                        } else if (jBJk3 < jBJk) {
                                                            jBCe3 = j7 - (interfaceC56096RvlA032.BCe(jBJk, jA02) - jAow);
                                                            qs4 = new QS4(qs42.A05, qs42.A06, interfaceC56096RvlA032, qs42.A07, abstractC54000QlN, qs42.A04, jA02, jBCe3, qs42.A08);
                                                        } else {
                                                            jBCe2 = interfaceC56096RvlA03.BCe(jBJk3, jA02);
                                                        }
                                                    }
                                                    j5 = jBCe2 - jAow2;
                                                    jBCe3 = j7 + j5;
                                                    qs4 = new QS4(qs42.A05, qs42.A06, interfaceC56096RvlA032, qs42.A07, abstractC54000QlN, qs42.A04, jA02, jBCe3, qs42.A08);
                                                }
                                            } else {
                                                qs4 = new QS4(qs42.A05, qs42.A06, interfaceC56096RvlA032, qs42.A07, abstractC54000QlN, qs42.A04, jA02, qs42.A01, qs42.A08);
                                            }
                                        }
                                        QS4 qs43 = qs4Arr[i2];
                                        if (rdo.A0b.A0Q) {
                                            jA03 = qs43.A03(AnonymousClass001.A07(RDO.A01(qs43, rdo).second));
                                            if (j != -1 && j >= jA03) {
                                                jA03 = j;
                                            }
                                        }
                                        i2++;
                                    }
                                    qs4Arr[i2] = qs4;
                                    QS4 qs432 = qs4Arr[i2];
                                    if (rdo.A0b.A0Q) {
                                    }
                                    i2++;
                                } else {
                                    j = jA03;
                                    QS4 qs44 = qs4Arr[i2];
                                    boolean z2 = c7zd.A0I;
                                    int i6 = rdo.A00;
                                    int i7 = rdo.A07;
                                    AbstractC54000QlN abstractC54000QlN4 = qs44.A03;
                                    InterfaceC56096Rvl interfaceC56096RvlA033 = abstractC54000QlN4.A03();
                                    InterfaceC56096Rvl interfaceC56096RvlA034 = abstractC54000QlN.A03();
                                    PM9 pm92 = (PM9) abstractC54000QlN4;
                                    qs44.A00 = jA02;
                                    qs44.A03 = abstractC54000QlN;
                                    if (interfaceC56096RvlA033 != null) {
                                        qs44.A02 = interfaceC56096RvlA034;
                                        if (interfaceC56096RvlA033.BXI()) {
                                            long jBCc2 = interfaceC56096RvlA033.BCc(jA02);
                                            if (jBCc2 != 0) {
                                                long jAow3 = interfaceC56096RvlA033.Aow();
                                                long jA0M = AbstractC50864Ofz.A0M(jAow3, jBCc2);
                                                long jAow4 = interfaceC56096RvlA034.Aow();
                                                if (z2) {
                                                    AbstractC54000QlN abstractC54000QlN5 = qs44.A03;
                                                    if ((abstractC54000QlN5 instanceof PM9) && (abstractC54000QlN instanceof PM9) && abstractC54000QlN5.A0A() && abstractC54000QlN.A0A()) {
                                                        PMD pmd3 = ((PM9) abstractC54000QlN).A00;
                                                        long jA004 = pmd3 instanceof PMB ? pmd3.A00(jAow4) : -1;
                                                        long jA005 = (pm92.A00 instanceof PMB ? r1.A00(jA0M) : -1) + i6;
                                                        PMD pmd4 = pm92.A00;
                                                        long jA006 = pmd4 instanceof PMB ? pmd4.A00(jAow3) : -1;
                                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                                        AbstractC93734aB.A1T("old_last_segment_num", mapA0w2, jA0M);
                                                        AbstractC93734aB.A1T("old_end_predictive_num", mapA0w2, jA005);
                                                        AbstractC93734aB.A1T("old_start_predictive_num", mapA0w2, jA006);
                                                        AbstractC93734aB.A1T("new_start_predictive_num", mapA0w2, jA004);
                                                        AnonymousClass001.A1E("future_segment_count", mapA0w2, i6);
                                                        mapA0w2.put("track", i7 == 2 ? "video" : "audio");
                                                        qs44.A06.BfW("update_representation", "DefaultDashChunkSource", mapA0w2);
                                                        if (jA005 != jA004) {
                                                            j2 = 1;
                                                            if (jA005 < jA004) {
                                                                if (!qs44.A08) {
                                                                    c52138Pcm = new C52138Pcm();
                                                                    break;
                                                                }
                                                                j3 = qs44.A01;
                                                                jBCe = jA0M + j2;
                                                            } else {
                                                                j3 = qs44.A01;
                                                                j4 = jA004 - jA006;
                                                                qs44.A01 = j3 + j4;
                                                            }
                                                        }
                                                        j3 = qs44.A01;
                                                        jBCe = jA0M + 1;
                                                    } else {
                                                        long jBJk4 = interfaceC56096RvlA034.BJk(jAow4);
                                                        long jBJk5 = interfaceC56096RvlA033.BJk(jA0M) + interfaceC56096RvlA033.Akt(jA0M, qs44.A00);
                                                        if (jBJk5 != jBJk4) {
                                                            j2 = 1;
                                                            if (jBJk5 < jBJk4) {
                                                                if (!qs44.A08) {
                                                                    c52138Pcm = new C52138Pcm();
                                                                    break;
                                                                }
                                                                j3 = qs44.A01;
                                                                jBCe = jA0M + j2;
                                                            } else {
                                                                j3 = qs44.A01;
                                                                jBCe = interfaceC56096RvlA033.BCe(jBJk4, qs44.A00);
                                                            }
                                                        } else {
                                                            j3 = qs44.A01;
                                                            jBCe = jA0M + 1;
                                                        }
                                                    }
                                                    j4 = jBCe - jAow4;
                                                    qs44.A01 = j3 + j4;
                                                }
                                            }
                                        }
                                    }
                                    QS4 qs4322 = qs4Arr[i2];
                                    if (rdo.A0b.A0Q) {
                                    }
                                    i2++;
                                }
                            } else {
                                rdo.A00 = 0;
                                if (rdo.A0i && (jA03 != rdo.A0B || !rdo.A0b.A0Q)) {
                                    rdo.A0i = false;
                                }
                                rdo.A0B = jA03;
                            }
                        }
                    } else if (C6NL.A01(rdo.A0b, rdo.A05).size() > C6NL.A01(c6nl, i).size()) {
                    }
                } catch (C52138Pcm e) {
                    rdo.A0c = e;
                }
            }
            this.A08.ByI(this);
        }
        this.A0M = C6NL.A00(c6nl, i).A04;
        for (C54293Qzn c54293Qzn : this.A0Q) {
            Iterator it = this.A0M.iterator();
            while (true) {
                if (it.hasNext()) {
                    C52611PqI c52611PqI = (C52611PqI) it.next();
                    String strA0k = AbstractC10760Rg.A0k(c52611PqI.A00, "/", c52611PqI.A01);
                    C52611PqI c52611PqI2 = c54293Qzn.A03;
                    if (strA0k.equals(AbstractC10760Rg.A0k(c52611PqI2.A00, "/", c52611PqI2.A01))) {
                        c54293Qzn.A01(c52611PqI, c6nl.A0Q && i == c6nl.A0P.size() - 1);
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) throws Exception {
        C52539Pp8 c52539Pp8 = this.A0G;
        if (c52539Pp8 == null || !c52539Pp8.A02) {
            return this.A0A.AIC(c6oa);
        }
        try {
            return this.A0A.AIC(c6oa);
        } catch (Exception e) {
            C51454Otb c51454Otb = c52539Pp8.A01;
            if (c51454Otb == null || !c52539Pp8.A02 || !(e instanceof RejectedExecutionException)) {
                throw e;
            }
            InterfaceC55608RlV interfaceC55608RlV = c52539Pp8.A00;
            C6LV c6lvAyV = ((AbstractC51022Oig) c51454Otb).A00.AyV();
            Pk4 pk4 = new Pk4(null, e);
            pk4.mediaItem = c6lvAyV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC55608RlV.CLe(pk4, c51454Otb);
            return false;
        }
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        AbstractC51458Otf abstractC51458Otf;
        for (C54301Qzv c54301Qzv : this.A0O) {
            if (!c54301Qzv.A04()) {
                C133216Nw c133216Nw = c54301Qzv.A08;
                int i = c133216Nw.A00;
                c133216Nw.A0E(j, z, true);
                int i2 = c133216Nw.A00;
                if (i2 > i) {
                    long jA06 = c133216Nw.A06();
                    int i3 = 0;
                    while (true) {
                        C133216Nw[] c133216NwArr = c54301Qzv.A0U;
                        if (i3 >= c133216NwArr.length) {
                            break;
                        }
                        c133216NwArr[i3].A0E(jA06, z, c54301Qzv.A0V[i3]);
                        i3++;
                    }
                }
                int iA00 = C54301Qzv.A00(c54301Qzv, i2, 0);
                boolean z2 = c54301Qzv.A0I.A0s;
                if (z2) {
                    iA00 = Math.min(iA00, c54301Qzv.A00);
                }
                if (iA00 > 0) {
                    ArrayList arrayList = c54301Qzv.A0K;
                    int i4 = iA00 - 1;
                    if (((R0D) arrayList.get(i4)).A03 > j || j > ((R0D) arrayList.get(i4)).A02) {
                        arrayList.get(i4);
                        abstractC51458Otf = null;
                    } else {
                        abstractC51458Otf = (AbstractC51458Otf) arrayList.get(i4);
                    }
                    c54301Qzv.A0A = abstractC51458Otf;
                    if (iA00 > arrayList.size()) {
                        throw AbstractC50863Ofy.A0f();
                    }
                    arrayList.subList(0, iA00).clear();
                    if (z2) {
                        c54301Qzv.A00 -= iA00;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        for (C54301Qzv c54301Qzv : this.A0O) {
            if (c54301Qzv.A01 == 2) {
                return c54301Qzv.A0F.AY9(c116795eF, j);
            }
        }
        return j;
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        return this.A0A.Acc(j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        return this.A0A.Acf();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        return this.A0A.B20();
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A0A.BYo();
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() {
        this.A0E.Bji();
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        InterfaceC56111RwB interfaceC56111RwB = this.A08;
        if (interfaceC56111RwB != null) {
            interfaceC56111RwB.ByI(this);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A08 = interfaceC56111RwB;
        interfaceC56111RwB.CM0(this);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        return -9223372036854775807L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        this.A0A.Cln(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0055, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00d1  */
    @Override // p000X.InterfaceC165217nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cuf(long j) {
        ArrayList arrayList;
        AbstractC51458Otf abstractC51458Otf;
        C133166Nr c133166Nr;
        for (C54301Qzv c54301Qzv : this.A0O) {
            c54301Qzv.A04 = -1L;
            c54301Qzv.A02 = j;
            if (c54301Qzv.A04()) {
                c54301Qzv.A03 = j;
            } else {
                int i = 0;
                while (true) {
                    arrayList = c54301Qzv.A0K;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    abstractC51458Otf = (AbstractC51458Otf) arrayList.get(i);
                    long j2 = ((R0D) abstractC51458Otf).A03;
                    if (j2 == j && abstractC51458Otf.A01 == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    i++;
                }
                C133216Nw c133216Nw = c54301Qzv.A08;
                if (abstractC51458Otf != null) {
                    int[] iArr = abstractC51458Otf.A03;
                    AbstractC116205dI.A02(iArr);
                    int i2 = iArr[0];
                    synchronized (c133216Nw) {
                        c133216Nw.A03 = 0;
                        C133356Ol c133356Ol = c133216Nw.A0S;
                        c133356Ol.A02 = c133356Ol.A01;
                        int i3 = c133216Nw.A00;
                        if (i2 >= i3) {
                            if (i2 <= c133216Nw.A02 + i3) {
                                c133216Nw.A08 = Long.MIN_VALUE;
                                c133216Nw.A03 = i2 - i3;
                                if (c54301Qzv.A0Q) {
                                    if (c54301Qzv.A0I.A0s) {
                                        c54301Qzv.A00 = C54301Qzv.A00(c54301Qzv, c133216Nw.A00 + c133216Nw.A03, 0);
                                    }
                                    for (C133216Nw c133216Nw2 : c54301Qzv.A0U) {
                                        c133216Nw2.A0F(j, true);
                                    }
                                }
                            }
                        }
                    }
                    c54301Qzv.A03 = j;
                    c54301Qzv.A0P = false;
                    arrayList.clear();
                    if (c54301Qzv.A0I.A0s) {
                        c54301Qzv.A00 = 0;
                    }
                    c133166Nr = c54301Qzv.A0H;
                    if (c133166Nr.A00 == null) {
                        c133216Nw.A0B();
                        for (C133216Nw c133216Nw3 : c54301Qzv.A0U) {
                            c133216Nw3.A0B();
                        }
                        c133166Nr.A00();
                    } else {
                        c133166Nr.A01 = null;
                        C133216Nw.A03(c54301Qzv.A08, false);
                        for (C133216Nw c133216Nw4 : c54301Qzv.A0U) {
                            C133216Nw.A03(c133216Nw4, false);
                        }
                    }
                } else if (c133216Nw.A0F(j, AbstractC93754aD.A1S((j > c54301Qzv.B20() ? 1 : (j == c54301Qzv.B20() ? 0 : -1))))) {
                    if (c54301Qzv.A0Q) {
                        c54301Qzv.A03 = j;
                        c54301Qzv.A0P = false;
                        arrayList.clear();
                        if (c54301Qzv.A0I.A0s) {
                        }
                        c133166Nr = c54301Qzv.A0H;
                        if (c133166Nr.A00 == null) {
                        }
                    }
                }
            }
            c54301Qzv.A0Q = false;
        }
        for (C54293Qzn c54293Qzn : this.A0Q) {
            c54293Qzn.A00(j);
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x00b0 A[SYNTHETIC] */
    @Override // p000X.InterfaceC165217nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        InterfaceC133076Ni c54294Qzo;
        C54293Qzn c54293Qzn;
        C6M3 c6m3;
        int i;
        boolean z;
        C6M3 c6m32;
        int i2;
        InterfaceC55596RlJ interfaceC55596RlJ;
        PLy pLy;
        int i3;
        R4C r4c;
        int i4;
        int iIndexOf;
        int length = interfaceC132646LrArr.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            InterfaceC132646Lr interfaceC132646Lr = interfaceC132646LrArr[i5];
            if (interfaceC132646Lr != null) {
                iIndexOf = this.A0B.A02.indexOf(interfaceC132646Lr.BKd());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
            }
            iArr[i5] = iIndexOf;
        }
        for (int i6 = 0; i6 < length; i6++) {
            if (interfaceC132646LrArr[i6] == null || !zArr[i6]) {
                InterfaceC133076Ni interfaceC133076Ni = interfaceC133076NiArr[i6];
                if (interfaceC133076Ni instanceof C54301Qzv) {
                    C54301Qzv c54301Qzv = (C54301Qzv) interfaceC133076Ni;
                    c54301Qzv.A0J = this;
                    c54301Qzv.A08.A09();
                    for (C133216Nw c133216Nw : c54301Qzv.A0U) {
                        c133216Nw.A09();
                    }
                    c54301Qzv.A0H.A02(c54301Qzv);
                } else if (interfaceC133076Ni instanceof C54297Qzr) {
                    C54297Qzr c54297Qzr = (C54297Qzr) interfaceC133076Ni;
                    boolean[] zArr3 = c54297Qzr.A04.A0V;
                    int i7 = c54297Qzr.A01;
                    AbstractC116205dI.A06(zArr3[i7]);
                    zArr3[i7] = false;
                }
                interfaceC133076NiArr[i6] = null;
            }
        }
        for (int i8 = 0; i8 < length; i8++) {
            InterfaceC133076Ni interfaceC133076Ni2 = interfaceC133076NiArr[i8];
            if ((interfaceC133076Ni2 instanceof C54294Qzo) || (interfaceC133076Ni2 instanceof C54297Qzr)) {
                int i9 = iArr[i8];
                if (i9 != -1) {
                    C53493QKa[] c53493QKaArr = this.A0P;
                    int i10 = c53493QKaArr[i9].A03;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            break;
                        }
                        int i12 = iArr[i11];
                        if (i12 != i10 || c53493QKaArr[i12].A04 != 0) {
                            i11++;
                        } else if (i11 != -1) {
                            InterfaceC133076Ni interfaceC133076Ni3 = interfaceC133076NiArr[i8];
                            if (!(interfaceC133076Ni3 instanceof C54297Qzr) || ((C54297Qzr) interfaceC133076Ni3).A02 != interfaceC133076NiArr[i11]) {
                            }
                        }
                    }
                    if (interfaceC133076NiArr[i8] instanceof C54294Qzo) {
                        InterfaceC133076Ni interfaceC133076Ni4 = interfaceC133076NiArr[i8];
                        if (interfaceC133076Ni4 instanceof C54297Qzr) {
                            C54297Qzr c54297Qzr2 = (C54297Qzr) interfaceC133076Ni4;
                            boolean[] zArr4 = c54297Qzr2.A04.A0V;
                            int i13 = c54297Qzr2.A01;
                            AbstractC116205dI.A06(zArr4[i13]);
                            zArr4[i13] = false;
                        }
                        interfaceC133076NiArr[i8] = null;
                    }
                } else if (interfaceC133076NiArr[i8] instanceof C54294Qzo) {
                }
            }
        }
        for (int i14 = 0; i14 < length; i14++) {
            InterfaceC132646Lr interfaceC132646Lr2 = interfaceC132646LrArr[i14];
            if (interfaceC132646Lr2 != null) {
                InterfaceC133076Ni interfaceC133076Ni5 = interfaceC133076NiArr[i14];
                if (interfaceC133076Ni5 == null) {
                    zArr2[i14] = true;
                    C53493QKa c53493QKa = this.A0P[iArr[i14]];
                    if (c53493QKa.A04 == 0) {
                        int i15 = c53493QKa.A01;
                        boolean zA1U = AbstractC93754aD.A1U(i15, -1);
                        C6OO c6oo = null;
                        if (zA1U) {
                            c6m3 = (C6M3) this.A0B.A02.get(i15);
                            i = 1;
                        } else {
                            c6m3 = null;
                            i = 0;
                        }
                        int i16 = c53493QKa.A00;
                        if (i16 != -1) {
                            z = true;
                            c6m32 = (C6M3) this.A0B.A02.get(i16);
                            i += c6m32.A01;
                        } else {
                            z = false;
                            c6m32 = null;
                        }
                        C132756Mc[] c132756McArr = new C132756Mc[i];
                        int[] iArr2 = new int[i];
                        if (zA1U) {
                            c132756McArr[0] = c6m3.A04[0];
                            iArr2[0] = 5;
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (z) {
                            for (int i17 = 0; i17 < c6m32.A01; i17++) {
                                C132756Mc c132756Mc = c6m32.A04[i17];
                                c132756McArr[i2] = c132756Mc;
                                iArr2[i2] = 3;
                                arrayListA0t.add(c132756Mc);
                                i2++;
                            }
                        }
                        if (this.A0K.A0Q && (zA1U || this.A0F.A0W)) {
                            C54135Qpy c54135Qpy = this.A0J;
                            c6oo = new C6OO(c54135Qpy.A01, c54135Qpy);
                        }
                        InterfaceC55559RkS interfaceC55559RkS = this.A0I;
                        InterfaceC55611RlY interfaceC55611RlY = this.A0E;
                        C6NL c6nl = this.A0K;
                        C53892Qi8 c53892Qi8 = this.A0H;
                        int i18 = this.A01;
                        int[] iArr3 = c53493QKa.A06;
                        int i19 = c53493QKa.A05;
                        long j2 = this.A02;
                        C6M5 c6m5 = this.A04;
                        C7ZD c7zd = this.A0F;
                        C54135Qpy c54135Qpy2 = this.A0J;
                        C6N1 c6n1 = this.A09;
                        RDN rdn = (RDN) interfaceC55559RkS;
                        if (i19 == 1) {
                            interfaceC55596RlJ = rdn.A00;
                        } else if (i19 == 2) {
                            interfaceC55596RlJ = rdn.A03;
                        } else if (i19 == 3) {
                            interfaceC55596RlJ = rdn.A02;
                        } else {
                            if (i19 == 4) {
                                interfaceC55596RlJ = rdn.A01;
                            }
                            interfaceC55596RlJ = rdn.A0F;
                            InterfaceC56106Rw6 interfaceC56106Rw6AJw = interfaceC55596RlJ.AJw();
                            InterfaceC55606RlT interfaceC55606RlT = rdn.A0G;
                            int i20 = rdn.A0E;
                            boolean z2 = rdn.A0D;
                            boolean z3 = rdn.A0C;
                            C132106Jo c132106Jo = rdn.A0A;
                            C115755cT c115755cT = rdn.A0B;
                            C132136Jr c132136Jr = rdn.A09;
                            C115825ca c115825ca = rdn.A08;
                            InterfaceC55707Rn8 interfaceC55707Rn8 = rdn.A0I;
                            C52982Pwk c52982Pwk = rdn.A0H;
                            C52538Pp7 c52538Pp7 = rdn.A0J;
                            C52748Psj c52748Psj = rdn.A07;
                            InterfaceC55897Rrz interfaceC55897Rrz = rdn.A04;
                            pLy = new PLy();
                            pLy.A0f = AnonymousClass001.A0w();
                            pLy.A0B = -9223372036854775807L;
                            pLy.A09 = -9223372036854775807L;
                            pLy.A0G = 0L;
                            int i21 = 0;
                            pLy.A06 = 0;
                            pLy.A0E = -9223372036854775807L;
                            pLy.A00 = 0;
                            pLy.A0F = 0L;
                            pLy.A0e = AnonymousClass001.A0w();
                            pLy.A01 = -1;
                            pLy.A02 = 0;
                            pLy.A0l = false;
                            pLy.A0D = 0L;
                            pLy.A0C = 0L;
                            pLy.A0k = false;
                            pLy.A0A = 0L;
                            pLy.A0M = interfaceC55611RlY;
                            pLy.A0b = c6nl;
                            pLy.A0W = c53892Qi8;
                            pLy.A0o = iArr3;
                            pLy.A0L = interfaceC132646Lr2;
                            pLy.A07 = i19;
                            pLy.A0H = interfaceC56106Rw6AJw;
                            pLy.A05 = i18;
                            pLy.A08 = j2;
                            pLy.A04 = 1;
                            pLy.A03 = i20;
                            pLy.A0Z = c6oo;
                            pLy.A0n = z2;
                            pLy.A0g = z3;
                            pLy.A0R = c7zd;
                            pLy.A0T = c132106Jo;
                            pLy.A0a = c54135Qpy2;
                            pLy.A0V = c115755cT;
                            pLy.A0S = c132136Jr;
                            pLy.A0P = c115825ca;
                            C52691Prj c52691Prj = new C52691Prj();
                            c52691Prj.A02 = c7zd.A0P;
                            c52691Prj.A03 = c7zd.A0R;
                            c52691Prj.A07 = c7zd.A0h;
                            c52691Prj.A04 = c7zd.A0T;
                            c52691Prj.A05 = c7zd.A0Z;
                            c52691Prj.A01 = c7zd.A0G;
                            C115365bj c115365bj = c7zd.A0F;
                            c52691Prj.A06 = c115365bj.enableSsBweForLive;
                            c52691Prj.A00 = c115365bj;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            pLy.A0Y = c52691Prj;
                            pLy.A0Q = interfaceC55707Rn8;
                            pLy.A0J = c6n1;
                            pLy.A0N = c52982Pwk;
                            pLy.A0U = c52538Pp7;
                            pLy.A0O = c52748Psj;
                            pLy.A0I = interfaceC55897Rrz;
                            long jA02 = c6nl.A02(i18);
                            long j3 = C6NL.A00(c6nl, i18).A00;
                            ArrayList arrayListA05 = pLy.A05();
                            pLy.A0p = new QS4[interfaceC132646Lr2.length()];
                            for (i3 = 0; i3 < pLy.A0p.length; i3++) {
                                AbstractC54000QlN abstractC54000QlN = (AbstractC54000QlN) arrayListA05.get(interfaceC132646Lr2.Asu(i3));
                                List list = abstractC54000QlN.A05;
                                C52825Pu4 c52825Pu4A02 = c53892Qi8.A02(list);
                                QS4[] qs4Arr = pLy.A0p;
                                if (c52825Pu4A02 == null) {
                                    c52825Pu4A02 = (C52825Pu4) list.get(0);
                                }
                                C132756Mc c132756Mc2 = abstractC54000QlN.A03;
                                qs4Arr[i3] = new QS4(interfaceC55606RlT.ALU(c132756Mc2, c6m5, c6oo, arrayListA0t, i19, zA1U), pLy.A0Q, abstractC54000QlN.A03(), c52825Pu4A02, abstractC54000QlN, j3, jA02, 0L, z3);
                                pLy.A0f.put(c132756Mc2.A0Y, pLy.A0p[i3]);
                            }
                            C115365bj c115365bj2 = c7zd.A0F;
                            C52482Po7 c52482Po7 = new C52482Po7();
                            c52482Po7.A01 = c115365bj2;
                            c52482Po7.A00 = i19;
                            pLy.A0X = c52482Po7;
                            pLy.A0j = AbstractC116625dy.A02(EnumC116615dx.A0o);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (i19 != 2) {
                                r4c = rdn.A06;
                            } else {
                                if (i19 == 1) {
                                    r4c = rdn.A05;
                                }
                                i4 = c7zd.A00;
                                if (i4 <= 19) {
                                    boolean z4 = i4 >= -19;
                                    ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(z4 ? new RYL(i4) : new ThreadFactoryC51037Oiw("Loader:DashMediaSource", 2));
                                    C24750yX.A0C(executorServiceNewSingleThreadExecutor);
                                    C133156Nq c133156Nq = new C133156Nq(new C50939OhL(2), executorServiceNewSingleThreadExecutor);
                                    InterfaceC163387kN interfaceC163387kN = this.A0C;
                                    C6N3 c6n3 = this.A06;
                                    C6N2 c6n2 = this.A05;
                                    InterfaceC55610RlX interfaceC55610RlX = this.A0D;
                                    C54301Qzv c54301Qzv2 = new C54301Qzv();
                                    c54301Qzv2.A0O = false;
                                    c54301Qzv2.A04 = -1L;
                                    c54301Qzv2.A0Q = false;
                                    c54301Qzv2.A01 = i19;
                                    c54301Qzv2.A0S = iArr2;
                                    c54301Qzv2.A0T = c132756McArr;
                                    c54301Qzv2.A0F = pLy;
                                    c54301Qzv2.A09 = this;
                                    c54301Qzv2.A07 = c6n1;
                                    c54301Qzv2.A0G = interfaceC55610RlX;
                                    c54301Qzv2.A0I = c7zd;
                                    c54301Qzv2.A0A = null;
                                    c54301Qzv2.A0H = new C133166Nr(c133156Nq);
                                    c54301Qzv2.A0E = new QH4();
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    c54301Qzv2.A0K = arrayListA0t2;
                                    c54301Qzv2.A0L = Collections.unmodifiableList(arrayListA0t2);
                                    C133216Nw[] c133216NwArr = new C133216Nw[i];
                                    c54301Qzv2.A0U = c133216NwArr;
                                    c54301Qzv2.A0V = new boolean[i];
                                    int i22 = i + 1;
                                    int[] iArr4 = new int[i22];
                                    C133216Nw[] c133216NwArr2 = new C133216Nw[i22];
                                    if (c6n3 == null) {
                                        AbstractC116205dI.A01(c6n3);
                                    } else if (c6n2 != null) {
                                        C133216Nw c133216Nw2 = new C133216Nw(c6n2, c6n3, interfaceC163387kN);
                                        c54301Qzv2.A08 = c133216Nw2;
                                        iArr4[0] = i19;
                                        c133216NwArr2[0] = c133216Nw2;
                                        while (i21 < i) {
                                            C133216Nw c133216Nw3 = new C133216Nw(null, null, interfaceC163387kN);
                                            c133216NwArr[i21] = c133216Nw3;
                                            int i23 = i21 + 1;
                                            c133216NwArr2[i23] = c133216Nw3;
                                            iArr4[i23] = c54301Qzv2.A0S[i21];
                                            i21 = i23;
                                        }
                                        C54302Qzw c54302Qzw = new C54302Qzw();
                                        c54302Qzw.A00 = iArr4;
                                        c54302Qzw.A01 = c133216NwArr2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c54301Qzv2.A0B = c54302Qzw;
                                        c54301Qzv2.A03 = j;
                                        c54301Qzv2.A02 = j;
                                        if (c7zd.A0Y) {
                                            C133216Nw[] c133216NwArr3 = new C133216Nw[i22];
                                            c133216NwArr3[0] = new C133216Nw(c6n2, c6n3, interfaceC163387kN);
                                            C54302Qzw c54302Qzw2 = new C54302Qzw();
                                            c54302Qzw2.A00 = iArr4;
                                            c54302Qzw2.A01 = c133216NwArr3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c54301Qzv2.A0C = c54302Qzw2;
                                        }
                                        c54301Qzv2.A0M = AbstractC116625dy.A02(EnumC116615dx.A0S);
                                        c54301Qzv2.A0N = AbstractC116625dy.A02(EnumC116615dx.A0T);
                                        c54301Qzv2.A0R = AbstractC116625dy.A02(EnumC116615dx.A1E);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        synchronized (this) {
                                            this.A0L.put(c54301Qzv2, c6oo);
                                        }
                                        c54293Qzn = c54301Qzv2;
                                    } else {
                                        AbstractC116205dI.A01(c6n2);
                                    }
                                    throw C0RU.createAndThrow();
                                }
                            }
                            if (r4c != null) {
                                r4c.A02 = pLy;
                            }
                            i4 = c7zd.A00;
                            if (i4 <= 19) {
                            }
                        }
                        if (interfaceC55596RlJ == null) {
                            interfaceC55596RlJ = rdn.A0F;
                        }
                        InterfaceC56106Rw6 interfaceC56106Rw6AJw2 = interfaceC55596RlJ.AJw();
                        InterfaceC55606RlT interfaceC55606RlT2 = rdn.A0G;
                        int i202 = rdn.A0E;
                        boolean z22 = rdn.A0D;
                        boolean z32 = rdn.A0C;
                        C132106Jo c132106Jo2 = rdn.A0A;
                        C115755cT c115755cT2 = rdn.A0B;
                        C132136Jr c132136Jr2 = rdn.A09;
                        C115825ca c115825ca2 = rdn.A08;
                        InterfaceC55707Rn8 interfaceC55707Rn82 = rdn.A0I;
                        C52982Pwk c52982Pwk2 = rdn.A0H;
                        C52538Pp7 c52538Pp72 = rdn.A0J;
                        C52748Psj c52748Psj2 = rdn.A07;
                        InterfaceC55897Rrz interfaceC55897Rrz2 = rdn.A04;
                        pLy = new PLy();
                        pLy.A0f = AnonymousClass001.A0w();
                        pLy.A0B = -9223372036854775807L;
                        pLy.A09 = -9223372036854775807L;
                        pLy.A0G = 0L;
                        int i212 = 0;
                        pLy.A06 = 0;
                        pLy.A0E = -9223372036854775807L;
                        pLy.A00 = 0;
                        pLy.A0F = 0L;
                        pLy.A0e = AnonymousClass001.A0w();
                        pLy.A01 = -1;
                        pLy.A02 = 0;
                        pLy.A0l = false;
                        pLy.A0D = 0L;
                        pLy.A0C = 0L;
                        pLy.A0k = false;
                        pLy.A0A = 0L;
                        pLy.A0M = interfaceC55611RlY;
                        pLy.A0b = c6nl;
                        pLy.A0W = c53892Qi8;
                        pLy.A0o = iArr3;
                        pLy.A0L = interfaceC132646Lr2;
                        pLy.A07 = i19;
                        pLy.A0H = interfaceC56106Rw6AJw2;
                        pLy.A05 = i18;
                        pLy.A08 = j2;
                        pLy.A04 = 1;
                        pLy.A03 = i202;
                        pLy.A0Z = c6oo;
                        pLy.A0n = z22;
                        pLy.A0g = z32;
                        pLy.A0R = c7zd;
                        pLy.A0T = c132106Jo2;
                        pLy.A0a = c54135Qpy2;
                        pLy.A0V = c115755cT2;
                        pLy.A0S = c132136Jr2;
                        pLy.A0P = c115825ca2;
                        C52691Prj c52691Prj2 = new C52691Prj();
                        c52691Prj2.A02 = c7zd.A0P;
                        c52691Prj2.A03 = c7zd.A0R;
                        c52691Prj2.A07 = c7zd.A0h;
                        c52691Prj2.A04 = c7zd.A0T;
                        c52691Prj2.A05 = c7zd.A0Z;
                        c52691Prj2.A01 = c7zd.A0G;
                        C115365bj c115365bj3 = c7zd.A0F;
                        c52691Prj2.A06 = c115365bj3.enableSsBweForLive;
                        c52691Prj2.A00 = c115365bj3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        pLy.A0Y = c52691Prj2;
                        pLy.A0Q = interfaceC55707Rn82;
                        pLy.A0J = c6n1;
                        pLy.A0N = c52982Pwk2;
                        pLy.A0U = c52538Pp72;
                        pLy.A0O = c52748Psj2;
                        pLy.A0I = interfaceC55897Rrz2;
                        long jA022 = c6nl.A02(i18);
                        long j32 = C6NL.A00(c6nl, i18).A00;
                        ArrayList arrayListA052 = pLy.A05();
                        pLy.A0p = new QS4[interfaceC132646Lr2.length()];
                        while (i3 < pLy.A0p.length) {
                        }
                        C115365bj c115365bj22 = c7zd.A0F;
                        C52482Po7 c52482Po72 = new C52482Po7();
                        c52482Po72.A01 = c115365bj22;
                        c52482Po72.A00 = i19;
                        pLy.A0X = c52482Po72;
                        pLy.A0j = AbstractC116625dy.A02(EnumC116615dx.A0o);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (i19 != 2) {
                        }
                        if (r4c != null) {
                        }
                        i4 = c7zd.A00;
                        if (i4 <= 19) {
                        }
                    } else if (c53493QKa.A04 == 2) {
                        C52611PqI c52611PqI = (C52611PqI) this.A0M.get(c53493QKa.A02);
                        C132756Mc c132756Mc3 = interfaceC132646Lr2.BKd().A04[0];
                        boolean z5 = this.A0K.A0Q;
                        C54293Qzn c54293Qzn2 = new C54293Qzn();
                        c54293Qzn2.A01 = c132756Mc3;
                        c54293Qzn2.A03 = c52611PqI;
                        c54293Qzn2.A02 = new C6OP();
                        c54293Qzn2.A00 = -9223372036854775807L;
                        c54293Qzn2.A04 = c52611PqI.A02;
                        c54293Qzn2.A01(c52611PqI, z5);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c54293Qzn = c54293Qzn2;
                    }
                    interfaceC133076NiArr[i14] = c54293Qzn;
                } else if (interfaceC133076Ni5 instanceof C54301Qzv) {
                    ((RDO) ((InterfaceC56112RwC) ((C54301Qzv) interfaceC133076Ni5).A0F)).A0L = interfaceC132646Lr2;
                }
            }
        }
        for (int i24 = 0; i24 < length; i24++) {
            if (interfaceC133076NiArr[i24] == null && interfaceC132646LrArr[i24] != null) {
                int i25 = iArr[i24];
                C53493QKa[] c53493QKaArr2 = this.A0P;
                C53493QKa c53493QKa2 = c53493QKaArr2[i25];
                if (c53493QKa2.A04 != 1) {
                    continue;
                } else {
                    int i26 = iArr[i24];
                    if (i26 != -1) {
                        int i27 = c53493QKaArr2[i26].A03;
                        int i28 = 0;
                        while (true) {
                            if (i28 >= length) {
                                break;
                            }
                            int i29 = iArr[i28];
                            if (i29 != i27 || c53493QKaArr2[i29].A04 != 0) {
                                i28++;
                            } else if (i28 != -1) {
                                C54301Qzv c54301Qzv3 = (C54301Qzv) interfaceC133076NiArr[i28];
                                int i30 = c53493QKa2.A05;
                                int i31 = 0;
                                while (true) {
                                    C133216Nw[] c133216NwArr4 = c54301Qzv3.A0U;
                                    if (i31 >= c133216NwArr4.length) {
                                        throw AbstractC50863Ofy.A0g();
                                    }
                                    if (c54301Qzv3.A0S[i31] == i30) {
                                        boolean[] zArr5 = c54301Qzv3.A0V;
                                        AbstractC116205dI.A06(!zArr5[i31]);
                                        zArr5[i31] = true;
                                        c133216NwArr4[i31].A0F(j, true);
                                        c54294Qzo = new C54297Qzr(c133216NwArr4[i31], c54301Qzv3, c54301Qzv3, i31);
                                        break;
                                    }
                                    i31++;
                                }
                            }
                        }
                        c54294Qzo = new C54294Qzo();
                        interfaceC133076NiArr[i24] = c54294Qzo;
                    } else {
                        c54294Qzo = new C54294Qzo();
                        interfaceC133076NiArr[i24] = c54294Qzo;
                    }
                }
            }
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (InterfaceC133076Ni interfaceC133076Ni6 : interfaceC133076NiArr) {
            if (interfaceC133076Ni6 instanceof C54301Qzv) {
                arrayListA0t3.add(interfaceC133076Ni6);
            } else if (interfaceC133076Ni6 instanceof C54293Qzn) {
                arrayListA0t4.add(interfaceC133076Ni6);
            }
        }
        C54301Qzv[] c54301QzvArr = new C54301Qzv[arrayListA0t3.size()];
        this.A0O = c54301QzvArr;
        arrayListA0t3.toArray(c54301QzvArr);
        C54293Qzn[] c54293QznArr = new C54293Qzn[arrayListA0t4.size()];
        this.A0Q = c54293QznArr;
        arrayListA0t4.toArray(c54293QznArr);
        if (AbstractC116625dy.A02(EnumC116615dx.A0X)) {
            new C54299Qzt(arrayListA0t3, AbstractC29301Ir.A04(new C51154Ol6(7), arrayListA0t3));
            return j;
        }
        this.A0A = this.A07.AJl(this.A0O);
        return j;
    }
}
