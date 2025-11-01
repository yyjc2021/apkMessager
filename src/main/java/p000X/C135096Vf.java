package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.fandom.FandomQuickReplyDataLoaderPluginImplementation;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.plugins.quickreplydataloader.montagepill.MontagePillQuickReplyDataLoaderImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6Vf */
/* loaded from: classes4.dex */
public final class C135096Vf extends C79Z {
    public int A00;
    public ThreadKey A01;
    public ThreadSummary A02;
    public C43961wV A03;
    public ImmutableList A04;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final FbUserSession A09;
    public final C0M4 A0A;
    public final InterfaceC141096ir A0C;
    public final InterfaceC165037nE A0D;
    public final EAJ A0E;
    public final C135106Vg A0F;
    public final InterfaceC162517ir A0G;
    public List A05 = ImmutableList.m410of();
    public final C0M4 A0B = new C271818c(131141);

    public C135096Vf(FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC162517ir interfaceC162517ir, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, EAJ eaj) {
        interfaceC163697ks.Cm5(this);
        this.A0D = interfaceC165037nE;
        this.A0C = interfaceC141096ir;
        this.A0E = eaj;
        this.A0G = interfaceC162517ir;
        this.A09 = fbUserSession;
        AbstractC272018e.A05(148191);
        this.A0F = new C135106Vg(fbUserSession, interfaceC164467mE.getContext());
        this.A0A = new C271918d(68497);
    }

