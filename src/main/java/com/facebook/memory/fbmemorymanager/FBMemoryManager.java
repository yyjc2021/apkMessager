package com.facebook.memory.fbmemorymanager;

import android.app.Application;
import android.content.Context;
import android.system.ErrnoException;
import android.system.Os;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.errorreporting.memory.heapsanitizer.HeapSanitizer;
import com.facebook.common.errorreporting.memory.nativememdump.NativeHeapDumper;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC11170Te;
import p000X.AbstractC272018e;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93724aA;
import p000X.C08570Fy;
import p000X.C0G1;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C0v3;
import p000X.C18P;
import p000X.C19510oB;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C21660s1;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C33991dA;
import p000X.C48c;
import p000X.C4T3;
import p000X.C80403oH;
import p000X.C80413oI;
import p000X.C80473oP;
import p000X.C80503oS;
import p000X.C80593ob;
import p000X.C80613od;
import p000X.C90884Ma;
import p000X.C91054Mw;
import p000X.C92744Vz;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC19420o2;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceC93424Zc;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class FBMemoryManager {
    public static boolean A0J;
    public static volatile C80473oP A0K;
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;

    public FBMemoryManager() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0G = new C271918d(49298);
        this.A01 = new C271818c(16414);
        this.A09 = new C271918d(32840);
        this.A0A = new C271918d(99611);
        this.A0C = new C271918d(49299);
        this.A0B = new C271818c(32839);
        this.A0F = new C271818c(16431);
        this.A0D = new C271918d(66299);
        this.A05 = new C271818c(131140);
        this.A06 = new C271818c(66302);
        this.A08 = new C271918d(32841);
        this.A04 = new C271818c(49430);
        this.A03 = new C271918d(67323);
        this.A02 = new C271918d(67320);
        this.A0I = new C271818c(32842);
        this.A0H = new C271918d(66216);
        this.A0E = new C271818c(131128);
        this.A07 = new C271818c(16655);
    }

    public static C4T3 A00(StringBuilder sb, byte[] bArr, int i) {
        int iA02 = C08570Fy.A02(sb, bArr, i);
        String string = sb.toString();
        sb.delete(0, sb.length());
        int iA022 = C08570Fy.A02(sb, bArr, iA02);
        String string2 = sb.toString();
        sb.delete(0, sb.length());
        C4T3 c4t3 = new C4T3();
        c4t3.A01 = string;
        c4t3.A02 = string2;
        c4t3.A00 = iA022;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4t3;
    }

    /* JADX WARN: Removed duplicated region for block: B:541:0x04eb A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x050c A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x052d A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x05f6 A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x05fa A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:553:0x05fe A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:560:0x061f A[Catch: all -> 0x0765, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0669 A[Catch: all -> 0x0765, TRY_LEAVE, TryCatch #2 {, blocks: (B:349:0x0010, B:351:0x0014, B:353:0x0038, B:355:0x0050, B:356:0x0064, B:358:0x0075, B:360:0x007b, B:366:0x0090, B:367:0x0095, B:374:0x00a9, B:375:0x00ac, B:377:0x00b5, B:378:0x00bb, B:382:0x00c9, B:383:0x00d4, B:385:0x00da, B:387:0x00e4, B:388:0x00e8, B:392:0x010a, B:394:0x010e, B:395:0x0114, B:397:0x011e, B:399:0x012e, B:400:0x0132, B:403:0x014c, B:404:0x0151, B:405:0x0156, B:407:0x0160, B:408:0x017c, B:410:0x0186, B:411:0x01a5, B:413:0x01af, B:414:0x01e4, B:416:0x01ee, B:417:0x020e, B:419:0x0218, B:420:0x024b, B:422:0x0255, B:424:0x0261, B:425:0x026c, B:427:0x027a, B:428:0x0283, B:432:0x02a3, B:433:0x02a8, B:434:0x02ad, B:436:0x02b7, B:438:0x02c3, B:439:0x02ce, B:441:0x02dc, B:442:0x02e5, B:444:0x02f1, B:445:0x02f6, B:449:0x0303, B:450:0x0308, B:451:0x030d, B:453:0x0317, B:455:0x0323, B:461:0x0333, B:462:0x033c, B:464:0x034d, B:465:0x0352, B:470:0x0360, B:472:0x036a, B:474:0x0370, B:478:0x037d, B:480:0x0387, B:483:0x0396, B:484:0x039f, B:487:0x03b1, B:489:0x03bb, B:491:0x03c9, B:494:0x03d9, B:496:0x03e3, B:501:0x03f8, B:502:0x0401, B:505:0x0415, B:507:0x041f, B:509:0x0433, B:510:0x043e, B:512:0x0444, B:514:0x044e, B:520:0x0467, B:521:0x0470, B:529:0x0490, B:527:0x048c, B:526:0x0489, B:530:0x0492, B:532:0x04b4, B:533:0x04b8, B:536:0x04d6, B:539:0x04e0, B:541:0x04eb, B:542:0x04ef, B:544:0x050c, B:545:0x0510, B:547:0x052d, B:548:0x0531, B:557:0x0607, B:558:0x060b, B:560:0x061f, B:561:0x0624, B:562:0x0667, B:587:0x0712, B:589:0x0726, B:590:0x0733, B:601:0x0743, B:599:0x0741, B:600:0x0742, B:602:0x0744, B:604:0x0758, B:606:0x075c, B:564:0x0669, B:551:0x05f6, B:552:0x05fa, B:553:0x05fe, B:534:0x04d1, B:607:0x0763, B:591:0x0734), top: B:617:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:658:0x036a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:659:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:660:0x041f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:669:0x047f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:670:0x047f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:671:0x047f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01() {
        InterfaceC93424Zc interfaceC93424Zc;
        final boolean z;
        final C80593ob c80593ob;
        C80503oS c80503oS;
        C21660s1 c21660s1;
        long jA06;
        int iA02;
        boolean z2;
        C4T3 c4t3A00;
        String string;
        long jA03;
        boolean z3;
        C4T3 c4t3A002;
        String string2;
        long jA032;
        boolean z4;
        C4T3 c4t3A003;
        long jA062;
        long jA033;
        String string3;
        long jA034;
        String string4;
        long jA035;
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        synchronized (FBMemoryManager.class) {
            if (A0K == null) {
                C0M4 c0m4 = this.A0E;
                C80403oH c80403oH = new C80403oH((LightweightQuickPerformanceLogger) c0m4.get());
                C80413oI c80413oI = new C80413oI((C0NX) this.A0H.get());
                C0v3 c0v3 = C0v3.A0B;
                if (c0v3 != null) {
                    this.A07.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156884689231760L)) {
                        final String absolutePath = new File(c0v3.A02(), "mdump_events.bin").getAbsolutePath();
                        interfaceC93424Zc = new InterfaceC93424Zc(absolutePath) { // from class: X.3oJ
                            public final C08570Fy A00;

                            {
                                this.A00 = new C08570Fy(absolutePath, 1024, true, true);
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cqi(String str, String str2, String str3, String str4) throws ErrnoException, InterruptedIOException {
                                this.A00.A08(str3, str4, str, str2, (byte) 2);
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cqj(CharSequence charSequence, String str, String str2, String str3) throws ErrnoException, InterruptedIOException {
                                this.A00.A08(charSequence, str2, str, str3, (byte) 16);
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cqk(CharSequence charSequence, CharSequence charSequence2, String str, String str2, int i, int i2) throws ErrnoException, InterruptedIOException {
                                C08570Fy c08570Fy = this.A00;
                                byte b = (byte) i2;
                                if (c08570Fy.A00 != null) {
                                    byte[] bArr = c08570Fy.A02;
                                    bArr[0] = 15;
                                    int length = ((bArr.length - 10) / 4) - 1;
                                    int i3 = length >= 0 ? length : 0;
                                    int iA01 = C08570Fy.A01(charSequence2, bArr, C08570Fy.A04(bArr, i, C08570Fy.A01(charSequence, bArr, C08570Fy.A01(str, bArr, 1, i3), i3)), i3);
                                    bArr[iA01] = b;
                                    try {
                                        Os.write(c08570Fy.A00, bArr, 0, C08570Fy.A00(c08570Fy, C08570Fy.A01(str2, bArr, iA01 + 1, i3)));
                                    } catch (ErrnoException | InterruptedIOException unused) {
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cql(String str, String str2, String str3) throws ErrnoException, InterruptedIOException {
                                C08570Fy c08570Fy = this.A00;
                                if (c08570Fy.A00 != null) {
                                    byte[] bArr = c08570Fy.A02;
                                    bArr[0] = 1;
                                    int length = ((bArr.length - 5) / 3) - 1;
                                    int i = length >= 0 ? length : 0;
                                    try {
                                        Os.write(c08570Fy.A00, bArr, 0, C08570Fy.A00(c08570Fy, C08570Fy.A01(str2, bArr, C08570Fy.A01(str3, bArr, C08570Fy.A01(str, bArr, 1, i), i), i)));
                                    } catch (ErrnoException | InterruptedIOException unused) {
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cqm(CharSequence charSequence, String str, String str2, String str3) throws ErrnoException, InterruptedIOException {
                                this.A00.A08(str3, charSequence, str, str2, (byte) 3);
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cqn(CharSequence charSequence, String str, String str2, long j) throws ErrnoException, InterruptedIOException {
                                C08570Fy c08570Fy = this.A00;
                                if (c08570Fy.A00 != null) {
                                    byte[] bArr = c08570Fy.A02;
                                    bArr[0] = 17;
                                    int length = ((bArr.length - 13) / 2) - 1;
                                    int i = length >= 0 ? length : 0;
                                    try {
                                        Os.write(c08570Fy.A00, bArr, 0, C08570Fy.A00(c08570Fy, C08570Fy.A01(str2, bArr, C08570Fy.A05(bArr, C08570Fy.A01(charSequence, bArr, C08570Fy.A01(str, bArr, 1, i), i), j), -1)));
                                    } catch (ErrnoException | InterruptedIOException unused) {
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC93424Zc
                            public void Cqy(String str, long j, long j2, long j3, long j4) throws ErrnoException, InterruptedIOException {
                                C08570Fy c08570Fy = this.A00;
                                if (c08570Fy.A00 != null) {
                                    byte[] bArr = c08570Fy.A02;
                                    bArr[0] = DalvikInternals.IOPRIO_CLASS_SHIFT;
                                    int length = ((bArr.length - 37) / 1) - 1;
                                    try {
                                        Os.write(c08570Fy.A00, bArr, 0, C08570Fy.A00(c08570Fy, C08570Fy.A05(bArr, C08570Fy.A05(bArr, C08570Fy.A05(bArr, C08570Fy.A05(bArr, C08570Fy.A01(str, bArr, 1, length >= 0 ? length : 0), j), j2), j3), j4)));
                                    } catch (ErrnoException | InterruptedIOException unused) {
                                    }
                                }
                            }
                        };
                    } else {
                        interfaceC93424Zc = c80403oH;
                    }
                    File file = new File(c0v3.A03(c0v3.A07), "mdump_events.bin");
                    if (file.exists() && file.canRead()) {
                        long length = file.length();
                        if (length <= 1048576 && length >= 1) {
                            int i = (int) length;
                            byte[] bArr = new byte[i];
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file);
                                int i2 = 0;
                                do {
                                    try {
                                        int i3 = fileInputStream.read(bArr, i2, i);
                                        if (i3 <= 0) {
                                            if (i3 == -1) {
                                                break;
                                            }
                                        } else {
                                            i2 += i3;
                                            i -= i3;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable th2) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        }
                                        throw th;
                                    }
                                } while (i > 0);
                                fileInputStream.close();
                                c80403oH.A00 = true;
                                if (bArr[0] == -1) {
                                    jA06 = C08570Fy.A06(bArr, 1);
                                    iA02 = 9;
                                } else {
                                    jA06 = 0;
                                    iA02 = 0;
                                }
                                StringBuilder sb = new StringBuilder();
                                while (iA02 < i) {
                                    int i4 = iA02 + 1;
                                    byte b = bArr[iA02];
                                    sb.delete(0, sb.length());
                                    switch (b) {
                                        case 1:
                                            C4T3 c4t3A004 = A00(sb, bArr, i4);
                                            if (!c4t3A004.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                iA02 = C08570Fy.A02(sb, bArr, c4t3A004.A00);
                                                String string5 = sb.length() > 0 ? sb.toString() : null;
                                                if (jA06 > 0) {
                                                    jA033 = jA06 + C08570Fy.A03(bArr, iA02);
                                                    iA02 += 4;
                                                } else {
                                                    jA033 = 0;
                                                }
                                                String str = c4t3A004.A01;
                                                String str2 = c4t3A004.A02;
                                                EventBuilder eventBuilderA01 = C80403oH.A01(c80403oH, str, "dump_requested", jA033);
                                                eventBuilderA01.annotate("asl_session_id", str2);
                                                if (string5 != null) {
                                                    eventBuilderA01.annotate("cause_details", string5);
                                                }
                                                eventBuilderA01.report();
                                                break;
                                            }
                                        case 2:
                                            C4T3 c4t3A005 = A00(sb, bArr, i4);
                                            if (!c4t3A005.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int iA022 = C08570Fy.A02(sb, bArr, c4t3A005.A00);
                                                if (sb.length() > 0) {
                                                    string3 = sb.toString();
                                                    sb.delete(0, sb.length());
                                                } else {
                                                    string3 = null;
                                                }
                                                iA02 = C08570Fy.A02(sb, bArr, iA022);
                                                String string6 = sb.toString();
                                                if (jA06 > 0) {
                                                    jA034 = jA06 + C08570Fy.A03(bArr, iA02);
                                                    iA02 += 4;
                                                } else {
                                                    jA034 = 0;
                                                }
                                                String str3 = c4t3A005.A01;
                                                String str4 = c4t3A005.A02;
                                                EventBuilder eventBuilderA012 = C80403oH.A01(c80403oH, str3, "dump_declined", jA034);
                                                if (str4 != null) {
                                                    eventBuilderA012.annotate("asl_session_id", str4);
                                                }
                                                eventBuilderA012.annotate("reason", string6);
                                                if (string3 != null) {
                                                    eventBuilderA012.annotate("cause_details", string3);
                                                }
                                                eventBuilderA012.report();
                                                break;
                                            }
                                        case 3:
                                            C4T3 c4t3A006 = A00(sb, bArr, i4);
                                            if (!c4t3A006.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int iA023 = C08570Fy.A02(sb, bArr, c4t3A006.A00);
                                                if (sb.length() > 0) {
                                                    string4 = sb.toString();
                                                    sb.delete(0, sb.length());
                                                } else {
                                                    string4 = null;
                                                }
                                                iA02 = C08570Fy.A02(sb, bArr, iA023);
                                                String string7 = sb.toString();
                                                if (jA06 > 0) {
                                                    jA035 = jA06 + C08570Fy.A03(bArr, iA02);
                                                    iA02 += 4;
                                                } else {
                                                    jA035 = 0;
                                                }
                                                String str5 = c4t3A006.A01;
                                                String str6 = c4t3A006.A02;
                                                EventBuilder eventBuilderA013 = C80403oH.A01(c80403oH, str5, "dump_started", jA035);
                                                eventBuilderA013.annotate("hprof_id", string7.toString());
                                                eventBuilderA013.annotate("asl_session_id", str6);
                                                if (string4 != null) {
                                                    eventBuilderA013.annotate("cause_details", string4);
                                                }
                                                eventBuilderA013.report();
                                                break;
                                            }
                                        case 4:
                                            z2 = false;
                                            c4t3A00 = A00(sb, bArr, i4);
                                            if (!c4t3A00.A00()) {
                                                int i5 = c4t3A00.A00;
                                                int iA03 = C08570Fy.A03(bArr, i5);
                                                int iA024 = C08570Fy.A02(sb, bArr, i5 + 4);
                                                String string8 = null;
                                                if (sb.length() > 0) {
                                                    string = sb.toString();
                                                    sb.delete(0, sb.length());
                                                } else {
                                                    string = null;
                                                }
                                                iA02 = iA024 + 1;
                                                byte b2 = bArr[iA024];
                                                if (z2) {
                                                    iA02 = C08570Fy.A02(sb, bArr, iA02);
                                                    if (sb.length() > 0) {
                                                        string8 = sb.toString();
                                                        sb.delete(0, sb.length());
                                                    }
                                                }
                                                if (jA06 > 0) {
                                                    jA03 = jA06 + C08570Fy.A03(bArr, iA02);
                                                    iA02 += 4;
                                                } else {
                                                    jA03 = 0;
                                                }
                                                c80403oH.A04(c4t3A00.A02, c4t3A00.A01, string, string8, iA03, b2, jA03);
                                                break;
                                            } else {
                                                iA02 = i;
                                                break;
                                            }
                                        case 5:
                                            z3 = false;
                                            c4t3A002 = A00(sb, bArr, i4);
                                            if (!c4t3A002.A00()) {
                                                iA02 = C08570Fy.A02(sb, bArr, c4t3A002.A00);
                                                String string9 = null;
                                                if (sb.length() > 0) {
                                                    string2 = sb.toString();
                                                    sb.delete(0, sb.length());
                                                } else {
                                                    string2 = null;
                                                }
                                                if (z3) {
                                                    iA02 = C08570Fy.A02(sb, bArr, iA02);
                                                    if (sb.length() > 0) {
                                                        string9 = sb.toString();
                                                        sb.delete(0, sb.length());
                                                    }
                                                }
                                                if (jA06 > 0) {
                                                    jA032 = C08570Fy.A03(bArr, iA02) + jA06;
                                                    iA02 += 4;
                                                } else {
                                                    jA032 = 0;
                                                }
                                                c80403oH.A05(c4t3A002.A02, c4t3A002.A01, string2, string9, jA032);
                                                break;
                                            } else {
                                                iA02 = i;
                                                break;
                                            }
                                        case 6:
                                        case 14:
                                            z4 = false;
                                            boolean z5 = b == 14;
                                            c4t3A003 = A00(sb, bArr, i4);
                                            if (!c4t3A003.A00()) {
                                                iA02 = c4t3A003.A00;
                                                long jA036 = 0;
                                                if (z5) {
                                                    jA062 = C08570Fy.A06(bArr, iA02);
                                                    iA02 += 8;
                                                } else {
                                                    jA062 = 0;
                                                }
                                                String string10 = null;
                                                if (z4) {
                                                    iA02 = C08570Fy.A02(sb, bArr, iA02);
                                                    if (sb.length() > 0) {
                                                        string10 = sb.toString();
                                                        sb.delete(0, sb.length());
                                                    }
                                                }
                                                if (jA06 > 0) {
                                                    jA036 = jA06 + C08570Fy.A03(bArr, iA02);
                                                    iA02 += 4;
                                                }
                                                c80403oH.A03(c4t3A003.A02, c4t3A003.A01, string10, jA036, jA062);
                                                break;
                                            } else {
                                                iA02 = i;
                                                break;
                                            }
                                        case 7:
                                            C4T3 c4t3A007 = A00(sb, bArr, i4);
                                            if (!c4t3A007.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int i6 = c4t3A007.A00;
                                                iA02 = i6 + 1;
                                                EventBuilder eventBuilderA00 = C80403oH.A00(c80403oH, c4t3A007.A02, c4t3A007.A01, "upload_attempted", bArr[i6]);
                                                eventBuilderA00.annotate("file_size", 0L);
                                                eventBuilderA00.annotate("is_compressed", false);
                                                eventBuilderA00.annotate(AbstractC93724aA.A00(1453), 0);
                                                eventBuilderA00.annotate(AbstractC93724aA.A00(1085), 0);
                                                eventBuilderA00.report();
                                                break;
                                            }
                                        case 8:
                                            C4T3 c4t3A008 = A00(sb, bArr, i4);
                                            if (!c4t3A008.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int i7 = c4t3A008.A00;
                                                iA02 = i7 + 1;
                                                EventBuilder eventBuilderA002 = C80403oH.A00(c80403oH, c4t3A008.A02, c4t3A008.A01, AbstractC93724aA.A00(1675), bArr[i7]);
                                                eventBuilderA002.annotate("file_size", 0L);
                                                eventBuilderA002.report();
                                                break;
                                            }
                                        case 9:
                                            C4T3 c4t3A009 = A00(sb, bArr, i4);
                                            if (!c4t3A009.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int i8 = c4t3A009.A00;
                                                iA02 = i8 + 1;
                                                EventBuilder eventBuilderA003 = C80403oH.A00(c80403oH, c4t3A009.A02, c4t3A009.A01, "compression_succeeded", bArr[i8]);
                                                eventBuilderA003.annotate("original_file_size", 0L);
                                                eventBuilderA003.annotate("compressed_file_size", 0L);
                                                eventBuilderA003.annotate("time_to_compress_ms", 0);
                                                eventBuilderA003.annotate(TraceFieldType.CompressionType, 0);
                                                eventBuilderA003.annotate("compression_level", 0);
                                                eventBuilderA003.annotate("java_memory_estimate_bytes", 0L);
                                                eventBuilderA003.report();
                                                break;
                                            }
                                        case 10:
                                            C4T3 c4t3A0010 = A00(sb, bArr, i4);
                                            if (!c4t3A0010.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int i9 = c4t3A0010.A00;
                                                iA02 = i9 + 1;
                                                c80403oH.A02(c4t3A0010.A02, c4t3A0010.A01, "", bArr[i9], 0, 0, 0, 0L);
                                                break;
                                            }
                                        case 11:
                                            C4T3 c4t3A0011 = A00(sb, bArr, i4);
                                            if (!c4t3A0011.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int i10 = c4t3A0011.A00;
                                                iA02 = i10 + 1;
                                                EventBuilder eventBuilderA004 = C80403oH.A00(c80403oH, c4t3A0011.A02, c4t3A0011.A01, "upload_succeeded", bArr[i10]);
                                                eventBuilderA004.annotate("file_size", 0L);
                                                eventBuilderA004.report();
                                                break;
                                            }
                                        case 12:
                                            C4T3 c4t3A0012 = A00(sb, bArr, i4);
                                            if (!c4t3A0012.A00()) {
                                                iA02 = i;
                                                break;
                                            } else {
                                                int i11 = c4t3A0012.A00;
                                                byte b3 = bArr[i11];
                                                iA02 = C08570Fy.A02(sb, bArr, i11 + 1);
                                                String string11 = sb.length() > 0 ? sb.toString() : null;
                                                EventBuilder eventBuilderA005 = C80403oH.A00(c80403oH, c4t3A0012.A02, c4t3A0012.A01, AbstractC50862Ofx.A00(21), b3);
                                                eventBuilderA005.annotate("file_size", 0L);
                                                if (string11 != null) {
                                                    eventBuilderA005.annotate("reason", string11);
                                                }
                                                eventBuilderA005.report();
                                                break;
                                            }
                                        case 13:
                                            int iA025 = C08570Fy.A02(sb, bArr, i4);
                                            String string12 = sb.length() > 0 ? sb.toString() : null;
                                            long jA063 = C08570Fy.A06(bArr, iA025);
                                            int i12 = iA025 + 8;
                                            long jA064 = C08570Fy.A06(bArr, i12);
                                            int i13 = i12 + 8;
                                            long jA065 = C08570Fy.A06(bArr, i13);
                                            int i14 = i13 + 8;
                                            long jA066 = C08570Fy.A06(bArr, i14);
                                            iA02 = i14 + 8;
                                            if (jA06 > 0) {
                                                iA02 += 4;
                                            }
                                            if (string12 == null) {
                                                break;
                                            } else {
                                                c80403oH.Cqy(string12, jA063, jA064, jA065, jA066);
                                                break;
                                            }
                                        case 15:
                                            z2 = true;
                                            c4t3A00 = A00(sb, bArr, i4);
                                            if (!c4t3A00.A00()) {
                                            }
                                            break;
                                        case 16:
                                            z3 = true;
                                            c4t3A002 = A00(sb, bArr, i4);
                                            if (!c4t3A002.A00()) {
                                            }
                                            break;
                                        case 17:
                                            z4 = true;
                                            c4t3A003 = A00(sb, bArr, i4);
                                            if (!c4t3A003.A00()) {
                                            }
                                            break;
                                        default:
                                            iA02 = i;
                                            break;
                                    }
                                }
                                c80403oH.A00 = false;
                            } catch (IOException unused) {
                            }
                        }
                    }
                } else {
                    interfaceC93424Zc = c80403oH;
                }
                final int i15 = 0;
                C91054Mw c91054Mw = new C91054Mw(fbUserSessionA02, this, 0);
                final int i16 = 5;
                C90884Ma c90884Ma = new C90884Ma(this, 5);
                c90884Ma.get();
                final int i17 = 4;
                InterfaceC12750aj interfaceC12750aj = new InterfaceC12750aj(i17) { // from class: X.2uq

                    /* renamed from: $t */
                    public final int f250$t;

                    {
                        this.f250$t = i17;
                    }

                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        String str7;
                        String str8;
                        switch (this.f250$t) {
                            case 0:
                                return new C3DB();
                            case 1:
                                C21660s1 c21660s12 = C19510oB.A04;
                                if (c21660s12 != null) {
                                    str8 = c21660s12.A05;
                                    if (str8 == null) {
                                        str8 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str8 = null;
                                }
                                C118545i7 c118545i7 = new C118545i7();
                                c118545i7.A01 = str8;
                                c118545i7.A00 = 1;
                                return c118545i7;
                            case 2:
                                C21660s1 c21660s13 = C19510oB.A04;
                                if (c21660s13 != null) {
                                    str7 = c21660s13.A05;
                                    if (str7 == null) {
                                        str7 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str7 = null;
                                }
                                return new C55422dn(str7);
                            case 3:
                                return AbstractC19550oF.A03().get("fb.report_source");
                            case 4:
                                C21660s1 c21660s14 = C19510oB.A04;
                                if (c21660s14 == null) {
                                    return "";
                                }
                                String str9 = c21660s14.A05;
                                return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                            case 5:
                                return new C4W0();
                            default:
                                return null;
                        }
                    }
                };
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476324245L)) {
                    z = true;
                    if (!EndToEnd.A05()) {
                    }
                    C90884Ma c90884Ma2 = new C90884Ma(this, 4);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 65552));
                    final int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452636406L);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 65552));
                    final int iAxI2 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452701943L);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 65552));
                    final int iAxI3 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452898553L);
                    InterfaceC12750aj interfaceC12750aj2 = new InterfaceC12750aj() { // from class: X.3oL
                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            FBMemoryManager fBMemoryManager = this.A03;
                            int i18 = iAxI;
                            int i19 = iAxI2;
                            int i20 = iAxI3;
                            boolean z6 = z;
                            C117945gg c117945gg = (C117945gg) fBMemoryManager.A0G.get();
                            Executor executor = (Executor) fBMemoryManager.A01.get();
                            C0M4 c0m42 = fBMemoryManager.A0D;
                            String str7 = c0m42.get() != null ? ((C17890lF) c0m42.get()).A00 : "";
                            C0M4 c0m43 = fBMemoryManager.A05;
                            c0m43.get();
                            c0m43.get();
                            String str8 = str7 != null ? str7 : "";
                            String strValueOf = String.valueOf(Runtime.getRuntime().maxMemory() / 1048576);
                            C117955gh c117955gh = new C117955gh();
                            c117955gh.A00 = "256002347743983";
                            c117955gh.A01 = "orca-prod";
                            c117955gh.A03 = str8;
                            if (strValueOf != null) {
                                c117955gh.A02 = strValueOf;
                                return new C117965gi((Application) fBMemoryManager.A00, c117955gh, c117945gg, executor, i18, i19, i20, z6);
                            }
                            C0OO.A00(strValueOf);
                            throw C0RU.createAndThrow();
                        }
                    };
                    final int i18 = 1;
                    InterfaceC12750aj interfaceC12750aj3 = new InterfaceC12750aj(this, i18) { // from class: X.4Mm

                        /* renamed from: $t */
                        public final int f355$t;
                        public final Object A00;

                        {
                            this.f355$t = i18;
                            this.A00 = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            C106724zn c106724zn;
                            int i19 = this.f355$t;
                            FBMemoryManager fBMemoryManager = (FBMemoryManager) this.A00;
                            if (i19 != 0) {
                                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) fBMemoryManager.A0F.get();
                                final C4SZ c4sz = new C4SZ();
                                C55402dl c55402dl = new C55402dl(new C4HX() { // from class: X.4W6
                                    @Override // p000X.C4HX
                                    public void CBW(Collection collection) {
                                        List<C4Z8> list;
                                        C80473oP c80473oPA00 = C80473oP.A00();
                                        synchronized (c80473oPA00) {
                                            List list2 = c80473oPA00.A0G;
                                            if (c80473oPA00.A07 == null) {
                                                AbstractC11170Te.A02("MemoryManager.getMemoryLeakListeners", 314540183);
                                                c80473oPA00.A07 = AnonymousClass001.A0u(list2.size());
                                                Iterator it = list2.iterator();
                                                while (it.hasNext()) {
                                                    c80473oPA00.A07.add((C4Z8) ((InterfaceC12750aj) it.next()).get());
                                                }
                                                AbstractC11170Te.A00(1490351465);
                                            }
                                            list = c80473oPA00.A07;
                                        }
                                        for (C4Z8 c4z8 : list) {
                                            if (c4z8.isEnabled()) {
                                                c4z8.CBV(collection);
                                            }
                                        }
                                        if (C80543oW.A00()) {
                                            C55402dl c55402dl2 = c4sz.A00;
                                            synchronized (c55402dl2) {
                                                c55402dl2.A02.clear();
                                            }
                                        }
                                    }

                                    @Override // p000X.C4HX
                                    public void CHf() {
                                    }
                                }, scheduledExecutorService);
                                c4sz.A00 = c55402dl;
                                if (C80543oW.A00()) {
                                    TimeUnit timeUnit = TimeUnit.SECONDS;
                                    synchronized (c55402dl) {
                                        c55402dl.A03 = c55402dl.A06.scheduleAtFixedRate(c55402dl.A05, 30L, 30L, timeUnit);
                                    }
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c106724zn = c4sz;
                            } else {
                                Object obj = fBMemoryManager.A04.get();
                                C106724zn c106724zn2 = C106704zl.A08;
                                c106724zn = c106724zn2;
                                if (c106724zn2 == null) {
                                    FbUserSession fbUserSessionA01 = C1BN.A01();
                                    C44858L8u c44858L8u = new C44858L8u(fbUserSessionA01, obj, 4);
                                    C44858L8u c44858L8u2 = new C44858L8u(fbUserSessionA01, obj, 5);
                                    C44818L6z c44818L6z = new C44818L6z(obj, 14);
                                    C106724zn c106724zn3 = new C106724zn();
                                    c106724zn3.A04 = c44858L8u;
                                    c106724zn3.A03 = c44858L8u2;
                                    c106724zn3.A05 = c44818L6z;
                                    C106704zl.A08 = c106724zn3;
                                    return c106724zn3;
                                }
                            }
                            return c106724zn;
                        }
                    };
                    C90884Ma c90884Ma3 = new C90884Ma(this, 8);
                    C90884Ma c90884Ma4 = new C90884Ma(fbUserSessionA02, 7);
                    C90884Ma c90884Ma5 = new C90884Ma(this, 11);
                    C90884Ma c90884Ma6 = new C90884Ma(this, 9);
                    InterfaceC12750aj interfaceC12750aj4 = new InterfaceC12750aj() { // from class: X.3oM
                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            boolean zA00 = ((C80533oV) this.A00.A08.get()).A00();
                            C80543oW c80543oW = new C80543oW();
                            c80543oW.A00 = zA00;
                            return c80543oW;
                        }
                    };
                    InterfaceC12750aj interfaceC12750aj5 = new InterfaceC12750aj(this, i15) { // from class: X.4Mm

                        /* renamed from: $t */
                        public final int f355$t;
                        public final Object A00;

                        {
                            this.f355$t = i15;
                            this.A00 = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            C106724zn c106724zn;
                            int i19 = this.f355$t;
                            FBMemoryManager fBMemoryManager = (FBMemoryManager) this.A00;
                            if (i19 != 0) {
                                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) fBMemoryManager.A0F.get();
                                final C4SZ c4sz = new C4SZ();
                                C55402dl c55402dl = new C55402dl(new C4HX() { // from class: X.4W6
                                    @Override // p000X.C4HX
                                    public void CBW(Collection collection) {
                                        List<C4Z8> list;
                                        C80473oP c80473oPA00 = C80473oP.A00();
                                        synchronized (c80473oPA00) {
                                            List list2 = c80473oPA00.A0G;
                                            if (c80473oPA00.A07 == null) {
                                                AbstractC11170Te.A02("MemoryManager.getMemoryLeakListeners", 314540183);
                                                c80473oPA00.A07 = AnonymousClass001.A0u(list2.size());
                                                Iterator it = list2.iterator();
                                                while (it.hasNext()) {
                                                    c80473oPA00.A07.add((C4Z8) ((InterfaceC12750aj) it.next()).get());
                                                }
                                                AbstractC11170Te.A00(1490351465);
                                            }
                                            list = c80473oPA00.A07;
                                        }
                                        for (C4Z8 c4z8 : list) {
                                            if (c4z8.isEnabled()) {
                                                c4z8.CBV(collection);
                                            }
                                        }
                                        if (C80543oW.A00()) {
                                            C55402dl c55402dl2 = c4sz.A00;
                                            synchronized (c55402dl2) {
                                                c55402dl2.A02.clear();
                                            }
                                        }
                                    }

                                    @Override // p000X.C4HX
                                    public void CHf() {
                                    }
                                }, scheduledExecutorService);
                                c4sz.A00 = c55402dl;
                                if (C80543oW.A00()) {
                                    TimeUnit timeUnit = TimeUnit.SECONDS;
                                    synchronized (c55402dl) {
                                        c55402dl.A03 = c55402dl.A06.scheduleAtFixedRate(c55402dl.A05, 30L, 30L, timeUnit);
                                    }
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c106724zn = c4sz;
                            } else {
                                Object obj = fBMemoryManager.A04.get();
                                C106724zn c106724zn2 = C106704zl.A08;
                                c106724zn = c106724zn2;
                                if (c106724zn2 == null) {
                                    FbUserSession fbUserSessionA01 = C1BN.A01();
                                    C44858L8u c44858L8u = new C44858L8u(fbUserSessionA01, obj, 4);
                                    C44858L8u c44858L8u2 = new C44858L8u(fbUserSessionA01, obj, 5);
                                    C44818L6z c44818L6z = new C44818L6z(obj, 14);
                                    C106724zn c106724zn3 = new C106724zn();
                                    c106724zn3.A04 = c44858L8u;
                                    c106724zn3.A03 = c44858L8u2;
                                    c106724zn3.A05 = c44818L6z;
                                    C106704zl.A08 = c106724zn3;
                                    return c106724zn3;
                                }
                            }
                            return c106724zn;
                        }
                    };
                    InterfaceC12750aj interfaceC12750aj6 = new InterfaceC12750aj(i16) { // from class: X.2uq

                        /* renamed from: $t */
                        public final int f250$t;

                        {
                            this.f250$t = i16;
                        }

                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            String str7;
                            String str8;
                            switch (this.f250$t) {
                                case 0:
                                    return new C3DB();
                                case 1:
                                    C21660s1 c21660s12 = C19510oB.A04;
                                    if (c21660s12 != null) {
                                        str8 = c21660s12.A05;
                                        if (str8 == null) {
                                            str8 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    C118545i7 c118545i7 = new C118545i7();
                                    c118545i7.A01 = str8;
                                    c118545i7.A00 = 1;
                                    return c118545i7;
                                case 2:
                                    C21660s1 c21660s13 = C19510oB.A04;
                                    if (c21660s13 != null) {
                                        str7 = c21660s13.A05;
                                        if (str7 == null) {
                                            str7 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    return new C55422dn(str7);
                                case 3:
                                    return AbstractC19550oF.A03().get("fb.report_source");
                                case 4:
                                    C21660s1 c21660s14 = C19510oB.A04;
                                    if (c21660s14 == null) {
                                        return "";
                                    }
                                    String str9 = c21660s14.A05;
                                    return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                                case 5:
                                    return new C4W0();
                                default:
                                    return null;
                            }
                        }
                    };
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(interfaceC12750aj6);
                    final int i19 = 2;
                    arrayList.add(new InterfaceC12750aj(i19) { // from class: X.2uq

                        /* renamed from: $t */
                        public final int f250$t;

                        {
                            this.f250$t = i19;
                        }

                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            String str7;
                            String str8;
                            switch (this.f250$t) {
                                case 0:
                                    return new C3DB();
                                case 1:
                                    C21660s1 c21660s12 = C19510oB.A04;
                                    if (c21660s12 != null) {
                                        str8 = c21660s12.A05;
                                        if (str8 == null) {
                                            str8 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    C118545i7 c118545i7 = new C118545i7();
                                    c118545i7.A01 = str8;
                                    c118545i7.A00 = 1;
                                    return c118545i7;
                                case 2:
                                    C21660s1 c21660s13 = C19510oB.A04;
                                    if (c21660s13 != null) {
                                        str7 = c21660s13.A05;
                                        if (str7 == null) {
                                            str7 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    return new C55422dn(str7);
                                case 3:
                                    return AbstractC19550oF.A03().get("fb.report_source");
                                case 4:
                                    C21660s1 c21660s14 = C19510oB.A04;
                                    if (c21660s14 == null) {
                                        return "";
                                    }
                                    String str9 = c21660s14.A05;
                                    return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                                case 5:
                                    return new C4W0();
                                default:
                                    return null;
                            }
                        }
                    });
                    C90884Ma c90884Ma7 = new C90884Ma(this, 6);
                    C90884Ma c90884Ma8 = new C90884Ma(this, 10);
                    InterfaceC12750aj interfaceC12750aj7 = new InterfaceC12750aj(i18) { // from class: X.2uq

                        /* renamed from: $t */
                        public final int f250$t;

                        {
                            this.f250$t = i18;
                        }

                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            String str7;
                            String str8;
                            switch (this.f250$t) {
                                case 0:
                                    return new C3DB();
                                case 1:
                                    C21660s1 c21660s12 = C19510oB.A04;
                                    if (c21660s12 != null) {
                                        str8 = c21660s12.A05;
                                        if (str8 == null) {
                                            str8 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    C118545i7 c118545i7 = new C118545i7();
                                    c118545i7.A01 = str8;
                                    c118545i7.A00 = 1;
                                    return c118545i7;
                                case 2:
                                    C21660s1 c21660s13 = C19510oB.A04;
                                    if (c21660s13 != null) {
                                        str7 = c21660s13.A05;
                                        if (str7 == null) {
                                            str7 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    return new C55422dn(str7);
                                case 3:
                                    return AbstractC19550oF.A03().get("fb.report_source");
                                case 4:
                                    C21660s1 c21660s14 = C19510oB.A04;
                                    if (c21660s14 == null) {
                                        return "";
                                    }
                                    String str9 = c21660s14.A05;
                                    return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                                case 5:
                                    return new C4W0();
                                default:
                                    return null;
                            }
                        }
                    };
                    InterfaceC12750aj interfaceC12750aj8 = new InterfaceC12750aj(i15) { // from class: X.2uq

                        /* renamed from: $t */
                        public final int f250$t;

                        {
                            this.f250$t = i15;
                        }

                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            String str7;
                            String str8;
                            switch (this.f250$t) {
                                case 0:
                                    return new C3DB();
                                case 1:
                                    C21660s1 c21660s12 = C19510oB.A04;
                                    if (c21660s12 != null) {
                                        str8 = c21660s12.A05;
                                        if (str8 == null) {
                                            str8 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    C118545i7 c118545i7 = new C118545i7();
                                    c118545i7.A01 = str8;
                                    c118545i7.A00 = 1;
                                    return c118545i7;
                                case 2:
                                    C21660s1 c21660s13 = C19510oB.A04;
                                    if (c21660s13 != null) {
                                        str7 = c21660s13.A05;
                                        if (str7 == null) {
                                            str7 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    return new C55422dn(str7);
                                case 3:
                                    return AbstractC19550oF.A03().get("fb.report_source");
                                case 4:
                                    C21660s1 c21660s14 = C19510oB.A04;
                                    if (c21660s14 == null) {
                                        return "";
                                    }
                                    String str9 = c21660s14.A05;
                                    return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                                case 5:
                                    return new C4W0();
                                default:
                                    return null;
                            }
                        }
                    };
                    InterfaceC12750aj interfaceC12750aj9 = new InterfaceC12750aj() { // from class: X.3oN
                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            return new HeapSanitizer();
                        }
                    };
                    C90884Ma c90884Ma9 = new C90884Ma(this, 12);
                    final int i20 = 3;
                    InterfaceC12750aj interfaceC12750aj10 = new InterfaceC12750aj(i20) { // from class: X.2uq

                        /* renamed from: $t */
                        public final int f250$t;

                        {
                            this.f250$t = i20;
                        }

                        @Override // p000X.InterfaceC12750aj
                        public final Object get() {
                            String str7;
                            String str8;
                            switch (this.f250$t) {
                                case 0:
                                    return new C3DB();
                                case 1:
                                    C21660s1 c21660s12 = C19510oB.A04;
                                    if (c21660s12 != null) {
                                        str8 = c21660s12.A05;
                                        if (str8 == null) {
                                            str8 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    C118545i7 c118545i7 = new C118545i7();
                                    c118545i7.A01 = str8;
                                    c118545i7.A00 = 1;
                                    return c118545i7;
                                case 2:
                                    C21660s1 c21660s13 = C19510oB.A04;
                                    if (c21660s13 != null) {
                                        str7 = c21660s13.A05;
                                        if (str7 == null) {
                                            str7 = XplatRemoteAsset.UNKNOWN;
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    return new C55422dn(str7);
                                case 3:
                                    return AbstractC19550oF.A03().get("fb.report_source");
                                case 4:
                                    C21660s1 c21660s14 = C19510oB.A04;
                                    if (c21660s14 == null) {
                                        return "";
                                    }
                                    String str9 = c21660s14.A05;
                                    return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                                case 5:
                                    return new C4W0();
                                default:
                                    return null;
                            }
                        }
                    };
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
                    String str7 = (String) interfaceC12750aj.get();
                    C0M4 c0m42 = this.A07;
                    c0m42.get();
                    File fileA02 = (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476127636L) || c0v3 == null) ? null : c0v3.A02();
                    c0m42.get();
                    A0K = new C80473oP(!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156884688969613L) ? new NativeHeapDumper(lightweightQuickPerformanceLogger, str7, fileA02) : new C92744Vz(), interfaceC93424Zc, c80403oH, c80403oH, c80413oI, arrayList, c90884Ma5, interfaceC12750aj, c90884Ma2, interfaceC12750aj9, interfaceC12750aj3, interfaceC12750aj7, c90884Ma8, c90884Ma6, c91054Mw, c90884Ma3, interfaceC12750aj4, c90884Ma, c90884Ma7, interfaceC12750aj5, interfaceC12750aj2, interfaceC12750aj10, c90884Ma9, interfaceC12750aj8, c90884Ma4);
                    C80473oP.A0a = A0K;
                    c80593ob = (C80593ob) this.A0I.get();
                    boolean z6 = A0J;
                    synchronized (c80593ob) {
                        try {
                            final C80473oP c80473oPA00 = C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00();
                            C0M4 c0m43 = c80593ob.A04;
                            c0m43.get();
                            if (C33991dA.A00() || z6) {
                                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                c0m43.get();
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875473309571L)) {
                                    C80613od c80613od = c80593ob.A02;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    C0M4 c0m44 = c80613od.A00.A05;
                                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m44.get();
                                    C28051Cd c28051Cd = C80593ob.A08;
                                    long jMax = Math.max(60000L, fbSharedPreferences.AxM(c28051Cd, 86400000 + jCurrentTimeMillis) - jCurrentTimeMillis);
                                    C48c c48cA0V = C18P.A0V(c0m44);
                                    c48cA0V.CkB(c28051Cd, jCurrentTimeMillis + jMax);
                                    c48cA0V.commit();
                                    c80593ob.A06.scheduleWithFixedDelay(c80593ob.A03, jMax, 86400000L, TimeUnit.MILLISECONDS);
                                }
                                C80593ob.A00(c80593ob);
                                synchronized (c80473oPA00) {
                                    if (c80473oPA00.A01 == null) {
                                        AbstractC11170Te.A02("MemoryManager.getDumperScheduler", 1871427592);
                                        c80473oPA00.A01 = (C80503oS) c80473oPA00.A0I.get();
                                        AbstractC11170Te.A00(-581792140);
                                    }
                                    c80503oS = c80473oPA00.A01;
                                }
                                c80503oS.A00("Daily");
                            } else {
                                new Thread() { // from class: X.4YN
                                    public static final String __redex_internal_original_name = "DailyMemoryDumpScheduler$2";

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super("MemoryDumpCleaner");
                                    }

                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                        C80473oP c80473oP = c80473oPA00;
                                        AbstractC80573oZ.A00(c80473oP.A02().A0C, false);
                                        c80473oP.A04().ANb();
                                    }
                                }.start();
                            }
                            c80593ob.A01 = true;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    c0m42.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476389782L)) {
                        final LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) c0m4.get();
                        Object obj = new Object(lightweightQuickPerformanceLogger2) { // from class: X.0kc
                            public final LightweightQuickPerformanceLogger A00;

                            {
                                C24750yX.A0G(lightweightQuickPerformanceLogger2, 1);
                                this.A00 = lightweightQuickPerformanceLogger2;
                            }
                        };
                        synchronized (C0G1.A00) {
                            try {
                                C0G1.A01.add(obj);
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                    c0m42.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476651928L) && (c21660s1 = C19510oB.A04) != null) {
                        c21660s1.A0B = new InterfaceC19420o2() { // from class: X.5PV
                            public boolean A00 = false;

                            private synchronized void A00() {
                                if (!this.A00) {
                                    C80473oP.A00().A02().A06("ANR", null, 0);
                                    this.A00 = true;
                                }
                            }

                            @Override // p000X.InterfaceC19420o2
                            public void CMV() {
                                A00();
                            }

                            @Override // p000X.InterfaceC19420o2
                            public void CMW() {
                            }

                            @Override // p000X.InterfaceC19420o2
                            public void CUY() {
                                A00();
                            }

                            @Override // p000X.InterfaceC19420o2
                            public void CUZ() {
                            }
                        };
                    }
                }
                z = false;
                C90884Ma c90884Ma22 = new C90884Ma(this, 4);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 65552));
                final int iAxI4 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452636406L);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 65552));
                final int iAxI22 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452701943L);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 65552));
                final int iAxI32 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350452898553L);
                InterfaceC12750aj interfaceC12750aj22 = new InterfaceC12750aj() { // from class: X.3oL
                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        FBMemoryManager fBMemoryManager = this.A03;
                        int i182 = iAxI4;
                        int i192 = iAxI22;
                        int i202 = iAxI32;
                        boolean z62 = z;
                        C117945gg c117945gg = (C117945gg) fBMemoryManager.A0G.get();
                        Executor executor = (Executor) fBMemoryManager.A01.get();
                        C0M4 c0m422 = fBMemoryManager.A0D;
                        String str72 = c0m422.get() != null ? ((C17890lF) c0m422.get()).A00 : "";
                        C0M4 c0m432 = fBMemoryManager.A05;
                        c0m432.get();
                        c0m432.get();
                        String str8 = str72 != null ? str72 : "";
                        String strValueOf = String.valueOf(Runtime.getRuntime().maxMemory() / 1048576);
                        C117955gh c117955gh = new C117955gh();
                        c117955gh.A00 = "256002347743983";
                        c117955gh.A01 = "orca-prod";
                        c117955gh.A03 = str8;
                        if (strValueOf != null) {
                            c117955gh.A02 = strValueOf;
                            return new C117965gi((Application) fBMemoryManager.A00, c117955gh, c117945gg, executor, i182, i192, i202, z62);
                        }
                        C0OO.A00(strValueOf);
                        throw C0RU.createAndThrow();
                    }
                };
                final int i182 = 1;
                InterfaceC12750aj interfaceC12750aj32 = new InterfaceC12750aj(this, i182) { // from class: X.4Mm

                    /* renamed from: $t */
                    public final int f355$t;
                    public final Object A00;

                    {
                        this.f355$t = i182;
                        this.A00 = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        C106724zn c106724zn;
                        int i192 = this.f355$t;
                        FBMemoryManager fBMemoryManager = (FBMemoryManager) this.A00;
                        if (i192 != 0) {
                            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) fBMemoryManager.A0F.get();
                            final C4SZ c4sz = new C4SZ();
                            C55402dl c55402dl = new C55402dl(new C4HX() { // from class: X.4W6
                                @Override // p000X.C4HX
                                public void CBW(Collection collection) {
                                    List<C4Z8> list;
                                    C80473oP c80473oPA002 = C80473oP.A00();
                                    synchronized (c80473oPA002) {
                                        List list2 = c80473oPA002.A0G;
                                        if (c80473oPA002.A07 == null) {
                                            AbstractC11170Te.A02("MemoryManager.getMemoryLeakListeners", 314540183);
                                            c80473oPA002.A07 = AnonymousClass001.A0u(list2.size());
                                            Iterator it = list2.iterator();
                                            while (it.hasNext()) {
                                                c80473oPA002.A07.add((C4Z8) ((InterfaceC12750aj) it.next()).get());
                                            }
                                            AbstractC11170Te.A00(1490351465);
                                        }
                                        list = c80473oPA002.A07;
                                    }
                                    for (C4Z8 c4z8 : list) {
                                        if (c4z8.isEnabled()) {
                                            c4z8.CBV(collection);
                                        }
                                    }
                                    if (C80543oW.A00()) {
                                        C55402dl c55402dl2 = c4sz.A00;
                                        synchronized (c55402dl2) {
                                            c55402dl2.A02.clear();
                                        }
                                    }
                                }

                                @Override // p000X.C4HX
                                public void CHf() {
                                }
                            }, scheduledExecutorService);
                            c4sz.A00 = c55402dl;
                            if (C80543oW.A00()) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                synchronized (c55402dl) {
                                    c55402dl.A03 = c55402dl.A06.scheduleAtFixedRate(c55402dl.A05, 30L, 30L, timeUnit);
                                }
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c106724zn = c4sz;
                        } else {
                            Object obj2 = fBMemoryManager.A04.get();
                            C106724zn c106724zn2 = C106704zl.A08;
                            c106724zn = c106724zn2;
                            if (c106724zn2 == null) {
                                FbUserSession fbUserSessionA01 = C1BN.A01();
                                C44858L8u c44858L8u = new C44858L8u(fbUserSessionA01, obj2, 4);
                                C44858L8u c44858L8u2 = new C44858L8u(fbUserSessionA01, obj2, 5);
                                C44818L6z c44818L6z = new C44818L6z(obj2, 14);
                                C106724zn c106724zn3 = new C106724zn();
                                c106724zn3.A04 = c44858L8u;
                                c106724zn3.A03 = c44858L8u2;
                                c106724zn3.A05 = c44818L6z;
                                C106704zl.A08 = c106724zn3;
                                return c106724zn3;
                            }
                        }
                        return c106724zn;
                    }
                };
                C90884Ma c90884Ma32 = new C90884Ma(this, 8);
                C90884Ma c90884Ma42 = new C90884Ma(fbUserSessionA02, 7);
                C90884Ma c90884Ma52 = new C90884Ma(this, 11);
                C90884Ma c90884Ma62 = new C90884Ma(this, 9);
                InterfaceC12750aj interfaceC12750aj42 = new InterfaceC12750aj() { // from class: X.3oM
                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        boolean zA00 = ((C80533oV) this.A00.A08.get()).A00();
                        C80543oW c80543oW = new C80543oW();
                        c80543oW.A00 = zA00;
                        return c80543oW;
                    }
                };
                InterfaceC12750aj interfaceC12750aj52 = new InterfaceC12750aj(this, i15) { // from class: X.4Mm

                    /* renamed from: $t */
                    public final int f355$t;
                    public final Object A00;

                    {
                        this.f355$t = i15;
                        this.A00 = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        C106724zn c106724zn;
                        int i192 = this.f355$t;
                        FBMemoryManager fBMemoryManager = (FBMemoryManager) this.A00;
                        if (i192 != 0) {
                            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) fBMemoryManager.A0F.get();
                            final C4SZ c4sz = new C4SZ();
                            C55402dl c55402dl = new C55402dl(new C4HX() { // from class: X.4W6
                                @Override // p000X.C4HX
                                public void CBW(Collection collection) {
                                    List<C4Z8> list;
                                    C80473oP c80473oPA002 = C80473oP.A00();
                                    synchronized (c80473oPA002) {
                                        List list2 = c80473oPA002.A0G;
                                        if (c80473oPA002.A07 == null) {
                                            AbstractC11170Te.A02("MemoryManager.getMemoryLeakListeners", 314540183);
                                            c80473oPA002.A07 = AnonymousClass001.A0u(list2.size());
                                            Iterator it = list2.iterator();
                                            while (it.hasNext()) {
                                                c80473oPA002.A07.add((C4Z8) ((InterfaceC12750aj) it.next()).get());
                                            }
                                            AbstractC11170Te.A00(1490351465);
                                        }
                                        list = c80473oPA002.A07;
                                    }
                                    for (C4Z8 c4z8 : list) {
                                        if (c4z8.isEnabled()) {
                                            c4z8.CBV(collection);
                                        }
                                    }
                                    if (C80543oW.A00()) {
                                        C55402dl c55402dl2 = c4sz.A00;
                                        synchronized (c55402dl2) {
                                            c55402dl2.A02.clear();
                                        }
                                    }
                                }

                                @Override // p000X.C4HX
                                public void CHf() {
                                }
                            }, scheduledExecutorService);
                            c4sz.A00 = c55402dl;
                            if (C80543oW.A00()) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                synchronized (c55402dl) {
                                    c55402dl.A03 = c55402dl.A06.scheduleAtFixedRate(c55402dl.A05, 30L, 30L, timeUnit);
                                }
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c106724zn = c4sz;
                        } else {
                            Object obj2 = fBMemoryManager.A04.get();
                            C106724zn c106724zn2 = C106704zl.A08;
                            c106724zn = c106724zn2;
                            if (c106724zn2 == null) {
                                FbUserSession fbUserSessionA01 = C1BN.A01();
                                C44858L8u c44858L8u = new C44858L8u(fbUserSessionA01, obj2, 4);
                                C44858L8u c44858L8u2 = new C44858L8u(fbUserSessionA01, obj2, 5);
                                C44818L6z c44818L6z = new C44818L6z(obj2, 14);
                                C106724zn c106724zn3 = new C106724zn();
                                c106724zn3.A04 = c44858L8u;
                                c106724zn3.A03 = c44858L8u2;
                                c106724zn3.A05 = c44818L6z;
                                C106704zl.A08 = c106724zn3;
                                return c106724zn3;
                            }
                        }
                        return c106724zn;
                    }
                };
                InterfaceC12750aj interfaceC12750aj62 = new InterfaceC12750aj(i16) { // from class: X.2uq

                    /* renamed from: $t */
                    public final int f250$t;

                    {
                        this.f250$t = i16;
                    }

                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        String str72;
                        String str8;
                        switch (this.f250$t) {
                            case 0:
                                return new C3DB();
                            case 1:
                                C21660s1 c21660s12 = C19510oB.A04;
                                if (c21660s12 != null) {
                                    str8 = c21660s12.A05;
                                    if (str8 == null) {
                                        str8 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str8 = null;
                                }
                                C118545i7 c118545i7 = new C118545i7();
                                c118545i7.A01 = str8;
                                c118545i7.A00 = 1;
                                return c118545i7;
                            case 2:
                                C21660s1 c21660s13 = C19510oB.A04;
                                if (c21660s13 != null) {
                                    str72 = c21660s13.A05;
                                    if (str72 == null) {
                                        str72 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str72 = null;
                                }
                                return new C55422dn(str72);
                            case 3:
                                return AbstractC19550oF.A03().get("fb.report_source");
                            case 4:
                                C21660s1 c21660s14 = C19510oB.A04;
                                if (c21660s14 == null) {
                                    return "";
                                }
                                String str9 = c21660s14.A05;
                                return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                            case 5:
                                return new C4W0();
                            default:
                                return null;
                        }
                    }
                };
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(interfaceC12750aj62);
                final int i192 = 2;
                arrayList2.add(new InterfaceC12750aj(i192) { // from class: X.2uq

                    /* renamed from: $t */
                    public final int f250$t;

                    {
                        this.f250$t = i192;
                    }

                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        String str72;
                        String str8;
                        switch (this.f250$t) {
                            case 0:
                                return new C3DB();
                            case 1:
                                C21660s1 c21660s12 = C19510oB.A04;
                                if (c21660s12 != null) {
                                    str8 = c21660s12.A05;
                                    if (str8 == null) {
                                        str8 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str8 = null;
                                }
                                C118545i7 c118545i7 = new C118545i7();
                                c118545i7.A01 = str8;
                                c118545i7.A00 = 1;
                                return c118545i7;
                            case 2:
                                C21660s1 c21660s13 = C19510oB.A04;
                                if (c21660s13 != null) {
                                    str72 = c21660s13.A05;
                                    if (str72 == null) {
                                        str72 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str72 = null;
                                }
                                return new C55422dn(str72);
                            case 3:
                                return AbstractC19550oF.A03().get("fb.report_source");
                            case 4:
                                C21660s1 c21660s14 = C19510oB.A04;
                                if (c21660s14 == null) {
                                    return "";
                                }
                                String str9 = c21660s14.A05;
                                return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                            case 5:
                                return new C4W0();
                            default:
                                return null;
                        }
                    }
                });
                C90884Ma c90884Ma72 = new C90884Ma(this, 6);
                C90884Ma c90884Ma82 = new C90884Ma(this, 10);
                InterfaceC12750aj interfaceC12750aj72 = new InterfaceC12750aj(i182) { // from class: X.2uq

                    /* renamed from: $t */
                    public final int f250$t;

                    {
                        this.f250$t = i182;
                    }

                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        String str72;
                        String str8;
                        switch (this.f250$t) {
                            case 0:
                                return new C3DB();
                            case 1:
                                C21660s1 c21660s12 = C19510oB.A04;
                                if (c21660s12 != null) {
                                    str8 = c21660s12.A05;
                                    if (str8 == null) {
                                        str8 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str8 = null;
                                }
                                C118545i7 c118545i7 = new C118545i7();
                                c118545i7.A01 = str8;
                                c118545i7.A00 = 1;
                                return c118545i7;
                            case 2:
                                C21660s1 c21660s13 = C19510oB.A04;
                                if (c21660s13 != null) {
                                    str72 = c21660s13.A05;
                                    if (str72 == null) {
                                        str72 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str72 = null;
                                }
                                return new C55422dn(str72);
                            case 3:
                                return AbstractC19550oF.A03().get("fb.report_source");
                            case 4:
                                C21660s1 c21660s14 = C19510oB.A04;
                                if (c21660s14 == null) {
                                    return "";
                                }
                                String str9 = c21660s14.A05;
                                return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                            case 5:
                                return new C4W0();
                            default:
                                return null;
                        }
                    }
                };
                InterfaceC12750aj interfaceC12750aj82 = new InterfaceC12750aj(i15) { // from class: X.2uq

                    /* renamed from: $t */
                    public final int f250$t;

                    {
                        this.f250$t = i15;
                    }

                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        String str72;
                        String str8;
                        switch (this.f250$t) {
                            case 0:
                                return new C3DB();
                            case 1:
                                C21660s1 c21660s12 = C19510oB.A04;
                                if (c21660s12 != null) {
                                    str8 = c21660s12.A05;
                                    if (str8 == null) {
                                        str8 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str8 = null;
                                }
                                C118545i7 c118545i7 = new C118545i7();
                                c118545i7.A01 = str8;
                                c118545i7.A00 = 1;
                                return c118545i7;
                            case 2:
                                C21660s1 c21660s13 = C19510oB.A04;
                                if (c21660s13 != null) {
                                    str72 = c21660s13.A05;
                                    if (str72 == null) {
                                        str72 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str72 = null;
                                }
                                return new C55422dn(str72);
                            case 3:
                                return AbstractC19550oF.A03().get("fb.report_source");
                            case 4:
                                C21660s1 c21660s14 = C19510oB.A04;
                                if (c21660s14 == null) {
                                    return "";
                                }
                                String str9 = c21660s14.A05;
                                return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                            case 5:
                                return new C4W0();
                            default:
                                return null;
                        }
                    }
                };
                InterfaceC12750aj interfaceC12750aj92 = new InterfaceC12750aj() { // from class: X.3oN
                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        return new HeapSanitizer();
                    }
                };
                C90884Ma c90884Ma92 = new C90884Ma(this, 12);
                final int i202 = 3;
                InterfaceC12750aj interfaceC12750aj102 = new InterfaceC12750aj(i202) { // from class: X.2uq

                    /* renamed from: $t */
                    public final int f250$t;

                    {
                        this.f250$t = i202;
                    }

                    @Override // p000X.InterfaceC12750aj
                    public final Object get() {
                        String str72;
                        String str8;
                        switch (this.f250$t) {
                            case 0:
                                return new C3DB();
                            case 1:
                                C21660s1 c21660s12 = C19510oB.A04;
                                if (c21660s12 != null) {
                                    str8 = c21660s12.A05;
                                    if (str8 == null) {
                                        str8 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str8 = null;
                                }
                                C118545i7 c118545i7 = new C118545i7();
                                c118545i7.A01 = str8;
                                c118545i7.A00 = 1;
                                return c118545i7;
                            case 2:
                                C21660s1 c21660s13 = C19510oB.A04;
                                if (c21660s13 != null) {
                                    str72 = c21660s13.A05;
                                    if (str72 == null) {
                                        str72 = XplatRemoteAsset.UNKNOWN;
                                    }
                                } else {
                                    str72 = null;
                                }
                                return new C55422dn(str72);
                            case 3:
                                return AbstractC19550oF.A03().get("fb.report_source");
                            case 4:
                                C21660s1 c21660s14 = C19510oB.A04;
                                if (c21660s14 == null) {
                                    return "";
                                }
                                String str9 = c21660s14.A05;
                                return str9 == null ? XplatRemoteAsset.UNKNOWN : str9;
                            case 5:
                                return new C4W0();
                            default:
                                return null;
                        }
                    }
                };
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = (LightweightQuickPerformanceLogger) c0m4.get();
                String str72 = (String) interfaceC12750aj.get();
                C0M4 c0m422 = this.A07;
                c0m422.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875476127636L)) {
                }
                c0m422.get();
                A0K = new C80473oP(!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156884688969613L) ? new NativeHeapDumper(lightweightQuickPerformanceLogger3, str72, fileA02) : new C92744Vz(), interfaceC93424Zc, c80403oH, c80403oH, c80413oI, arrayList2, c90884Ma52, interfaceC12750aj, c90884Ma22, interfaceC12750aj92, interfaceC12750aj32, interfaceC12750aj72, c90884Ma82, c90884Ma62, c91054Mw, c90884Ma32, interfaceC12750aj42, c90884Ma, c90884Ma72, interfaceC12750aj52, interfaceC12750aj22, interfaceC12750aj102, c90884Ma92, interfaceC12750aj82, c90884Ma42);
                C80473oP.A0a = A0K;
                c80593ob = (C80593ob) this.A0I.get();
                boolean z62 = A0J;
                synchronized (c80593ob) {
                }
            }
        }
    }
}
