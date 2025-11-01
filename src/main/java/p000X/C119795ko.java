package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.common.InboxAdsQuickReply;
import com.facebook.messaging.business.inboxads.common.InboxAdsVideo;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.5ko */
/* loaded from: classes4.dex */
public final class C119795ko {
    public static final ImmutableList A0D = ImmutableList.m411of((Object) "MESSENGER_ADS");
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C119975lA A0B;
    public C119815kr A0C;

    public static C84793wt A00(C119795ko c119795ko) {
        C64352vo c64352vo = new C64352vo(49);
        c64352vo.A09("square_profile_pic_size_big", ((C56662gH) c119795ko.A02.get()).A00());
        c64352vo.A08("deviceId", ((C30851Pw) c119795ko.A08.get()).A03());
        c64352vo.A08("serviceType", C18M.A00(292));
        c64352vo.A08("fetch_type", "REGULAR");
        c64352vo.A04(A0D, "specific_units");
        c64352vo.A0B("separate_ads_fetch_enabled", true);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A04 = 0L;
        c84793wtA00.A0F(false);
        return c84793wtA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:591:0x0240 A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x02a5 A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x02ca A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x03db A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:647:0x03e3 A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:735:0x061a A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0725 A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:810:0x07a1 A[Catch: all -> 0x0a86, TryCatch #0 {all -> 0x0a86, blocks: (B:512:0x0009, B:514:0x0031, B:516:0x0043, B:518:0x0051, B:520:0x005d, B:521:0x0065, B:523:0x006b, B:525:0x007b, B:527:0x0084, B:529:0x0093, B:531:0x009b, B:532:0x00a1, B:533:0x00a7, B:895:0x09e9, B:536:0x00c8, B:537:0x00d3, B:539:0x00d9, B:541:0x00f6, B:543:0x00ff, B:545:0x0106, B:549:0x011d, B:872:0x0918, B:875:0x0924, B:877:0x093b, B:879:0x094e, B:881:0x0957, B:883:0x095e, B:885:0x097c, B:550:0x0125, B:552:0x0132, B:554:0x013b, B:556:0x0148, B:557:0x014f, B:560:0x015a, B:562:0x0167, B:563:0x016e, B:566:0x0179, B:569:0x0190, B:589:0x022d, B:591:0x0240, B:592:0x0244, B:598:0x0259, B:601:0x026d, B:604:0x0280, B:607:0x0293, B:609:0x02a5, B:612:0x02ab, B:613:0x02c4, B:615:0x02ca, B:616:0x02da, B:618:0x02e0, B:620:0x02f1, B:622:0x02f5, B:623:0x02f7, B:625:0x02fd, B:628:0x0305, B:630:0x0319, B:632:0x0332, B:635:0x0365, B:636:0x0371, B:638:0x0377, B:640:0x0387, B:642:0x0394, B:644:0x03bb, B:646:0x03db, B:786:0x0712, B:788:0x0725, B:791:0x0737, B:793:0x0747, B:795:0x075a, B:797:0x0761, B:799:0x0769, B:801:0x0776, B:803:0x077e, B:805:0x078b, B:807:0x0793, B:811:0x07a6, B:813:0x07ae, B:816:0x07be, B:818:0x07c4, B:823:0x07d7, B:825:0x07dd, B:826:0x07e6, B:828:0x07f2, B:830:0x07f8, B:835:0x080b, B:837:0x0814, B:839:0x081d, B:845:0x0830, B:847:0x0836, B:850:0x0844, B:852:0x084a, B:853:0x0853, B:855:0x085c, B:857:0x0865, B:860:0x0873, B:862:0x08b1, B:864:0x08f4, B:866:0x0904, B:867:0x090a, B:869:0x090e, B:871:0x0912, B:909:0x0a26, B:928:0x0a68, B:929:0x0a6c, B:923:0x0a57, B:911:0x0a2d, B:925:0x0a5d, B:913:0x0a34, B:915:0x0a3b, B:916:0x0a3f, B:917:0x0a43, B:920:0x0a4d, B:921:0x0a51, B:810:0x07a1, B:647:0x03e3, B:648:0x03ec, B:650:0x03f2, B:652:0x040f, B:656:0x041e, B:657:0x0422, B:659:0x042b, B:662:0x0437, B:664:0x0444, B:665:0x044c, B:666:0x0461, B:668:0x0467, B:670:0x046f, B:671:0x0471, B:672:0x0475, B:673:0x0478, B:678:0x0483, B:680:0x048d, B:682:0x0493, B:696:0x050f, B:699:0x0515, B:701:0x0524, B:703:0x052a, B:714:0x058b, B:716:0x059a, B:718:0x05a0, B:720:0x05b4, B:728:0x0601, B:730:0x060a, B:737:0x0621, B:739:0x062f, B:741:0x0635, B:746:0x0648, B:749:0x0656, B:751:0x065f, B:753:0x0665, B:754:0x066e, B:756:0x0676, B:765:0x0694, B:767:0x069a, B:774:0x06b3, B:776:0x06bc, B:779:0x06c5, B:896:0x09f0, B:927:0x0a65, B:899:0x09fc, B:900:0x0a00, B:901:0x0a04, B:904:0x0a0e, B:780:0x06f5, B:722:0x05c8, B:724:0x05f2, B:726:0x05fb, B:705:0x053b, B:707:0x0553, B:711:0x056a, B:713:0x057a, B:735:0x061a, B:683:0x049b, B:685:0x04a5, B:687:0x04af, B:689:0x04c7, B:691:0x04db, B:695:0x0503, B:694:0x04f8, B:781:0x0708, B:594:0x024b, B:595:0x0250, B:570:0x0194, B:572:0x01a1, B:574:0x01aa, B:576:0x01b6, B:577:0x01bd, B:580:0x01c7, B:586:0x01e3, B:588:0x0206, B:926:0x0a61, B:887:0x09b5, B:889:0x09c8, B:891:0x09d1, B:893:0x09d8, B:894:0x09e5, B:931:0x0a72, B:932:0x0a76, B:930:0x0a6d), top: B:938:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C122015op A01(EnumC94414bQ enumC94414bQ, C58462jc c58462jc, C119795ko c119795ko) {
        ImmutableList immutableListM410of;
        C58462jc c58462jc2;
        C58462jc c58462jc3;
        ImmutableList immutableListA0c;
        String strA0v;
        ImmutableList immutableListBuild;
        C121755oI c121755oI;
        boolean z;
        boolean z2;
        User user;
        String str;
        C121785oL c121785oL;
        Uri uriA00;
        String strA06;
        Uri uriA002;
        Uri uriA003;
        Uri uriA004;
        C4GG it;
        ImmutableSet immutableSetBuild;
        String strA0t;
        boolean booleanValue;
        boolean booleanValue2;
        boolean booleanValue3;
        boolean booleanValue4;
        ImmutableList immutableListA0c2;
        ImmutableList immutableListBuild2;
        boolean z3;
        C121945oe c121945oe;
        CallToAction callToActionA00;
        InboxAdsImage inboxAdsImage;
        InboxAdsVideo inboxAdsVideoA01;
        String str2;
        Object obj;
        String strA0t2;
        String str3;
        String strA0t3;
        C121985ok c121985ok;
        Object next;
        C121755oI c121755oI2;
        C122005oo c122005oo;
        C02M.A05("convertResultToInboxUnitSnapshot", -1979169047);
        try {
            long jA00 = ((C120145lT) c119795ko.A0A.get()).A00(new C120155lU(C119975lA.A00(c119795ko.A0B, "last_successful_fetch_ms")), 0L);
            if (c58462jc == null || (c58462jc2 = (C58462jc) c58462jc.A0L(-816631278, C58462jc.class, -2070691926)) == null || (c58462jc3 = (C58462jc) c58462jc2.A0L(-794200758, C58462jc.class, 932176944)) == null || (immutableListA0c = c58462jc3.A0c(104993457, C58462jc.class, -1575321092)) == null) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it2 = immutableListA0c.iterator();
                loop0: while (it2.hasNext()) {
                    C58462jc c58462jc4 = (C58462jc) it2.next();
                    if (c58462jc4.A0t(3355) != null && c58462jc4.getIntValue(-23571790) != 0 && (strA0v = c58462jc4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerInboxUnitType", -938051216)) != null) {
                        if (strA0v.equals("MESSENGER_ADS")) {
                            C121735oG c121735oG = (C121735oG) c119795ko.A04.get();
                            ImmutableList immutableListA1K = c58462jc4.A1K(974865482, 829185204);
                            if (immutableListA1K.isEmpty()) {
                                immutableListBuild = null;
                            } else {
                                ImmutableList.Builder builder2 = new ImmutableList.Builder();
                                C4GG it3 = immutableListA1K.iterator();
                                int i = 0;
                                while (it3.hasNext()) {
                                    C58462jc c58462jc5 = (C58462jc) it3.next();
                                    C58462jc c58462jc6 = (C58462jc) c58462jc5.A0L(1867669994, C58462jc.class, 1675723610);
                                    if (c58462jc5.getIntValue(-1374423487) == 0 || c58462jc5.getIntValue(1050673705) == 0) {
                                        c121735oG.A00.A08(C0RG.A01, (c58462jc6 == null || (c121755oI = (C121755oI) c58462jc6.A0W(C121755oI.class, -456476105, 1193923205, -491784947)) == null || c121755oI.A0t(92655287) == null) ? "" : c121755oI.A0t(92655287), "Inbox ad hidden by the user");
                                    } else {
                                        ImmutableList.Builder builder3 = new ImmutableList.Builder();
                                        C121755oI c121755oI3 = c58462jc6 != null ? (C121755oI) c58462jc6.A0W(C121755oI.class, -456476105, 1193923205, -491784947) : null;
                                        InboxAdsItem inboxAdsItem = null;
                                        if (c121755oI3 == null) {
                                            builder3.add((Object) "attachment");
                                        } else {
                                            String strA0t4 = c121755oI3.A0t(92655287);
                                            if (TextUtils.isEmpty(strA0t4)) {
                                                builder3.add((Object) "adId");
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            String strA0t5 = c121755oI3.A0t(-1359893700);
                                            if (TextUtils.isEmpty(strA0t5)) {
                                                builder3.add((Object) "adTitle");
                                                z = true;
                                            }
                                            String strA0t6 = c121755oI3.A0t(878301664);
                                            if (strA0t6 == null) {
                                                strA0t6 = "";
                                            }
                                            String strA0t7 = c121755oI3.A0t(-2005255391);
                                            if (TextUtils.isEmpty(strA0t7)) {
                                                builder3.add((Object) "adClientToken");
                                                z = true;
                                            }
                                            String strA0t8 = c121755oI3.A0t(-823445795);
                                            if (strA0t8 == null) {
                                                strA0t8 = "";
                                            }
                                            boolean z4 = !(!z);
                                            C121765oJ c121765oJ = (C121765oJ) c121755oI3.A0L(-1152373461, C121765oJ.class, 1892516903);
                                            if (c121765oJ == null) {
                                                str = "adPage";
                                            } else {
                                                if (TextUtils.isEmpty(c121765oJ.A0t(3373707))) {
                                                    builder3.add((Object) "adPage.name");
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (TextUtils.isEmpty(c121765oJ.A0t(3355))) {
                                                    builder3.add((Object) "adPage.id");
                                                    z2 = true;
                                                }
                                                if (c121765oJ.A0w() == null) {
                                                    str = "adPage.profilePicture";
                                                } else if (TextUtils.isEmpty(c121765oJ.A0w().A0t(116076))) {
                                                    str = "adPage.profilePicture.uri";
                                                } else {
                                                    if (z2) {
                                                        user = null;
                                                        z4 = true;
                                                    } else {
                                                        C1CP c1cp = new C1CP();
                                                        c1cp.A0v = c121765oJ.A0t(3373707);
                                                        c1cp.A01(EnumC27841Bf.FACEBOOK, c121765oJ.A0t(3355));
                                                        c1cp.A0P = C1CR.A08;
                                                        C121775oK c121775oKA0w = c121765oJ.A0w();
                                                        if (c121775oKA0w == null) {
                                                            AnonymousClass066.A00(c121775oKA0w);
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        c1cp.A0h = new PicSquare(ImmutableList.m411of((Object) new PicSquareUrlWithSize(c121775oKA0w.getIntValue(113126854), c121765oJ.A0w().A0t(116076))));
                                                        user = new User(c1cp);
                                                    }
                                                    c121785oL = (C121785oL) c121755oI3.A0L(-1152579819, C121785oL.class, 1130487785);
                                                    if (c121785oL == null) {
                                                        strA06 = c121785oL.A0n();
                                                    } else if (user != null) {
                                                        strA06 = user.A06();
                                                    } else {
                                                        builder3.add((Object) "adIcon");
                                                        uriA00 = null;
                                                        if (uriA00 == null) {
                                                            z4 = true;
                                                        }
                                                        Uri uriA005 = C121735oG.A00(builder3, c121755oI3.A0t(910033828), "adPreferenceUri");
                                                        boolean z5 = uriA005 == null;
                                                        uriA002 = C121735oG.A00(builder3, c121755oI3.A0t(1058756799), "adReportUri");
                                                        if (uriA002 == null) {
                                                            z5 = true;
                                                        }
                                                        uriA003 = C121735oG.A00(builder3, c121755oI3.A0t(1929805195), "adHideUri");
                                                        if (uriA003 == null) {
                                                            z5 = true;
                                                        }
                                                        uriA004 = C121735oG.A00(builder3, c121755oI3.A0t(-1381017590), "adHelpUri");
                                                        if (uriA004 == null || !(!z5)) {
                                                            z4 = true;
                                                        }
                                                        ImmutableList immutableListA0d = c121755oI3.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdProductType", -1242153459);
                                                        C24750yX.A0C(immutableListA0d);
                                                        C1F6 c1f6 = new C1F6();
                                                        it = immutableListA0d.iterator();
                                                        while (it.hasNext()) {
                                                            String str4 = (String) it.next();
                                                            C24750yX.A0G(str4, 0);
                                                            Iterator<E> it4 = EnumC121795oN.A00.iterator();
                                                            while (true) {
                                                                if (!it4.hasNext()) {
                                                                    next = null;
                                                                    break;
                                                                }
                                                                next = it4.next();
                                                                if (C24750yX.areEqual(((EnumC121795oN) next).name(), str4)) {
                                                                    break;
                                                                }
                                                            }
                                                            EnumC121795oN enumC121795oN = (EnumC121795oN) next;
                                                            if (enumC121795oN == null) {
                                                                enumC121795oN = EnumC121795oN.A07;
                                                            }
                                                            c1f6.A08(enumC121795oN);
                                                        }
                                                        immutableSetBuild = c1f6.build();
                                                        if (immutableSetBuild == null) {
                                                            z4 = true;
                                                        }
                                                        ImmutableList.Builder builder4 = ImmutableList.builder();
                                                        if (((C121805oO) c121755oI3.A0L(-1172959501, C121805oO.class, 1238858605)) != null || ((C127045yk) ((C121805oO) c121755oI3.A0L(-1172959501, C121805oO.class, 1238858605)).A0W(C127045yk.class, -779095640, -1904415743, -2045932974)) == null) {
                                                            strA0t = "";
                                                            booleanValue = false;
                                                            booleanValue2 = false;
                                                            booleanValue3 = false;
                                                            booleanValue4 = false;
                                                        } else {
                                                            C127045yk c127045yk = (C127045yk) ((C121805oO) c121755oI3.A0L(-1172959501, C121805oO.class, 1238858605)).A0W(C127045yk.class, -779095640, -1904415743, -2045932974);
                                                            booleanValue = c127045yk.getBooleanValue(1797083984);
                                                            booleanValue2 = c127045yk.getBooleanValue(-605065374);
                                                            booleanValue3 = c127045yk.getBooleanValue(-686511453);
                                                            booleanValue4 = c127045yk.getBooleanValue(-4850153);
                                                            strA0t = c127045yk.A0t(1365360682);
                                                            if (strA0t == null) {
                                                                strA0t = "";
                                                            }
                                                            C4GG c4ggA0h = AbstractC93754aD.A0h(c127045yk, C127055yl.class, 2146026906, 1282354703);
                                                            while (c4ggA0h.hasNext()) {
                                                                C127055yl c127055yl = (C127055yl) c4ggA0h.next();
                                                                if (!TextUtils.isEmpty(c127055yl.A0p()) && !TextUtils.isEmpty(c127055yl.A0t(831846208))) {
                                                                    String strA0p = c127055yl.A0p();
                                                                    C2N6.A07(strA0p, "text");
                                                                    String strA0t9 = c127055yl.A0t(831846208);
                                                                    C2N6.A07(strA0t9, "contentType");
                                                                    builder4.add((Object) new InboxAdsQuickReply(strA0t9, strA0p));
                                                                }
                                                            }
                                                        }
                                                        ImmutableList immutableListBuild3 = builder4.build();
                                                        boolean booleanValue5 = c121755oI3.getBooleanValue(-376876422);
                                                        immutableListA0c2 = c121755oI3.A0c(189528236, C121815oP.class, 1834334816);
                                                        C24750yX.A0C(immutableListA0c2);
                                                        if (immutableListA0c2.size() != 0) {
                                                            builder3.add((Object) "adDisplayInfo");
                                                            immutableListBuild2 = null;
                                                        } else {
                                                            ImmutableList.Builder builder5 = new ImmutableList.Builder();
                                                            C4GG it5 = immutableListA0c2.iterator();
                                                            while (it5.hasNext()) {
                                                                C121825oQ c121825oQ = (C121825oQ) ((C121815oP) it5.next()).A0M(-71697334, C121825oQ.class, -1181117631);
                                                                if (c121825oQ.A0t(2116204999) == null) {
                                                                    builder3.add((Object) "displayInfo.itemId");
                                                                    z3 = true;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                String str5 = user != null ? user.A17 : "";
                                                                if (c121825oQ.A0t(-2060497896) == null) {
                                                                    builder3.add((Object) "displayInfo.subtitle");
                                                                    z3 = true;
                                                                }
                                                                double doubleValue = c121825oQ.getDoubleValue(-115006108);
                                                                if (doubleValue == 0.0d) {
                                                                    builder3.add((Object) "displayInfo.aspectRatio");
                                                                    z3 = true;
                                                                }
                                                                EnumC121835oR enumC121835oR = EnumC121835oR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                                ImmutableList immutableListA0e = c121825oQ.A0e(enumC121835oR, 994159242);
                                                                C24750yX.A0C(immutableListA0e);
                                                                C1F6 c1f62 = new C1F6();
                                                                C4GG it6 = immutableListA0e.iterator();
                                                                while (it6.hasNext()) {
                                                                    c1f62.A08(it6.next() == EnumC121835oR.END_CARD ? EnumC121855oT.A03 : EnumC121855oT.A02);
                                                                }
                                                                ImmutableSet immutableSetBuild2 = c1f62.build();
                                                                if (immutableSetBuild2 == null) {
                                                                    z3 = true;
                                                                }
                                                                if (immutableSetBuild != null && immutableSetBuild.contains(EnumC121795oN.A05) && c121825oQ.A0w() == null) {
                                                                    c121945oe = new C121945oe(null, true);
                                                                } else if (c121825oQ.A0w() == null || c121825oQ.A0w().A0w() == null || ((C121885oW) c121825oQ.A0w().A0w().A0M(-1412567742, C121885oW.class, 423528630)) == null || (callToActionA00 = AbstractC121895oX.A00((C121885oW) c121825oQ.A0w().A0w().A0M(-1412567742, C121885oW.class, 423528630))) == null) {
                                                                    builder3.add((Object) "displayInfo.callToAction");
                                                                    c121945oe = new C121945oe(null, false);
                                                                } else {
                                                                    C121935oc c121935oc = new C121935oc(callToActionA00);
                                                                    c121935oc.A00 = strA0t7;
                                                                    String strA0t10 = c121825oQ.A0w().A0w().A0t(-1393943294);
                                                                    if (strA0t10 == null) {
                                                                        strA0t10 = "";
                                                                    }
                                                                    c121935oc.A01 = strA0t10;
                                                                    c121945oe = new C121945oe(new AdCallToAction(c121935oc), true);
                                                                }
                                                                if (!c121945oe.A01) {
                                                                    z3 = true;
                                                                }
                                                                ImmutableList immutableListA0e2 = c121825oQ.A0e(enumC121835oR, 994159242);
                                                                C24750yX.A0C(immutableListA0e2);
                                                                if (immutableListA0e2.contains(EnumC121835oR.IMAGE) || !(c121825oQ.A0x() == null || ((C121965og) c121825oQ.A0x().A0R(C121965og.class, 2144982254)) == null)) {
                                                                    C121965og c121965og = (C121965og) c121825oQ.A0x().A0L(100313435, C121965og.class, 2144982254);
                                                                    inboxAdsImage = null;
                                                                    if (c121965og != null) {
                                                                        Uri uriA006 = C121735oG.A00(builder3, c121965og.A0t(116076), "displayInfo.image.uri");
                                                                        boolean z6 = uriA006 == null;
                                                                        int intValue = c121965og.getIntValue(-1221029593);
                                                                        int intValue2 = c121965og.getIntValue(113126854);
                                                                        if (z6) {
                                                                            builder3.add((Object) "displayInfo.image");
                                                                        } else {
                                                                            C7ZP c7zp = new C7ZP();
                                                                            c7zp.A00 = intValue;
                                                                            c7zp.A00(uriA006);
                                                                            c7zp.A01 = intValue2;
                                                                            inboxAdsImage = new InboxAdsImage(c7zp);
                                                                        }
                                                                    }
                                                                } else {
                                                                    inboxAdsImage = null;
                                                                }
                                                                ImmutableList immutableListA0e3 = c121825oQ.A0e(enumC121835oR, 994159242);
                                                                C24750yX.A0C(immutableListA0e3);
                                                                if (immutableListA0e3.contains(EnumC121835oR.VIDEO) || !(c121825oQ.A0y() == null || ((C127015yg) c121825oQ.A0y().A0L(112202875, C127015yg.class, 225383028)) == null || ((C127025yh) c121825oQ.A0y().A0L(-918737644, C127025yh.class, 2093585322)) == null)) {
                                                                    inboxAdsVideoA01 = C121735oG.A01((C127015yg) c121825oQ.A0y().A0L(112202875, C127015yg.class, 225383028), (C127025yh) c121825oQ.A0y().A0L(-918737644, C127025yh.class, 2093585322), builder3);
                                                                    if (inboxAdsVideoA01 == null || c121825oQ.A0t(2116204999) == null || c121825oQ.A0i() == null) {
                                                                        z3 = true;
                                                                    }
                                                                } else {
                                                                    inboxAdsVideoA01 = null;
                                                                }
                                                                if (c121825oQ.A0t(2116204999) != null && c121825oQ.A0t(-2060497896) != null && !z3) {
                                                                    HashSet hashSet = new HashSet();
                                                                    ImmutableList immutableListAsList = immutableSetBuild2.asList();
                                                                    if (immutableListAsList == null) {
                                                                        C2N6.A07(immutableListAsList, "adCardTypes");
                                                                        break loop0;
                                                                    }
                                                                    if (!hashSet.contains("adCardTypes")) {
                                                                        HashSet hashSet2 = new HashSet(hashSet);
                                                                        hashSet = hashSet2;
                                                                        hashSet2.add("adCardTypes");
                                                                    }
                                                                    str2 = "adId";
                                                                    if (strA0t4 == null) {
                                                                        obj = strA0t4;
                                                                        break loop0;
                                                                    }
                                                                    str2 = "adToken";
                                                                    if (strA0t7 == null) {
                                                                        obj = strA0t7;
                                                                        break loop0;
                                                                    }
                                                                    String strA0t11 = c121825oQ.A0t(2116204999);
                                                                    if (strA0t11 == null) {
                                                                        C2N6.A07(strA0t11, "adItemId");
                                                                        break loop0;
                                                                    }
                                                                    if (immutableSetBuild == null) {
                                                                        AnonymousClass066.A00(immutableSetBuild);
                                                                        break loop0;
                                                                    }
                                                                    ImmutableList immutableListAsList2 = immutableSetBuild.asList();
                                                                    if (immutableListAsList2 == null) {
                                                                        C2N6.A07(immutableListAsList2, "adTypes");
                                                                        break loop0;
                                                                    }
                                                                    if (!hashSet.contains("adTypes")) {
                                                                        HashSet hashSet3 = new HashSet(hashSet);
                                                                        hashSet = hashSet3;
                                                                        hashSet3.add("adTypes");
                                                                    }
                                                                    AdCallToAction adCallToAction = c121945oe.A00;
                                                                    if (c121825oQ.A0x() == null || (strA0t2 = c121825oQ.A0x().A0t(2074101069)) == null) {
                                                                        strA0t2 = "";
                                                                    }
                                                                    str3 = "cardDescription";
                                                                    if (strA0t2 == null) {
                                                                        break loop0;
                                                                    }
                                                                    str3 = "description";
                                                                    if (strA0t6 == null) {
                                                                        break loop0;
                                                                    }
                                                                    str3 = "pageId";
                                                                    if (str5 == null) {
                                                                        strA0t2 = str5;
                                                                        break loop0;
                                                                    }
                                                                    if (c121825oQ.A0x() == null || (strA0t3 = c121825oQ.A0x().A0t(455566703)) == null) {
                                                                        strA0t3 = "";
                                                                    }
                                                                    String str6 = "photoDescription";
                                                                    if (strA0t3 != null) {
                                                                        str6 = "adTitle";
                                                                        if (strA0t5 != null) {
                                                                            String strA0t12 = c121825oQ.A0t(-2060497896) != null ? c121825oQ.A0t(-2060497896) : "";
                                                                            if (strA0t12 == null) {
                                                                                C2N6.A07(strA0t12, "title");
                                                                                break loop0;
                                                                            }
                                                                            builder5.add((Object) new InboxAdsMediaInfo(adCallToAction, inboxAdsImage, inboxAdsVideoA01, immutableListAsList, immutableListAsList2, strA0t4, strA0t11, strA0t5, strA0t7, strA0t2, strA0t6, str5, strA0t3, strA0t12, hashSet, doubleValue, 0, -1, 0L, booleanValue5));
                                                                        } else {
                                                                            strA0t3 = strA0t5;
                                                                        }
                                                                    }
                                                                    C2N6.A07(strA0t3, str6);
                                                                    break loop0;
                                                                }
                                                                builder3.add((Object) AbstractC10760Rg.A0Z("displayInfo.", c121825oQ.A0t(2116204999)));
                                                            }
                                                            immutableListBuild2 = builder5.build();
                                                            if (immutableListBuild2 == null) {
                                                            }
                                                            c121985ok = (C121985ok) c121755oI3.A0L(171231184, C121985ok.class, -1757139454);
                                                            if (c121985ok != null) {
                                                                Uri uriA007 = C121735oG.A00(builder3, c121985ok.A0t(116076), "adThumbnail.uri");
                                                                boolean z7 = uriA007 == null;
                                                                int intValue3 = c121985ok.getIntValue(-1221029593);
                                                                int intValue4 = c121985ok.getIntValue(113126854);
                                                                if (z7) {
                                                                    builder3.add((Object) "adThumbnail");
                                                                } else {
                                                                    C7ZP c7zp2 = new C7ZP();
                                                                    c7zp2.A00 = intValue3;
                                                                    c7zp2.A00(uriA007);
                                                                    c7zp2.A01 = intValue4;
                                                                    InboxAdsImage inboxAdsImage2 = new InboxAdsImage(c7zp2);
                                                                    if (!z4) {
                                                                        HashSet hashSet4 = new HashSet();
                                                                        if (uriA003 != null) {
                                                                            if (!hashSet4.contains("adHideUri")) {
                                                                                HashSet hashSet5 = new HashSet(hashSet4);
                                                                                hashSet4 = hashSet5;
                                                                                hashSet5.add("adHideUri");
                                                                            }
                                                                            if (uriA002 != null) {
                                                                                if (!hashSet4.contains("adReportUri")) {
                                                                                    HashSet hashSet6 = new HashSet(hashSet4);
                                                                                    hashSet4 = hashSet6;
                                                                                    hashSet6.add("adReportUri");
                                                                                }
                                                                                if (uriA005 != null) {
                                                                                    if (!hashSet4.contains("adPreferenceUri")) {
                                                                                        HashSet hashSet7 = new HashSet(hashSet4);
                                                                                        hashSet4 = hashSet7;
                                                                                        hashSet7.add("adPreferenceUri");
                                                                                    }
                                                                                    if (uriA004 != null) {
                                                                                        if (!hashSet4.contains("adHelpUri")) {
                                                                                            HashSet hashSet8 = new HashSet(hashSet4);
                                                                                            hashSet4 = hashSet8;
                                                                                            hashSet8.add("adHelpUri");
                                                                                        }
                                                                                        str2 = "adIconUri";
                                                                                        if (uriA00 != null) {
                                                                                            if (!hashSet4.contains("adIconUri")) {
                                                                                                HashSet hashSet9 = new HashSet(hashSet4);
                                                                                                hashSet4 = hashSet9;
                                                                                                hashSet9.add("adIconUri");
                                                                                            }
                                                                                            str3 = "adId";
                                                                                            if (strA0t4 != null) {
                                                                                                if (immutableListBuild2 != null) {
                                                                                                    if (!hashSet4.contains("adMediaInfos")) {
                                                                                                        HashSet hashSet10 = new HashSet(hashSet4);
                                                                                                        hashSet4 = hashSet10;
                                                                                                        hashSet10.add("adMediaInfos");
                                                                                                    }
                                                                                                    AnonymousClass066.A00(immutableSetBuild);
                                                                                                    ImmutableList immutableListAsList3 = immutableSetBuild.asList();
                                                                                                    if (immutableListAsList3 != null) {
                                                                                                        if (!hashSet4.contains("adTypes")) {
                                                                                                            HashSet hashSet11 = new HashSet(hashSet4);
                                                                                                            hashSet4 = hashSet11;
                                                                                                            hashSet11.add("adTypes");
                                                                                                        }
                                                                                                        str3 = "clientToken";
                                                                                                        if (strA0t7 != null) {
                                                                                                            str3 = "description";
                                                                                                            if (strA0t6 != null) {
                                                                                                                Boolean boolValueOf = Boolean.valueOf(booleanValue);
                                                                                                                if (boolValueOf != null) {
                                                                                                                    Boolean boolValueOf2 = Boolean.valueOf(booleanValue3);
                                                                                                                    if (boolValueOf2 != null) {
                                                                                                                        Boolean boolValueOf3 = Boolean.valueOf(booleanValue4);
                                                                                                                        if (boolValueOf3 != null) {
                                                                                                                            str3 = "welcomeMessage";
                                                                                                                            if (strA0t == null) {
                                                                                                                                strA0t2 = strA0t;
                                                                                                                            } else if (user != null) {
                                                                                                                                if (!hashSet4.contains("page")) {
                                                                                                                                    HashSet hashSet12 = new HashSet(hashSet4);
                                                                                                                                    hashSet4 = hashSet12;
                                                                                                                                    hashSet12.add("page");
                                                                                                                                }
                                                                                                                                str2 = "quickReplies";
                                                                                                                                if (immutableListBuild3 != null) {
                                                                                                                                    if (!hashSet4.contains("quickReplies")) {
                                                                                                                                        HashSet hashSet13 = new HashSet(hashSet4);
                                                                                                                                        hashSet4 = hashSet13;
                                                                                                                                        hashSet13.add("quickReplies");
                                                                                                                                    }
                                                                                                                                    Boolean boolValueOf4 = Boolean.valueOf(booleanValue2);
                                                                                                                                    if (boolValueOf4 != null) {
                                                                                                                                        if (!hashSet4.contains("thumbnailImage")) {
                                                                                                                                            HashSet hashSet14 = new HashSet(hashSet4);
                                                                                                                                            hashSet4 = hashSet14;
                                                                                                                                            hashSet14.add("thumbnailImage");
                                                                                                                                        }
                                                                                                                                        str3 = "title";
                                                                                                                                        if (strA0t5 != null) {
                                                                                                                                            InboxAdsData inboxAdsData = new InboxAdsData(uriA004, uriA003, uriA00, uriA005, uriA002, inboxAdsImage2, user, immutableListBuild2, immutableListAsList3, immutableListBuild3, boolValueOf, boolValueOf3, boolValueOf2, boolValueOf4, strA0t4, strA0t7, strA0t6, strA0t8, strA0t5, strA0t, hashSet4);
                                                                                                                                            ImmutableList immutableList = InboxAdsItem.A01;
                                                                                                                                            C5om c5om = new C5om();
                                                                                                                                            String strA0t13 = c58462jc4.A0t(3355);
                                                                                                                                            if (strA0t13 != null) {
                                                                                                                                                c5om.A03 = strA0t13;
                                                                                                                                                c5om.A00 = C0RG.A0N;
                                                                                                                                                c5om.A04 = c58462jc4.A0t(392918208);
                                                                                                                                                c5om.A02 = c58462jc5.A0t(73536401);
                                                                                                                                                c5om.A05 = c58462jc4.getBooleanValue(1890603023);
                                                                                                                                                c5om.A01 = c58462jc5.A0t(3355);
                                                                                                                                                InboxAdsItem inboxAdsItem2 = new InboxAdsItem(null, new StaticUnitConfig(c5om));
                                                                                                                                                inboxAdsItem2.A00 = inboxAdsData;
                                                                                                                                                inboxAdsItem = inboxAdsItem2;
                                                                                                                                                if (inboxAdsData.A07().size() != 0) {
                                                                                                                                                    InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsItem2.A00);
                                                                                                                                                    if (AbstractC121995on.A00(inboxAdsItem2.A00).A04 == null) {
                                                                                                                                                        builder3.add((Object) "native_format_no_cta");
                                                                                                                                                    }
                                                                                                                                                    if (inboxAdsMediaInfoA00.A06 == null && inboxAdsMediaInfoA00.A05 == null) {
                                                                                                                                                        builder3.add((Object) "native_format_no_media");
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                Preconditions.checkNotNull(strA0t13);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            strA0t2 = strA0t5;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        C2N6.A07(boolValueOf4, "shouldShowGetStarted");
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    obj = immutableListBuild3;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                C2N6.A07(user, "page");
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            C2N6.A07(boolValueOf3, "isDefaultWelcomeMessage");
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        C2N6.A07(boolValueOf2, "isEligibleForHybridPostClick");
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    C2N6.A07(boolValueOf, "isBusinessActive");
                                                                                                                }
                                                                                                            } else {
                                                                                                                strA0t2 = strA0t6;
                                                                                                            }
                                                                                                        } else {
                                                                                                            strA0t2 = strA0t7;
                                                                                                        }
                                                                                                    } else {
                                                                                                        C2N6.A07(immutableListAsList3, "adTypes");
                                                                                                    }
                                                                                                } else {
                                                                                                    C2N6.A07(immutableListBuild2, "adMediaInfos");
                                                                                                }
                                                                                                throw C0RU.createAndThrow();
                                                                                            }
                                                                                            strA0t2 = strA0t4;
                                                                                            C2N6.A07(strA0t2, str3);
                                                                                            throw C0RU.createAndThrow();
                                                                                        }
                                                                                        obj = uriA00;
                                                                                    } else {
                                                                                        str2 = "adHelpUri";
                                                                                        obj = uriA004;
                                                                                    }
                                                                                } else {
                                                                                    str2 = "adPreferenceUri";
                                                                                    obj = uriA005;
                                                                                }
                                                                            } else {
                                                                                str2 = "adReportUri";
                                                                                obj = uriA002;
                                                                            }
                                                                        } else {
                                                                            str2 = "adHideUri";
                                                                            obj = uriA003;
                                                                        }
                                                                        C2N6.A07(obj, str2);
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z4 = true;
                                                        c121985ok = (C121985ok) c121755oI3.A0L(171231184, C121985ok.class, -1757139454);
                                                        if (c121985ok != null) {
                                                        }
                                                    }
                                                    uriA00 = C121735oG.A00(builder3, strA06, "adIcon");
                                                    if (uriA00 == null) {
                                                    }
                                                    Uri uriA0052 = C121735oG.A00(builder3, c121755oI3.A0t(910033828), "adPreferenceUri");
                                                    if (uriA0052 == null) {
                                                    }
                                                    uriA002 = C121735oG.A00(builder3, c121755oI3.A0t(1058756799), "adReportUri");
                                                    if (uriA002 == null) {
                                                    }
                                                    uriA003 = C121735oG.A00(builder3, c121755oI3.A0t(1929805195), "adHideUri");
                                                    if (uriA003 == null) {
                                                    }
                                                    uriA004 = C121735oG.A00(builder3, c121755oI3.A0t(-1381017590), "adHelpUri");
                                                    if (uriA004 == null) {
                                                        z4 = true;
                                                        ImmutableList immutableListA0d2 = c121755oI3.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdProductType", -1242153459);
                                                        C24750yX.A0C(immutableListA0d2);
                                                        C1F6 c1f63 = new C1F6();
                                                        it = immutableListA0d2.iterator();
                                                        while (it.hasNext()) {
                                                        }
                                                        immutableSetBuild = c1f63.build();
                                                        if (immutableSetBuild == null) {
                                                        }
                                                        ImmutableList.Builder builder42 = ImmutableList.builder();
                                                        if (((C121805oO) c121755oI3.A0L(-1172959501, C121805oO.class, 1238858605)) != null) {
                                                            strA0t = "";
                                                            booleanValue = false;
                                                            booleanValue2 = false;
                                                            booleanValue3 = false;
                                                            booleanValue4 = false;
                                                            ImmutableList immutableListBuild32 = builder42.build();
                                                            boolean booleanValue52 = c121755oI3.getBooleanValue(-376876422);
                                                            immutableListA0c2 = c121755oI3.A0c(189528236, C121815oP.class, 1834334816);
                                                            C24750yX.A0C(immutableListA0c2);
                                                            if (immutableListA0c2.size() != 0) {
                                                            }
                                                            z4 = true;
                                                            c121985ok = (C121985ok) c121755oI3.A0L(171231184, C121985ok.class, -1757139454);
                                                            if (c121985ok != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            builder3.add((Object) str);
                                            user = null;
                                            z4 = true;
                                            c121785oL = (C121785oL) c121755oI3.A0L(-1152579819, C121785oL.class, 1130487785);
                                            if (c121785oL == null) {
                                            }
                                            uriA00 = C121735oG.A00(builder3, strA06, "adIcon");
                                            if (uriA00 == null) {
                                            }
                                            Uri uriA00522 = C121735oG.A00(builder3, c121755oI3.A0t(910033828), "adPreferenceUri");
                                            if (uriA00522 == null) {
                                            }
                                            uriA002 = C121735oG.A00(builder3, c121755oI3.A0t(1058756799), "adReportUri");
                                            if (uriA002 == null) {
                                            }
                                            uriA003 = C121735oG.A00(builder3, c121755oI3.A0t(1929805195), "adHideUri");
                                            if (uriA003 == null) {
                                            }
                                            uriA004 = C121735oG.A00(builder3, c121755oI3.A0t(-1381017590), "adHelpUri");
                                            if (uriA004 == null) {
                                            }
                                        }
                                        ImmutableList immutableListBuild4 = builder3.build();
                                        if (!immutableListBuild4.isEmpty()) {
                                            String strA0t14 = (c58462jc6 == null || (c121755oI2 = (C121755oI) c58462jc6.A0W(C121755oI.class, -456476105, 1193923205, -491784947)) == null || c121755oI2.A0t(-2005255391) == null) ? "" : c121755oI2.A0t(-2005255391);
                                            C36831iR c36831iR = c121735oG.A00;
                                            C24750yX.A0G(strA0t14, 2);
                                            C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), C18M.A00(1405));
                                            if (c62112rgA0A.isSampled()) {
                                                c62112rgA0A.A7f("client_token", strA0t14);
                                                c62112rgA0A.A7f("error_message", "Inbox ad row missing required fields");
                                                c62112rgA0A.A69("error_type", Integer.valueOf(AbstractC68773Da.A00(C0RG.A01)));
                                                c62112rgA0A.A7f("invalid_fields", immutableListBuild4.toString());
                                                c62112rgA0A.A7f("pigeon_reserved_keyword_module", C18M.A00(1711));
                                                c62112rgA0A.Beo();
                                            }
                                        } else if (inboxAdsItem != null) {
                                            inboxAdsItem.AxD().A02 = i;
                                            builder2.add((Object) inboxAdsItem);
                                            i++;
                                        }
                                    }
                                }
                                immutableListBuild = builder2.build();
                            }
                            c122005oo = new C122005oo(c58462jc4, immutableListBuild);
                        } else {
                            c122005oo = new C122005oo(c58462jc4, null);
                        }
                        builder.add((Object) c122005oo);
                    }
                }
                immutableListM410of = builder.build();
            }
            C122015op c122015op = new C122015op(enumC94414bQ, immutableListM410of, C0RG.A00, jA00);
            C02M.A00(-1552732859);
            return c122015op;
        } catch (Throwable th) {
            C02M.A00(-594105291);
            throw th;
        }
    }

    public static C122015op A02(C119795ko c119795ko) throws Throwable {
        int i;
        GraphQLResult graphQLResult;
        int i2;
        C58462jc c58462jc;
        C58462jc c58462jcA0K;
        String strA0v;
        C84793wt c84793wtA00 = A00(c119795ko);
        C02M.A05("makeRequest", -1305526996);
        try {
            C1OB c1obA02 = C1O9.A02(c119795ko.A01);
            AbstractC93734aB.A1N(c84793wtA00, 2429843100654746L);
            graphQLResult = (GraphQLResult) AbstractC100424mS.A01(C120515m8.class, c1obA02.A03(c84793wtA00));
            C02M.A00(1213256531);
            C02M.A05("writeResultToDatabase", -556414380);
        } catch (Throwable th) {
            th = th;
            i = 16550783;
        }
        try {
            C58462jc c58462jc2 = (C58462jc) ((AbstractC1519679d) graphQLResult).A03;
            if (c58462jc2 == null || (c58462jc = (C58462jc) c58462jc2.A0O(C58462jc.class, -2070691926)) == null || (c58462jcA0K = C18N.A0K(c58462jc, -794200758, 932176944)) == null) {
                C18N.A0I(c119795ko.A03).DBI("InboxAdsFetcherWithUnitStore", "Null result from server");
                i2 = -1376336673;
            } else {
                SQLiteDatabase sQLiteDatabase = ((C119835kt) c119795ko.A09.get()).get();
                AbstractC058503g.A01(sQLiteDatabase, 1495253828);
                try {
                    C119815kr c119815kr = c119795ko.A0C;
                    c119815kr.A00();
                    C4GG it = c58462jcA0K.A0a(-1575321092, C58462jc.class).iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        C58462jc c58462jc3 = (C58462jc) it.next();
                        C24750yX.A0G(c58462jc3, 0);
                        String strA0m = c58462jc3.A0m();
                        if (strA0m == null || (strA0v = c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerInboxUnitType", -938051216)) == null) {
                            C273418w.A06(c119815kr.A01).DBI("InboxUnitStoreReaderWriter", "Trying to write incomplete unit to database.");
                        } else {
                            SQLiteDatabase sQLiteDatabase2 = c119815kr.A03.get();
                            C24750yX.A0C(sQLiteDatabase2);
                            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                            try {
                                ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04("fbandroid").serializeTreeToByteBuffer(C58462jc.A03(c58462jc3));
                                byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.remaining()];
                                byteBufferSerializeTreeToByteBuffer.get(bArr);
                                contentValuesA0A.put("id", strA0m);
                                C18N.A1B(contentValuesA0A, "pos", i3);
                                AbstractC93744aC.A16(contentValuesA0A, "before_threads", false);
                                contentValuesA0A.put("tree_blob", bArr);
                                AbstractC93744aC.A15(contentValuesA0A, "update_ts_ms", c58462jc3.getTimeValue(815119367));
                                contentValuesA0A.put("type", strA0v);
                                contentValuesA0A.put("service_type", c119815kr.A06);
                                contentValuesA0A.put("service_subkey", c119815kr.A04);
                                contentValuesA0A.put("service_tertiary_key", c119815kr.A05);
                                AbstractC058503g.A00(-19796299);
                                sQLiteDatabase2.replaceOrThrow("units", null, contentValuesA0A);
                                AbstractC058503g.A00(2101376115);
                            } catch (IOException e) {
                                C18960nH.A0H("InboxUnitStoreReaderWriter", "Unable to serialize inbox unit tree to database", e);
                            }
                        }
                        i3++;
                    }
                    C0M4 c0m4 = c119795ko.A0A;
                    C120145lT c120145lT = (C120145lT) c0m4.get();
                    C119975lA c119975lA = c119795ko.A0B;
                    c120145lT.A03(new C120155lU(C119975lA.A00(c119975lA, "last_successful_fetch_ms")), ((AbstractC1519679d) graphQLResult).A00);
                    ((C120145lT) c0m4.get()).A04(new C120155lU(C119975lA.A00(c119975lA, "last_successful_cache_key")), c84793wtA00.A09((C120005lD) c119795ko.A06.get()));
                    ((C120145lT) c0m4.get()).A04(new C120155lU(C119975lA.A00(c119975lA, "is_db_invalidated")), ConstantsKt.CAMERA_ID_FRONT);
                    sQLiteDatabase.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase, 725869350);
                    i2 = -2032546776;
                } catch (Throwable th2) {
                    AbstractC058503g.A03(sQLiteDatabase, -1697369794);
                    throw th2;
                }
            }
            C02M.A00(i2);
            return A01(EnumC94414bQ.A06, c58462jc2, c119795ko);
        } catch (Throwable th3) {
            th = th3;
            i = 572893961;
            C02M.A00(i);
            throw th;
        }
    }
}
