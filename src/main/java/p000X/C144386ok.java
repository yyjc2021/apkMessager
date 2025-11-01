package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.plugins.reviewbanner.UgcReviewBannerImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.seecommunitybanneractionhandler.GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation;
import com.facebook.messaging.cutover.plugins.openthreadviewbannerctahandler.OpenThreadViewBannerCtaHandlerImplementation;
import com.facebook.messaging.cutover.plugins.secretconversations.e2eethreadviewbannerctahandler.PostCutoverThreadViewBannerCtaHandlerImplementation;
import com.facebook.messaging.groups.plugins.core.banner.highlightssetting.actionhandler.HighlightsSettingBannerActionHandler;
import com.facebook.messaging.groups.plugins.core.msys.thread.banner.actionhandler.GroupJoinRequestBannerActionHandler;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.livelocation.plugins.core.msys.thread.banner.actionhandler.LiveLocationBannerActionHandler;
import com.facebook.messaging.marketplace.banner.plugins.msys.thread.actionhandler.MarketplaceMsysBannerActionHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.communitymessaging.plugins.ccdeprecationbannercta.MessengerCommunitiesCCDeprecationBannerCTAHandlerImpl;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.messaging.msys.thread.plugins.banner.actionhandler.disappearingmessagepromotion.DisappearingMessagePromotionBannerActionHandler;
import com.facebook.messaging.msys.thread.plugins.banner.actionhandler.quickpromotion.QuickPromotionTopBannerActionHandler;
import com.facebook.messaging.msys.thread.wellbeing.plugins.unsend.bannercta.UnsendBannerCTAHandlerImplementation;
import com.facebook.messaging.neo.plugins.banner.parentdashboard.ViewParentDashboardActionHandler;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;
import com.facebook.messaging.pinnedmessages.plugins.production.banneractionhandler.PinnedMessagesMsysBannerActionHandler;
import com.facebook.messaging.wellbeing.ondevicenudity.plugins.banners.cta.receiver.ODNCBannerReceiverCtaHandler;
import com.facebook.messaging.wellbeing.ondevicenudity.plugins.banners.cta.sender.ODNCBannerSenderCtaHandler;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.msys.msysthreadviewbannerctahandler.MsysThreadViewBannerCtaHandlerImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.msysbanneractionhandler.MessageRequestMsysBannerHandler;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.6ok */
/* loaded from: classes4.dex */
public final class C144386ok implements InterfaceC22212Ahp {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C62082rd A03;
    public final ThreadKey A04;
    public final EBH A05;
    public final InterfaceC164637mW A06;
    public final C0K4 A07;