    /* JADX WARN: Code restructure failed: missing block: B:512:0x0178, code lost:
    
        if (r14.A00(com.facebook.privacy.e2ee.EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) != true) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x01f0, code lost:
    
        if (r14 != null) goto L546;
     */
    /* JADX WARN: Removed duplicated region for block: B:497:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x02b4 A[Catch: all -> 0x0767, PHI: r0 r8
      0x02b4: PHI (r0v72 long) = (r0v24 long), (r0v44 long), (r0v60 long), (r0v78 long) binds: [B:592:0x02ab, B:559:0x022d, B:594:0x02b2, B:497:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x02b4: PHI (r8v56 boolean) = (r8v3 boolean), (r8v8 boolean), (r8v12 boolean), (r8v59 boolean) binds: [B:592:0x02ab, B:559:0x022d, B:594:0x02b2, B:497:0x013b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x0767, blocks: (B:477:0x00db, B:479:0x00e5, B:481:0x00eb, B:495:0x0133, B:595:0x02b4, B:604:0x02da, B:606:0x02e2, B:608:0x02e8, B:628:0x03b5, B:770:0x0744, B:784:0x0763, B:785:0x0766, B:631:0x03bd, B:633:0x03c5, B:635:0x03cb, B:768:0x073e, B:660:0x044a, B:662:0x0452, B:664:0x0458, B:733:0x0654, B:736:0x065c, B:738:0x0664, B:740:0x066a, B:765:0x0737, B:783:0x075f, B:498:0x013d, B:500:0x0145, B:502:0x014b, B:593:0x02ac, B:532:0x01bd, B:534:0x01c5, B:536:0x01cb, B:557:0x0225, B:560:0x022f, B:562:0x0237, B:564:0x023d, B:590:0x02a3, B:609:0x02f1, B:611:0x02f5, B:613:0x02f9, B:614:0x0301, B:615:0x0310, B:617:0x031f, B:619:0x0334, B:626:0x0342, B:627:0x03a3, B:772:0x074c, B:636:0x03d4, B:639:0x03de, B:641:0x03e2, B:646:0x03ef, B:648:0x03f3, B:649:0x03f5, B:651:0x03fb, B:653:0x03ff, B:654:0x0402, B:656:0x0424, B:658:0x0428, B:665:0x0461, B:667:0x0469, B:669:0x047f, B:670:0x0488, B:672:0x049f, B:673:0x04a1, B:675:0x04e6, B:676:0x04ed, B:678:0x0501, B:680:0x050b, B:681:0x0513, B:683:0x0519, B:685:0x0521, B:688:0x0528, B:690:0x0535, B:692:0x0554, B:694:0x055a, B:695:0x055f, B:697:0x0565, B:702:0x057d, B:704:0x0585, B:706:0x05a0, B:708:0x05ab, B:710:0x05b8, B:712:0x05be, B:700:0x0578, B:713:0x05c1, B:715:0x05e6, B:717:0x05ea, B:719:0x05ee, B:722:0x0602, B:723:0x0606, B:725:0x060c, B:727:0x0618, B:729:0x061c, B:731:0x0620, B:732:0x0624, B:721:0x05f4, B:741:0x0673, B:743:0x0677, B:745:0x0697, B:747:0x06a7, B:749:0x06ad, B:750:0x06d9, B:752:0x06df, B:755:0x06f3, B:757:0x06fc, B:759:0x0705, B:760:0x071d, B:762:0x072b, B:763:0x072d, B:764:0x0731, B:756:0x06f8, B:482:0x00f4, B:484:0x010a, B:486:0x010e, B:488:0x0115, B:491:0x0124, B:781:0x075d, B:503:0x0154, B:505:0x015d, B:509:0x016c, B:511:0x0170, B:517:0x0181, B:522:0x0193, B:524:0x01a2, B:519:0x0187, B:521:0x018b, B:537:0x01d4, B:540:0x01de, B:541:0x01e2, B:543:0x01e8, B:547:0x01f4, B:549:0x01fc, B:551:0x0207, B:554:0x0215, B:565:0x0246, B:568:0x0251, B:571:0x0259, B:573:0x025f, B:580:0x0273, B:577:0x026d, B:582:0x027d, B:584:0x0284, B:586:0x028b, B:574:0x0266), top: B:801:0x00db, outer: #3, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:624:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0754 A[Catch: all -> 0x0776, TryCatch #3 {all -> 0x0776, blocks: (B:422:0x0009, B:424:0x000f, B:426:0x0013, B:431:0x001f, B:433:0x003b, B:435:0x0045, B:437:0x004a, B:439:0x0052, B:441:0x0058, B:442:0x005a, B:444:0x0060, B:445:0x0062, B:447:0x0068, B:448:0x006a, B:449:0x006c, B:451:0x0075, B:452:0x007a, B:454:0x0080, B:455:0x0087, B:457:0x008d, B:458:0x0094, B:460:0x009a, B:461:0x009e, B:462:0x00a0, B:463:0x00a7, B:465:0x00ad, B:470:0x00bb, B:475:0x00c6, B:476:0x00c8, B:596:0x02ba, B:601:0x02c7, B:603:0x02cf, B:775:0x074f, B:777:0x0754, B:779:0x0758, B:602:0x02cd, B:600:0x02c2, B:787:0x0768, B:788:0x076b, B:789:0x076c, B:477:0x00db, B:479:0x00e5, B:481:0x00eb, B:495:0x0133, B:595:0x02b4, B:604:0x02da, B:606:0x02e2, B:608:0x02e8, B:628:0x03b5, B:770:0x0744, B:784:0x0763, B:785:0x0766, B:631:0x03bd, B:633:0x03c5, B:635:0x03cb, B:768:0x073e, B:660:0x044a, B:662:0x0452, B:664:0x0458, B:733:0x0654, B:736:0x065c, B:738:0x0664, B:740:0x066a, B:765:0x0737, B:783:0x075f, B:498:0x013d, B:500:0x0145, B:502:0x014b, B:593:0x02ac, B:532:0x01bd, B:534:0x01c5, B:536:0x01cb, B:557:0x0225, B:560:0x022f, B:562:0x0237, B:564:0x023d, B:590:0x02a3), top: B:800:0x0009, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:807:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:814:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(FbUserSession fbUserSession, C135096Vf c135096Vf, C181488gO c181488gO) {
        boolean z;
        long j;
        boolean zA00;
        ParticipantInfo participantInfo;
        QuickReplyItem quickReplyItem;
        ImmutableList immutableList;
        ArrayList arrayListA0t;
        String strA13;
        ThreadKey threadKey;
        Capabilities capabilities;
        C43961wV c43961wV;
        ThreadKey threadKey2;
        String str;
        String str2;
        ThreadKey threadKey3;
        C43961wV c43961wV2;
        C02M.A05("updateQuickReplyData", 1250252442);
        try {
            boolean z2 = c135096Vf.A00 > 0 || ((c43961wV2 = c135096Vf.A03) != null && c43961wV2.A06());
            C137456cJ c137456cJ = (C137456cJ) C1C7.A04(fbUserSession, 69131);
            ImmutableList immutableList2 = c135096Vf.A04;
            ThreadSummary threadSummary = c135096Vf.A02;
            boolean z3 = c135096Vf.A06;
            List list = c135096Vf.A05;
            Capabilities capabilitiesBIo = c135096Vf.A0G.BIo();
            if (z3) {
                C137456cJ.A00(c137456cJ);
            } else {
                C137496cN c137496cN = c137456cJ.A0B.A00.A00;
                String[] strArr = c137496cN.A05;
                if (strArr == null) {
                    int i = c137496cN.A00;
                    int i2 = i;
                    if (i == -1) {
                        ?? A1N = AnonymousClass001.A1N(C137496cN.A01(c137496cN) ? 1 : 0);
                        int i3 = A1N;
                        if (C137496cN.A00(c137496cN)) {
                            i3 = A1N + 1;
                        }
                        int i4 = i3;
                        if (C137496cN.A02(c137496cN)) {
                            i4 = i3 + 1;
                        }
                        int i5 = i4;
                        if (C137496cN.A03(c137496cN)) {
                            i5 = i4 + 1;
                        }
                        c137496cN.A00 = i5;
                        i2 = i5;
                    }
                    strArr = new String[i2];
                    int i6 = 0;
                    if (C137496cN.A01(c137496cN)) {
                        strArr[0] = "FANDOM";
                        i6 = 1;
                    }
                    if (C137496cN.A00(c137496cN)) {
                        strArr[i6] = "AVATAR_GREETING";
                        i6++;
                    }
                    if (C137496cN.A02(c137496cN)) {
                        strArr[i6] = "LAST_MESSAGE";
                        i6++;
                    }
                    if (C137496cN.A03(c137496cN)) {
                        strArr[i6] = "MONTAGE_PILL";
                    }
                    c137496cN.A05 = strArr;
                }
                C09U c09u = new C09U(strArr);
                while (c09u.hasNext()) {
                    String str3 = (String) c09u.next();
                    String str4 = str3 == null ? "" : str3;
                    List list2 = list == null ? C17700kr.A00 : list;
                    Capabilities capabilities2 = capabilitiesBIo == null ? Capabilities.A02 : capabilitiesBIo;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c137496cN.A0A;
                    c1ye.A05("messaging.composer.quickreply.quickreplydataloader.QuickReplyDataLoaderInterfaceSpec", "shouldLoadQuickReplyData");
                    try {
                        if (str4.equals("FANDOM") && C137496cN.A01(c137496cN)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.quickreply.quickreplydataloader.fandom.FandomQuickReplyDataLoaderPluginImplementation", "shouldLoadQuickReplyData");
                            try {
                                try {
                                    FandomQuickReplyDataLoaderPluginImplementation fandomQuickReplyDataLoaderPluginImplementation = c137496cN.A02;
                                    AbstractC272018e.A05(69385);
                                    boolean zA002 = GQO.A00(fandomQuickReplyDataLoaderPluginImplementation.A00, fandomQuickReplyDataLoaderPluginImplementation.A01);
                                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                    if (threadSummary != null && (threadKey3 = threadSummary.A0i) != null) {
                                        z = true;
                                        if (threadKey3.A1J()) {
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                            if (!mobileConfigUnsafeContext.Ac4(36318990789065575L) && !zA002 && !mobileConfigUnsafeContext.AcD(C1DO.A0A, 36318990789196648L)) {
                                            }
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            if (z) {
                                            }
                                        }
                                    }
                                    z = false;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                    if (z) {
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } else if (str4.equals("AVATAR_GREETING") && C137496cN.A00(c137496cN)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.quickreply.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation", "shouldLoadQuickReplyData");
                            AbstractC272018e.A05(67879);
                            z = false;
                            int size = threadSummary != null ? threadSummary.A1B.size() : 0;
                            boolean zA1T = AnonymousClass001.A1T(c181488gO);
                            boolean z4 = (threadSummary == null || (r14 = threadSummary.A13) == null) ? false : true;
                            if (threadSummary != null) {
                                ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
                                if (threadParticipantA02 != null && (participantInfo = threadParticipantA02.A05) != null) {
                                    zA00 = participantInfo.A0I.A00(64);
                                }
                                if (C18N.A1X(C1CO.A08(), 36323586394313041L) && !C18N.A1X(C1CO.A08(), 36323586394378578L) && size == 2 && !zA00 && (zA1T || z4)) {
                                    z = true;
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                if (z) {
                                }
                            }
                            zA00 = false;
                            if (C18N.A1X(C1CO.A08(), 36323586394313041L)) {
                                z = true;
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                            if (z) {
                            }
                        } else if (str4.equals("LAST_MESSAGE") && C137496cN.A02(c137496cN)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.quickreply.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation", "shouldLoadQuickReplyData");
                            LastMessageQuickReplyDataLoaderImplementation lastMessageQuickReplyDataLoaderImplementation = c137496cN.A03;
                            C181488gO c181488gOA00 = LastMessageQuickReplyDataLoaderImplementation.A00(immutableList2);
                            if (c181488gOA00 != null) {
                                if (immutableList2 != null) {
                                    Iterator<E> it = immutableList2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (next instanceof C8ZL) {
                                        }
                                    }
                                }
                                if (!capabilities2.A00(21)) {
                                    C0M4 c0m4 = lastMessageQuickReplyDataLoaderImplementation.A03.A00;
                                    c0m4.get();
                                    Message message = c181488gOA00.A03;
                                    if (message != null) {
                                        EnumC113895Vy enumC113895Vy = EnumC113895Vy.A0B;
                                        ImmutableMap immutableMap = message.A1D;
                                        C24750yX.A0C(immutableMap);
                                        if (AbstractC126755xw.A01(enumC113895Vy, immutableMap) != null) {
                                        }
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                        if (z) {
                                        }
                                    }
                                    C183658kb c183658kb = (C183658kb) c0m4.get();
                                    C24750yX.A0B(message);
                                    z = c183658kb.A06(message, threadSummary);
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                    if (z) {
                                    }
                                }
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                            if (z) {
                            }
                        } else if (str4.equals("MONTAGE_PILL") && C137496cN.A03(c137496cN)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.montage.quickreplydataloader.montagepill.MontagePillQuickReplyDataLoaderImplementation", "shouldLoadQuickReplyData");
                            C273418w.A0G(c137496cN.A04.A01);
                            if (!z2 && threadSummary != null && !list2.isEmpty()) {
                                if (immutableList2 != null && !immutableList2.isEmpty()) {
                                    int size2 = immutableList2.size();
                                    int i7 = 0;
                                    for (int i8 = 0; i8 < size2; i8++) {
                                        InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) immutableList2.get(i8);
                                        if (!(interfaceC22329Ajq instanceof C181488gO) || !((C181488gO) interfaceC22329Ajq).A0a || ((C181488gO) interfaceC22329Ajq).A03 == null || ((C181488gO) interfaceC22329Ajq).A03.A05 <= ((MontageBucketPreview) list2.get(0)).A04.A05 || (i7 = i7 + 1) < 2) {
                                        }
                                    }
                                }
                                z = true;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                if (z) {
                                    List arrayList = list != null ? new ArrayList(list) : C17700kr.A00;
                                    atomicInteger.getAndIncrement();
                                    c1ye.A05("messaging.composer.quickreply.quickreplydataloader.QuickReplyDataLoaderInterfaceSpec", "populateQuickReplyData");
                                    try {
                                        try {
                                            if (str3.equals("FANDOM") && C137496cN.A01(c137496cN)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.composer.quickreply.quickreplydataloader.fandom.FandomQuickReplyDataLoaderPluginImplementation", "populateQuickReplyData");
                                                FandomQuickReplyDataLoaderPluginImplementation fandomQuickReplyDataLoaderPluginImplementation2 = c137496cN.A02;
                                                if (threadSummary != null && (threadKey2 = threadSummary.A0i) != null) {
                                                    String strValueOf = String.valueOf(threadKey2.A04);
                                                    FbUserSession fbUserSession2 = fandomQuickReplyDataLoaderPluginImplementation2.A01;
                                                    try {
                                                        AbstractC272018e.A05(69385);
                                                        FbUserSession fbUserSession3 = fandomQuickReplyDataLoaderPluginImplementation2.A01;
                                                        Context context = fandomQuickReplyDataLoaderPluginImplementation2.A00;
                                                        boolean zA003 = GQO.A00(context, fbUserSession3);
                                                        int i9 = -1;
                                                        try {
                                                            str = context.getPackageManager().getPackageInfo("com.facebook.katana", 0).versionName;
                                                        } catch (Exception unused) {
                                                            if (!zA003) {
                                                            }
                                                        }
                                                        if (str == null || (str2 = C18N.A1b(new C03L("\\.").A04(str, 2), 0)[0]) == null) {
                                                            if (!zA003) {
                                                                i9 = 0;
                                                            }
                                                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                            graphQlQueryParamSetA0U.A06("creator_id", "");
                                                            graphQlQueryParamSetA0U.A06("thread_id", strValueOf);
                                                            graphQlQueryParamSetA0U.A05(ECE.A00(157), Integer.valueOf(i9));
                                                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GG.class, null, "ChannelsFandomExperiences", null, "fbandroid", null, -1088365462, 0, 1306115444L, 1306115444L, false, true));
                                                            C1OB c1obA02 = C1O9.A02(fbUserSession2);
                                                            C24750yX.A0C(c1obA02);
                                                            C1E6.A0E(new AnonymousClass949(threadKey2, fandomQuickReplyDataLoaderPluginImplementation2, 0), c1obA02.A06(c84793wtA0F), (ExecutorService) C273418w.A0D(fandomQuickReplyDataLoaderPluginImplementation2.A02));
                                                        } else {
                                                            int i10 = Integer.parseInt(str2);
                                                            if (i10 > 0) {
                                                                i9 = i10;
                                                            }
                                                            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                                                            graphQlQueryParamSetA0U2.A06("creator_id", "");
                                                            graphQlQueryParamSetA0U2.A06("thread_id", strValueOf);
                                                            graphQlQueryParamSetA0U2.A05(ECE.A00(157), Integer.valueOf(i9));
                                                            C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C9GG.class, null, "ChannelsFandomExperiences", null, "fbandroid", null, -1088365462, 0, 1306115444L, 1306115444L, false, true));
                                                            C1OB c1obA022 = C1O9.A02(fbUserSession2);
                                                            C24750yX.A0C(c1obA022);
                                                            C1E6.A0E(new AnonymousClass949(threadKey2, fandomQuickReplyDataLoaderPluginImplementation2, 0), c1obA022.A06(c84793wtA0F2), (ExecutorService) C273418w.A0D(fandomQuickReplyDataLoaderPluginImplementation2.A02));
                                                        }
                                                    } catch (Exception unused2) {
                                                        fandomQuickReplyDataLoaderPluginImplementation2.A03.A01(new C137466cK(threadKey2, ImmutableList.copyOf((Collection) FandomQuickReplyDataLoaderPluginImplementation.A00())));
                                                    }
                                                }
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                if (z2) {
                                                }
                                            } else if (str3.equals("AVATAR_GREETING") && C137496cN.A00(c137496cN)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.composer.quickreply.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation", "populateQuickReplyData");
                                                AvatarGreetingQuickReplyDataLoaderImplementation avatarGreetingQuickReplyDataLoaderImplementation = c137496cN.A01;
                                                boolean z5 = false;
                                                boolean zA1T2 = AnonymousClass001.A1T(c181488gO);
                                                if (threadSummary != null && (capabilities = threadSummary.A13) != null && capabilities.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
                                                    z5 = true;
                                                }
                                                if (zA1T2 || z5) {
                                                    if (!C24750yX.areEqual(avatarGreetingQuickReplyDataLoaderImplementation.A00, threadSummary != null ? threadSummary.A0i : null)) {
                                                        InterfaceC880948m interfaceC880948m = avatarGreetingQuickReplyDataLoaderImplementation.A01;
                                                        if (interfaceC880948m != null) {
                                                            interfaceC880948m.ADv(null);
                                                        }
                                                        Integer num = C0RG.A00;
                                                        avatarGreetingQuickReplyDataLoaderImplementation.A01 = AbstractC42681u7.A02(null, null, new C22429AlT(avatarGreetingQuickReplyDataLoaderImplementation, null, 48), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
                                                        A1B a1b = (A1B) AbstractC272018e.A05(69383);
                                                        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                                                            FbUserSession fbUserSession4 = avatarGreetingQuickReplyDataLoaderImplementation.A02;
                                                            C137476cL c137476cL = avatarGreetingQuickReplyDataLoaderImplementation.A04;
                                                            a1b.A04 = true;
                                                            a1b.A01 = threadKey;
                                                            a1b.A00 = c137476cL;
                                                            AbstractC42681u7.A02(null, null, new C29046Dm8(fbUserSession4, a1b, null, 24), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
                                                            avatarGreetingQuickReplyDataLoaderImplementation.A00 = threadKey;
                                                        }
                                                    }
                                                }
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                if (z2) {
                                                }
                                            } else if (str3.equals("LAST_MESSAGE") && C137496cN.A02(c137496cN)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.composer.quickreply.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation", "populateQuickReplyData");
                                                LastMessageQuickReplyDataLoaderImplementation lastMessageQuickReplyDataLoaderImplementation2 = c137496cN.A03;
                                                C181488gO c181488gOA002 = LastMessageQuickReplyDataLoaderImplementation.A00(immutableList2);
                                                if (c181488gOA002 != null) {
                                                    FbUserSession fbUserSession5 = lastMessageQuickReplyDataLoaderImplementation2.A02;
                                                    Message message2 = c181488gOA002.A03;
                                                    C24750yX.A0B(message2);
                                                    if (((C181278g2) AbstractC29061Hl.A06(fbUserSession5, 66539)).A00(message2)) {
                                                        C137456cJ.A00(lastMessageQuickReplyDataLoaderImplementation2.A06.A00);
                                                    } else {
                                                        EnumC113895Vy enumC113895Vy2 = EnumC113895Vy.A0B;
                                                        ImmutableMap immutableMap2 = message2.A1D;
                                                        C24750yX.A0C(immutableMap2);
                                                        QuickRepliesPlatformMetadata quickRepliesPlatformMetadata = (QuickRepliesPlatformMetadata) AbstractC126755xw.A01(enumC113895Vy2, immutableMap2);
                                                        C137476cL c137476cL2 = lastMessageQuickReplyDataLoaderImplementation2.A06;
                                                        C137456cJ c137456cJ2 = c137476cL2.A00;
                                                        String str5 = message2.A1f;
                                                        if (str5 == null) {
                                                            str5 = message2.A1q;
                                                        }
                                                        c137456cJ2.A00 = AbstractC29281Ij.A00(AbstractC10760Rg.A0V(str5, message2.A1I.intValue()));
                                                        c137456cJ2.A05 = str5;
                                                        c137456cJ2.A07 = message2.A2G;
                                                        c137456cJ2.A02 = message2.A1X;
                                                        C0M4 c0m42 = c137456cJ2.A0A.A00;
                                                        c137456cJ2.A08 = ((C183658kb) c0m42.get()).A05(message2);
                                                        c0m42.get();
                                                        c137456cJ2.A03 = C183658kb.A01(message2);
                                                        c0m42.get();
                                                        c137456cJ2.A04 = C183658kb.A02(message2);
                                                        c0m42.get();
                                                        String str6 = c137456cJ2.A04;
                                                        c137456cJ2.A06 = str6 != null ? str6.equals("icebreaker") : false;
                                                        C0M4 c0m43 = lastMessageQuickReplyDataLoaderImplementation2.A03.A00;
                                                        C183658kb c183658kb2 = (C183658kb) c0m43.get();
                                                        Context context2 = lastMessageQuickReplyDataLoaderImplementation2.A01;
                                                        if (c183658kb2.A06(message2, threadSummary)) {
                                                            C96H c96h = (C96H) C273418w.A0D(lastMessageQuickReplyDataLoaderImplementation2.A04);
                                                            if (immutableList2 != null) {
                                                                arrayListA0t = AnonymousClass001.A0t();
                                                                Iterator<E> it2 = immutableList2.iterator();
                                                                while (it2.hasNext()) {
                                                                    Object next2 = it2.next();
                                                                    if (next2 instanceof C181488gO) {
                                                                        arrayListA0t.add(next2);
                                                                    }
                                                                }
                                                            } else {
                                                                arrayListA0t = null;
                                                            }
                                                            C29963E3e c29963E3e = new C29963E3e(lastMessageQuickReplyDataLoaderImplementation2, 13);
                                                            String strA132 = AbstractC93734aB.A13(message2);
                                                            if (strA132 != null) {
                                                                C273418w c273418wA02 = AbstractC29061Hl.A02(((C19p) C272118f.A01(66011)).A02(), 67616);
                                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                arrayListA0t2.add(strA132);
                                                                if (arrayListA0t != null && !arrayListA0t.isEmpty()) {
                                                                    Iterator it3 = arrayListA0t.iterator();
                                                                    int i11 = 0;
                                                                    while (true) {
                                                                        if (!it3.hasNext()) {
                                                                            break;
                                                                        }
                                                                        if (!C24750yX.areEqual(((C181488gO) it3.next()).A03.A1f, str5)) {
                                                                            i11++;
                                                                        } else if (i11 >= 0 && i11 < arrayListA0t.size() - 1) {
                                                                            Message message3 = ((C181488gO) arrayListA0t.get(i11 + 1)).A03;
                                                                            C183658kb c183658kb3 = (C183658kb) C273418w.A0D(c96h.A01);
                                                                            C24750yX.A0F(message3);
                                                                            if (c183658kb3.A04(message3)) {
                                                                                C273418w.A0G(c96h.A00);
                                                                                if (!C2A7.A0B(fbUserSession5, message3) && message3.A05 >= message2.A05 - 180000 && (strA13 = AbstractC93734aB.A13(message3)) != null) {
                                                                                    arrayListA0t2.add(strA13);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                C1E6.A0E(new C190818yd(0, c273418wA02, c29963E3e, message2), ((AnonymousClass469) C272118f.A01(16406)).submit(new CallableC188238tw(2, arrayListA0t2, c96h, fbUserSession5)), (ExecutorService) C272118f.A01(16421));
                                                            }
                                                        } else if (quickRepliesPlatformMetadata == null || (immutableList = quickRepliesPlatformMetadata.A00) == null || ((immutableList instanceof Collection) && immutableList.isEmpty())) {
                                                            c137476cL2.A01(((C183658kb) c0m43.get()).A03(context2, fbUserSession5, message2));
                                                        } else {
                                                            Iterator<E> it4 = immutableList.iterator();
                                                            while (it4.hasNext()) {
                                                                QuickReplyItem quickReplyItem2 = (QuickReplyItem) it4.next();
                                                                C8Y2 c8y2 = C8Y2.USER_STATE;
                                                                C8Y2 c8y22 = quickReplyItem2.A02;
                                                                if (c8y2 == c8y22 || C8Y2.USER_ZIP_CODE == c8y22) {
                                                                    ListenableFuture listenableFuture = lastMessageQuickReplyDataLoaderImplementation2.A00;
                                                                    if (listenableFuture != null) {
                                                                        listenableFuture.cancel(true);
                                                                    }
                                                                    lastMessageQuickReplyDataLoaderImplementation2.A00 = null;
                                                                    C85303yD c85303yDA03 = C1O9.A02(fbUserSession5).A03(C84793wt.A00(new C64352vo(33)));
                                                                    lastMessageQuickReplyDataLoaderImplementation2.A00 = c85303yDA03;
                                                                    C1E6.A0E(new AOP(fbUserSession5, fbUserSession5, lastMessageQuickReplyDataLoaderImplementation2, message2, message2, immutableList, immutableList), c85303yDA03, (ExecutorService) C273418w.A0D(lastMessageQuickReplyDataLoaderImplementation2.A05));
                                                                }
                                                            }
                                                            c137476cL2.A01(((C183658kb) c0m43.get()).A03(context2, fbUserSession5, message2));
                                                        }
                                                    }
                                                }
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                if (z2) {
                                                    c43961wV.A03();
                                                }
                                            } else {
                                                if (str3.equals("MONTAGE_PILL") && C137496cN.A03(c137496cN)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.montage.quickreplydataloader.montagepill.MontagePillQuickReplyDataLoaderImplementation", "populateQuickReplyData");
                                                    MontagePillQuickReplyDataLoaderImplementation montagePillQuickReplyDataLoaderImplementation = c137496cN.A04;
                                                    if (threadSummary != null) {
                                                        MontageBucketPreview montageBucketPreview = (MontageBucketPreview) arrayList.get(0);
                                                        C57139Sgl c57139Sgl = (C57139Sgl) C273418w.A0D(montagePillQuickReplyDataLoaderImplementation.A02);
                                                        FbUserSession fbUserSession6 = montagePillQuickReplyDataLoaderImplementation.A00;
                                                        C24750yX.A0G(montageBucketPreview, 2);
                                                        C58340TAo c58340TAo = c57139Sgl.A01;
                                                        ImmutableList immutableList3 = threadSummary.A1B;
                                                        UserKey userKey = montageBucketPreview.A06;
                                                        ParticipantInfo participantInfoA01 = C2NJ.A01(userKey, immutableList3);
                                                        if (participantInfoA01 != null) {
                                                            C36611i3 c36611i3 = (C36611i3) C1C7.A02(null, fbUserSession6, 16671);
                                                            ThreadKey threadKey4 = threadSummary.A0i;
                                                            String strA09 = c36611i3.A09(participantInfoA01, threadKey4);
                                                            if (strA09 == null || strA09.length() == 0) {
                                                                quickReplyItem = null;
                                                            } else {
                                                                String string = c58340TAo.A00.getResources().getString(2132031286, strA09);
                                                                C24750yX.A0C(string);
                                                                C8Y3 c8y3 = new C8Y3();
                                                                c8y3.A0B = string;
                                                                c8y3.A04 = threadKey4;
                                                                c8y3.A05 = userKey;
                                                                c8y3.A02 = C8Y2.MONTAGE_CONSUMER_PILL;
                                                                c8y3.A03 = C8Y4.CONVERSATION_STARTER;
                                                                quickReplyItem = new QuickReplyItem(c8y3);
                                                            }
                                                            C145676r5 c145676r5 = c57139Sgl.A02;
                                                            ThreadKey threadKey5 = threadSummary.A0i;
                                                            if (threadKey5 != null) {
                                                                C24750yX.A0C(montageBucketPreview.A04.A0G);
                                                                C27791Ba.A02(c145676r5.A00, 100808);
                                                            }
                                                            ImmutableList immutableListM410of = quickReplyItem == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) quickReplyItem);
                                                            C24750yX.A0F(immutableListM410of);
                                                            if (!immutableListM410of.isEmpty()) {
                                                                long j2 = montageBucketPreview.A03.A00;
                                                                C272118f.A01(68038);
                                                                ((C81053pb) AbstractC272018e.A05(65657)).A01(fbUserSession6, EnumC476227t.A04, j2);
                                                            }
                                                            C137476cL c137476cL3 = montagePillQuickReplyDataLoaderImplementation.A03;
                                                            c137476cL3.A00.A00 = -2L;
                                                            c137476cL3.A01(immutableListM410of.isEmpty() ? C137466cK.A02 : new C137466cK(threadKey5, immutableListM410of));
                                                        }
                                                    }
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, 820237276);
                                                    }
                                                }
                                                if (z2 && (c43961wV = c135096Vf.A03) != null) {
                                                    c43961wV.A03();
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            AbstractC93754aD.A11(j);
                                            throw th2;
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                }
                            }
                            z = false;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                            if (z) {
                            }
                        } else {
                            c1ye.A00();
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                C137456cJ.A00(c137456cJ);
            }
            C02M.A00(735683027);
        } catch (Throwable th3) {
            C02M.A00(-7831416);
            throw th3;
        }
    }
}
