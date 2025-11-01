package p000X;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import android.view.Surface;
import com.facebook.common.dextricks.Constants;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.RAs */
/* loaded from: classes10.dex */
public final class C54557RAs implements InterfaceC55874RrT {
    public static boolean A0Y;
    public MediaFormat A00;
    public C54033Qme A01;
    public C53926Qj3 A02;
    public AbstractC52795PtV A03;
    public InterfaceC56022RuS A04;
    public C52890PvC A05;
    public QQH A06;
    public AbstractC53766Qae A07;
    public InterfaceC55826RqM A08;
    public InterfaceC56028RuZ A09;
    public File A0A;
    public CountDownLatch A0B;
    public ExecutorService A0C;
    public ExecutorService A0D;
    public boolean A0E;
    public long A0F;
    public long A0G;
    public final Context A0H;
    public final C53917Qif A0I;
    public final InterfaceC56077RvR A0J;
    public final InterfaceC55726RnR A0K;
    public final InterfaceC55877RrW A0L;
    public final InterfaceC55918RsM A0M;
    public final C52400Pmg A0N;
    public final QZ6 A0O;
    public final C53980QkI A0P;
    public final boolean A0Q;
    public final InterfaceC55724RnP A0R;
    public final C54070Qnh A0S;
    public final C53733QZw A0T;
    public final InterfaceC55875RrU A0U;
    public final InterfaceC55735Rna A0V;
    public final boolean A0W;
    public volatile boolean A0X;

    public C54557RAs(Context context, InterfaceC55716RnH interfaceC55716RnH, C53917Qif c53917Qif, InterfaceC55724RnP interfaceC55724RnP, C54070Qnh c54070Qnh, C53733QZw c53733QZw, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, QZ6 qz6, InterfaceC55735Rna interfaceC55735Rna) {
        InterfaceC55716RnH interfaceC55716RnH2 = interfaceC55716RnH;
        AbstractC93764aE.A0j(1, context, interfaceC56077RvR, interfaceC55918RsM);
        C18O.A1P(interfaceC55726RnR, 4, interfaceC55724RnP);
        C24750yX.A0G(interfaceC55875RrU, 9);
        AbstractC93764aE.A15(qz6, c53917Qif, c53733QZw);
        this.A0H = context;
        this.A0J = interfaceC56077RvR;
        this.A0M = interfaceC55918RsM;
        this.A0K = interfaceC55726RnR;
        this.A0L = interfaceC55877RrW;
        this.A0V = interfaceC55735Rna;
        this.A0R = interfaceC55724RnP;
        this.A0S = c54070Qnh;
        this.A0U = interfaceC55875RrU;
        this.A0O = qz6;
        this.A0I = c53917Qif;
        this.A0P = new C53980QkI(context, null, interfaceC55716RnH == null ? new RAA() : interfaceC55716RnH2, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW);
        QSX qsx = qz6.A0E;
        this.A0W = qsx.A1i();
        this.A0Q = qsx.A1h();
        this.A0N = qz6.A0D;
        this.A0T = c53733QZw;
        this.A0B = new CountDownLatch(1);
        A0Y = qsx.A2I();
        this.A0E = qsx.A1X();
    }