    public C144386ok(Context context, C0X0 c0x0, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, EBH ebh, InterfaceC164637mW interfaceC164637mW) {
        C24750yX.A0G(c62082rd, 2);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(ebh, 6);
        this.A00 = context;
        this.A03 = c62082rd;
        this.A04 = threadKey;
        this.A06 = interfaceC164637mW;
        this.A02 = fbUserSession;
        this.A05 = ebh;
        this.A01 = c0x0;
        this.A07 = AnonymousClass016.A00(C0RG.A0C, new C186648qN(this, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.xapp.messaging.map.HeterogeneousMap] */
    /* JADX WARN: Type inference failed for: r3v12, types: [X.1YE] */
    @Override // p000X.InterfaceC22212Ahp
    public void AOv(HeterogeneousMap heterogeneousMap, Long l, String str, int i) {
        long j;
        boolean zA0F;
        int i2;
        InterfaceC22035AeX interfaceC22035AeX;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zBooleanValue;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        String str2;
        int i3;
        C2BT c2btA00;
        C4Bx c187978st;
        boolean zBooleanValue2;
        Object obj4;
        Boolean boolBZU4;
        boolean zBooleanValue3;
        Boolean bool4;
        Boolean boolBZU5;
        boolean zA003;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU6;
        boolean zA004;
        Boolean bool6;
        Object obj6;
        Boolean boolBZU7;
        AtomicReference atomicReference;
        int i4;
        C6FS c6fsA00 = C7VE.A00(str);
        NPQ npq = ((C7XY) C18N.A0q(this.A07)).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = npq.A0K;
        c1ye.A05("messaging.msys.thread.banner.actionhandler.ThreadViewBannerActionHandlerInterfaceSpec", "handleCtaClick");
        C1YE c1ye2 = i;
        try {
            try {
                try {
                    if (c1ye2 != 9) {
                        C1YE c1ye3 = heterogeneousMap;
                        if (c1ye2 == 11) {
                            if (NPQ.A04(npq)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.msys.thread.wellbeing.unsend.bannercta.UnsendBannerCTAHandlerImplementation", "handleCtaClick");
                                UnsendBannerCTAHandlerImplementation unsendBannerCTAHandlerImplementation = npq.A0H;
                                if (c6fsA00.ordinal() == 13) {
                                    AbstractC272018e.A05(148149);
                                    FbUserSession fbUserSession = unsendBannerCTAHandlerImplementation.A01;
                                    ThreadKey threadKey = unsendBannerCTAHandlerImplementation.A02;
                                    C18O.A1K(fbUserSession, 0, threadKey);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    Context context = unsendBannerCTAHandlerImplementation.A00;
                                    C24750yX.A0G(context, 0);
                                    AbstractC272018e.A05(147809);
                                    MXF mxf = (MXF) AbstractC272018e.A07(context, 131399);
                                    Integer num = C0RG.A00;
                                    C24750yX.A0G(num, 3);
                                    mxf.A02.A02(threadKey).A03(new C190788yZ(2, context, num, fbUserSession, mxf));
                                    C9I9 c9i9 = (C9I9) c1ye3.A00(C9I9.A02);
                                    UnsendBannerCTAHandlerImplementation.A00(unsendBannerCTAHandlerImplementation, c9i9 != null ? c9i9.A00 : -1L);
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 10001) {
                            if (NPQ.A05(npq)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation", "handleCtaClick");
                                ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation = npq.A0N;
                                if (proactiveWarningOpenThreadBannerCtaHandlerImplementation.A0A.get() == null) {
                                    int iOrdinal = c6fsA00.ordinal();
                                    if (iOrdinal == 12) {
                                        atomicReference = proactiveWarningOpenThreadBannerCtaHandlerImplementation.A0A;
                                        i4 = 36;
                                    } else if (iOrdinal == 11) {
                                        atomicReference = proactiveWarningOpenThreadBannerCtaHandlerImplementation.A0A;
                                        i4 = 35;
                                    }
                                    atomicReference.set(new C22446Alm(proactiveWarningOpenThreadBannerCtaHandlerImplementation, i4));
                                    ProactiveWarningOpenThreadBannerCtaHandlerImplementation.A00(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A00, proactiveWarningOpenThreadBannerCtaHandlerImplementation.A08, proactiveWarningOpenThreadBannerCtaHandlerImplementation);
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 8) {
                            if (NPQ.A03(npq)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.msys.thread.banner.actionhandler.quickpromotion.QuickPromotionTopBannerActionHandler", "handleCtaClick");
                                QuickPromotionTopBannerActionHandler quickPromotionTopBannerActionHandler = npq.A0G;
                                C23Q c23q = (C23Q) AbstractC29061Hl.A06(quickPromotionTopBannerActionHandler.A01, 115545);
                                if (c6fsA00 == C6FS.A1g && l != null) {
                                    c23q.A03(quickPromotionTopBannerActionHandler.A00, AbstractC93744aC.A0Y(l), AbstractC93744aC.A0n(quickPromotionTopBannerActionHandler.A02), quickPromotionTopBannerActionHandler.A04, quickPromotionTopBannerActionHandler.A05);
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 5) {
                            if (npq.A0Z == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye4 = npq.A0K;
                                String strA00 = AbstractC165597oP.A00(172);
                                c1ye4.A02("messaging.msys.thread.banner.actionhandler.disappearingmessagepromotion.DisappearingMessagePromotionBannerActionHandler");
                                try {
                                    try {
                                        C4H2 c4h2 = npq.A04;
                                        if (c4h2 == null || (boolBZU7 = c4h2.BZU(strA00)) == null) {
                                            int i5 = C1Y5.A00;
                                            zA004 = (AbstractC47580Mkk.A00 != i5 || (bool6 = AbstractC47580Mkk.A01) == null) ? AbstractC47580Mkk.A00(c1ye4, atomicIntegerA15, i5) : bool6.booleanValue();
                                        } else {
                                            zA004 = boolBZU7.booleanValue();
                                        }
                                        if (zA004) {
                                            Context context2 = npq.A00;
                                            FbUserSession fbUserSession2 = npq.A02;
                                            C62082rd c62082rd = npq.A03;
                                            ThreadKey threadKey2 = npq.A0D;
                                            InterfaceC164637mW interfaceC164637mW = npq.A0R;
                                            C24750yX.A0H(context2, 1, fbUserSession2);
                                            C18O.A1M(c62082rd, 3, threadKey2);
                                            C24750yX.A0G(interfaceC164637mW, 5);
                                            DisappearingMessagePromotionBannerActionHandler disappearingMessagePromotionBannerActionHandler = new DisappearingMessagePromotionBannerActionHandler();
                                            disappearingMessagePromotionBannerActionHandler.A00 = context2;
                                            disappearingMessagePromotionBannerActionHandler.A01 = fbUserSession2;
                                            disappearingMessagePromotionBannerActionHandler.A02 = c62082rd;
                                            disappearingMessagePromotionBannerActionHandler.A03 = threadKey2;
                                            disappearingMessagePromotionBannerActionHandler.A04 = interfaceC164637mW;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A0F = disappearingMessagePromotionBannerActionHandler;
                                            obj6 = C1Y5.A02;
                                        } else {
                                            obj6 = C1Y5.A03;
                                        }
                                        npq.A0Z = obj6;
                                        C18P.A17(c1ye4);
                                    } catch (Exception e) {
                                        npq.A0Z = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye4.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (npq.A0Z != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.msys.thread.banner.actionhandler.disappearingmessagepromotion.DisappearingMessagePromotionBannerActionHandler", "handleCtaClick");
                                DisappearingMessagePromotionBannerActionHandler disappearingMessagePromotionBannerActionHandler2 = npq.A0F;
                                if (c6fsA00 == C6FS.A0n) {
                                    disappearingMessagePromotionBannerActionHandler2.A04.BdT(disappearingMessagePromotionBannerActionHandler2.A02, disappearingMessagePromotionBannerActionHandler2.A03, 1011);
                                }
                                C9I9 c9i92 = (C9I9) c1ye3.A00(C9I9.A02);
                                if (c9i92 != null) {
                                    ((C37781kC) AbstractC29061Hl.A06(disappearingMessagePromotionBannerActionHandler2.A01, 65700)).A0I(new MailboxCallback() { // from class: X.7d0
                                        @Override // com.facebook.msys.mca.MailboxCallback
                                        public /* bridge */ /* synthetic */ void onCompletion(Object obj7) {
                                            if (AnonymousClass001.A1U(obj7)) {
                                                return;
                                            }
                                            C18960nH.A0F("DisappearingMessagePromotionBannerActionHandler", "failed to send banner dismiss action");
                                        }
                                    }, c9i92.A00);
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 10011) {
                            if (NPQ.A02(npq)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.marketplace.banner.msys.thread.actionhandler.MarketplaceMsysBannerActionHandler", "handleCtaClick");
                                MarketplaceMsysBannerActionHandler marketplaceMsysBannerActionHandler = npq.A0C;
                                ((S1Z) C18N.A0q(marketplaceMsysBannerActionHandler.A04)).A02(marketplaceMsysBannerActionHandler.A00, marketplaceMsysBannerActionHandler.A02.getParentFragmentManager(), marketplaceMsysBannerActionHandler.A03, null, l, c6fsA00.actionName, null);
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 10013) {
                            if (npq.A0T == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye5 = npq.A0K;
                                String strA002 = AbstractC165597oP.A00(164);
                                c1ye5.A02("messaging.communitymessaging.groupchatupgrades.seecommunitybanneractionhandler.GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation");
                                try {
                                    try {
                                        C4H2 c4h22 = npq.A04;
                                        if (c4h22 == null || (boolBZU6 = c4h22.BZU(strA002)) == null) {
                                            int i6 = C1Y5.A00;
                                            zA003 = (LCQ.A00 != i6 || (bool5 = LCQ.A01) == null) ? LCQ.A00(c1ye5, atomicIntegerA15, i6) : bool5.booleanValue();
                                        } else {
                                            zA003 = boolBZU6.booleanValue();
                                        }
                                        if (zA003) {
                                            Context context3 = npq.A00;
                                            ThreadKey threadKey3 = npq.A0D;
                                            FbUserSession fbUserSession3 = npq.A02;
                                            C24750yX.A0H(context3, 1, threadKey3);
                                            C24750yX.A0G(fbUserSession3, 3);
                                            GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation groupChatUpgradeSeeCommunityBannerActionHandlerImplementation = new GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation();
                                            groupChatUpgradeSeeCommunityBannerActionHandlerImplementation.A00 = context3;
                                            groupChatUpgradeSeeCommunityBannerActionHandlerImplementation.A02 = threadKey3;
                                            groupChatUpgradeSeeCommunityBannerActionHandlerImplementation.A01 = fbUserSession3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A06 = groupChatUpgradeSeeCommunityBannerActionHandlerImplementation;
                                            obj5 = C1Y5.A02;
                                        } else {
                                            obj5 = C1Y5.A03;
                                        }
                                        npq.A0T = obj5;
                                        C18P.A17(c1ye5);
                                    } catch (Exception e2) {
                                        npq.A0T = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye5.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (npq.A0T != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.groupchatupgrades.seecommunitybanneractionhandler.GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation", "handleCtaClick");
                                GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation groupChatUpgradeSeeCommunityBannerActionHandlerImplementation2 = npq.A06;
                                if (c6fsA00 == C6FS.A0u) {
                                    C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                                    ThreadKey threadKey4 = groupChatUpgradeSeeCommunityBannerActionHandlerImplementation2.A02;
                                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey4), null, "see_community_cta", "group_chat_thread_view", "navigate_to_community", "messenger", null, null));
                                    ((C52742Wq) AbstractC29061Hl.A06(groupChatUpgradeSeeCommunityBannerActionHandlerImplementation2.A01, 65699)).A00(null, threadKey4.A04).addResultCallback(new C22414AlE((C27800D4x) AbstractC272018e.A05(83051), groupChatUpgradeSeeCommunityBannerActionHandlerImplementation2, 3));
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 16) {
                            if (npq.A0V == null) {
                                try {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye3 = npq.A0K;
                                    c1ye3.A02("messaging.encryptedbackups.nvrestorethreadbanner.ctahandler.EbNetworkVerificationRestoreThreadBannerCtaHandler");
                                    try {
                                        C4H2 c4h23 = npq.A04;
                                        if (c4h23 == null || (boolBZU5 = c4h23.BZU("com.facebook.messaging.encryptedbackups.plugins.nvrestorethreadbanner.EncryptedbackupsNvrestorethreadbannerKillSwitch")) == null) {
                                            int i7 = C1Y5.A00;
                                            int i8 = AbstractC155437Nq.A00;
                                            if (i8 != i7 || (bool4 = AbstractC155437Nq.A01) == null) {
                                                if (AbstractC155437Nq.A01 == null || i8 != i7) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye3.A03("messaging.encryptedbackups.nvrestorethreadbanner.EncryptedbackupsNvrestorethreadbannerKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC155437Nq.A01 = true;
                                                            AbstractC155437Nq.A00 = i7;
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                zBooleanValue3 = AbstractC155437Nq.A01.booleanValue();
                                            } else {
                                                zBooleanValue3 = bool4.booleanValue();
                                            }
                                        } else {
                                            zBooleanValue3 = boolBZU5.booleanValue();
                                        }
                                        if (zBooleanValue3) {
                                            C24750yX.A0G(npq.A02, 0);
                                            C272118f.A01(67221);
                                        }
                                        npq.A0V = C1Y5.A03;
                                        C18P.A17(c1ye3);
                                    } catch (Exception e4) {
                                        npq.A0V = C1Y5.A03;
                                        throw e4;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye3.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (npq.A0V != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.nvrestorethreadbanner.ctahandler.EbNetworkVerificationRestoreThreadBannerCtaHandler", "handleCtaClick");
                                if (c6fsA00 == C6FS.A1X) {
                                    String.valueOf(l);
                                    throw AnonymousClass001.A0R("networkVerificationKeyManager$delegate");
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 10020) {
                            if (npq.A0U == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye6 = npq.A0K;
                                String strA003 = AbstractC165597oP.A00(50);
                                c1ye6.A02("messaging.cutover.openthreadviewbannerctahandler.OpenThreadViewBannerCtaHandlerImplementation");
                                try {
                                    try {
                                        C4H2 c4h24 = npq.A04;
                                        if (c4h24 == null || (boolBZU4 = c4h24.BZU(strA003)) == null) {
                                            int i9 = C1Y5.A00;
                                            Boolean boolA00 = AbstractC182668ik.A00(i9);
                                            zBooleanValue2 = boolA00 != null ? boolA00.booleanValue() : AbstractC182668ik.A01(c1ye6, atomicIntegerA15, i9);
                                        } else {
                                            zBooleanValue2 = boolBZU4.booleanValue();
                                        }
                                        if (zBooleanValue2) {
                                            Context context4 = npq.A00;
                                            ThreadKey threadKey5 = npq.A0D;
                                            FbUserSession fbUserSession4 = npq.A02;
                                            C24750yX.A0H(context4, 1, threadKey5);
                                            C24750yX.A0G(fbUserSession4, 3);
                                            OpenThreadViewBannerCtaHandlerImplementation openThreadViewBannerCtaHandlerImplementation = new OpenThreadViewBannerCtaHandlerImplementation();
                                            openThreadViewBannerCtaHandlerImplementation.A00 = context4;
                                            openThreadViewBannerCtaHandlerImplementation.A02 = threadKey5;
                                            openThreadViewBannerCtaHandlerImplementation.A01 = fbUserSession4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A07 = openThreadViewBannerCtaHandlerImplementation;
                                            obj4 = C1Y5.A02;
                                        } else {
                                            obj4 = C1Y5.A03;
                                        }
                                        npq.A0U = obj4;
                                        C18P.A17(c1ye6);
                                    } catch (Exception e5) {
                                        npq.A0U = C1Y5.A03;
                                        throw e5;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    j = c1ye6.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (npq.A0U != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.cutover.openthreadviewbannerctahandler.OpenThreadViewBannerCtaHandlerImplementation", "handleCtaClick");
                                OpenThreadViewBannerCtaHandlerImplementation openThreadViewBannerCtaHandlerImplementation2 = npq.A07;
                                int iOrdinal2 = c6fsA00.ordinal();
                                if (iOrdinal2 == 101) {
                                    Context context5 = openThreadViewBannerCtaHandlerImplementation2.A00;
                                    C2BR c2br = (C2BR) C273318u.A05(context5, 66826);
                                    UserKey userKeyA0P = AbstractC93744aC.A0P(openThreadViewBannerCtaHandlerImplementation2.A02.A02);
                                    FbUserSession fbUserSession5 = openThreadViewBannerCtaHandlerImplementation2.A01;
                                    C24750yX.A0F(userKeyA0P);
                                    c2btA00 = c2br.A00(context5, fbUserSession5, userKeyA0P);
                                    C2BK c2bk = (C2BK) AbstractC29061Hl.A06(fbUserSession5, 66825);
                                    C2BW c2bw = (C2BW) AbstractC29061Hl.A04(openThreadViewBannerCtaHandlerImplementation2.A00, fbUserSession5, 69180);
                                    c2btA00.A01 = new C187188rL(new C187188rL(c2bw.A00(c2bw.A01(C2BX.A00)), c2bk, 1), c2bk, 0);
                                    c187978st = new C187978st(openThreadViewBannerCtaHandlerImplementation2, 1);
                                } else if (iOrdinal2 != 103) {
                                    C18960nH.A0E("OpenThreadViewBannerCtaHandlerImplementation", AnonymousClass001.A0Z(c6fsA00, "Unknown CTA action ", AnonymousClass001.A0k()));
                                    C18P.A18(c1ye);
                                } else {
                                    C139736gO c139736gO = (C139736gO) AbstractC272018e.A05(67786);
                                    ThreadKey threadKey6 = openThreadViewBannerCtaHandlerImplementation2.A02;
                                    c139736gO.A0H(threadKey6, AbstractC93734aB.A15(threadKey6), false);
                                    C33750Fuz c33750Fuz = (C33750Fuz) AbstractC93744aC.A0c(openThreadViewBannerCtaHandlerImplementation2.A00, 1, 82913);
                                    C22395Akv c22395Akv = new C22395Akv(openThreadViewBannerCtaHandlerImplementation2, 8);
                                    C2BR c2br2 = (C2BR) C273318u.A05(c33750Fuz.A00, 66826);
                                    UserKey userKeyA0P2 = AbstractC93744aC.A0P(threadKey6.A02);
                                    C24750yX.A0F(userKeyA0P2);
                                    c2btA00 = c2br2.A01(userKeyA0P2);
                                    c187978st = new C35080GkE(c33750Fuz, threadKey6, c22395Akv);
                                }
                                c2btA00.A01(c187978st);
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 18) {
                            if (NPQ.A00(npq)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.cutover.secretconversations.e2eethreadviewbannerctahandler.PostCutoverThreadViewBannerCtaHandlerImplementation", "handleCtaClick");
                                PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation = npq.A08;
                                int iOrdinal3 = c6fsA00.ordinal();
                                if (iOrdinal3 != 104) {
                                    i3 = iOrdinal3 == 102 ? 14 : 12;
                                    C18P.A18(c1ye);
                                }
                                PostCutoverThreadViewBannerCtaHandlerImplementation.A01(postCutoverThreadViewBannerCtaHandlerImplementation, new C22395Akv(postCutoverThreadViewBannerCtaHandlerImplementation, i3));
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 10025) {
                            if (npq.A0Y == null) {
                                try {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye3 = npq.A0K;
                                    c1ye3.A02("messaging.msys.thread.communitymessaging.ccdeprecationbannercta.MessengerCommunitiesCCDeprecationBannerCTAHandlerImpl");
                                    try {
                                        C4H2 c4h25 = npq.A04;
                                        if (c4h25 == null || (boolBZU3 = c4h25.BZU("com.facebook.messaging.msys.thread.communitymessaging.plugins.MsysThreadCommunitymessagingKillSwitch")) == null) {
                                            int i10 = C1Y5.A00;
                                            int i11 = C7OC.A00;
                                            if (i11 != i10 || (bool3 = C7OC.A01) == null) {
                                                if (C7OC.A01 == null || i11 != i10) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye3.A03("messaging.msys.thread.communitymessaging.MsysThreadCommunitymessagingKillSwitch");
                                                    try {
                                                        try {
                                                            C7OC.A01 = true;
                                                            C7OC.A00 = i10;
                                                            c1ye3.A01();
                                                        } catch (Exception e6) {
                                                            throw e6;
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                zBooleanValue = C7OC.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool3.booleanValue();
                                            }
                                        } else {
                                            zBooleanValue = boolBZU3.booleanValue();
                                        }
                                        if (zBooleanValue) {
                                            Context context6 = npq.A00;
                                            FbUserSession fbUserSession6 = npq.A02;
                                            ThreadKey threadKey7 = npq.A0D;
                                            C24750yX.A0H(context6, 1, fbUserSession6);
                                            C24750yX.A0G(threadKey7, 3);
                                            MessengerCommunitiesCCDeprecationBannerCTAHandlerImpl messengerCommunitiesCCDeprecationBannerCTAHandlerImpl = new MessengerCommunitiesCCDeprecationBannerCTAHandlerImpl();
                                            messengerCommunitiesCCDeprecationBannerCTAHandlerImpl.A00 = context6;
                                            messengerCommunitiesCCDeprecationBannerCTAHandlerImpl.A01 = fbUserSession6;
                                            messengerCommunitiesCCDeprecationBannerCTAHandlerImpl.A03 = threadKey7;
                                            messengerCommunitiesCCDeprecationBannerCTAHandlerImpl.A02 = AbstractC29061Hl.A02(fbUserSession6, 69484);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A0E = messengerCommunitiesCCDeprecationBannerCTAHandlerImpl;
                                            obj3 = C1Y5.A02;
                                        } else {
                                            obj3 = C1Y5.A03;
                                        }
                                        npq.A0Y = obj3;
                                        C18P.A17(c1ye3);
                                    } catch (Exception e7) {
                                        npq.A0Y = C1Y5.A03;
                                        throw e7;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye2.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (npq.A0Y != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.msys.thread.communitymessaging.ccdeprecationbannercta.MessengerCommunitiesCCDeprecationBannerCTAHandlerImpl", "handleCtaClick");
                                MessengerCommunitiesCCDeprecationBannerCTAHandlerImpl messengerCommunitiesCCDeprecationBannerCTAHandlerImpl2 = npq.A0E;
                                C9I8 c9i8 = (C9I8) c1ye3.A00(C9I8.A02);
                                if (c9i8 != null && c6fsA00 == C6FS.A0X && l != null) {
                                    long jLongValue = l.longValue();
                                    if (jLongValue == 1) {
                                        str2 = c9i8.A00;
                                    } else if (jLongValue == 2) {
                                        str2 = c9i8.A01;
                                    }
                                    AbstractC47185Mdt.A00(messengerCommunitiesCCDeprecationBannerCTAHandlerImpl2.A00, str2);
                                    C206769rK c206769rK = (C206769rK) C273418w.A0D(messengerCommunitiesCCDeprecationBannerCTAHandlerImpl2.A02);
                                    ThreadKey threadKey8 = messengerCommunitiesCCDeprecationBannerCTAHandlerImpl2.A03;
                                    C24750yX.A0G(threadKey8, 0);
                                    C22445All c22445All = new C22445All(c206769rK, 38);
                                    if (C24750yX.areEqual(c206769rK.A01, threadKey8)) {
                                        c22445All.invoke();
                                    }
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 12) {
                            if (npq.A0c == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye7 = npq.A0K;
                                c1ye7.A02("messaging.wellbeing.ondevicenudity.banners.cta.receiver.ODNCBannerReceiverCtaHandler");
                                try {
                                    try {
                                        C4H2 c4h26 = npq.A04;
                                        if (c4h26 == null || (boolBZU2 = c4h26.BZU("com.facebook.messaging.wellbeing.ondevicenudity.plugins.banners.WellbeingOndevicenudityBannersKillSwitch")) == null) {
                                            int i12 = C1Y5.A00;
                                            zA002 = (C7X6.A00 != i12 || (bool2 = C7X6.A01) == null) ? C7X6.A00(c1ye7, atomicIntegerA15, i12) : bool2.booleanValue();
                                        } else {
                                            zA002 = boolBZU2.booleanValue();
                                        }
                                        if (zA002) {
                                            Context context7 = npq.A00;
                                            FbUserSession fbUserSession7 = npq.A02;
                                            C0X0 c0x0 = npq.A01;
                                            C62082rd c62082rd2 = npq.A03;
                                            C24750yX.A0H(context7, 1, fbUserSession7);
                                            C24750yX.A0G(c62082rd2, 4);
                                            ODNCBannerReceiverCtaHandler oDNCBannerReceiverCtaHandler = new ODNCBannerReceiverCtaHandler();
                                            oDNCBannerReceiverCtaHandler.A00 = context7;
                                            oDNCBannerReceiverCtaHandler.A02 = fbUserSession7;
                                            oDNCBannerReceiverCtaHandler.A01 = c0x0;
                                            oDNCBannerReceiverCtaHandler.A03 = c62082rd2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A0L = oDNCBannerReceiverCtaHandler;
                                            obj2 = C1Y5.A02;
                                        } else {
                                            obj2 = C1Y5.A03;
                                        }
                                        npq.A0c = obj2;
                                        C18P.A17(c1ye7);
                                    } catch (Exception e8) {
                                        npq.A0c = C1Y5.A03;
                                        throw e8;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    j = c1ye7.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            }
                            if (npq.A0c != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.ondevicenudity.banners.cta.receiver.ODNCBannerReceiverCtaHandler", "handleCtaClick");
                                ODNCBannerReceiverCtaHandler oDNCBannerReceiverCtaHandler2 = npq.A0L;
                                int iOrdinal4 = c6fsA00.ordinal();
                                if (iOrdinal4 != 124) {
                                    if (iOrdinal4 == 0) {
                                        AnonymousClass289 anonymousClass289 = AIF.A02;
                                        AIF aif = (AIF) c1ye3.A00(anonymousClass289);
                                        String str3 = aif != null ? aif.A01 : null;
                                        AIF aif2 = (AIF) c1ye3.A00(anonymousClass289);
                                        InterfaceC22035AeX interfaceC22035AeX2 = aif2 != null ? aif2.A00 : null;
                                        if (oDNCBannerReceiverCtaHandler2.A01 != null && str3 != null) {
                                            Context context8 = oDNCBannerReceiverCtaHandler2.A00;
                                            ((C2BR) C273318u.A05(context8, 66826)).A00(context8, oDNCBannerReceiverCtaHandler2.A02, C18N.A0a(str3)).A02(new AC1(C273318u.A01(context8, 99573), oDNCBannerReceiverCtaHandler2, interfaceC22035AeX2));
                                        } else if (interfaceC22035AeX2 != null) {
                                            interfaceC22035AeX2.Br7(0L);
                                        }
                                    }
                                } else if (C0A0.A00(oDNCBannerReceiverCtaHandler2.A00) != null) {
                                    AbstractC272018e.A05(82107);
                                    D11.A00(AbstractC44921yC.A00(oDNCBannerReceiverCtaHandler2.A03.mView), false);
                                    AIF aif3 = (AIF) c1ye3.A00(AIF.A02);
                                    if (aif3 != null && (interfaceC22035AeX = aif3.A00) != null) {
                                        interfaceC22035AeX.Br7(0L);
                                    }
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 13) {
                            if (npq.A0d == null) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye = npq.A0K;
                                c1ye.A02("messaging.wellbeing.ondevicenudity.banners.cta.sender.ODNCBannerSenderCtaHandler");
                                try {
                                    try {
                                        C4H2 c4h27 = npq.A04;
                                        if (c4h27 == null || (boolBZU = c4h27.BZU("com.facebook.messaging.wellbeing.ondevicenudity.plugins.banners.WellbeingOndevicenudityBannersKillSwitch")) == null) {
                                            int i13 = C1Y5.A00;
                                            zA00 = (C7X6.A00 != i13 || (bool = C7X6.A01) == null) ? C7X6.A00(c1ye, atomicIntegerA15, i13) : bool.booleanValue();
                                        } else {
                                            zA00 = boolBZU.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context9 = npq.A00;
                                            C62082rd c62082rd3 = npq.A03;
                                            C24750yX.A0H(context9, 1, c62082rd3);
                                            ODNCBannerSenderCtaHandler oDNCBannerSenderCtaHandler = new ODNCBannerSenderCtaHandler();
                                            oDNCBannerSenderCtaHandler.A00 = context9;
                                            oDNCBannerSenderCtaHandler.A01 = c62082rd3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A0M = oDNCBannerSenderCtaHandler;
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        npq.A0d = obj;
                                        C18P.A17(c1ye);
                                    } catch (Exception e9) {
                                        npq.A0d = C1Y5.A03;
                                        throw e9;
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
                            if (npq.A0d != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.ondevicenudity.banners.cta.sender.ODNCBannerSenderCtaHandler", "handleCtaClick");
                                ODNCBannerSenderCtaHandler oDNCBannerSenderCtaHandler2 = npq.A0M;
                                if (c6fsA00 == C6FS.A1Y && C0A0.A00(oDNCBannerSenderCtaHandler2.A00) != null) {
                                    AbstractC272018e.A05(82107);
                                    D11.A00(AbstractC44921yC.A00(oDNCBannerSenderCtaHandler2.A01.mView), true);
                                    AIF aif4 = (AIF) c1ye3.A00(AIF.A02);
                                    if (aif4 != null && (interfaceC22035AeX = aif4.A00) != null) {
                                        interfaceC22035AeX.Br7(0L);
                                    }
                                }
                                C18P.A18(c1ye);
                            }
                        } else if (c1ye2 == 10028 && NPQ.A01(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.banner.highlightssetting.actionhandler.HighlightsSettingBannerActionHandler", "handleCtaClick");
                            npq.A09.A00();
                            C18P.A18(c1ye);
                        }
                    } else if (NPQ.A06(npq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.msys.msysthreadviewbannerctahandler.MsysThreadViewBannerCtaHandlerImplementation", "handleCtaClick");
                        MsysThreadViewBannerCtaHandlerImplementation msysThreadViewBannerCtaHandlerImplementation = npq.A0O;
                        int iOrdinal5 = c6fsA00.ordinal();
                        if (iOrdinal5 == 12) {
                            Context context10 = msysThreadViewBannerCtaHandlerImplementation.A00;
                            ((C142886mD) C273318u.A05(context10, 66215)).A05(context10, msysThreadViewBannerCtaHandlerImplementation.A01, msysThreadViewBannerCtaHandlerImplementation.A02, msysThreadViewBannerCtaHandlerImplementation.A03);
                        } else if (iOrdinal5 == 11) {
                            C142886mD c142886mD = (C142886mD) C273318u.A05(msysThreadViewBannerCtaHandlerImplementation.A00, 66215);
                            FbUserSession fbUserSession8 = msysThreadViewBannerCtaHandlerImplementation.A01;
                            ThreadKey threadKey9 = msysThreadViewBannerCtaHandlerImplementation.A03;
                            C18O.A1K(fbUserSession8, 0, threadKey9);
                            C273418w.A0G(c142886mD.A05);
                            if (C18N.A1X(C1CO.A0A(fbUserSession8), 36315060885398957L)) {
                                C24750yX.A0F(((CBQ) AbstractC93754aD.A0m(c142886mD.A00, fbUserSession8, 69073)).A00(new EGD(5, fbUserSession8, threadKey9, c142886mD), threadKey9.A01));
                            } else {
                                C142886mD.A00(fbUserSession8, threadKey9, c142886mD, null);
                            }
                        }
                        C18P.A18(c1ye);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    if (!zA0F) {
                        throw th;
                    }
                    i2 = 820237276;
                }
            } catch (Exception e10) {
                throw e10;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC22212Ahp
    public void BQa(HeterogeneousMap heterogeneousMap, int i) {
        C24750yX.A0G(heterogeneousMap, 1);
        NPQ npq = ((C7XY) C18N.A0q(this.A07)).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = npq.A0K;
        c1ye.A05("messaging.msys.thread.banner.actionhandler.ThreadViewBannerActionHandlerInterfaceSpec", "handleOnInvisible");
        if (i == 4) {
            try {
                if (NPQ.A07(npq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadview.msysbanneractionhandler.MessageRequestMsysBannerHandler", "handleOnInvisible");
                    try {
                        try {
                            AbstractC42831uN.A04(null, npq.A0P.A07);
                            C18P.A18(c1ye);
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x007e A[Catch: Exception -> 0x014a, all -> 0x014c, TryCatch #2 {all -> 0x014c, blocks: (B:64:0x0033, B:66:0x004c, B:68:0x006b, B:70:0x007e, B:102:0x014b, B:76:0x00a9, B:78:0x00b5, B:84:0x00e0, B:86:0x00e8, B:87:0x00ec, B:93:0x0112, B:99:0x0132), top: B:111:0x0022, outer: #0, inners: #1 }] */
    @Override // p000X.InterfaceC22212Ahp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BQb(HeterogeneousMap heterogeneousMap, int i) {
        C24750yX.A0G(heterogeneousMap, 1);
        NPQ npq = ((C7XY) C18N.A0q(this.A07)).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = npq.A0K;
        c1ye.A05("messaging.msys.thread.banner.actionhandler.ThreadViewBannerActionHandlerInterfaceSpec", "handleOnVisible");
        try {
            try {
                try {
                    if (i == 9) {
                        if (NPQ.A06(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.msys.msysthreadviewbannerctahandler.MsysThreadViewBannerCtaHandlerImplementation", "handleOnVisible");
                            MsysThreadViewBannerCtaHandlerImplementation msysThreadViewBannerCtaHandlerImplementation = npq.A0O;
                            AbstractC272018e.A05(67134);
                            FbUserSession fbUserSession = msysThreadViewBannerCtaHandlerImplementation.A01;
                            if (C18N.A1X(C1CO.A0A(fbUserSession), 36315060885398957L)) {
                                C142886mD c142886mD = (C142886mD) C273318u.A05(msysThreadViewBannerCtaHandlerImplementation.A00, 66215);
                                ThreadKey threadKey = msysThreadViewBannerCtaHandlerImplementation.A03;
                                AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                                C273418w.A0G(c142886mD.A05);
                                if (!C18N.A1X(C1CO.A0A(fbUserSession), 36315060885398957L)) {
                                    if (C18N.A1V(C1DO.A0A, C273418w.A09(c142886mD.A02), 36324256409343442L)) {
                                        ((CBQ) AbstractC93754aD.A0m(c142886mD.A00, fbUserSession, 69073)).A00(new EGD(6, fbUserSession, threadKey, c142886mD), threadKey.A01);
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 8) {
                        if (NPQ.A03(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.thread.banner.actionhandler.quickpromotion.QuickPromotionTopBannerActionHandler", "handleOnVisible");
                            QuickPromotionTopBannerActionHandler quickPromotionTopBannerActionHandler = npq.A0G;
                            C9I9 c9i9 = (C9I9) heterogeneousMap.A00(C9I9.A02);
                            if (c9i9 != null) {
                                ((C23Q) AbstractC29061Hl.A06(quickPromotionTopBannerActionHandler.A01, 115545)).A04(AbstractC93744aC.A0n(quickPromotionTopBannerActionHandler.A02), quickPromotionTopBannerActionHandler.A05, c9i9.A00);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 4) {
                        if (NPQ.A07(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadview.msysbanneractionhandler.MessageRequestMsysBannerHandler", "handleOnVisible");
                            MessageRequestMsysBannerHandler messageRequestMsysBannerHandler = npq.A0P;
                            ThreadSummary threadSummary = messageRequestMsysBannerHandler.A05;
                            FbUserSession fbUserSession2 = messageRequestMsysBannerHandler.A01;
                            if (threadSummary != null) {
                                MessageRequestMsysBannerHandler.A00(messageRequestMsysBannerHandler);
                            } else {
                                AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C29049DmB(messageRequestMsysBannerHandler, fbUserSession2, null, 22), messageRequestMsysBannerHandler.A07, 2);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 18) {
                        if (NPQ.A00(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.cutover.secretconversations.e2eethreadviewbannerctahandler.PostCutoverThreadViewBannerCtaHandlerImplementation", "handleOnVisible");
                            PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation = npq.A08;
                            PostCutoverThreadViewBannerCtaHandlerImplementation.A01(postCutoverThreadViewBannerCtaHandlerImplementation, new C22395Akv(postCutoverThreadViewBannerCtaHandlerImplementation, 10));
                            C18P.A18(c1ye);
                        }
                    } else if (i == 10028 && NPQ.A01(npq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.banner.highlightssetting.actionhandler.HighlightsSettingBannerActionHandler", "handleOnVisible");
                        HighlightsSettingBannerActionHandler highlightsSettingBannerActionHandler = npq.A09;
                        ((C140226hG) AbstractC29061Hl.A06(highlightsSettingBannerActionHandler.A00, 69307)).A04(highlightsSettingBannerActionHandler.A02.A04);
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:310:0x011d A[Catch: Exception -> 0x014e, all -> 0x0154, TryCatch #2 {Exception -> 0x014e, blocks: (B:297:0x00f8, B:299:0x00fc, B:301:0x0102, B:311:0x0120, B:313:0x012c, B:315:0x0132, B:316:0x014b, B:310:0x011d, B:302:0x0107, B:304:0x010d, B:306:0x0111, B:307:0x0116), top: B:487:0x00f8, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x020c A[Catch: Exception -> 0x0211, all -> 0x0217, TryCatch #5 {Exception -> 0x0211, blocks: (B:334:0x01b6, B:336:0x01ba, B:338:0x01c0, B:344:0x01d8, B:346:0x01e4, B:348:0x01ea, B:350:0x0207, B:352:0x020e, B:351:0x020c, B:339:0x01c5, B:341:0x01cd, B:342:0x01d2), top: B:491:0x01b6, outer: #9 }] */
    @Override // p000X.InterfaceC22212Ahp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Br6(HeterogeneousMap heterogeneousMap, int i) {
        long j;
        boolean zA0F;
        int i2;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean zBooleanValue;
        Object obj2;
        Boolean boolBZU2;
        boolean zBooleanValue2;
        Object obj3;
        Boolean boolBZU3;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU4;
        Long l;
        boolean zA003;
        Boolean bool3;
        Object obj5;
        Boolean boolBZU5;
        NPQ npq = ((C7XY) C18N.A0q(this.A07)).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = npq.A0K;
        c1ye.A05("messaging.msys.thread.banner.actionhandler.ThreadViewBannerActionHandlerInterfaceSpec", "handleBannerClick");
        try {
            try {
                try {
                    if (i == 10014) {
                        if (npq.A0S == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye2 = npq.A0K;
                            String strA00 = AbstractC165597oP.A00(155);
                            c1ye2.A02("messaging.aibot.botpicker.ugcbot.creation.reviewbanner.UgcReviewBannerImplementation");
                            try {
                                try {
                                    C4H2 c4h2 = npq.A04;
                                    if (c4h2 == null || (boolBZU5 = c4h2.BZU(strA00)) == null) {
                                        int i3 = C1Y5.A00;
                                        zA003 = (AbstractC33562Frg.A00 != i3 || (bool3 = AbstractC33562Frg.A01) == null) ? AbstractC33562Frg.A00(c1ye2, atomicIntegerA15, i3) : bool3.booleanValue();
                                    } else {
                                        zA003 = boolBZU5.booleanValue();
                                    }
                                    if (zA003) {
                                        Context context = npq.A00;
                                        FbUserSession fbUserSession = npq.A02;
                                        C24750yX.A0H(context, 1, fbUserSession);
                                        UgcReviewBannerImplementation ugcReviewBannerImplementation = new UgcReviewBannerImplementation();
                                        ugcReviewBannerImplementation.A00 = context;
                                        ugcReviewBannerImplementation.A01 = fbUserSession;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        npq.A05 = ugcReviewBannerImplementation;
                                        obj5 = C1Y5.A02;
                                    } else {
                                        obj5 = C1Y5.A03;
                                    }
                                    npq.A0S = obj5;
                                    C18P.A17(c1ye2);
                                } catch (Exception e) {
                                    npq.A0S = C1Y5.A03;
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        }
                        if (npq.A0S != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.botpicker.ugcbot.creation.reviewbanner.UgcReviewBannerImplementation", "handleBannerClick");
                            UgcReviewBannerImplementation ugcReviewBannerImplementation2 = npq.A05;
                            C273418w c273418wA02 = AbstractC29061Hl.A02(ugcReviewBannerImplementation2.A01, 69307);
                            C273418w c273418wA00 = C273518x.A00(100027);
                            C7JW c7jw = (C7JW) heterogeneousMap.A00(C7JW.A04);
                            if (c7jw != null && (l = c7jw.A00) != null) {
                                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "210592065166328");
                                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                                ((C140226hG) C273418w.A0D(c273418wA02)).A05(new C22414AlE(c273418wA00, ugcReviewBannerImplementation2, 2), privacyContextNewPrivacyContextNative, l.longValue());
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 10003) {
                        if (npq.A0X == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye3 = npq.A0K;
                            String strA002 = AbstractC165597oP.A00(477);
                            c1ye3.A02("messaging.livelocation.core.msys.thread.banner.actionhandler.LiveLocationBannerActionHandler");
                            try {
                                try {
                                    C4H2 c4h22 = npq.A04;
                                    if (c4h22 == null || (boolBZU4 = c4h22.BZU(strA002)) == null) {
                                        int i4 = C1Y5.A00;
                                        zA002 = (C97U.A00 != i4 || (bool2 = C97U.A01) == null) ? C97U.A00(c1ye3, atomicIntegerA15, i4) : bool2.booleanValue();
                                    } else {
                                        zA002 = boolBZU4.booleanValue();
                                    }
                                    if (zA002) {
                                        ThreadKey threadKey = npq.A0D;
                                        C24750yX.A0G(threadKey, 0);
                                        if (threadKey.A1T() || threadKey.A19()) {
                                            FbUserSession fbUserSession2 = npq.A02;
                                            C62082rd c62082rd = npq.A03;
                                            C24750yX.A0H(fbUserSession2, 1, c62082rd);
                                            LiveLocationBannerActionHandler liveLocationBannerActionHandler = new LiveLocationBannerActionHandler();
                                            liveLocationBannerActionHandler.A00 = fbUserSession2;
                                            liveLocationBannerActionHandler.A01 = c62082rd;
                                            liveLocationBannerActionHandler.A02 = threadKey;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A0B = liveLocationBannerActionHandler;
                                            obj4 = C1Y5.A02;
                                        } else {
                                            obj4 = C1Y5.A03;
                                        }
                                        npq.A0X = obj4;
                                        C18P.A17(c1ye3);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye3.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                npq.A0X = C1Y5.A03;
                                throw e2;
                            }
                        }
                        if (npq.A0X != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.livelocation.core.msys.thread.banner.actionhandler.LiveLocationBannerActionHandler", "handleBannerClick");
                            LiveLocationBannerActionHandler liveLocationBannerActionHandler2 = npq.A0B;
                            InterfaceC872444a interfaceC872444a = liveLocationBannerActionHandler2.A01;
                            C24750yX.A0K(interfaceC872444a, C18M.A00(1925));
                            ThreadKey threadKey2 = liveLocationBannerActionHandler2.A02;
                            C24750yX.A0G(threadKey2, 0);
                            ((C4H5) interfaceC872444a).ARf(new ActivateExtension(AbstractC33136FkZ.A00(new LiveLocationParams(threadKey2, "banner"))));
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 10004) {
                        if (npq.A0W == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye4 = npq.A0K;
                            String strA003 = AbstractC165597oP.A00(168);
                            c1ye4.A02("messaging.groups.core.msys.thread.banner.actionhandler.GroupJoinRequestBannerActionHandler");
                            try {
                                try {
                                    C4H2 c4h23 = npq.A04;
                                    if (c4h23 == null || (boolBZU3 = c4h23.BZU(strA003)) == null) {
                                        int i5 = C1Y5.A00;
                                        Boolean boolA00 = C5S6.A00(i5);
                                        zBooleanValue2 = boolA00 != null ? boolA00.booleanValue() : C5S6.A01(c1ye4, atomicIntegerA15, i5);
                                    } else {
                                        zBooleanValue2 = boolBZU3.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        ThreadKey threadKey3 = npq.A0D;
                                        C24750yX.A0G(threadKey3, 0);
                                        if (threadKey3.A1L() || threadKey3.A06 == C2M9.A09) {
                                            FbUserSession fbUserSession3 = npq.A02;
                                            C62082rd c62082rd2 = npq.A03;
                                            InterfaceC164637mW interfaceC164637mW = npq.A0R;
                                            C24750yX.A0H(fbUserSession3, 1, c62082rd2);
                                            C24750yX.A0G(interfaceC164637mW, 4);
                                            GroupJoinRequestBannerActionHandler groupJoinRequestBannerActionHandler = new GroupJoinRequestBannerActionHandler();
                                            groupJoinRequestBannerActionHandler.A00 = fbUserSession3;
                                            groupJoinRequestBannerActionHandler.A01 = c62082rd2;
                                            groupJoinRequestBannerActionHandler.A02 = threadKey3;
                                            groupJoinRequestBannerActionHandler.A03 = interfaceC164637mW;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            npq.A0A = groupJoinRequestBannerActionHandler;
                                            obj3 = C1Y5.A02;
                                        } else {
                                            obj3 = C1Y5.A03;
                                        }
                                        npq.A0W = obj3;
                                        C18P.A17(c1ye4);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye4.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j, i2);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                npq.A0W = C1Y5.A03;
                                throw e3;
                            }
                        }
                        if (npq.A0W != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.msys.thread.banner.actionhandler.GroupJoinRequestBannerActionHandler", "handleBannerClick");
                            GroupJoinRequestBannerActionHandler groupJoinRequestBannerActionHandler2 = npq.A0A;
                            groupJoinRequestBannerActionHandler2.A03.BdU(groupJoinRequestBannerActionHandler2.A01, groupJoinRequestBannerActionHandler2.A02, null, 1001, true);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 10011) {
                        if (NPQ.A02(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.msys.thread.actionhandler.MarketplaceMsysBannerActionHandler", "handleBannerClick");
                            MarketplaceMsysBannerActionHandler marketplaceMsysBannerActionHandler = npq.A0C;
                            C7JW c7jw2 = (C7JW) heterogeneousMap.A00(C7JW.A04);
                            if (c7jw2 != null) {
                                S1Z s1z = (S1Z) C18N.A0q(marketplaceMsysBannerActionHandler.A04);
                                String str = c7jw2.A02;
                                s1z.A02(marketplaceMsysBannerActionHandler.A00, marketplaceMsysBannerActionHandler.A02.getParentFragmentManager(), marketplaceMsysBannerActionHandler.A03, null, c7jw2.A00, str, null);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 20) {
                        if (npq.A0b == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye5 = npq.A0K;
                            String strA004 = AbstractC165597oP.A00(6);
                            c1ye5.A02("messaging.pinnedmessages.production.banneractionhandler.PinnedMessagesMsysBannerActionHandler");
                            try {
                                try {
                                    C4H2 c4h24 = npq.A04;
                                    if (c4h24 == null || (boolBZU2 = c4h24.BZU(strA004)) == null) {
                                        int i6 = C1Y5.A00;
                                        Boolean boolA002 = C8YY.A00(i6);
                                        zBooleanValue = boolA002 != null ? boolA002.booleanValue() : C8YY.A01(c1ye5, atomicIntegerA15, i6);
                                    } else {
                                        zBooleanValue = boolBZU2.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        FbUserSession fbUserSession4 = npq.A02;
                                        ThreadKey threadKey4 = npq.A0D;
                                        C0X0 c0x0 = npq.A01;
                                        C24750yX.A0H(fbUserSession4, 1, threadKey4);
                                        PinnedMessagesMsysBannerActionHandler pinnedMessagesMsysBannerActionHandler = new PinnedMessagesMsysBannerActionHandler();
                                        pinnedMessagesMsysBannerActionHandler.A01 = fbUserSession4;
                                        pinnedMessagesMsysBannerActionHandler.A02 = threadKey4;
                                        pinnedMessagesMsysBannerActionHandler.A00 = c0x0;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        npq.A0J = pinnedMessagesMsysBannerActionHandler;
                                        obj2 = C1Y5.A02;
                                    } else {
                                        obj2 = C1Y5.A03;
                                    }
                                    npq.A0b = obj2;
                                    C18P.A17(c1ye5);
                                } catch (Exception e4) {
                                    npq.A0b = C1Y5.A03;
                                    throw e4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1ye5.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        }
                        if (npq.A0b != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.pinnedmessages.production.banneractionhandler.PinnedMessagesMsysBannerActionHandler", "handleBannerClick");
                            PinnedMessagesMsysBannerActionHandler pinnedMessagesMsysBannerActionHandler2 = npq.A0J;
                            C7JW c7jw3 = (C7JW) heterogeneousMap.A00(C7JW.A04);
                            if (c7jw3 != null) {
                                String str2 = c7jw3.A02;
                                String str3 = c7jw3.A01;
                                String str4 = c7jw3.A03;
                                C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
                                ThreadKey threadKey5 = pinnedMessagesMsysBannerActionHandler2.A02;
                                C24750yX.A0G(threadKey5, 0);
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27621Cym.A00), AbstractC22351AkC.A00(177));
                                if (c62112rgA0A.isSampled()) {
                                    C152927Dd c152927Dd = new C152927Dd();
                                    c152927Dd.A01(EnumC26007CNh.PINNED_BANNER, Property.SYMBOL_Z_ORDER_SOURCE);
                                    c152927Dd.A01(EnumC26011CNl.PIN_BANNER_IMPRESSION, "event");
                                    c152927Dd.A06("thread_id", Long.valueOf(threadKey5.A15() ? threadKey5.A01 : threadKey5.A0w()));
                                    EnumC140696i7 enumC140696i7A00 = C7UN.A00(threadKey5);
                                    if (enumC140696i7A00 != null) {
                                        c152927Dd.A01(enumC140696i7A00, "thread_type");
                                    }
                                    if (str3 != null) {
                                        c152927Dd.A07("message_id", str3);
                                    }
                                    if (str4 != null) {
                                        c152927Dd.A07("message_type", str4);
                                    }
                                    c62112rgA0A.A7h(c152927Dd, AbstractC22351AkC.A00(682));
                                    c62112rgA0A.Beo();
                                }
                                if (!C24750yX.areEqual(str2, AbstractC56223RyW.A00(181)) || str3 == null) {
                                    CHG chg = MigBottomSheetDialogFragment.A00;
                                    C0X0 c0x02 = pinnedMessagesMsysBannerActionHandler2.A00;
                                    if (c0x02 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putParcelable("thread_key", new OpaqueParcelable(threadKey5));
                                    MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet = new MsysPinnedMessagesListBottomSheet();
                                    msysPinnedMessagesListBottomSheet.setArguments(bundleA0G);
                                    msysPinnedMessagesListBottomSheet.A0x(c0x02, AbstractC22351AkC.A00(378));
                                } else {
                                    C0X0 c0x03 = pinnedMessagesMsysBannerActionHandler2.A00;
                                    if (c0x03 != null) {
                                        Bundle bundleA0G2 = C18N.A0G();
                                        bundleA0G2.putString(TraceFieldType.AdhocEventName, "JUMP_TO_MESSAGE_KEY");
                                        bundleA0G2.putString("MESSAGE_ID", str3);
                                        c0x03.A1P(C18M.A00(407), bundleA0G2);
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 10023) {
                        if (npq.A0a == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = npq.A0K;
                            c1ye.A02("messaging.neo.banner.parentdashboard.ViewParentDashboardActionHandler");
                            try {
                                try {
                                    C4H2 c4h25 = npq.A04;
                                    if (c4h25 == null || (boolBZU = c4h25.BZU("com.facebook.messaging.neo.plugins.banner.NeoBannerKillSwitch")) == null) {
                                        int i7 = C1Y5.A00;
                                        zA00 = (LCO.A00 != i7 || (bool = LCO.A01) == null) ? LCO.A00(c1ye, atomicIntegerA15, i7) : bool.booleanValue();
                                    } else {
                                        zA00 = boolBZU.booleanValue();
                                    }
                                    if (zA00) {
                                        Context context2 = npq.A00;
                                        FbUserSession fbUserSession5 = npq.A02;
                                        ThreadKey threadKey6 = npq.A0D;
                                        AbstractC93764aE.A0j(1, context2, fbUserSession5, threadKey6);
                                        ViewParentDashboardActionHandler viewParentDashboardActionHandler = new ViewParentDashboardActionHandler();
                                        viewParentDashboardActionHandler.A00 = context2;
                                        viewParentDashboardActionHandler.A01 = fbUserSession5;
                                        viewParentDashboardActionHandler.A02 = threadKey6;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        npq.A0I = viewParentDashboardActionHandler;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    npq.A0a = obj;
                                    C18P.A17(c1ye);
                                } catch (Exception e5) {
                                    npq.A0a = C1Y5.A03;
                                    throw e5;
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
                        if (npq.A0a != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.neo.banner.parentdashboard.ViewParentDashboardActionHandler", "handleBannerClick");
                            ViewParentDashboardActionHandler viewParentDashboardActionHandler2 = npq.A0I;
                            C9I6 c9i6 = (C9I6) heterogeneousMap.A00(C9I6.A01);
                            if (c9i6 != null) {
                                ((C34367GKd) AbstractC272018e.A05(82249)).A02(viewParentDashboardActionHandler2.A00, viewParentDashboardActionHandler2.A01, C0RG.A0C, c9i6.A00, viewParentDashboardActionHandler2.A02.A02);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 10028 && NPQ.A01(npq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.banner.highlightssetting.actionhandler.HighlightsSettingBannerActionHandler", "handleBannerClick");
                        npq.A09.A00();
                        C18P.A18(c1ye);
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e6) {
                throw e6;
            }
        } catch (Throwable th5) {
            th = th5;
            if (!zA0F) {
                throw th;
            }
            i2 = 820237276;
        }
    }

    @Override // p000X.InterfaceC22212Ahp
    public void Br9(HeterogeneousMap heterogeneousMap, int i) {
        NPQ npq = ((C7XY) C18N.A0q(this.A07)).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = npq.A0K;
        c1ye.A05("messaging.msys.thread.banner.actionhandler.ThreadViewBannerActionHandlerInterfaceSpec", "handleDismissClick");
        try {
            try {
                try {
                    if (i == 9) {
                        if (NPQ.A06(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.msys.msysthreadviewbannerctahandler.MsysThreadViewBannerCtaHandlerImplementation", "handleDismissClick");
                            MsysThreadViewBannerCtaHandlerImplementation msysThreadViewBannerCtaHandlerImplementation = npq.A0O;
                            ((C142886mD) C273318u.A05(msysThreadViewBannerCtaHandlerImplementation.A00, 66215)).A06(msysThreadViewBannerCtaHandlerImplementation.A01, msysThreadViewBannerCtaHandlerImplementation.A03);
                            C18P.A18(c1ye);
                        }
                    } else if (i == 11) {
                        if (NPQ.A04(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.thread.wellbeing.unsend.bannercta.UnsendBannerCTAHandlerImplementation", "handleDismissClick");
                            UnsendBannerCTAHandlerImplementation unsendBannerCTAHandlerImplementation = npq.A0H;
                            C9I9 c9i9 = (C9I9) heterogeneousMap.A00(C9I9.A02);
                            UnsendBannerCTAHandlerImplementation.A00(unsendBannerCTAHandlerImplementation, c9i9 != null ? c9i9.A00 : -1L);
                            C18P.A18(c1ye);
                        }
                    } else if (i == 10001) {
                        if (NPQ.A05(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation", "handleDismissClick");
                            C18P.A18(c1ye);
                        }
                    } else if (i == 8) {
                        if (NPQ.A03(npq)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.thread.banner.actionhandler.quickpromotion.QuickPromotionTopBannerActionHandler", "handleDismissClick");
                            QuickPromotionTopBannerActionHandler quickPromotionTopBannerActionHandler = npq.A0G;
                            C9I9 c9i92 = (C9I9) heterogeneousMap.A00(C9I9.A02);
                            Long l = c9i92 != null ? c9i92.A01 : null;
                            C23Q c23q = (C23Q) AbstractC29061Hl.A06(quickPromotionTopBannerActionHandler.A01, 115545);
                            if (l != null) {
                                c23q.A03(quickPromotionTopBannerActionHandler.A00, AbstractC93744aC.A0Y(l), AbstractC93744aC.A0n(quickPromotionTopBannerActionHandler.A02), null, quickPromotionTopBannerActionHandler.A05);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (i == 18 && NPQ.A00(npq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.cutover.secretconversations.e2eethreadviewbannerctahandler.PostCutoverThreadViewBannerCtaHandlerImplementation", "handleDismissClick");
                        PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation = npq.A08;
                        PostCutoverThreadViewBannerCtaHandlerImplementation.A01(postCutoverThreadViewBannerCtaHandlerImplementation, new C22395Akv(postCutoverThreadViewBannerCtaHandlerImplementation, 9));
                        C18P.A18(c1ye);
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            C18P.A18(c1ye);
            throw th;
        }
    }
}
