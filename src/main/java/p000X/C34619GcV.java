package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.nativepagereply.plugins.ctmfolder.dbthreadsummaryiterator.C0157x92983345;
import com.facebook.messaging.nativepagereply.plugins.followup.dbthreadsummaryiterator.C0158x672b5657;
import com.facebook.messaging.nativepagereply.plugins.readbutunresponded.dbthreadsummaryiterator.C0159xf9cbff95;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.facebook.messaging.virtualfolders.plugins.groups.dbthreadsiterator.GroupsVirtualFolderDbThreadSummaryIteratorImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.workchat.virtualfolders.plugins.unread.dbthreadsiterator.UnreadVirtualFolderDbThreadSummaryIteratorImplementation;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GcV */
/* loaded from: classes7.dex */
public final class C34619GcV implements InterfaceC876346d {
    public final C0M4 A00 = C271818c.A00(100301);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0166 A[Catch: all -> 0x0662, TRY_ENTER, TryCatch #1 {all -> 0x0662, blocks: (B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428), top: B:632:0x00b6, outer: #4, inners: #0, #5, #6, #7, #10, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x024a A[Catch: all -> 0x0662, TryCatch #1 {all -> 0x0662, blocks: (B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428), top: B:632:0x00b6, outer: #4, inners: #0, #5, #6, #7, #10, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0314 A[Catch: all -> 0x0662, TryCatch #1 {all -> 0x0662, blocks: (B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428), top: B:632:0x00b6, outer: #4, inners: #0, #5, #6, #7, #10, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x03ae A[Catch: all -> 0x0662, TryCatch #1 {all -> 0x0662, blocks: (B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428), top: B:632:0x00b6, outer: #4, inners: #0, #5, #6, #7, #10, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x046b A[Catch: all -> 0x0656, LOOP:0: B:540:0x0465->B:542:0x046b, LOOP_END, TRY_LEAVE, TryCatch #13 {all -> 0x0656, blocks: (B:540:0x0465, B:542:0x046b, B:615:0x064f, B:616:0x0655), top: B:648:0x00bc, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0497 A[Catch: all -> 0x066f, TryCatch #8 {all -> 0x066f, blocks: (B:346:0x0023, B:348:0x006a, B:350:0x008a, B:352:0x008f, B:544:0x048b, B:546:0x0497, B:548:0x04ad, B:549:0x04b6, B:552:0x04be, B:554:0x04ca, B:555:0x04d6, B:557:0x04dc, B:558:0x04e6, B:560:0x04ec, B:561:0x04fb, B:562:0x0501, B:564:0x0507, B:565:0x0516, B:566:0x0526, B:568:0x052c, B:569:0x0536, B:571:0x053c, B:573:0x054a, B:574:0x0557, B:575:0x055d, B:577:0x0563, B:579:0x0571, B:580:0x057e, B:581:0x0584, B:583:0x058a, B:585:0x0594, B:587:0x059a, B:588:0x05a1, B:590:0x05bf, B:591:0x05d2, B:626:0x0668, B:627:0x066e, B:351:0x008d, B:353:0x0097, B:539:0x0462, B:543:0x0471, B:624:0x0666, B:621:0x065e, B:614:0x064c, B:623:0x0663, B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428, B:540:0x0465, B:542:0x046b, B:615:0x064f, B:616:0x0655, B:619:0x0659), top: B:641:0x0023, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:553:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x04dc A[Catch: all -> 0x066f, TryCatch #8 {all -> 0x066f, blocks: (B:346:0x0023, B:348:0x006a, B:350:0x008a, B:352:0x008f, B:544:0x048b, B:546:0x0497, B:548:0x04ad, B:549:0x04b6, B:552:0x04be, B:554:0x04ca, B:555:0x04d6, B:557:0x04dc, B:558:0x04e6, B:560:0x04ec, B:561:0x04fb, B:562:0x0501, B:564:0x0507, B:565:0x0516, B:566:0x0526, B:568:0x052c, B:569:0x0536, B:571:0x053c, B:573:0x054a, B:574:0x0557, B:575:0x055d, B:577:0x0563, B:579:0x0571, B:580:0x057e, B:581:0x0584, B:583:0x058a, B:585:0x0594, B:587:0x059a, B:588:0x05a1, B:590:0x05bf, B:591:0x05d2, B:626:0x0668, B:627:0x066e, B:351:0x008d, B:353:0x0097, B:539:0x0462, B:543:0x0471, B:624:0x0666, B:621:0x065e, B:614:0x064c, B:623:0x0663, B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428, B:540:0x0465, B:542:0x046b, B:615:0x064f, B:616:0x0655, B:619:0x0659), top: B:641:0x0023, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x052c A[Catch: all -> 0x066f, TryCatch #8 {all -> 0x066f, blocks: (B:346:0x0023, B:348:0x006a, B:350:0x008a, B:352:0x008f, B:544:0x048b, B:546:0x0497, B:548:0x04ad, B:549:0x04b6, B:552:0x04be, B:554:0x04ca, B:555:0x04d6, B:557:0x04dc, B:558:0x04e6, B:560:0x04ec, B:561:0x04fb, B:562:0x0501, B:564:0x0507, B:565:0x0516, B:566:0x0526, B:568:0x052c, B:569:0x0536, B:571:0x053c, B:573:0x054a, B:574:0x0557, B:575:0x055d, B:577:0x0563, B:579:0x0571, B:580:0x057e, B:581:0x0584, B:583:0x058a, B:585:0x0594, B:587:0x059a, B:588:0x05a1, B:590:0x05bf, B:591:0x05d2, B:626:0x0668, B:627:0x066e, B:351:0x008d, B:353:0x0097, B:539:0x0462, B:543:0x0471, B:624:0x0666, B:621:0x065e, B:614:0x064c, B:623:0x0663, B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428, B:540:0x0465, B:542:0x046b, B:615:0x064f, B:616:0x0655, B:619:0x0659), top: B:641:0x0023, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x05bf A[Catch: all -> 0x066f, TryCatch #8 {all -> 0x066f, blocks: (B:346:0x0023, B:348:0x006a, B:350:0x008a, B:352:0x008f, B:544:0x048b, B:546:0x0497, B:548:0x04ad, B:549:0x04b6, B:552:0x04be, B:554:0x04ca, B:555:0x04d6, B:557:0x04dc, B:558:0x04e6, B:560:0x04ec, B:561:0x04fb, B:562:0x0501, B:564:0x0507, B:565:0x0516, B:566:0x0526, B:568:0x052c, B:569:0x0536, B:571:0x053c, B:573:0x054a, B:574:0x0557, B:575:0x055d, B:577:0x0563, B:579:0x0571, B:580:0x057e, B:581:0x0584, B:583:0x058a, B:585:0x0594, B:587:0x059a, B:588:0x05a1, B:590:0x05bf, B:591:0x05d2, B:626:0x0668, B:627:0x066e, B:351:0x008d, B:353:0x0097, B:539:0x0462, B:543:0x0471, B:624:0x0666, B:621:0x065e, B:614:0x064c, B:623:0x0663, B:354:0x00b6, B:356:0x00be, B:358:0x00c2, B:372:0x0100, B:383:0x011e, B:380:0x0114, B:612:0x0648, B:613:0x064b, B:384:0x0121, B:386:0x0127, B:536:0x0454, B:538:0x045c, B:609:0x063d, B:388:0x0166, B:390:0x016e, B:392:0x0172, B:406:0x01ae, B:417:0x01cc, B:414:0x01c2, B:418:0x01cf, B:420:0x01d5, B:422:0x0240, B:425:0x024a, B:427:0x0252, B:429:0x0256, B:443:0x0296, B:454:0x02b4, B:451:0x02aa, B:455:0x02b7, B:457:0x02bd, B:459:0x030a, B:462:0x0314, B:464:0x031c, B:466:0x0320, B:480:0x035c, B:491:0x037a, B:488:0x0370, B:492:0x037d, B:494:0x0383, B:496:0x03a4, B:499:0x03ae, B:501:0x03b6, B:503:0x03ba, B:517:0x03f6, B:528:0x0417, B:525:0x040a, B:529:0x041a, B:531:0x0420, B:533:0x044b, B:393:0x017e, B:395:0x0182, B:397:0x0188, B:405:0x01a2, B:407:0x01b1, B:409:0x01b8, B:408:0x01b6, B:398:0x018d, B:400:0x0193, B:402:0x0197, B:403:0x019c, B:411:0x01bc, B:412:0x01c0, B:504:0x03c6, B:506:0x03ca, B:508:0x03d0, B:516:0x03ea, B:518:0x03f9, B:520:0x0400, B:519:0x03fe, B:509:0x03d5, B:511:0x03db, B:513:0x03df, B:514:0x03e4, B:522:0x0404, B:523:0x0408, B:430:0x0262, B:432:0x0266, B:434:0x026c, B:442:0x0286, B:444:0x0299, B:446:0x02a0, B:445:0x029e, B:435:0x0271, B:437:0x0277, B:439:0x027b, B:440:0x0280, B:448:0x02a4, B:449:0x02a8, B:467:0x032c, B:469:0x0330, B:471:0x0336, B:479:0x0350, B:481:0x035f, B:483:0x0366, B:482:0x0364, B:472:0x033b, B:474:0x0341, B:476:0x0345, B:477:0x034a, B:485:0x036a, B:486:0x036e, B:359:0x00ce, B:361:0x00d2, B:363:0x00d8, B:371:0x00f2, B:373:0x0103, B:375:0x010a, B:374:0x0108, B:364:0x00dd, B:366:0x00e3, B:368:0x00e7, B:369:0x00ec, B:377:0x010e, B:378:0x0112, B:387:0x012f, B:607:0x063b, B:421:0x01dd, B:458:0x02c5, B:495:0x038b, B:532:0x0428, B:540:0x0465, B:542:0x046b, B:615:0x064f, B:616:0x0655, B:619:0x0659), top: B:641:0x0023, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0471 A[EDGE_INSN: B:653:0x0471->B:543:0x0471 BREAK  A[LOOP:0: B:540:0x0465->B:542:0x046b], SYNTHETIC] */
    @Override // p000X.InterfaceC876346d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j;
        int i;
        int i2;
        InterfaceC36432HSm interfaceC36432HSmA01;
        long j2;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zA003;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        boolean zA0F;
        boolean zA004;
        Boolean bool4;
        Object obj4;
        Boolean boolBZU4;
        ThreadSummary threadSummaryBlU;
        ImmutableList.Builder builder;
        Iterator<E> it;
        int i3;
        ImmutableList immutableListBuild;
        C4GG it2;
        C4GG it3;
        FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult;
        int i4;
        boolean zA005;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU5;
        GQ7 gq7 = (GQ7) this.A00.get();
        EnumC57382hd enumC57382hd = EnumC57382hd.A0G;
        C32776FbX c32776FbX = (C32776FbX) C1C7.A04(fbUserSession, 100368);
        C02M.A05("DbFetchVirtualFolderThreadsHandler.fetchThreads", -1328839966);
        try {
            GE5 ge5 = (GE5) c32776FbX.A04.get();
            C101534oV c101534oV = AbstractC101554oX.A06;
            long jA00 = ge5.A00((C101534oV) c101534oV.A06("virtual_folders/").A06(enumC57382hd.dbName).A06(AbstractC93724aA.A00(227)));
            boolean zA04 = ge5.A04((C101534oV) c101534oV.A06("virtual_folders/").A06(enumC57382hd.dbName).A06(AbstractC93724aA.A00(555)), true);
            if (jA00 == -1) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList immutableListM410of = ImmutableList.m410of();
                DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0I;
                fetchVirtualFolderThreadsResult = new FetchVirtualFolderThreadsResult(dataFetchDisposition, null, enumC57382hd, immutableListM410of, ECJ.A0m(dataFetchDisposition, "disposition", hashSetA0x, hashSetA0x), 0L);
                i4 = -1413103489;
            } else {
                DataFetchDisposition dataFetchDisposition2 = zA04 ? DataFetchDisposition.A0E : DataFetchDisposition.A0F;
                C02M.A05("DbFetchVirtualFolderThreadsHandler.queryThreadList", 1428001785);
                try {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    FTP ftp = c32776FbX.A05;
                    String strA00 = C3EE.A00(enumC57382hd);
                    FbUserSession fbUserSession2 = c32776FbX.A00;
                    C32824Fcr c32824Fcr = ftp.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c32824Fcr.A06;
                    c1ye.A05("messaging.virtualfolders.dbthreadsiterator.VirtualFolderDbThreadSummaryIteratorSpec", "createThreadSummaryIterator");
                    AutoCloseable autoCloseable = null;
                    try {
                        try {
                            try {
                                try {
                                    if (strA00.equals("UNREAD")) {
                                        if (c32824Fcr.A0D == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye2 = c32824Fcr.A06;
                                            c1ye2.A02("workchat.virtualfolders.unread.dbthreadsiterator.UnreadVirtualFolderDbThreadSummaryIteratorImplementation");
                                            try {
                                                try {
                                                    C4H2 c4h2 = c32824Fcr.A01;
                                                    if (c4h2 == null || (boolBZU5 = c4h2.BZU("com.facebook.workchat.virtualfolders.plugins.unread.VirtualfoldersUnreadKillSwitch")) == null) {
                                                        int i5 = C1Y5.A00;
                                                        zA005 = (AbstractC33626Fsl.A00 != i5 || (bool5 = AbstractC33626Fsl.A01) == null) ? AbstractC33626Fsl.A00(c1ye2, atomicIntegerA15, i5) : bool5.booleanValue();
                                                    } else {
                                                        zA005 = boolBZU5.booleanValue();
                                                    }
                                                    if (zA005) {
                                                        C100924nV c100924nV = c32824Fcr.A02;
                                                        String str = UnreadVirtualFolderDbThreadSummaryIteratorImplementation.A01;
                                                        C24750yX.A0G(c100924nV, 1);
                                                        UnreadVirtualFolderDbThreadSummaryIteratorImplementation unreadVirtualFolderDbThreadSummaryIteratorImplementation = new UnreadVirtualFolderDbThreadSummaryIteratorImplementation();
                                                        unreadVirtualFolderDbThreadSummaryIteratorImplementation.A00 = c100924nV;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c32824Fcr.A08 = unreadVirtualFolderDbThreadSummaryIteratorImplementation;
                                                        obj5 = C1Y5.A02;
                                                    } else {
                                                        obj5 = C1Y5.A03;
                                                    }
                                                    c32824Fcr.A0D = obj5;
                                                    C18P.A17(c1ye2);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye2.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e) {
                                                c32824Fcr.A0D = C1Y5.A03;
                                                throw e;
                                            }
                                        }
                                        if (c32824Fcr.A0D != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("workchat.virtualfolders.unread.dbthreadsiterator.UnreadVirtualFolderDbThreadSummaryIteratorImplementation", "createThreadSummaryIterator");
                                            UnreadVirtualFolderDbThreadSummaryIteratorImplementation unreadVirtualFolderDbThreadSummaryIteratorImplementation2 = c32824Fcr.A08;
                                            i2 = 0;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            AbstractC187938sp c101154nt = new C101154nt();
                                            EYQ eyq = new EYQ();
                                            eyq.A00 = "last_read_timestamp_ms < timestamp_ms";
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c101154nt.A03(eyq);
                                            String str2 = UnreadVirtualFolderDbThreadSummaryIteratorImplementation.A01;
                                            EYQ eyq2 = new EYQ();
                                            eyq2.A00 = str2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c101154nt.A03(eyq2);
                                            interfaceC36432HSmA01 = unreadVirtualFolderDbThreadSummaryIteratorImplementation2.A00.A01(fbUserSession2, c101154nt, EnumC57382hd.A0I, AbstractC10760Rg.A0V("timestamp_in_virtual_folder_ms DESC LIMIT ", 100));
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            c1ye.A00();
                                            while (true) {
                                                threadSummaryBlU = interfaceC36432HSmA01.BlU();
                                                if (threadSummaryBlU == null) {
                                                }
                                                linkedHashMapA10.put(threadSummaryBlU.A0i, threadSummaryBlU);
                                            }
                                            interfaceC36432HSmA01.close();
                                            ((C100914nU) c32776FbX.A03.get()).A02(linkedHashMapA10);
                                            ImmutableList immutableListA02 = C1C4.A02(ImmutableList.builder(), linkedHashMapA10.values());
                                            C02M.A00(785648309);
                                            if (immutableListA02.size() < 100) {
                                            }
                                        }
                                    } else if (strA00.equals("GROUPS")) {
                                        if (c32824Fcr.A0C == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye3 = c32824Fcr.A06;
                                            c1ye3.A02("messaging.virtualfolders.groups.dbthreadsiterator.GroupsVirtualFolderDbThreadSummaryIteratorImplementation");
                                            try {
                                                try {
                                                    C4H2 c4h22 = c32824Fcr.A01;
                                                    if (c4h22 == null || (boolBZU4 = c4h22.BZU("com.facebook.messaging.virtualfolders.plugins.groups.VirtualfoldersGroupsKillSwitch")) == null) {
                                                        int i6 = C1Y5.A00;
                                                        zA004 = (AbstractC33618Fsd.A00 != i6 || (bool4 = AbstractC33618Fsd.A01) == null) ? AbstractC33618Fsd.A00(c1ye3, atomicIntegerA15, i6) : bool4.booleanValue();
                                                    } else {
                                                        zA004 = boolBZU4.booleanValue();
                                                    }
                                                    if (zA004) {
                                                        C100924nV c100924nV2 = c32824Fcr.A02;
                                                        C24750yX.A0G(c100924nV2, 1);
                                                        GroupsVirtualFolderDbThreadSummaryIteratorImplementation groupsVirtualFolderDbThreadSummaryIteratorImplementation = new GroupsVirtualFolderDbThreadSummaryIteratorImplementation();
                                                        groupsVirtualFolderDbThreadSummaryIteratorImplementation.A00 = c100924nV2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c32824Fcr.A07 = groupsVirtualFolderDbThreadSummaryIteratorImplementation;
                                                        obj4 = C1Y5.A02;
                                                    } else {
                                                        obj4 = C1Y5.A03;
                                                    }
                                                    c32824Fcr.A0C = obj4;
                                                    C18P.A17(c1ye3);
                                                } catch (Exception e2) {
                                                    c32824Fcr.A0C = C1Y5.A03;
                                                    throw e2;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j = c1ye3.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (c32824Fcr.A0C != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.virtualfolders.groups.dbthreadsiterator.GroupsVirtualFolderDbThreadSummaryIteratorImplementation", "createThreadSummaryIterator");
                                            GroupsVirtualFolderDbThreadSummaryIteratorImplementation groupsVirtualFolderDbThreadSummaryIteratorImplementation2 = c32824Fcr.A07;
                                            i2 = 0;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C101154nt c101154nt2 = new C101154nt();
                                            c101154nt2.A03(new EYO("thread_key", AbstractC10760Rg.A0M("GROUP", '%')));
                                            C101154nt c101154nt3 = new C101154nt();
                                            c101154nt3.A03(new EYO("thread_key", AbstractC10760Rg.A0M("OPTIMISTIC_GROUP_THREAD", '%')));
                                            C101154nt c101154ntA00 = AbstractC105354x7.A00(AbstractC105354x7.A01(c101154nt2, c101154nt3));
                                            c101154ntA00.A03(new EYR("name"));
                                            AbstractC93744aC.A1C(c101154ntA00, AbstractC76793hO.A00(177), ConstantsKt.CAMERA_ID_FRONT);
                                            interfaceC36432HSmA01 = groupsVirtualFolderDbThreadSummaryIteratorImplementation2.A00.A01(fbUserSession2, c101154ntA00, EnumC57382hd.A09, AbstractC10760Rg.A0V("timestamp_in_virtual_folder_ms DESC LIMIT ", 100));
                                            if (zA0F) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            c1ye.A00();
                                            while (true) {
                                                threadSummaryBlU = interfaceC36432HSmA01.BlU();
                                                if (threadSummaryBlU == null) {
                                                }
                                                linkedHashMapA10.put(threadSummaryBlU.A0i, threadSummaryBlU);
                                            }
                                            interfaceC36432HSmA01.close();
                                            ((C100914nU) c32776FbX.A03.get()).A02(linkedHashMapA10);
                                            ImmutableList immutableListA022 = C1C4.A02(ImmutableList.builder(), linkedHashMapA10.values());
                                            C02M.A00(785648309);
                                            if (immutableListA022.size() < 100) {
                                            }
                                        }
                                    } else if (strA00.equals("READ_BUT_UNRESPONDED")) {
                                        if (c32824Fcr.A0B == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye4 = c32824Fcr.A06;
                                            c1ye4.A02("messaging.nativepagereply.readbutunresponded.dbthreadsummaryiterator.ReadButUnrespondedVirtualFolderDbThreadSummaryIteratorImplementation");
                                            try {
                                                try {
                                                    C4H2 c4h23 = c32824Fcr.A01;
                                                    if (c4h23 == null || (boolBZU3 = c4h23.BZU("com.facebook.messaging.nativepagereply.plugins.readbutunresponded.NativepagereplyReadbutunrespondedKillSwitch")) == null) {
                                                        int i7 = C1Y5.A00;
                                                        zA003 = (AbstractC33594FsC.A00 != i7 || (bool3 = AbstractC33594FsC.A01) == null) ? AbstractC33594FsC.A00(c1ye4, atomicIntegerA15, i7) : bool3.booleanValue();
                                                    } else {
                                                        zA003 = boolBZU3.booleanValue();
                                                    }
                                                    if (zA003) {
                                                        C100924nV c100924nV3 = c32824Fcr.A02;
                                                        Context context = c32824Fcr.A00;
                                                        C24750yX.A0H(c100924nV3, 1, context);
                                                        C0159xf9cbff95 c0159xf9cbff95 = new C0159xf9cbff95();
                                                        c0159xf9cbff95.A01 = c100924nV3;
                                                        c0159xf9cbff95.A00 = context;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c32824Fcr.A05 = c0159xf9cbff95;
                                                        obj3 = C1Y5.A02;
                                                    } else {
                                                        obj3 = C1Y5.A03;
                                                    }
                                                    c32824Fcr.A0B = obj3;
                                                    C18P.A17(c1ye4);
                                                } catch (Exception e3) {
                                                    c32824Fcr.A0B = C1Y5.A03;
                                                    throw e3;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = c1ye4.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (c32824Fcr.A0B != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.readbutunresponded.dbthreadsummaryiterator.ReadButUnrespondedVirtualFolderDbThreadSummaryIteratorImplementation", "createThreadSummaryIterator");
                                            C0159xf9cbff95 c0159xf9cbff952 = c32824Fcr.A05;
                                            i2 = 0;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            String str3 = ((FbUserSessionImpl) fbUserSession2).A00;
                                            AbstractC187938sp c101154nt4 = new C101154nt();
                                            EYQ eyq3 = new EYQ();
                                            eyq3.A00 = "last_read_timestamp_ms >= timestamp_ms";
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c101154nt4.A03(eyq3);
                                            c101154nt4.A03(new EYS(new EYO(AbstractC76793hO.A00(220), AbstractC10760Rg.A0O(str3, '%', '%'))));
                                            interfaceC36432HSmA01 = c0159xf9cbff952.A01.A01(fbUserSession2, c101154nt4, EnumC57382hd.A0H, AbstractC10760Rg.A0V("timestamp_in_virtual_folder_ms DESC LIMIT ", 100));
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            c1ye.A00();
                                            while (true) {
                                                threadSummaryBlU = interfaceC36432HSmA01.BlU();
                                                if (threadSummaryBlU == null) {
                                                }
                                                linkedHashMapA10.put(threadSummaryBlU.A0i, threadSummaryBlU);
                                            }
                                            interfaceC36432HSmA01.close();
                                            ((C100914nU) c32776FbX.A03.get()).A02(linkedHashMapA10);
                                            ImmutableList immutableListA0222 = C1C4.A02(ImmutableList.builder(), linkedHashMapA10.values());
                                            C02M.A00(785648309);
                                            if (immutableListA0222.size() < 100) {
                                            }
                                        }
                                    } else {
                                        if (!strA00.equals("BUSINESS_INBOX_FOLLOW_UP")) {
                                            if (strA00.equals("FROM_ADS")) {
                                                if (c32824Fcr.A09 == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye = c32824Fcr.A06;
                                                    c1ye.A02("messaging.nativepagereply.ctmfolder.dbthreadsummaryiterator.BusinessInboxFromAdsVirtualFolderDbThreadSummaryIteratorImplementation");
                                                    try {
                                                        try {
                                                            C4H2 c4h24 = c32824Fcr.A01;
                                                            if (c4h24 == null || (boolBZU = c4h24.BZU("com.facebook.messaging.nativepagereply.plugins.ctmfolder.NativepagereplyCtmfolderKillSwitch")) == null) {
                                                                int i8 = C1Y5.A00;
                                                                zA00 = (AbstractC33591Fs9.A00 != i8 || (bool = AbstractC33591Fs9.A01) == null) ? AbstractC33591Fs9.A00(c1ye, atomicIntegerA15, i8) : bool.booleanValue();
                                                            } else {
                                                                zA00 = boolBZU.booleanValue();
                                                            }
                                                            if (zA00) {
                                                                C100924nV c100924nV4 = c32824Fcr.A02;
                                                                C24750yX.A0G(c100924nV4, 1);
                                                                C0157x92983345 c0157x92983345 = new C0157x92983345();
                                                                c0157x92983345.A00 = c100924nV4;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c32824Fcr.A03 = c0157x92983345;
                                                                obj = C1Y5.A02;
                                                            } else {
                                                                obj = C1Y5.A03;
                                                            }
                                                            c32824Fcr.A09 = obj;
                                                            C18P.A17(c1ye);
                                                        } catch (Exception e4) {
                                                            c32824Fcr.A09 = C1Y5.A03;
                                                            throw e4;
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (c32824Fcr.A09 != C1Y5.A03) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.ctmfolder.dbthreadsummaryiterator.BusinessInboxFromAdsVirtualFolderDbThreadSummaryIteratorImplementation", "createThreadSummaryIterator");
                                                    C0157x92983345 c0157x929833452 = c32824Fcr.A03;
                                                    i2 = 0;
                                                    C24750yX.A0G(fbUserSession2, 0);
                                                    C101154nt c101154nt5 = new C101154nt();
                                                    c101154nt5.A03(C0157x92983345.A02);
                                                    c101154nt5.A03(C0157x92983345.A01);
                                                    interfaceC36432HSmA01 = c0157x929833452.A00.A01(fbUserSession2, c101154nt5, EnumC57382hd.A08, AbstractC10760Rg.A0V("timestamp_in_virtual_folder_ms DESC LIMIT ", 100));
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                    c1ye.A00();
                                                    while (true) {
                                                        threadSummaryBlU = interfaceC36432HSmA01.BlU();
                                                        if (threadSummaryBlU == null) {
                                                            break;
                                                        }
                                                        linkedHashMapA10.put(threadSummaryBlU.A0i, threadSummaryBlU);
                                                    }
                                                    interfaceC36432HSmA01.close();
                                                    ((C100914nU) c32776FbX.A03.get()).A02(linkedHashMapA10);
                                                    ImmutableList immutableListA02222 = C1C4.A02(ImmutableList.builder(), linkedHashMapA10.values());
                                                    C02M.A00(785648309);
                                                    boolean z = immutableListA02222.size() < 100 && ((C100914nU) c32776FbX.A03.get()).A03(AbstractC10760Rg.A0Z("first_", enumC57382hd.dbName));
                                                    builder = ImmutableList.builder();
                                                    it = immutableListA02222.iterator();
                                                    for (i3 = 0; it.hasNext() && i3 < 100; i3++) {
                                                        builder.add(it.next());
                                                    }
                                                    immutableListBuild = builder.build();
                                                    C1F6 c1f6A17 = ECF.A17();
                                                    it2 = immutableListA02222.iterator();
                                                    while (it2.hasNext()) {
                                                        ThreadSummary threadSummaryA0M = C18N.A0M(it2);
                                                        C4GG it4 = threadSummaryA0M.A1B.iterator();
                                                        while (it4.hasNext()) {
                                                            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it4);
                                                            C2NN.A00(threadParticipantA0j);
                                                            c1f6A17.A08(C2NN.A00(threadParticipantA0j));
                                                        }
                                                        C4GG it5 = threadSummaryA0M.A17.iterator();
                                                        while (it5.hasNext()) {
                                                            ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(it5);
                                                            C2NN.A00(threadParticipantA0j2);
                                                            c1f6A17.A08(C2NN.A00(threadParticipantA0j2));
                                                        }
                                                    }
                                                    ImmutableSet immutableSetBuild = c1f6A17.build();
                                                    ImmutableMap.Builder builderA15 = ECF.A15();
                                                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                                    it3 = immutableListA02222.iterator();
                                                    while (it3.hasNext()) {
                                                        ThreadSummary threadSummaryA0M2 = C18N.A0M(it3);
                                                        C4GG it6 = threadSummaryA0M2.A1B.iterator();
                                                        while (it6.hasNext()) {
                                                            ThreadParticipant threadParticipantA0j3 = AbstractC93734aB.A0j(it6);
                                                            UserKey userKeyA00 = C2NN.A00(threadParticipantA0j3);
                                                            if (!hashSetA0x2.contains(userKeyA00)) {
                                                                builderA15.put(C2NN.A00(threadParticipantA0j3), threadParticipantA0j3.A05);
                                                                hashSetA0x2.add(userKeyA00);
                                                            }
                                                        }
                                                        C4GG it7 = threadSummaryA0M2.A17.iterator();
                                                        while (it7.hasNext()) {
                                                            ThreadParticipant threadParticipantA0j4 = AbstractC93734aB.A0j(it7);
                                                            UserKey userKeyA002 = C2NN.A00(threadParticipantA0j4);
                                                            if (!hashSetA0x2.contains(userKeyA002)) {
                                                                builderA15.put(C2NN.A00(threadParticipantA0j4), threadParticipantA0j4.A05);
                                                                hashSetA0x2.add(userKeyA002);
                                                            }
                                                        }
                                                        C4GG it8 = threadSummaryA0M2.A1G.iterator();
                                                        while (it8.hasNext()) {
                                                            ParticipantInfo participantInfo = (ParticipantInfo) it8.next();
                                                            UserKey userKey = participantInfo.A0G;
                                                            if (userKey != null && !hashSetA0x2.contains(userKey)) {
                                                                builderA15.put(userKey, participantInfo);
                                                                hashSetA0x2.add(userKey);
                                                            }
                                                        }
                                                    }
                                                    ImmutableList immutableListA00 = ((C100994nc) c32776FbX.A02.get()).A00(ImmutableList.copyOf((Collection) builderA15.build().values()), immutableSetBuild);
                                                    if (!immutableListBuild.isEmpty()) {
                                                        ((C477028b) c32776FbX.A01.get()).A00(((ThreadSummary) immutableListBuild.get(i2)).A0N);
                                                    }
                                                    HashSet hashSetA0x3 = AnonymousClass001.A0x();
                                                    ImmutableList.m410of();
                                                    HashSet hashSetA0m = ECJ.A0m(dataFetchDisposition2, "disposition", hashSetA0x3, hashSetA0x3);
                                                    ThreadsCollection threadsCollection = new ThreadsCollection(immutableListBuild, z);
                                                    HashSet hashSetA13 = AbstractC22362AkN.A13("threadsCollection", hashSetA0m);
                                                    C2N6.A07(immutableListA00, "users");
                                                    fetchVirtualFolderThreadsResult = new FetchVirtualFolderThreadsResult(dataFetchDisposition2, threadsCollection, enumC57382hd, immutableListA00, hashSetA13, jA00);
                                                    i4 = 2072966176;
                                                }
                                            }
                                            c1ye.A00();
                                            throw AnonymousClass001.A0P("ThreadSummaryIterator is null");
                                        }
                                        if (c32824Fcr.A0A == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye5 = c32824Fcr.A06;
                                            c1ye5.A02("messaging.nativepagereply.followup.dbthreadsummaryiterator.BusinessInboxFollowUpVirtualFolderDbThreadSummaryIteratorImplementation");
                                            try {
                                                try {
                                                    C4H2 c4h25 = c32824Fcr.A01;
                                                    if (c4h25 == null || (boolBZU2 = c4h25.BZU("com.facebook.messaging.nativepagereply.plugins.followup.NativepagereplyFollowupKillSwitch")) == null) {
                                                        int i9 = C1Y5.A00;
                                                        zA002 = (AbstractC33592FsA.A00 != i9 || (bool2 = AbstractC33592FsA.A01) == null) ? AbstractC33592FsA.A00(c1ye5, atomicIntegerA15, i9) : bool2.booleanValue();
                                                    } else {
                                                        zA002 = boolBZU2.booleanValue();
                                                    }
                                                    if (zA002) {
                                                        C100924nV c100924nV5 = c32824Fcr.A02;
                                                        C24750yX.A0G(c100924nV5, 1);
                                                        C0158x672b5657 c0158x672b5657 = new C0158x672b5657();
                                                        c0158x672b5657.A00 = c100924nV5;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c32824Fcr.A04 = c0158x672b5657;
                                                        obj2 = C1Y5.A02;
                                                    } else {
                                                        obj2 = C1Y5.A03;
                                                    }
                                                    c32824Fcr.A0A = obj2;
                                                    C18P.A17(c1ye5);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    j = c1ye5.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e5) {
                                                c32824Fcr.A0A = C1Y5.A03;
                                                throw e5;
                                            }
                                        }
                                        if (c32824Fcr.A0A != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.followup.dbthreadsummaryiterator.BusinessInboxFollowUpVirtualFolderDbThreadSummaryIteratorImplementation", "createThreadSummaryIterator");
                                            C0158x672b5657 c0158x672b56572 = c32824Fcr.A04;
                                            i2 = 0;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            interfaceC36432HSmA01 = c0158x672b56572.A00.A01(fbUserSession2, new C101154nt(), EnumC57382hd.A05, AbstractC10760Rg.A0V("timestamp_in_virtual_folder_ms DESC LIMIT ", 100));
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            c1ye.A00();
                                            while (true) {
                                                threadSummaryBlU = interfaceC36432HSmA01.BlU();
                                                if (threadSummaryBlU == null) {
                                                }
                                                linkedHashMapA10.put(threadSummaryBlU.A0i, threadSummaryBlU);
                                            }
                                            interfaceC36432HSmA01.close();
                                            ((C100914nU) c32776FbX.A03.get()).A02(linkedHashMapA10);
                                            ImmutableList immutableListA022222 = C1C4.A02(ImmutableList.builder(), linkedHashMapA10.values());
                                            C02M.A00(785648309);
                                            if (immutableListA022222.size() < 100) {
                                                builder = ImmutableList.builder();
                                                it = immutableListA022222.iterator();
                                                while (it.hasNext()) {
                                                    builder.add(it.next());
                                                }
                                                immutableListBuild = builder.build();
                                                C1F6 c1f6A172 = ECF.A17();
                                                it2 = immutableListA022222.iterator();
                                                while (it2.hasNext()) {
                                                }
                                                ImmutableSet immutableSetBuild2 = c1f6A172.build();
                                                ImmutableMap.Builder builderA152 = ECF.A15();
                                                HashSet hashSetA0x22 = AnonymousClass001.A0x();
                                                it3 = immutableListA022222.iterator();
                                                while (it3.hasNext()) {
                                                }
                                                ImmutableList immutableListA002 = ((C100994nc) c32776FbX.A02.get()).A00(ImmutableList.copyOf((Collection) builderA152.build().values()), immutableSetBuild2);
                                                if (!immutableListBuild.isEmpty()) {
                                                }
                                                HashSet hashSetA0x32 = AnonymousClass001.A0x();
                                                ImmutableList.m410of();
                                                HashSet hashSetA0m2 = ECJ.A0m(dataFetchDisposition2, "disposition", hashSetA0x32, hashSetA0x32);
                                                ThreadsCollection threadsCollection2 = new ThreadsCollection(immutableListBuild, z);
                                                HashSet hashSetA132 = AbstractC22362AkN.A13("threadsCollection", hashSetA0m2);
                                                C2N6.A07(immutableListA002, "users");
                                                fetchVirtualFolderThreadsResult = new FetchVirtualFolderThreadsResult(dataFetchDisposition2, threadsCollection2, enumC57382hd, immutableListA002, hashSetA132, jA00);
                                                i4 = 2072966176;
                                            }
                                        }
                                    }
                                } catch (Exception e6) {
                                    throw e6;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Throwable th6) {
                            if (0 == 0) {
                                throw th6;
                            }
                            try {
                                autoCloseable.close();
                                throw th6;
                            } catch (Throwable th7) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th6, th7);
                                throw th6;
                            }
                        }
                    } catch (Throwable th8) {
                        c1ye.A00();
                        throw th8;
                    }
                } catch (Throwable th9) {
                    C02M.A00(-1496283830);
                    throw th9;
                }
            }
            C02M.A00(i4);
            JSONObject jSONObjectA01 = GQ7.A01(GQ7.A00(fbUserSession, gq7, fetchVirtualFolderThreadsResult.A01().A01));
            if (jSONObjectA01.length() == 0) {
                return new LVO("No pinned threads data available from database");
            }
            PrintWriter printWriterA17 = ECK.A17(file);
            try {
                ECJ.A1E(printWriterA17, jSONObjectA01);
                printWriterA17.close();
                return LVP.A00;
            } catch (Throwable th10) {
                try {
                    printWriterA17.close();
                    throw th10;
                } catch (Throwable th11) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th10, th11);
                    throw th10;
                }
            }
        } catch (Throwable th12) {
            C02M.A00(571345114);
            throw th12;
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "pinned_virtual_folder_db_threads_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "VirtualFoldersPinnedDbThreadsFileProvider";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
