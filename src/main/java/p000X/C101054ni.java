package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.database.threads.MessageCursorUtil;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.4ni */
/* loaded from: classes4.dex */
public final class C101054ni {
    public final FbUserSession A00;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A08;
    public final C0M4 A09;
    public final MessageCursorUtil A0C = (MessageCursorUtil) C272118f.A01(49186);
    public final C477028b A0D = (C477028b) C272118f.A01(68483);
    public final C186188pa A02 = (C186188pa) AbstractC272018e.A05(141);
    public final C186188pa A01 = (C186188pa) AbstractC272018e.A05(142);
    public final C0M4 A07 = new C271818c(32914);
    public final C0M4 A0B = new C271818c(49388);
    public final C0M4 A0A = new C271818c(100627);
    public final C0M4 A06 = new C271818c(66919);

    public C101054ni(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A08 = new C29931Lm(fbUserSession, 32933);
        this.A09 = new C29931Lm(fbUserSession, 115501);
        this.A04 = new C29931Lm(fbUserSession, 49392);
        this.A03 = new C29931Lm(fbUserSession, 67123);
        this.A05 = new C29931Lm(fbUserSession, 100363);
    }

    public static C101154nt A00(ThreadKey threadKey) {
        C101154nt c101154nt = new C101154nt();
        if (threadKey != null) {
            c101154nt.A03(new C38171l0("thread_key", threadKey.A0z()));
        }
        return c101154nt;
    }

