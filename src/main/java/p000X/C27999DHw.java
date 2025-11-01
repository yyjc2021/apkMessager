package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.blockedmemberslistitem.BlockedMembersListItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.blockedmembersrowitem.BlockedMembersRowItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestlistitem.MemberRequestListItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinlistitem.RequestToJoinListItemImplementation;
import com.facebook.messaging.communitymessaging.threadbans.data.ThreadBansModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHw */
/* loaded from: classes6.dex */
public final class C27999DHw implements E9F {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public BannedMembersCountListItemImplementation A04;
    public BlockedMembersListItemImplementation A05;
    public BlockedMembersRowItemImplementation A06;
    public MemberRequestListItemImplementation A07;
    public RequestToJoinListItemImplementation A08;
    public InterfaceC30071E7i A09;
    public EnumC28011By A0A;
    public ThreadSummary A0B;
    public C28565Dct A0C;
    public C1YE A0D;
    public MigColorScheme A0E;
    public ParcelableSecondaryData A0F;
    public Integer A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;

    /* JADX WARN: Removed duplicated region for block: B:318:0x00be A[Catch: Exception -> 0x00d8, all -> 0x00de, TryCatch #5 {Exception -> 0x00d8, blocks: (B:288:0x0025, B:290:0x0029, B:292:0x002f, B:300:0x0049, B:304:0x005c, B:305:0x0060, B:307:0x0069, B:311:0x0077, B:313:0x007b, B:315:0x008b, B:319:0x00c1, B:321:0x00c7, B:322:0x00d0, B:323:0x00d3, B:324:0x00d7, B:318:0x00be, B:293:0x0034, B:295:0x003a, B:297:0x003e, B:298:0x0043), top: B:551:0x0025, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x00f2 A[Catch: all -> 0x04de, TRY_LEAVE, TryCatch #10 {all -> 0x04de, blocks: (B:285:0x0010, B:287:0x0015, B:332:0x00e9, B:329:0x00df, B:537:0x04d6, B:538:0x04d9, B:333:0x00ec, B:335:0x00f2, B:348:0x014e, B:525:0x04b4, B:534:0x04cb, B:354:0x0163, B:356:0x0167, B:393:0x0203, B:390:0x01f9, B:394:0x0206, B:396:0x020a, B:523:0x04ac, B:404:0x0250, B:406:0x0254, B:442:0x02fe, B:439:0x02f4, B:443:0x0301, B:445:0x0305, B:469:0x038d, B:477:0x03a7, B:479:0x03ab, B:509:0x044b, B:506:0x043e, B:510:0x044e, B:512:0x0452, B:520:0x04a3, B:407:0x0260, B:409:0x0264, B:411:0x026a, B:419:0x0284, B:423:0x0295, B:424:0x0299, B:426:0x02a2, B:431:0x02b1, B:433:0x02c1, B:434:0x02ec, B:412:0x026f, B:414:0x0275, B:416:0x0279, B:417:0x027e, B:436:0x02f0, B:437:0x02f2, B:357:0x0173, B:359:0x0177, B:361:0x017d, B:369:0x0197, B:371:0x01a7, B:374:0x01af, B:380:0x01c0, B:382:0x01c4, B:384:0x01ca, B:385:0x01f1, B:362:0x0182, B:364:0x0188, B:366:0x018c, B:367:0x0191, B:387:0x01f5, B:388:0x01f7, B:336:0x00fa, B:338:0x0100, B:341:0x0108, B:343:0x010c, B:345:0x0112, B:347:0x011a, B:351:0x0158, B:352:0x015c, B:353:0x015d, B:530:0x04c7, B:532:0x04c9, B:397:0x0212, B:399:0x0218, B:401:0x021e, B:403:0x0226, B:529:0x04c3, B:446:0x030d, B:448:0x0313, B:451:0x031b, B:453:0x031f, B:455:0x0325, B:457:0x032d, B:459:0x033f, B:461:0x0343, B:463:0x0347, B:465:0x035e, B:466:0x0370, B:467:0x0375, B:472:0x0397, B:473:0x039b, B:474:0x039c, B:475:0x03a0, B:476:0x03a1, B:513:0x045a, B:515:0x0460, B:517:0x0466, B:519:0x046e, B:528:0x04be, B:480:0x03bb, B:482:0x03bf, B:484:0x03c5, B:492:0x03df, B:494:0x03e7, B:500:0x03f8, B:501:0x0436, B:485:0x03ca, B:487:0x03d0, B:489:0x03d4, B:490:0x03d9, B:503:0x043a, B:504:0x043c, B:288:0x0025, B:290:0x0029, B:292:0x002f, B:300:0x0049, B:304:0x005c, B:305:0x0060, B:307:0x0069, B:311:0x0077, B:313:0x007b, B:315:0x008b, B:319:0x00c1, B:321:0x00c7, B:322:0x00d0, B:323:0x00d3, B:324:0x00d7, B:318:0x00be, B:293:0x0034, B:295:0x003a, B:297:0x003e, B:298:0x0043, B:326:0x00d9, B:327:0x00dd), top: B:555:0x0010, inners: #1, #3, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0163 A[Catch: all -> 0x04de, TRY_ENTER, TryCatch #10 {all -> 0x04de, blocks: (B:285:0x0010, B:287:0x0015, B:332:0x00e9, B:329:0x00df, B:537:0x04d6, B:538:0x04d9, B:333:0x00ec, B:335:0x00f2, B:348:0x014e, B:525:0x04b4, B:534:0x04cb, B:354:0x0163, B:356:0x0167, B:393:0x0203, B:390:0x01f9, B:394:0x0206, B:396:0x020a, B:523:0x04ac, B:404:0x0250, B:406:0x0254, B:442:0x02fe, B:439:0x02f4, B:443:0x0301, B:445:0x0305, B:469:0x038d, B:477:0x03a7, B:479:0x03ab, B:509:0x044b, B:506:0x043e, B:510:0x044e, B:512:0x0452, B:520:0x04a3, B:407:0x0260, B:409:0x0264, B:411:0x026a, B:419:0x0284, B:423:0x0295, B:424:0x0299, B:426:0x02a2, B:431:0x02b1, B:433:0x02c1, B:434:0x02ec, B:412:0x026f, B:414:0x0275, B:416:0x0279, B:417:0x027e, B:436:0x02f0, B:437:0x02f2, B:357:0x0173, B:359:0x0177, B:361:0x017d, B:369:0x0197, B:371:0x01a7, B:374:0x01af, B:380:0x01c0, B:382:0x01c4, B:384:0x01ca, B:385:0x01f1, B:362:0x0182, B:364:0x0188, B:366:0x018c, B:367:0x0191, B:387:0x01f5, B:388:0x01f7, B:336:0x00fa, B:338:0x0100, B:341:0x0108, B:343:0x010c, B:345:0x0112, B:347:0x011a, B:351:0x0158, B:352:0x015c, B:353:0x015d, B:530:0x04c7, B:532:0x04c9, B:397:0x0212, B:399:0x0218, B:401:0x021e, B:403:0x0226, B:529:0x04c3, B:446:0x030d, B:448:0x0313, B:451:0x031b, B:453:0x031f, B:455:0x0325, B:457:0x032d, B:459:0x033f, B:461:0x0343, B:463:0x0347, B:465:0x035e, B:466:0x0370, B:467:0x0375, B:472:0x0397, B:473:0x039b, B:474:0x039c, B:475:0x03a0, B:476:0x03a1, B:513:0x045a, B:515:0x0460, B:517:0x0466, B:519:0x046e, B:528:0x04be, B:480:0x03bb, B:482:0x03bf, B:484:0x03c5, B:492:0x03df, B:494:0x03e7, B:500:0x03f8, B:501:0x0436, B:485:0x03ca, B:487:0x03d0, B:489:0x03d4, B:490:0x03d9, B:503:0x043a, B:504:0x043c, B:288:0x0025, B:290:0x0029, B:292:0x002f, B:300:0x0049, B:304:0x005c, B:305:0x0060, B:307:0x0069, B:311:0x0077, B:313:0x007b, B:315:0x008b, B:319:0x00c1, B:321:0x00c7, B:322:0x00d0, B:323:0x00d3, B:324:0x00d7, B:318:0x00be, B:293:0x0034, B:295:0x003a, B:297:0x003e, B:298:0x0043, B:326:0x00d9, B:327:0x00dd), top: B:555:0x0010, inners: #1, #3, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x03f6  */
    @Override // p000X.E9F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList AX3() {
        long j;
        C1YE c1ye;
        boolean zA00;
        Boolean bool;
        Object obj;
        CommunityExtraData communityExtraDataA0a;
        Boolean boolBZU;
        int i;
        Object obj2;
        Object obj3;
        List listA11;
        Fragment fragment;
        ImmutableList immutableListM412of;
        long j2;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        List listA112;
        Fragment fragment2;
        User user;
        String str;
        C5B7 c5b7;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU3;
        List listA113;
        Fragment fragment3;
        boolean zA004;
        Boolean bool4;
        Object obj6;
        ThreadKey threadKey;
        Boolean boolBZU4;
        List listA114;
        Fragment fragment4;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = this.A0D;
        c1ye2.A05("messaging.groups.memberlistitem.MemberListItemInterfaceSpec", "getAccessories");
        try {
            if (this.A0K != null) {
                obj2 = this.A0K;
                obj3 = C1Y5.A03;
                if (obj2 == obj3) {
                }
                return immutableListM412of;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye = this.A0D;
                String strA00 = AbstractC165597oP.A00(17);
                c1ye.A02("messaging.communitymessaging.memberrequest.memberrequestlistitem.MemberRequestListItemImplementation");
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i2 = C1Y5.A00;
                        zA00 = (AbstractC26684Chs.A00 != i2 || (bool = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A00;
                        Integer num = this.A0G;
                        ParcelableSecondaryData parcelableSecondaryData = this.A0F;
                        C28565Dct c28565Dct = this.A0C;
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 4);
                        CommunityExtraData communityExtraDataA0a2 = parcelableSecondaryData != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData) : null;
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        if (num != null) {
                            if (num.intValue() != CommunityMemberListSource.A0K.value || communityExtraDataA0a2 == null || c28565Dct == null || c28565Dct.A03 == null || !((C52712Wn) c29931LmA0L.get()).A00(49, communityExtraDataA0a2.A00)) {
                                obj = C1Y5.A03;
                            } else {
                                MigColorScheme migColorScheme = this.A0E;
                                C0X0 c0x0 = this.A01;
                                C24750yX.A0H(context, 1, migColorScheme);
                                MemberRequestListItemImplementation memberRequestListItemImplementation = new MemberRequestListItemImplementation();
                                memberRequestListItemImplementation.A00 = context;
                                memberRequestListItemImplementation.A08 = migColorScheme;
                                memberRequestListItemImplementation.A01 = c0x0;
                                memberRequestListItemImplementation.A09 = parcelableSecondaryData;
                                memberRequestListItemImplementation.A07 = c28565Dct;
                                memberRequestListItemImplementation.A02 = fbUserSession;
                                memberRequestListItemImplementation.A05 = C273318u.A01(context, 67082);
                                memberRequestListItemImplementation.A04 = C273318u.A00(83078);
                                memberRequestListItemImplementation.A03 = AbstractC22354AkF.A0S();
                                if (parcelableSecondaryData == null || (communityExtraDataA0a = AbstractC22358AkJ.A0a(parcelableSecondaryData)) == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                memberRequestListItemImplementation.A06 = communityExtraDataA0a;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A07 = memberRequestListItemImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0K = obj;
                            C18P.A17(c1ye);
                            obj2 = this.A0K;
                            obj3 = C1Y5.A03;
                            try {
                                try {
                                    if (obj2 == obj3) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A04("messaging.communitymessaging.memberrequest.memberrequestlistitem.MemberRequestListItemImplementation", "getAccessories");
                                        MemberRequestListItemImplementation memberRequestListItemImplementation2 = this.A07;
                                        ParcelableSecondaryData parcelableSecondaryData2 = memberRequestListItemImplementation2.A09;
                                        CommunityExtraData communityExtraDataA0a3 = parcelableSecondaryData2 != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData2) : null;
                                        if (communityExtraDataA0a3 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C0X0 c0x02 = memberRequestListItemImplementation2.A01;
                                        if (c0x02 == null || (listA114 = AbstractC22353AkE.A11(c0x02)) == null || (fragment4 = (Fragment) AbstractC12100Xa.A0W(listA114)) == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        EnumC34141dR enumC34141dR = EnumC34141dR.A14;
                                        C2JK c2jk = C2JK.SIZE_32;
                                        Context context2 = memberRequestListItemImplementation2.A00;
                                        String string = context2.getString(2132021475);
                                        MigColorScheme migColorScheme2 = memberRequestListItemImplementation2.A08;
                                        immutableListM412of = ImmutableList.m412of((Object) DAC.A00(enumC34141dR, c2jk, new DS7(7, fragment4, communityExtraDataA0a3, memberRequestListItemImplementation2), migColorScheme2, string), (Object) DAC.A00(EnumC34141dR.A0t, c2jk, new DS7(8, fragment4, communityExtraDataA0a3, memberRequestListItemImplementation2), migColorScheme2, context2.getString(2132017747)));
                                        C24750yX.A0C(immutableListM412of);
                                        if (zA0F) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        if (this.A0H == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye3 = this.A0D;
                                            c1ye3.A02("messaging.communitymessaging.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation");
                                            try {
                                                try {
                                                    C4H2 c4h22 = this.A03;
                                                    if (c4h22 == null || (boolBZU4 = c4h22.BZU("com.facebook.messaging.communitymessaging.plugins.memberlistitem.CommunitymessagingMemberlistitemKillSwitch")) == null) {
                                                        int i3 = C1Y5.A00;
                                                        zA004 = (AbstractC26683Chr.A00 != i3 || (bool4 = AbstractC26683Chr.A01) == null) ? AbstractC26683Chr.A00(c1ye3, atomicIntegerA15, i3) : bool4.booleanValue();
                                                    } else {
                                                        zA004 = boolBZU4.booleanValue();
                                                    }
                                                    if (zA004) {
                                                        Context context3 = this.A00;
                                                        Integer num2 = this.A0G;
                                                        ParcelableSecondaryData parcelableSecondaryData3 = this.A0F;
                                                        ThreadSummary threadSummary = this.A0B;
                                                        FbUserSession fbUserSession2 = this.A02;
                                                        C24750yX.A0G(fbUserSession2, 4);
                                                        CommunityExtraData communityExtraDataA0a4 = parcelableSecondaryData3 != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData3) : null;
                                                        if (num2 != null) {
                                                            if (num2.intValue() == CommunityMemberListSource.A02.value && communityExtraDataA0a4 != null && threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A17()) {
                                                                MigColorScheme migColorScheme3 = this.A0E;
                                                                C0X0 c0x03 = this.A01;
                                                                C28565Dct c28565Dct2 = this.A0C;
                                                                C18O.A1L(context3, 1, migColorScheme3);
                                                                BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation = new BannedMembersCountListItemImplementation();
                                                                bannedMembersCountListItemImplementation.A00 = context3;
                                                                bannedMembersCountListItemImplementation.A02 = fbUserSession2;
                                                                bannedMembersCountListItemImplementation.A06 = migColorScheme3;
                                                                bannedMembersCountListItemImplementation.A01 = c0x03;
                                                                bannedMembersCountListItemImplementation.A05 = c28565Dct2;
                                                                bannedMembersCountListItemImplementation.A04 = threadSummary;
                                                                bannedMembersCountListItemImplementation.A03 = AbstractC22354AkF.A0S();
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                this.A04 = bannedMembersCountListItemImplementation;
                                                                obj6 = C1Y5.A02;
                                                            }
                                                            this.A0H = obj6;
                                                            C18P.A17(c1ye3);
                                                        }
                                                    }
                                                    obj6 = obj3;
                                                    this.A0H = obj6;
                                                    C18P.A17(c1ye3);
                                                } catch (Exception e) {
                                                    this.A0H = obj3;
                                                    throw e;
                                                }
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
                                        }
                                        if (this.A0H != obj3) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye2.A04("messaging.communitymessaging.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation", "getAccessories");
                                            BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation2 = this.A04;
                                            C0X0 c0x04 = bannedMembersCountListItemImplementation2.A01;
                                            if (c0x04 == null || (listA113 = AbstractC22353AkE.A11(c0x04)) == null || (fragment3 = (Fragment) AbstractC12100Xa.A0X(listA113)) == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            immutableListM412of = AbstractC93734aB.A0y(AbstractC22770ArN.A00(new DS7(6, fragment3, AbstractC29061Hl.A02(bannedMembersCountListItemImplementation2.A02, 67866), bannedMembersCountListItemImplementation2), bannedMembersCountListItemImplementation2.A06, AbstractC93744aC.A0k(bannedMembersCountListItemImplementation2.A00.getResources(), 2132019076), ""));
                                            j2 = c1ye2.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if (this.A0I == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye4 = this.A0D;
                                                c1ye4.A02("messaging.communitymessaging.memberlistitem.blockedmemberslistitem.BlockedMembersListItemImplementation");
                                                try {
                                                    try {
                                                        C4H2 c4h23 = this.A03;
                                                        if (c4h23 == null || (boolBZU3 = c4h23.BZU("com.facebook.messaging.communitymessaging.plugins.memberlistitem.CommunitymessagingMemberlistitemKillSwitch")) == null) {
                                                            int i4 = C1Y5.A00;
                                                            zA003 = (AbstractC26683Chr.A00 != i4 || (bool3 = AbstractC26683Chr.A01) == null) ? AbstractC26683Chr.A00(c1ye4, atomicIntegerA15, i4) : bool3.booleanValue();
                                                        } else {
                                                            zA003 = boolBZU3.booleanValue();
                                                        }
                                                        if (zA003) {
                                                            Context context4 = this.A00;
                                                            Integer num3 = this.A0G;
                                                            ParcelableSecondaryData parcelableSecondaryData4 = this.A0F;
                                                            FbUserSession fbUserSession3 = this.A02;
                                                            C24750yX.A0G(fbUserSession3, 4);
                                                            CommunityExtraData communityExtraDataA0a5 = parcelableSecondaryData4 != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData4) : null;
                                                            C29931Lm c29931LmA0L2 = AbstractC93734aB.A0L(fbUserSession3, 67855);
                                                            if (num3 != null) {
                                                                if (num3.intValue() == CommunityMemberListSource.A02.value && communityExtraDataA0a5 != null && ((C52712Wn) c29931LmA0L2.get()).A00(50, communityExtraDataA0a5.A00)) {
                                                                    MigColorScheme migColorScheme4 = this.A0E;
                                                                    C0X0 c0x05 = this.A01;
                                                                    C28565Dct c28565Dct3 = this.A0C;
                                                                    InterfaceC30071E7i interfaceC30071E7i = this.A09;
                                                                    C24750yX.A0H(context4, 1, migColorScheme4);
                                                                    BlockedMembersListItemImplementation blockedMembersListItemImplementation = new BlockedMembersListItemImplementation();
                                                                    blockedMembersListItemImplementation.A00 = context4;
                                                                    blockedMembersListItemImplementation.A06 = migColorScheme4;
                                                                    blockedMembersListItemImplementation.A01 = c0x05;
                                                                    blockedMembersListItemImplementation.A07 = parcelableSecondaryData4;
                                                                    blockedMembersListItemImplementation.A05 = c28565Dct3;
                                                                    blockedMembersListItemImplementation.A04 = interfaceC30071E7i;
                                                                    blockedMembersListItemImplementation.A02 = fbUserSession3;
                                                                    blockedMembersListItemImplementation.A03 = AbstractC22354AkF.A0S();
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    this.A05 = blockedMembersListItemImplementation;
                                                                    obj5 = C1Y5.A02;
                                                                }
                                                                this.A0I = obj5;
                                                                C18P.A17(c1ye4);
                                                            }
                                                        }
                                                        obj5 = obj3;
                                                        this.A0I = obj5;
                                                        C18P.A17(c1ye4);
                                                    } catch (Exception e2) {
                                                        this.A0I = obj3;
                                                        throw e2;
                                                    }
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
                                            }
                                            if (this.A0I != obj3) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A04("messaging.communitymessaging.memberlistitem.blockedmemberslistitem.BlockedMembersListItemImplementation", "getAccessories");
                                                BlockedMembersListItemImplementation blockedMembersListItemImplementation2 = this.A05;
                                                ParcelableSecondaryData parcelableSecondaryData5 = blockedMembersListItemImplementation2.A07;
                                                CommunityExtraData communityExtraDataA0a6 = parcelableSecondaryData5 != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData5) : null;
                                                if (communityExtraDataA0a6 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                C0X0 c0x06 = blockedMembersListItemImplementation2.A01;
                                                if (c0x06 == null || (listA112 = AbstractC22353AkE.A11(c0x06)) == null || (fragment2 = (Fragment) AbstractC12100Xa.A0X(listA112)) == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                C273418w c273418wA02 = AbstractC29061Hl.A02(blockedMembersListItemImplementation2.A02, 67866);
                                                C272118f.A01(16759);
                                                C28565Dct c28565Dct4 = blockedMembersListItemImplementation2.A05;
                                                if (c28565Dct4 == null || (user = c28565Dct4.A03) == null || (str = user.A17) == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                ImmutableList immutableList = C2A7.A06;
                                                String str2 = ((UserKey) AbstractC272018e.A05(66272)).f3830id;
                                                boolean z = c28565Dct4.A08;
                                                Resources resources = blockedMembersListItemImplementation2.A00.getResources();
                                                if (z) {
                                                    c5b7 = AbstractC22770ArN.A00(new DSH(fragment2, c273418wA02, communityExtraDataA0a6, blockedMembersListItemImplementation2, str, str2), blockedMembersListItemImplementation2.A06, AbstractC93744aC.A0k(resources, 2132019294), null);
                                                } else {
                                                    String strA0k = AbstractC93744aC.A0k(resources, 2132019295);
                                                    MigColorScheme migColorScheme5 = blockedMembersListItemImplementation2.A06;
                                                    C24750yX.A0G(migColorScheme5, 1);
                                                    c5b7 = new C5B7(S2B.A01, migColorScheme5, strA0k, null, false);
                                                }
                                                immutableListM412of = AbstractC93734aB.A0y(c5b7);
                                                j2 = c1ye2.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else {
                                                if (this.A0L == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye2 = this.A0D;
                                                    String strA002 = AbstractC165597oP.A00(32);
                                                    c1ye2.A02("messaging.communitymessaging.requesttojoin.requesttojoinlistitem.RequestToJoinListItemImplementation");
                                                    try {
                                                        try {
                                                            C4H2 c4h24 = this.A03;
                                                            if (c4h24 == null || (boolBZU2 = c4h24.BZU(strA002)) == null) {
                                                                int i5 = C1Y5.A00;
                                                                zA002 = (AbstractC26686Chu.A00 != i5 || (bool2 = AbstractC26686Chu.A01) == null) ? AbstractC26686Chu.A00(c1ye2, atomicIntegerA15, i5) : bool2.booleanValue();
                                                            } else {
                                                                zA002 = boolBZU2.booleanValue();
                                                            }
                                                            if (zA002) {
                                                                Integer num4 = this.A0G;
                                                                ThreadSummary threadSummary2 = this.A0B;
                                                                C28565Dct c28565Dct5 = this.A0C;
                                                                if (num4 != null) {
                                                                    if (num4.intValue() != CommunityMemberListSource.A0L.value || threadSummary2 == null || c28565Dct5 == null) {
                                                                        obj4 = obj3;
                                                                    } else {
                                                                        FbUserSession fbUserSession4 = this.A02;
                                                                        Context context5 = this.A00;
                                                                        MigColorScheme migColorScheme6 = this.A0E;
                                                                        C0X0 c0x07 = this.A01;
                                                                        AbstractC93764aE.A0j(1, fbUserSession4, context5, migColorScheme6);
                                                                        RequestToJoinListItemImplementation requestToJoinListItemImplementation = new RequestToJoinListItemImplementation();
                                                                        requestToJoinListItemImplementation.A02 = fbUserSession4;
                                                                        requestToJoinListItemImplementation.A00 = context5;
                                                                        requestToJoinListItemImplementation.A08 = migColorScheme6;
                                                                        requestToJoinListItemImplementation.A01 = c0x07;
                                                                        requestToJoinListItemImplementation.A07 = c28565Dct5;
                                                                        requestToJoinListItemImplementation.A06 = threadSummary2;
                                                                        requestToJoinListItemImplementation.A03 = C273318u.A00(83078);
                                                                        requestToJoinListItemImplementation.A04 = C273318u.A01(context5, 67082);
                                                                        requestToJoinListItemImplementation.A05 = C273518x.A00(83060);
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        this.A08 = requestToJoinListItemImplementation;
                                                                        obj4 = C1Y5.A02;
                                                                    }
                                                                    this.A0L = obj4;
                                                                    C18P.A17(c1ye2);
                                                                }
                                                            }
                                                        } finally {
                                                            th = th;
                                                            j = c1ye2.A00;
                                                            if (!Systrace.A0F(j)) {
                                                            }
                                                            i = -1763805368;
                                                            C0CT.A00(j, i);
                                                            throw th;
                                                        }
                                                    } catch (Exception e3) {
                                                        this.A0L = obj3;
                                                        throw e3;
                                                    }
                                                }
                                                if (this.A0L == obj3) {
                                                    return null;
                                                }
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A04("messaging.communitymessaging.requesttojoin.requesttojoinlistitem.RequestToJoinListItemImplementation", "getAccessories");
                                                RequestToJoinListItemImplementation requestToJoinListItemImplementation2 = this.A08;
                                                C0X0 c0x08 = requestToJoinListItemImplementation2.A01;
                                                if (c0x08 == null || (listA11 = AbstractC22353AkE.A11(c0x08)) == null || (fragment = (Fragment) AbstractC12100Xa.A0W(listA11)) == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                EnumC34141dR enumC34141dR2 = EnumC34141dR.A14;
                                                C2JK c2jk2 = C2JK.SIZE_32;
                                                Context context6 = requestToJoinListItemImplementation2.A00;
                                                String string2 = context6.getString(2132021475);
                                                MigColorScheme migColorScheme7 = requestToJoinListItemImplementation2.A08;
                                                immutableListM412of = ImmutableList.m412of((Object) DAC.A00(enumC34141dR2, c2jk2, new DS3(fragment, requestToJoinListItemImplementation2, 17), migColorScheme7, string2), (Object) DAC.A00(EnumC34141dR.A0t, c2jk2, new DS3(fragment, requestToJoinListItemImplementation2, 18), migColorScheme7, context6.getString(2132017747)));
                                                C24750yX.A0C(immutableListM412of);
                                                j2 = c1ye2.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                        }
                                    }
                                    return immutableListM412of;
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye2.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            } catch (Exception e4) {
                                throw e4;
                            }
                        }
                    }
                } catch (Exception e5) {
                    this.A0K = C1Y5.A03;
                    throw e5;
                }
            } catch (Throwable th4) {
                th = th4;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye2.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x00b9 A[Catch: Exception -> 0x00f7, all -> 0x00fd, TryCatch #1 {Exception -> 0x00f7, blocks: (B:118:0x0021, B:120:0x0025, B:122:0x002b, B:130:0x0047, B:134:0x005c, B:135:0x0060, B:137:0x0069, B:139:0x0073, B:145:0x0085, B:147:0x0089, B:149:0x0099, B:151:0x00a5, B:161:0x00cc, B:162:0x00f4, B:154:0x00aa, B:159:0x00bc, B:158:0x00b9, B:123:0x0030, B:125:0x0036, B:127:0x003a, B:128:0x003f), top: B:218:0x0021, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00cc A[Catch: Exception -> 0x00f7, all -> 0x00fd, TryCatch #1 {Exception -> 0x00f7, blocks: (B:118:0x0021, B:120:0x0025, B:122:0x002b, B:130:0x0047, B:134:0x005c, B:135:0x0060, B:137:0x0069, B:139:0x0073, B:145:0x0085, B:147:0x0089, B:149:0x0099, B:151:0x00a5, B:161:0x00cc, B:162:0x00f4, B:154:0x00aa, B:159:0x00bc, B:158:0x00b9, B:123:0x0030, B:125:0x0036, B:127:0x003a, B:128:0x003f), top: B:218:0x0021, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0114 A[Catch: all -> 0x01da, TRY_LEAVE, TryCatch #2 {all -> 0x01da, blocks: (B:115:0x0010, B:117:0x0015, B:170:0x010b, B:167:0x00fe, B:210:0x01d2, B:211:0x01d5, B:171:0x010e, B:173:0x0114, B:199:0x01b8, B:207:0x01c7, B:174:0x011c, B:176:0x0126, B:178:0x012c, B:180:0x0166, B:182:0x016a, B:188:0x0182, B:194:0x0193, B:195:0x0195, B:198:0x019f, B:197:0x019b, B:192:0x018e, B:185:0x0174, B:202:0x01bf, B:203:0x01c3, B:205:0x01c5, B:118:0x0021, B:120:0x0025, B:122:0x002b, B:130:0x0047, B:134:0x005c, B:135:0x0060, B:137:0x0069, B:139:0x0073, B:145:0x0085, B:147:0x0089, B:149:0x0099, B:151:0x00a5, B:161:0x00cc, B:162:0x00f4, B:154:0x00aa, B:159:0x00bc, B:158:0x00b9, B:123:0x0030, B:125:0x0036, B:127:0x003a, B:128:0x003f, B:164:0x00f8, B:165:0x00fc), top: B:220:0x0010, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01d6 A[DONT_GENERATE] */
    @Override // p000X.E9F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163557ke AwJ(Context context, UBW ubw) {
        long j;
        int i;
        CommunityExtraData communityExtraDataA0a;
        int i2;
        int i3;
        ThreadKey threadKey;
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadParticipant threadParticipantA01;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0D;
        c1ye.A05("messaging.groups.memberlistitem.MemberListItemInterfaceSpec", "getListItem");
        try {
            if (this.A0J == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = this.A0D;
                c1ye2.A02("messaging.communitymessaging.memberlistitem.blockedmembersrowitem.BlockedMembersRowItemImplementation");
                try {
                    try {
                        C4H2 c4h2 = this.A03;
                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.memberlistitem.CommunitymessagingMemberlistitemKillSwitch")) == null) {
                            int i4 = C1Y5.A00;
                            zA00 = (AbstractC26683Chr.A00 != i4 || (bool = AbstractC26683Chr.A01) == null) ? AbstractC26683Chr.A00(c1ye2, atomicIntegerA15, i4) : bool.booleanValue();
                        } else {
                            zA00 = boolBZU.booleanValue();
                        }
                        if (zA00) {
                            Context context2 = this.A00;
                            EnumC28011By enumC28011By = this.A0A;
                            Integer num = this.A0G;
                            FbUserSession fbUserSession = this.A02;
                            ParcelableSecondaryData parcelableSecondaryData = this.A0F;
                            ThreadSummary threadSummary = this.A0B;
                            AbstractC93754aD.A1L(context2, fbUserSession);
                            CommunityExtraData communityExtraDataA0a2 = parcelableSecondaryData != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData) : null;
                            C271918d c271918dA00 = C271918d.A00(67832);
                            ThreadBansModel threadBansModel = parcelableSecondaryData != null ? (ThreadBansModel) ParcelableSecondaryData.A01(parcelableSecondaryData, ThreadBansModel.class, null) : null;
                            if (enumC28011By != null) {
                                AbstractC33038Fiu abstractC33038Fiu = AbstractC33038Fiu.$redex_init_class;
                                int iOrdinal = enumC28011By.ordinal();
                                if (iOrdinal == 16) {
                                    Integer num2 = C1C7.A00;
                                    C29931Lm c29931Lm = new C29931Lm(context2, fbUserSession, 67855);
                                    if (num != null || communityExtraDataA0a2 == null || !((C52712Wn) c29931Lm.get()).A00(50, communityExtraDataA0a2.A00)) {
                                    }
                                } else if (iOrdinal != 17 || num != null || threadBansModel == null || threadBansModel.A00 <= 0 || (!C182188hi.A00(((C182188hi) c271918dA00.get()).A01(fbUserSession, threadSummary)) && ((threadParticipantA01 = ((C182188hi) c271918dA00.get()).A01(fbUserSession, threadSummary)) == null || !threadParticipantA01.A0G))) {
                                    obj = C1Y5.A03;
                                } else {
                                    MigColorScheme migColorScheme = this.A0E;
                                    C28565Dct c28565Dct = this.A0C;
                                    C24750yX.A0G(migColorScheme, 2);
                                    BlockedMembersRowItemImplementation blockedMembersRowItemImplementation = new BlockedMembersRowItemImplementation();
                                    blockedMembersRowItemImplementation.A00 = context2;
                                    blockedMembersRowItemImplementation.A06 = migColorScheme;
                                    blockedMembersRowItemImplementation.A07 = parcelableSecondaryData;
                                    blockedMembersRowItemImplementation.A04 = threadSummary;
                                    blockedMembersRowItemImplementation.A03 = enumC28011By;
                                    blockedMembersRowItemImplementation.A01 = fbUserSession;
                                    blockedMembersRowItemImplementation.A05 = c28565Dct;
                                    blockedMembersRowItemImplementation.A02 = AbstractC22354AkF.A0S();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A06 = blockedMembersRowItemImplementation;
                                    obj = C1Y5.A02;
                                }
                                this.A0J = obj;
                                C18P.A17(c1ye2);
                                if (this.A0J != C1Y5.A03) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.memberlistitem.blockedmembersrowitem.BlockedMembersRowItemImplementation", "getListItem");
                                try {
                                    try {
                                        BlockedMembersRowItemImplementation blockedMembersRowItemImplementation2 = this.A06;
                                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                        ParcelableSecondaryData parcelableSecondaryData2 = blockedMembersRowItemImplementation2.A07;
                                        if (parcelableSecondaryData2 == null || (communityExtraDataA0a = AbstractC22358AkJ.A0a(parcelableSecondaryData2)) == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        Community community = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData2, Community.class, null);
                                        ThreadBansModel threadBansModel2 = (ThreadBansModel) ParcelableSecondaryData.A01(parcelableSecondaryData2, ThreadBansModel.class, null);
                                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                                        c1083656wA0c.A00 = 0L;
                                        int iA04 = c45761zkA0O.A04(EnumC34131dQ.A1m);
                                        MigColorScheme migColorScheme2 = blockedMembersRowItemImplementation2.A06;
                                        c1083656wA0c.A03 = AbstractC27714D0z.A01("", iA04, migColorScheme2.CsG(EnumC44601xd.A09), migColorScheme2.B7P());
                                        Resources resources = context.getResources();
                                        ThreadSummary threadSummary2 = blockedMembersRowItemImplementation2.A04;
                                        if (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null || !threadKey.A17()) {
                                            i2 = 2132023355;
                                            if (C1289065j.A02(communityExtraDataA0a.A07)) {
                                                i2 = 2132033387;
                                            }
                                        } else {
                                            i2 = 2132019071;
                                        }
                                        c1083656wA0c.A08(resources.getString(i2));
                                        if (threadBansModel2 == null) {
                                            if (community != null) {
                                                i3 = community.A02;
                                            }
                                            AbstractC22355AkG.A1S(c1083656wA0c, AbstractC157487a7.A01(migColorScheme2, "", iIntValue));
                                            c1083656wA0c.A04 = new C22959AuW(13, ubw, communityExtraDataA0a, blockedMembersRowItemImplementation2);
                                            c1083656wA0c.A05(migColorScheme2);
                                            InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
                                            C18P.A18(c1ye);
                                            return interfaceC163557keA0W;
                                        }
                                        i3 = threadBansModel2.A00;
                                        Integer numValueOf = Integer.valueOf(i3);
                                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                                        AbstractC22355AkG.A1S(c1083656wA0c, AbstractC157487a7.A01(migColorScheme2, "", iIntValue));
                                        c1083656wA0c.A04 = new C22959AuW(13, ubw, communityExtraDataA0a, blockedMembersRowItemImplementation2);
                                        c1083656wA0c.A05(migColorScheme2);
                                        InterfaceC163557ke interfaceC163557keA0W2 = AbstractC22353AkE.A0W(c1083656wA0c);
                                        C18P.A18(c1ye);
                                        return interfaceC163557keA0W2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                } catch (Exception e2) {
                    this.A0J = C1Y5.A03;
                    throw e2;
                }
            } else if (this.A0J != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
