package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.merlin.plugins.core.reelsviewer.MessengerReelsViewerVPVProcessor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.systrace.Systrace;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6XZ */
/* loaded from: classes4.dex */
public final class C6XZ implements E7E {
    public final FbUserSession A00;

    public C6XZ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public static C184658mL A00(Iterator it) {
        return ((C1518478p) it.next()).A01;
    }

    public static void A01(AbstractC09640Lv abstractC09640Lv, C184678mN c184678mN, AbstractCollection abstractCollection) {
        abstractC09640Lv.A06("enter_ts", Long.valueOf(c184678mN.A01));
        abstractC09640Lv.A06("exit_ts", Long.valueOf(c184678mN.A00));
        abstractCollection.add(abstractC09640Lv);
    }

    /* JADX WARN: Removed duplicated region for block: B:356:0x0129 A[Catch: all -> 0x0765, TRY_LEAVE, TryCatch #4 {all -> 0x0765, blocks: (B:304:0x002e, B:306:0x0033, B:309:0x003b, B:311:0x0041, B:312:0x0043, B:314:0x0049, B:315:0x004b, B:317:0x0051, B:318:0x0053, B:319:0x0055, B:321:0x005f, B:351:0x0113, B:353:0x011b, B:553:0x0752, B:555:0x075a, B:556:0x0760, B:354:0x0121, B:356:0x0129, B:424:0x0403, B:426:0x040b, B:421:0x03f9, B:427:0x0411, B:429:0x0417, B:519:0x06bb, B:521:0x06c3, B:516:0x06b1, B:522:0x06c9, B:524:0x06cf, B:544:0x0737, B:546:0x073f, B:550:0x0749, B:430:0x0420, B:432:0x0424, B:434:0x042f, B:436:0x0443, B:440:0x0488, B:441:0x0495, B:443:0x049b, B:444:0x04a5, B:445:0x04ad, B:447:0x04b3, B:448:0x04c2, B:449:0x04d6, B:451:0x04dc, B:452:0x04e6, B:453:0x04ee, B:455:0x04f4, B:456:0x0503, B:459:0x0511, B:460:0x0519, B:462:0x051f, B:463:0x0529, B:464:0x0531, B:466:0x0537, B:467:0x0546, B:470:0x0554, B:471:0x055c, B:473:0x0562, B:474:0x056c, B:475:0x0574, B:477:0x057a, B:478:0x0589, B:482:0x0598, B:483:0x05a5, B:485:0x05ab, B:486:0x05b5, B:487:0x05bd, B:489:0x05c3, B:490:0x05d2, B:491:0x05e3, B:493:0x05e9, B:494:0x05f3, B:495:0x05fb, B:497:0x0601, B:498:0x0610, B:502:0x061c, B:504:0x062b, B:505:0x062f, B:507:0x063e, B:508:0x0642, B:510:0x0675, B:511:0x0679, B:439:0x047a, B:514:0x06af, B:322:0x0068, B:324:0x006c, B:326:0x0077, B:328:0x007b, B:330:0x0081, B:332:0x0098, B:333:0x00a4, B:335:0x00aa, B:336:0x00b4, B:337:0x00bc, B:339:0x00c2, B:340:0x00cc, B:342:0x00d7, B:344:0x00ec, B:346:0x010d, B:348:0x010f, B:525:0x06d8, B:527:0x06de, B:529:0x06e9, B:531:0x06ed, B:533:0x06f3, B:534:0x06ff, B:536:0x0705, B:537:0x070f, B:539:0x0719, B:541:0x071f, B:542:0x0732, B:543:0x0736, B:548:0x0747, B:357:0x0132, B:359:0x0138, B:361:0x0143, B:363:0x0147, B:365:0x014d, B:366:0x0168, B:368:0x016e, B:369:0x0178, B:370:0x0187, B:372:0x018d, B:373:0x01b0, B:374:0x01b8, B:376:0x01be, B:377:0x01c8, B:378:0x01d7, B:380:0x01dd, B:381:0x0200, B:382:0x0208, B:384:0x020e, B:385:0x0218, B:386:0x0227, B:388:0x022d, B:389:0x0250, B:390:0x0258, B:392:0x025e, B:393:0x0268, B:394:0x0277, B:396:0x027d, B:397:0x02a0, B:398:0x02c0, B:400:0x02c6, B:401:0x02d0, B:402:0x02df, B:404:0x02e5, B:405:0x0308, B:406:0x0310, B:408:0x0316, B:409:0x0320, B:410:0x032f, B:412:0x0335, B:413:0x0358, B:415:0x036d, B:416:0x0384, B:417:0x03da, B:419:0x03f7), top: B:565:0x002e, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0411 A[Catch: all -> 0x0765, TryCatch #4 {all -> 0x0765, blocks: (B:304:0x002e, B:306:0x0033, B:309:0x003b, B:311:0x0041, B:312:0x0043, B:314:0x0049, B:315:0x004b, B:317:0x0051, B:318:0x0053, B:319:0x0055, B:321:0x005f, B:351:0x0113, B:353:0x011b, B:553:0x0752, B:555:0x075a, B:556:0x0760, B:354:0x0121, B:356:0x0129, B:424:0x0403, B:426:0x040b, B:421:0x03f9, B:427:0x0411, B:429:0x0417, B:519:0x06bb, B:521:0x06c3, B:516:0x06b1, B:522:0x06c9, B:524:0x06cf, B:544:0x0737, B:546:0x073f, B:550:0x0749, B:430:0x0420, B:432:0x0424, B:434:0x042f, B:436:0x0443, B:440:0x0488, B:441:0x0495, B:443:0x049b, B:444:0x04a5, B:445:0x04ad, B:447:0x04b3, B:448:0x04c2, B:449:0x04d6, B:451:0x04dc, B:452:0x04e6, B:453:0x04ee, B:455:0x04f4, B:456:0x0503, B:459:0x0511, B:460:0x0519, B:462:0x051f, B:463:0x0529, B:464:0x0531, B:466:0x0537, B:467:0x0546, B:470:0x0554, B:471:0x055c, B:473:0x0562, B:474:0x056c, B:475:0x0574, B:477:0x057a, B:478:0x0589, B:482:0x0598, B:483:0x05a5, B:485:0x05ab, B:486:0x05b5, B:487:0x05bd, B:489:0x05c3, B:490:0x05d2, B:491:0x05e3, B:493:0x05e9, B:494:0x05f3, B:495:0x05fb, B:497:0x0601, B:498:0x0610, B:502:0x061c, B:504:0x062b, B:505:0x062f, B:507:0x063e, B:508:0x0642, B:510:0x0675, B:511:0x0679, B:439:0x047a, B:514:0x06af, B:322:0x0068, B:324:0x006c, B:326:0x0077, B:328:0x007b, B:330:0x0081, B:332:0x0098, B:333:0x00a4, B:335:0x00aa, B:336:0x00b4, B:337:0x00bc, B:339:0x00c2, B:340:0x00cc, B:342:0x00d7, B:344:0x00ec, B:346:0x010d, B:348:0x010f, B:525:0x06d8, B:527:0x06de, B:529:0x06e9, B:531:0x06ed, B:533:0x06f3, B:534:0x06ff, B:536:0x0705, B:537:0x070f, B:539:0x0719, B:541:0x071f, B:542:0x0732, B:543:0x0736, B:548:0x0747, B:357:0x0132, B:359:0x0138, B:361:0x0143, B:363:0x0147, B:365:0x014d, B:366:0x0168, B:368:0x016e, B:369:0x0178, B:370:0x0187, B:372:0x018d, B:373:0x01b0, B:374:0x01b8, B:376:0x01be, B:377:0x01c8, B:378:0x01d7, B:380:0x01dd, B:381:0x0200, B:382:0x0208, B:384:0x020e, B:385:0x0218, B:386:0x0227, B:388:0x022d, B:389:0x0250, B:390:0x0258, B:392:0x025e, B:393:0x0268, B:394:0x0277, B:396:0x027d, B:397:0x02a0, B:398:0x02c0, B:400:0x02c6, B:401:0x02d0, B:402:0x02df, B:404:0x02e5, B:405:0x0308, B:406:0x0310, B:408:0x0316, B:409:0x0320, B:410:0x032f, B:412:0x0335, B:413:0x0358, B:415:0x036d, B:416:0x0384, B:417:0x03da, B:419:0x03f7), top: B:565:0x002e, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0417 A[Catch: all -> 0x0765, TRY_LEAVE, TryCatch #4 {all -> 0x0765, blocks: (B:304:0x002e, B:306:0x0033, B:309:0x003b, B:311:0x0041, B:312:0x0043, B:314:0x0049, B:315:0x004b, B:317:0x0051, B:318:0x0053, B:319:0x0055, B:321:0x005f, B:351:0x0113, B:353:0x011b, B:553:0x0752, B:555:0x075a, B:556:0x0760, B:354:0x0121, B:356:0x0129, B:424:0x0403, B:426:0x040b, B:421:0x03f9, B:427:0x0411, B:429:0x0417, B:519:0x06bb, B:521:0x06c3, B:516:0x06b1, B:522:0x06c9, B:524:0x06cf, B:544:0x0737, B:546:0x073f, B:550:0x0749, B:430:0x0420, B:432:0x0424, B:434:0x042f, B:436:0x0443, B:440:0x0488, B:441:0x0495, B:443:0x049b, B:444:0x04a5, B:445:0x04ad, B:447:0x04b3, B:448:0x04c2, B:449:0x04d6, B:451:0x04dc, B:452:0x04e6, B:453:0x04ee, B:455:0x04f4, B:456:0x0503, B:459:0x0511, B:460:0x0519, B:462:0x051f, B:463:0x0529, B:464:0x0531, B:466:0x0537, B:467:0x0546, B:470:0x0554, B:471:0x055c, B:473:0x0562, B:474:0x056c, B:475:0x0574, B:477:0x057a, B:478:0x0589, B:482:0x0598, B:483:0x05a5, B:485:0x05ab, B:486:0x05b5, B:487:0x05bd, B:489:0x05c3, B:490:0x05d2, B:491:0x05e3, B:493:0x05e9, B:494:0x05f3, B:495:0x05fb, B:497:0x0601, B:498:0x0610, B:502:0x061c, B:504:0x062b, B:505:0x062f, B:507:0x063e, B:508:0x0642, B:510:0x0675, B:511:0x0679, B:439:0x047a, B:514:0x06af, B:322:0x0068, B:324:0x006c, B:326:0x0077, B:328:0x007b, B:330:0x0081, B:332:0x0098, B:333:0x00a4, B:335:0x00aa, B:336:0x00b4, B:337:0x00bc, B:339:0x00c2, B:340:0x00cc, B:342:0x00d7, B:344:0x00ec, B:346:0x010d, B:348:0x010f, B:525:0x06d8, B:527:0x06de, B:529:0x06e9, B:531:0x06ed, B:533:0x06f3, B:534:0x06ff, B:536:0x0705, B:537:0x070f, B:539:0x0719, B:541:0x071f, B:542:0x0732, B:543:0x0736, B:548:0x0747, B:357:0x0132, B:359:0x0138, B:361:0x0143, B:363:0x0147, B:365:0x014d, B:366:0x0168, B:368:0x016e, B:369:0x0178, B:370:0x0187, B:372:0x018d, B:373:0x01b0, B:374:0x01b8, B:376:0x01be, B:377:0x01c8, B:378:0x01d7, B:380:0x01dd, B:381:0x0200, B:382:0x0208, B:384:0x020e, B:385:0x0218, B:386:0x0227, B:388:0x022d, B:389:0x0250, B:390:0x0258, B:392:0x025e, B:393:0x0268, B:394:0x0277, B:396:0x027d, B:397:0x02a0, B:398:0x02c0, B:400:0x02c6, B:401:0x02d0, B:402:0x02df, B:404:0x02e5, B:405:0x0308, B:406:0x0310, B:408:0x0316, B:409:0x0320, B:410:0x032f, B:412:0x0335, B:413:0x0358, B:415:0x036d, B:416:0x0384, B:417:0x03da, B:419:0x03f7), top: B:565:0x002e, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x06c9 A[Catch: all -> 0x0765, TryCatch #4 {all -> 0x0765, blocks: (B:304:0x002e, B:306:0x0033, B:309:0x003b, B:311:0x0041, B:312:0x0043, B:314:0x0049, B:315:0x004b, B:317:0x0051, B:318:0x0053, B:319:0x0055, B:321:0x005f, B:351:0x0113, B:353:0x011b, B:553:0x0752, B:555:0x075a, B:556:0x0760, B:354:0x0121, B:356:0x0129, B:424:0x0403, B:426:0x040b, B:421:0x03f9, B:427:0x0411, B:429:0x0417, B:519:0x06bb, B:521:0x06c3, B:516:0x06b1, B:522:0x06c9, B:524:0x06cf, B:544:0x0737, B:546:0x073f, B:550:0x0749, B:430:0x0420, B:432:0x0424, B:434:0x042f, B:436:0x0443, B:440:0x0488, B:441:0x0495, B:443:0x049b, B:444:0x04a5, B:445:0x04ad, B:447:0x04b3, B:448:0x04c2, B:449:0x04d6, B:451:0x04dc, B:452:0x04e6, B:453:0x04ee, B:455:0x04f4, B:456:0x0503, B:459:0x0511, B:460:0x0519, B:462:0x051f, B:463:0x0529, B:464:0x0531, B:466:0x0537, B:467:0x0546, B:470:0x0554, B:471:0x055c, B:473:0x0562, B:474:0x056c, B:475:0x0574, B:477:0x057a, B:478:0x0589, B:482:0x0598, B:483:0x05a5, B:485:0x05ab, B:486:0x05b5, B:487:0x05bd, B:489:0x05c3, B:490:0x05d2, B:491:0x05e3, B:493:0x05e9, B:494:0x05f3, B:495:0x05fb, B:497:0x0601, B:498:0x0610, B:502:0x061c, B:504:0x062b, B:505:0x062f, B:507:0x063e, B:508:0x0642, B:510:0x0675, B:511:0x0679, B:439:0x047a, B:514:0x06af, B:322:0x0068, B:324:0x006c, B:326:0x0077, B:328:0x007b, B:330:0x0081, B:332:0x0098, B:333:0x00a4, B:335:0x00aa, B:336:0x00b4, B:337:0x00bc, B:339:0x00c2, B:340:0x00cc, B:342:0x00d7, B:344:0x00ec, B:346:0x010d, B:348:0x010f, B:525:0x06d8, B:527:0x06de, B:529:0x06e9, B:531:0x06ed, B:533:0x06f3, B:534:0x06ff, B:536:0x0705, B:537:0x070f, B:539:0x0719, B:541:0x071f, B:542:0x0732, B:543:0x0736, B:548:0x0747, B:357:0x0132, B:359:0x0138, B:361:0x0143, B:363:0x0147, B:365:0x014d, B:366:0x0168, B:368:0x016e, B:369:0x0178, B:370:0x0187, B:372:0x018d, B:373:0x01b0, B:374:0x01b8, B:376:0x01be, B:377:0x01c8, B:378:0x01d7, B:380:0x01dd, B:381:0x0200, B:382:0x0208, B:384:0x020e, B:385:0x0218, B:386:0x0227, B:388:0x022d, B:389:0x0250, B:390:0x0258, B:392:0x025e, B:393:0x0268, B:394:0x0277, B:396:0x027d, B:397:0x02a0, B:398:0x02c0, B:400:0x02c6, B:401:0x02d0, B:402:0x02df, B:404:0x02e5, B:405:0x0308, B:406:0x0310, B:408:0x0316, B:409:0x0320, B:410:0x032f, B:412:0x0335, B:413:0x0358, B:415:0x036d, B:416:0x0384, B:417:0x03da, B:419:0x03f7), top: B:565:0x002e, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:524:0x06cf A[Catch: all -> 0x0765, TRY_LEAVE, TryCatch #4 {all -> 0x0765, blocks: (B:304:0x002e, B:306:0x0033, B:309:0x003b, B:311:0x0041, B:312:0x0043, B:314:0x0049, B:315:0x004b, B:317:0x0051, B:318:0x0053, B:319:0x0055, B:321:0x005f, B:351:0x0113, B:353:0x011b, B:553:0x0752, B:555:0x075a, B:556:0x0760, B:354:0x0121, B:356:0x0129, B:424:0x0403, B:426:0x040b, B:421:0x03f9, B:427:0x0411, B:429:0x0417, B:519:0x06bb, B:521:0x06c3, B:516:0x06b1, B:522:0x06c9, B:524:0x06cf, B:544:0x0737, B:546:0x073f, B:550:0x0749, B:430:0x0420, B:432:0x0424, B:434:0x042f, B:436:0x0443, B:440:0x0488, B:441:0x0495, B:443:0x049b, B:444:0x04a5, B:445:0x04ad, B:447:0x04b3, B:448:0x04c2, B:449:0x04d6, B:451:0x04dc, B:452:0x04e6, B:453:0x04ee, B:455:0x04f4, B:456:0x0503, B:459:0x0511, B:460:0x0519, B:462:0x051f, B:463:0x0529, B:464:0x0531, B:466:0x0537, B:467:0x0546, B:470:0x0554, B:471:0x055c, B:473:0x0562, B:474:0x056c, B:475:0x0574, B:477:0x057a, B:478:0x0589, B:482:0x0598, B:483:0x05a5, B:485:0x05ab, B:486:0x05b5, B:487:0x05bd, B:489:0x05c3, B:490:0x05d2, B:491:0x05e3, B:493:0x05e9, B:494:0x05f3, B:495:0x05fb, B:497:0x0601, B:498:0x0610, B:502:0x061c, B:504:0x062b, B:505:0x062f, B:507:0x063e, B:508:0x0642, B:510:0x0675, B:511:0x0679, B:439:0x047a, B:514:0x06af, B:322:0x0068, B:324:0x006c, B:326:0x0077, B:328:0x007b, B:330:0x0081, B:332:0x0098, B:333:0x00a4, B:335:0x00aa, B:336:0x00b4, B:337:0x00bc, B:339:0x00c2, B:340:0x00cc, B:342:0x00d7, B:344:0x00ec, B:346:0x010d, B:348:0x010f, B:525:0x06d8, B:527:0x06de, B:529:0x06e9, B:531:0x06ed, B:533:0x06f3, B:534:0x06ff, B:536:0x0705, B:537:0x070f, B:539:0x0719, B:541:0x071f, B:542:0x0732, B:543:0x0736, B:548:0x0747, B:357:0x0132, B:359:0x0138, B:361:0x0143, B:363:0x0147, B:365:0x014d, B:366:0x0168, B:368:0x016e, B:369:0x0178, B:370:0x0187, B:372:0x018d, B:373:0x01b0, B:374:0x01b8, B:376:0x01be, B:377:0x01c8, B:378:0x01d7, B:380:0x01dd, B:381:0x0200, B:382:0x0208, B:384:0x020e, B:385:0x0218, B:386:0x0227, B:388:0x022d, B:389:0x0250, B:390:0x0258, B:392:0x025e, B:393:0x0268, B:394:0x0277, B:396:0x027d, B:397:0x02a0, B:398:0x02c0, B:400:0x02c6, B:401:0x02d0, B:402:0x02df, B:404:0x02e5, B:405:0x0308, B:406:0x0310, B:408:0x0316, B:409:0x0320, B:410:0x032f, B:412:0x0335, B:413:0x0358, B:415:0x036d, B:416:0x0384, B:417:0x03da, B:419:0x03f7), top: B:565:0x002e, inners: #0, #1, #5, #6 }] */
    @Override // p000X.E7E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CeL(EnumC135576Xf enumC135576Xf, Op1 op1, C51268Op2 c51268Op2, P11 p11, String str, boolean z) {
        long j;
        boolean zA0F;
        C24750yX.A0G(enumC135576Xf, 4);
        C30409ELu c30409ELu = ((C152437Bb) C1Y5.A00("com_facebook_messaging_analytics_merlin_plugins_interfaces_processor_MessengerMerlinVPVProcessorInterfaceSpec", "All", new Object[]{this.A00})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c30409ELu.A08;
        c1ye.A05("messaging.analytics.merlin.processor.MessengerMerlinVPVProcessorInterfaceSpec", "onViewabilityImpressionAggregated");
        try {
            if (c30409ELu.A00 == -1) {
                int i = C30409ELu.A03(c30409ELu) ? 1 : 0;
                if (C30409ELu.A00(c30409ELu)) {
                    i++;
                }
                if (C30409ELu.A02(c30409ELu)) {
                    i++;
                }
                if (C30409ELu.A01(c30409ELu)) {
                    i++;
                }
                c30409ELu.A00 = i;
            }
            if (C30409ELu.A03(c30409ELu)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.analytics.merlin.core.threadview.MessengerThreadViewMessagesVPVProcessor", "onViewabilityImpressionAggregated");
                try {
                    try {
                        InterfaceC55946Rsz interfaceC55946Rsz = op1.A02;
                        if (z && "msgr_thread_view_messages".equals(str)) {
                            EnumC39845Ivq enumC39845Ivq = EnumC39845Ivq.A08;
                            if (interfaceC55946Rsz != null && enumC39845Ivq == interfaceC55946Rsz.DEY()) {
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(379));
                                if (c62112rgA0A.isSampled()) {
                                    C184568mC c184568mC = (C184568mC) interfaceC55946Rsz;
                                    List list = op1.A07;
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        AbstractC11850Vz.A05(A00(it).A04, arrayListA0t);
                                    }
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC11850Vz.A05(A00(it2).A03, arrayListA0t2);
                                    }
                                    long jA00 = AbstractC51269Op3.A00(AbstractC12100Xa.A0e(arrayListA0t2, arrayListA0t));
                                    C272118f.A01(67791);
                                    if (jA00 >= ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36604863802580378L, 250L)) {
                                        c62112rgA0A.A6X("thread_id", Long.valueOf(c184568mC.A02));
                                        c62112rgA0A.A7f("message_id", c184568mC.A03);
                                        c62112rgA0A.A5q(EnumC51278OpC.A01, "event");
                                        c62112rgA0A.Beo();
                                    }
                                }
                            }
                        }
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (!C30409ELu.A00(c30409ELu)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.analytics.merlin.core.highlightstab.MessengerHighlightsTabVPVProcessor", "onViewabilityImpressionAggregated");
                            try {
                                try {
                                    InterfaceC55946Rsz interfaceC55946Rsz2 = op1.A02;
                                    if (z && "msgr_highlights_tab".equals(str)) {
                                        EnumC39845Ivq enumC39845Ivq2 = EnumC39845Ivq.A06;
                                        if (interfaceC55946Rsz2 != null && enumC39845Ivq2 == interfaceC55946Rsz2.DEY()) {
                                            PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
                                            PrivacyContext privacyContext = C3FN.A00;
                                            C24750yX.A0C(privacyContext);
                                            C38298IFz c38298IFz = (C38298IFz) interfaceC55946Rsz2;
                                            Long lA00 = AbstractC53010Pxn.A00(c51268Op2);
                                            List list2 = c51268Op2.A00.A07;
                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                            Iterator it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                AbstractC11850Vz.A05(A00(it3).A07, arrayListA0t3);
                                            }
                                            HI4 hi4 = new HI4(Arrays.asList(new HI3[0]));
                                            Iterator it4 = arrayListA0t3.iterator();
                                            while (it4.hasNext()) {
                                                C184678mN c184678mN = (C184678mN) it4.next();
                                                hi4.add(new HI3(Arrays.asList(Long.valueOf(c184678mN.A01), Long.valueOf(c184678mN.A00))));
                                            }
                                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                            Iterator it5 = list2.iterator();
                                            while (it5.hasNext()) {
                                                AbstractC11850Vz.A05(A00(it5).A02, arrayListA0t4);
                                            }
                                            HIA hia = new HIA(Arrays.asList(new HI9[0]));
                                            Iterator it6 = arrayListA0t4.iterator();
                                            while (it6.hasNext()) {
                                                C184678mN c184678mN2 = (C184678mN) it6.next();
                                                hia.add(new HI9(Arrays.asList(Long.valueOf(c184678mN2.A01), Long.valueOf(c184678mN2.A00))));
                                            }
                                            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                            Iterator it7 = list2.iterator();
                                            while (it7.hasNext()) {
                                                AbstractC11850Vz.A05(A00(it7).A06, arrayListA0t5);
                                            }
                                            HIC hic = new HIC(Arrays.asList(new HIB[0]));
                                            Iterator it8 = arrayListA0t5.iterator();
                                            while (it8.hasNext()) {
                                                C184678mN c184678mN3 = (C184678mN) it8.next();
                                                hic.add(new HIB(Arrays.asList(Long.valueOf(c184678mN3.A01), Long.valueOf(c184678mN3.A00))));
                                            }
                                            ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                            Iterator it9 = list2.iterator();
                                            while (it9.hasNext()) {
                                                AbstractC11850Vz.A05(A00(it9).A04, arrayListA0t6);
                                            }
                                            HI6 hi6 = new HI6(Arrays.asList(new HI5[0]));
                                            Iterator it10 = arrayListA0t6.iterator();
                                            while (it10.hasNext()) {
                                                C184678mN c184678mN4 = (C184678mN) it10.next();
                                                hi6.add(new HI5(Arrays.asList(Long.valueOf(c184678mN4.A01), Long.valueOf(c184678mN4.A00))));
                                            }
                                            HI2 hi2 = new HI2(Arrays.asList(hi4, new HI8(Arrays.asList(new HI7[0])), hia, hic, hi6));
                                            ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                            Iterator it11 = list2.iterator();
                                            while (it11.hasNext()) {
                                                AbstractC11850Vz.A05(A00(it11).A03, arrayListA0t7);
                                            }
                                            HIH hih = new HIH(Arrays.asList(new HIG[0]));
                                            Iterator it12 = arrayListA0t7.iterator();
                                            while (it12.hasNext()) {
                                                C184678mN c184678mN5 = (C184678mN) it12.next();
                                                hih.add(new HIG(Arrays.asList(Long.valueOf(c184678mN5.A01), Long.valueOf(c184678mN5.A00))));
                                            }
                                            ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                                            Iterator it13 = list2.iterator();
                                            while (it13.hasNext()) {
                                                AbstractC11850Vz.A05(A00(it13).A05, arrayListA0t8);
                                            }
                                            HIF hif = new HIF(Arrays.asList(new HIE[0]));
                                            Iterator it14 = arrayListA0t8.iterator();
                                            while (it14.hasNext()) {
                                                C184678mN c184678mN6 = (C184678mN) it14.next();
                                                hif.add(new HIE(Arrays.asList(Long.valueOf(c184678mN6.A01), Long.valueOf(c184678mN6.A00))));
                                            }
                                            HID hid = new HID(Arrays.asList(hih, hif));
                                            CO2 co2 = c38298IFz.A01;
                                            HII hii = co2 == CO2.A0C ? new HII(Arrays.asList(1L, 20L, 1L)) : new HII(Arrays.asList(1L, 11L, null));
                                            long j3 = c38298IFz.A00;
                                            long j4 = co2.mValue;
                                            Long lA0Z = C18O.A0Z();
                                            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 6, new Object[]{0, lA0Z, (byte) 1, Long.valueOf(j3), 9, lA0Z, (byte) 0, hi2, 0, lA0Z, (byte) 1, Long.valueOf(j4), 22, lA0Z, (byte) 0, lA00, 9, lA0Z, (byte) 0, hid, 9, lA0Z, (byte) 1, hii}, C7WF.A00);
                                        }
                                    }
                                    long j5 = c1ye.A00;
                                    if (Systrace.A0F(j5)) {
                                        C0CT.A00(j5, 820237276);
                                    }
                                    if (C30409ELu.A02(c30409ELu)) {
                                        if (C30409ELu.A01(c30409ELu)) {
                                        }
                                        return;
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.analytics.merlin.core.stories.MessengerStoriesVPVProcessor", "onViewabilityImpressionAggregated");
                                    try {
                                        try {
                                            InterfaceC55946Rsz interfaceC55946Rsz3 = op1.A02;
                                            if (z && "msgr_story".equals(str)) {
                                                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1752));
                                                if (c62112rgA0A2.isSampled()) {
                                                    C24750yX.A0K(interfaceC55946Rsz3, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.logging.StoriesVpvMerlinData");
                                                    C36514HWr c36514HWr = (C36514HWr) interfaceC55946Rsz3;
                                                    C7DY c7dy = new C7DY();
                                                    c7dy.A01(C2KN.A0V, "major_surface");
                                                    c7dy.A01(C2KO.A0i, "minor_surface");
                                                    c7dy.A01(c36514HWr.A02, "entry_point");
                                                    String str2 = c36514HWr.A06;
                                                    List list3 = c51268Op2.A00.A07;
                                                    Long lValueOf = list3.isEmpty() ? null : Long.valueOf(((C1518478p) list3.get(0)).A01.A00);
                                                    C7DQ c7dq = new C7DQ();
                                                    ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                                                    Iterator it15 = list3.iterator();
                                                    while (it15.hasNext()) {
                                                        AbstractC11850Vz.A05(A00(it15).A07, arrayListA0t9);
                                                    }
                                                    ArrayList arrayListA0t10 = AnonymousClass001.A0t();
                                                    Iterator it16 = arrayListA0t9.iterator();
                                                    while (it16.hasNext()) {
                                                        A01(new C7DR(), (C184678mN) it16.next(), arrayListA0t10);
                                                    }
                                                    c7dq.A08("t_0", arrayListA0t10);
                                                    boolean z2 = !arrayListA0t10.isEmpty();
                                                    ArrayList arrayListA0t11 = AnonymousClass001.A0t();
                                                    Iterator it17 = list3.iterator();
                                                    while (it17.hasNext()) {
                                                        AbstractC11850Vz.A05(A00(it17).A02, arrayListA0t11);
                                                    }
                                                    ArrayList arrayListA0t12 = AnonymousClass001.A0t();
                                                    Iterator it18 = arrayListA0t11.iterator();
                                                    while (it18.hasNext()) {
                                                        A01(new C7DT(), (C184678mN) it18.next(), arrayListA0t12);
                                                    }
                                                    c7dq.A08("t_50", arrayListA0t12);
                                                    if (!arrayListA0t12.isEmpty()) {
                                                        z2 = true;
                                                    }
                                                    ArrayList arrayListA0t13 = AnonymousClass001.A0t();
                                                    Iterator it19 = list3.iterator();
                                                    while (it19.hasNext()) {
                                                        AbstractC11850Vz.A05(A00(it19).A06, arrayListA0t13);
                                                    }
                                                    ArrayList arrayListA0t14 = AnonymousClass001.A0t();
                                                    Iterator it20 = arrayListA0t13.iterator();
                                                    while (it20.hasNext()) {
                                                        A01(new C7DU(), (C184678mN) it20.next(), arrayListA0t14);
                                                    }
                                                    c7dq.A08("t_75", arrayListA0t14);
                                                    if (!arrayListA0t14.isEmpty()) {
                                                        z2 = true;
                                                    }
                                                    ArrayList arrayListA0t15 = AnonymousClass001.A0t();
                                                    Iterator it21 = list3.iterator();
                                                    while (it21.hasNext()) {
                                                        AbstractC11850Vz.A05(A00(it21).A04, arrayListA0t15);
                                                    }
                                                    ArrayList arrayListA0t16 = AnonymousClass001.A0t();
                                                    Iterator it22 = arrayListA0t15.iterator();
                                                    while (it22.hasNext()) {
                                                        A01(new C7DS(), (C184678mN) it22.next(), arrayListA0t16);
                                                    }
                                                    c7dq.A08("t_100", arrayListA0t16);
                                                    if (arrayListA0t16.isEmpty() && !z2) {
                                                        c7dq = null;
                                                    }
                                                    C7DV c7dv = new C7DV();
                                                    ArrayList arrayListA0t17 = AnonymousClass001.A0t();
                                                    Iterator it23 = list3.iterator();
                                                    while (it23.hasNext()) {
                                                        AbstractC11850Vz.A05(A00(it23).A03, arrayListA0t17);
                                                    }
                                                    ArrayList arrayListA0t18 = AnonymousClass001.A0t();
                                                    Iterator it24 = arrayListA0t17.iterator();
                                                    while (it24.hasNext()) {
                                                        A01(new C7DX(), (C184678mN) it24.next(), arrayListA0t18);
                                                    }
                                                    c7dv.A08("t_50", arrayListA0t18);
                                                    boolean z3 = !arrayListA0t18.isEmpty();
                                                    ArrayList arrayListA0t19 = AnonymousClass001.A0t();
                                                    Iterator it25 = list3.iterator();
                                                    while (it25.hasNext()) {
                                                        AbstractC11850Vz.A05(A00(it25).A05, arrayListA0t19);
                                                    }
                                                    ArrayList arrayListA0t20 = AnonymousClass001.A0t();
                                                    Iterator it26 = arrayListA0t19.iterator();
                                                    while (it26.hasNext()) {
                                                        A01(new C7DW(), (C184678mN) it26.next(), arrayListA0t20);
                                                    }
                                                    c7dv.A08("t_100", arrayListA0t20);
                                                    if (arrayListA0t20.isEmpty() && !z3) {
                                                        c7dv = null;
                                                    }
                                                    C7DZ c7dz = new C7DZ();
                                                    C152897Da c152897Da = new C152897Da();
                                                    Integer num = c36514HWr.A04;
                                                    c152897Da.A06(C18M.A00(235), num != null ? C18O.A0b(num) : null);
                                                    Integer num2 = c36514HWr.A03;
                                                    c152897Da.A06("absolute_position", num2 != null ? C18O.A0b(num2) : null);
                                                    c7dz.A02(c152897Da, "ranking");
                                                    C7DP c7dp = new C7DP();
                                                    C7DO c7do = new C7DO();
                                                    c7do.A07("id", c36514HWr.A05);
                                                    c7dp.A02(c7do, AbstractC22351AkC.A00(470));
                                                    c62112rgA0A2.A7h(c7dy, "surface");
                                                    Long lA0g = AbstractC18180ln.A0g(str2);
                                                    c62112rgA0A2.A6X(ECE.A00(701), Long.valueOf(lA0g != null ? lA0g.longValue() : -1L));
                                                    c62112rgA0A2.A6X("full_impression_ts", lValueOf);
                                                    c62112rgA0A2.A7h(c7dq, "element_visibility_percent_ts");
                                                    c62112rgA0A2.A7h(c7dv, "screen_coverage_percent_ts");
                                                    c62112rgA0A2.A7h(c7dz, "target");
                                                    c62112rgA0A2.A7h(c7dp, C18M.A00(154));
                                                    c62112rgA0A2.Beo();
                                                }
                                            }
                                            long j6 = c1ye.A00;
                                            if (Systrace.A0F(j6)) {
                                                C0CT.A00(j6, 820237276);
                                            }
                                            if (C30409ELu.A01(c30409ELu)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.analytics.merlin.core.reelsviewer.MessengerReelsViewerVPVProcessor", "onViewabilityImpressionAggregated");
                                                try {
                                                    try {
                                                        MessengerReelsViewerVPVProcessor messengerReelsViewerVPVProcessor = c30409ELu.A01;
                                                        InterfaceC55946Rsz interfaceC55946Rsz4 = op1.A02;
                                                        if (z && "msgr_reels".equals(str)) {
                                                            EnumC39845Ivq enumC39845Ivq3 = EnumC39845Ivq.A07;
                                                            if (interfaceC55946Rsz4 != null && enumC39845Ivq3 == interfaceC55946Rsz4.DEY()) {
                                                                BWQ bwq = (BWQ) interfaceC55946Rsz4;
                                                                List list4 = op1.A07;
                                                                ArrayList arrayListA0t21 = AnonymousClass001.A0t();
                                                                Iterator it27 = list4.iterator();
                                                                while (it27.hasNext()) {
                                                                    AbstractC11850Vz.A05(A00(it27).A04, arrayListA0t21);
                                                                }
                                                                if (AbstractC51269Op3.A00(arrayListA0t21) >= 250) {
                                                                    Long lA002 = AbstractC53010Pxn.A00(c51268Op2);
                                                                    if (lA002 == null) {
                                                                        throw AnonymousClass001.A0O();
                                                                    }
                                                                    MessengerReelsViewerVPVProcessor.A00(messengerReelsViewerVPVProcessor, bwq.A01, bwq.A02, bwq.A00, (int) AbstractC93734aB.A07(lA002.longValue()));
                                                                }
                                                            }
                                                        }
                                                        long j7 = c1ye.A00;
                                                        if (Systrace.A0F(j7)) {
                                                            C0CT.A00(j7, 820237276);
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                }
                                            }
                                            return;
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                            }
                        } else if (C30409ELu.A02(c30409ELu)) {
                        }
                    } catch (Exception e4) {
                        throw e4;
                    }
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                }
            } else if (!C30409ELu.A00(c30409ELu)) {
            }
            C0CT.A00(j, 820237276);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