    /* JADX WARN: Removed duplicated region for block: B:451:0x0248 A[Catch: all -> 0x0748, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x024d A[Catch: all -> 0x0748, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0354 A[Catch: all -> 0x0748, TRY_ENTER, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x05a3 A[Catch: all -> 0x0748, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0601 A[Catch: all -> 0x0748, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0671 A[Catch: all -> 0x0748, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:628:0x06bd A[Catch: all -> 0x0748, TryCatch #9 {all -> 0x0748, blocks: (B:364:0x0085, B:365:0x008a, B:367:0x0092, B:369:0x009e, B:370:0x00a4, B:372:0x00ac, B:373:0x00b6, B:375:0x00be, B:376:0x00c4, B:378:0x00cc, B:379:0x00e5, B:381:0x00ed, B:382:0x0106, B:384:0x010e, B:385:0x0114, B:387:0x011c, B:390:0x0129, B:388:0x0125, B:394:0x0135, B:395:0x0137, B:397:0x013f, B:398:0x0149, B:400:0x0151, B:401:0x015b, B:403:0x0163, B:404:0x0169, B:406:0x0171, B:409:0x017e, B:407:0x017a, B:413:0x018c, B:414:0x018e, B:416:0x0196, B:417:0x019c, B:419:0x01a4, B:420:0x01b6, B:422:0x01be, B:424:0x01c8, B:425:0x01d6, B:427:0x01de, B:429:0x01fa, B:431:0x0206, B:433:0x020b, B:434:0x020f, B:436:0x0213, B:438:0x0217, B:439:0x021b, B:445:0x022e, B:447:0x0234, B:449:0x023b, B:450:0x0241, B:453:0x024d, B:455:0x0256, B:457:0x0260, B:459:0x026b, B:629:0x06c3, B:633:0x06d2, B:634:0x06d6, B:632:0x06cf, B:630:0x06c7, B:631:0x06cb, B:451:0x0248, B:460:0x0276, B:461:0x0279, B:463:0x0287, B:465:0x029e, B:481:0x02e0, B:502:0x0354, B:504:0x035b, B:506:0x0361, B:507:0x0370, B:513:0x03a1, B:514:0x03a3, B:512:0x039e, B:470:0x02ad, B:473:0x02b7, B:477:0x02c9, B:480:0x02d1, B:479:0x02cf, B:478:0x02cc, B:483:0x02e6, B:484:0x02e8, B:486:0x02f0, B:487:0x030d, B:489:0x0315, B:491:0x031f, B:493:0x0328, B:494:0x032c, B:500:0x0342, B:495:0x032e, B:497:0x0336, B:517:0x03f8, B:518:0x03fc, B:520:0x040a, B:521:0x0411, B:522:0x0413, B:524:0x041b, B:525:0x0425, B:527:0x042d, B:529:0x0439, B:530:0x043f, B:532:0x0447, B:534:0x0453, B:539:0x0462, B:541:0x0470, B:543:0x047e, B:545:0x0484, B:549:0x0498, B:553:0x04a8, B:557:0x04bb, B:561:0x04cb, B:565:0x04db, B:569:0x04eb, B:572:0x04fd, B:574:0x050c, B:575:0x051f, B:576:0x052a, B:586:0x0554, B:588:0x0566, B:590:0x0576, B:591:0x057c, B:593:0x0582, B:597:0x0597, B:599:0x05a3, B:600:0x05a9, B:602:0x05b9, B:604:0x05ed, B:608:0x0601, B:606:0x05fd, B:612:0x060e, B:614:0x0618, B:617:0x0622, B:611:0x060c, B:596:0x058b, B:584:0x053f, B:568:0x04e7, B:564:0x04d7, B:560:0x04c7, B:556:0x04b7, B:552:0x04a4, B:548:0x0494, B:618:0x065c, B:620:0x0671, B:622:0x0679, B:624:0x068c, B:625:0x06a9, B:627:0x06ad, B:628:0x06bd, B:537:0x045a, B:636:0x06d9, B:638:0x06df, B:639:0x06f1, B:641:0x06f5, B:643:0x0700, B:645:0x0706), top: B:682:0x0085, outer: #10, inners: #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0566 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:686:0x06ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:688:0x06cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:693:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:701:0x060c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C101674oj A01(C44n c44n, C101054ni c101054ni, String str, int i, boolean z) {
        C101674oj c101674oj;
        int i2;
        boolean zA1R;
        Message messageA0g;
        GenericAdminMessageInfo.AdProperties adProperties;
        String strA0L;
        int iA09;
        boolean zA0f;
        String string;
        int length;
        int i3;
        FLW flw;
        ImmutableList immutableListM410of;
        int iA02;
        int iIntValue;
        Integer num;
        String str2;
        String str3;
        Integer num2;
        Integer num3;
        C02M.A05("DbFetchThreadHandler.doMessagesQuery", 1396224862);
        try {
            if (i != 0) {
                String string2 = i != -1 ? Integer.toString(i) : null;
                C0M4 c0m4 = c101054ni.A08;
                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) c0m4.get()).A00.AVx();
                AbstractC058503g.A01(sQLiteDatabaseAVx, -1572206472);
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    MessageCursorUtil messageCursorUtil = c101054ni.A0C;
                    SQLiteDatabase sQLiteDatabaseAVx2 = ((C44A) c0m4.get()).A00.AVx();
                    String[] strArr = MessageCursorUtil.A0H;
                    String strA01 = c44n.A01();
                    String[] strArrA02 = c44n.A02();
                    C101654oh c101654oh = C101624oe.A01;
                    SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
                    sQLiteQueryBuilder.setTables(C101624oe.A00(strA01, str, strArr));
                    Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabaseAVx2, strArr, strA01, strArrA02, null, null, str, string2);
                    if (cursorQuery == null) {
                        C06D.A02(cursorQuery);
                        throw C0RU.createAndThrow();
                    }
                    C101664oi c101664oi = new C101664oi(cursorQuery, messageCursorUtil, messageCursorUtil.A0F);
                    try {
                        HashSet hashSet = new HashSet();
                        loop0: while (true) {
                            Cursor cursor = c101664oi.A0t;
                            if (cursor.moveToNext()) {
                                C5QF c5qfA00 = C101664oi.A00(c101664oi);
                                int i4 = c101664oi.A0q;
                                if (!cursor.isNull(i4)) {
                                    c5qfA00.A21 = cursor.getString(i4);
                                }
                                int i5 = c101664oi.A0Q;
                                if (!cursor.isNull(i5)) {
                                    c5qfA00.A1V = Long.valueOf(cursor.getLong(i5));
                                }
                                int i6 = c101664oi.A0I;
                                if (!cursor.isNull(i6)) {
                                    c5qfA00.A1Z = cursor.getString(i6);
                                }
                                int i7 = c101664oi.A0U;
                                if (!cursor.isNull(i7)) {
                                    C7Y5 c7y5 = (C7Y5) c101664oi.A1V.A01.get();
                                    c5qfA00.A0G(MessageMetadataAtTextRange.A00(c7y5.A00, c7y5.A01, cursor.getString(i7)));
                                }
                                int i8 = c101664oi.A0f;
                                if (!cursor.isNull(i8)) {
                                    C7Y6 c7y6 = (C7Y6) c101664oi.A1V.A02.get();
                                    c5qfA00.A0L(AbstractC126755xw.A02(c7y6.A00, c7y6.A01, cursor.getString(i8)));
                                }
                                int i9 = c101664oi.A0Y;
                                if (!cursor.isNull(i9)) {
                                    c5qfA00.A1k = cursor.getString(i9);
                                }
                                int i10 = c101664oi.A0X;
                                if (!cursor.isNull(i10)) {
                                    String string3 = cursor.getString(i10);
                                    Integer[] numArr = AbstractC33512Fqr.A00;
                                    int length2 = numArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= length2) {
                                            num3 = null;
                                            break;
                                        }
                                        num3 = numArr[i11];
                                        if ("MESSAGE_REACTION".equalsIgnoreCase(string3)) {
                                            break;
                                        }
                                        i11++;
                                    }
                                    c5qfA00.A1M = num3;
                                }
                                int i12 = c101664oi.A0Z;
                                if (!cursor.isNull(i12)) {
                                    c5qfA00.A1N = GPJ.A00(cursor.getString(i12));
                                }
                                int i13 = c101664oi.A0a;
                                if (!cursor.isNull(i13)) {
                                    c5qfA00.A1O = GPJ.A00(cursor.getString(i13));
                                }
                                int i14 = c101664oi.A0b;
                                if (!cursor.isNull(i14)) {
                                    c5qfA00.A1l = cursor.getString(i14);
                                }
                                int i15 = c101664oi.A0c;
                                if (!cursor.isNull(i15)) {
                                    String string4 = cursor.getString(i15);
                                    Integer[] numArr2 = GGj.A00;
                                    int length3 = numArr2.length;
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 >= length3) {
                                            num2 = null;
                                            break;
                                        }
                                        num2 = numArr2[i16];
                                        if (GGj.A00(num2).equalsIgnoreCase(string4)) {
                                            break;
                                        }
                                        i16++;
                                    }
                                    c5qfA00.A1P = num2;
                                }
                                int i17 = c101664oi.A0d;
                                if (!cursor.isNull(i17)) {
                                    c5qfA00.A1n = cursor.getString(i17);
                                }
                                int i18 = c101664oi.A0V;
                                if (!cursor.isNull(i18)) {
                                    try {
                                        c5qfA00.A0W = (MontageAttributionData) c101664oi.A1V.A00.A0S(cursor.getString(i18), MontageAttributionData.class);
                                    } catch (IOException unused) {
                                    }
                                }
                                int i19 = c101664oi.A0W;
                                if (!cursor.isNull(i19)) {
                                    String string5 = cursor.getString(i19);
                                    if (!string5.isEmpty()) {
                                        try {
                                            c5qfA00.A0X = (MontageMetadata) c101664oi.A1V.A00.A0S(string5, MontageMetadata.class);
                                        } catch (IOException unused2) {
                                        }
                                    }
                                }
                                int i20 = c101664oi.A0h;
                                if (!cursor.isNull(i20)) {
                                    c101664oi.A1V.A03.get();
                                    String string6 = cursor.getString(i20);
                                    HashMultimap hashMultimap = new HashMultimap();
                                    for (String str4 : string6.split(";")) {
                                        String[] strArrSplit = str4.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                        long j = (strArrSplit.length < 3 || (str3 = strArrSplit[2]) == null) ? 0L : Long.parseLong(str3);
                                        Integer numValueOf = Integer.valueOf((strArrSplit.length < 4 || (str2 = strArrSplit[3]) == null) ? 0 : Integer.parseInt(str2));
                                        String str5 = strArrSplit[1];
                                        if (numValueOf != null) {
                                            iIntValue = numValueOf.intValue();
                                            if (iIntValue < 0) {
                                                num = C0RG.A00;
                                            }
                                            String strA00 = ECE.A00(659);
                                            if (num != null) {
                                                C2N6.A07(num, strA00);
                                                break loop0;
                                            }
                                            Long lValueOf = Long.valueOf(j);
                                            if (lValueOf == null) {
                                                C2N6.A07(lValueOf, "reactionTimestamp");
                                                break loop0;
                                            }
                                            String str6 = strArrSplit[1];
                                            String strA002 = AbstractC165597oP.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                                            if (str6 == null) {
                                                C2N6.A07(str6, strA002);
                                                break loop0;
                                            }
                                            UserKey userKeyA02 = UserKey.A02(strArrSplit[0]);
                                            if (userKeyA02 == null) {
                                                C2N6.A07(userKeyA02, "userKey");
                                                break loop0;
                                            }
                                            hashMultimap.Cjv(str5, new ReactionMetaData(userKeyA02, num, lValueOf, str6));
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (iIntValue < C0RG.A00(4).length) {
                                            num = C0RG.A00(4)[iIntValue];
                                        }
                                        String strA003 = ECE.A00(659);
                                        if (num != null) {
                                        }
                                    }
                                    c5qfA00.A0C(hashMultimap);
                                }
                                String string7 = cursor.getString(c101664oi.A0T);
                                if (!Objects.equal(string7, "NONE")) {
                                    String string8 = cursor.getString(c101664oi.A0S);
                                    C100844nN c100844nN = c101664oi.A1V.A09;
                                    String string9 = cursor.getString(c101664oi.A0R);
                                    MessageRepliedTo messageRepliedTo = null;
                                    if (!AbstractC29281Ij.A0A(string7)) {
                                        int iHashCode = string7.hashCode();
                                        if (iHashCode != -2026521607) {
                                            if (iHashCode != 2402104 || !string7.equals("NONE")) {
                                                messageRepliedTo = null;
                                                if (!AbstractC29281Ij.A09(string9)) {
                                                    if (AbstractC29281Ij.A09(string8)) {
                                                        C18N.A0I(c100844nN.A01).DBI("DbMessageRepliedToSerialization", "Malformed reply data");
                                                    } else {
                                                        AbstractC38141kx abstractC38141kxA01 = c100844nN.A00.A01(string9);
                                                        EnumC113175So enumC113175So = EnumC113175So.A03;
                                                        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "sender_user_id", null);
                                                        C2A9 c2a9A00 = C2A9.A00(C0FA.A02(abstractC38141kxA01.A0G(TraceFieldType.MsgType), 0));
                                                        int iA022 = AbstractC93744aC.A02(abstractC38141kxA01, "reply_type", 0);
                                                        messageRepliedTo = new MessageRepliedTo(c100844nN.A04.A00(AbstractC93744aC.A0q(abstractC38141kxA01, "xma", null)), c2a9A00, null, (iA022 == 0 || iA022 != 1) ? EnumC182988jL.A03 : EnumC182988jL.A02, enumC113175So, c100844nN.A02.A03(AbstractC93744aC.A0q(abstractC38141kxA01, "attachments", null), string8), c100844nN.A03.A00(AbstractC93744aC.A0q(abstractC38141kxA01, "shares", null)), string8, AbstractC93744aC.A0q(abstractC38141kxA01, "poll_id", null), strA0q, "VALID", AbstractC93744aC.A0q(abstractC38141kxA01, "sticker_id", null), AbstractC93744aC.A0q(abstractC38141kxA01, "text", null), AbstractC93754aD.A08(abstractC38141kxA01, "unsent_timestamp_ms_key"), false);
                                                    }
                                                }
                                            }
                                        } else if (string7.equals("DELETED")) {
                                            EnumC182988jL enumC182988jL = (string9 == null || (iA02 = AbstractC93754aD.A02(c100844nN.A00.A01(string9), "reply_type")) == 0 || iA02 != 1) ? EnumC182988jL.A03 : EnumC182988jL.A02;
                                            C8WK c8wk = new C8WK();
                                            c8wk.A0C = "DELETED";
                                            c8wk.A05 = enumC182988jL;
                                            messageRepliedTo = new MessageRepliedTo(c8wk);
                                        }
                                    }
                                    c5qfA00.A0G = messageRepliedTo;
                                }
                                int i21 = c101664oi.A0g;
                                if (!cursor.isNull(i21)) {
                                    EnumC113145Sj enumC113145SjA00 = EnumC113145Sj.A00.A00(cursor.getInt(i21));
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    c5qfA00.A08(new MessagePowerup(enumC113145SjA00, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x)));
                                }
                                int i22 = c101664oi.A0P;
                                if (!cursor.isNull(i22)) {
                                    String string10 = cursor.getString(i22);
                                    if (!AbstractC29281Ij.A0A(string10)) {
                                        if ("[]".equals(string10)) {
                                            immutableListM410of = ImmutableList.m410of();
                                        } else {
                                            try {
                                                immutableListM410of = (ImmutableList) c101664oi.A1V.A00.A0N(new FGY(c101664oi), string10);
                                            } catch (Exception unused3) {
                                                immutableListM410of = null;
                                            }
                                        }
                                        c5qfA00.A13 = immutableListM410of;
                                    }
                                }
                                int i23 = c101664oi.A0e;
                                if (!cursor.isNull(i23)) {
                                    String string11 = cursor.getString(i23);
                                    if (!AbstractC29281Ij.A0A(string11)) {
                                        PinnedMessageMetadata pinnedMessageMetadata = null;
                                        if (string11 != null) {
                                            try {
                                                pinnedMessageMetadata = (PinnedMessageMetadata) C37991kY.A00().A0N(new AbstractC64452vz<PinnedMessageMetadata>() { // from class: X.7MG
                                                }, string11);
                                            } catch (Exception e) {
                                                C18960nH.A0Q("PinnedMessageMetadataSpec.Helper", e, "Unable to deserialize Pinned Message metadata");
                                            }
                                        }
                                        c5qfA00.A0Z = pinnedMessageMetadata;
                                    }
                                }
                                int i24 = c101664oi.A0J;
                                if (!cursor.isNull(i24)) {
                                    c5qfA00.A1J = Integer.valueOf(cursor.getInt(i24));
                                }
                                int i25 = c101664oi.A0M;
                                if (!cursor.isNull(i25)) {
                                    c5qfA00.A1F = Boolean.valueOf(AnonymousClass001.A1P(cursor.getInt(i25), FP5.TAKEN_DOWN.value));
                                }
                                int i26 = c101664oi.A0L;
                                if (cursor.isNull(i26)) {
                                    Message messageA0g2 = AbstractC93734aB.A0g(c5qfA00);
                                    if (!c101664oi.A0u.A02(messageA0g2)) {
                                        zA1R = false;
                                        if (messageA0g2.A07 != null) {
                                            zA1R = true;
                                        }
                                    }
                                } else {
                                    zA1R = AbstractC93754aD.A1R(cursor.getInt(i26));
                                }
                                c5qfA00.A2D = zA1R;
                                if (AbstractC93734aB.A0g(c5qfA00).A04() == C2A9.A04) {
                                    String string12 = cursor.getString(c101664oi.A02);
                                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleDataANt = null;
                                    if (AbstractC29281Ij.A0A(string12) || Platform.stringIsNullOrEmpty(string12)) {
                                        adProperties = null;
                                    } else {
                                        try {
                                            JSONObject jSONObjectA18 = C18N.A18(string12);
                                            String string13 = jSONObjectA18.isNull("preference_link") ? null : jSONObjectA18.getString("preference_link");
                                            String string14 = jSONObjectA18.isNull("ad_hide_uri") ? null : jSONObjectA18.getString("ad_hide_uri");
                                            String strA004 = ECE.A00(419);
                                            adProperties = new GenericAdminMessageInfo.AdProperties(string13, string14, jSONObjectA18.isNull(strA004) ? null : jSONObjectA18.getString(strA004), jSONObjectA18.isNull("ad_help_uri") ? null : jSONObjectA18.getString("ad_help_uri"), jSONObjectA18.isNull("ad_client_token") ? null : jSONObjectA18.getString("ad_client_token"), jSONObjectA18.isNull("ad_id") ? null : jSONObjectA18.getString("ad_id"), jSONObjectA18.getBoolean("is_offsite_ad"));
                                        } catch (JSONException unused4) {
                                            adProperties = null;
                                        }
                                    }
                                    String string15 = cursor.getString(c101664oi.A04);
                                    if (AbstractC29281Ij.A0A(string15)) {
                                        strA0L = null;
                                        zA0f = false;
                                        iA09 = 0;
                                    } else {
                                        try {
                                            AbstractC38141kx abstractC38141kxA0F = c101664oi.A1V.A00.A0F(string15);
                                            strA0L = abstractC38141kxA0F.A0G("game_type").A0L();
                                            try {
                                                iA09 = abstractC38141kxA0F.A0G("score").A09(0);
                                                try {
                                                    zA0f = abstractC38141kxA0F.A0G("is_new_high_score").A0f(false);
                                                } catch (IOException e2) {
                                                    e = e2;
                                                    AbstractC19000nL.A04("com.facebook.messaging.database.threads.MessageCursorUtil", "Failed to parse game score data", e);
                                                    zA0f = false;
                                                    int i27 = cursor.getInt(c101664oi.A0F);
                                                    string = cursor.getString(c101664oi.A01);
                                                    if (!AbstractC29281Ij.A0A(string)) {
                                                    }
                                                    ImmutableBiMap immutableBiMap = GenericAdminMessageInfo.A0Q;
                                                    Integer numValueOf2 = Integer.valueOf(i27);
                                                    if (immutableBiMap.containsKey(numValueOf2)) {
                                                    }
                                                    int i28 = cursor.getInt(c101664oi.A0C);
                                                    boolean zA1N = AnonymousClass001.A1N(cursor.getInt(c101664oi.A0A));
                                                    String string16 = cursor.getString(c101664oi.A05);
                                                    String string17 = cursor.getString(c101664oi.A0D);
                                                    String string18 = cursor.getString(c101664oi.A06);
                                                    String string19 = cursor.getString(c101664oi.A0B);
                                                    int i29 = cursor.getInt(c101664oi.A0E);
                                                    String string20 = cursor.getString(c101664oi.A07);
                                                    String string21 = cursor.getString(c101664oi.A09);
                                                    boolean zA1N2 = AnonymousClass001.A1N(cursor.getInt(c101664oi.A08));
                                                    String string22 = cursor.getString(c101664oi.A0N);
                                                    FLW[] flwArrValues = FLW.values();
                                                    length = flwArrValues.length;
                                                    i3 = 0;
                                                    while (true) {
                                                        if (i3 >= length) {
                                                        }
                                                        i3++;
                                                    }
                                                    if (cursor.getInt(c101664oi.A0s) != 0) {
                                                    }
                                                    c5qfA00.A0D = AbstractC33152Fkp.A00(genericAdminMessageExtensibleDataANt, adProperties, flw, AbstractC33085Fjh.A00(cursor.getInt(c101664oi.A0H)), AbstractC33087Fjj.A00(cursor.getInt(c101664oi.A0G)), FiK.A00(cursor.getInt(c101664oi.A0r)), str, cursor.getString(c101664oi.A03), cursor.getString(c101664oi.A0K), strA0L, string16, string18, string20, string21, string19, string17, cursor.getString(c101664oi.A0p), iA09, i29, i28, zA0f, AnonymousClass001.A1N(cursor.getInt(c101664oi.A0O)), zA1N2, cursor.getInt(c101664oi.A0s) != 0, zA1N);
                                                    messageA0g = AbstractC93734aB.A0g(c5qfA00);
                                                    ImmutableMap immutableMap = messageA0g.A1B;
                                                    if (C18N.A1X(C1CO.A08(), 36318483973158803L)) {
                                                    }
                                                    if (c101664oi.A00) {
                                                    }
                                                }
                                            } catch (IOException e3) {
                                                e = e3;
                                                iA09 = 0;
                                                AbstractC19000nL.A04("com.facebook.messaging.database.threads.MessageCursorUtil", "Failed to parse game score data", e);
                                                zA0f = false;
                                                int i272 = cursor.getInt(c101664oi.A0F);
                                                string = cursor.getString(c101664oi.A01);
                                                if (!AbstractC29281Ij.A0A(string)) {
                                                }
                                                ImmutableBiMap immutableBiMap2 = GenericAdminMessageInfo.A0Q;
                                                Integer numValueOf22 = Integer.valueOf(i272);
                                                if (immutableBiMap2.containsKey(numValueOf22)) {
                                                }
                                                int i282 = cursor.getInt(c101664oi.A0C);
                                                boolean zA1N3 = AnonymousClass001.A1N(cursor.getInt(c101664oi.A0A));
                                                String string162 = cursor.getString(c101664oi.A05);
                                                String string172 = cursor.getString(c101664oi.A0D);
                                                String string182 = cursor.getString(c101664oi.A06);
                                                String string192 = cursor.getString(c101664oi.A0B);
                                                int i292 = cursor.getInt(c101664oi.A0E);
                                                String string202 = cursor.getString(c101664oi.A07);
                                                String string212 = cursor.getString(c101664oi.A09);
                                                boolean zA1N22 = AnonymousClass001.A1N(cursor.getInt(c101664oi.A08));
                                                String string222 = cursor.getString(c101664oi.A0N);
                                                FLW[] flwArrValues2 = FLW.values();
                                                length = flwArrValues2.length;
                                                i3 = 0;
                                                while (true) {
                                                    if (i3 >= length) {
                                                    }
                                                    i3++;
                                                }
                                                if (cursor.getInt(c101664oi.A0s) != 0) {
                                                }
                                                c5qfA00.A0D = AbstractC33152Fkp.A00(genericAdminMessageExtensibleDataANt, adProperties, flw, AbstractC33085Fjh.A00(cursor.getInt(c101664oi.A0H)), AbstractC33087Fjj.A00(cursor.getInt(c101664oi.A0G)), FiK.A00(cursor.getInt(c101664oi.A0r)), str, cursor.getString(c101664oi.A03), cursor.getString(c101664oi.A0K), strA0L, string162, string182, string202, string212, string192, string172, cursor.getString(c101664oi.A0p), iA09, i292, i282, zA0f, AnonymousClass001.A1N(cursor.getInt(c101664oi.A0O)), zA1N22, cursor.getInt(c101664oi.A0s) != 0, zA1N3);
                                                messageA0g = AbstractC93734aB.A0g(c5qfA00);
                                                ImmutableMap immutableMap2 = messageA0g.A1B;
                                                if (C18N.A1X(C1CO.A08(), 36318483973158803L)) {
                                                    linkedHashMap.put(messageA0g.A1f, messageA0g);
                                                }
                                                if (c101664oi.A00) {
                                                }
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                            strA0L = null;
                                        }
                                    }
                                    int i2722 = cursor.getInt(c101664oi.A0F);
                                    string = cursor.getString(c101664oi.A01);
                                    if (!AbstractC29281Ij.A0A(string)) {
                                        try {
                                            JSONObject jSONObjectA182 = C18N.A18(string);
                                            ImmutableBiMap immutableBiMap3 = GenericAdminMessageInfo.A0Q;
                                            Integer numValueOf3 = Integer.valueOf(i2722);
                                            InterfaceC36415HRq interfaceC36415HRqA07 = GenericAdminMessageExtensibleData.A07(immutableBiMap3.containsKey(numValueOf3) ? (String) immutableBiMap3.get(numValueOf3) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
                                            if (interfaceC36415HRqA07 != null) {
                                                genericAdminMessageExtensibleDataANt = interfaceC36415HRqA07.ANt(jSONObjectA182);
                                            }
                                        } catch (Exception e5) {
                                            AbstractC19000nL.A04("com.facebook.messaging.database.threads.MessageCursorUtil", "Failed to deserialize generic admin message extensible data", e5);
                                        }
                                    }
                                    ImmutableBiMap immutableBiMap22 = GenericAdminMessageInfo.A0Q;
                                    Integer numValueOf222 = Integer.valueOf(i2722);
                                    String str7 = immutableBiMap22.containsKey(numValueOf222) ? (String) immutableBiMap22.get(numValueOf222) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                                    int i2822 = cursor.getInt(c101664oi.A0C);
                                    boolean zA1N32 = AnonymousClass001.A1N(cursor.getInt(c101664oi.A0A));
                                    String string1622 = cursor.getString(c101664oi.A05);
                                    String string1722 = cursor.getString(c101664oi.A0D);
                                    String string1822 = cursor.getString(c101664oi.A06);
                                    String string1922 = cursor.getString(c101664oi.A0B);
                                    int i2922 = cursor.getInt(c101664oi.A0E);
                                    String string2022 = cursor.getString(c101664oi.A07);
                                    String string2122 = cursor.getString(c101664oi.A09);
                                    boolean zA1N222 = AnonymousClass001.A1N(cursor.getInt(c101664oi.A08));
                                    String string2222 = cursor.getString(c101664oi.A0N);
                                    FLW[] flwArrValues22 = FLW.values();
                                    length = flwArrValues22.length;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 >= length) {
                                            flw = FLW.UNKNOWN;
                                            break;
                                        }
                                        flw = flwArrValues22[i3];
                                        if (flw.serverEventName.equals(string2222)) {
                                            break;
                                        }
                                        i3++;
                                    }
                                    c5qfA00.A0D = AbstractC33152Fkp.A00(genericAdminMessageExtensibleDataANt, adProperties, flw, AbstractC33085Fjh.A00(cursor.getInt(c101664oi.A0H)), AbstractC33087Fjj.A00(cursor.getInt(c101664oi.A0G)), FiK.A00(cursor.getInt(c101664oi.A0r)), str7, cursor.getString(c101664oi.A03), cursor.getString(c101664oi.A0K), strA0L, string1622, string1822, string2022, string2122, string1922, string1722, cursor.getString(c101664oi.A0p), iA09, i2922, i2822, zA0f, AnonymousClass001.A1N(cursor.getInt(c101664oi.A0O)), zA1N222, cursor.getInt(c101664oi.A0s) != 0, zA1N32);
                                }
                                messageA0g = AbstractC93734aB.A0g(c5qfA00);
                                ImmutableMap immutableMap22 = messageA0g.A1B;
                                if (C18N.A1X(C1CO.A08(), 36318483973158803L) && immutableMap22.containsKey(Property.SYMBOL_Z_ORDER_SOURCE) && String.valueOf(immutableMap22.get(Property.SYMBOL_Z_ORDER_SOURCE)).equals("fb_mentions_messenger_sharing")) {
                                    C5QF c5qf = new C5QF(messageA0g);
                                    c5qf.A1u = messageA0g.A0E().A00;
                                    c5qf.A1Q = 4;
                                    linkedHashMap.put(messageA0g.A1f, AbstractC93734aB.A0g(c5qf));
                                } else {
                                    linkedHashMap.put(messageA0g.A1f, messageA0g);
                                }
                                if (c101664oi.A00) {
                                    ThreadKey threadKey = messageA0g.A0V;
                                    C06D.A02(threadKey);
                                    hashSet.add(threadKey.A0z());
                                }
                            } else {
                                if (z && !linkedHashMap.isEmpty()) {
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    String[] strArr2 = (String[]) linkedHashMap.keySet().toArray(new String[0]);
                                    int length4 = strArr2.length;
                                    while (true) {
                                        length4--;
                                        if (length4 < 0) {
                                            break;
                                        }
                                        String str8 = strArr2[length4];
                                        linkedHashMapA10.put(str8, linkedHashMap.get(str8));
                                    }
                                    linkedHashMap = linkedHashMapA10;
                                }
                                if (!hashSet.isEmpty()) {
                                    C6GI c6gi = new C6GI("thread_key", hashSet);
                                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                    contentValuesA0A.put("initial_fetch_complete", AbstractC93734aB.A10());
                                    AbstractC93754aD.A0F(c0m4).update("threads", contentValuesA0A, c6gi.A01(), c6gi.A02());
                                }
                                cursor.close();
                                sQLiteDatabaseAVx.setTransactionSuccessful();
                                c101674oj = new C101674oj(linkedHashMap);
                                AbstractC058503g.A03(sQLiteDatabaseAVx, 974160261);
                                i2 = -774872874;
                            }
                        }
                        throw C0RU.createAndThrow();
                    } catch (Throwable th) {
                        c101664oi.A0t.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    AbstractC058503g.A03(sQLiteDatabaseAVx, 484625116);
                    throw th2;
                }
            }
            c101674oj = new C101674oj(C18N.A10());
            i2 = -1592641849;
            C02M.A00(i2);
            return c101674oj;
        } catch (Throwable th3) {
            C02M.A00(-1705215322);
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.7Q0, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Deprecated
    private C7Q0 A02(ThreadKey threadKey, String str) {
        C0M4 c0m4;
        int i;
        String str2;
        C7Q0 c7q0A00;
        boolean z;
        C2MQ c2mq;
        C0M4 c0m42 = this.A06;
        ((C1NX) c0m42.get()).A00("do_thread_query_start");
        C02M.A05("DbFetchThreadHandler.doThreadQuery", -701205314);
        try {
            C02M.A05("#threads", -1359559479);
            try {
                this.A07.get();
                ?? r1 = str;
                try {
                    if (threadKey == null || !threadKey.A1Q()) {
                        C7E4 c7e4 = (C7E4) this.A09.get();
                        c0m4 = this.A08;
                        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m4);
                        String[] strArr = AC7.A05;
                        String strA0Z = AbstractC10760Rg.A0Z(r1, "=?");
                        r1 = 1;
                        z = true;
                        z = true;
                        r1 = 1;
                        i = 0;
                        str2 = 0;
                        str2 = 0;
                        Cursor cursorA05 = c7e4.A05(sQLiteDatabaseA0F, strA0Z, null, strArr, new String[]{threadKey.A0z()});
                        if (cursorA05 == null) {
                            c7q0A00 = null;
                        } else {
                            C100934nW c100934nWA03 = this.A02.A03(cursorA05, this.A00, null);
                            try {
                                c7q0A00 = c100934nWA03.A00();
                            } finally {
                                c100934nWA03.close();
                            }
                        }
                    } else {
                        C7E4 c7e42 = (C7E4) this.A09.get();
                        c0m4 = this.A08;
                        SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c0m4);
                        String[] strArr2 = AC7.A05;
                        String strA0Z2 = AbstractC10760Rg.A0Z(r1, "=?");
                        r1 = 1;
                        z = true;
                        z = true;
                        r1 = 1;
                        i = 0;
                        str2 = 0;
                        str2 = 0;
                        Cursor cursorA052 = c7e42.A05(sQLiteDatabaseA0F2, strA0Z2, null, strArr2, new String[]{threadKey.A0z()});
                        if (cursorA052 == null) {
                            c7q0A00 = null;
                        } else {
                            AC7 ac7A02 = this.A01.A02(cursorA052, this.A00, null);
                            try {
                                c7q0A00 = ac7A02.A00();
                                ac7A02.close();
                            } catch (Throwable th) {
                                ac7A02.close();
                                throw th;
                            }
                        }
                    }
                    C02M.A00(1161394699);
                    if (c7q0A00 == null) {
                        AbstractC93754aD.A1D(c0m42);
                        C02M.A00(-1981270098);
                        return str2;
                    }
                    C02M.A05("#messages", -1374012063);
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C38171l0 c38171l0 = new C38171l0("thread_key", threadKey.A0z());
                        C2A9 c2a9 = C2A9.A0A;
                        String string = Integer.toString(c2a9.dbKeyValue);
                        C2A9 c2a92 = C2A9.A0M;
                        C101154nt c101154ntA00 = AbstractC105354x7.A00(c38171l0, new C6GI(TraceFieldType.MsgType, ImmutableSet.A03(string, Integer.toString(c2a92.dbKeyValue))), new C7E5("timestamp_ms", Long.toString(jCurrentTimeMillis - 86400000), ">"));
                        SQLiteDatabase sQLiteDatabaseA0F3 = AbstractC93754aD.A0F(c0m4);
                        String[] strArr3 = {TraceFieldType.MsgType};
                        String strA01 = c101154ntA00.A01();
                        String[] strArrA02 = c101154ntA00.A02();
                        C101654oh c101654oh = C101624oe.A01;
                        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
                        sQLiteQueryBuilder.setTables(C101624oe.A00(strA01, str2, strArr3));
                        Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabaseA0F3, strArr3, strA01, strArrA02, str2, str2, str2, str2);
                        C06D.A02(cursorQuery);
                        boolean z2 = false;
                        boolean z3 = false;
                        while (cursorQuery.moveToNext() && (!z2 || !z3)) {
                            try {
                                String string2 = cursorQuery.getString(i);
                                C06D.A02(string2);
                                C2A9 c2a9A00 = C2A9.A00(Integer.parseInt(string2));
                                if (c2a9A00 == c2a9) {
                                    z2 = true;
                                    c2mq = new C2MQ(c7q0A00.A01);
                                    c2mq.A2B = z;
                                } else if (c2a9A00 == c2a92) {
                                    z3 = true;
                                    c2mq = new C2MQ(c7q0A00.A01);
                                    c2mq.A2G = z;
                                }
                                ThreadSummary threadSummary = new ThreadSummary(c2mq);
                                long j = c7q0A00.A00;
                                c7q0A00 = new C7Q0();
                                c7q0A00.A01 = threadSummary;
                                c7q0A00.A00 = j;
                                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                            } catch (Throwable th2) {
                                cursorQuery.close();
                                throw th2;
                            }
                        }
                        cursorQuery.close();
                        C02M.A00(-730356837);
                        AbstractC93754aD.A1D(c0m42);
                        C02M.A00(1716029022);
                        return c7q0A00;
                    } catch (Throwable th3) {
                        C02M.A00(-291183247);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(r1, th4);
                    throw r1;
                }
            } catch (Throwable th5) {
                C02M.A00(1212213956);
                throw th5;
            }
        } catch (Throwable th6) {
            AbstractC93754aD.A1D(c0m42);
            C02M.A00(923085978);
            throw th6;
        }
    }

    private MessagesCollection A03(ThreadSummary threadSummary, LinkedHashMap linkedHashMap) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        ThreadKey threadKey = threadSummary.A0i;
        if (linkedHashMap.containsKey(threadKey.A0z())) {
            linkedHashMap.remove(threadKey.A0z());
            z = true;
        } else {
            z = false;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(linkedHashMap.values());
        this.A07.get();
        if (threadKey.A1Q()) {
            C199459bd c199459bd = (C199459bd) this.A03.get();
            Set setKeySet = linkedHashMap.keySet();
            C06A c06a = new C06A(0);
            if (setKeySet != null && setKeySet.size() > 0) {
                C6GI c6gi = new C6GI(TraceFieldType.MsgId, setKeySet);
                Cursor cursorQuery = AbstractC93754aD.A0F(c199459bd.A00).query(AbstractC76793hO.A00(188), new String[]{TraceFieldType.MsgId, "user_key", "emoji", "offset", "timestamp"}, c6gi.A01(), c6gi.A02(), null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        Object string = cursorQuery.getString(cursorQuery.getColumnIndex(TraceFieldType.MsgId));
                        Object objA02 = UserKey.A02(cursorQuery.getString(cursorQuery.getColumnIndex("user_key")));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("emoji"));
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex("offset"));
                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("timestamp"));
                        C4G6 hashMultimap = (C4G6) c06a.get(string);
                        if (hashMultimap == null) {
                            hashMultimap = new HashMultimap();
                        }
                        Collection collectionAWR = hashMultimap.AWR(objA02);
                        C0SN c0sn = collectionAWR == null ? new C0SN(0) : new C0SN(collectionAWR);
                        c0sn.add(new MontageMessageReaction(string2, j, j2));
                        hashMultimap.Cjx(c0sn, objA02);
                        c06a.put(string, hashMultimap);
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                                throw th;
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
                cursorQuery.close();
            }
            if (!c06a.isEmpty()) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it = immutableListCopyOf.iterator();
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    C4G6 c4g6 = (C4G6) c06a.get(messageA0h.A1f);
                    if (c4g6 != null) {
                        C5QF c5qf = new C5QF(messageA0h);
                        c5qf.A0B(c4g6);
                        messageA0h = AbstractC93734aB.A0g(c5qf);
                    }
                    builderA0x.add((Object) messageA0h);
                }
                immutableListCopyOf = builderA0x.build();
            }
        }
        ImmutableList immutableListA05 = A05(threadKey, immutableListCopyOf, linkedHashMap.keySet());
        C4GG it2 = immutableListA05.iterator();
        if (it2.hasNext()) {
            this.A0D.A00(AbstractC93734aB.A0h(it2).A05);
        }
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = threadKey;
        c5t1.A01 = immutableListA05;
        c5t1.A03 = z;
        c5t1.A02 = true;
        return new MessagesCollection(c5t1);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private FetchThreadResult A04(C7Q0 c7q0, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        DataFetchDisposition dataFetchDisposition;
        if (c7q0 == null) {
            return FetchThreadResult.A0C;
        }
        ThreadSummary threadSummary = c7q0.A01;
        if (threadSummary.A0L != 0) {
            GE5 ge5 = (GE5) this.A05.get();
            EnumC28011By enumC28011By = threadSummary.A0c;
            C06D.A02(enumC28011By);
            dataFetchDisposition = ge5.A04(AbstractC101554oX.A00(enumC28011By), true) ? DataFetchDisposition.A0E : DataFetchDisposition.A0F;
        }
        C0SN c0snA0A = AbstractC93744aC.A0A();
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = threadSummary.A1B.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
            if (c0snA0A.add(C2NN.A00(threadParticipantA0j))) {
                builder.add((Object) threadParticipantA0j.A05);
            }
        }
        C4GG it2 = threadSummary.A17.iterator();
        while (it2.hasNext()) {
            ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(it2);
            if (c0snA0A.add(C2NN.A00(threadParticipantA0j2))) {
                builder.add((Object) threadParticipantA0j2.A05);
            }
        }
        C4GG it3 = threadSummary.A1G.iterator();
        while (it3.hasNext()) {
            ParticipantInfo participantInfo = (ParticipantInfo) it3.next();
            if (c0snA0A.add(participantInfo.A0G)) {
                builder.add((Object) participantInfo);
            }
        }
        ImmutableList immutableListBuild = builder.build();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        ImmutableList.Builder builder3 = ImmutableList.builder();
        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(this.A00, 65744);
        Iterator it4 = c0snA0A.iterator();
        while (it4.hasNext()) {
            UserKey userKey = (UserKey) it4.next();
            User userA00 = c48332Ba.A00(userKey);
            if (userA00 != null) {
                builder2.add((Object) userA00);
            } else {
                builder3.add((Object) userKey);
            }
        }
        ImmutableList immutableListA02 = C1C4.A02(builder2, ((C100994nc) this.A04.get()).A00(immutableListBuild, builder3.build()));
        ThreadKey threadKey = threadSummary.A0i;
        C0M4 c0m4 = this.A06;
        A06(c0m4);
        try {
            LinkedHashMap linkedHashMap = A01(A00(threadKey), this, AbstractC10760Rg.A0Z("timestamp_ms", " DESC"), i, " DESC".contains(" ASC")).A00;
            AbstractC93754aD.A1D(c0m4);
            C02M.A00(-802817603);
            MessagesCollection messagesCollectionA03 = A03(threadSummary, linkedHashMap);
            Parcelable.Creator creator = FetchThreadResult.CREATOR;
            C113095Sc c113095Sc = new C113095Sc();
            c113095Sc.A01 = dataFetchDisposition;
            c113095Sc.A04 = threadSummary;
            c113095Sc.A02 = messagesCollectionA03;
            c113095Sc.A06 = immutableListA02;
            c113095Sc.A00 = c7q0.A00;
            return c113095Sc.A00();
        } catch (Throwable th) {
            AbstractC93754aD.A1D(c0m4);
            C02M.A00(-1948812743);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.AbstractCollection, java.util.HashSet] */
    private ImmutableList A05(ThreadKey threadKey, ImmutableList immutableList, Set set) throws IllegalArgumentException {
        ?? A0x = set;
        if (set == null) {
            A0x = AnonymousClass001.A0x();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                String str = AbstractC93734aB.A0h(it).A1f;
                if (str != null) {
                    A0x.add(str);
                }
            }
        }
        this.A07.get();
        if (threadKey.A1Q()) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C157787ac c157787ac = (C157787ac) this.A0A.get();
            C6GI c6gi = new C6GI(TraceFieldType.MsgId, A0x);
            String strBuildQueryString = SQLiteQueryBuilder.buildQueryString(false, "montage_message_poll", null, null, null, null, null, null);
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            sQLiteQueryBuilder.setTables(AbstractC10760Rg.A18("((", strBuildQueryString, ") _poll JOIN ", AbstractC76793hO.A00(187), " _options ON _poll.", "poll_id", " = _options.", "poll_id", ")"));
            SQLiteDatabase sQLiteDatabaseAVx = ((C44A) c157787ac.A01.get()).A00.AVx();
            Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabaseAVx, null, c6gi.A01(), c6gi.A02(), null, null, null);
            if (cursorQuery.getCount() == 0) {
                cursorQuery.close();
            }
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(TraceFieldType.MsgId);
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("poll_id");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("style");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("question_text");
            int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("url");
            int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("can_viewer_vote");
            int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow("viewer_vote_index");
            int columnIndexOrThrow8 = cursorQuery.getColumnIndexOrThrow("bound_x");
            int columnIndexOrThrow9 = cursorQuery.getColumnIndexOrThrow("bound_y");
            int columnIndexOrThrow10 = cursorQuery.getColumnIndexOrThrow("bound_width");
            int columnIndexOrThrow11 = cursorQuery.getColumnIndexOrThrow("bound_height");
            int columnIndexOrThrow12 = cursorQuery.getColumnIndexOrThrow("bound_rotation");
            int columnIndexOrThrow13 = cursorQuery.getColumnIndexOrThrow("option_text");
            int columnIndexOrThrow14 = cursorQuery.getColumnIndexOrThrow("vote_count");
            int columnIndexOrThrow15 = cursorQuery.getColumnIndexOrThrow("option_index");
            HashMap mapA0w = AnonymousClass001.A0w();
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    if (!mapA0w.containsKey(string)) {
                        mapA0w.put(string, AnonymousClass001.A0w());
                    }
                    Map map = (Map) mapA0w.get(string);
                    C0CO.A02(map);
                    String string2 = cursorQuery.getString(columnIndexOrThrow2);
                    if (!map.containsKey(string2)) {
                        GBO gbo = new GBO();
                        gbo.A02 = string2;
                        gbo.A04 = cursorQuery.getString(columnIndexOrThrow3);
                        gbo.A03 = cursorQuery.getString(columnIndexOrThrow4);
                        gbo.A05 = cursorQuery.getString(columnIndexOrThrow5);
                        gbo.A07 = AbstractC93754aD.A1R(cursorQuery.getInt(columnIndexOrThrow6));
                        gbo.A00 = cursorQuery.getInt(columnIndexOrThrow7);
                        gbo.A01 = new MontageStickerOverlayBounds(cursorQuery.getDouble(columnIndexOrThrow8), cursorQuery.getDouble(columnIndexOrThrow9), cursorQuery.getDouble(columnIndexOrThrow10), cursorQuery.getDouble(columnIndexOrThrow11), cursorQuery.getDouble(columnIndexOrThrow12));
                        map.put(string2, gbo);
                    }
                    String string3 = cursorQuery.getString(columnIndexOrThrow13);
                    int i = cursorQuery.getInt(columnIndexOrThrow14);
                    int i2 = cursorQuery.getInt(columnIndexOrThrow15);
                    GBO gbo2 = (GBO) map.get(string2);
                    gbo2.A06.add(new MontageFeedbackPollOption(null, string3, i2, i, 0));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            HashMap mapA0w4 = AnonymousClass001.A0w();
            HashMap mapA0w5 = AnonymousClass001.A0w();
            SQLiteQueryBuilder sQLiteQueryBuilder2 = new SQLiteQueryBuilder();
            sQLiteQueryBuilder2.setTables(AbstractC76793hO.A00(186));
            cursorQuery = sQLiteQueryBuilder2.query(sQLiteDatabaseAVx, null, c6gi.A01(), c6gi.A02(), null, null, null);
            if (cursorQuery.getCount() == 0) {
                cursorQuery.close();
            }
            int columnIndexOrThrow16 = cursorQuery.getColumnIndexOrThrow(TraceFieldType.MsgId);
            int columnIndexOrThrow17 = cursorQuery.getColumnIndexOrThrow("overlay_type");
            int columnIndexOrThrow18 = cursorQuery.getColumnIndexOrThrow("overlay_data");
            while (cursorQuery.moveToNext()) {
                String string4 = cursorQuery.getString(columnIndexOrThrow16);
                String string5 = cursorQuery.getString(columnIndexOrThrow17);
                String string6 = cursorQuery.getString(columnIndexOrThrow18);
                A07(string4, mapA0w2);
                if ("reaction_sticker".equals(string5)) {
                    List list = (List) mapA0w2.get(string4);
                    C0CO.A02(list);
                    list.add(string6);
                }
                if ("events_sticker".equals(string5)) {
                    mapA0w3.put(string4, string6);
                }
                if ("reshare_post_sticker".equals(string5)) {
                    mapA0w4.put(string4, string6);
                }
                if ("link_sticker".equals(string5)) {
                    mapA0w5.put(string4, string6);
                }
            }
            cursorQuery.close();
            HashMap mapA0w6 = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator itA0u = C18O.A0u((Map) entryA13.getValue());
                while (itA0u.hasNext()) {
                    arrayListA0t.add(new MontageFeedbackOverlay(((GBO) itA0u.next()).A00()));
                }
                mapA0w6.put(entryA13.getKey(), arrayListA0t);
            }
            try {
                Iterator itA102 = AnonymousClass001.A10(mapA0w2);
                while (itA102.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                    String strA0j = AnonymousClass001.A0j(entryA132);
                    A07(strA0j, mapA0w6);
                    Iterator it2 = ((List) entryA132.getValue()).iterator();
                    while (it2.hasNext()) {
                        MontageReactionSticker montageReactionSticker = (MontageReactionSticker) c157787ac.A00.A0S(AnonymousClass001.A0h(it2), MontageReactionSticker.class);
                        List list2 = (List) mapA0w6.get(strA0j);
                        C0CO.A02(list2);
                        list2.add(new MontageFeedbackOverlay(montageReactionSticker));
                    }
                }
                Iterator itA103 = AnonymousClass001.A10(mapA0w3);
                while (itA103.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(itA103);
                    String strA0j2 = AnonymousClass001.A0j(entryA133);
                    A07(strA0j2, mapA0w6);
                    MontageEventsSticker montageEventsSticker = (MontageEventsSticker) c157787ac.A00.A0S(AnonymousClass001.A0i(entryA133), MontageEventsSticker.class);
                    List list3 = (List) mapA0w6.get(strA0j2);
                    C0CO.A02(list3);
                    list3.add(new MontageFeedbackOverlay(montageEventsSticker));
                }
                Iterator itA104 = AnonymousClass001.A10(mapA0w4);
                while (itA104.hasNext()) {
                    Map.Entry entryA134 = AnonymousClass001.A13(itA104);
                    String strA0j3 = AnonymousClass001.A0j(entryA134);
                    A07(strA0j3, mapA0w6);
                    MontageReshareContentSticker montageReshareContentSticker = (MontageReshareContentSticker) c157787ac.A00.A0S(AnonymousClass001.A0i(entryA134), MontageReshareContentSticker.class);
                    List list4 = (List) mapA0w6.get(strA0j3);
                    C0CO.A02(list4);
                    list4.add(new MontageFeedbackOverlay(montageReshareContentSticker));
                }
                Iterator itA105 = AnonymousClass001.A10(mapA0w5);
                while (itA105.hasNext()) {
                    Map.Entry entryA135 = AnonymousClass001.A13(itA105);
                    String strA0j4 = AnonymousClass001.A0j(entryA135);
                    A07(strA0j4, mapA0w6);
                    MontageLinkSticker montageLinkSticker = (MontageLinkSticker) c157787ac.A00.A0S(AnonymousClass001.A0i(entryA135), MontageLinkSticker.class);
                    List list5 = (List) mapA0w6.get(strA0j4);
                    C0CO.A02(list5);
                    list5.add(new MontageFeedbackOverlay(montageLinkSticker));
                }
            } catch (Exception e) {
                C18960nH.A0H("DbMontageFeedbackOverlaysHandler", e.getMessage(), e);
            }
            HashMap mapA0w7 = AnonymousClass001.A0w();
            Iterator itA106 = AnonymousClass001.A10(mapA0w6);
            while (itA106.hasNext()) {
                Map.Entry entryA136 = AnonymousClass001.A13(itA106);
                mapA0w7.put(entryA136.getKey(), ImmutableList.copyOf((Collection) entryA136.getValue()));
            }
            if (!mapA0w7.isEmpty()) {
                C4GG it3 = immutableList.iterator();
                while (it3.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it3);
                    ImmutableList immutableList2 = (ImmutableList) mapA0w7.get(messageA0h.A1f);
                    if (C0DB.A00(immutableList2)) {
                        C5QF c5qf = new C5QF(messageA0h);
                        c5qf.A15 = immutableList2;
                        messageA0h = AbstractC93734aB.A0g(c5qf);
                    }
                    builderA0x.add((Object) messageA0h);
                }
                return builderA0x.build();
            }
        }
        return immutableList;
    }

    public static void A06(C0M4 c0m4) {
        ((C1NX) c0m4.get()).A00("fetch_messages_from_db_start");
        C02M.A05("DbFetchThreadHandler.fetchMessagesFromDb", 1174087239);
    }

    public static void A07(Object obj, AbstractMap abstractMap) {
        if (abstractMap.containsKey(obj)) {
            return;
        }
        abstractMap.put(obj, new ArrayList());
    }

    public Message A08(String str) {
        return (Message) A01(new C38171l0(TraceFieldType.MsgId, str), this, null, 1, false).A00.get(str);
    }

    public Message A09(String str) {
        if (str == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = A01(new C38171l0("offline_threading_id", str), this, null, 1, false).A00;
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return AbstractC93734aB.A0h(AnonymousClass001.A11(linkedHashMap));
    }

    public Message A0A(String str, String str2) {
        C0SN c0sn = new C0SN(0);
        C0SN c0sn2 = new C0SN(0);
        if (str != null) {
            c0sn.add(str);
        }
        if (str2 != null) {
            c0sn2.add(str2);
        }
        Map mapA0I = A0I(c0sn, c0sn2);
        if (mapA0I.size() > 0) {
            return AbstractC93734aB.A0h(C18O.A0u(mapA0I));
        }
        return null;
    }

    public MessagesCollection A0B(MessagesCollection messagesCollection, ThreadKey threadKey) {
        ImmutableList immutableListReverse = ImmutableList.copyOf(A0H(threadKey, C2A9.A0M, C2A9.A0A).values()).reverse();
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = threadKey;
        c5t1.A01(immutableListReverse);
        c5t1.A03 = false;
        c5t1.A02 = true;
        return C100864nP.A00(messagesCollection, new MessagesCollection(c5t1), (C100864nP) this.A0B.get(), false);
    }

    public MessagesCollection A0C(ThreadSummary threadSummary, int i) {
        C02M.A05("DbFetchThreadHandler.fetchThreadWithMessagesCollectionFromDb", -182265459);
        try {
            ThreadKey threadKey = threadSummary.A0i;
            C0M4 c0m4 = this.A06;
            A06(c0m4);
            try {
                LinkedHashMap linkedHashMap = A01(A00(threadKey), this, AbstractC10760Rg.A0Z("timestamp_ms", " DESC"), i, " DESC".contains(" ASC")).A00;
                AbstractC93754aD.A1D(c0m4);
                C02M.A00(-802817603);
                MessagesCollection messagesCollectionA03 = A03(threadSummary, linkedHashMap);
                C02M.A00(751728515);
                return messagesCollectionA03;
            } catch (Throwable th) {
                AbstractC93754aD.A1D(c0m4);
                C02M.A00(-1948812743);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-438701999);
            throw th2;
        }
    }

    public ThreadSummary A0D(ThreadKey threadKey) {
        C02M.A05("DbFetchThreadHandler.fetchThreadSummaryFromDb", -1846399381);
        try {
            C7Q0 c7q0A02 = A02(threadKey, "thread_key");
            ThreadSummary threadSummary = c7q0A02 == null ? null : c7q0A02.A01;
            C02M.A00(-462482268);
            return threadSummary;
        } catch (Throwable th) {
            C02M.A00(1402971104);
            throw th;
        }
    }

    public FetchMoreMessagesResult A0E(ThreadKey threadKey, long j) throws IllegalArgumentException {
        boolean z;
        C0M4 c0m4 = this.A06;
        A06(c0m4);
        try {
            C101154nt c101154ntA00 = A00(threadKey);
            if (j != -1) {
                c101154ntA00.A03(new C7E6("timestamp_ms", Long.toString(j), ">="));
            }
            LinkedHashMap linkedHashMap = A01(c101154ntA00, this, AbstractC10760Rg.A0Z("timestamp_ms", " DESC"), 100, " DESC".contains(" ASC")).A00;
            AbstractC93754aD.A1D(c0m4);
            C02M.A00(-802817603);
            if (linkedHashMap.containsKey(threadKey.A0z())) {
                linkedHashMap.remove(threadKey.A0z());
                z = true;
            } else {
                z = false;
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(linkedHashMap.values());
            this.A07.get();
            if (threadKey.A1Q()) {
                immutableListCopyOf = A05(threadKey, immutableListCopyOf, null);
            }
            C5T1 c5t1 = new C5T1();
            c5t1.A00 = threadKey;
            c5t1.A01(immutableListCopyOf);
            c5t1.A03 = z;
            c5t1.A02 = true;
            MessagesCollection messagesCollection = new MessagesCollection(c5t1);
            Parcelable.Creator creator = FetchMoreMessagesResult.CREATOR;
            return new FetchMoreMessagesResult(DataFetchDisposition.A0F, messagesCollection, -1L);
        } catch (Throwable th) {
            AbstractC93754aD.A1D(c0m4);
            C02M.A00(-1948812743);
            throw th;
        }
    }

    public FetchThreadResult A0F(ThreadKey threadKey) {
        if (threadKey != null) {
            this.A07.get();
            if (threadKey.A1Q()) {
                C02M.A05("DbFetchThreadHandler.fetchThreadFromDbByMontageThread", 242471866);
                try {
                    FetchThreadResult fetchThreadResultA04 = A04(A02(threadKey, "montage_thread_key"), 0);
                    C02M.A00(691193612);
                    return fetchThreadResultA04;
                } catch (Throwable th) {
                    C02M.A00(-1288087787);
                    throw th;
                }
            }
        }
        return FetchThreadResult.A0C;
    }

    public FetchThreadResult A0G(ThreadKey threadKey, int i) {
        C02M.A05("DbFetchThreadHandler.fetchThreadFromDb", 1312418721);
        Thread threadCurrentThread = Thread.currentThread();
        int priority = threadCurrentThread.getPriority();
        try {
            threadCurrentThread.setPriority(10);
            FetchThreadResult fetchThreadResultA04 = A04(A02(threadKey, "thread_key"), i);
            C02M.A00(1332719006);
            threadCurrentThread.setPriority(priority);
            return fetchThreadResultA04;
        } catch (Throwable th) {
            C02M.A00(1376143744);
            threadCurrentThread.setPriority(priority);
            throw th;
        }
    }

    public LinkedHashMap A0H(ThreadKey threadKey, C2A9... c2a9Arr) {
        C101154nt c101154nt = new C101154nt();
        if (threadKey != null) {
            AbstractC93744aC.A1C(c101154nt, "thread_key", threadKey.toString());
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (C2A9 c2a9 : c2a9Arr) {
            AnonymousClass001.A1J(hashSetA0x, c2a9.dbKeyValue);
        }
        if (!hashSetA0x.isEmpty()) {
            c101154nt.A03(new C6GI(TraceFieldType.MsgType, hashSetA0x));
        }
        return A01(c101154nt, this, "timestamp_ms", Integer.MAX_VALUE, false).A00;
    }

    public Map A0I(Collection collection, Collection collection2) {
        return (collection.isEmpty() && collection2.isEmpty()) ? RegularImmutableMap.A03 : A01(AbstractC105354x7.A01(new C6GI(TraceFieldType.MsgId, collection), new C6GI("offline_threading_id", collection2)), this, null, collection.size() + collection2.size(), false).A00;
    }
}
