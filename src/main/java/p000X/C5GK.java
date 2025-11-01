package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5GK */
/* loaded from: classes4.dex */
public final class C5GK {
    /* JADX WARN: Removed duplicated region for block: B:359:0x0125 A[Catch: all -> 0x0577, TRY_ENTER, TryCatch #10 {all -> 0x0577, blocks: (B:321:0x005b, B:323:0x0065, B:325:0x006b, B:584:0x054a, B:586:0x0552, B:594:0x0564, B:597:0x056f, B:598:0x0572, B:327:0x008a, B:329:0x0092, B:331:0x0096, B:352:0x00dd, B:354:0x00e5, B:349:0x00d3, B:355:0x00eb, B:357:0x00f1, B:359:0x0125, B:361:0x012d, B:363:0x0133, B:365:0x0151, B:367:0x0159, B:369:0x015f, B:375:0x0193, B:377:0x019b, B:379:0x01a1, B:385:0x01d5, B:387:0x01e1, B:389:0x01e7, B:391:0x020c, B:393:0x0214, B:395:0x021a, B:397:0x0235, B:399:0x023d, B:401:0x0241, B:423:0x0289, B:420:0x027f, B:424:0x028c, B:426:0x0292, B:428:0x02ad, B:430:0x02b5, B:432:0x02bb, B:434:0x02d6, B:436:0x02de, B:438:0x02e4, B:440:0x02ff, B:442:0x0307, B:444:0x030b, B:466:0x0353, B:463:0x0349, B:467:0x0356, B:469:0x035c, B:471:0x0377, B:473:0x037f, B:475:0x0385, B:477:0x03a0, B:479:0x03a8, B:481:0x03ac, B:502:0x03f3, B:499:0x03e9, B:503:0x03f6, B:505:0x03fc, B:507:0x0414, B:509:0x041c, B:511:0x0420, B:532:0x0467, B:529:0x045d, B:533:0x046a, B:535:0x0470, B:537:0x0488, B:539:0x0490, B:541:0x0494, B:573:0x0500, B:570:0x04f4, B:574:0x0503, B:576:0x0509, B:578:0x0521, B:580:0x052d, B:582:0x0533, B:326:0x0074, B:592:0x0562, B:358:0x00fa, B:364:0x013c, B:370:0x0168, B:372:0x0175, B:373:0x0186, B:374:0x018a, B:380:0x01aa, B:382:0x01b7, B:383:0x01c8, B:384:0x01cc, B:390:0x01f0, B:396:0x0223, B:427:0x029b, B:433:0x02c4, B:439:0x02ed, B:470:0x0365, B:476:0x038e, B:506:0x0405, B:536:0x0479, B:577:0x0512, B:583:0x053c, B:482:0x03b8, B:484:0x03c0, B:492:0x03da, B:494:0x03df, B:493:0x03dd, B:485:0x03c5, B:487:0x03cb, B:489:0x03cf, B:490:0x03d4, B:496:0x03e3, B:497:0x03e7, B:445:0x0317, B:447:0x031f, B:457:0x033d, B:458:0x033f, B:456:0x033a, B:448:0x0324, B:450:0x032a, B:452:0x032e, B:453:0x0333, B:460:0x0343, B:461:0x0347, B:332:0x00a2, B:334:0x00aa, B:342:0x00c4, B:344:0x00c9, B:343:0x00c7, B:335:0x00af, B:337:0x00b5, B:339:0x00b9, B:340:0x00be, B:346:0x00cd, B:347:0x00d1, B:542:0x04a0, B:544:0x04a8, B:558:0x04de, B:560:0x04e3, B:559:0x04e1, B:545:0x04ad, B:547:0x04b3, B:549:0x04b7, B:550:0x04bc, B:556:0x04d6, B:553:0x04c2, B:555:0x04d3, B:564:0x04e9, B:565:0x04ec, B:567:0x04ee, B:568:0x04f2, B:512:0x042c, B:514:0x0434, B:522:0x044e, B:524:0x0453, B:523:0x0451, B:515:0x0439, B:517:0x043f, B:519:0x0443, B:520:0x0448, B:526:0x0457, B:527:0x045b, B:402:0x024d, B:404:0x0255, B:414:0x0273, B:415:0x0275, B:413:0x0270, B:405:0x025a, B:407:0x0260, B:409:0x0264, B:410:0x0269, B:417:0x0279, B:418:0x027d), top: B:617:0x005b, inners: #1, #4, #5, #8, #9, #12, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x02ad A[Catch: all -> 0x0577, TRY_ENTER, TryCatch #10 {all -> 0x0577, blocks: (B:321:0x005b, B:323:0x0065, B:325:0x006b, B:584:0x054a, B:586:0x0552, B:594:0x0564, B:597:0x056f, B:598:0x0572, B:327:0x008a, B:329:0x0092, B:331:0x0096, B:352:0x00dd, B:354:0x00e5, B:349:0x00d3, B:355:0x00eb, B:357:0x00f1, B:359:0x0125, B:361:0x012d, B:363:0x0133, B:365:0x0151, B:367:0x0159, B:369:0x015f, B:375:0x0193, B:377:0x019b, B:379:0x01a1, B:385:0x01d5, B:387:0x01e1, B:389:0x01e7, B:391:0x020c, B:393:0x0214, B:395:0x021a, B:397:0x0235, B:399:0x023d, B:401:0x0241, B:423:0x0289, B:420:0x027f, B:424:0x028c, B:426:0x0292, B:428:0x02ad, B:430:0x02b5, B:432:0x02bb, B:434:0x02d6, B:436:0x02de, B:438:0x02e4, B:440:0x02ff, B:442:0x0307, B:444:0x030b, B:466:0x0353, B:463:0x0349, B:467:0x0356, B:469:0x035c, B:471:0x0377, B:473:0x037f, B:475:0x0385, B:477:0x03a0, B:479:0x03a8, B:481:0x03ac, B:502:0x03f3, B:499:0x03e9, B:503:0x03f6, B:505:0x03fc, B:507:0x0414, B:509:0x041c, B:511:0x0420, B:532:0x0467, B:529:0x045d, B:533:0x046a, B:535:0x0470, B:537:0x0488, B:539:0x0490, B:541:0x0494, B:573:0x0500, B:570:0x04f4, B:574:0x0503, B:576:0x0509, B:578:0x0521, B:580:0x052d, B:582:0x0533, B:326:0x0074, B:592:0x0562, B:358:0x00fa, B:364:0x013c, B:370:0x0168, B:372:0x0175, B:373:0x0186, B:374:0x018a, B:380:0x01aa, B:382:0x01b7, B:383:0x01c8, B:384:0x01cc, B:390:0x01f0, B:396:0x0223, B:427:0x029b, B:433:0x02c4, B:439:0x02ed, B:470:0x0365, B:476:0x038e, B:506:0x0405, B:536:0x0479, B:577:0x0512, B:583:0x053c, B:482:0x03b8, B:484:0x03c0, B:492:0x03da, B:494:0x03df, B:493:0x03dd, B:485:0x03c5, B:487:0x03cb, B:489:0x03cf, B:490:0x03d4, B:496:0x03e3, B:497:0x03e7, B:445:0x0317, B:447:0x031f, B:457:0x033d, B:458:0x033f, B:456:0x033a, B:448:0x0324, B:450:0x032a, B:452:0x032e, B:453:0x0333, B:460:0x0343, B:461:0x0347, B:332:0x00a2, B:334:0x00aa, B:342:0x00c4, B:344:0x00c9, B:343:0x00c7, B:335:0x00af, B:337:0x00b5, B:339:0x00b9, B:340:0x00be, B:346:0x00cd, B:347:0x00d1, B:542:0x04a0, B:544:0x04a8, B:558:0x04de, B:560:0x04e3, B:559:0x04e1, B:545:0x04ad, B:547:0x04b3, B:549:0x04b7, B:550:0x04bc, B:556:0x04d6, B:553:0x04c2, B:555:0x04d3, B:564:0x04e9, B:565:0x04ec, B:567:0x04ee, B:568:0x04f2, B:512:0x042c, B:514:0x0434, B:522:0x044e, B:524:0x0453, B:523:0x0451, B:515:0x0439, B:517:0x043f, B:519:0x0443, B:520:0x0448, B:526:0x0457, B:527:0x045b, B:402:0x024d, B:404:0x0255, B:414:0x0273, B:415:0x0275, B:413:0x0270, B:405:0x025a, B:407:0x0260, B:409:0x0264, B:410:0x0269, B:417:0x0279, B:418:0x027d), top: B:617:0x005b, inners: #1, #4, #5, #8, #9, #12, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0377 A[Catch: all -> 0x0577, TRY_ENTER, TryCatch #10 {all -> 0x0577, blocks: (B:321:0x005b, B:323:0x0065, B:325:0x006b, B:584:0x054a, B:586:0x0552, B:594:0x0564, B:597:0x056f, B:598:0x0572, B:327:0x008a, B:329:0x0092, B:331:0x0096, B:352:0x00dd, B:354:0x00e5, B:349:0x00d3, B:355:0x00eb, B:357:0x00f1, B:359:0x0125, B:361:0x012d, B:363:0x0133, B:365:0x0151, B:367:0x0159, B:369:0x015f, B:375:0x0193, B:377:0x019b, B:379:0x01a1, B:385:0x01d5, B:387:0x01e1, B:389:0x01e7, B:391:0x020c, B:393:0x0214, B:395:0x021a, B:397:0x0235, B:399:0x023d, B:401:0x0241, B:423:0x0289, B:420:0x027f, B:424:0x028c, B:426:0x0292, B:428:0x02ad, B:430:0x02b5, B:432:0x02bb, B:434:0x02d6, B:436:0x02de, B:438:0x02e4, B:440:0x02ff, B:442:0x0307, B:444:0x030b, B:466:0x0353, B:463:0x0349, B:467:0x0356, B:469:0x035c, B:471:0x0377, B:473:0x037f, B:475:0x0385, B:477:0x03a0, B:479:0x03a8, B:481:0x03ac, B:502:0x03f3, B:499:0x03e9, B:503:0x03f6, B:505:0x03fc, B:507:0x0414, B:509:0x041c, B:511:0x0420, B:532:0x0467, B:529:0x045d, B:533:0x046a, B:535:0x0470, B:537:0x0488, B:539:0x0490, B:541:0x0494, B:573:0x0500, B:570:0x04f4, B:574:0x0503, B:576:0x0509, B:578:0x0521, B:580:0x052d, B:582:0x0533, B:326:0x0074, B:592:0x0562, B:358:0x00fa, B:364:0x013c, B:370:0x0168, B:372:0x0175, B:373:0x0186, B:374:0x018a, B:380:0x01aa, B:382:0x01b7, B:383:0x01c8, B:384:0x01cc, B:390:0x01f0, B:396:0x0223, B:427:0x029b, B:433:0x02c4, B:439:0x02ed, B:470:0x0365, B:476:0x038e, B:506:0x0405, B:536:0x0479, B:577:0x0512, B:583:0x053c, B:482:0x03b8, B:484:0x03c0, B:492:0x03da, B:494:0x03df, B:493:0x03dd, B:485:0x03c5, B:487:0x03cb, B:489:0x03cf, B:490:0x03d4, B:496:0x03e3, B:497:0x03e7, B:445:0x0317, B:447:0x031f, B:457:0x033d, B:458:0x033f, B:456:0x033a, B:448:0x0324, B:450:0x032a, B:452:0x032e, B:453:0x0333, B:460:0x0343, B:461:0x0347, B:332:0x00a2, B:334:0x00aa, B:342:0x00c4, B:344:0x00c9, B:343:0x00c7, B:335:0x00af, B:337:0x00b5, B:339:0x00b9, B:340:0x00be, B:346:0x00cd, B:347:0x00d1, B:542:0x04a0, B:544:0x04a8, B:558:0x04de, B:560:0x04e3, B:559:0x04e1, B:545:0x04ad, B:547:0x04b3, B:549:0x04b7, B:550:0x04bc, B:556:0x04d6, B:553:0x04c2, B:555:0x04d3, B:564:0x04e9, B:565:0x04ec, B:567:0x04ee, B:568:0x04f2, B:512:0x042c, B:514:0x0434, B:522:0x044e, B:524:0x0453, B:523:0x0451, B:515:0x0439, B:517:0x043f, B:519:0x0443, B:520:0x0448, B:526:0x0457, B:527:0x045b, B:402:0x024d, B:404:0x0255, B:414:0x0273, B:415:0x0275, B:413:0x0270, B:405:0x025a, B:407:0x0260, B:409:0x0264, B:410:0x0269, B:417:0x0279, B:418:0x027d), top: B:617:0x005b, inners: #1, #4, #5, #8, #9, #12, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0414 A[Catch: all -> 0x0577, TRY_ENTER, TryCatch #10 {all -> 0x0577, blocks: (B:321:0x005b, B:323:0x0065, B:325:0x006b, B:584:0x054a, B:586:0x0552, B:594:0x0564, B:597:0x056f, B:598:0x0572, B:327:0x008a, B:329:0x0092, B:331:0x0096, B:352:0x00dd, B:354:0x00e5, B:349:0x00d3, B:355:0x00eb, B:357:0x00f1, B:359:0x0125, B:361:0x012d, B:363:0x0133, B:365:0x0151, B:367:0x0159, B:369:0x015f, B:375:0x0193, B:377:0x019b, B:379:0x01a1, B:385:0x01d5, B:387:0x01e1, B:389:0x01e7, B:391:0x020c, B:393:0x0214, B:395:0x021a, B:397:0x0235, B:399:0x023d, B:401:0x0241, B:423:0x0289, B:420:0x027f, B:424:0x028c, B:426:0x0292, B:428:0x02ad, B:430:0x02b5, B:432:0x02bb, B:434:0x02d6, B:436:0x02de, B:438:0x02e4, B:440:0x02ff, B:442:0x0307, B:444:0x030b, B:466:0x0353, B:463:0x0349, B:467:0x0356, B:469:0x035c, B:471:0x0377, B:473:0x037f, B:475:0x0385, B:477:0x03a0, B:479:0x03a8, B:481:0x03ac, B:502:0x03f3, B:499:0x03e9, B:503:0x03f6, B:505:0x03fc, B:507:0x0414, B:509:0x041c, B:511:0x0420, B:532:0x0467, B:529:0x045d, B:533:0x046a, B:535:0x0470, B:537:0x0488, B:539:0x0490, B:541:0x0494, B:573:0x0500, B:570:0x04f4, B:574:0x0503, B:576:0x0509, B:578:0x0521, B:580:0x052d, B:582:0x0533, B:326:0x0074, B:592:0x0562, B:358:0x00fa, B:364:0x013c, B:370:0x0168, B:372:0x0175, B:373:0x0186, B:374:0x018a, B:380:0x01aa, B:382:0x01b7, B:383:0x01c8, B:384:0x01cc, B:390:0x01f0, B:396:0x0223, B:427:0x029b, B:433:0x02c4, B:439:0x02ed, B:470:0x0365, B:476:0x038e, B:506:0x0405, B:536:0x0479, B:577:0x0512, B:583:0x053c, B:482:0x03b8, B:484:0x03c0, B:492:0x03da, B:494:0x03df, B:493:0x03dd, B:485:0x03c5, B:487:0x03cb, B:489:0x03cf, B:490:0x03d4, B:496:0x03e3, B:497:0x03e7, B:445:0x0317, B:447:0x031f, B:457:0x033d, B:458:0x033f, B:456:0x033a, B:448:0x0324, B:450:0x032a, B:452:0x032e, B:453:0x0333, B:460:0x0343, B:461:0x0347, B:332:0x00a2, B:334:0x00aa, B:342:0x00c4, B:344:0x00c9, B:343:0x00c7, B:335:0x00af, B:337:0x00b5, B:339:0x00b9, B:340:0x00be, B:346:0x00cd, B:347:0x00d1, B:542:0x04a0, B:544:0x04a8, B:558:0x04de, B:560:0x04e3, B:559:0x04e1, B:545:0x04ad, B:547:0x04b3, B:549:0x04b7, B:550:0x04bc, B:556:0x04d6, B:553:0x04c2, B:555:0x04d3, B:564:0x04e9, B:565:0x04ec, B:567:0x04ee, B:568:0x04f2, B:512:0x042c, B:514:0x0434, B:522:0x044e, B:524:0x0453, B:523:0x0451, B:515:0x0439, B:517:0x043f, B:519:0x0443, B:520:0x0448, B:526:0x0457, B:527:0x045b, B:402:0x024d, B:404:0x0255, B:414:0x0273, B:415:0x0275, B:413:0x0270, B:405:0x025a, B:407:0x0260, B:409:0x0264, B:410:0x0269, B:417:0x0279, B:418:0x027d), top: B:617:0x005b, inners: #1, #4, #5, #8, #9, #12, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0488 A[Catch: all -> 0x0577, TRY_ENTER, TryCatch #10 {all -> 0x0577, blocks: (B:321:0x005b, B:323:0x0065, B:325:0x006b, B:584:0x054a, B:586:0x0552, B:594:0x0564, B:597:0x056f, B:598:0x0572, B:327:0x008a, B:329:0x0092, B:331:0x0096, B:352:0x00dd, B:354:0x00e5, B:349:0x00d3, B:355:0x00eb, B:357:0x00f1, B:359:0x0125, B:361:0x012d, B:363:0x0133, B:365:0x0151, B:367:0x0159, B:369:0x015f, B:375:0x0193, B:377:0x019b, B:379:0x01a1, B:385:0x01d5, B:387:0x01e1, B:389:0x01e7, B:391:0x020c, B:393:0x0214, B:395:0x021a, B:397:0x0235, B:399:0x023d, B:401:0x0241, B:423:0x0289, B:420:0x027f, B:424:0x028c, B:426:0x0292, B:428:0x02ad, B:430:0x02b5, B:432:0x02bb, B:434:0x02d6, B:436:0x02de, B:438:0x02e4, B:440:0x02ff, B:442:0x0307, B:444:0x030b, B:466:0x0353, B:463:0x0349, B:467:0x0356, B:469:0x035c, B:471:0x0377, B:473:0x037f, B:475:0x0385, B:477:0x03a0, B:479:0x03a8, B:481:0x03ac, B:502:0x03f3, B:499:0x03e9, B:503:0x03f6, B:505:0x03fc, B:507:0x0414, B:509:0x041c, B:511:0x0420, B:532:0x0467, B:529:0x045d, B:533:0x046a, B:535:0x0470, B:537:0x0488, B:539:0x0490, B:541:0x0494, B:573:0x0500, B:570:0x04f4, B:574:0x0503, B:576:0x0509, B:578:0x0521, B:580:0x052d, B:582:0x0533, B:326:0x0074, B:592:0x0562, B:358:0x00fa, B:364:0x013c, B:370:0x0168, B:372:0x0175, B:373:0x0186, B:374:0x018a, B:380:0x01aa, B:382:0x01b7, B:383:0x01c8, B:384:0x01cc, B:390:0x01f0, B:396:0x0223, B:427:0x029b, B:433:0x02c4, B:439:0x02ed, B:470:0x0365, B:476:0x038e, B:506:0x0405, B:536:0x0479, B:577:0x0512, B:583:0x053c, B:482:0x03b8, B:484:0x03c0, B:492:0x03da, B:494:0x03df, B:493:0x03dd, B:485:0x03c5, B:487:0x03cb, B:489:0x03cf, B:490:0x03d4, B:496:0x03e3, B:497:0x03e7, B:445:0x0317, B:447:0x031f, B:457:0x033d, B:458:0x033f, B:456:0x033a, B:448:0x0324, B:450:0x032a, B:452:0x032e, B:453:0x0333, B:460:0x0343, B:461:0x0347, B:332:0x00a2, B:334:0x00aa, B:342:0x00c4, B:344:0x00c9, B:343:0x00c7, B:335:0x00af, B:337:0x00b5, B:339:0x00b9, B:340:0x00be, B:346:0x00cd, B:347:0x00d1, B:542:0x04a0, B:544:0x04a8, B:558:0x04de, B:560:0x04e3, B:559:0x04e1, B:545:0x04ad, B:547:0x04b3, B:549:0x04b7, B:550:0x04bc, B:556:0x04d6, B:553:0x04c2, B:555:0x04d3, B:564:0x04e9, B:565:0x04ec, B:567:0x04ee, B:568:0x04f2, B:512:0x042c, B:514:0x0434, B:522:0x044e, B:524:0x0453, B:523:0x0451, B:515:0x0439, B:517:0x043f, B:519:0x0443, B:520:0x0448, B:526:0x0457, B:527:0x045b, B:402:0x024d, B:404:0x0255, B:414:0x0273, B:415:0x0275, B:413:0x0270, B:405:0x025a, B:407:0x0260, B:409:0x0264, B:410:0x0269, B:417:0x0279, B:418:0x027d), top: B:617:0x005b, inners: #1, #4, #5, #8, #9, #12, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0521 A[Catch: all -> 0x0577, TRY_ENTER, TryCatch #10 {all -> 0x0577, blocks: (B:321:0x005b, B:323:0x0065, B:325:0x006b, B:584:0x054a, B:586:0x0552, B:594:0x0564, B:597:0x056f, B:598:0x0572, B:327:0x008a, B:329:0x0092, B:331:0x0096, B:352:0x00dd, B:354:0x00e5, B:349:0x00d3, B:355:0x00eb, B:357:0x00f1, B:359:0x0125, B:361:0x012d, B:363:0x0133, B:365:0x0151, B:367:0x0159, B:369:0x015f, B:375:0x0193, B:377:0x019b, B:379:0x01a1, B:385:0x01d5, B:387:0x01e1, B:389:0x01e7, B:391:0x020c, B:393:0x0214, B:395:0x021a, B:397:0x0235, B:399:0x023d, B:401:0x0241, B:423:0x0289, B:420:0x027f, B:424:0x028c, B:426:0x0292, B:428:0x02ad, B:430:0x02b5, B:432:0x02bb, B:434:0x02d6, B:436:0x02de, B:438:0x02e4, B:440:0x02ff, B:442:0x0307, B:444:0x030b, B:466:0x0353, B:463:0x0349, B:467:0x0356, B:469:0x035c, B:471:0x0377, B:473:0x037f, B:475:0x0385, B:477:0x03a0, B:479:0x03a8, B:481:0x03ac, B:502:0x03f3, B:499:0x03e9, B:503:0x03f6, B:505:0x03fc, B:507:0x0414, B:509:0x041c, B:511:0x0420, B:532:0x0467, B:529:0x045d, B:533:0x046a, B:535:0x0470, B:537:0x0488, B:539:0x0490, B:541:0x0494, B:573:0x0500, B:570:0x04f4, B:574:0x0503, B:576:0x0509, B:578:0x0521, B:580:0x052d, B:582:0x0533, B:326:0x0074, B:592:0x0562, B:358:0x00fa, B:364:0x013c, B:370:0x0168, B:372:0x0175, B:373:0x0186, B:374:0x018a, B:380:0x01aa, B:382:0x01b7, B:383:0x01c8, B:384:0x01cc, B:390:0x01f0, B:396:0x0223, B:427:0x029b, B:433:0x02c4, B:439:0x02ed, B:470:0x0365, B:476:0x038e, B:506:0x0405, B:536:0x0479, B:577:0x0512, B:583:0x053c, B:482:0x03b8, B:484:0x03c0, B:492:0x03da, B:494:0x03df, B:493:0x03dd, B:485:0x03c5, B:487:0x03cb, B:489:0x03cf, B:490:0x03d4, B:496:0x03e3, B:497:0x03e7, B:445:0x0317, B:447:0x031f, B:457:0x033d, B:458:0x033f, B:456:0x033a, B:448:0x0324, B:450:0x032a, B:452:0x032e, B:453:0x0333, B:460:0x0343, B:461:0x0347, B:332:0x00a2, B:334:0x00aa, B:342:0x00c4, B:344:0x00c9, B:343:0x00c7, B:335:0x00af, B:337:0x00b5, B:339:0x00b9, B:340:0x00be, B:346:0x00cd, B:347:0x00d1, B:542:0x04a0, B:544:0x04a8, B:558:0x04de, B:560:0x04e3, B:559:0x04e1, B:545:0x04ad, B:547:0x04b3, B:549:0x04b7, B:550:0x04bc, B:556:0x04d6, B:553:0x04c2, B:555:0x04d3, B:564:0x04e9, B:565:0x04ec, B:567:0x04ee, B:568:0x04f2, B:512:0x042c, B:514:0x0434, B:522:0x044e, B:524:0x0453, B:523:0x0451, B:515:0x0439, B:517:0x043f, B:519:0x0443, B:520:0x0448, B:526:0x0457, B:527:0x045b, B:402:0x024d, B:404:0x0255, B:414:0x0273, B:415:0x0275, B:413:0x0270, B:405:0x025a, B:407:0x0260, B:409:0x0264, B:410:0x0269, B:417:0x0279, B:418:0x027d), top: B:617:0x005b, inners: #1, #4, #5, #8, #9, #12, #15 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53622aC A00(final Context context, EnumC53342Zk enumC53342Zk, final MigColorScheme migColorScheme, EnumC53632aD enumC53632aD, final String str, float f, int i) {
        long j;
        int i2;
        InterfaceC162657j7 interfaceC162657j7;
        boolean zBooleanValue;
        Boolean bool;
        boolean zA00;
        Boolean bool2;
        boolean zA002;
        Boolean bool3;
        boolean zA003;
        Boolean bool4;
        boolean zA004;
        Boolean bool5;
        InterfaceC162657j7 interfaceC162657j72;
        InterfaceC162657j7 interfaceC162657j73;
        boolean zA005;
        Boolean bool6;
        boolean zA0F;
        EnumC53632aD enumC53632aD2 = enumC53632aD;
        int iA00 = C0CS.A00(context, i);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final Integer num = null;
        C5GN c5gn = (C5GN) C1Y5.A00("com_facebook_mig_profileimage_plugins_interfaces_badge_BadgeInterfaceSpec", "Badge", new Object[]{C1BN.A06(interfaceC90234Iy)});
        C53612aB c53612aB = C53612aB.A0C;
        C53622aC c53622aC = new C53622aC();
        c53622aC.A08 = C0RG.A0C;
        c53622aC.A03 = iA00;
        c53622aC.A04 = iA00;
        if (enumC53632aD == null) {
            enumC53632aD2 = EnumC53632aD.BOTTOM_RIGHT;
        }
        c53622aC.A07 = enumC53632aD2;
        String string = enumC53342Zk.toString();
        final EnumC51172Oe enumC51172Oe = enumC53342Zk.tileBadge;
        C5GO c5go = c5gn.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c5go.A0L;
        c1ye.A05("mig.profileimage.badge.BadgeInterfaceSpec", "getBadgeConfiguration");
        try {
            try {
                try {
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i2 = 820237276;
            }
            if (!string.equals("ACTIVE_NOW") || !C5GO.A03(c5go)) {
                if (string.equals("RECENTLY_ACTIVE")) {
                    if (c5go.A03 == null) {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.presence.badge.recentlyactive.RecentlyActiveBadgeImplementation");
                        try {
                            try {
                                Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.presence.plugins.badge.PresenceBadgeKillSwitch");
                                if (boolBZU != null) {
                                    zA005 = boolBZU.booleanValue();
                                } else {
                                    int i3 = C1Y5.A00;
                                    zA005 = (C5GP.A00 != i3 || (bool6 = C5GP.A01) == null) ? C5GP.A00(c1ye, atomicInteger, i3) : bool6.booleanValue();
                                }
                                c5go.A03 = zA005 ? C1Y5.A02 : C1Y5.A03;
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, -1763805368);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        } catch (Exception e2) {
                            c5go.A03 = C1Y5.A03;
                            throw e2;
                        }
                    }
                    if (c5go.A03 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.presence.badge.recentlyactive.RecentlyActiveBadgeImplementation", "getBadgeConfiguration");
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(enumC51172Oe, 1);
                        C24750yX.A0G(migColorScheme, 4);
                        AbstractC272018e.A05(67736);
                        final int iAXW = migColorScheme.AXW();
                        final int iAXM = migColorScheme.AXM();
                        final int iA002 = C0CS.A00(context, f);
                        final int iBHB = migColorScheme.BHB();
                        interfaceC162657j7 = new InterfaceC162657j7(str, iAXW, iAXM, iA002, iBHB) { // from class: X.5ud
                            public final int A00;
                            public final int A01;
                            public final int A02;
                            public final int A03;
                            public final String A04;

                            {
                                this.A03 = iAXW;
                                this.A02 = iAXM;
                                this.A04 = str;
                                this.A01 = iA002;
                                this.A00 = iBHB;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A06 = this.A03;
                                c53622aC2.A02 = this.A02;
                                c53622aC2.A09 = this.A04;
                                c53622aC2.A01 = this.A01;
                                c53622aC2.A00 = this.A00;
                            }
                        };
                    }
                } else if (string.equals("TINCAN") && C5GO.A09(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.tincan.core.badge.TincanBadgeImplementation", "getBadgeConfiguration");
                    C18O.A1M(enumC51172Oe, 1, migColorScheme);
                    final int i4 = C01892.msgr_ic_lock_badge;
                    final Integer numValueOf = Integer.valueOf(migColorScheme.BCC());
                    interfaceC162657j7 = new InterfaceC162657j7(enumC51172Oe, numValueOf, i4) { // from class: X.3SI
                        public final int A00;
                        public final EnumC51172Oe A01;
                        public final Integer A02;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = i4;
                            this.A02 = numValueOf;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A00(this.A01, this.A00);
                            Integer num2 = this.A02;
                            if (num2 != null) {
                                c53622aC2.A05 = num2.intValue();
                            }
                        }
                    };
                } else if (string.equals("FACEBOOK_APP") && C5GO.A00(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.fxcal.badges.facebook.FacebookAppBadgeImplementation", "getBadgeConfiguration");
                    C18O.A1M(enumC51172Oe, 1, migColorScheme);
                    if (C0BV.A01(migColorScheme.BHB())) {
                        final C79803nG c79803nG = new C79803nG(C01892.fx_app_glyphs_fb_regular, migColorScheme.AYk(), 0);
                        interfaceC162657j73 = new InterfaceC162657j7(c79803nG, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c79803nG;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    } else {
                        final int i5 = C01892.fx_app_glyphs_fb_regular;
                        interfaceC162657j73 = new InterfaceC162657j7(enumC51172Oe, num, i5) { // from class: X.3SI
                            public final int A00;
                            public final EnumC51172Oe A01;
                            public final Integer A02;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = i5;
                                this.A02 = num;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A00(this.A01, this.A00);
                                Integer num2 = this.A02;
                                if (num2 != null) {
                                    c53622aC2.A05 = num2.intValue();
                                }
                            }
                        };
                    }
                    interfaceC162657j7 = interfaceC162657j73;
                } else if (string.equals("INSTAGRAM_APP") && C5GO.A01(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.fxcal.badges.instagram.InstagramAppBadgeImplementation", "getBadgeConfiguration");
                    C18O.A1M(enumC51172Oe, 1, migColorScheme);
                    if (C0BV.A01(migColorScheme.BHB())) {
                        final C79803nG c79803nG2 = new C79803nG(C01892.fx_app_glyphs_ig_regular, migColorScheme.AYk(), 0);
                        interfaceC162657j72 = new InterfaceC162657j7(c79803nG2, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c79803nG2;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    } else {
                        final int i6 = C01892.fx_app_glyphs_ig_regular;
                        interfaceC162657j72 = new InterfaceC162657j7(enumC51172Oe, num, i6) { // from class: X.3SI
                            public final int A00;
                            public final EnumC51172Oe A01;
                            public final Integer A02;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = i6;
                                this.A02 = num;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A00(this.A01, this.A00);
                                Integer num2 = this.A02;
                                if (num2 != null) {
                                    c53622aC2.A05 = num2.intValue();
                                }
                            }
                        };
                    }
                    interfaceC162657j7 = interfaceC162657j72;
                } else if (string.equals(C18M.A00(833)) && C5GO.A02(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.integrity.threadwarnings.core.badge.ReportedUserBadgeImplementation", "getBadgeConfiguration");
                    C24750yX.A0G(enumC51172Oe, 0);
                    C24750yX.A0G(migColorScheme, 1);
                    final C21321AHd c21321AHd = new C21321AHd(migColorScheme, AbstractC93754aD.A0O().A04(EnumC34131dQ.A1h));
                    interfaceC162657j7 = new InterfaceC162657j7(c21321AHd, enumC51172Oe) { // from class: X.5GR
                        public final InterfaceC53942ai A00;
                        public final EnumC51172Oe A01;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = c21321AHd;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A0B.put(this.A01, this.A00);
                        }
                    };
                } else if (string.equals("EMOJI_BIRTHDAY") && C5GO.A05(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.sharing.contentdiscovery.core.badge.birthday.LifeEventBirthdayBadgeImplementation", "getBadgeConfiguration");
                    C24750yX.A0G(enumC51172Oe, 0);
                    final C21320AHc c21320AHc = new C21320AHc("\u1f382");
                    interfaceC162657j7 = new InterfaceC162657j7(c21320AHc, enumC51172Oe) { // from class: X.5GR
                        public final InterfaceC53942ai A00;
                        public final EnumC51172Oe A01;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = c21320AHc;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A0B.put(this.A01, this.A00);
                        }
                    };
                } else if (string.equals("EMOJI_RELATIONSHIP")) {
                    if (c5go.A04 == null) {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.sharing.contentdiscovery.core.badge.relationship.LifeEventRelationshipBadgeImplementation");
                        try {
                            try {
                                Boolean boolBZU2 = c5go.A0K.BZU("com.facebook.messaging.sharing.contentdiscovery.plugins.core.SharingContentdiscoveryCoreKillSwitch");
                                if (boolBZU2 != null) {
                                    zA004 = boolBZU2.booleanValue();
                                } else {
                                    int i7 = C1Y5.A00;
                                    zA004 = (C7X5.A00 != i7 || (bool5 = C7X5.A01) == null) ? C7X5.A00(c1ye, atomicInteger, i7) : bool5.booleanValue();
                                }
                                c5go.A04 = zA004 ? C1Y5.A02 : C1Y5.A03;
                                C18P.A17(c1ye);
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        } catch (Exception e3) {
                            c5go.A04 = C1Y5.A03;
                            throw e3;
                        }
                    }
                    if (c5go.A04 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.sharing.contentdiscovery.core.badge.relationship.LifeEventRelationshipBadgeImplementation", "getBadgeConfiguration");
                        C24750yX.A0G(enumC51172Oe, 0);
                        final C21320AHc c21320AHc2 = new C21320AHc("\u2764\ufe0f");
                        interfaceC162657j7 = new InterfaceC162657j7(c21320AHc2, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c21320AHc2;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    }
                } else if (string.equals("EMOJI_WORK") && C5GO.A08(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.sharing.contentdiscovery.core.badge.work.LifeEventWorkBadgeImplementation", "getBadgeConfiguration");
                    C24750yX.A0G(enumC51172Oe, 0);
                    final C21320AHc c21320AHc3 = new C21320AHc("\u1f4bc");
                    interfaceC162657j7 = new InterfaceC162657j7(c21320AHc3, enumC51172Oe) { // from class: X.5GR
                        public final InterfaceC53942ai A00;
                        public final EnumC51172Oe A01;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = c21320AHc3;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A0B.put(this.A01, this.A00);
                        }
                    };
                } else if (string.equals("EMOJI_MOVED") && C5GO.A07(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.sharing.contentdiscovery.core.badge.moved.LifeEventMovedBadgeImplementation", "getBadgeConfiguration");
                    C24750yX.A0G(enumC51172Oe, 0);
                    final C21320AHc c21320AHc4 = new C21320AHc("\u1f3e0");
                    interfaceC162657j7 = new InterfaceC162657j7(c21320AHc4, enumC51172Oe) { // from class: X.5GR
                        public final InterfaceC53942ai A00;
                        public final EnumC51172Oe A01;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = c21320AHc4;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A0B.put(this.A01, this.A00);
                        }
                    };
                } else if (string.equals("EMOJI_SCHOOL")) {
                    if (c5go.A05 == null) {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.sharing.contentdiscovery.core.badge.school.LifeEventSchoolBadgeImplementation");
                        try {
                            try {
                                Boolean boolBZU3 = c5go.A0K.BZU("com.facebook.messaging.sharing.contentdiscovery.plugins.core.SharingContentdiscoveryCoreKillSwitch");
                                if (boolBZU3 != null) {
                                    zA003 = boolBZU3.booleanValue();
                                } else {
                                    int i8 = C1Y5.A00;
                                    zA003 = (C7X5.A00 != i8 || (bool4 = C7X5.A01) == null) ? C7X5.A00(c1ye, atomicInteger, i8) : bool4.booleanValue();
                                }
                                c5go.A05 = zA003 ? C1Y5.A02 : C1Y5.A03;
                                C18P.A17(c1ye);
                            } catch (Exception e4) {
                                c5go.A05 = C1Y5.A03;
                                throw e4;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i2 = -1763805368;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    }
                    if (c5go.A05 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.sharing.contentdiscovery.core.badge.school.LifeEventSchoolBadgeImplementation", "getBadgeConfiguration");
                        C24750yX.A0G(enumC51172Oe, 0);
                        final C21320AHc c21320AHc5 = new C21320AHc("\u1f4da");
                        interfaceC162657j7 = new InterfaceC162657j7(c21320AHc5, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c21320AHc5;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    }
                } else if (string.equals("EMOJI_CHECK_IN") && C5GO.A06(c5go)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.sharing.contentdiscovery.core.badge.checkin.LifeEventCheckInBadgeImplementation", "getBadgeConfiguration");
                    C24750yX.A0G(enumC51172Oe, 0);
                    final C21320AHc c21320AHc6 = new C21320AHc("\u1f4cd");
                    interfaceC162657j7 = new InterfaceC162657j7(c21320AHc6, enumC51172Oe) { // from class: X.5GR
                        public final InterfaceC53942ai A00;
                        public final EnumC51172Oe A01;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = c21320AHc6;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A0B.put(this.A01, this.A00);
                        }
                    };
                } else if (string.equals("MEMORIES")) {
                    if (c5go.A00 == null) {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.memories.inboxuibadge.badgeconfig.MemoriesBadgeImplementation");
                        try {
                            try {
                                Boolean boolBZU4 = c5go.A0K.BZU("com.facebook.messaging.memories.plugins.inboxuibadge.MemoriesInboxuibadgeKillSwitch");
                                if (boolBZU4 != null) {
                                    zA002 = boolBZU4.booleanValue();
                                } else {
                                    int i9 = C1Y5.A00;
                                    zA002 = (AbstractC156717Wf.A00 != i9 || (bool3 = AbstractC156717Wf.A01) == null) ? AbstractC156717Wf.A00(c1ye, atomicInteger, i9) : bool3.booleanValue();
                                }
                                c5go.A00 = zA002 ? C1Y5.A02 : C1Y5.A03;
                                C18P.A17(c1ye);
                            } catch (Exception e5) {
                                c5go.A00 = C1Y5.A03;
                                throw e5;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i2 = -1763805368;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    }
                    if (c5go.A00 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.memories.inboxuibadge.badgeconfig.MemoriesBadgeImplementation", "getBadgeConfiguration");
                        C24750yX.A0H(enumC51172Oe, 1, migColorScheme);
                        final C21322AHe c21322AHe = new C21322AHe(migColorScheme, 0);
                        interfaceC162657j7 = new InterfaceC162657j7(c21322AHe, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c21322AHe;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    }
                } else if (string.equals("MEMORIES_SEEN")) {
                    if (c5go.A01 == null) {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.memories.inboxuibadge.seen.MemoriesBadgeSeenImplementation");
                        try {
                            try {
                                Boolean boolBZU5 = c5go.A0K.BZU("com.facebook.messaging.memories.plugins.inboxuibadge.MemoriesInboxuibadgeKillSwitch");
                                if (boolBZU5 != null) {
                                    zA00 = boolBZU5.booleanValue();
                                } else {
                                    int i10 = C1Y5.A00;
                                    zA00 = (AbstractC156717Wf.A00 != i10 || (bool2 = AbstractC156717Wf.A01) == null) ? AbstractC156717Wf.A00(c1ye, atomicInteger, i10) : bool2.booleanValue();
                                }
                                c5go.A01 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                C18P.A17(c1ye);
                            } catch (Throwable th6) {
                                th = th6;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        } catch (Exception e6) {
                            c5go.A01 = C1Y5.A03;
                            throw e6;
                        }
                    }
                    if (c5go.A01 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.memories.inboxuibadge.seen.MemoriesBadgeSeenImplementation", "getBadgeConfiguration");
                        C24750yX.A0H(enumC51172Oe, 1, migColorScheme);
                        final C21322AHe c21322AHe2 = new C21322AHe(migColorScheme, 1);
                        interfaceC162657j7 = new InterfaceC162657j7(c21322AHe2, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c21322AHe2;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    }
                } else if (string.equals("STORY_UPLOAD_FAILED")) {
                    if (c5go.A02 == null) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.montage.badge.stories.StoryUploadFailedBadgeImplementation");
                            try {
                                Boolean boolBZU6 = c5go.A0K.BZU("com.facebook.messaging.montage.plugins.badge.MontageBadgeKillSwitch");
                                if (boolBZU6 != null) {
                                    zBooleanValue = boolBZU6.booleanValue();
                                } else {
                                    int i11 = C1Y5.A00;
                                    int i12 = C7OB.A00;
                                    if (i12 != i11 || (bool = C7OB.A01) == null) {
                                        if (C7OB.A01 == null || i12 != i11) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.montage.badge.MontageBadgeKillSwitch");
                                            try {
                                                try {
                                                    C7OB.A01 = true;
                                                    C7OB.A00 = i11;
                                                } catch (Exception e7) {
                                                    throw e7;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = C7OB.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                c5go.A02 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                                C18P.A17(c1ye);
                            } catch (Exception e8) {
                                c5go.A02 = C1Y5.A03;
                                throw e8;
                            }
                        } finally {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                            }
                            i2 = -1763805368;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    }
                    if (c5go.A02 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.montage.badge.stories.StoryUploadFailedBadgeImplementation", "getBadgeConfiguration");
                        final C21322AHe c21322AHe3 = new C21322AHe(migColorScheme, AbstractC93754aD.A04(enumC51172Oe, migColorScheme, 1));
                        interfaceC162657j7 = new InterfaceC162657j7(c21322AHe3, enumC51172Oe) { // from class: X.5GR
                            public final InterfaceC53942ai A00;
                            public final EnumC51172Oe A01;

                            {
                                this.A01 = enumC51172Oe;
                                this.A00 = c21322AHe3;
                            }

                            @Override // p000X.InterfaceC162657j7
                            public void DJV(C53622aC c53622aC2) {
                                c53622aC2.A0B.put(this.A01, this.A00);
                            }
                        };
                    }
                } else {
                    if (!string.equals(C18M.A00(860)) || !C5GO.A04(c5go)) {
                        return c53622aC;
                    }
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.reels.badge.unseen.UnreadReelsBadgeImplementation", "getBadgeConfiguration");
                    C24750yX.A0H(enumC51172Oe, 1, migColorScheme);
                    final C21322AHe c21322AHe4 = new C21322AHe(migColorScheme, 3);
                    interfaceC162657j7 = new InterfaceC162657j7(c21322AHe4, enumC51172Oe) { // from class: X.5GR
                        public final InterfaceC53942ai A00;
                        public final EnumC51172Oe A01;

                        {
                            this.A01 = enumC51172Oe;
                            this.A00 = c21322AHe4;
                        }

                        @Override // p000X.InterfaceC162657j7
                        public void DJV(C53622aC c53622aC2) {
                            c53622aC2.A0B.put(this.A01, this.A00);
                        }
                    };
                }
                C0CT.A00(j, i2);
                throw th;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.presence.badge.active.ActiveNowBadgeImplementation", "getBadgeConfiguration");
            C24750yX.A0G(context, 0);
            C24750yX.A0G(enumC51172Oe, 1);
            C24750yX.A0G(migColorScheme, 2);
            final InterfaceC53942ai interfaceC53942ai = new InterfaceC53942ai() { // from class: X.5GQ
                @Override // p000X.InterfaceC53942ai
                public Drawable AJZ(Context context2, C53612aB c53612aB2) {
                    ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                    MigColorScheme migColorScheme2 = migColorScheme;
                    Context context3 = context;
                    shapeDrawable.mutate();
                    shapeDrawable.setColorFilter(new PorterDuffColorFilter(migColorScheme2.AXN(), PorterDuff.Mode.SRC_IN));
                    int iA003 = C0CS.A00(context3, 12.0f);
                    shapeDrawable.setIntrinsicWidth(iA003);
                    shapeDrawable.setIntrinsicHeight(iA003);
                    shapeDrawable.setBounds(new Rect(0, 0, shapeDrawable.getIntrinsicWidth(), shapeDrawable.getIntrinsicHeight()));
                    return shapeDrawable;
                }

                @Override // p000X.InterfaceC53942ai
                public int Ab1() {
                    return 0;
                }

                @Override // p000X.InterfaceC53942ai
                public float Ab2() {
                    return 0.0f;
                }
            };
            interfaceC162657j7 = new InterfaceC162657j7(interfaceC53942ai, enumC51172Oe) { // from class: X.5GR
                public final InterfaceC53942ai A00;
                public final EnumC51172Oe A01;

                {
                    this.A01 = enumC51172Oe;
                    this.A00 = interfaceC53942ai;
                }

                @Override // p000X.InterfaceC162657j7
                public void DJV(C53622aC c53622aC2) {
                    c53622aC2.A0B.put(this.A01, this.A00);
                }
            };
            if (zA0F) {
                C0CT.A00(c1ye.A00, 820237276);
            }
            if (interfaceC162657j7 != null) {
                interfaceC162657j7.DJV(c53622aC);
            }
            return c53622aC;
        } finally {
            c1ye.A00();
        }
    }
}
