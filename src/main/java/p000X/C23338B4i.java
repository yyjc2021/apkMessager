package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.memberlist.extradata.CommunityTabInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptaintabemptystate.ChatCaptainTabEmptyStateConfigImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinviewconfig.RequestToJoinViewConfigImplementation;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.groups.members.model.EmptyStateDecorImage;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4i */
/* loaded from: classes6.dex */
public final class C23338B4i extends C62082rd implements InterfaceC83863v3, C4AH, InterfaceC36323HNy {
    public static final C27775D3n A0d = new C27775D3n();
    public static final String __redex_internal_original_name = "CommunityMemberFragment";
    public int A00;
    public int A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public LithoView A04;
    public CWA A05;
    public C26188CXe A06;
    public Community A07;
    public CommunityMemberListSource A08;
    public C23116AxS A09;
    public InterfaceC30040E6d A0A;
    public EnumC28011By A0B;
    public ThreadKey A0C;
    public ThreadSummary A0D;
    public InterfaceC30151EAl A0E;
    public ParcelableSecondaryData A0F;
    public String A0H;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0P;
    public C135586Xg A0Q;
    public ImmutableList A0G = C18N.A0c();
    public ArrayList A0I = AnonymousClass001.A0t();
    public boolean A0O = true;
    public boolean A0R = true;
    public List A0J = C17700kr.A00;
    public final Set A0a = AnonymousClass001.A0x();
    public final C273418w A0S = AbstractC22354AkF.A0V(this);
    public final C273418w A0Y = C273518x.A00(83061);
    public final C273418w A0T = C273318u.A00(83066);
    public final C273418w A0V = AbstractC22354AkF.A0S();
    public final C0K4 A0b = AnonymousClass016.A01(C22592AoB.A00(this, 24));
    public final C273418w A0W = C273518x.A00(83064);
    public final C273418w A0U = C273518x.A00(82556);
    public final C273418w A0X = AbstractC165607oQ.A0O();
    public final C273418w A0Z = C273518x.A00(83060);
    public final InterfaceC30071E7i A0c = new C28134DNj(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:342:0x00ee A[Catch: all -> 0x0493, TRY_LEAVE, TryCatch #8 {all -> 0x0493, blocks: (B:300:0x003b, B:302:0x0040, B:328:0x00c6, B:339:0x00e5, B:336:0x00db, B:557:0x048b, B:558:0x048e, B:340:0x00e8, B:342:0x00ee, B:363:0x0192, B:548:0x0473, B:554:0x0480, B:368:0x01a1, B:370:0x01a5, B:402:0x021c, B:399:0x0212, B:403:0x021f, B:405:0x0223, B:546:0x046b, B:407:0x023f, B:409:0x0243, B:443:0x02c6, B:440:0x02bc, B:444:0x02c9, B:446:0x02cd, B:448:0x02e7, B:451:0x02f1, B:453:0x02f5, B:485:0x036c, B:482:0x0362, B:486:0x036f, B:488:0x0373, B:490:0x038d, B:493:0x0397, B:495:0x039b, B:511:0x03e6, B:522:0x0405, B:519:0x03f8, B:523:0x0408, B:525:0x040c, B:543:0x0462, B:454:0x0305, B:456:0x0309, B:458:0x030f, B:466:0x0329, B:470:0x0337, B:472:0x033d, B:474:0x0348, B:476:0x0358, B:477:0x035a, B:459:0x0314, B:461:0x031a, B:463:0x031e, B:464:0x0323, B:479:0x035e, B:480:0x0360, B:371:0x01b5, B:373:0x01b9, B:375:0x01bf, B:383:0x01d9, B:387:0x01e7, B:389:0x01ed, B:391:0x01f8, B:393:0x0208, B:394:0x020a, B:376:0x01c4, B:378:0x01ca, B:380:0x01ce, B:381:0x01d3, B:396:0x020e, B:397:0x0210, B:496:0x03ab, B:498:0x03af, B:500:0x03b5, B:508:0x03cf, B:510:0x03d5, B:513:0x03ec, B:514:0x03f0, B:501:0x03ba, B:503:0x03c0, B:505:0x03c4, B:506:0x03c9, B:516:0x03f4, B:517:0x03f6, B:303:0x004c, B:305:0x0050, B:307:0x0056, B:315:0x0070, B:317:0x0074, B:319:0x007d, B:321:0x0087, B:323:0x008b, B:325:0x0091, B:327:0x0099, B:330:0x00cd, B:331:0x00d1, B:329:0x00ca, B:308:0x005b, B:310:0x0061, B:312:0x0065, B:313:0x006a, B:333:0x00d5, B:334:0x00d9, B:410:0x0253, B:412:0x0257, B:414:0x025d, B:422:0x0277, B:426:0x0285, B:428:0x028b, B:430:0x0296, B:432:0x02a6, B:434:0x02b2, B:435:0x02b4, B:415:0x0262, B:417:0x0268, B:419:0x026c, B:420:0x0271, B:437:0x02b8, B:438:0x02ba, B:343:0x00f6, B:345:0x00fd, B:346:0x0101, B:348:0x010b, B:349:0x0111, B:351:0x0117, B:352:0x011b, B:354:0x014b, B:359:0x016c, B:361:0x017b, B:362:0x0182, B:366:0x019c, B:367:0x01a0, B:552:0x047e, B:406:0x022b, B:447:0x02d5, B:489:0x037b, B:526:0x0414, B:528:0x041a, B:530:0x0428, B:542:0x0457, B:534:0x0434, B:536:0x0438), top: B:576:0x003b, inners: #0, #5, #9, #10, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x01a1 A[Catch: all -> 0x0493, TRY_ENTER, TryCatch #8 {all -> 0x0493, blocks: (B:300:0x003b, B:302:0x0040, B:328:0x00c6, B:339:0x00e5, B:336:0x00db, B:557:0x048b, B:558:0x048e, B:340:0x00e8, B:342:0x00ee, B:363:0x0192, B:548:0x0473, B:554:0x0480, B:368:0x01a1, B:370:0x01a5, B:402:0x021c, B:399:0x0212, B:403:0x021f, B:405:0x0223, B:546:0x046b, B:407:0x023f, B:409:0x0243, B:443:0x02c6, B:440:0x02bc, B:444:0x02c9, B:446:0x02cd, B:448:0x02e7, B:451:0x02f1, B:453:0x02f5, B:485:0x036c, B:482:0x0362, B:486:0x036f, B:488:0x0373, B:490:0x038d, B:493:0x0397, B:495:0x039b, B:511:0x03e6, B:522:0x0405, B:519:0x03f8, B:523:0x0408, B:525:0x040c, B:543:0x0462, B:454:0x0305, B:456:0x0309, B:458:0x030f, B:466:0x0329, B:470:0x0337, B:472:0x033d, B:474:0x0348, B:476:0x0358, B:477:0x035a, B:459:0x0314, B:461:0x031a, B:463:0x031e, B:464:0x0323, B:479:0x035e, B:480:0x0360, B:371:0x01b5, B:373:0x01b9, B:375:0x01bf, B:383:0x01d9, B:387:0x01e7, B:389:0x01ed, B:391:0x01f8, B:393:0x0208, B:394:0x020a, B:376:0x01c4, B:378:0x01ca, B:380:0x01ce, B:381:0x01d3, B:396:0x020e, B:397:0x0210, B:496:0x03ab, B:498:0x03af, B:500:0x03b5, B:508:0x03cf, B:510:0x03d5, B:513:0x03ec, B:514:0x03f0, B:501:0x03ba, B:503:0x03c0, B:505:0x03c4, B:506:0x03c9, B:516:0x03f4, B:517:0x03f6, B:303:0x004c, B:305:0x0050, B:307:0x0056, B:315:0x0070, B:317:0x0074, B:319:0x007d, B:321:0x0087, B:323:0x008b, B:325:0x0091, B:327:0x0099, B:330:0x00cd, B:331:0x00d1, B:329:0x00ca, B:308:0x005b, B:310:0x0061, B:312:0x0065, B:313:0x006a, B:333:0x00d5, B:334:0x00d9, B:410:0x0253, B:412:0x0257, B:414:0x025d, B:422:0x0277, B:426:0x0285, B:428:0x028b, B:430:0x0296, B:432:0x02a6, B:434:0x02b2, B:435:0x02b4, B:415:0x0262, B:417:0x0268, B:419:0x026c, B:420:0x0271, B:437:0x02b8, B:438:0x02ba, B:343:0x00f6, B:345:0x00fd, B:346:0x0101, B:348:0x010b, B:349:0x0111, B:351:0x0117, B:352:0x011b, B:354:0x014b, B:359:0x016c, B:361:0x017b, B:362:0x0182, B:366:0x019c, B:367:0x01a0, B:552:0x047e, B:406:0x022b, B:447:0x02d5, B:489:0x037b, B:526:0x0414, B:528:0x041a, B:530:0x0428, B:542:0x0457, B:534:0x0434, B:536:0x0438), top: B:576:0x003b, inners: #0, #5, #9, #10, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x046a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC30040E6d A01(C23338B4i c23338B4i) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        int i2;
        long j2;
        String str;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        CommunityExtraData communityExtraDataA0a;
        Boolean boolBZU2;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        CommunityExtraData communityExtraDataA0a2;
        Boolean boolBZU3;
        boolean zA004;
        Boolean bool4;
        Object obj6;
        CommunityExtraData communityExtraDataA0a3;
        Boolean boolBZU4;
        C23965BVe c23965BVe;
        C23965BVe c23965BVe2;
        String str2;
        Long l;
        boolean zA005;
        Boolean bool5;
        Object obj7;
        ParcelableSecondaryData parcelableSecondaryData;
        CommunityTabInfo communityTabInfo;
        List list;
        Boolean boolBZU5;
        Context contextRequireContext = c23338B4i.requireContext();
        FbUserSession fbUserSession = c23338B4i.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C26718CiR c26718CiR = (C26718CiR) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistconfig_MemberListConfigInterfaceSpec", "All", new Object[]{contextRequireContext, fbUserSession, c23338B4i.A08, c23338B4i.A0F, c23338B4i.getParentFragmentManager()});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CW9 cw9 = c26718CiR.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = cw9.A07;
        c1ye.A05("messaging.groups.memberlistconfig.MemberListConfigInterfaceSpec", "getEmptyStateConfig");
        try {
            if (cw9.A09 != null) {
                obj = cw9.A09;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                return c23965BVe;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = cw9.A07;
            c1ye2.A02("messaging.communitymessaging.chatcaptain.chatcaptaintabemptystate.ChatCaptainTabEmptyStateConfigImplementation");
            try {
                try {
                    C4H2 c4h2 = cw9.A03;
                    if (c4h2 == null || (boolBZU5 = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch")) == null) {
                        int i3 = C1Y5.A00;
                        zA005 = (AbstractC180978fL.A00 != i3 || (bool5 = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye2, atomicIntegerA15, i3) : bool5.booleanValue();
                    } else {
                        zA005 = boolBZU5.booleanValue();
                    }
                    if (!zA005 || (parcelableSecondaryData = cw9.A08) == null || ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null) == null || (communityTabInfo = (CommunityTabInfo) ParcelableSecondaryData.A01(parcelableSecondaryData, null, "community_tab_info_extra")) == null || (list = communityTabInfo.A01) == null || list.size() != 1 || list.get(0) != CL8.A04) {
                        obj7 = C1Y5.A03;
                    } else {
                        Context context = cw9.A00;
                        FbUserSession fbUserSession2 = cw9.A02;
                        C0X0 c0x0 = cw9.A01;
                        AbstractC93764aE.A0j(1, context, fbUserSession2, c0x0);
                        ChatCaptainTabEmptyStateConfigImplementation chatCaptainTabEmptyStateConfigImplementation = new ChatCaptainTabEmptyStateConfigImplementation();
                        chatCaptainTabEmptyStateConfigImplementation.A00 = context;
                        chatCaptainTabEmptyStateConfigImplementation.A02 = fbUserSession2;
                        chatCaptainTabEmptyStateConfigImplementation.A01 = c0x0;
                        chatCaptainTabEmptyStateConfigImplementation.A05 = parcelableSecondaryData;
                        chatCaptainTabEmptyStateConfigImplementation.A03 = C273518x.A00(82693);
                        chatCaptainTabEmptyStateConfigImplementation.A04 = AbstractC22354AkF.A0S();
                        chatCaptainTabEmptyStateConfigImplementation.A06 = C22592AoB.A00(chatCaptainTabEmptyStateConfigImplementation, 40);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        cw9.A04 = chatCaptainTabEmptyStateConfigImplementation;
                        obj7 = C1Y5.A02;
                    }
                    cw9.A09 = obj7;
                    C18P.A17(c1ye2);
                    obj = cw9.A09;
                    obj2 = C1Y5.A03;
                    try {
                        try {
                            if (obj == obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.chatcaptain.chatcaptaintabemptystate.ChatCaptainTabEmptyStateConfigImplementation", "getEmptyStateConfig");
                                ChatCaptainTabEmptyStateConfigImplementation chatCaptainTabEmptyStateConfigImplementation2 = cw9.A04;
                                ParcelableSecondaryData parcelableSecondaryData2 = chatCaptainTabEmptyStateConfigImplementation2.A05;
                                Integer num = null;
                                CommunityExtraData communityExtraDataA0a4 = parcelableSecondaryData2 != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData2) : null;
                                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(chatCaptainTabEmptyStateConfigImplementation2.A04);
                                FbUserSession fbUserSession3 = chatCaptainTabEmptyStateConfigImplementation2.A02;
                                String strValueOf = String.valueOf(communityExtraDataA0a4 != null ? Long.valueOf(communityExtraDataA0a4.A00) : null);
                                if (communityExtraDataA0a4 != null) {
                                    str2 = communityExtraDataA0a4.A07;
                                    l = communityExtraDataA0a4.A05;
                                } else {
                                    str2 = null;
                                    l = null;
                                }
                                c22724AqUA0S.A02(new CommunityMessagingLoggerModel(null, Pj8.A0T, strValueOf, str2, String.valueOf(l), null, null, "no_chat_hosts_list", "no_chat_hosts_rendered", null, null, null));
                                C24750yX.A0G(fbUserSession3, 1);
                                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession3, 67855);
                                C26790Cjb c26790Cjb = (C26790Cjb) C273418w.A0D(chatCaptainTabEmptyStateConfigImplementation2.A03);
                                if (communityExtraDataA0a4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (AbstractC22360AkL.A0g(c26790Cjb.A00.A00, Long.parseLong(communityExtraDataA0a4.A07)).Ac4(108367870328569861L) && ((C52712Wn) c29931LmA0L.get()).A00(2, communityExtraDataA0a4.A00)) {
                                    num = 2132024421;
                                }
                                C23965BVe c23965BVe3 = new C23965BVe(null, num, chatCaptainTabEmptyStateConfigImplementation2.A06, 2132020426, 2132020425);
                                j2 = c1ye.A00;
                                c23965BVe = c23965BVe3;
                                if (Systrace.A0F(j2)) {
                                    c23965BVe2 = c23965BVe3;
                                    C0CT.A00(j2, 820237276);
                                    c23965BVe = c23965BVe2;
                                }
                            } else {
                                if (cw9.A0A == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye3 = cw9.A07;
                                    String strA00 = AbstractC165597oP.A00(17);
                                    c1ye3.A02("messaging.communitymessaging.memberrequest.adminviewconfig.AdminViewConfigImplementation");
                                    try {
                                        try {
                                            C4H2 c4h22 = cw9.A03;
                                            if (c4h22 == null || (boolBZU4 = c4h22.BZU(strA00)) == null) {
                                                int i4 = C1Y5.A00;
                                                zA004 = (AbstractC26684Chs.A00 != i4 || (bool4 = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye3, atomicIntegerA15, i4) : bool4.booleanValue();
                                            } else {
                                                zA004 = boolBZU4.booleanValue();
                                            }
                                            if (zA004) {
                                                FbUserSession fbUserSession4 = cw9.A02;
                                                CommunityMemberListSource communityMemberListSource = cw9.A06;
                                                ParcelableSecondaryData parcelableSecondaryData3 = cw9.A08;
                                                C24750yX.A0G(fbUserSession4, 1);
                                                if (parcelableSecondaryData3 != null && (communityExtraDataA0a3 = AbstractC22358AkJ.A0a(parcelableSecondaryData3)) != null) {
                                                    C29931Lm c29931LmA0L2 = AbstractC93734aB.A0L(fbUserSession4, 67855);
                                                    if (communityMemberListSource == CommunityMemberListSource.A0K && ((C52712Wn) c29931LmA0L2.get()).A00(48, communityExtraDataA0a3.A00)) {
                                                        obj6 = C1Y5.A02;
                                                    }
                                                    cw9.A0A = obj6;
                                                    C18P.A17(c1ye3);
                                                }
                                            }
                                            obj6 = obj2;
                                            cw9.A0A = obj6;
                                            C18P.A17(c1ye3);
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye3.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        cw9.A0A = obj2;
                                        throw e;
                                    }
                                }
                                if (cw9.A0A != obj2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.memberrequest.adminviewconfig.AdminViewConfigImplementation", "getEmptyStateConfig");
                                    C23964BVd c23964BVd = new C23964BVd();
                                    c23964BVd.A01 = 2132018117;
                                    c23964BVd.A00 = 2132018116;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    j2 = c1ye.A00;
                                    c23965BVe2 = c23964BVd;
                                    c23965BVe = c23964BVd;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                        c23965BVe = c23965BVe2;
                                    }
                                } else {
                                    if (cw9.A0C == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye4 = cw9.A07;
                                        String strA002 = AbstractC165597oP.A00(17);
                                        c1ye4.A02("messaging.communitymessaging.memberrequest.moderatorviewconfig.ModeratorViewConfigImplementation");
                                        try {
                                            try {
                                                C4H2 c4h23 = cw9.A03;
                                                if (c4h23 == null || (boolBZU3 = c4h23.BZU(strA002)) == null) {
                                                    int i5 = C1Y5.A00;
                                                    zA003 = (AbstractC26684Chs.A00 != i5 || (bool3 = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye4, atomicIntegerA15, i5) : bool3.booleanValue();
                                                } else {
                                                    zA003 = boolBZU3.booleanValue();
                                                }
                                                if (zA003) {
                                                    FbUserSession fbUserSession5 = cw9.A02;
                                                    CommunityMemberListSource communityMemberListSource2 = cw9.A06;
                                                    ParcelableSecondaryData parcelableSecondaryData4 = cw9.A08;
                                                    C24750yX.A0G(fbUserSession5, 1);
                                                    if (parcelableSecondaryData4 != null && (communityExtraDataA0a2 = AbstractC22358AkJ.A0a(parcelableSecondaryData4)) != null) {
                                                        C29931Lm c29931LmA0L3 = AbstractC93734aB.A0L(fbUserSession5, 67855);
                                                        if (communityMemberListSource2 == CommunityMemberListSource.A0K) {
                                                            C52712Wn c52712Wn = (C52712Wn) c29931LmA0L3.get();
                                                            long j3 = communityExtraDataA0a2.A00;
                                                            if (!c52712Wn.A00(48, j3) && ((C52712Wn) c29931LmA0L3.get()).A00(1, j3)) {
                                                                obj5 = C1Y5.A02;
                                                            }
                                                            cw9.A0C = obj5;
                                                            C18P.A17(c1ye4);
                                                        }
                                                    }
                                                }
                                                obj5 = obj2;
                                                cw9.A0C = obj5;
                                                C18P.A17(c1ye4);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j = c1ye4.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } catch (Exception e2) {
                                            cw9.A0C = obj2;
                                            throw e2;
                                        }
                                    }
                                    if (cw9.A0C != obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.memberrequest.moderatorviewconfig.ModeratorViewConfigImplementation", "getEmptyStateConfig");
                                        C23965BVe c23965BVe4 = new C23965BVe(new EmptyStateDecorImage(), null, null, 2132026963, 2132026962);
                                        j2 = c1ye.A00;
                                        c23965BVe = c23965BVe4;
                                        if (Systrace.A0F(j2)) {
                                            c23965BVe2 = c23965BVe4;
                                            C0CT.A00(j2, 820237276);
                                            c23965BVe = c23965BVe2;
                                        }
                                    } else {
                                        if (cw9.A0B == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye5 = cw9.A07;
                                            String strA003 = AbstractC165597oP.A00(17);
                                            c1ye5.A02("messaging.communitymessaging.memberrequest.memberviewconfig.MemberViewConfigImplementation");
                                            try {
                                                try {
                                                    C4H2 c4h24 = cw9.A03;
                                                    if (c4h24 == null || (boolBZU2 = c4h24.BZU(strA003)) == null) {
                                                        int i6 = C1Y5.A00;
                                                        zA002 = (AbstractC26684Chs.A00 != i6 || (bool2 = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye5, atomicIntegerA15, i6) : bool2.booleanValue();
                                                    } else {
                                                        zA002 = boolBZU2.booleanValue();
                                                    }
                                                    if (zA002) {
                                                        FbUserSession fbUserSession6 = cw9.A02;
                                                        CommunityMemberListSource communityMemberListSource3 = cw9.A06;
                                                        ParcelableSecondaryData parcelableSecondaryData5 = cw9.A08;
                                                        C24750yX.A0G(fbUserSession6, 1);
                                                        if (parcelableSecondaryData5 != null && (communityExtraDataA0a = AbstractC22358AkJ.A0a(parcelableSecondaryData5)) != null) {
                                                            C29931Lm c29931LmA0L4 = AbstractC93734aB.A0L(fbUserSession6, 67855);
                                                            if (communityMemberListSource3 == CommunityMemberListSource.A0K && !((C52712Wn) c29931LmA0L4.get()).A00(48, communityExtraDataA0a.A00)) {
                                                                obj4 = C1Y5.A02;
                                                            }
                                                            cw9.A0B = obj4;
                                                            C18P.A17(c1ye5);
                                                        }
                                                    }
                                                    obj4 = obj2;
                                                    cw9.A0B = obj4;
                                                    C18P.A17(c1ye5);
                                                } catch (Exception e3) {
                                                    cw9.A0B = obj2;
                                                    throw e3;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = c1ye5.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (cw9.A0B != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.memberrequest.memberviewconfig.MemberViewConfigImplementation", "getEmptyStateConfig");
                                            C23965BVe c23965BVe5 = new C23965BVe(new EmptyStateDecorImage(), null, null, 2132025493, 2132025492);
                                            j2 = c1ye.A00;
                                            c23965BVe = c23965BVe5;
                                            if (Systrace.A0F(j2)) {
                                                c23965BVe2 = c23965BVe5;
                                                C0CT.A00(j2, 820237276);
                                                c23965BVe = c23965BVe2;
                                            }
                                        } else {
                                            if (cw9.A0D == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye6 = cw9.A07;
                                                String strA004 = AbstractC165597oP.A00(32);
                                                c1ye6.A02("messaging.communitymessaging.requesttojoin.requesttojoinviewconfig.RequestToJoinViewConfigImplementation");
                                                try {
                                                    try {
                                                        C4H2 c4h25 = cw9.A03;
                                                        if (c4h25 == null || (boolBZU = c4h25.BZU(strA004)) == null) {
                                                            int i7 = C1Y5.A00;
                                                            zA00 = (AbstractC26686Chu.A00 != i7 || (bool = AbstractC26686Chu.A01) == null) ? AbstractC26686Chu.A00(c1ye6, atomicIntegerA15, i7) : bool.booleanValue();
                                                        } else {
                                                            zA00 = boolBZU.booleanValue();
                                                        }
                                                        if (zA00 && cw9.A06 == CommunityMemberListSource.A0L) {
                                                            ParcelableSecondaryData parcelableSecondaryData6 = cw9.A08;
                                                            FbUserSession fbUserSession7 = cw9.A02;
                                                            C24750yX.A0G(fbUserSession7, 2);
                                                            RequestToJoinViewConfigImplementation requestToJoinViewConfigImplementation = new RequestToJoinViewConfigImplementation();
                                                            requestToJoinViewConfigImplementation.A01 = parcelableSecondaryData6;
                                                            requestToJoinViewConfigImplementation.A00 = fbUserSession7;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            cw9.A05 = requestToJoinViewConfigImplementation;
                                                            obj3 = C1Y5.A02;
                                                        } else {
                                                            obj3 = obj2;
                                                        }
                                                        cw9.A0D = obj3;
                                                        C18P.A17(c1ye6);
                                                    } finally {
                                                        th = th;
                                                        j = c1ye6.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e4) {
                                                    cw9.A0D = obj2;
                                                    throw e4;
                                                }
                                            }
                                            if (cw9.A0D == obj2) {
                                                return null;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.requesttojoin.requesttojoinviewconfig.RequestToJoinViewConfigImplementation", "getEmptyStateConfig");
                                            RequestToJoinViewConfigImplementation requestToJoinViewConfigImplementation2 = cw9.A05;
                                            ParcelableSecondaryData parcelableSecondaryData7 = requestToJoinViewConfigImplementation2.A01;
                                            if (parcelableSecondaryData7 != null) {
                                                CommunityExtraData communityExtraDataA0a5 = AbstractC22358AkJ.A0a(parcelableSecondaryData7);
                                                RequestToJoinChatInfo requestToJoinChatInfo = (RequestToJoinChatInfo) ParcelableSecondaryData.A01(parcelableSecondaryData7, RequestToJoinChatInfo.class, null);
                                                if (requestToJoinChatInfo == null) {
                                                    C23965BVe c23965BVe6 = new C23965BVe(null, null, null, i2, 2132031684);
                                                    j2 = c1ye.A00;
                                                    c23965BVe = c23965BVe6;
                                                    if (Systrace.A0F(j2)) {
                                                        c23965BVe2 = c23965BVe6;
                                                        C0CT.A00(j2, 820237276);
                                                        c23965BVe = c23965BVe2;
                                                    }
                                                } else {
                                                    int iOrdinal = requestToJoinChatInfo.A00.ordinal();
                                                    if (iOrdinal == 0) {
                                                        if (communityExtraDataA0a5 != null && (str = communityExtraDataA0a5.A07) != null) {
                                                            i2 = ((C27618Cyj) C272118f.A01(83061)).A00(requestToJoinViewConfigImplementation2.A00, Long.parseLong(str)) ? 2132031676 : 2132031685;
                                                        }
                                                    } else if (iOrdinal != 1) {
                                                    }
                                                    C23965BVe c23965BVe62 = new C23965BVe(null, null, null, i2, 2132031684);
                                                    j2 = c1ye.A00;
                                                    c23965BVe = c23965BVe62;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return c23965BVe;
                        } catch (Throwable th4) {
                            th = th4;
                            if (!zA0F) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e5) {
                        throw e5;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                    C0CT.A00(j, i);
                    throw th;
                }
            } catch (Exception e6) {
                cw9.A09 = C1Y5.A03;
                throw e6;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public static final List A02(C23338B4i c23338B4i) {
        CL8 cl8;
        if (!c23338B4i.A0K) {
            int i = c23338B4i.A01;
            if (i == 2) {
                cl8 = CL8.A04;
            } else if (i != 1) {
                cl8 = CL8.A03;
            } else if (!(!c23338B4i.A0L)) {
                cl8 = CL8.A02;
            }
            return C24750yX.A07(cl8);
        }
        return AbstractC16250gj.A1H(CL8.A02, CL8.A05);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x005f, code lost:
    
        if (r1.A01(r0, r2) == true) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C23338B4i c23338B4i) {
        C23116AxS c23116AxS;
        String str;
        ThreadSummary threadSummary;
        RequestToJoinChatInfo requestToJoinChatInfo;
        c23338B4i.A0G = ImmutableList.m410of();
        RequestToJoinVersion requestToJoinVersion = null;
        if (c23338B4i.A08 == CommunityMemberListSource.A0L) {
            FbUserSession fbUserSession = c23338B4i.A02;
            str = "fbUserSession";
            if (fbUserSession != null) {
                CY6 cy6 = (CY6) C1C7.A02(null, fbUserSession, 83062);
                ParcelableSecondaryData parcelableSecondaryData = c23338B4i.A0F;
                if (parcelableSecondaryData != null && (requestToJoinChatInfo = (RequestToJoinChatInfo) ParcelableSecondaryData.A01(parcelableSecondaryData, RequestToJoinChatInfo.class, null)) != null) {
                    requestToJoinVersion = requestToJoinChatInfo.A00;
                }
                boolean zA1W = C18O.A1W(requestToJoinVersion, RequestToJoinVersion.A04);
                ThreadSummary threadSummary2 = c23338B4i.A0D;
                if (threadSummary2 == null || cy6.A01(threadSummary2)) {
                    if (!zA1W || (threadSummary = c23338B4i.A0D) == null) {
                        EnumC28011By enumC28011By = c23338B4i.A0B;
                        if (enumC28011By == null) {
                            str = "folderName";
                        } else {
                            if (enumC28011By == EnumC28011By.A0E) {
                                C23116AxS c23116AxS2 = c23338B4i.A09;
                                if (c23116AxS2 != null) {
                                    ThreadKey threadKey = c23338B4i.A0C;
                                    if (threadKey != null) {
                                        BTQ btq = new BTQ(threadKey, A02(c23338B4i), c23338B4i.A0K ? C24750yX.A07(AbstractC93734aB.A10()) : C17700kr.A00);
                                        CommunityMemberListSource communityMemberListSource = c23338B4i.A08;
                                        if (communityMemberListSource == null) {
                                            communityMemberListSource = CommunityMemberListSource.A0M;
                                        }
                                        c23116AxS2.A03(btq, null, null, communityMemberListSource.value, false);
                                    }
                                    str = "threadKey";
                                }
                                c23116AxS = c23338B4i.A09;
                                if (c23116AxS == null) {
                                    c23116AxS.A02();
                                    return;
                                }
                                return;
                            }
                            boolean z = c23338B4i.A0L;
                            C23116AxS c23116AxS3 = c23338B4i.A09;
                            if (z) {
                                if (c23116AxS3 != null) {
                                    ThreadKey threadKey2 = c23338B4i.A0C;
                                    if (threadKey2 != null) {
                                        BTQ btq2 = new BTQ(threadKey2, A02(c23338B4i), 4);
                                        CommunityMemberListSource communityMemberListSource2 = c23338B4i.A08;
                                        if (communityMemberListSource2 == null) {
                                            communityMemberListSource2 = CommunityMemberListSource.A0I;
                                        }
                                        c23116AxS3.A03(btq2, null, null, communityMemberListSource2.value, false);
                                    }
                                    str = "threadKey";
                                }
                            } else if (c23116AxS3 != null) {
                                BTQ btq3 = new BTQ((ThreadKey) null, A02(c23338B4i), 5);
                                CommunityMemberListSource communityMemberListSource3 = c23338B4i.A08;
                                if (communityMemberListSource3 == null) {
                                    communityMemberListSource3 = CommunityMemberListSource.A0I;
                                }
                                c23116AxS3.A03(btq3, null, null, communityMemberListSource3.value, false);
                            }
                            c23116AxS = c23338B4i.A09;
                            if (c23116AxS == null) {
                            }
                        }
                    } else {
                        long j = threadSummary.A06;
                        C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(c23338B4i.A0Y);
                        FbUserSession fbUserSession2 = c23338B4i.A02;
                        if (fbUserSession2 != null) {
                        }
                    }
                }
                c23338B4i.A0A = A01(c23338B4i);
                A05(c23338B4i);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(C23338B4i c23338B4i) {
        int i;
        InterfaceC30151EAl interfaceC30151EAl = c23338B4i.A0E;
        if (interfaceC30151EAl != null) {
            Context contextRequireContext = c23338B4i.requireContext();
            if (c23338B4i.A0K) {
                i = 2132034319;
            } else {
                i = 2132020429;
                if (c23338B4i.A08 == CommunityMemberListSource.A0L) {
                    i = 2132020427;
                }
            }
            String strA0t = C18N.A0t(contextRequireContext, i);
            String str = null;
            if (c23338B4i.A08 == CommunityMemberListSource.A0L && c23338B4i.A0D != null) {
                C273418w.A0G(c23338B4i.A0Y);
                if (c23338B4i.A02 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                if (C18N.A1X(C1CO.A08(), 36320489723150772L)) {
                    ThreadSummary threadSummary = c23338B4i.A0D;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    str = threadSummary.A1s;
                }
            }
            interfaceC30151EAl.CrB(strA0t, str);
        }
    }

    public static final void A05(C23338B4i c23338B4i) {
        String str;
        if (c23338B4i.A04 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(c23338B4i.A0G);
            while (c4ggA0e.hasNext()) {
                Member member = (Member) C18N.A0o(c4ggA0e);
                C273418w.A0G(c23338B4i.A0U);
                if (c23338B4i.A02 == null) {
                    str = "fbUserSession";
                } else {
                    User userA00 = D0K.A00(member, 50);
                    C28908Dij c28908Dij = C28565Dct.A0B;
                    String str2 = member.A0F;
                    C2MG c2mg = member.A0K ? C2MG.A05 : C2MG.A04;
                    ThreadKey threadKey = c23338B4i.A0C;
                    if (threadKey == null) {
                        str = "threadKey";
                    } else {
                        arrayListA0t.add(new C28565Dct(threadKey, c2mg, userA00, AbstractC26348Cc0.A00(member), str2, member.A0C, member.A0D, member.A01, member.A0Q, member.A0M, member.A0R));
                    }
                }
            }
            c23338B4i.A0I = arrayListA0t;
            A08(c23338B4i, arrayListA0t);
            AbstractC22359AkK.A0m().markerEnd(231286113, (short) 2);
            return;
        }
        str = "lithoView";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C23338B4i c23338B4i, long j) {
        C23116AxS c23116AxS;
        FbUserSession fbUserSession;
        String str = "fbUserSession";
        if (c23338B4i.A0H == null) {
            c23338B4i.A0H = C18O.A0e();
            C27745D2g c27745D2g = (C27745D2g) C273418w.A0D(c23338B4i.A0T);
            if (c23338B4i.A02 != null) {
                Integer num = C0RG.A00;
                ThreadKey threadKey = c23338B4i.A0C;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    Long lA0j = AbstractC165617oR.A0j(threadKey);
                    CommunityExtraData communityExtraDataA1X = c23338B4i.A1X();
                    String str2 = c23338B4i.A0H;
                    int i = c23338B4i.A01;
                    EnumC28011By enumC28011By = c23338B4i.A0B;
                    if (enumC28011By == null) {
                        str = "folderName";
                    } else {
                        C27745D2g.A00(c27745D2g, communityExtraDataA1X, enumC28011By, num, lA0j, str2, i);
                        HTL htlA0H = AbstractC22355AkG.A0H(488);
                        c23116AxS = c23338B4i.A09;
                        if (c23116AxS != null) {
                            c23116AxS.removeObservers(c23338B4i);
                        }
                        Context contextRequireContext = c23338B4i.requireContext();
                        fbUserSession = c23338B4i.A02;
                        if (fbUserSession != null) {
                            C23116AxS c23116AxSA0N = htlA0H.A0N(contextRequireContext, fbUserSession, j);
                            c23338B4i.A09 = c23116AxSA0N;
                            DGL.A00(c23338B4i, c23116AxSA0N, C29968E3j.A00(c23338B4i, 48), 28);
                            return;
                        }
                    }
                }
            }
        } else {
            HTL htlA0H2 = AbstractC22355AkG.A0H(488);
            c23116AxS = c23338B4i.A09;
            if (c23116AxS != null) {
            }
            Context contextRequireContext2 = c23338B4i.requireContext();
            fbUserSession = c23338B4i.A02;
            if (fbUserSession != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A07(C23338B4i c23338B4i, Integer num) {
        String str;
        Long lA0c;
        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c23338B4i.A0W);
        String str2 = c23338B4i.A0H;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        CommunityExtraData communityExtraDataA1X = c23338B4i.A1X();
        if (communityExtraDataA1X == null || (str = communityExtraDataA1X.A07) == null || (lA0c = C18O.A0c(str)) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = c23338B4i.A0C;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        Long lA0j = AbstractC165617oR.A0j(threadKey);
        C24750yX.A0G(num, 3);
        c34441GSb.A05 = str2;
        c34441GSb.A02 = lA0c;
        c34441GSb.A03 = lA0j;
        c34441GSb.A06 = false;
        c34441GSb.A00 = C34441GSb.A00(c34441GSb, num);
        c34441GSb.A01 = num;
        c34441GSb.A04 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0362 A[PHI: r25
      0x0362: PHI (r25v1 java.lang.String) = 
      (r25v0 java.lang.String)
      (r25v0 java.lang.String)
      (r25v0 java.lang.String)
      (r25v2 java.lang.String)
      (r25v2 java.lang.String)
     binds: [B:151:0x006d, B:153:0x0077, B:155:0x0089, B:269:0x0357, B:245:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C23338B4i c23338B4i, ArrayList arrayList) {
        CommunityExtraData communityExtraDataA1X;
        int i;
        boolean zA00;
        C17700kr c17700krA1H;
        ThreadKey threadKey;
        HashMap mapA0w;
        String str;
        String str2;
        LithoView lithoView = c23338B4i.A04;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
        } else {
            C41681s6 c41681s6 = lithoView.A0A;
            DSZ dsz = new DSZ(c23338B4i, arrayList, 4);
            C28127DNc c28127DNc = new C28127DNc(c23338B4i);
            C22862Asu c22862Asu = new C22862Asu(c23338B4i, 4);
            C26807Cjs c26807Cjs = new C26807Cjs(c23338B4i);
            C134896Ul c134896Ul = (C134896Ul) AbstractC165617oR.A0l(c23338B4i, 67068);
            C28225DQx c28225DQx = new C28225DQx(c23338B4i, 0);
            C0X0 c0x0 = c23338B4i.mFragmentManager;
            c134896Ul.A04 = null;
            c134896Ul.A03 = c28225DQx;
            c134896Ul.A00 = c0x0;
            c134896Ul.A05 = null;
            EnumC28011By enumC28011By = c23338B4i.A0B;
            String str3 = "folderName";
            if (enumC28011By != null) {
                c134896Ul.A01 = enumC28011By;
                C135586Xg c135586Xg = c23338B4i.A0Q;
                if (c135586Xg != null) {
                    C6Xc c6Xc = c135586Xg.A01;
                    c6Xc.A06("community_member_list");
                    c6Xc.A03(new C28040DJl());
                }
                FbUserSession fbUserSession = c23338B4i.A02;
                String str4 = "fbUserSession";
                if (fbUserSession != null) {
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 83062);
                    FbUserSession fbUserSession2 = c23338B4i.A02;
                    if (fbUserSession2 != null) {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23338B4i.A0S);
                        boolean z = c23338B4i.A0R;
                        FbUserSession fbUserSession3 = c23338B4i.A02;
                        if (fbUserSession3 != null) {
                            C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession3, 67855);
                            CommunityExtraData communityExtraDataA1X2 = c23338B4i.A1X();
                            Long lValueOf = communityExtraDataA1X2 != null ? Long.valueOf(communityExtraDataA1X2.A00) : null;
                            CommunityMemberListSource communityMemberListSource = c23338B4i.A08;
                            boolean z2 = false;
                            if ((communityMemberListSource == null || communityMemberListSource.value != CommunityMemberListSource.A02.value) && ((communityMemberListSource == null || ((i = communityMemberListSource.value) != CommunityMemberListSource.A0K.value && i != CommunityMemberListSource.A0L.value)) && lValueOf != null && (communityExtraDataA1X = c23338B4i.A1X()) != null && C18O.A1Y(communityExtraDataA1X.A03, false) && ((C52712Wn) C273418w.A0D(c273418wA022)).A00(45, lValueOf.longValue()))) {
                                z2 = true;
                            }
                            ThreadKey threadKey2 = c23338B4i.A0C;
                            if (threadKey2 != null) {
                                InterfaceC875145m interfaceC875145m = c23338B4i.A03;
                                if (interfaceC875145m == null) {
                                    str3 = "contentViewManager";
                                } else {
                                    int i2 = c23338B4i.A01;
                                    boolean z3 = c23338B4i.A0O;
                                    boolean z4 = !c23338B4i.A09();
                                    EnumC28011By enumC28011By2 = c23338B4i.A0B;
                                    if (enumC28011By2 != null) {
                                        DQ1 dq1 = new DQ1(c23338B4i, enumC28011By2 == EnumC28011By.A0F ? C0RG.A01 : C0RG.A0C);
                                        CommunityMemberListSource communityMemberListSource2 = c23338B4i.A08;
                                        Integer numValueOf = communityMemberListSource2 != null ? Integer.valueOf(communityMemberListSource2.value) : null;
                                        int i3 = CommunityMemberListSource.A0K.value;
                                        if (numValueOf == null || numValueOf.intValue() != i3) {
                                            int i4 = CommunityMemberListSource.A0L.value;
                                            if (numValueOf == null || numValueOf.intValue() != i4) {
                                                int i5 = CommunityMemberListSource.A02.value;
                                                if ((numValueOf != null && numValueOf.intValue() == i5) || c23338B4i.A0K) {
                                                    c17700krA1H = C17700kr.A00;
                                                } else if (A0A(c23338B4i)) {
                                                    c17700krA1H = AbstractC16250gj.A1H(2132020519, 2132020518);
                                                } else {
                                                    ?? A0t = AnonymousClass001.A0t();
                                                    AnonymousClass001.A1J(A0t, 2132020423);
                                                    int i6 = 2132020422;
                                                    if (!c23338B4i.A0L) {
                                                        AnonymousClass001.A1J(A0t, 2132020421);
                                                        EnumC28011By enumC28011By3 = c23338B4i.A0B;
                                                        if (enumC28011By3 != null) {
                                                            c17700krA1H = A0t;
                                                            if (enumC28011By3 == EnumC28011By.A0E) {
                                                                c17700krA1H = A0t;
                                                                if (c23338B4i.A1X() != null) {
                                                                    i6 = 2132020424;
                                                                    AnonymousClass001.A1J(A0t, i6);
                                                                    c17700krA1H = A0t;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        AnonymousClass001.A1J(A0t, i6);
                                                        c17700krA1H = A0t;
                                                    }
                                                }
                                                C28131DNg c28131DNg = new C28131DNg(c23338B4i, arrayList);
                                                C135586Xg c135586Xg2 = c23338B4i.A0Q;
                                                C6Xc c6Xc2 = c135586Xg2 == null ? c135586Xg2.A01 : null;
                                                C27745D2g c27745D2g = (C27745D2g) C273418w.A0D(c23338B4i.A0T);
                                                threadKey = c23338B4i.A0C;
                                                if (threadKey != null) {
                                                    Long lA0j = AbstractC165617oR.A0j(threadKey);
                                                    CommunityExtraData communityExtraDataA1X3 = c23338B4i.A1X();
                                                    String str5 = c23338B4i.A0H;
                                                    str4 = "lithoView";
                                                    int i7 = c23338B4i.A01;
                                                    if (c23338B4i.A0B != null) {
                                                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c27745D2g.A00);
                                                        CNQ cnq = i7 == 1 ? CNQ.ADMIN_MOD : CNQ.ALL;
                                                        if (communityExtraDataA1X3 != null) {
                                                            long j = communityExtraDataA1X3.A00;
                                                            if (Long.valueOf(j) == null || str5 == null) {
                                                                C18960nH.A0E("CommunityMemberFragmentLoggingUtil", "Encountered an unexpected null communityId or loggingSessionId while readying Merlin logging data.");
                                                                mapA0w = AnonymousClass001.A0w();
                                                            } else {
                                                                BSi bSi = new BSi(cnq, lA0j, str5, j);
                                                                c0m4A0I.get();
                                                                mapA0w = AnonymousClass001.A0w();
                                                                mapA0w.put("origin", "community_member_list");
                                                                CNQ cnq2 = (CNQ) bSi.A01;
                                                                int iOrdinal = cnq2.ordinal();
                                                                if (iOrdinal == 0) {
                                                                    str = "community_member_list_surface_all_adr";
                                                                } else if (iOrdinal == 1) {
                                                                    str = "community_member_list_surface_admin_adr";
                                                                } else {
                                                                    if (iOrdinal != 2) {
                                                                        throw C18N.A16();
                                                                    }
                                                                    str = "community_member_list_surface_admin_mod_adr";
                                                                }
                                                                mapA0w.put(C18M.A00(588), str);
                                                                mapA0w.put("community_id", String.valueOf(bSi.A00));
                                                                mapA0w.put("session_id", bSi.A04);
                                                                mapA0w.put("tab", AbstractC165617oR.A0r(cnq2.mValue));
                                                                mapA0w.put("thread_id", String.valueOf(bSi.A02));
                                                            }
                                                            ThreadSummary threadSummary = c23338B4i.A0D;
                                                            boolean z5 = c23338B4i.A0K;
                                                            CommunityMemberListSource communityMemberListSource3 = c23338B4i.A08;
                                                            ParcelableSecondaryData parcelableSecondaryData = c23338B4i.A0F;
                                                            C0X0 parentFragmentManager = c23338B4i.getParentFragmentManager();
                                                            InterfaceC30071E7i interfaceC30071E7i = c23338B4i.A0c;
                                                            InterfaceC30040E6d interfaceC30040E6d = c23338B4i.A0A;
                                                            boolean z6 = c23338B4i.A0P;
                                                            List list = c23338B4i.A0J;
                                                            CommunityExtraData communityExtraDataA1X4 = c23338B4i.A1X();
                                                            Boolean boolValueOf = communityExtraDataA1X4 != null ? Boolean.valueOf(((CY6) C273418w.A0D(c273418wA02)).A00(communityExtraDataA1X4.A00)) : null;
                                                            Set set = c23338B4i.A0a;
                                                            C29Y c29y = C29X.A02;
                                                            C29X c29xA0g = AbstractC22362AkN.A0g(null, C0RG.A01, true);
                                                            AbstractC22361AkM.A0y(3, c28127DNc, arrayList, migColorSchemeA0o);
                                                            AbstractC165617oR.A1X(c28131DNg, 9, dq1);
                                                            C24863Bme c24863Bme = new C24863Bme();
                                                            c24863Bme.A03 = fbUserSession2;
                                                            c24863Bme.A0J = dsz;
                                                            c24863Bme.A09 = c28127DNc;
                                                            c24863Bme.A0N = arrayList;
                                                            c24863Bme.A0I = migColorSchemeA0o;
                                                            c24863Bme.A0R = z2;
                                                            c24863Bme.A00 = i2;
                                                            c24863Bme.A0U = z3;
                                                            c24863Bme.A0A = c28131DNg;
                                                            c24863Bme.A0H = c134896Ul;
                                                            c24863Bme.A0V = z;
                                                            c24863Bme.A01 = parentFragmentManager;
                                                            c24863Bme.A04 = interfaceC875145m;
                                                            c24863Bme.A0E = threadKey2;
                                                            c24863Bme.A0G = dq1;
                                                            c24863Bme.A0P = c17700krA1H;
                                                            c24863Bme.A06 = c6Xc2;
                                                            c24863Bme.A0M = mapA0w;
                                                            c24863Bme.A02 = c22862Asu;
                                                            c24863Bme.A0S = z4;
                                                            c24863Bme.A0D = enumC28011By2;
                                                            c24863Bme.A0T = true;
                                                            c24863Bme.A0F = threadSummary;
                                                            c24863Bme.A0W = z5;
                                                            c24863Bme.A08 = communityMemberListSource3;
                                                            c24863Bme.A0K = parcelableSecondaryData;
                                                            c24863Bme.A0C = interfaceC30071E7i;
                                                            c24863Bme.A0B = interfaceC30040E6d;
                                                            c24863Bme.A0X = z6;
                                                            c24863Bme.A0O = list;
                                                            c24863Bme.A07 = c26807Cjs;
                                                            c24863Bme.A0L = boolValueOf;
                                                            c24863Bme.A0Q = set;
                                                            c24863Bme.A05 = c29xA0g;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            if (c23338B4i.A0N) {
                                                                c23338B4i.A0N = false;
                                                                LithoView lithoView2 = c23338B4i.A04;
                                                                if (lithoView2 != null) {
                                                                    AbstractC22354AkF.A1L(ComponentTree.A01(c24863Bme, c41681s6), lithoView2);
                                                                    return;
                                                                }
                                                            } else {
                                                                LithoView lithoView3 = c23338B4i.A04;
                                                                if (lithoView3 != null) {
                                                                    lithoView3.A11(c24863Bme);
                                                                    return;
                                                                }
                                                            }
                                                            C24750yX.A0O(str4);
                                                        }
                                                    }
                                                }
                                            } else {
                                                zA00 = c23338B4i.A0P;
                                                if (zA00) {
                                                }
                                                C28131DNg c28131DNg2 = new C28131DNg(c23338B4i, arrayList);
                                                C135586Xg c135586Xg22 = c23338B4i.A0Q;
                                                if (c135586Xg22 == null) {
                                                }
                                                C27745D2g c27745D2g2 = (C27745D2g) C273418w.A0D(c23338B4i.A0T);
                                                threadKey = c23338B4i.A0C;
                                                if (threadKey != null) {
                                                }
                                            }
                                        } else {
                                            CommunityExtraData communityExtraDataA1X5 = c23338B4i.A1X();
                                            if (communityExtraDataA1X5 != null && (str2 = communityExtraDataA1X5.A07) != null) {
                                                C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(c23338B4i.A0Y);
                                                FbUserSession fbUserSession4 = c23338B4i.A02;
                                                if (fbUserSession4 == null) {
                                                    str3 = "fbUserSession";
                                                } else {
                                                    zA00 = c27618Cyj.A00(fbUserSession4, Long.parseLong(str2));
                                                    if (zA00) {
                                                    }
                                                    C28131DNg c28131DNg22 = new C28131DNg(c23338B4i, arrayList);
                                                    C135586Xg c135586Xg222 = c23338B4i.A0Q;
                                                    if (c135586Xg222 == null) {
                                                    }
                                                    C27745D2g c27745D2g22 = (C27745D2g) C273418w.A0D(c23338B4i.A0T);
                                                    threadKey = c23338B4i.A0C;
                                                    if (threadKey != null) {
                                                    }
                                                }
                                            }
                                            c17700krA1H = C17700kr.A00;
                                            C28131DNg c28131DNg222 = new C28131DNg(c23338B4i, arrayList);
                                            C135586Xg c135586Xg2222 = c23338B4i.A0Q;
                                            if (c135586Xg2222 == null) {
                                            }
                                            C27745D2g c27745D2g222 = (C27745D2g) C273418w.A0D(c23338B4i.A0T);
                                            threadKey = c23338B4i.A0C;
                                            if (threadKey != null) {
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(str3);
                            }
                            C24750yX.A0O("threadKey");
                        } else {
                            C24750yX.A0O(str4);
                        }
                    }
                }
            } else {
                C24750yX.A0O(str3);
            }
        }
        throw C0RU.createAndThrow();
    }

    private final boolean A09() {
        if (!AbstractC93744aC.A1S(this) && !this.A0M && !this.A0L) {
            CommunityMemberListSource communityMemberListSource = this.A08;
            Integer numValueOf = communityMemberListSource != null ? Integer.valueOf(communityMemberListSource.value) : null;
            int i = CommunityMemberListSource.A0K.value;
            if (numValueOf == null || numValueOf.intValue() != i) {
                int i2 = CommunityMemberListSource.A0L.value;
                if (numValueOf != null && numValueOf.intValue() == i2) {
                    return false;
                }
                int i3 = CommunityMemberListSource.A02.value;
                if (numValueOf != null && numValueOf.intValue() == i3) {
                    return false;
                }
                EnumC28011By enumC28011By = this.A0B;
                if (enumC28011By == null) {
                    C24750yX.A0O("folderName");
                    throw C0RU.createAndThrow();
                }
                AbstractC33036Fio abstractC33036Fio = AbstractC33036Fio.$redex_init_class;
                if (enumC28011By.ordinal() != 17 || !this.A0K) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0A(C23338B4i c23338B4i) {
        CommunityExtraData communityExtraDataA1X;
        String str;
        CommunityMemberListSource communityMemberListSource = c23338B4i.A08;
        if (((communityMemberListSource == null || communityMemberListSource.value != CommunityMemberListSource.A0K.value) && (communityMemberListSource == null || communityMemberListSource.value != CommunityMemberListSource.A0L.value)) || (communityExtraDataA1X = c23338B4i.A1X()) == null || (str = communityExtraDataA1X.A07) == null) {
            return false;
        }
        C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(c23338B4i.A0Y);
        FbUserSession fbUserSession = c23338B4i.A02;
        if (fbUserSession != null) {
            return c27618Cyj.A00(fbUserSession, Long.parseLong(str));
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC883449r
    public void A16() {
        C0X0 c0x0BH4;
        FragmentActivity activity = getActivity();
        if (activity == null || (c0x0BH4 = activity.BH4()) == null) {
            return;
        }
        c0x0BH4.A1M(new DG6(this, 7), getViewLifecycleOwner(), ECE.A00(200));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) throws NumberFormatException {
        String str;
        Long lValueOf;
        String str2;
        Long lValueOf2;
        this.A02 = C18P.A0L(this);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("thread_key");
            if (parcelable == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            this.A0C = (ThreadKey) parcelable;
            this.A0F = (ParcelableSecondaryData) bundle.getParcelable("extra_data");
            this.A0H = bundle.getString("logging_session_id");
            this.A01 = bundle.getInt("selected_tab_index");
            Serializable serializable = bundle.getSerializable("folder_name");
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.model.folders.FolderName");
            this.A0B = (EnumC28011By) serializable;
            this.A0R = bundle.getBoolean("should_add_title_bar");
            this.A0M = bundle.getBoolean("is_search_in_progress");
            this.A08 = (CommunityMemberListSource) bundle.getParcelable("member_list_source");
            this.A0L = bundle.getBoolean("is_discoverable_channel");
            ParcelableSecondaryData parcelableSecondaryData = this.A0F;
            if (parcelableSecondaryData == null || ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null) == null) {
                String string = bundle.getString("extra_group_id");
                long j = bundle.getLong("extra_community_id");
                if (string == null || j == 0) {
                    return;
                }
                CommunityExtraData communityExtraData = new CommunityExtraData(null, null, false, null, null, null, string, null, j);
                ParcelableSecondaryData parcelableSecondaryData2 = this.A0F;
                if (parcelableSecondaryData2 != null) {
                    this.A0F = C27797D4s.A00(communityExtraData, ParcelableSecondaryData.A02(parcelableSecondaryData2));
                }
            }
        } else {
            Parcelable parcelable2 = requireArguments().getParcelable("thread_key");
            if (parcelable2 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            this.A0C = (ThreadKey) parcelable2;
            this.A0F = (ParcelableSecondaryData) requireArguments().getParcelable("extra_data");
            this.A0H = requireArguments().getString("logging_session_id");
            this.A01 = 0;
            Serializable serializable2 = requireArguments().getSerializable("folder_name");
            C24750yX.A0K(serializable2, "null cannot be cast to non-null type com.facebook.messaging.model.folders.FolderName");
            this.A0B = (EnumC28011By) serializable2;
            this.A0R = requireArguments().getBoolean("should_add_title_bar");
            this.A08 = (CommunityMemberListSource) requireArguments().getParcelable("member_list_source");
            this.A0L = requireArguments().getBoolean("is_discoverable_channel");
        }
        EnumC28011By enumC28011By = this.A0B;
        if (enumC28011By != null) {
            EnumC28011By enumC28011By2 = EnumC28011By.A0F;
            String strA00 = C18M.A00(378);
            String strA002 = C18M.A00(27);
            if (enumC28011By == enumC28011By2) {
                CommunityExtraData communityExtraDataA1X = A1X();
                if (communityExtraDataA1X == null || (str2 = communityExtraDataA1X.A07) == null) {
                    throw AnonymousClass001.A0P(strA002);
                }
                long j2 = Long.parseLong(str2);
                CommunityExtraData communityExtraDataA1X2 = A1X();
                if (communityExtraDataA1X2 == null || (lValueOf2 = Long.valueOf(communityExtraDataA1X2.A00)) == null) {
                    throw AnonymousClass001.A0P(strA00);
                }
                A06(this, C1289065j.A00(j2, lValueOf2));
                CommunityExtraData communityExtraDataA1X3 = A1X();
                Long lValueOf3 = communityExtraDataA1X3 != null ? Long.valueOf(communityExtraDataA1X3.A00) : null;
                CommunityExtraData communityExtraDataA1X4 = A1X();
                String str3 = communityExtraDataA1X4 != null ? communityExtraDataA1X4.A07 : null;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A0V);
                String strValueOf = String.valueOf(lValueOf3);
                String strValueOf2 = String.valueOf(str3);
                ThreadKey threadKey = this.A0C;
                if (threadKey == null) {
                    AbstractC22352AkD.A13();
                } else {
                    String strA0g = C18O.A0g(threadKey);
                    String str4 = this.A0H;
                    if (str4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, strA0g, null, "members_button", "channel_list_menu", "render_community_member_list", "messenger", null, C18O.A0x("search_session_id", str4)));
                    A07(this, C0RG.A0N);
                }
            } else if (enumC28011By == EnumC28011By.A0M && this.A0L) {
                this.A08 = CommunityMemberListSource.A0M;
                CommunityExtraData communityExtraData2 = new CommunityExtraData(null, null, false, null, null, null, ConstantsKt.CAMERA_ID_FRONT, null, 0L);
                ParcelableSecondaryData parcelableSecondaryData3 = this.A0F;
                if (parcelableSecondaryData3 != null) {
                    this.A0F = C27797D4s.A00(communityExtraData2, ParcelableSecondaryData.A02(parcelableSecondaryData3));
                }
                CommunityExtraData communityExtraDataA1X5 = A1X();
                if (communityExtraDataA1X5 == null || (str = communityExtraDataA1X5.A07) == null) {
                    throw AnonymousClass001.A0P(strA002);
                }
                long j3 = Long.parseLong(str);
                CommunityExtraData communityExtraDataA1X6 = A1X();
                if (communityExtraDataA1X6 == null || (lValueOf = Long.valueOf(communityExtraDataA1X6.A00)) == null) {
                    throw AnonymousClass001.A0P(strA00);
                }
                A06(this, C1289065j.A00(j3, lValueOf));
            }
            C135586Xg c135586Xg = (C135586Xg) AbstractC22356AkH.A0l(this, 83055);
            this.A0Q = c135586Xg;
            if (c135586Xg != null) {
                c135586Xg.A00(this, "community_member_list");
            }
            this.A00 = 0;
            return;
        }
        C24750yX.A0O("folderName");
        throw C0RU.createAndThrow();
    }

    public final CommunityExtraData A1X() {
        ParcelableSecondaryData parcelableSecondaryData = this.A0F;
        if (parcelableSecondaryData != null) {
            return (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
        }
        return null;
    }

    public final void A1Y(C2MG c2mg, User user) {
        String str;
        C24750yX.A0G(user, 0);
        ThreadKey threadKey = this.A0C;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            C27795D4p c27795D4p = C27795D4p.A00;
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                LithoView lithoView = this.A04;
                if (lithoView == null) {
                    str = "lithoView";
                } else {
                    C0X0 parentFragmentManager = getParentFragmentManager();
                    ParcelableSecondaryData parcelableSecondaryData = this.A0F;
                    EnumC28011By enumC28011By = this.A0B;
                    if (enumC28011By != null) {
                        String strA0i = this.A0H;
                        if (strA0i == null) {
                            strA0i = C18P.A0i();
                        }
                        c27795D4p.A00(contextRequireContext, lithoView, parentFragmentManager, fbUserSession, enumC28011By, threadKey, c2mg, user, parcelableSecondaryData, strA0i);
                        return;
                    }
                    str = "folderName";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String str;
        EnumC28011By enumC28011By = this.A0B;
        if (enumC28011By == null) {
            str = "folderName";
        } else {
            if (enumC28011By == EnumC28011By.A0F) {
                return "community_members_list";
            }
            ThreadKey threadKey = this.A0C;
            if (threadKey != null) {
                return ThreadKey.A0a(threadKey) ? "channel_members_list" : "public_chats_members_list";
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (this.A00 >= this.A0I.size()) {
            return false;
        }
        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(this.A0W);
        if (this.A02 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ArrayList arrayList = this.A0I;
        List listSubList = arrayList.subList(this.A00, arrayList.size());
        C24750yX.A0C(listSubList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listSubList);
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            AbstractC22364AkP.A1C(arrayListA1R, it);
        }
        c34441GSb.A09(arrayListA1R, this.A00);
        return false;
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A0E = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1129153894);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A04 = lithoViewA0Q;
        C0DX.A08(686465429, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        RequestToJoinChatInfo requestToJoinChatInfo;
        int iA02 = C0DX.A02(1371189347);
        super.onResume();
        EnumC28011By enumC28011By = this.A0B;
        if (enumC28011By == null) {
            str = "folderName";
        } else {
            if (enumC28011By != EnumC28011By.A0E) {
                A03(this);
                CommunityExtraData communityExtraDataA1X = A1X();
                if (communityExtraDataA1X != null && Long.valueOf(communityExtraDataA1X.A00) != null) {
                    CommunityExtraData communityExtraDataA1X2 = A1X();
                    if (communityExtraDataA1X2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    long j = communityExtraDataA1X2.A00;
                    FbUserSession fbUserSession = this.A02;
                    String str2 = "fbUserSession";
                    if (fbUserSession != null) {
                        DGL.A00(getViewLifecycleOwner(), ((C30392ELa) C1C7.A02(null, fbUserSession, 100309)).A00(j), C29968E3j.A00(this, 45), 28);
                        if (this.A08 == CommunityMemberListSource.A0K) {
                            C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(this.A0Y);
                            FbUserSession fbUserSession2 = this.A02;
                            if (fbUserSession2 != null) {
                                CommunityExtraData communityExtraDataA1X3 = A1X();
                                if (communityExtraDataA1X3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (c27618Cyj.A00(fbUserSession2, Long.parseLong(communityExtraDataA1X3.A07))) {
                                    AbstractC272018e.A05(83075);
                                    ThreadKey threadKey = this.A0C;
                                    if (threadKey == null) {
                                        str2 = "threadKey";
                                    } else {
                                        CommunityExtraData communityExtraDataA1X4 = A1X();
                                        if (communityExtraDataA1X4 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        String str3 = communityExtraDataA1X4.A07;
                                        FbUserSession fbUserSession3 = this.A02;
                                        if (fbUserSession3 != null) {
                                            Context contextRequireContext = requireContext();
                                            C24750yX.A0G(str3, 2);
                                            C26188CXe c26188CXe = new C26188CXe();
                                            c26188CXe.A09 = threadKey;
                                            c26188CXe.A0A = str3;
                                            c26188CXe.A04 = fbUserSession3;
                                            c26188CXe.A00 = contextRequireContext;
                                            C271818c.A00(82456).get();
                                            C30431EMu c30431EMuA00 = C34240GEj.A00(fbUserSession3, null, threadKey, str3, false, false);
                                            c26188CXe.A01 = c30431EMuA00;
                                            c26188CXe.A08 = C18N.A0L();
                                            c26188CXe.A06 = AbstractC93734aB.A0d();
                                            c26188CXe.A07 = AbstractC22354AkF.A0F();
                                            C23J c23jA0D = AbstractC22352AkD.A0D(false);
                                            c26188CXe.A05 = c23jA0D;
                                            c26188CXe.A02 = c23jA0D;
                                            LiveData liveDataSwitchMap = Transformations.switchMap(c30431EMuA00, C29964E3f.A00(c26188CXe, 4));
                                            c26188CXe.A03 = liveDataSwitchMap;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A06 = c26188CXe;
                                            str = "communityThreadListViewData";
                                            DGL.A00(getViewLifecycleOwner(), liveDataSwitchMap, C29968E3j.A00(this, 46), 28);
                                            C26188CXe c26188CXe2 = this.A06;
                                            if (c26188CXe2 != null) {
                                                C273318u.A05(c26188CXe2.A00, 83078);
                                                FbUserSession fbUserSession4 = c26188CXe2.A04;
                                                long jA0w = c26188CXe2.A09.A0w();
                                                MailboxFeature mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession4);
                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
                                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28276DSw(1, jA0w, mailboxFeatureA0Y, mailboxFutureImplA04), false);
                                                C26188CXe c26188CXe3 = this.A06;
                                                if (c26188CXe3 != null) {
                                                    DGL.A00(getViewLifecycleOwner(), c26188CXe3.A02, C29968E3j.A00(this, 47), 28);
                                                    C26188CXe c26188CXe4 = this.A06;
                                                    if (c26188CXe4 != null) {
                                                        c26188CXe4.A00();
                                                        ParcelableSecondaryData parcelableSecondaryData = this.A0F;
                                                        if (((parcelableSecondaryData == null || (requestToJoinChatInfo = (RequestToJoinChatInfo) ParcelableSecondaryData.A01(parcelableSecondaryData, RequestToJoinChatInfo.class, null)) == null) ? null : requestToJoinChatInfo.A00) == RequestToJoinVersion.A02) {
                                                            this.A08 = CommunityMemberListSource.A0L;
                                                            this.A0P = true;
                                                            this.A01 = 1;
                                                            DAX daxA0b = AbstractC22358AkJ.A0b(this.A0Z);
                                                            if (this.A02 != null) {
                                                                CommunityExtraData communityExtraDataA1X5 = A1X();
                                                                String strA0r = communityExtraDataA1X5 != null ? AbstractC165617oR.A0r(communityExtraDataA1X5.A00) : null;
                                                                CommunityExtraData communityExtraDataA1X6 = A1X();
                                                                daxA0b.A09(strA0r, communityExtraDataA1X6 != null ? communityExtraDataA1X6.A07 : null, "member_requests");
                                                            }
                                                        } else {
                                                            DAX daxA0b2 = AbstractC22358AkJ.A0b(this.A0Z);
                                                            if (this.A02 != null) {
                                                                CommunityExtraData communityExtraDataA1X7 = A1X();
                                                                String strA0r2 = communityExtraDataA1X7 != null ? AbstractC165617oR.A0r(communityExtraDataA1X7.A00) : null;
                                                                CommunityExtraData communityExtraDataA1X8 = A1X();
                                                                daxA0b2.A08(strA0r2, communityExtraDataA1X8 != null ? communityExtraDataA1X8.A07 : null);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                C0DX.A08(-61299017, iA02);
                return;
            }
            AbstractC272018e.A05(83074);
            ThreadKey threadKey2 = this.A0C;
            if (threadKey2 == null) {
                str = "threadKey";
            } else {
                Context contextRequireContext2 = requireContext();
                FbUserSession fbUserSession5 = this.A02;
                if (fbUserSession5 == null) {
                    str = "fbUserSession";
                } else {
                    CWA cwaA00 = D0C.A00(contextRequireContext2, fbUserSession5, threadKey2);
                    this.A05 = cwaA00;
                    str = "communityMemberListThreadViewData";
                    DGL.A00(getViewLifecycleOwner(), cwaA00.A05, C29968E3j.A00(this, 42), 28);
                    CWA cwa = this.A05;
                    if (cwa != null) {
                        DGL.A00(getViewLifecycleOwner(), cwa.A04, C29968E3j.A00(this, 43), 28);
                        CWA cwa2 = this.A05;
                        if (cwa2 != null) {
                            DGL.A00(getViewLifecycleOwner(), cwa2.A01, C29968E3j.A00(this, 44), 28);
                            C0DX.A08(-61299017, iA02);
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        String str2;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A0C;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            bundle.putParcelable("thread_key", threadKey);
            bundle.putParcelable("extra_data", this.A0F);
            CommunityExtraData communityExtraDataA1X = A1X();
            if (communityExtraDataA1X != null) {
                bundle.putLong("extra_community_id", communityExtraDataA1X.A00);
            }
            CommunityExtraData communityExtraDataA1X2 = A1X();
            if (communityExtraDataA1X2 != null && (str2 = communityExtraDataA1X2.A07) != null) {
                bundle.putString("extra_group_id", str2);
            }
            bundle.putString("logging_session_id", this.A0H);
            bundle.putInt("selected_tab_index", this.A01);
            EnumC28011By enumC28011By = this.A0B;
            if (enumC28011By != null) {
                bundle.putSerializable("folder_name", enumC28011By);
                bundle.putBoolean("should_add_title_bar", this.A0R);
                bundle.putBoolean("is_search_in_progress", this.A0M);
                bundle.putSerializable("member_list_source", this.A08);
                bundle.putBoolean("is_discoverable_channel", this.A0L);
                return;
            }
            str = "folderName";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0050  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStop() throws NumberFormatException {
        FragmentActivity activity;
        int iA02 = C0DX.A02(-685999845);
        super.onStop();
        String str = "threadKey";
        if (this.A08 != CommunityMemberListSource.A0L && A0A(this)) {
            activity = getActivity();
            if (activity != null) {
                C27745D2g c27745D2g = (C27745D2g) C273418w.A0D(this.A0T);
                if (this.A02 != null) {
                }
                C24750yX.A0O("fbUserSession");
            }
            C0DX.A08(1182848019, iA02);
            return;
        }
        AbstractC272018e.A05(83078);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            ThreadKey threadKey = this.A0C;
            if (threadKey != null) {
                ((C52742Wq) C1C7.A05(fbUserSession, 65699)).A05(threadKey.A0w());
                activity = getActivity();
                if (activity != null && !activity.isChangingConfigurations()) {
                    C27745D2g c27745D2g2 = (C27745D2g) C273418w.A0D(this.A0T);
                    if (this.A02 != null) {
                        Integer num = C0RG.A01;
                        ThreadKey threadKey2 = this.A0C;
                        if (threadKey2 != null) {
                            Long lA0j = AbstractC165617oR.A0j(threadKey2);
                            CommunityExtraData communityExtraDataA1X = A1X();
                            String str2 = this.A0H;
                            int i = this.A01;
                            EnumC28011By enumC28011By = this.A0B;
                            if (enumC28011By == null) {
                                str = "folderName";
                            } else {
                                C27745D2g.A00(c27745D2g2, communityExtraDataA1X, enumC28011By, num, lA0j, str2, i);
                                C23116AxS c23116AxS = this.A09;
                                if (c23116AxS != null) {
                                    c23116AxS.A01();
                                }
                            }
                        }
                    }
                }
                C0DX.A08(1182848019, iA02);
                return;
            }
            C24750yX.A0O(str);
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        try {
            this.A03 = new C112925Rc(view);
            A04(this);
            A05(this);
            if (!A09() || getActivity() == null) {
                return;
            }
            DGL.A00(getViewLifecycleOwner(), ((C30460EOi) this.A0b.getValue()).A02, C29964E3f.A00(this, 0), 28);
        } catch (IllegalStateException e) {
            C0NH c0nhA06 = C273418w.A06(this.A0X);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to get the cvm for ");
            c0nhA06.DBI(__redex_internal_original_name, AnonymousClass001.A0b(this.A08, sbA0k));
            throw e;
        }
    }
}