    public static final MediaFormat A00(MediaFormat mediaFormat) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        if (mediaFormat == null) {
            return null;
        }
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(String.valueOf(AbstractC50863Ofy.A0q(mediaFormat)), 0, 0);
        C24750yX.A0C(mediaFormatCreateAudioFormat);
        A02(mediaFormat, mediaFormatCreateAudioFormat, "sample-rate");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "channel-count");
        A02(mediaFormat, mediaFormatCreateAudioFormat, TraceFieldType.Bitrate);
        A02(mediaFormat, mediaFormatCreateAudioFormat, "aac-profile");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "max-input-size");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "channel-mask");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "pcm-encoding");
        if (mediaFormat.containsKey("durationUs")) {
            mediaFormatCreateAudioFormat.setLong("durationUs", mediaFormat.getLong("durationUs"));
        }
        if (mediaFormat.containsKey("language")) {
            mediaFormatCreateAudioFormat.setString("language", mediaFormat.getString("language"));
        }
        A02(mediaFormat, mediaFormatCreateAudioFormat, "is-adts");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "flac-compression-level");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "encoder-delay");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "encoder-padding");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "profile");
        A02(mediaFormat, mediaFormatCreateAudioFormat, "level");
        if (mediaFormat.containsKey("csd-0") && (byteBuffer3 = mediaFormat.getByteBuffer("csd-0")) != null) {
            ByteBuffer byteBufferDuplicate = byteBuffer3.duplicate();
            byteBufferDuplicate.rewind();
            mediaFormatCreateAudioFormat.setByteBuffer("csd-0", byteBufferDuplicate);
        }
        if (mediaFormat.containsKey("csd-1") && (byteBuffer2 = mediaFormat.getByteBuffer("csd-1")) != null) {
            ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
            byteBufferDuplicate2.rewind();
            mediaFormatCreateAudioFormat.setByteBuffer("csd-1", byteBufferDuplicate2);
        }
        if (!mediaFormat.containsKey("csd-2") || (byteBuffer = mediaFormat.getByteBuffer("csd-2")) == null) {
            return mediaFormatCreateAudioFormat;
        }
        ByteBuffer byteBufferDuplicate3 = byteBuffer.duplicate();
        byteBufferDuplicate3.rewind();
        mediaFormatCreateAudioFormat.setByteBuffer("csd-2", byteBufferDuplicate3);
        return mediaFormatCreateAudioFormat;
    }

    public static final PfF A01(String str) {
        Object next;
        Iterator<E> it = PfF.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((PfF) next).source, str)) {
                break;
            }
        }
        PfF pfF = (PfF) next;
        return pfF == null ? PfF.A02 : pfF;
    }

    public static void A02(MediaFormat mediaFormat, MediaFormat mediaFormat2, String str) {
        if (mediaFormat.containsKey(str)) {
            mediaFormat2.setInteger(str, mediaFormat.getInteger(str));
        }
    }

    public static void A03(QZR qzr, C54557RAs c54557RAs) {
        qzr.A01(c54557RAs.A09).A00.A00();
        P65 p65 = new P65(qzr, c54557RAs.A04, 1);
        new C52398Pme().A00 = p65;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p65.A00();
        ExecutorService executorService = c54557RAs.A0D;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:504:0x02ec, code lost:
    
        p000X.C54070Qnh.A01(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x067d, code lost:
    
        if (r1.length() > 0) goto L649;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:616:0x05ba A[Catch: all -> 0x06d2, TryCatch #3 {, blocks: (B:366:0x0008, B:368:0x000d, B:649:0x067f, B:653:0x069b, B:655:0x069f, B:656:0x06a2, B:658:0x06ad, B:659:0x06b3, B:661:0x06b6, B:662:0x06bc, B:652:0x0697, B:370:0x0015, B:372:0x0029, B:377:0x0035, B:379:0x003c, B:381:0x0042, B:382:0x004e, B:384:0x0057, B:388:0x0076, B:389:0x007b, B:391:0x0090, B:392:0x0094, B:396:0x00b7, B:397:0x00c2, B:416:0x0130, B:663:0x06bd, B:666:0x06d1, B:665:0x06ca, B:415:0x012d, B:438:0x0181, B:440:0x0185, B:437:0x017e, B:507:0x02f4, B:509:0x02f8, B:645:0x0671, B:647:0x0675, B:664:0x06c5, B:506:0x02f1, B:520:0x0321, B:522:0x0325, B:519:0x031e, B:527:0x0337, B:529:0x033b, B:530:0x0342, B:526:0x0334, B:531:0x0343, B:532:0x0349, B:534:0x0369, B:537:0x0370, B:539:0x0376, B:545:0x0391, B:547:0x03a4, B:548:0x03a7, B:542:0x0383, B:549:0x03b0, B:551:0x03b8, B:558:0x03c6, B:560:0x03e7, B:562:0x03f1, B:564:0x03f7, B:566:0x03ff, B:568:0x0405, B:569:0x0455, B:571:0x0469, B:573:0x0488, B:575:0x048c, B:577:0x0498, B:579:0x04f6, B:580:0x04fc, B:582:0x050f, B:584:0x051d, B:586:0x0523, B:587:0x0526, B:599:0x0553, B:600:0x055d, B:590:0x0535, B:592:0x053d, B:595:0x0547, B:614:0x05b4, B:616:0x05ba, B:621:0x05c9, B:622:0x05cc, B:623:0x05d0, B:625:0x05ea, B:627:0x05ee, B:629:0x0621, B:639:0x0650, B:640:0x0658, B:641:0x065d, B:619:0x05c0, B:601:0x055f, B:603:0x0563, B:605:0x0570, B:606:0x0572, B:608:0x058a, B:610:0x0591, B:612:0x0598, B:613:0x059d, B:642:0x0662, B:643:0x0667, B:644:0x066c, B:544:0x038b, B:504:0x02ec, B:524:0x032f, B:398:0x00c7, B:405:0x00f9, B:406:0x010f, B:408:0x0113, B:410:0x0117, B:513:0x0310, B:514:0x0314, B:420:0x0138, B:404:0x00f5, B:423:0x0141, B:424:0x0146, B:426:0x014b, B:446:0x01a1, B:447:0x01aa, B:449:0x01b0, B:451:0x01b6, B:453:0x01c5, B:455:0x01cd, B:456:0x01d0, B:458:0x01db, B:459:0x01e3, B:461:0x01e7, B:462:0x01ef, B:464:0x01f5, B:465:0x01fb, B:466:0x0227, B:468:0x0231, B:470:0x023c, B:471:0x024a, B:472:0x025c, B:474:0x0266, B:476:0x0271, B:479:0x0279, B:482:0x028a, B:483:0x0292, B:491:0x02b7, B:492:0x02bd, B:494:0x02c6, B:496:0x02ca, B:498:0x02d0, B:510:0x0301, B:499:0x02db, B:484:0x029a, B:503:0x02e7, B:487:0x02a3, B:490:0x02ab, B:511:0x0306, B:512:0x030b, B:413:0x0128, B:517:0x0319, B:435:0x0179, B:516:0x0316, B:630:0x0628, B:632:0x062c, B:634:0x0637, B:636:0x064a, B:637:0x064e, B:635:0x0645), top: B:676:0x0008, inners: #0, #4, #5, #6, #7, #8, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0675 A[Catch: all -> 0x06d2, TryCatch #3 {, blocks: (B:366:0x0008, B:368:0x000d, B:649:0x067f, B:653:0x069b, B:655:0x069f, B:656:0x06a2, B:658:0x06ad, B:659:0x06b3, B:661:0x06b6, B:662:0x06bc, B:652:0x0697, B:370:0x0015, B:372:0x0029, B:377:0x0035, B:379:0x003c, B:381:0x0042, B:382:0x004e, B:384:0x0057, B:388:0x0076, B:389:0x007b, B:391:0x0090, B:392:0x0094, B:396:0x00b7, B:397:0x00c2, B:416:0x0130, B:663:0x06bd, B:666:0x06d1, B:665:0x06ca, B:415:0x012d, B:438:0x0181, B:440:0x0185, B:437:0x017e, B:507:0x02f4, B:509:0x02f8, B:645:0x0671, B:647:0x0675, B:664:0x06c5, B:506:0x02f1, B:520:0x0321, B:522:0x0325, B:519:0x031e, B:527:0x0337, B:529:0x033b, B:530:0x0342, B:526:0x0334, B:531:0x0343, B:532:0x0349, B:534:0x0369, B:537:0x0370, B:539:0x0376, B:545:0x0391, B:547:0x03a4, B:548:0x03a7, B:542:0x0383, B:549:0x03b0, B:551:0x03b8, B:558:0x03c6, B:560:0x03e7, B:562:0x03f1, B:564:0x03f7, B:566:0x03ff, B:568:0x0405, B:569:0x0455, B:571:0x0469, B:573:0x0488, B:575:0x048c, B:577:0x0498, B:579:0x04f6, B:580:0x04fc, B:582:0x050f, B:584:0x051d, B:586:0x0523, B:587:0x0526, B:599:0x0553, B:600:0x055d, B:590:0x0535, B:592:0x053d, B:595:0x0547, B:614:0x05b4, B:616:0x05ba, B:621:0x05c9, B:622:0x05cc, B:623:0x05d0, B:625:0x05ea, B:627:0x05ee, B:629:0x0621, B:639:0x0650, B:640:0x0658, B:641:0x065d, B:619:0x05c0, B:601:0x055f, B:603:0x0563, B:605:0x0570, B:606:0x0572, B:608:0x058a, B:610:0x0591, B:612:0x0598, B:613:0x059d, B:642:0x0662, B:643:0x0667, B:644:0x066c, B:544:0x038b, B:504:0x02ec, B:524:0x032f, B:398:0x00c7, B:405:0x00f9, B:406:0x010f, B:408:0x0113, B:410:0x0117, B:513:0x0310, B:514:0x0314, B:420:0x0138, B:404:0x00f5, B:423:0x0141, B:424:0x0146, B:426:0x014b, B:446:0x01a1, B:447:0x01aa, B:449:0x01b0, B:451:0x01b6, B:453:0x01c5, B:455:0x01cd, B:456:0x01d0, B:458:0x01db, B:459:0x01e3, B:461:0x01e7, B:462:0x01ef, B:464:0x01f5, B:465:0x01fb, B:466:0x0227, B:468:0x0231, B:470:0x023c, B:471:0x024a, B:472:0x025c, B:474:0x0266, B:476:0x0271, B:479:0x0279, B:482:0x028a, B:483:0x0292, B:491:0x02b7, B:492:0x02bd, B:494:0x02c6, B:496:0x02ca, B:498:0x02d0, B:510:0x0301, B:499:0x02db, B:484:0x029a, B:503:0x02e7, B:487:0x02a3, B:490:0x02ab, B:511:0x0306, B:512:0x030b, B:413:0x0128, B:517:0x0319, B:435:0x0179, B:516:0x0316, B:630:0x0628, B:632:0x062c, B:634:0x0637, B:636:0x064a, B:637:0x064e, B:635:0x0645), top: B:676:0x0008, inners: #0, #4, #5, #6, #7, #8, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0697 A[Catch: all -> 0x06d2, TryCatch #3 {, blocks: (B:366:0x0008, B:368:0x000d, B:649:0x067f, B:653:0x069b, B:655:0x069f, B:656:0x06a2, B:658:0x06ad, B:659:0x06b3, B:661:0x06b6, B:662:0x06bc, B:652:0x0697, B:370:0x0015, B:372:0x0029, B:377:0x0035, B:379:0x003c, B:381:0x0042, B:382:0x004e, B:384:0x0057, B:388:0x0076, B:389:0x007b, B:391:0x0090, B:392:0x0094, B:396:0x00b7, B:397:0x00c2, B:416:0x0130, B:663:0x06bd, B:666:0x06d1, B:665:0x06ca, B:415:0x012d, B:438:0x0181, B:440:0x0185, B:437:0x017e, B:507:0x02f4, B:509:0x02f8, B:645:0x0671, B:647:0x0675, B:664:0x06c5, B:506:0x02f1, B:520:0x0321, B:522:0x0325, B:519:0x031e, B:527:0x0337, B:529:0x033b, B:530:0x0342, B:526:0x0334, B:531:0x0343, B:532:0x0349, B:534:0x0369, B:537:0x0370, B:539:0x0376, B:545:0x0391, B:547:0x03a4, B:548:0x03a7, B:542:0x0383, B:549:0x03b0, B:551:0x03b8, B:558:0x03c6, B:560:0x03e7, B:562:0x03f1, B:564:0x03f7, B:566:0x03ff, B:568:0x0405, B:569:0x0455, B:571:0x0469, B:573:0x0488, B:575:0x048c, B:577:0x0498, B:579:0x04f6, B:580:0x04fc, B:582:0x050f, B:584:0x051d, B:586:0x0523, B:587:0x0526, B:599:0x0553, B:600:0x055d, B:590:0x0535, B:592:0x053d, B:595:0x0547, B:614:0x05b4, B:616:0x05ba, B:621:0x05c9, B:622:0x05cc, B:623:0x05d0, B:625:0x05ea, B:627:0x05ee, B:629:0x0621, B:639:0x0650, B:640:0x0658, B:641:0x065d, B:619:0x05c0, B:601:0x055f, B:603:0x0563, B:605:0x0570, B:606:0x0572, B:608:0x058a, B:610:0x0591, B:612:0x0598, B:613:0x059d, B:642:0x0662, B:643:0x0667, B:644:0x066c, B:544:0x038b, B:504:0x02ec, B:524:0x032f, B:398:0x00c7, B:405:0x00f9, B:406:0x010f, B:408:0x0113, B:410:0x0117, B:513:0x0310, B:514:0x0314, B:420:0x0138, B:404:0x00f5, B:423:0x0141, B:424:0x0146, B:426:0x014b, B:446:0x01a1, B:447:0x01aa, B:449:0x01b0, B:451:0x01b6, B:453:0x01c5, B:455:0x01cd, B:456:0x01d0, B:458:0x01db, B:459:0x01e3, B:461:0x01e7, B:462:0x01ef, B:464:0x01f5, B:465:0x01fb, B:466:0x0227, B:468:0x0231, B:470:0x023c, B:471:0x024a, B:472:0x025c, B:474:0x0266, B:476:0x0271, B:479:0x0279, B:482:0x028a, B:483:0x0292, B:491:0x02b7, B:492:0x02bd, B:494:0x02c6, B:496:0x02ca, B:498:0x02d0, B:510:0x0301, B:499:0x02db, B:484:0x029a, B:503:0x02e7, B:487:0x02a3, B:490:0x02ab, B:511:0x0306, B:512:0x030b, B:413:0x0128, B:517:0x0319, B:435:0x0179, B:516:0x0316, B:630:0x0628, B:632:0x062c, B:634:0x0637, B:636:0x064a, B:637:0x064e, B:635:0x0645), top: B:676:0x0008, inners: #0, #4, #5, #6, #7, #8, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:658:0x06ad A[Catch: all -> 0x06d2, TryCatch #3 {, blocks: (B:366:0x0008, B:368:0x000d, B:649:0x067f, B:653:0x069b, B:655:0x069f, B:656:0x06a2, B:658:0x06ad, B:659:0x06b3, B:661:0x06b6, B:662:0x06bc, B:652:0x0697, B:370:0x0015, B:372:0x0029, B:377:0x0035, B:379:0x003c, B:381:0x0042, B:382:0x004e, B:384:0x0057, B:388:0x0076, B:389:0x007b, B:391:0x0090, B:392:0x0094, B:396:0x00b7, B:397:0x00c2, B:416:0x0130, B:663:0x06bd, B:666:0x06d1, B:665:0x06ca, B:415:0x012d, B:438:0x0181, B:440:0x0185, B:437:0x017e, B:507:0x02f4, B:509:0x02f8, B:645:0x0671, B:647:0x0675, B:664:0x06c5, B:506:0x02f1, B:520:0x0321, B:522:0x0325, B:519:0x031e, B:527:0x0337, B:529:0x033b, B:530:0x0342, B:526:0x0334, B:531:0x0343, B:532:0x0349, B:534:0x0369, B:537:0x0370, B:539:0x0376, B:545:0x0391, B:547:0x03a4, B:548:0x03a7, B:542:0x0383, B:549:0x03b0, B:551:0x03b8, B:558:0x03c6, B:560:0x03e7, B:562:0x03f1, B:564:0x03f7, B:566:0x03ff, B:568:0x0405, B:569:0x0455, B:571:0x0469, B:573:0x0488, B:575:0x048c, B:577:0x0498, B:579:0x04f6, B:580:0x04fc, B:582:0x050f, B:584:0x051d, B:586:0x0523, B:587:0x0526, B:599:0x0553, B:600:0x055d, B:590:0x0535, B:592:0x053d, B:595:0x0547, B:614:0x05b4, B:616:0x05ba, B:621:0x05c9, B:622:0x05cc, B:623:0x05d0, B:625:0x05ea, B:627:0x05ee, B:629:0x0621, B:639:0x0650, B:640:0x0658, B:641:0x065d, B:619:0x05c0, B:601:0x055f, B:603:0x0563, B:605:0x0570, B:606:0x0572, B:608:0x058a, B:610:0x0591, B:612:0x0598, B:613:0x059d, B:642:0x0662, B:643:0x0667, B:644:0x066c, B:544:0x038b, B:504:0x02ec, B:524:0x032f, B:398:0x00c7, B:405:0x00f9, B:406:0x010f, B:408:0x0113, B:410:0x0117, B:513:0x0310, B:514:0x0314, B:420:0x0138, B:404:0x00f5, B:423:0x0141, B:424:0x0146, B:426:0x014b, B:446:0x01a1, B:447:0x01aa, B:449:0x01b0, B:451:0x01b6, B:453:0x01c5, B:455:0x01cd, B:456:0x01d0, B:458:0x01db, B:459:0x01e3, B:461:0x01e7, B:462:0x01ef, B:464:0x01f5, B:465:0x01fb, B:466:0x0227, B:468:0x0231, B:470:0x023c, B:471:0x024a, B:472:0x025c, B:474:0x0266, B:476:0x0271, B:479:0x0279, B:482:0x028a, B:483:0x0292, B:491:0x02b7, B:492:0x02bd, B:494:0x02c6, B:496:0x02ca, B:498:0x02d0, B:510:0x0301, B:499:0x02db, B:484:0x029a, B:503:0x02e7, B:487:0x02a3, B:490:0x02ab, B:511:0x0306, B:512:0x030b, B:413:0x0128, B:517:0x0319, B:435:0x0179, B:516:0x0316, B:630:0x0628, B:632:0x062c, B:634:0x0637, B:636:0x064a, B:637:0x064e, B:635:0x0645), top: B:676:0x0008, inners: #0, #4, #5, #6, #7, #8, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x06c5 A[Catch: all -> 0x06d2, TryCatch #3 {, blocks: (B:366:0x0008, B:368:0x000d, B:649:0x067f, B:653:0x069b, B:655:0x069f, B:656:0x06a2, B:658:0x06ad, B:659:0x06b3, B:661:0x06b6, B:662:0x06bc, B:652:0x0697, B:370:0x0015, B:372:0x0029, B:377:0x0035, B:379:0x003c, B:381:0x0042, B:382:0x004e, B:384:0x0057, B:388:0x0076, B:389:0x007b, B:391:0x0090, B:392:0x0094, B:396:0x00b7, B:397:0x00c2, B:416:0x0130, B:663:0x06bd, B:666:0x06d1, B:665:0x06ca, B:415:0x012d, B:438:0x0181, B:440:0x0185, B:437:0x017e, B:507:0x02f4, B:509:0x02f8, B:645:0x0671, B:647:0x0675, B:664:0x06c5, B:506:0x02f1, B:520:0x0321, B:522:0x0325, B:519:0x031e, B:527:0x0337, B:529:0x033b, B:530:0x0342, B:526:0x0334, B:531:0x0343, B:532:0x0349, B:534:0x0369, B:537:0x0370, B:539:0x0376, B:545:0x0391, B:547:0x03a4, B:548:0x03a7, B:542:0x0383, B:549:0x03b0, B:551:0x03b8, B:558:0x03c6, B:560:0x03e7, B:562:0x03f1, B:564:0x03f7, B:566:0x03ff, B:568:0x0405, B:569:0x0455, B:571:0x0469, B:573:0x0488, B:575:0x048c, B:577:0x0498, B:579:0x04f6, B:580:0x04fc, B:582:0x050f, B:584:0x051d, B:586:0x0523, B:587:0x0526, B:599:0x0553, B:600:0x055d, B:590:0x0535, B:592:0x053d, B:595:0x0547, B:614:0x05b4, B:616:0x05ba, B:621:0x05c9, B:622:0x05cc, B:623:0x05d0, B:625:0x05ea, B:627:0x05ee, B:629:0x0621, B:639:0x0650, B:640:0x0658, B:641:0x065d, B:619:0x05c0, B:601:0x055f, B:603:0x0563, B:605:0x0570, B:606:0x0572, B:608:0x058a, B:610:0x0591, B:612:0x0598, B:613:0x059d, B:642:0x0662, B:643:0x0667, B:644:0x066c, B:544:0x038b, B:504:0x02ec, B:524:0x032f, B:398:0x00c7, B:405:0x00f9, B:406:0x010f, B:408:0x0113, B:410:0x0117, B:513:0x0310, B:514:0x0314, B:420:0x0138, B:404:0x00f5, B:423:0x0141, B:424:0x0146, B:426:0x014b, B:446:0x01a1, B:447:0x01aa, B:449:0x01b0, B:451:0x01b6, B:453:0x01c5, B:455:0x01cd, B:456:0x01d0, B:458:0x01db, B:459:0x01e3, B:461:0x01e7, B:462:0x01ef, B:464:0x01f5, B:465:0x01fb, B:466:0x0227, B:468:0x0231, B:470:0x023c, B:471:0x024a, B:472:0x025c, B:474:0x0266, B:476:0x0271, B:479:0x0279, B:482:0x028a, B:483:0x0292, B:491:0x02b7, B:492:0x02bd, B:494:0x02c6, B:496:0x02ca, B:498:0x02d0, B:510:0x0301, B:499:0x02db, B:484:0x029a, B:503:0x02e7, B:487:0x02a3, B:490:0x02ab, B:511:0x0306, B:512:0x030b, B:413:0x0128, B:517:0x0319, B:435:0x0179, B:516:0x0316, B:630:0x0628, B:632:0x062c, B:634:0x0637, B:636:0x064a, B:637:0x064e, B:635:0x0645), top: B:676:0x0008, inners: #0, #4, #5, #6, #7, #8, #10, #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(QGK qgk, C54557RAs c54557RAs) throws C52313PkT {
        C54070Qnh c54070Qnh;
        boolean z;
        QGI qgi;
        C52740Psa c52740Psa;
        QR5 qr5;
        float fA00;
        QZR qzr;
        QZR qzr2;
        File file;
        String strA0q;
        long millis;
        InterfaceC56022RuS interfaceC56022RuSAJM;
        PfR pfR;
        if (c54557RAs.A07()) {
            return;
        }
        c54070Qnh = c54557RAs.A0S;
        if (c54070Qnh == null) {
            z = false;
            if (c54557RAs.A06()) {
            }
            InterfaceC55726RnR interfaceC55726RnR = c54557RAs.A0K;
            InterfaceC56077RvR interfaceC56077RvR = c54557RAs.A0J;
            InterfaceC55877RrW interfaceC55877RrW = c54557RAs.A0L;
            QZ6 qz6 = c54557RAs.A0O;
            QSX qsx = qz6.A0E;
            interfaceC56022RuSAJM = interfaceC55726RnR.AJM(interfaceC56077RvR, interfaceC55877RrW, qsx, -1, qsx.A1f());
            c54557RAs.A04 = interfaceC56022RuSAJM;
            if (z) {
                QTB.A01(interfaceC56022RuSAJM, qz6);
            } else {
                File file2 = c54557RAs.A0A;
                if (file2 == null) {
                    throw AnonymousClass001.A0P("audioOutputFile can only be null if useTranscodedAudioFile is false");
                }
                interfaceC56022RuSAJM.CyE(file2);
            }
            pfR = PfR.A02;
            interfaceC56022RuSAJM.Cuk(pfR, -1);
            if (interfaceC56022RuSAJM.BZA(pfR)) {
                c54557RAs.A00 = interfaceC56022RuSAJM.BBa();
            }
            c54557RAs.A04 = interfaceC56022RuSAJM;
            return;
        }
        z = true;
        c54557RAs.A0A = c54557RAs.A0U.ALx("audio_stream-", ".mp4");
        QZ6 qz62 = c54557RAs.A0O;
        QSX qsx2 = qz62.A0E;
        boolean zA0P = qsx2 != null ? qsx2.A0P() : false;
        if (c54070Qnh == null || zA0P) {
            InterfaceC56001Ru4 interfaceC56001Ru4AJ3 = c54557RAs.A0R.AJ3();
            C53862QhZ c53862QhZ = qz62.A0F;
            int i = c53862QhZ.A03;
            int i2 = c53862QhZ.A01;
            C24750yX.A0G(AbstractC53317QBy.A00, 3);
            C53447QHt c53447QHt = new C53447QHt();
            c53447QHt.A01 = i;
            c53447QHt.A00 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            QZ6 qz6A00 = qz62;
            C54044Qmv c54044Qmv = qz62.A0C;
            if (zA0P) {
                if (c54044Qmv == null) {
                    File file3 = qz62.A0G;
                    AbstractC54086QoK.A09(AnonymousClass001.A1S(file3), "Must have a source file or MediaComposition to transcode audio.");
                    C53763Qaa c53763Qaa = new C53763Qaa();
                    if (file3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C53778Qax c53778QaxA01 = AbstractC53802QbY.A01(c54557RAs.A0H, new C51764P1g(TimeUnit.MILLISECONDS, -1L, -1L), file3);
                    if (c53778QaxA01 != null) {
                        c53763Qaa.A04(c53778QaxA01);
                    }
                    c54044Qmv = new C54044Qmv(c53763Qaa);
                    qz6A00 = QZ6.A00(c54044Qmv, qz62);
                }
            } else if (c54044Qmv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            HashMap mapA0E = c54044Qmv.A0E(PfR.A02);
            int size = mapA0E != null ? mapA0E.size() : 0;
            if (zA0P && size == 0) {
                return;
            }
            AbstractC54086QoK.A09(size > 0, "Must have 1 or more audio tracks to transcode audio.");
            new C54044Qmv(new C53763Qaa());
            C52650Pqy c52650Pqy = new C52650Pqy();
            c52650Pqy.A01 = size;
            c52650Pqy.A02 = c53447QHt;
            c52650Pqy.A03 = c53447QHt;
            c52650Pqy.A04 = c54044Qmv;
            c52650Pqy.A00 = size;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            QSX qsx3 = qz6A00.A0E;
            if (qsx3.A1Q() && interfaceC56001Ru4AJ3.getWarmupDurationInSec() > 0) {
                HashSet hashSet = qz6A00.A0J;
                if (interfaceC56001Ru4AJ3.getWarmupDurationInSec() != 0 && !hashSet.isEmpty()) {
                    interfaceC56001Ru4AJ3.AHU(c52650Pqy);
                    C54033Qme c54033Qme = new C54033Qme(c54557RAs.A0H, c54557RAs.A0I, null, new QOL(interfaceC56001Ru4AJ3, new C54545RAg(), null, qz62), c54557RAs.A0J, null, qz62, c54557RAs.A0P, C0RG.A01);
                    c54557RAs.A01 = c54033Qme;
                    Handler handler = c54033Qme.A0D;
                    AbstractC50863Ofy.A1H(handler, 3);
                    AbstractC93734aB.A1I(handler, C18O.A09(hashSet, interfaceC56001Ru4AJ3.getWarmupDurationInSec()), 9);
                    c54033Qme.A0F.A02.DLJ();
                    AbstractC50863Ofy.A1H(handler, 5);
                }
            }
            interfaceC56001Ru4AJ3.AHU(c52650Pqy);
            C53917Qif c53917Qif = c54557RAs.A0I;
            Integer num = C0RG.A01;
            ExecutorService executorServiceA01 = c53917Qif.A01(num);
            C53926Qj3 c53926Qj3 = c54557RAs.A02;
            if (c53926Qj3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC56077RvR interfaceC56077RvR2 = c54557RAs.A0J;
            InterfaceC55918RsM interfaceC55918RsM = c54557RAs.A0M;
            C52670PrO c52670PrO = new C52670PrO();
            c52670PrO.A00 = 20;
            c52670PrO.A03 = null;
            c52670PrO.A05 = false;
            c52670PrO.A01 = 1;
            c52670PrO.A04 = null;
            c52670PrO.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            File file4 = c54557RAs.A0A;
            if (file4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA0s = AbstractC50863Ofy.A0s(file4);
            Context context = c54557RAs.A0H;
            AbstractC52795PtV abstractC52795PtV = c54557RAs.A03;
            if (abstractC52795PtV == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C54544RAf c54544RAf = new C54544RAf();
            RC0 rc0 = new RC0();
            rc0.A03 = c53926Qj3;
            rc0.A06 = qz6A00;
            rc0.A08 = executorServiceA01;
            rc0.A02 = interfaceC56077RvR2;
            rc0.A00 = context;
            rc0.A0D = new byte[7];
            rc0.A0C = AbstractC44810L6p.A1a(".aac", strA0s);
            rc0.A0B = interfaceC55918RsM.D7I();
            rc0.A0A = qsx3.A1X();
            InterfaceC55996Rty interfaceC55996RtyAL9 = interfaceC55918RsM.AL9(c52670PrO);
            rc0.A04 = interfaceC55996RtyAL9;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
            C24750yX.A0C(byteBufferAllocateDirect);
            rc0.A07 = byteBufferAllocateDirect;
            rc0.A01 = new MediaCodec.BufferInfo();
            rc0.A09 = AbstractC50863Ofy.A19(null);
            interfaceC55996RtyAL9.AHW(strA0s);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54544RAf.A03 = rc0;
            if (qsx3.A1X()) {
                c54544RAf.A03.A05 = qgk;
            }
            RC0 rc02 = c54544RAf.A03;
            rc02.A0E = new QGI();
            C53862QhZ c53862QhZ2 = rc02.A06.A0F;
            String str = "audioEncoder";
            if (c53862QhZ2.A02 == null) {
                for (PeK peK : (PeK[]) PeK.A00.toArray(new PeK[0])) {
                    if (peK != PeK.A02) {
                        String string = peK.toString();
                        int i3 = 1;
                        if ("lc".equalsIgnoreCase(string)) {
                            i3 = 2;
                        } else if (!"main".equalsIgnoreCase(string)) {
                            if ("ssr".equalsIgnoreCase(string)) {
                                i3 = 3;
                            } else if ("he".equalsIgnoreCase(string)) {
                                i3 = 5;
                            } else {
                                c52740Psa = null;
                                c53862QhZ2.A02 = c52740Psa;
                            }
                        }
                        c52740Psa = new C52740Psa();
                        c52740Psa.A00 = i3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53862QhZ2.A02 = c52740Psa;
                    }
                }
                C53926Qj3 c53926Qj32 = rc02.A03;
                qgi = rc02.A0E;
                if (qgi != null) {
                    C53783Qb5 c53783Qb5 = qgi.A00;
                    if (c53783Qb5 != null) {
                        MediaCodec mediaCodec = c53783Qb5.A05;
                        String name = null;
                        try {
                            name = mediaCodec.getName();
                        } catch (IllegalStateException unused) {
                        }
                        c53926Qj32.A0L = name;
                        c54544RAf.A03.DBm(abstractC52795PtV, 5);
                        c54544RAf.A00 = c53447QHt.A00 * 2;
                        c54544RAf.A01 = c53447QHt.A01;
                        c54544RAf.A02 = 0L;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C53926Qj3 c53926Qj33 = c54557RAs.A02;
                        if (c53926Qj33 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C54033Qme c54033Qme2 = new C54033Qme(context, c53917Qif, null, new QOL(interfaceC56001Ru4AJ3, c54544RAf, c54557RAs.A06, qz6A00), interfaceC56077RvR2, null, qz6A00, c54557RAs.A0P, num);
                        c54557RAs.A01 = c54033Qme2;
                        long jNanoTime = System.nanoTime();
                        AbstractC50863Ofy.A1H(c54033Qme2.A0D, 3);
                        C54033Qme c54033Qme3 = c54557RAs.A01;
                        if (c54033Qme3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        AbstractC50863Ofy.A1H(c54033Qme3.A0D, 1);
                        try {
                            C54033Qme c54033Qme4 = c54557RAs.A01;
                            if (c54033Qme4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c54033Qme4.A0F.A02.DLJ();
                            C54033Qme c54033Qme5 = c54557RAs.A01;
                            if (c54033Qme5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            AbstractC50863Ofy.A1H(c54033Qme5.A0D, 5);
                            c53926Qj33.A02 = AbstractC50863Ofy.A0J(jNanoTime);
                            InterfaceC55726RnR interfaceC55726RnR2 = c54557RAs.A0K;
                            InterfaceC56077RvR interfaceC56077RvR3 = c54557RAs.A0J;
                            InterfaceC55877RrW interfaceC55877RrW2 = c54557RAs.A0L;
                            QZ6 qz63 = c54557RAs.A0O;
                            QSX qsx4 = qz63.A0E;
                            interfaceC56022RuSAJM = interfaceC55726RnR2.AJM(interfaceC56077RvR3, interfaceC55877RrW2, qsx4, -1, qsx4.A1f());
                            c54557RAs.A04 = interfaceC56022RuSAJM;
                            if (z) {
                            }
                            pfR = PfR.A02;
                            interfaceC56022RuSAJM.Cuk(pfR, -1);
                            if (interfaceC56022RuSAJM.BZA(pfR)) {
                            }
                            c54557RAs.A04 = interfaceC56022RuSAJM;
                            return;
                        } catch (Throwable th) {
                            C18960nH.A0H("FBVideoResizeOperation", "audio transcode pipeline err", th);
                            throw th;
                        }
                    }
                    str = "encoderCodec";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            QGI qgi2 = rc02.A0E;
            if (qgi2 != null) {
                Pfp pfp = Pfp.A02;
                int i4 = c53862QhZ2.A03;
                int i5 = c53862QhZ2.A01;
                int i6 = c53862QhZ2.A00;
                C52740Psa c52740Psa2 = c53862QhZ2.A02;
                int i7 = c52740Psa2 != null ? c52740Psa2.A00 : 2;
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(pfp.value, i4, i5);
                C24750yX.A0C(mediaFormatCreateAudioFormat);
                mediaFormatCreateAudioFormat.setInteger("aac-profile", i7);
                mediaFormatCreateAudioFormat.setInteger("max-input-size", 64000);
                if (i6 > 0) {
                    mediaFormatCreateAudioFormat.setInteger(TraceFieldType.Bitrate, i6);
                }
                if (i4 > 0) {
                    mediaFormatCreateAudioFormat.setInteger("sample-rate", i4);
                }
                if (i5 > 0) {
                    mediaFormatCreateAudioFormat.setInteger("channel-count", i5);
                }
                C53783Qb5 c53783Qb5A07 = QYO.A01.A07(mediaFormatCreateAudioFormat, EnumC52166Pdw.A02, null, pfp.value, null);
                qgi2.A00 = c53783Qb5A07;
                c53783Qb5A07.A04();
                C53926Qj3 c53926Qj322 = rc02.A03;
                qgi = rc02.A0E;
                if (qgi != null) {
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        PfR pfR2 = PfR.A02;
        C54044Qmv c54044Qmv2 = qz62.A0C;
        if (c54044Qmv2 == null || c54044Qmv2.A07(pfR2, 0) == null) {
            qr5 = null;
        } else {
            QR5 qr52 = new QR5(c54044Qmv2, qsx2.A2H());
            qr52.A01(pfR2, 0);
            qr5 = qr52;
        }
        File file5 = qz62.A0G;
        File file6 = c54557RAs.A0A;
        if (file6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55726RnR interfaceC55726RnR3 = c54557RAs.A0K;
        RBC rbc = new RBC();
        InterfaceC56077RvR interfaceC56077RvR4 = c54557RAs.A0J;
        long j = qz62.A06;
        long j2 = qz62.A03;
        C53862QhZ c53862QhZ3 = qz62.A0F;
        if (qsx2 == null) {
            qsx2 = new QSX();
        }
        c54070Qnh.A01 = j;
        c54070Qnh.A00 = j2;
        c54070Qnh.A09 = c53862QhZ3;
        c54070Qnh.A0A = file6;
        String name2 = file6.getName();
        C24750yX.A0C(name2);
        if (AbstractC44810L6p.A1a(".mp4", name2)) {
            c54070Qnh.A0C = true;
        }
        QSX qsx5 = qsx2;
        InterfaceC56022RuS interfaceC56022RuSAJM2 = interfaceC55726RnR3.AJM(interfaceC56077RvR4, rbc, qsx5, 0, !qsx2.A2H());
        c54070Qnh.A07 = interfaceC56022RuSAJM2;
        File file7 = file5;
        C54070Qnh.A05(c54070Qnh, c54044Qmv2, interfaceC56022RuSAJM2, file7);
        C54070Qnh.A00(c54070Qnh);
        if (qr5 != null) {
            qr5.A01(pfR2, 0);
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            fA00 = qr5.A00(timeUnit, 0L);
            qzr = timeUnit;
        } else {
            fA00 = 1.0f;
            qzr = file7;
        }
        try {
            qzr2 = new QZR();
            try {
            } catch (Exception e) {
                QZR.A00(qzr2, e);
                try {
                    C54070Qnh.A01(c54070Qnh);
                } catch (Throwable th2) {
                    QZR.A00(qzr2, th2);
                }
                Throwable th3 = qzr2.A01;
                if (th3 != null) {
                    throw new C52313PkT("transcodeToAdts failed", th3);
                }
            }
            if (!interfaceC56022RuSAJM2.BZA(pfR2)) {
                if (c54044Qmv2 != null) {
                    millis = TimeUnit.MICROSECONDS.toMillis(AbstractC93734aB.A07(AbstractC54082QoB.A03(interfaceC56077RvR4, PfR.A05, c54044Qmv2, qsx2.A2I())));
                } else {
                    InterfaceC56022RuS interfaceC56022RuSAJM3 = null;
                    try {
                        interfaceC56022RuSAJM3 = interfaceC55726RnR3.AJM(interfaceC56077RvR4, rbc, qsx5, -1, !qsx2.A2H());
                        C54070Qnh.A05(c54070Qnh, c54044Qmv2, interfaceC56022RuSAJM3, file5);
                        interfaceC56022RuSAJM3.Cuk(PfR.A05, 0);
                        millis = (long) (TimeUnit.MICROSECONDS.toMillis(interfaceC56022RuSAJM3.Aks()) / fA00);
                        interfaceC56022RuSAJM3.release();
                    } catch (Throwable th4) {
                        if (interfaceC56022RuSAJM3 == null) {
                            throw th4;
                        }
                        interfaceC56022RuSAJM3.release();
                        throw th4;
                    }
                }
                File file8 = c54070Qnh.A0A;
                if (file8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53862QhZ c53862QhZ4 = c54070Qnh.A09;
                if (c53862QhZ4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c54070Qnh.A07(c53862QhZ4, file8, millis);
                file8.length();
                boolean z2 = file6.length() > 0;
                try {
                    C54070Qnh.A01(c54070Qnh);
                } catch (Throwable th5) {
                    QZR.A00(qzr2, th5);
                }
                Throwable th6 = qzr2.A01;
                if (th6 != null) {
                    throw new C52313PkT("transcodeToAdts failed", th6);
                }
                if (z2) {
                    InterfaceC55726RnR interfaceC55726RnR22 = c54557RAs.A0K;
                    InterfaceC56077RvR interfaceC56077RvR32 = c54557RAs.A0J;
                    InterfaceC55877RrW interfaceC55877RrW22 = c54557RAs.A0L;
                    QZ6 qz632 = c54557RAs.A0O;
                    QSX qsx42 = qz632.A0E;
                    interfaceC56022RuSAJM = interfaceC55726RnR22.AJM(interfaceC56077RvR32, interfaceC55877RrW22, qsx42, -1, qsx42.A1f());
                    c54557RAs.A04 = interfaceC56022RuSAJM;
                    if (z) {
                    }
                    pfR = PfR.A02;
                    interfaceC56022RuSAJM.Cuk(pfR, -1);
                    if (interfaceC56022RuSAJM.BZA(pfR)) {
                    }
                    c54557RAs.A04 = interfaceC56022RuSAJM;
                    return;
                }
                throw new C52313PkT("Failed to transcode audio stream.");
            }
            interfaceC56022RuSAJM2.Cuk(pfR2, 0);
            if (c54044Qmv2 != null && AbstractC54082QoB.A0B(c54044Qmv2)) {
                try {
                    long jAks = interfaceC56022RuSAJM2.Aks();
                    InterfaceC55725RnQ interfaceC55725RnQ = c54070Qnh.A06;
                    if (interfaceC55725RnQ == null) {
                        throw new C52313PkT("Renderer Factory is not set");
                    }
                    C53862QhZ c53862QhZ5 = c54070Qnh.A09;
                    if (c53862QhZ5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c53862QhZ5.A01 = 2;
                    c53862QhZ5.A00 = 128000;
                    c54070Qnh.A05 = interfaceC55725RnQ.AJ5(c54070Qnh, c53862QhZ5);
                    C54070Qnh.A02(c54070Qnh, c53862QhZ5.A03, c54070Qnh.A0M, 2);
                    InterfaceC55824RqK interfaceC55824RqK = c54070Qnh.A05;
                    if (interfaceC55824RqK == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC55824RqK.A8y(c54044Qmv2, jAks);
                    try {
                        C54070Qnh.A01(c54070Qnh);
                    } catch (Throwable th7) {
                        QZR.A00(qzr2, th7);
                    }
                    Throwable th8 = qzr2.A01;
                    if (th8 != null) {
                        throw new C52313PkT("transcodeToAdts failed", th8);
                    }
                    InterfaceC55726RnR interfaceC55726RnR222 = c54557RAs.A0K;
                    InterfaceC56077RvR interfaceC56077RvR322 = c54557RAs.A0J;
                    InterfaceC55877RrW interfaceC55877RrW222 = c54557RAs.A0L;
                    QZ6 qz6322 = c54557RAs.A0O;
                    QSX qsx422 = qz6322.A0E;
                    interfaceC56022RuSAJM = interfaceC55726RnR222.AJM(interfaceC56077RvR322, interfaceC55877RrW222, qsx422, -1, qsx422.A1f());
                    c54557RAs.A04 = interfaceC56022RuSAJM;
                    if (z) {
                    }
                    pfR = PfR.A02;
                    interfaceC56022RuSAJM.Cuk(pfR, -1);
                    if (interfaceC56022RuSAJM.BZA(pfR)) {
                    }
                    c54557RAs.A04 = interfaceC56022RuSAJM;
                    return;
                } catch (Throwable th9) {
                    throw new C52313PkT("Audio Mixing failed", th9);
                }
            }
            MediaFormat mediaFormatBBa = interfaceC56022RuSAJM2.BBa();
            if (mediaFormatBBa != null && (strA0q = AbstractC50863Ofy.A0q(mediaFormatBBa)) != null) {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(strA0q);
                C24750yX.A0C(mediaCodecCreateDecoderByType);
                c54070Qnh.A02 = mediaCodecCreateDecoderByType;
                if (mediaFormatBBa.containsKey("encoder-delay") && mediaFormatBBa.getInteger("encoder-delay") > 10000) {
                    mediaFormatBBa.setInteger("encoder-delay", 0);
                }
                mediaCodecCreateDecoderByType.configure(mediaFormatBBa, (Surface) null, (MediaCrypto) null, 0);
                mediaCodecCreateDecoderByType.start();
                if (c53862QhZ3.A00 == -1) {
                    c53862QhZ3.A00 = mediaFormatBBa.getInteger(TraceFieldType.Bitrate);
                }
                if (c53862QhZ3.A01 == -1) {
                    c53862QhZ3.A01 = mediaFormatBBa.getInteger("channel-count");
                }
                int i8 = c53862QhZ3.A03;
                int integer = i8;
                if (i8 == -1) {
                    integer = mediaFormatBBa.getInteger("sample-rate");
                }
                ByteBuffer[] inputBuffers = mediaCodecCreateDecoderByType.getInputBuffers();
                C24750yX.A0C(inputBuffers);
                ByteBuffer[] outputBuffers = mediaCodecCreateDecoderByType.getOutputBuffers();
                C24750yX.A0C(outputBuffers);
                byte[] bArr = c54070Qnh.A0M;
                int i9 = integer;
                C54070Qnh.A02(c54070Qnh, i9, bArr, c53862QhZ3.A01);
                MediaCodec.BufferInfo bufferInfo = c54070Qnh.A0L;
                MediaFormat outputFormat = mediaFormatBBa;
                C54070Qnh.A03(c54070Qnh, bufferInfo, outputFormat, bArr, fA00, i9);
                float f = fA00;
                boolean z3 = false;
                boolean z4 = false;
                loop0: while (true) {
                    int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(0L);
                    if (iDequeueInputBuffer >= 0) {
                        ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                        C24750yX.A0F(byteBuffer);
                        int iCl2 = interfaceC56022RuSAJM2.Cl2(byteBuffer);
                        if (iCl2 < 0) {
                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z3 = true;
                        } else {
                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, iCl2, interfaceC56022RuSAJM2.BBb(), 0);
                            interfaceC56022RuSAJM2.A80();
                        }
                    }
                    do {
                        MediaCodec.BufferInfo bufferInfo2 = c54070Qnh.A0K;
                        int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo2, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        if (iDequeueOutputBuffer >= 0) {
                            ByteBuffer byteBuffer2 = outputBuffers[iDequeueOutputBuffer];
                            AbstractC50865Og0.A1I(bufferInfo2, byteBuffer2);
                            C53744QaA c53744QaA = c54070Qnh.A08;
                            if (c53744QaA == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if ((bufferInfo2.flags & 4) == 0) {
                                if (qr5 != null) {
                                    fA00 = qr5.A00(TimeUnit.MICROSECONDS, bufferInfo2.presentationTimeUs);
                                }
                                if (f != fA00) {
                                    c53744QaA.A01();
                                    C54070Qnh.A03(c54070Qnh, bufferInfo, outputFormat, bArr, fA00, integer);
                                }
                                c53744QaA.A02(byteBuffer2);
                                f = fA00;
                            } else {
                                c53744QaA.A01();
                                z4 = true;
                            }
                            AbstractC50865Og0.A1I(bufferInfo2, byteBuffer2);
                            mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        } else if (iDequeueOutputBuffer == -3) {
                            outputBuffers = mediaCodecCreateDecoderByType.getOutputBuffers();
                        } else if (iDequeueOutputBuffer == -2) {
                            outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                            C54070Qnh.A03(c54070Qnh, bufferInfo, outputFormat, bArr, fA00, integer);
                        }
                        C54070Qnh.A04(c54070Qnh, bufferInfo, bArr);
                        if (z4) {
                            MediaCodec mediaCodec2 = c54070Qnh.A03;
                            if (mediaCodec2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iDequeueInputBuffer2 = mediaCodec2.dequeueInputBuffer(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            if (iDequeueInputBuffer2 >= 0) {
                                mediaCodec2.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                            }
                        }
                        if (C54070Qnh.A06(bufferInfo, c54070Qnh, bArr)) {
                            try {
                                break loop0;
                            } catch (Throwable th10) {
                                QZR.A00(qzr2, th10);
                            }
                        }
                    } while (z3);
                }
                file = c54070Qnh.A0A;
                if (file != null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        } finally {
        }
        Throwable th11 = qzr2.A01;
        if (th11 != null) {
            throw new C52313PkT("transcodeToAdts failed", th11);
        }
        file = c54070Qnh.A0A;
        if (file != null) {
        }
    }

    private final void A05(boolean z) {
        if (z && this.A0X) {
            throw new CancellationException("Operation Cancelled");
        }
    }

    private final boolean A06() {
        RBH rbhA00;
        String str;
        String str2;
        if (A07()) {
            return false;
        }
        QZ6 qz6 = this.A0O;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv != null) {
            PfR pfR = PfR.A02;
            if (!AbstractC54082QoB.A0A(pfR, c54044Qmv) && !c54044Qmv.A0I(pfR)) {
                InterfaceC56077RvR interfaceC56077RvR = this.A0J;
                InterfaceC55877RrW interfaceC55877RrW = this.A0L;
                QSX qsx = qz6.A0E;
                if (Q8I.A00(interfaceC56077RvR, pfR, c54044Qmv, interfaceC55877RrW, qsx.A1a())) {
                    if (qsx.A1C()) {
                        File file = qz6.A0G;
                        if (file != null) {
                            RBH rbhA002 = Q8W.A00(interfaceC55877RrW, AbstractC50863Ofy.A0s(file));
                            if (rbhA002 != null && (str2 = rbhA002.A02) != null && C24750yX.A0W(Pfp.A03.value, 1, str2)) {
                            }
                        } else {
                            HashMap mapA0E = c54044Qmv.A0E(pfR);
                            if (mapA0E != null) {
                                Iterator itA11 = AnonymousClass001.A11(mapA0E);
                                loop0: while (itA11.hasNext()) {
                                    Iterator itA00 = C53778Qax.A00((C53778Qax) itA11.next());
                                    while (itA00.hasNext()) {
                                        File file2 = AbstractC50863Ofy.A0W(itA00).A04.A01;
                                        if (file2 != null && ((rbhA00 = Q8W.A00(interfaceC55877RrW, AbstractC50863Ofy.A0s(file2))) == null || (str = rbhA00.A02) == null || !C24750yX.A0W(Pfp.A03.value, 1, str))) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (qsx.A0s()) {
                        boolean zA2I = qsx.A2I();
                        try {
                            if (!AbstractC54082QoB.A09(interfaceC56077RvR, pfR, c54044Qmv)) {
                                Iterator itA0z = C18N.A0z(AbstractC54082QoB.A06(pfR, c54044Qmv));
                                long jA00 = 0;
                                while (itA0z.hasNext()) {
                                    C53778Qax c53778Qax = (C53778Qax) C18N.A0o(itA0z);
                                    C24750yX.A0G(c53778Qax, 0);
                                    jA00 += AbstractC54082QoB.A00(null, interfaceC56077RvR, c53778Qax, false);
                                }
                                if (jA00 != Math.max(AbstractC54082QoB.A03(interfaceC56077RvR, pfR, c54044Qmv, zA2I), AbstractC54082QoB.A03(interfaceC56077RvR, PfR.A05, c54044Qmv, zA2I))) {
                                    return true;
                                }
                            }
                        } catch (Exception e) {
                            AbstractC19000nL.A04("MediaCompositionUtil", "Error checking if silent audio should be generated", e);
                        }
                    }
                }
            }
            return true;
        }
        return qz6.A0T;
    }

    private final boolean A07() {
        QZ6 qz6;
        try {
            qz6 = this.A0O;
        } catch (Exception unused) {
        }
        if (!qz6.A0K) {
            C54044Qmv c54044Qmv = qz6.A0C;
            if (c54044Qmv != null) {
                PfR pfR = PfR.A02;
                if (c54044Qmv.A0E(pfR) != null) {
                    HashMap mapA0E = c54044Qmv.A0E(pfR);
                    if (mapA0E != null) {
                        if (mapA0E.isEmpty()) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC55874RrT
    public void ADu(String str) {
        C52890PvC c52890PvC;
        C54033Qme c54033Qme;
        this.A0X = true;
        InterfaceC56028RuZ interfaceC56028RuZ = this.A09;
        if (interfaceC56028RuZ != null) {
            interfaceC56028RuZ.cancel();
        }
        if (this.A01 != null && this.A0O.A0E.A1V() && (c54033Qme = this.A01) != null) {
            c54033Qme.A0F.A02.cancel();
        }
        QQH qqh = this.A06;
        if (qqh != null) {
            qqh.A0I = true;
        }
        if (this.A0Q || (c52890PvC = this.A05) == null) {
            return;
        }
        c52890PvC.A02();
    }

    @Override // p000X.InterfaceC55874RrT
    public int Aye() {
        QZ6 qz6 = this.A0O;
        if (qz6.A0L) {
            return 0;
        }
        if (!qz6.A0P) {
            return 1;
        }
        long j = qz6.A07;
        int iCeil = 4;
        if (j <= 0) {
            return 4;
        }
        try {
            PfR pfR = PfR.A05;
            iCeil = (int) Math.ceil(QTB.A00(this.A0H, this.A0J, pfR, qz6) / j);
            return iCeil;
        } catch (C52313PkT | IOException unused) {
            return iCeil;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:1023:0x0491 A[Catch: all -> 0x0c86, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:1043:0x04e0 A[Catch: all -> 0x0c86, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:1063:0x052f A[Catch: all -> 0x0c86, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:1168:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:1171:0x075d A[Catch: all -> 0x0a2e, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1173:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:1178:0x077a A[Catch: all -> 0x0a2e, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1210:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:1220:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:1221:0x0849 A[Catch: all -> 0x0a2e, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1232:0x0893 A[Catch: all -> 0x0a2e, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1261:0x093c A[Catch: all -> 0x0a2e, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1285:0x09e4 A[Catch: all -> 0x0a2e, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1293:0x0a04 A[Catch: all -> 0x0a2e, TRY_ENTER, TryCatch #6 {all -> 0x0a2e, blocks: (B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29), top: B:1520:0x0729, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:1414:0x0bd6 A[Catch: all -> 0x0c86, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:1422:0x0bf4 A[Catch: all -> 0x0c86, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:1461:0x0c7c A[Catch: all -> 0x0c86, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:863:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x0105 A[Catch: all -> 0x0c86, TRY_LEAVE, TryCatch #3 {all -> 0x0c86, blocks: (B:856:0x0093, B:858:0x0099, B:859:0x009c, B:861:0x00a2, B:864:0x00aa, B:866:0x00bb, B:868:0x00bf, B:871:0x00cb, B:872:0x00cd, B:874:0x00d1, B:887:0x00f4, B:888:0x00f6, B:890:0x0105, B:892:0x011a, B:894:0x0126, B:896:0x0138, B:898:0x013c, B:900:0x015f, B:902:0x0167, B:904:0x0172, B:906:0x0176, B:907:0x017b, B:948:0x025f, B:950:0x0263, B:952:0x0273, B:955:0x028d, B:957:0x0295, B:959:0x02a2, B:963:0x02af, B:1462:0x0c81, B:1463:0x0c85, B:962:0x02a9, B:954:0x027f, B:964:0x02b2, B:966:0x02b8, B:967:0x02be, B:970:0x032a, B:972:0x0335, B:974:0x0353, B:975:0x0359, B:978:0x0367, B:980:0x038c, B:982:0x0390, B:984:0x03ab, B:986:0x03af, B:987:0x03b1, B:989:0x03c5, B:991:0x03c9, B:992:0x03cc, B:994:0x03d0, B:995:0x03d3, B:1002:0x043d, B:1004:0x0447, B:1006:0x044f, B:1008:0x0453, B:1010:0x0457, B:1011:0x045b, B:1013:0x0461, B:1014:0x046b, B:1016:0x0471, B:1017:0x0479, B:1019:0x047f, B:1021:0x0489, B:1023:0x0491, B:1024:0x0494, B:1026:0x049e, B:1028:0x04a2, B:1030:0x04a6, B:1031:0x04aa, B:1033:0x04b0, B:1034:0x04ba, B:1036:0x04c0, B:1037:0x04c8, B:1039:0x04ce, B:1041:0x04d8, B:1043:0x04e0, B:1044:0x04e3, B:1046:0x04ed, B:1048:0x04f1, B:1050:0x04f5, B:1051:0x04f9, B:1053:0x04ff, B:1054:0x0509, B:1056:0x050f, B:1057:0x0517, B:1059:0x051d, B:1061:0x0527, B:1063:0x052f, B:1064:0x0532, B:1066:0x0541, B:1068:0x0557, B:1070:0x0594, B:1071:0x05a8, B:1073:0x05ac, B:1099:0x0640, B:1101:0x0648, B:1103:0x0650, B:1105:0x0656, B:1124:0x068a, B:1108:0x065e, B:1110:0x066a, B:1112:0x066e, B:1122:0x0684, B:1125:0x0690, B:997:0x0428, B:1000:0x0430, B:1126:0x0698, B:1128:0x06a1, B:1130:0x06ac, B:1132:0x06b4, B:1134:0x06ba, B:1135:0x06be, B:1147:0x06fe, B:1136:0x06cb, B:1138:0x06cf, B:1140:0x06d3, B:1141:0x06df, B:1142:0x06e8, B:1144:0x06ec, B:1145:0x06f1, B:1388:0x0b70, B:1453:0x0c5c, B:1454:0x0c60, B:1410:0x0bb8, B:1412:0x0bbf, B:1414:0x0bd6, B:1416:0x0bda, B:1418:0x0bde, B:1419:0x0be7, B:1420:0x0bed, B:1422:0x0bf4, B:1424:0x0bf8, B:1426:0x0bfc, B:1433:0x0c22, B:1428:0x0c0a, B:1430:0x0c0e, B:1432:0x0c1a, B:1434:0x0c27, B:1435:0x0c2c, B:1427:0x0c01, B:1411:0x0bbc, B:1394:0x0b7d, B:1407:0x0bae, B:1409:0x0bb2, B:1444:0x0c44, B:1447:0x0c4a, B:1449:0x0c4e, B:1456:0x0c65, B:1457:0x0c68, B:1450:0x0c53, B:1452:0x0c57, B:1455:0x0c61, B:1458:0x0c6e, B:968:0x0325, B:1460:0x0c74, B:899:0x015a, B:1461:0x0c7c, B:877:0x00dc, B:879:0x00e0, B:882:0x00e6, B:883:0x00e8, B:885:0x00f0, B:1149:0x0705, B:1151:0x0709, B:1153:0x0715, B:1292:0x09fb, B:1315:0x0a48, B:1316:0x0a49, B:1387:0x0b6f, B:1318:0x0a51, B:1319:0x0a54, B:1321:0x0a58, B:1323:0x0a5c, B:1325:0x0a60, B:1327:0x0a64, B:1329:0x0a77, B:1331:0x0a86, B:1333:0x0a8c, B:1335:0x0a90, B:1337:0x0a96, B:1339:0x0aa1, B:1386:0x0b6b, B:1341:0x0aa9, B:1342:0x0aaf, B:1343:0x0ab3, B:1344:0x0ab4, B:1346:0x0abf, B:1348:0x0ac5, B:1350:0x0acc, B:1352:0x0adb, B:1353:0x0add, B:1354:0x0ae1, B:1356:0x0ae5, B:1357:0x0aed, B:1358:0x0af2, B:1359:0x0af6, B:1360:0x0af7, B:1362:0x0afd, B:1364:0x0b06, B:1366:0x0b10, B:1368:0x0b19, B:1369:0x0b1e, B:1371:0x0b24, B:1373:0x0b31, B:1374:0x0b33, B:1375:0x0b37, B:1377:0x0b3b, B:1381:0x0b52, B:1379:0x0b4d, B:1380:0x0b51, B:1378:0x0b42, B:1382:0x0b57, B:1383:0x0b5c, B:1384:0x0b61, B:1385:0x0b66, B:1303:0x0a2f, B:1305:0x0a33, B:1306:0x0a36, B:1308:0x0a3a, B:1310:0x0a3f, B:1313:0x0a46, B:1154:0x0729, B:1156:0x072d, B:1158:0x0736, B:1160:0x073c, B:1162:0x0742, B:1164:0x074b, B:1166:0x074f, B:1169:0x0755, B:1171:0x075d, B:1194:0x07c8, B:1196:0x07d3, B:1198:0x07d9, B:1267:0x095c, B:1269:0x0960, B:1271:0x0969, B:1273:0x096d, B:1275:0x0971, B:1278:0x09a8, B:1279:0x09b7, B:1281:0x09bd, B:1282:0x09c1, B:1283:0x09db, B:1285:0x09e4, B:1288:0x09ec, B:1290:0x09f6, B:1293:0x0a04, B:1301:0x0a2d, B:1294:0x0a09, B:1295:0x0a10, B:1296:0x0a15, B:1297:0x0a1a, B:1298:0x0a1f, B:1199:0x07e5, B:1201:0x07e9, B:1203:0x07ef, B:1204:0x07f3, B:1206:0x07f9, B:1174:0x0766, B:1176:0x0776, B:1299:0x0a24, B:1178:0x077a, B:1180:0x0786, B:1181:0x078f, B:1183:0x0795, B:1185:0x079b, B:1187:0x079f, B:1189:0x07a7, B:1191:0x07be, B:1193:0x07c2, B:1225:0x0881, B:1227:0x0885, B:1229:0x088d, B:1230:0x088f, B:1232:0x0893, B:1234:0x08ac, B:1235:0x08b1, B:1237:0x08b5, B:1240:0x08c1, B:1242:0x08c9, B:1259:0x0930, B:1243:0x08e0, B:1245:0x08e4, B:1247:0x0902, B:1248:0x0905, B:1250:0x090e, B:1251:0x0911, B:1253:0x091b, B:1254:0x0921, B:1256:0x0927, B:1260:0x0936, B:1261:0x093c, B:1212:0x0817, B:1213:0x081f, B:1215:0x0829, B:1216:0x082e, B:1218:0x0839, B:1222:0x085c, B:1224:0x0864, B:1262:0x0942, B:1221:0x0849, B:1263:0x0948, B:1264:0x094e, B:1265:0x0954, B:1300:0x0a29, B:908:0x019d, B:910:0x01a3, B:912:0x01a7, B:914:0x01bf, B:915:0x01c7, B:923:0x01de, B:925:0x01e8, B:943:0x024e, B:946:0x025c, B:926:0x01f6, B:929:0x01fe, B:931:0x0230, B:942:0x0249, B:945:0x0258, B:917:0x01cd, B:944:0x0253, B:1074:0x05b2, B:1076:0x05be, B:1078:0x05c2, B:1079:0x05e2, B:1081:0x05e8, B:1091:0x0610, B:1096:0x063c, B:1094:0x0624, B:1095:0x0638), top: B:1515:0x0093, inners: #2, #9, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:919:0x01d6  */
    @Override // p000X.InterfaceC55874RrT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C52313PkT c52313PkT;
        C52890PvC c52890PvC;
        C53926Qj3 c53926Qj3;
        C53926Qj3 c53926Qj32;
        InterfaceC55826RqM interfaceC55826RqM;
        InterfaceC56028RuZ interfaceC56028RuZA02;
        InterfaceC56028RuZ interfaceC56028RuZ;
        C53778Qax c53778QaxA07;
        C52400Pmg c52400Pmg;
        HashMap mapA0E;
        boolean z;
        List listA0F;
        HashMap mapA0E2;
        AbstractC52795PtV abstractC52795PtV;
        C52890PvC c52890PvC2;
        C53448QHu c53448QHu;
        C52890PvC c52890PvC3;
        boolean z2;
        C52890PvC c52890PvC4;
        InterfaceC56022RuS interfaceC56022RuS;
        Collection collectionValues;
        C52872Pus c52872Pus;
        IllegalStateException th;
        Map map;
        boolean zADj;
        String str;
        int i;
        InterfaceC56022RuS interfaceC56022RuS2;
        List list;
        AbstractC53794QbQ.A01("FbVideoResizeOperation.run()");
        C53926Qj3 c53926Qj33 = new C53926Qj3();
        RA2 ra2 = new RA2();
        c53926Qj33.A0I = ra2;
        QZ6 qz6 = this.A0O;
        C53734QZx c53734QZx = qz6.A0A;
        if (c53734QZx != null && (list = c53734QZx.A0J) != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC22245AiP) it.next()).CwE(ra2);
            }
        }
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv != null && qz6.A0E.A23()) {
            Iterator itA10 = AnonymousClass001.A10(c54044Qmv.A0C(PfR.A05));
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                entryA13.getKey();
                Iterator itA102 = AbstractC22353AkE.A10(entryA13.getValue());
                while (itA102.hasNext()) {
                    MediaEffect mediaEffectA00 = C53906QiN.A00(itA102);
                    if (mediaEffectA00 instanceof P6P) {
                        InterfaceC22245AiP interfaceC22245AiP = ((P6P) mediaEffectA00).A00;
                        if (interfaceC22245AiP == null) {
                            C24750yX.A0O("glRenderer");
                            throw C0RU.createAndThrow();
                        }
                        interfaceC22245AiP.CwE(ra2);
                    }
                }
            }
        }
        this.A02 = c53926Qj33;
        QZR qzr = new QZR();
        long jNanoTime = System.nanoTime();
        Future futureSubmit = null;
        try {
            InterfaceC55970RtT interfaceC55970RtT = qz6.A0B;
            if (interfaceC55970RtT != null) {
                interfaceC55970RtT.onStart();
            }
            if (this.A0S == null) {
                boolean z3 = A06();
                C53733QZw c53733QZw = this.A0T;
                C0BN c0bn = new C0BN();
                C0BN c0bn2 = new C0BN();
                if (c54044Qmv != null) {
                    if (!qz6.A0K && c54044Qmv.A03.containsKey(PfR.A02) && z3) {
                        c0bn.element = true;
                    }
                    if (!qz6.A0L && c54044Qmv.A03.containsKey(PfR.A05)) {
                        c0bn2.element = true;
                    }
                    this.A03 = new P6A(interfaceC55970RtT, c0bn, c0bn2);
                    c53926Qj3 = this.A02;
                    if (c53926Qj3 != null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c53926Qj3.A0Y = z3;
                    boolean z4 = this.A0W;
                    A05(z4);
                    AbstractC54086QoK.A09(AbstractC93744aC.A1X(AbstractC36437HSs.A15(), Thread.currentThread()), null);
                    System.gc();
                    c53926Qj3.A0d = AnonymousClass001.A1S(c54044Qmv);
                    QSX qsx = qz6.A0E;
                    c53926Qj3.A0Z = qsx.A1X();
                    if (z3 && this.A0E) {
                        QGK qgk = new QGK(this);
                        ExecutorService executorServiceA01 = this.A0I.A01(C0RG.A0D);
                        this.A0C = executorServiceA01;
                        futureSubmit = executorServiceA01.submit(new CallableC51116OkM(this, qgk, 17));
                        C24750yX.A0C(futureSubmit);
                    } else {
                        A04(null, this);
                    }
                    long j = qz6.A05;
                    if (this.A04 != null) {
                        A05(z4);
                        if (j >= 0 && (interfaceC56022RuS2 = this.A04) != null) {
                            interfaceC56022RuS2.CuY(j);
                        }
                        this.A0F = AbstractC50863Ofy.A03((256000.0f / 8.0f) * TimeUnit.MILLISECONDS.convert(QTB.A00(this.A0H, this.A0J, PfR.A02, qz6), TimeUnit.MICROSECONDS), 1000.0f);
                    }
                    try {
                        boolean z5 = qz6.A0L;
                        if (!z5) {
                            InterfaceC55735Rna interfaceC55735Rna = this.A0V;
                            if (interfaceC55735Rna == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            this.A08 = interfaceC55735Rna.AJN(c54044Qmv, AbstractC54083QoE.A0C(qz6));
                            c53926Qj3.A0g = AbstractC54083QoE.A0C(qz6);
                            if (AbstractC54083QoE.A0C(qz6)) {
                                zADj = this.A0L.ADj();
                                str = "Incompatible MediaExtractor for passthrough";
                            } else if (c53734QZx != null) {
                                zADj = this.A0L.ADl();
                                str = "Incompatible Parameters for Transcoding";
                            }
                            AbstractC54086QoK.A09(zADj, str);
                            if (c54044Qmv != null && c53734QZx != null) {
                                List listA0F2 = c54044Qmv.A0F(PfR.A05, 0);
                                if (listA0F2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c53734QZx.A0N = ((C52891PvD) listA0F2.get(0)).A04(A0Y);
                            }
                            if (!AbstractC54083QoE.A0C(qz6)) {
                                if (c53734QZx == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                this.A0G = AbstractC50863Ofy.A03((c53734QZx.A00() / 8.0f) * TimeUnit.MILLISECONDS.convert(QTB.A00(this.A0H, this.A0J, PfR.A05, qz6), TimeUnit.MICROSECONDS), 1000.0f);
                                c53926Qj3.A00 = c53734QZx.A00();
                                C52872Pus c52872Pus2 = c53734QZx.A0G;
                                String str2 = (c52872Pus2 == null || (i = c52872Pus2.A01) == 1) ? "baseline" : i != 2 ? i != 8 ? "" : "high" : "main";
                                c53926Qj3.A0N = str2;
                            }
                        }
                        if (z3 && this.A0E) {
                            AbstractC53794QbQ.A01("FbVideoResizeOperation wait for audio format");
                            long jNanoTime2 = System.nanoTime();
                            boolean zAwait = true;
                            if (this.A00 == null) {
                                try {
                                    zAwait = this.A0B.await(1L, TimeUnit.SECONDS);
                                } catch (InterruptedException e) {
                                    C18960nH.A0K("FBVideoResizeOperation", "Fails to get audio format within timeout of %d seconds", e, 1);
                                    zAwait = false;
                                }
                            }
                            long jA0J = AbstractC50863Ofy.A0J(jNanoTime2);
                            C53926Qj3 c53926Qj34 = this.A02;
                            if (c53926Qj34 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c53926Qj34.A01 = TimeUnit.NANOSECONDS.toMillis(jA0J);
                            AbstractC53794QbQ.A00();
                            if (!zAwait) {
                                c53926Qj3.A0a = true;
                                if (futureSubmit == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                futureSubmit.get();
                            }
                        }
                        boolean z6 = this.A0E;
                        MediaFormat mediaFormatA00 = z6 ? A00(this.A00) : this.A00;
                        InterfaceC55875RrU interfaceC55875RrU = this.A0U;
                        InterfaceC55918RsM interfaceC55918RsM = this.A0M;
                        Context context = this.A0H;
                        int iAye = Aye();
                        InterfaceC56022RuS interfaceC56022RuS3 = this.A04;
                        C53917Qif c53917Qif = this.A0I;
                        InterfaceC55826RqM interfaceC55826RqM2 = this.A08;
                        long j2 = this.A0G;
                        long j3 = this.A0F;
                        InterfaceC56077RvR interfaceC56077RvR = this.A0J;
                        C52890PvC c52890PvC5 = new C52890PvC();
                        c52890PvC5.A09 = interfaceC55875RrU;
                        c52890PvC5.A0B = interfaceC55918RsM;
                        c52890PvC5.A0D = qz6;
                        c52890PvC5.A08 = c53926Qj3;
                        c52890PvC5.A03 = context;
                        c52890PvC5.A00 = iAye;
                        c52890PvC5.A04 = mediaFormatA00;
                        c52890PvC5.A0A = interfaceC56022RuS3;
                        c52890PvC5.A05 = c53917Qif;
                        c52890PvC5.A0E = interfaceC55826RqM2;
                        c52890PvC5.A02 = j2;
                        c52890PvC5.A01 = j3;
                        c52890PvC5.A06 = c53733QZw;
                        c52890PvC5.A07 = interfaceC56077RvR;
                        c52890PvC5.A0H = AnonymousClass001.A0w();
                        c52890PvC5.A0G = AnonymousClass001.A0w();
                        Map mapA1D = AbstractC44812L6r.A1D();
                        C24750yX.A0C(mapA1D);
                        c52890PvC5.A0I = mapA1D;
                        c52890PvC5.A0F = AnonymousClass001.A0t();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A05 = c52890PvC5;
                        AbstractC53794QbQ.A01("FbVideoResizeOperation.configureMultiOutputCoordinator");
                        C52890PvC c52890PvC6 = this.A05;
                        if (c52890PvC6 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C52400Pmg c52400Pmg2 = this.A0N;
                        C24750yX.A0G(c52400Pmg2, 0);
                        c52890PvC6.A0C = c52400Pmg2;
                        PfR pfR = PfR.A05;
                        InterfaceC56077RvR interfaceC56077RvR2 = c52890PvC6.A07;
                        QZ6 qz62 = c52890PvC6.A0D;
                        Context context2 = c52890PvC6.A03;
                        long jA00 = QTB.A00(context2, interfaceC56077RvR2, pfR, qz62);
                        if (jA00 <= -1) {
                            jA00 = QTB.A00(context2, interfaceC56077RvR2, PfR.A02, qz62);
                        }
                        int i2 = c52400Pmg2.A00;
                        for (int i3 = 0; i3 < i2; i3 = 1) {
                            C53733QZw c53733QZw2 = c52890PvC6.A06;
                            QJj qJj = new QJj(c53733QZw2, c52890PvC6, c52890PvC6.A02, c52890PvC6.A01);
                            InterfaceC55875RrU interfaceC55875RrU2 = c52890PvC6.A09;
                            InterfaceC55918RsM interfaceC55918RsM2 = c52890PvC6.A0B;
                            long j4 = jA00;
                            QZ6 qz63 = c52890PvC6.A0D;
                            boolean z7 = qz63.A0K;
                            if ((z7 || qz63.A0L) && z7) {
                                j4 = jA00 / c52890PvC6.A00;
                            }
                            double micros = TimeUnit.SECONDS.toMicros(1L);
                            QZ6 qz64 = c52890PvC6.A0D;
                            long jMax = (long) Math.max(micros, qz64.A04);
                            boolean z8 = qz64.A0K;
                            PfR pfR2 = (z8 || qz64.A0L) ? !z8 ? PfR.A02 : pfR : PfR.A04;
                            boolean z9 = qz64.A0M;
                            C53926Qj3 c53926Qj35 = c52890PvC6.A08;
                            QSX qsx2 = qz64.A0E;
                            String str3 = qz64.A0H;
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            C53734QZx c53734QZx2 = qz64.A0A;
                            if (c53734QZx2 != null && (map = c53734QZx2.A0L) != null) {
                                linkedHashMapA10.putAll(map);
                            }
                            Map map2 = qz64.A02;
                            if (map2 != null) {
                                linkedHashMapA10.putAll(map2);
                            }
                            String str4 = qz64.A0I;
                            InterfaceC55723RnO interfaceC55723RnO = qz64.A00;
                            C24750yX.A0J(interfaceC55875RrU2, interfaceC55918RsM2);
                            AbstractC165617oR.A1W(c53926Qj35, 11, qsx2);
                            RBL rbl = new RBL();
                            rbl.A0F = qJj;
                            rbl.A0B = interfaceC55875RrU2;
                            rbl.A0D = interfaceC55918RsM2;
                            rbl.A05 = jA00;
                            rbl.A04 = j4;
                            rbl.A02 = jMax;
                            rbl.A03 = -1L;
                            rbl.A0C = pfR2;
                            rbl.A0N = z9;
                            rbl.A0M = z9;
                            rbl.A0A = c53926Qj35;
                            rbl.A0I = str4;
                            rbl.A09 = interfaceC55723RnO;
                            rbl.A0E = new QGH();
                            rbl.A0G = qsx2;
                            rbl.A0L = C18O.A1T((jA00 > j4 ? 1 : (jA00 == j4 ? 0 : -1)));
                            rbl.A0J = linkedHashMapA10;
                            rbl.A0H = str3;
                            if (c53733QZw2 != null) {
                                if (!linkedHashMapA10.containsKey("copyright")) {
                                    String str5 = c53733QZw2.A0E;
                                    if (str5 == null) {
                                        HashMap map3 = c53733QZw2.A0K;
                                        if (map3 != null) {
                                            Iterator itA11 = AnonymousClass001.A11(map3);
                                            while (itA11.hasNext()) {
                                                Iterator itA112 = AnonymousClass001.A11((HashMap) C18N.A0o(itA11));
                                                while (itA112.hasNext()) {
                                                    Iterator itA103 = AbstractC22353AkE.A10(C18N.A0o(itA112));
                                                    while (itA103.hasNext()) {
                                                        str5 = ((C53733QZw) itA103.next()).A0E;
                                                        if (str5 != null) {
                                                            if (A01(str5) != PfF.A02) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (A01(str5) != PfF.A02) {
                                        linkedHashMapA10.put("copyright", str5);
                                    }
                                }
                                Map map4 = rbl.A0J;
                                if (!map4.containsKey("composer")) {
                                    String str6 = c53733QZw2.A0D;
                                    if (str6 == null) {
                                        HashMap map5 = c53733QZw2.A0K;
                                        if (map5 != null) {
                                            Iterator itA113 = AnonymousClass001.A11(map5);
                                            while (itA113.hasNext()) {
                                                Iterator itA114 = AnonymousClass001.A11((HashMap) C18N.A0o(itA113));
                                                while (itA114.hasNext()) {
                                                    Iterator itA104 = AbstractC22353AkE.A10(C18N.A0o(itA114));
                                                    while (itA104.hasNext()) {
                                                        str6 = ((C53733QZw) itA104.next()).A0D;
                                                        if (str6 != null) {
                                                            if (A01(str6) != PfF.A02) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (A01(str6) != PfF.A02) {
                                        map4.put("composer", str6);
                                    }
                                }
                                Map map6 = rbl.A0J;
                                if (!map6.containsKey("comment")) {
                                    String str7 = c53733QZw2.A0C;
                                    if (str7 == null) {
                                        HashMap map7 = c53733QZw2.A0K;
                                        if (map7 != null) {
                                            Iterator itA115 = AnonymousClass001.A11(map7);
                                            while (itA115.hasNext()) {
                                                Iterator itA116 = AnonymousClass001.A11((HashMap) C18N.A0o(itA115));
                                                while (itA116.hasNext()) {
                                                    Iterator itA105 = AbstractC22353AkE.A10(C18N.A0o(itA116));
                                                    while (itA105.hasNext()) {
                                                        str7 = ((C53733QZw) itA105.next()).A0C;
                                                        if (str7 != null) {
                                                            if (A01(str7) != PfF.A02) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (A01(str7) != PfF.A02) {
                                        map6.put("comment", str7);
                                    }
                                }
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c52890PvC6.A0H.put(Integer.valueOf(i3), rbl);
                            if (!qz64.A0L) {
                                ThreadPoolExecutor threadPoolExecutorA03 = c52890PvC6.A05.A03(C0RG.A0j, i2);
                                MediaFormat mediaFormat = c52890PvC6.A04;
                                InterfaceC56077RvR interfaceC56077RvR3 = c52890PvC6.A07;
                                Context context3 = c52890PvC6.A03;
                                InterfaceC55826RqM interfaceC55826RqM3 = c52890PvC6.A0E;
                                if (interfaceC55826RqM3 == null) {
                                    throw AnonymousClass001.A0P("mVideoTranscoder can only be null if isSkipVideoTrack is true");
                                }
                                AbstractC93754aD.A1M(interfaceC56077RvR3, context3);
                                RC1 rc1 = new RC1();
                                rc1.A04 = c53926Qj35;
                                rc1.A06 = qz64;
                                rc1.A01 = mediaFormat;
                                rc1.A08 = threadPoolExecutorA03;
                                rc1.A03 = interfaceC56077RvR3;
                                rc1.A00 = context3;
                                rc1.A05 = rbl;
                                rc1.A07 = interfaceC55826RqM3;
                                rc1.A02 = c53733QZw2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c52890PvC6.A0G.put(Integer.valueOf(i3), rc1);
                                InterfaceC56014RuK interfaceC56014RuKAKF = rc1.A07.AKF();
                                rc1.A09 = interfaceC56014RuKAKF;
                                QZ6 qz65 = rc1.A06;
                                if (!AbstractC54083QoE.A0C(qz65)) {
                                    QSX qsx3 = qz65.A0E;
                                    int iMax = (int) Math.max(1.0d, qsx3.A08());
                                    int i4 = iMax;
                                    while (true) {
                                        i4--;
                                        if (i4 < 0) {
                                            break;
                                        }
                                        C53849QhG.A01 = (iMax - 1) - i4;
                                        try {
                                            rc1.A04.A0B++;
                                            C53734QZx c53734QZx3 = qz65.A0A;
                                            if (c53734QZx3 == null) {
                                                th = AnonymousClass001.A0P("Required value was null.");
                                            } else {
                                                if (c53734QZx3.A0G != null) {
                                                    interfaceC56014RuKAKF.Cim(rc1.A00, rc1.A02, c53734QZx3, qz65.A0D, qsx3);
                                                    break;
                                                }
                                                C52400Pmg c52400Pmg3 = qz65.A0D;
                                                boolean z10 = c53734QZx3.A0M;
                                                QZ6 qz66 = rc1.A06;
                                                QSX qsx4 = qz66.A0E;
                                                C54044Qmv c54044Qmv2 = qz66.A0C;
                                                C53733QZw c53733QZw3 = rc1.A02;
                                                ArrayList arrayListA01 = QlX.A01(c53733QZw3, c54044Qmv2, qz66.A01, qsx4, z10);
                                                Iterator it2 = arrayListA01.iterator();
                                                int i5 = 0;
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    }
                                                    int i6 = i5 + 1;
                                                    C52872Pus c52872Pus3 = (C52872Pus) it2.next();
                                                    try {
                                                        c53734QZx3.A0G = c52872Pus3;
                                                        c53734QZx3.A09 = c52872Pus3.A04 ? 7 : 3;
                                                        InterfaceC56014RuK interfaceC56014RuK = rc1.A09;
                                                        if (interfaceC56014RuK == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        interfaceC56014RuK.Cim(rc1.A00, c53733QZw3, c53734QZx3, c52400Pmg3, qsx4);
                                                        break;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        C18960nH.A0K("VideoEncodeMuxerWrapper", "error preparing %s", th, c52872Pus3);
                                                        if (i5 == ECF.A06(arrayListA01)) {
                                                            break;
                                                        } else {
                                                            i5 = i6;
                                                        }
                                                    }
                                                }
                                            }
                                            throw th;
                                        } catch (Throwable th3) {
                                            if (i4 <= 0 || !(th3.getCause() instanceof MediaCodec.CodecException)) {
                                                throw th3;
                                            }
                                            MediaCodec.CodecException codecException = (MediaCodec.CodecException) th3.getCause();
                                            if (codecException == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            if (!codecException.isTransient() && !codecException.isRecoverable()) {
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                                C53926Qj3 c53926Qj36 = rc1.A04;
                                c53926Qj36.A0L = interfaceC56014RuKAKF.Am4();
                                C53734QZx c53734QZx4 = qz65.A0A;
                                if (c53734QZx4 != null && (c52872Pus = c53734QZx4.A0G) != null) {
                                    int i7 = c52872Pus.A01;
                                    c53926Qj36.A0N = i7 != 1 ? i7 != 2 ? i7 != 8 ? "" : "high" : "main" : "baseline";
                                }
                            }
                        }
                        AbstractC53794QbQ.A00();
                        c53926Qj3.A0c = true;
                        if (c54044Qmv != null) {
                            Map map8 = new QW7(c54044Qmv).A00;
                            QQH qqh = this.A06;
                            if (qqh != null) {
                                Map mapA12 = C18N.A12(pfR, qqh.A0D);
                                map8.put("max_video_overlap_count", String.valueOf(C54063QnV.A00((mapA12 == null || (collectionValues = mapA12.values()) == null) ? AnonymousClass001.A0t() : AnonymousClass001.A0v(collectionValues))));
                            }
                            C54033Qme c54033Qme = this.A01;
                            if (c54033Qme != null) {
                                Map map9 = c54033Qme.A09;
                                map8.put("max_audio_overlap_count", String.valueOf(map9 != null ? C54063QnV.A00(AbstractC12100Xa.A0g(map9.values())) : 0));
                            }
                            C53926Qj3 c53926Qj37 = this.A02;
                            if (c53926Qj37 != null) {
                                c53926Qj37.A0S.putAll(map8);
                            }
                        }
                        AbstractC53794QbQ.A01("FbVideoResizeOperation.extractDecodeEncodeMux");
                        QZR qzr2 = new QZR();
                        if (!z5) {
                            try {
                                C53926Qj3 c53926Qj38 = this.A02;
                                if (c53926Qj38 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c53926Qj38.A0D = 0L;
                                c53926Qj38.A0C = 0L;
                                AbstractC54086QoK.A09(AnonymousClass001.A1T(this.A0D), "ExecutorService can't be initialized twice");
                                this.A0D = c53917Qif.A01(C0RG.A01);
                                long jNanoTime3 = System.nanoTime();
                                String str8 = null;
                                try {
                                    C52890PvC c52890PvC7 = this.A05;
                                    if (c52890PvC7 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    boolean z11 = this.A0Q;
                                    A05(z11);
                                    if (c54044Qmv == null || (mapA0E = c54044Qmv.A0E(pfR)) == null || mapA0E.isEmpty()) {
                                        int threadPriority = Process.getThreadPriority(Process.myTid());
                                        long j5 = QVD.A00;
                                        if (c53734QZx != null) {
                                            j5 = 1000000 / c53734QZx.A02;
                                        }
                                        C53980QkI c53980QkI = this.A0P;
                                        ExecutorService executorService = this.A0D;
                                        if (executorService != null && (c53926Qj32 = this.A02) != null && (interfaceC55826RqM = this.A08) != null) {
                                            boolean zA1f = qsx.A1f();
                                            File file = qz6.A0G;
                                            if (file != null) {
                                                String strA00 = C7VD.A00(file.getPath(), "video/mp4", qsx.A2I());
                                                if ("image/gif".equals(strA00)) {
                                                    if (c53980QkI.A01 == null) {
                                                        throw AnonymousClass001.A0P("AnimatedImageLoader is null");
                                                    }
                                                    interfaceC56028RuZA02 = C53980QkI.A00(qz6, interfaceC55826RqM, c53980QkI, executorService);
                                                } else if (AbstractC18140lj.A0d(strA00, "image", false)) {
                                                    interfaceC56028RuZA02 = C53980QkI.A01(qz6, interfaceC55826RqM, c53980QkI);
                                                } else {
                                                    if (!AbstractC18140lj.A0d(strA00, "video", false)) {
                                                        throw new C52313PkT(AbstractC10760Rg.A0Z("Cannot create DemuxDecodeWrapper. No compatible mimeType : ", strA00));
                                                    }
                                                    if (c54044Qmv == null) {
                                                        List listA0F3 = c54044Qmv.A0F(pfR, 0);
                                                        if (listA0F3 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        C52891PvD c52891PvD = (C52891PvD) listA0F3.get(0);
                                                        C24750yX.A0F(c52891PvD);
                                                        interfaceC56028RuZA02 = c53980QkI.A03(c53926Qj32, c52891PvD, qz6, interfaceC55826RqM, executorService, j5, false, zA1f);
                                                    } else {
                                                        interfaceC56028RuZA02 = C53980QkI.A02(c53926Qj32, qz6, interfaceC55826RqM, c53980QkI, executorService, j5, false, zA1f);
                                                    }
                                                }
                                                this.A09 = interfaceC56028RuZA02;
                                                if (c54044Qmv != null && (c53778QaxA07 = c54044Qmv.A07(pfR, 0)) != null) {
                                                    str8 = c53778QaxA07.A02;
                                                }
                                                interfaceC56028RuZ = this.A09;
                                                if (interfaceC56028RuZ != null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                interfaceC56028RuZ.AHT(0);
                                                Map mapAyQ = interfaceC56028RuZ.AyQ();
                                                C24750yX.A0G(mapAyQ, 1);
                                                c52890PvC7.A0I.put(0, mapAyQ);
                                                if (j >= 0) {
                                                    interfaceC56028RuZ.CuX(j);
                                                }
                                                AbstractC52795PtV abstractC52795PtV2 = this.A03;
                                                if (abstractC52795PtV2 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                c52890PvC7.A05(abstractC52795PtV2, threadPriority);
                                                interfaceC56028RuZ.start();
                                                if (c54044Qmv != null && str8 != null) {
                                                    Object obj = c52890PvC7.A0G.get(0);
                                                    if (obj == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    ((InterfaceC56009RuD) obj).AQh(str8);
                                                    this.A07 = C54063QnV.A02(c54044Qmv, new RBY(this), new C54566RBb(this), qsx);
                                                }
                                                while (!this.A0X) {
                                                    A05(z11);
                                                    AbstractC53794QbQ.A01("FbVideoResizeOperation.decoderLoop()");
                                                    AbstractC53794QbQ.A01("FbVideoResizeOperation.decodeFrameAndAdvance()");
                                                    long jAMt = interfaceC56028RuZ.AMt();
                                                    boolean zBWP = interfaceC56028RuZ.BWP();
                                                    AbstractC53794QbQ.A00();
                                                    AbstractC53766Qae abstractC53766Qae = this.A07;
                                                    if (abstractC53766Qae != null) {
                                                        abstractC53766Qae.A01(jAMt);
                                                    }
                                                    AbstractC53794QbQ.A01("FbVideoResizeOperation.renderAndDisplayFrame()");
                                                    if (jAMt >= 0) {
                                                        c52890PvC7.A04(jAMt);
                                                    }
                                                    AbstractC53794QbQ.A00();
                                                    AbstractC53794QbQ.A01("FbVideoResizeOperation.probablyEncode()");
                                                    if (zBWP) {
                                                        c52890PvC7.A00();
                                                        c52890PvC7.A01();
                                                    }
                                                    if (c52890PvC7.A06()) {
                                                        break;
                                                    }
                                                    AbstractC53794QbQ.A00();
                                                    AbstractC53794QbQ.A00();
                                                    if (zBWP) {
                                                        break;
                                                    }
                                                }
                                                A05(z11);
                                                c52400Pmg = c52890PvC7.A0C;
                                                if (c52400Pmg == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                int i8 = c52400Pmg.A00;
                                                for (int i9 = 0; i9 < i8; i9 = 1) {
                                                    InterfaceC56009RuD interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(c52890PvC7.A0G, i9);
                                                    if (interfaceC56009RuD != null) {
                                                        interfaceC56009RuD.DLJ();
                                                    }
                                                }
                                                c53926Qj38.A0G = AbstractC50863Ofy.A0J(jNanoTime3);
                                                c53926Qj38.A0b = true;
                                            } else {
                                                if (c54044Qmv == null) {
                                                }
                                                this.A09 = interfaceC56028RuZA02;
                                                if (c54044Qmv != null) {
                                                    str8 = c53778QaxA07.A02;
                                                }
                                                interfaceC56028RuZ = this.A09;
                                                if (interfaceC56028RuZ != null) {
                                                }
                                            }
                                        }
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    new QJ5(pfR, c54044Qmv, qsx);
                                    if (c53734QZx == null || (c53448QHu = c53734QZx.A0F) == null) {
                                        z = false;
                                        listA0F = c54044Qmv.A0F(pfR, 0);
                                        if (listA0F == null) {
                                            boolean z12 = listA0F.isEmpty() ? false : true;
                                            AbstractC54086QoK.A09(z12, "MediaTrackSegment is empty for first track");
                                            HashMap mapA0E3 = c54044Qmv.A0E(pfR);
                                            if (mapA0E3 == null || mapA0E3.size() <= 1) {
                                                if (qz6.A0U && (mapA0E2 = c54044Qmv.A0E(pfR)) != null) {
                                                    Iterator itA117 = AnonymousClass001.A11(mapA0E2);
                                                    while (itA117.hasNext()) {
                                                        List list2 = ((C53778Qax) itA117.next()).A04;
                                                        new ArrayList(list2);
                                                        if (AnonymousClass001.A0v(list2).size() > 1) {
                                                            break;
                                                        }
                                                    }
                                                    if (!z) {
                                                    }
                                                } else if (!z) {
                                                    if (listA0F == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    if (((C52891PvD) listA0F.get(0)).A04(A0Y) || qz6.A0R) {
                                                    }
                                                    A05(z11);
                                                    c52400Pmg = c52890PvC7.A0C;
                                                    if (c52400Pmg == null) {
                                                    }
                                                }
                                            }
                                            int threadPriority2 = Process.getThreadPriority(Process.myTid());
                                            C52890PvC c52890PvC8 = this.A05;
                                            if (c52890PvC8 != null && (abstractC52795PtV = this.A03) != null) {
                                                c52890PvC8.A05(abstractC52795PtV, threadPriority2);
                                                C53980QkI c53980QkI2 = this.A0P;
                                                C53926Qj3 c53926Qj39 = this.A02;
                                                if (c53926Qj39 != null && (c52890PvC2 = this.A05) != null) {
                                                    InterfaceC55826RqM interfaceC55826RqM4 = this.A08;
                                                    if (interfaceC55826RqM4 == null) {
                                                        throw AnonymousClass001.A0P("mVideoTranscoder is null only when both isSkipVideoTrack and enableAVSynchronizedTranscoding are true");
                                                    }
                                                    C24750yX.A0G(c53980QkI2, 1);
                                                    QQH qqh2 = new QQH();
                                                    Map mapA1D2 = AbstractC44812L6r.A1D();
                                                    C24750yX.A0C(mapA1D2);
                                                    qqh2.A0E = mapA1D2;
                                                    qqh2.A05 = c52890PvC2;
                                                    qqh2.A0A = qz6;
                                                    qqh2.A0C = c53980QkI2;
                                                    qqh2.A02 = interfaceC56077RvR;
                                                    qqh2.A03 = c53926Qj39;
                                                    qqh2.A0B = interfaceC55826RqM4;
                                                    qqh2.A04 = c54044Qmv;
                                                    qqh2.A0G = qsx.A1j();
                                                    qqh2.A0D = AnonymousClass001.A0w();
                                                    qqh2.A00 = QVD.A00;
                                                    if (qz6.A0R && c53734QZx != null) {
                                                        qqh2.A00 = (long) (Math.pow(10.0d, 6.0d) / c53734QZx.A02);
                                                    }
                                                    HashMap mapA0E4 = c54044Qmv.A0E(pfR);
                                                    qqh2.A0F = c53917Qif.A03(C0RG.A0Y, mapA0E4 != null ? mapA0E4.size() : 0);
                                                    qqh2.A09 = new QJ5(pfR, c54044Qmv, qsx);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A06 = qqh2;
                                                    qqh2.A01();
                                                    A05(z11);
                                                    c52400Pmg = c52890PvC7.A0C;
                                                    if (c52400Pmg == null) {
                                                    }
                                                }
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                    } else {
                                        z = true;
                                        if (!c53448QHu.A01) {
                                        }
                                        listA0F = c54044Qmv.A0F(pfR, 0);
                                        if (listA0F == null) {
                                        }
                                    }
                                } finally {
                                }
                            } catch (Throwable th4) {
                                try {
                                    QZR.A00(qzr2, th4);
                                    z2 = true;
                                } catch (Throwable th5) {
                                    th = th5;
                                    z2 = false;
                                }
                                try {
                                    C53926Qj3 c53926Qj310 = this.A02;
                                    if (c53926Qj310 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c53926Qj310.A0O = th4.getMessage();
                                    Throwable cause = th4.getCause();
                                    if (cause != null) {
                                        C53926Qj3 c53926Qj311 = this.A02;
                                        if (c53926Qj311 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c53926Qj311.A0Q = cause.getMessage();
                                    }
                                    C53926Qj3 c53926Qj312 = this.A02;
                                    if (c53926Qj312 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c53926Qj312.A0P = Log.getStackTraceString(th4);
                                    c52890PvC3 = this.A05;
                                    if (c52890PvC3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    if (this.A0X || z2) {
                                        C52890PvC c52890PvC9 = this.A05;
                                        if (c52890PvC9 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c52890PvC9.A02();
                                    } else {
                                        C52890PvC c52890PvC10 = this.A05;
                                        if (c52890PvC10 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c52890PvC10.A03();
                                    }
                                    QVC.A01.clear();
                                    throw th;
                                }
                            }
                        }
                        if (futureSubmit != null) {
                            futureSubmit.get();
                        }
                        if (this.A00 != null) {
                            C53926Qj3 c53926Qj313 = this.A02;
                            if (c53926Qj313 != null && (c52890PvC4 = this.A05) != null && (interfaceC56022RuS = this.A04) != null) {
                                c53926Qj313.A09 = 0L;
                                c53926Qj313.A0X = true;
                                interfaceC56022RuS.Cuk(PfR.A02, -1);
                                int i10 = c52400Pmg2.A00;
                                for (int i11 = 0; i11 < i10; i11 = 1) {
                                    A05(this.A0Q);
                                    Object objA0h = AbstractC93744aC.A0h(c52890PvC4.A0H, 0);
                                    if (objA0h == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    RBL rbl2 = (RBL) objA0h;
                                    if (!rbl2.A0K) {
                                        MediaFormat mediaFormatA002 = this.A00;
                                        if (z6) {
                                            mediaFormatA002 = A00(mediaFormatA002);
                                        }
                                        if (mediaFormatA002 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        rbl2.A07 = mediaFormatA002;
                                        c53926Qj313.A0T = true;
                                        rbl2.start();
                                        C53926Qj3 c53926Qj314 = this.A02;
                                        if (c53926Qj314 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c53926Qj314.A0M = rbl2.B1T();
                                    }
                                }
                                RB5 rb5 = new RB5();
                                if (interfaceC55918RsM.D7I()) {
                                    MediaFormat mediaFormatBBa = interfaceC56022RuS.BBa();
                                    if (mediaFormatBBa == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    AbstractC53227Q8a.A00(mediaFormatBBa, rb5);
                                    if (0 < i10) {
                                        A05(this.A0Q);
                                        Object objA0h2 = AbstractC93744aC.A0h(c52890PvC4.A0H, 0);
                                        if (objA0h2 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        try {
                                            ((RBL) objA0h2).DMC(rb5);
                                        } catch (Exception unused) {
                                            C53926Qj3 c53926Qj315 = this.A02;
                                            if (c53926Qj315 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c53926Qj315.A09++;
                                        }
                                    }
                                }
                                boolean z13 = true;
                                while (true) {
                                    A05(this.A0Q);
                                    ByteBuffer byteBuffer = rb5.A01;
                                    if (byteBuffer == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    int iCl2 = interfaceC56022RuS.Cl2(byteBuffer);
                                    long jBBb = interfaceC56022RuS.BBb();
                                    if (iCl2 <= 0) {
                                        break;
                                    }
                                    rb5.Cwk(iCl2, jBBb, interfaceC56022RuS.BBZ());
                                    if (z13) {
                                        c53926Qj313.A04 = jBBb;
                                        c53926Qj313.A0V = true;
                                        z13 = false;
                                    }
                                    c53926Qj313.A07 = jBBb;
                                    if (0 < i10) {
                                        qsx.A2H();
                                        Object objA0h3 = AbstractC93744aC.A0h(c52890PvC4.A0H, 0);
                                        if (objA0h3 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        try {
                                            ((RBL) objA0h3).DMC(rb5);
                                        } catch (Exception unused2) {
                                            C53926Qj3 c53926Qj316 = this.A02;
                                            if (c53926Qj316 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c53926Qj316.A09++;
                                        }
                                    }
                                    c53926Qj313.A0A++;
                                    interfaceC56022RuS.A80();
                                }
                            }
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        boolean z14 = this.A0X;
                        c52890PvC3 = this.A05;
                        if (z14) {
                            if (c52890PvC3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c52890PvC3.A02();
                            QVC.A01.clear();
                            qzr2.A02();
                            AbstractC53794QbQ.A00();
                            c53926Qj3.A0F = AbstractC50863Ofy.A0J(jNanoTime);
                            if (!this.A0X) {
                                C52890PvC c52890PvC11 = this.A05;
                                if (c52890PvC11 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (!c52890PvC11.A0J) {
                                    throw new C52313PkT("Last segment is not produced");
                                }
                            }
                            A05(z4);
                            if (interfaceC55970RtT != null) {
                                if (this.A0X) {
                                    C53926Qj3 c53926Qj317 = this.A02;
                                    if (c53926Qj317 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    interfaceC55970RtT.BtL(c53926Qj317);
                                } else {
                                    AbstractC52795PtV abstractC52795PtV3 = this.A03;
                                    if (abstractC52795PtV3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    abstractC52795PtV3.A00(PfR.A04, null, 1.0d);
                                    C52890PvC c52890PvC12 = this.A05;
                                    if (c52890PvC12 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    interfaceC55970RtT.Bwa(c52890PvC12.A0F);
                                }
                            }
                            this.A02 = c53926Qj3;
                            AbstractC53794QbQ.A00();
                        } else {
                            if (c52890PvC3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c52890PvC3.A03();
                            QVC.A01.clear();
                            qzr2.A02();
                            AbstractC53794QbQ.A00();
                            c53926Qj3.A0F = AbstractC50863Ofy.A0J(jNanoTime);
                            if (!this.A0X) {
                            }
                            A05(z4);
                            if (interfaceC55970RtT != null) {
                            }
                            this.A02 = c53926Qj3;
                            AbstractC53794QbQ.A00();
                        }
                    } catch (Throwable th7) {
                        throw new P68("Failed to init codecs to resize video", th7);
                    }
                } else {
                    if (c53733QZw.A0M && !qz6.A0K && z3) {
                        c0bn.element = true;
                    }
                    if (c53733QZw.A0I == "VIDEO" && !qz6.A0L) {
                        c0bn2.element = true;
                    }
                    this.A03 = new P6A(interfaceC55970RtT, c0bn, c0bn2);
                    c53926Qj3 = this.A02;
                    if (c53926Qj3 != null) {
                    }
                }
            }
        } catch (Throwable th8) {
            try {
                if (th8 instanceof CancellationException) {
                    if (this.A0Q && (c52890PvC = this.A05) != null) {
                        c52890PvC.A02();
                    }
                    InterfaceC55970RtT interfaceC55970RtT2 = qz6.A0B;
                    if (interfaceC55970RtT2 != null) {
                        C53926Qj3 c53926Qj318 = this.A02;
                        if (c53926Qj318 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        interfaceC55970RtT2.BtL(c53926Qj318);
                    }
                    A03(qzr, this);
                    this.A0D = null;
                    ExecutorService executorService2 = this.A0C;
                    if (executorService2 != null) {
                        executorService2.shutdown();
                    }
                    this.A0C = null;
                    return;
                }
                if (!(th8 instanceof C52313PkT) || (c52313PkT = th8) == null) {
                    c52313PkT = new C52313PkT(AbstractC93764aE.A0b("Failed to resize video (", th8.getMessage()), th8);
                }
                C53926Qj3 c53926Qj319 = this.A02;
                if (c53926Qj319 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C18960nH.A0H("FBVideoResizeOperation", "Exception", c52313PkT);
                c52313PkT.getMessage();
                InterfaceC55970RtT interfaceC55970RtT3 = qz6.A0B;
                if (interfaceC55970RtT3 != null) {
                    interfaceC55970RtT3.C3p(c53926Qj319, c52313PkT);
                }
                QZR.A00(qzr, c52313PkT);
            } catch (Throwable th9) {
                A03(qzr, this);
                this.A0D = null;
                ExecutorService executorService3 = this.A0C;
                if (executorService3 != null) {
                    executorService3.shutdown();
                }
                this.A0C = null;
                throw th9;
            }
        }
        A03(qzr, this);
        this.A0D = null;
        ExecutorService executorService4 = this.A0C;
        if (executorService4 != null) {
            executorService4.shutdown();
        }
        this.A0C = null;
        Throwable th10 = qzr.A01;
        if (th10 != null) {
            if (!(th10 instanceof C52313PkT)) {
                throw new C52313PkT(th10);
            }
        }
    }
}
