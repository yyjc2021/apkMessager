package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.common.dextricks.DexLibLoader;
import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.dextricks.DexStoreUtils;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.ZipFile;

/* renamed from: X.02I */
/* loaded from: classes.dex */
public final class C02I {
    public static C02I A03;
    public static int A04;
    public static final C02J A05 = new C02J();
    public final Context A00;
    public final AnonymousClass027 A01;
    public final AbstractC19810oj A02;

    public final File A01(String str) {
        C24750yX.A0G(str, 0);
        Context context = this.A00;
        File file = C0DU.A00(context, str).A01;
        if (file != null) {
            return file;
        }
        if (C066607i.A00(context) && AbstractC066707j.A01(str) == C0RG.A0N) {
            if (A02(str) != null) {
                return this.A01.A03(context, str).A01;
            }
            C18960nH.A0O("VoltronModuleManager", "Hash not found for module %s", str);
        }
        return null;
    }

    public String A02(String str) {
        C24750yX.A0G(str, 0);
        if (AbstractC066707j.A01(str) != C0RG.A0N) {
            return null;
        }
        C02B c02b = C02A.A03;
        c02b.A00().A04(this.A00);
        return C02G.A01(c02b.A00().A00, C0RG.A00, str);
    }

    public synchronized void A03(String str) {
        A04(str, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x023c A[Catch: all -> 0x04cc, TryCatch #6 {all -> 0x04cc, blocks: (B:322:0x002a, B:324:0x0030, B:325:0x0033, B:327:0x0037, B:328:0x003a, B:331:0x004f, B:333:0x0057, B:335:0x005b, B:337:0x0061, B:359:0x0101, B:338:0x0084, B:339:0x008e, B:341:0x0094, B:343:0x00a0, B:345:0x00aa, B:346:0x00ad, B:348:0x00b6, B:350:0x00bc, B:352:0x00ca, B:354:0x00d2, B:356:0x00d6, B:358:0x00dc, B:360:0x0102, B:362:0x0112, B:364:0x0118, B:381:0x0159, B:383:0x0160, B:385:0x016a, B:391:0x0190, B:394:0x0197, B:395:0x019e, B:397:0x01a4, B:398:0x01aa, B:400:0x01b0, B:402:0x01c0, B:406:0x01ed, B:409:0x020f, B:411:0x023c, B:417:0x024d, B:415:0x0247, B:416:0x024a, B:408:0x0202, B:419:0x0256, B:420:0x0260, B:422:0x0266, B:424:0x026e, B:425:0x0271, B:426:0x0274, B:427:0x0278, B:429:0x027e, B:430:0x0286, B:432:0x028e, B:435:0x029a, B:437:0x02a7, B:438:0x02ac, B:403:0x01cb, B:404:0x01d1, B:405:0x01e4, B:388:0x017a, B:390:0x018c, B:365:0x012a, B:366:0x012e, B:368:0x0134, B:370:0x0140, B:372:0x0146, B:374:0x014c, B:439:0x02af, B:440:0x02b8, B:443:0x02c3, B:445:0x02ee, B:447:0x0300, B:449:0x0310, B:451:0x0314, B:452:0x0317, B:454:0x031e, B:455:0x032c, B:456:0x032e, B:457:0x0339, B:459:0x033f, B:460:0x0352, B:462:0x0358, B:464:0x0362, B:465:0x0367, B:466:0x036a, B:467:0x036e, B:469:0x0374, B:470:0x037f, B:472:0x0385, B:473:0x0388, B:474:0x038f, B:476:0x0395, B:478:0x03a9, B:479:0x03b9, B:481:0x03e7, B:483:0x03eb, B:485:0x03f1, B:491:0x0419, B:488:0x03f9, B:489:0x03ff, B:490:0x040c, B:493:0x041f), top: B:563:0x002a, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0266 A[Catch: all -> 0x04cc, TryCatch #6 {all -> 0x04cc, blocks: (B:322:0x002a, B:324:0x0030, B:325:0x0033, B:327:0x0037, B:328:0x003a, B:331:0x004f, B:333:0x0057, B:335:0x005b, B:337:0x0061, B:359:0x0101, B:338:0x0084, B:339:0x008e, B:341:0x0094, B:343:0x00a0, B:345:0x00aa, B:346:0x00ad, B:348:0x00b6, B:350:0x00bc, B:352:0x00ca, B:354:0x00d2, B:356:0x00d6, B:358:0x00dc, B:360:0x0102, B:362:0x0112, B:364:0x0118, B:381:0x0159, B:383:0x0160, B:385:0x016a, B:391:0x0190, B:394:0x0197, B:395:0x019e, B:397:0x01a4, B:398:0x01aa, B:400:0x01b0, B:402:0x01c0, B:406:0x01ed, B:409:0x020f, B:411:0x023c, B:417:0x024d, B:415:0x0247, B:416:0x024a, B:408:0x0202, B:419:0x0256, B:420:0x0260, B:422:0x0266, B:424:0x026e, B:425:0x0271, B:426:0x0274, B:427:0x0278, B:429:0x027e, B:430:0x0286, B:432:0x028e, B:435:0x029a, B:437:0x02a7, B:438:0x02ac, B:403:0x01cb, B:404:0x01d1, B:405:0x01e4, B:388:0x017a, B:390:0x018c, B:365:0x012a, B:366:0x012e, B:368:0x0134, B:370:0x0140, B:372:0x0146, B:374:0x014c, B:439:0x02af, B:440:0x02b8, B:443:0x02c3, B:445:0x02ee, B:447:0x0300, B:449:0x0310, B:451:0x0314, B:452:0x0317, B:454:0x031e, B:455:0x032c, B:456:0x032e, B:457:0x0339, B:459:0x033f, B:460:0x0352, B:462:0x0358, B:464:0x0362, B:465:0x0367, B:466:0x036a, B:467:0x036e, B:469:0x0374, B:470:0x037f, B:472:0x0385, B:473:0x0388, B:474:0x038f, B:476:0x0395, B:478:0x03a9, B:479:0x03b9, B:481:0x03e7, B:483:0x03eb, B:485:0x03f1, B:491:0x0419, B:488:0x03f9, B:489:0x03ff, B:490:0x040c, B:493:0x041f), top: B:563:0x002a, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x027e A[Catch: all -> 0x04cc, LOOP:4: B:427:0x0278->B:429:0x027e, LOOP_END, TryCatch #6 {all -> 0x04cc, blocks: (B:322:0x002a, B:324:0x0030, B:325:0x0033, B:327:0x0037, B:328:0x003a, B:331:0x004f, B:333:0x0057, B:335:0x005b, B:337:0x0061, B:359:0x0101, B:338:0x0084, B:339:0x008e, B:341:0x0094, B:343:0x00a0, B:345:0x00aa, B:346:0x00ad, B:348:0x00b6, B:350:0x00bc, B:352:0x00ca, B:354:0x00d2, B:356:0x00d6, B:358:0x00dc, B:360:0x0102, B:362:0x0112, B:364:0x0118, B:381:0x0159, B:383:0x0160, B:385:0x016a, B:391:0x0190, B:394:0x0197, B:395:0x019e, B:397:0x01a4, B:398:0x01aa, B:400:0x01b0, B:402:0x01c0, B:406:0x01ed, B:409:0x020f, B:411:0x023c, B:417:0x024d, B:415:0x0247, B:416:0x024a, B:408:0x0202, B:419:0x0256, B:420:0x0260, B:422:0x0266, B:424:0x026e, B:425:0x0271, B:426:0x0274, B:427:0x0278, B:429:0x027e, B:430:0x0286, B:432:0x028e, B:435:0x029a, B:437:0x02a7, B:438:0x02ac, B:403:0x01cb, B:404:0x01d1, B:405:0x01e4, B:388:0x017a, B:390:0x018c, B:365:0x012a, B:366:0x012e, B:368:0x0134, B:370:0x0140, B:372:0x0146, B:374:0x014c, B:439:0x02af, B:440:0x02b8, B:443:0x02c3, B:445:0x02ee, B:447:0x0300, B:449:0x0310, B:451:0x0314, B:452:0x0317, B:454:0x031e, B:455:0x032c, B:456:0x032e, B:457:0x0339, B:459:0x033f, B:460:0x0352, B:462:0x0358, B:464:0x0362, B:465:0x0367, B:466:0x036a, B:467:0x036e, B:469:0x0374, B:470:0x037f, B:472:0x0385, B:473:0x0388, B:474:0x038f, B:476:0x0395, B:478:0x03a9, B:479:0x03b9, B:481:0x03e7, B:483:0x03eb, B:485:0x03f1, B:491:0x0419, B:488:0x03f9, B:489:0x03ff, B:490:0x040c, B:493:0x041f), top: B:563:0x002a, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x028e A[Catch: all -> 0x04cc, LOOP:5: B:431:0x028c->B:432:0x028e, LOOP_END, TryCatch #6 {all -> 0x04cc, blocks: (B:322:0x002a, B:324:0x0030, B:325:0x0033, B:327:0x0037, B:328:0x003a, B:331:0x004f, B:333:0x0057, B:335:0x005b, B:337:0x0061, B:359:0x0101, B:338:0x0084, B:339:0x008e, B:341:0x0094, B:343:0x00a0, B:345:0x00aa, B:346:0x00ad, B:348:0x00b6, B:350:0x00bc, B:352:0x00ca, B:354:0x00d2, B:356:0x00d6, B:358:0x00dc, B:360:0x0102, B:362:0x0112, B:364:0x0118, B:381:0x0159, B:383:0x0160, B:385:0x016a, B:391:0x0190, B:394:0x0197, B:395:0x019e, B:397:0x01a4, B:398:0x01aa, B:400:0x01b0, B:402:0x01c0, B:406:0x01ed, B:409:0x020f, B:411:0x023c, B:417:0x024d, B:415:0x0247, B:416:0x024a, B:408:0x0202, B:419:0x0256, B:420:0x0260, B:422:0x0266, B:424:0x026e, B:425:0x0271, B:426:0x0274, B:427:0x0278, B:429:0x027e, B:430:0x0286, B:432:0x028e, B:435:0x029a, B:437:0x02a7, B:438:0x02ac, B:403:0x01cb, B:404:0x01d1, B:405:0x01e4, B:388:0x017a, B:390:0x018c, B:365:0x012a, B:366:0x012e, B:368:0x0134, B:370:0x0140, B:372:0x0146, B:374:0x014c, B:439:0x02af, B:440:0x02b8, B:443:0x02c3, B:445:0x02ee, B:447:0x0300, B:449:0x0310, B:451:0x0314, B:452:0x0317, B:454:0x031e, B:455:0x032c, B:456:0x032e, B:457:0x0339, B:459:0x033f, B:460:0x0352, B:462:0x0358, B:464:0x0362, B:465:0x0367, B:466:0x036a, B:467:0x036e, B:469:0x0374, B:470:0x037f, B:472:0x0385, B:473:0x0388, B:474:0x038f, B:476:0x0395, B:478:0x03a9, B:479:0x03b9, B:481:0x03e7, B:483:0x03eb, B:485:0x03f1, B:491:0x0419, B:488:0x03f9, B:489:0x03ff, B:490:0x040c, B:493:0x041f), top: B:563:0x002a, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x029a A[Catch: all -> 0x04cc, TryCatch #6 {all -> 0x04cc, blocks: (B:322:0x002a, B:324:0x0030, B:325:0x0033, B:327:0x0037, B:328:0x003a, B:331:0x004f, B:333:0x0057, B:335:0x005b, B:337:0x0061, B:359:0x0101, B:338:0x0084, B:339:0x008e, B:341:0x0094, B:343:0x00a0, B:345:0x00aa, B:346:0x00ad, B:348:0x00b6, B:350:0x00bc, B:352:0x00ca, B:354:0x00d2, B:356:0x00d6, B:358:0x00dc, B:360:0x0102, B:362:0x0112, B:364:0x0118, B:381:0x0159, B:383:0x0160, B:385:0x016a, B:391:0x0190, B:394:0x0197, B:395:0x019e, B:397:0x01a4, B:398:0x01aa, B:400:0x01b0, B:402:0x01c0, B:406:0x01ed, B:409:0x020f, B:411:0x023c, B:417:0x024d, B:415:0x0247, B:416:0x024a, B:408:0x0202, B:419:0x0256, B:420:0x0260, B:422:0x0266, B:424:0x026e, B:425:0x0271, B:426:0x0274, B:427:0x0278, B:429:0x027e, B:430:0x0286, B:432:0x028e, B:435:0x029a, B:437:0x02a7, B:438:0x02ac, B:403:0x01cb, B:404:0x01d1, B:405:0x01e4, B:388:0x017a, B:390:0x018c, B:365:0x012a, B:366:0x012e, B:368:0x0134, B:370:0x0140, B:372:0x0146, B:374:0x014c, B:439:0x02af, B:440:0x02b8, B:443:0x02c3, B:445:0x02ee, B:447:0x0300, B:449:0x0310, B:451:0x0314, B:452:0x0317, B:454:0x031e, B:455:0x032c, B:456:0x032e, B:457:0x0339, B:459:0x033f, B:460:0x0352, B:462:0x0358, B:464:0x0362, B:465:0x0367, B:466:0x036a, B:467:0x036e, B:469:0x0374, B:470:0x037f, B:472:0x0385, B:473:0x0388, B:474:0x038f, B:476:0x0395, B:478:0x03a9, B:479:0x03b9, B:481:0x03e7, B:483:0x03eb, B:485:0x03f1, B:491:0x0419, B:488:0x03f9, B:489:0x03ff, B:490:0x040c, B:493:0x041f), top: B:563:0x002a, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:536:0x04d9 A[Catch: all -> 0x04fb, TryCatch #5 {, blocks: (B:319:0x0004, B:321:0x0013, B:497:0x0441, B:498:0x0445, B:500:0x044b, B:502:0x0458, B:503:0x045c, B:505:0x0460, B:507:0x0465, B:509:0x0475, B:514:0x047e, B:528:0x04c9, B:515:0x047f, B:517:0x048f, B:524:0x04c5, B:533:0x04cf, B:534:0x04d3, B:536:0x04d9, B:538:0x04e8, B:539:0x04ec, B:542:0x04f1, B:544:0x04f5, B:545:0x04f8), top: B:562:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:541:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x04f5 A[Catch: all -> 0x04fb, TryCatch #5 {, blocks: (B:319:0x0004, B:321:0x0013, B:497:0x0441, B:498:0x0445, B:500:0x044b, B:502:0x0458, B:503:0x045c, B:505:0x0460, B:507:0x0465, B:509:0x0475, B:514:0x047e, B:528:0x04c9, B:515:0x047f, B:517:0x048f, B:524:0x04c5, B:533:0x04cf, B:534:0x04d3, B:536:0x04d9, B:538:0x04e8, B:539:0x04ec, B:542:0x04f1, B:544:0x04f5, B:545:0x04f8), top: B:562:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0274 A[EDGE_INSN: B:584:0x0274->B:426:0x0274 BREAK  A[LOOP:3: B:420:0x0260->B:425:0x0271], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A04(String str, boolean z) throws C0Ej, C0O6 {
        char c;
        Iterator it;
        InterfaceC09310Ka interfaceC09310Ka;
        C02F c02f;
        InterfaceC09310Ka interfaceC09310Ka2;
        int i;
        String strA1V;
        Iterator it2;
        int size;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Integer numA01;
        Integer numA012;
        int i3 = A04 + 1;
        A04 = i3;
        if (AbstractC08190Eb.A01(str)) {
            C02B c02b = C02A.A03;
            C02A c02aA00 = c02b.A00();
            Context context = this.A00;
            c02aA00.A04(context);
            HashSet hashSet = new HashSet();
            hashSet.add(str);
            try {
                AbstractC19810oj abstractC19810oj = this.A02;
                InterfaceC09310Ka interfaceC09310Ka3 = abstractC19810oj.A01;
                if (interfaceC09310Ka3 != null) {
                    interfaceC09310Ka3.CCx(i3, str);
                }
                InterfaceC09310Ka interfaceC09310Ka4 = abstractC19810oj.A01;
                if (interfaceC09310Ka4 != null) {
                    interfaceC09310Ka4.CCy(str);
                }
                AnonymousClass027 anonymousClass027 = this.A01;
                C19110nW c19110nWA03 = anonymousClass027.A03(context, str);
                c = 2;
                if (C066607i.A00(context) && ((!z || ((numA012 = AbstractC066707j.A01(str)) != C0RG.A01 && numA012 != C0RG.A0C)) && !AnonymousClass027.A02(c19110nWA03))) {
                    String strA00 = A00(AbstractC16250gj.A1H(c19110nWA03.A01, c19110nWA03.A00));
                    C24750yX.A0G(strA00, 2);
                    throw new C0O6(AbstractC10760Rg.A0x("Module: ", str, " not found in path: ", strA00));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.addLast(str);
                while (arrayDeque.size() > 0) {
                    String str2 = (String) arrayDeque.removeFirst();
                    if (!C24750yX.areEqual(str2, str)) {
                        C24750yX.A0F(str2);
                        C24750yX.A0G(str2, 0);
                        InterfaceC09310Ka interfaceC09310Ka5 = abstractC19810oj.A01;
                        if (interfaceC09310Ka5 != null) {
                            interfaceC09310Ka5.CCy(str2);
                        }
                    }
                    C24750yX.A0F(str2);
                    if (!c02aA00.A07(str2) && !c02aA00.A06(str2)) {
                        C19110nW c19110nWA032 = anonymousClass027.A03(context, str2);
                        if (C066607i.A00(context) && (numA01 = AbstractC066707j.A01(str2)) != C0RG.A01 && numA01 != C0RG.A0C && !AnonymousClass027.A02(c19110nWA032)) {
                            String strA002 = A00(AbstractC16250gj.A1H(c19110nWA032.A01, c19110nWA032.A00));
                            C24750yX.A0G(str2, 1);
                            C24750yX.A0G(strA002, 2);
                            throw new C0O6(AbstractC10760Rg.A0x("Module: ", str2, " not found in path: ", strA002));
                        }
                        File file = c19110nWA032.A01;
                        List<File> listA0C = AbstractC061004r.A0C(new File[]{file, c19110nWA032.A00});
                        if (!(listA0C instanceof Collection) || !listA0C.isEmpty()) {
                            for (File file2 : listA0C) {
                                if (file2.exists() && (file2.canWrite() || file2.canExecute() || !file2.canRead())) {
                                    throw new C0Ej("Downloaded module file must be read only.");
                                }
                            }
                        }
                        C24750yX.A0G(str2, 0);
                        c02b.A00().A04(abstractC19810oj.A00);
                        HashSet hashSet2 = new HashSet();
                        if (file != null) {
                            boolean z2 = file.exists();
                            File file3 = C0DU.A00(abstractC19810oj.A00, str2).A01;
                            if (file3 == null) {
                                file3 = new File(abstractC19810oj.A00.getApplicationInfo().sourceDir);
                            }
                            if (z2) {
                                file.getCanonicalPath();
                            } else if (!C24750yX.areEqual(abstractC19810oj.A00.getApplicationInfo().sourceDir, file3.getCanonicalPath())) {
                                file3.getCanonicalPath();
                            }
                            C0II c0ii = z2 ? new C0II(abstractC19810oj.A00, file, str2) : new C0II(abstractC19810oj.A00, null, str2);
                            ZipFile zipFile = c0ii.A03;
                            if (zipFile != null) {
                                Iterator it3 = c0ii.A02.iterator();
                                while (it3.hasNext()) {
                                    if (zipFile.getEntry(AbstractC10760Rg.A0Z((String) it3.next(), DexStoreUtils.SECONDARY_DEX_MANIFEST)) != null) {
                                        arrayList = new ArrayList();
                                        arrayList2 = new ArrayList();
                                        try {
                                            C0IK.A00(abstractC19810oj.A00.getApplicationInfo(), DexLibLoader.class.getClassLoader(), arrayList, arrayList2);
                                        } catch (C0Fc e) {
                                            C18960nH.A0Q("FbVoltronModuleLoader", e, "cannot read base.apk element from ClassLoader");
                                            arrayList.clear();
                                            arrayList2.clear();
                                        }
                                        AnonymousClass027 anonymousClass0272 = abstractC19810oj.A02;
                                        DexStore dexStoreOpen = DexStore.open(new C08220Ee(anonymousClass0272.A00, new File(AnonymousClass027.A01(anonymousClass0272, str2), DexStoreUtils.MAIN_DEX_STORE_ID), false), file3, c0ii, arrayList, arrayList2);
                                        dexStoreOpen.loadManifest();
                                        for (String str3 : dexStoreOpen.loadManifest().requires) {
                                            if (!C24750yX.areEqual(str3, DexStoreUtils.MAIN_DEX_STORE_ID)) {
                                                if (str3 == null) {
                                                    C24750yX.A08();
                                                    throw C0RU.createAndThrow();
                                                }
                                                hashSet2.add(str3);
                                            }
                                        }
                                        C02A c02aA002 = c02b.A00();
                                        ArrayList arrayList3 = new ArrayList();
                                        i = 0;
                                        while (true) {
                                            strA1V = AbstractC066707j.A1V(str2, i);
                                            if (strA1V == null) {
                                                break;
                                            }
                                            if (!c02aA002.A05(abstractC19810oj.A00, strA1V)) {
                                                arrayList3.add(strA1V);
                                            }
                                            i++;
                                        }
                                        it2 = arrayList3.iterator();
                                        while (it2.hasNext()) {
                                            hashSet2.add(it2.next());
                                        }
                                        size = hashSet2.size();
                                        String[] strArr = new String[size];
                                        for (int i4 = 0; i4 < size; i4++) {
                                            strArr[i4] = AbstractC12100Xa.A0R(hashSet2, i4);
                                        }
                                        for (i2 = 0; i2 < size; i2++) {
                                            String str4 = strArr[i2];
                                            hashSet.add(str4);
                                            if (!c02aA00.A06(str4)) {
                                                arrayDeque.addLast(str4);
                                            }
                                        }
                                    }
                                }
                                C02A c02aA0022 = c02b.A00();
                                ArrayList arrayList32 = new ArrayList();
                                i = 0;
                                while (true) {
                                    strA1V = AbstractC066707j.A1V(str2, i);
                                    if (strA1V == null) {
                                    }
                                    i++;
                                }
                                it2 = arrayList32.iterator();
                                while (it2.hasNext()) {
                                }
                                size = hashSet2.size();
                                String[] strArr2 = new String[size];
                                while (i4 < size) {
                                }
                                while (i2 < size) {
                                }
                            } else {
                                try {
                                    InputStream inputStreamOpen = c0ii.A00.getAssets().open(AbstractC10760Rg.A0k(c0ii.A01, File.separator, DexStoreUtils.SECONDARY_DEX_MANIFEST));
                                    C24750yX.A0C(inputStreamOpen);
                                    inputStreamOpen.close();
                                    arrayList = new ArrayList();
                                    arrayList2 = new ArrayList();
                                    C0IK.A00(abstractC19810oj.A00.getApplicationInfo(), DexLibLoader.class.getClassLoader(), arrayList, arrayList2);
                                    AnonymousClass027 anonymousClass02722 = abstractC19810oj.A02;
                                    DexStore dexStoreOpen2 = DexStore.open(new C08220Ee(anonymousClass02722.A00, new File(AnonymousClass027.A01(anonymousClass02722, str2), DexStoreUtils.MAIN_DEX_STORE_ID), false), file3, c0ii, arrayList, arrayList2);
                                    dexStoreOpen2.loadManifest();
                                    while (i < r13) {
                                    }
                                } catch (IOException unused) {
                                }
                                C02A c02aA00222 = c02b.A00();
                                ArrayList arrayList322 = new ArrayList();
                                i = 0;
                                while (true) {
                                    strA1V = AbstractC066707j.A1V(str2, i);
                                    if (strA1V == null) {
                                    }
                                    i++;
                                }
                                it2 = arrayList322.iterator();
                                while (it2.hasNext()) {
                                }
                                size = hashSet2.size();
                                String[] strArr22 = new String[size];
                                while (i4 < size) {
                                }
                                while (i2 < size) {
                                }
                            }
                        }
                    }
                }
                if (c02aA00.A07(str)) {
                    c02f = null;
                    c = 1;
                } else {
                    AnonymousClass025 anonymousClass025 = (AnonymousClass025) abstractC19810oj;
                    LinkedList linkedList = new LinkedList();
                    c02f = new C02F();
                    AnonymousClass027 anonymousClass0273 = anonymousClass025.A02;
                    C08220Ee c08220EeA01 = AnonymousClass027.A01(anonymousClass0273, str);
                    AnonymousClass029 anonymousClass029 = anonymousClass0273.A00;
                    DexStore dexStoreFindOpened = DexStore.findOpened(new C08220Ee(anonymousClass029, new File(c08220EeA01, DexStoreUtils.MAIN_DEX_STORE_ID), false));
                    if (dexStoreFindOpened != null) {
                        dexStoreFindOpened.loadAll(1, null, anonymousClass025.A00);
                        ArrayList arrayList4 = dexStoreFindOpened.mLoadedDexFiles;
                        DexManifest dexManifestLoadManifest = dexStoreFindOpened.loadManifest();
                        C24750yX.A0C(dexManifestLoadManifest);
                        if (arrayList4 != null) {
                            c02f.A00 = (DexFile[]) arrayList4.toArray(new DexFile[0]);
                            if (!arrayList4.isEmpty() && (interfaceC09310Ka2 = anonymousClass025.A01) != null) {
                                interfaceC09310Ka2.C0X(i3, str);
                            }
                        }
                        int length = dexManifestLoadManifest.dexes.length;
                        String[] strArr3 = new String[length];
                        for (int i5 = 0; i5 < length; i5++) {
                            String str5 = dexManifestLoadManifest.dexes[i5].canaryClass;
                            C24750yX.A0B(str5);
                            strArr3[i5] = str5;
                        }
                        c02f.A01 = strArr3;
                    }
                    linkedList.addFirst(str);
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    arrayDeque2.add(str);
                    while (!arrayDeque2.isEmpty()) {
                        String str6 = (String) arrayDeque2.removeFirst();
                        C24750yX.A0F(str6);
                        C02A c02aA003 = c02b.A00();
                        ArrayList arrayList5 = new ArrayList();
                        int i6 = 0;
                        while (true) {
                            String strA1V2 = AbstractC066707j.A1V(str6, i6);
                            if (strA1V2 == null) {
                                break;
                            }
                            if (!c02aA003.A05(anonymousClass025.A00, strA1V2)) {
                                arrayList5.add(strA1V2);
                            }
                            i6++;
                        }
                        Iterator it4 = arrayList5.iterator();
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            arrayDeque2.add(next);
                            linkedList.addFirst(next);
                        }
                    }
                    if (linkedList.isEmpty()) {
                        linkedList.add(str);
                    }
                    Iterator it5 = linkedList.iterator();
                    C24750yX.A0C(it5);
                    while (it5.hasNext()) {
                        String str7 = (String) it5.next();
                        C24750yX.A0F(str7);
                        C24750yX.A0G(str7, 0);
                        if (AbstractC066707j.A01(str7) == C0RG.A0N) {
                            c02b.A00().A04(anonymousClass025.A00);
                            c02b.A00().A01(str7);
                        }
                        C19110nW c19110nWA033 = anonymousClass0273.A03(anonymousClass025.A00, str7);
                        File file4 = c19110nWA033.A01;
                        File file5 = c19110nWA033.A00;
                        C08220Ee c08220EeA012 = AnonymousClass027.A01(anonymousClass0273, str7);
                        String str8 = File.separator;
                        C08220Ee c08220Ee = new C08220Ee(anonymousClass029, new File(c08220EeA012, AbstractC10760Rg.A0k("lib-compressed", str8, Build.CPU_ABI)), false);
                        Integer numA013 = AbstractC066707j.A01(str7);
                        if (numA013 == C0RG.A01 || numA013 == C0RG.A0C) {
                            try {
                                anonymousClass025.A00.getAssets().open(AbstractC10760Rg.A0k(str7, str8, "libs.txt")).close();
                                file5 = new File(anonymousClass025.A00.getApplicationInfo().sourceDir);
                                C15240ew.A04(c08220Ee, file5, str7);
                            } catch (IOException e2) {
                                AbstractC19000nL.A04("FbVoltronModuleLoader", "Failed to open libs.txt for built-in module", e2);
                            }
                        } else if (AnonymousClass027.A02(c19110nWA033)) {
                            C15240ew.A04(c08220Ee, file4, str7);
                            if (file5 != null) {
                                C15240ew.A04(c08220Ee, file5, str7);
                            }
                        }
                    }
                }
                try {
                    String[] strArr4 = (String[]) hashSet.toArray(new String[0]);
                    C24750yX.A0G(strArr4, 2);
                    InterfaceC09310Ka interfaceC09310Ka6 = abstractC19810oj.A01;
                    if (interfaceC09310Ka6 != null) {
                        interfaceC09310Ka6.CCC(i3, str, strArr4);
                    }
                    Iterator it6 = hashSet.iterator();
                    while (it6.hasNext()) {
                        String str9 = (String) it6.next();
                        C24750yX.A0G(str9, 0);
                        InterfaceC09310Ka interfaceC09310Ka7 = abstractC19810oj.A01;
                        if (interfaceC09310Ka7 != null) {
                            interfaceC09310Ka7.CCy(str9);
                        }
                    }
                    InterfaceC09310Ka interfaceC09310Ka8 = abstractC19810oj.A01;
                    if (interfaceC09310Ka8 != null) {
                        interfaceC09310Ka8.CCw(i3, str, true);
                    }
                    if (c02f != null) {
                        C02C c02cA00 = C02C.A06.A00();
                        int iA00 = C0OB.A00(str);
                        if (C0OB.A02(iA00)) {
                            synchronized (c02cA00) {
                                try {
                                    c02cA00.A03[iA00] = c02f;
                                } finally {
                                }
                            }
                        }
                    }
                    C02C c02cA002 = C02C.A06.A00();
                    int iA002 = C0OB.A00(str);
                    if (C0OB.A02(iA002)) {
                        synchronized (c02cA002) {
                            try {
                                BitSet bitSet = c02cA002.A02;
                                if (!bitSet.get(iA002)) {
                                    bitSet.set(iA002);
                                    String strA01 = C0OB.A01(iA002);
                                    Iterator it7 = c02cA002.A01.iterator();
                                    C24750yX.A0C(it7);
                                    while (it7.hasNext()) {
                                        Object next2 = it7.next();
                                        C24750yX.A0C(next2);
                                        C08250Eh c08250Eh = (C08250Eh) next2;
                                        C24750yX.A0G(strA01, 0);
                                        c08250Eh.A01.execute(new RunnableC10180Op(c08250Eh, strA01));
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str10 = (String) it.next();
                        AbstractC19810oj abstractC19810oj2 = this.A02;
                        C24750yX.A0G(str10, 0);
                        InterfaceC09310Ka interfaceC09310Ka9 = abstractC19810oj2.A01;
                        if (interfaceC09310Ka9 != null) {
                            interfaceC09310Ka9.CCy(str10);
                        }
                    }
                    AbstractC19810oj abstractC19810oj3 = this.A02;
                    boolean z3 = c != 0;
                    interfaceC09310Ka = abstractC19810oj3.A01;
                    if (interfaceC09310Ka != null) {
                        interfaceC09310Ka.CCw(i3, str, z3);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                c = 0;
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                AbstractC19810oj abstractC19810oj32 = this.A02;
                if (c != 0) {
                }
                interfaceC09310Ka = abstractC19810oj32.A01;
                if (interfaceC09310Ka != null) {
                }
                throw th;
            }
        }
    }

    public C02I(Context context, AnonymousClass027 anonymousClass027, AbstractC19810oj abstractC19810oj) {
        this.A00 = context;
        this.A02 = abstractC19810oj;
        this.A01 = anonymousClass027;
    }

    public static final String A00(List list) {
        ArrayList<File> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            File file = (File) obj;
            if (file != null && !file.exists()) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        for (File file2 : arrayListA0t) {
            if (file2 == null) {
                throw AnonymousClass001.A0O();
            }
            arrayListA1R.add(file2.getCanonicalPath());
        }
        return AbstractC12100Xa.A0b(" ", "", "", arrayListA1R, null, -1);
    }
}
