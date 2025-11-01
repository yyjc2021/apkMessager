package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.pinnedmessages.p037ui.FeaturedPinnedMessagesBottomSheet;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.seecommunitythreadviewbannerctahandler.C0134xd7f80ac2;
import com.facebook.messaging.communitymessaging.plugins.pinnedmessages.pinnedmessagebannernavigateclickhandler.PinnedMessageBannerNavigateClickHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.pinnedmessages.pinnedmessagebannershowallclickhandler.PinnedMessageBannerShowAllClickHandlerImplementation;
import com.facebook.messaging.marketplace.banner.plugins.createnewitemcta.MarketplaceCreateNewItemCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.markasavailablecta.MarketplaceMarkAsAvailableCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.marksoldwithtxnsurveyscaledcta.MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.moreoptionscta.MarketplaceMoreOptionsCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.opennativecta.MarketplaceOpenNativeCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.reportbuyercta.MarketplaceReportBuyerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.reportsellercta.MarketplaceReportSellerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.scaledratebuyercta.MarketplaceScaledRateBuyerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.scaledratesellercta.MarketplaceScaledRateSellerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.seedetailscta.MarketplaceSeeDetailsCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.servermutationcta.MarketplaceServerMutationCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.viewmoreitemscta.MarketplaceViewMoreItemsCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.viewprofilecta.MarketplaceViewProfileCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.viewsimilaritemscta.MarketplaceViewSimilarItemsCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.payments.p2p.messenger.plugins.banner.acceptpendingpaymentcta.PaymentAcceptPendingPaymentHandler;
import com.facebook.systrace.Systrace;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class S1Z {
    public final C56332S1b A00;

    public S1Z(C56332S1b c56332S1b) {
        this.A00 = c56332S1b;
    }

    public static S1Z A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        return new S1Z((C56332S1b) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_cta_ThreadViewBannerCtaHandlerInterfaceSpec", "All", new Object[]{context, interfaceC165037nE, fbUserSession, threadKey}));
    }

    public static PrivacyContext A01() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(267235184257586L));
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        return privacyContextNewPrivacyContextNative;
    }

    /* JADX WARN: Removed duplicated region for block: B:342:0x02de A[Catch: Exception -> 0x0347, all -> 0x0349, PHI: r11
      0x02de: PHI (r11v5 android.content.Context) = (r11v0 android.content.Context), (r11v10 android.content.Context) binds: [B:337:0x02ce, B:341:0x02dc] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x0347, blocks: (B:336:0x02ca, B:338:0x02d0, B:340:0x02d4, B:346:0x02e6, B:342:0x02de), top: B:484:0x02ca, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x02e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0345  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Context context, C0X0 c0x0, ThreadKey threadKey, ThreadSummary threadSummary, Long l, String str, String str2) {
        long j;
        C22724AqU c22724AqU;
        String strA0g;
        Long lValueOf;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        Fragment fragmentApi;
        C0X0 childFragmentManager;
        String strA0g2;
        Long lValueOf2;
        ThreadKey threadKey4;
        ThreadKey threadKey5;
        Activity activity;
        boolean zA0F;
        PrivacyContext privacyContextA01;
        C140226hG c140226hG;
        long jLongValue;
        C56244Ryt c56244Ryt;
        PrivacyContext privacyContextNewPrivacyContextNative;
        C140226hG c140226hG2;
        long jLongValue2;
        MailboxCallback c56253Rz5;
        long j2;
        Context baseContext = context;
        C56331S1a c56331S1a = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c56331S1a.A0d;
        c1ye.A05("messaging.threadview.banner.cta.ThreadViewBannerCtaHandlerInterfaceSpec", "invoke");
        try {
            try {
                try {
                    if (!str.equals("messenger_payments_accept_pending_payments") || !C56331S1a.A0H(c56331S1a)) {
                        if (str.equals("marketplace_banner_open_native") && C56331S1a.A07(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.opennativecta.MarketplaceOpenNativeCtaHandler", "invoke");
                            MarketplaceOpenNativeCtaHandler marketplaceOpenNativeCtaHandler = c56331S1a.A08;
                            C273418w c273418wA02 = AbstractC29061Hl.A02(marketplaceOpenNativeCtaHandler.A01, 69307);
                            if (l != null) {
                                privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(4284397274925417L));
                                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                                c140226hG2 = (C140226hG) C273418w.A0D(c273418wA02);
                                jLongValue2 = l.longValue();
                                c56253Rz5 = new C56232Ryg(threadKey, marketplaceOpenNativeCtaHandler, 14);
                                c140226hG2.A05(c56253Rz5, privacyContextNewPrivacyContextNative, jLongValue2);
                            }
                        } else if (str.equals("marketplace_server_mutation") && C56331S1a.A0D(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.servermutationcta.MarketplaceServerMutationCtaHandler", "invoke");
                            MarketplaceServerMutationCtaHandler marketplaceServerMutationCtaHandler = c56331S1a.A0E;
                            C273418w c273418wA022 = AbstractC29061Hl.A02(marketplaceServerMutationCtaHandler.A01, 69307);
                            if (threadKey != null && l != null) {
                                privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(4284397274925417L));
                                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                                c140226hG2 = (C140226hG) C273418w.A0D(c273418wA022);
                                jLongValue2 = l.longValue();
                                c56253Rz5 = new C56253Rz5(11, c273418wA022, threadKey, marketplaceServerMutationCtaHandler);
                                c140226hG2.A05(c56253Rz5, privacyContextNewPrivacyContextNative, jLongValue2);
                            }
                        } else if (str.equals("marketplace_see_details") && C56331S1a.A0C(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.seedetailscta.MarketplaceSeeDetailsCtaHandler", "invoke");
                            MarketplaceSeeDetailsCtaHandler marketplaceSeeDetailsCtaHandler = c56331S1a.A0D;
                            C273418w c273418wA023 = AbstractC29061Hl.A02(marketplaceSeeDetailsCtaHandler.A01, 69307);
                            ((G83) AbstractC272018e.A05(98677)).A00("MESSENGER_BANNER_SEE_DETAILS_BUTTON");
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA023);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceSeeDetailsCtaHandler, 9);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_view_similar_items") && C56331S1a.A0G(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.viewsimilaritemscta.MarketplaceViewSimilarItemsCtaHandler", "invoke");
                            MarketplaceViewSimilarItemsCtaHandler marketplaceViewSimilarItemsCtaHandler = c56331S1a.A0H;
                            C273418w c273418wA024 = AbstractC29061Hl.A02(marketplaceViewSimilarItemsCtaHandler.A01, 69307);
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA024);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceViewSimilarItemsCtaHandler, 12);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_view_more_items") && C56331S1a.A0E(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.viewmoreitemscta.MarketplaceViewMoreItemsCtaHandler", "invoke");
                            MarketplaceViewMoreItemsCtaHandler marketplaceViewMoreItemsCtaHandler = c56331S1a.A0F;
                            C273418w c273418wA025 = AbstractC29061Hl.A02(marketplaceViewMoreItemsCtaHandler.A01, 69307);
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA025);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceViewMoreItemsCtaHandler, 10);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_create_new_item") && C56331S1a.A03(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.createnewitemcta.MarketplaceCreateNewItemCtaHandler", "invoke");
                            MarketplaceCreateNewItemCtaHandler marketplaceCreateNewItemCtaHandler = c56331S1a.A04;
                            C273418w c273418wA00 = AbstractC29061Hl.A00(marketplaceCreateNewItemCtaHandler.A00, marketplaceCreateNewItemCtaHandler.A01, 69307);
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA00);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceCreateNewItemCtaHandler, 6);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_scaled_rate_seller") && C56331S1a.A0B(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.scaledratesellercta.MarketplaceScaledRateSellerCtaHandler", "invoke");
                            MarketplaceScaledRateSellerCtaHandler marketplaceScaledRateSellerCtaHandler = c56331S1a.A0C;
                            C273418w c273418wA002 = AbstractC29061Hl.A00(marketplaceScaledRateSellerCtaHandler.A00, marketplaceScaledRateSellerCtaHandler.A01, 69307);
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA002);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceScaledRateSellerCtaHandler, 8);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_scaled_rate_buyer") && C56331S1a.A0A(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.scaledratebuyercta.MarketplaceScaledRateBuyerCtaHandler", "invoke");
                            MarketplaceScaledRateBuyerCtaHandler marketplaceScaledRateBuyerCtaHandler = c56331S1a.A0B;
                            C273418w c273418wA003 = AbstractC29061Hl.A00(marketplaceScaledRateBuyerCtaHandler.A00, marketplaceScaledRateBuyerCtaHandler.A01, 69307);
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA003);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceScaledRateBuyerCtaHandler, 7);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_view_profile") && C56331S1a.A0F(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.viewprofilecta.MarketplaceViewProfileCtaHandler", "invoke");
                            MarketplaceViewProfileCtaHandler marketplaceViewProfileCtaHandler = c56331S1a.A0G;
                            C273418w c273418wA004 = AbstractC29061Hl.A00(marketplaceViewProfileCtaHandler.A00, marketplaceViewProfileCtaHandler.A01, 69307);
                            ((G83) AbstractC272018e.A05(98677)).A00("MESSENGER_BANNER_VIEW_PROFILE_BUTTON");
                            if (l != null) {
                                privacyContextA01 = A01();
                                c140226hG = (C140226hG) C273418w.A0D(c273418wA004);
                                jLongValue = l.longValue();
                                c56244Ryt = new C56244Ryt(marketplaceViewProfileCtaHandler, 11);
                                c140226hG.A05(c56244Ryt, privacyContextA01, jLongValue);
                            }
                        } else if (str.equals("marketplace_more_options") && C56331S1a.A06(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.moreoptionscta.MarketplaceMoreOptionsCtaHandler", "invoke");
                            try {
                                try {
                                    MarketplaceMoreOptionsCtaHandler marketplaceMoreOptionsCtaHandler = c56331S1a.A07;
                                    if (baseContext instanceof Activity) {
                                        activity = (Activity) baseContext;
                                        if (threadKey != null && activity != null) {
                                            ((G83) AbstractC272018e.A05(98677)).A00(AbstractC93724aA.A00(770));
                                            C140226hG c140226hG3 = (C140226hG) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A03);
                                            long jA0w = threadKey.A0w();
                                            PrivacyContext privacyContext = marketplaceMoreOptionsCtaHandler.A0C;
                                            C28289DTj c28289DTj = new C28289DTj(2, activity, c0x0, marketplaceMoreOptionsCtaHandler, threadKey, threadSummary);
                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140226hG3.mMailboxApiHandleMetaProvider.ARm(0);
                                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28289DTj);
                                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59113TiQ(9, jA0w, c140226hG3, privacyContext, mailboxFutureImplA06), false);
                                            ((A21) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A04)).A02(Long.valueOf(threadKey.A04), "MARKETPLACE_BANNER_CTA_MORE_OPTIONS");
                                        }
                                        if (zA0F) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        if (baseContext instanceof ContextThemeWrapper) {
                                            baseContext = ((ContextWrapper) baseContext).getBaseContext();
                                            if (baseContext instanceof Activity) {
                                            }
                                            if (threadKey != null) {
                                                ((G83) AbstractC272018e.A05(98677)).A00(AbstractC93724aA.A00(770));
                                                C140226hG c140226hG32 = (C140226hG) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A03);
                                                long jA0w2 = threadKey.A0w();
                                                PrivacyContext privacyContext2 = marketplaceMoreOptionsCtaHandler.A0C;
                                                C28289DTj c28289DTj2 = new C28289DTj(2, activity, c0x0, marketplaceMoreOptionsCtaHandler, threadKey, threadSummary);
                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c140226hG32.mMailboxApiHandleMetaProvider.ARm(0);
                                                MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, c28289DTj2);
                                                C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm2, new C59113TiQ(9, jA0w2, c140226hG32, privacyContext2, mailboxFutureImplA062), false);
                                                ((A21) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A04)).A02(Long.valueOf(threadKey.A04), "MARKETPLACE_BANNER_CTA_MORE_OPTIONS");
                                            }
                                        }
                                        activity = null;
                                        if (threadKey != null) {
                                        }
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
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } else if (str.equals("marketplace_mark_as_sold_with_txn_survey_scaled") && C56331S1a.A05(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.marksoldwithtxnsurveyscaledcta.MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler", "invoke");
                            MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler = c56331S1a.A06;
                            if (context != null) {
                                C273418w.A0G(marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler.A01);
                                FbUserSession fbUserSession = marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler.A00;
                                C24750yX.A0G(fbUserSession, 1);
                                C273418w c273418wA005 = AbstractC29061Hl.A00(baseContext, fbUserSession, 69307);
                                if (l != null) {
                                    ((C140226hG) C273418w.A0D(c273418wA005)).A00(new C28269DSp(2), l.longValue());
                                }
                            }
                        } else if (str.equals("marketplace_mark_as_available") && C56331S1a.A04(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.markasavailablecta.MarketplaceMarkAsAvailableCtaHandler", "invoke");
                            MarketplaceMarkAsAvailableCtaHandler marketplaceMarkAsAvailableCtaHandler = c56331S1a.A05;
                            if (l != null) {
                                long jLongValue3 = l.longValue();
                                C273418w.A0G(marketplaceMarkAsAvailableCtaHandler.A02);
                                FbUserSession fbUserSession2 = marketplaceMarkAsAvailableCtaHandler.A01;
                                Context context2 = marketplaceMarkAsAvailableCtaHandler.A00;
                                ((C140226hG) C273418w.A0D(AbstractC29061Hl.A00(context2, fbUserSession2, 69307))).A00(new C28269DSp(AbstractC93754aD.A04(fbUserSession2, context2, 1)), jLongValue3);
                            }
                        } else if (str.equals("marketplace_report_buyer") && C56331S1a.A08(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.reportbuyercta.MarketplaceReportBuyerCtaHandler", "invoke");
                            MarketplaceReportBuyerCtaHandler marketplaceReportBuyerCtaHandler = c56331S1a.A09;
                            if (context == null) {
                                C18960nH.A0E(ECE.A00(336), "Cannot begin flow to report buyer because context is null.");
                            } else {
                                C1E6.A0E(new C30357EJp(7, baseContext, marketplaceReportBuyerCtaHandler, c0x0, threadKey), ((C32885Fdz) C273418w.A0D(marketplaceReportBuyerCtaHandler.A04)).A00(baseContext, marketplaceReportBuyerCtaHandler.A01, threadKey), (ExecutorService) C273418w.A0D(marketplaceReportBuyerCtaHandler.A07));
                                ((A21) C273418w.A0D(marketplaceReportBuyerCtaHandler.A03)).A02(threadKey != null ? Long.valueOf(threadKey.A04) : null, "MARKETPLACE_BANNER_CTA_REPORT_BUYER");
                            }
                        } else if (str.equals("marketplace_report_seller") && C56331S1a.A09(c56331S1a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.reportsellercta.MarketplaceReportSellerCtaHandler", "invoke");
                            MarketplaceReportSellerCtaHandler marketplaceReportSellerCtaHandler = c56331S1a.A0A;
                            if (context == null) {
                                C18960nH.A0E(ECE.A00(337), "Cannot begin flow to report seller because context is null.");
                            } else {
                                C1E6.A0E(new C30357EJp(8, baseContext, marketplaceReportSellerCtaHandler, c0x0, threadKey), ((C32885Fdz) C273418w.A0D(marketplaceReportSellerCtaHandler.A04)).A00(baseContext, marketplaceReportSellerCtaHandler.A01, threadKey), (ExecutorService) C273418w.A0D(marketplaceReportSellerCtaHandler.A07));
                                ((A21) C273418w.A0D(marketplaceReportSellerCtaHandler.A03)).A02(threadKey != null ? Long.valueOf(threadKey.A04) : null, "MARKETPLACE_BANNER_CTA_REPORT_SELLER");
                            }
                        } else {
                            if (str.equals("pinned_message_show_all_featured") && C56331S1a.A02(c56331S1a)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.pinnedmessages.pinnedmessagebannershowallclickhandler.PinnedMessageBannerShowAllClickHandlerImplementation", "invoke");
                                PinnedMessageBannerShowAllClickHandlerImplementation pinnedMessageBannerShowAllClickHandlerImplementation = c56331S1a.A03;
                                C58333TAh c58333TAh = new C58333TAh(pinnedMessageBannerShowAllClickHandlerImplementation);
                                CHG chg = MigBottomSheetDialogFragment.A00;
                                if (threadKey == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                InterfaceC165037nE interfaceC165037nE = pinnedMessageBannerShowAllClickHandlerImplementation.A02;
                                String strA0g3 = null;
                                if (interfaceC165037nE == null || (fragmentApi = interfaceC165037nE.Api()) == null || (childFragmentManager = fragmentApi.getChildFragmentManager()) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
                                FeaturedPinnedMessagesBottomSheet featuredPinnedMessagesBottomSheet = new FeaturedPinnedMessagesBottomSheet();
                                featuredPinnedMessagesBottomSheet.setArguments(bundleA0A);
                                featuredPinnedMessagesBottomSheet.A01 = c58333TAh;
                                featuredPinnedMessagesBottomSheet.A0x(childFragmentManager, AbstractC22351AkC.A00(312));
                                c22724AqU = (C22724AqU) C273418w.A0D(pinnedMessageBannerShowAllClickHandlerImplementation.A01);
                                if (threadSummary == null || (threadKey5 = threadSummary.A0g) == null) {
                                    strA0g2 = null;
                                    if (threadSummary == null) {
                                        lValueOf2 = null;
                                    }
                                    String strValueOf = String.valueOf(lValueOf2);
                                    if (threadSummary != null && (threadKey4 = threadSummary.A0i) != null) {
                                        strA0g3 = C18O.A0g(threadKey4);
                                    }
                                    communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strA0g2, strValueOf, strA0g3, null, "featured_message_text", "featured_message_banner", "render_featured_messages_bottom_sheet", "thread_view", null, null);
                                } else {
                                    strA0g2 = C18O.A0g(threadKey5);
                                }
                                lValueOf2 = Long.valueOf(threadSummary.A06);
                                String strValueOf2 = String.valueOf(lValueOf2);
                                if (threadSummary != null) {
                                    strA0g3 = C18O.A0g(threadKey4);
                                }
                                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strA0g2, strValueOf2, strA0g3, null, "featured_message_text", "featured_message_banner", "render_featured_messages_bottom_sheet", "thread_view", null, null);
                            } else if (str.equals("navigate_to_pinned_message") && C56331S1a.A01(c56331S1a)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.pinnedmessages.pinnedmessagebannernavigateclickhandler.PinnedMessageBannerNavigateClickHandlerImplementation", "invoke");
                                PinnedMessageBannerNavigateClickHandlerImplementation pinnedMessageBannerNavigateClickHandlerImplementation = c56331S1a.A02;
                                InterfaceC165037nE interfaceC165037nE2 = pinnedMessageBannerNavigateClickHandlerImplementation.A02;
                                if (interfaceC165037nE2 != null) {
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    if (str2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    interfaceC165037nE2.Bjb(new MessageDeepLinkInfo(null, null, str2, "", hashSetA0x, 1L, -1L, true));
                                }
                                c22724AqU = (C22724AqU) C273418w.A0D(pinnedMessageBannerNavigateClickHandlerImplementation.A01);
                                String strA0g4 = null;
                                if (threadSummary == null || (threadKey3 = threadSummary.A0g) == null) {
                                    strA0g = null;
                                    if (threadSummary == null) {
                                        lValueOf = null;
                                    }
                                    String strValueOf3 = String.valueOf(lValueOf);
                                    if (threadSummary != null && (threadKey2 = threadSummary.A0i) != null) {
                                        strA0g4 = C18O.A0g(threadKey2);
                                    }
                                    communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf3, strA0g4, null, "featured_message_text", "featured_message_banner", "render_featured_message", "thread_view", null, null);
                                } else {
                                    strA0g = C18O.A0g(threadKey3);
                                }
                                lValueOf = Long.valueOf(threadSummary.A06);
                                String strValueOf32 = String.valueOf(lValueOf);
                                if (threadSummary != null) {
                                    strA0g4 = C18O.A0g(threadKey2);
                                }
                                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf32, strA0g4, null, "featured_message_text", "featured_message_banner", "render_featured_message", "thread_view", null, null);
                            } else if (str.equals("gcu_countdown_see_community_cta") && C56331S1a.A00(c56331S1a)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.groupchatupgrades.seecommunitythreadviewbannerctahandler.GroupChatUpgradeSeeCommunityThreadViewBannerCtaHandlerImplementation", "invoke");
                                C0134xd7f80ac2 c0134xd7f80ac2 = c56331S1a.A01;
                                if (threadSummary != null) {
                                    C22724AqU c22724AqU2 = (C22724AqU) AbstractC272018e.A05(83048);
                                    ThreadKey threadKey6 = threadSummary.A0i;
                                    c22724AqU2.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey6), null, AbstractC93724aA.A00(1569), AbstractC93724aA.A00(85), AbstractC93724aA.A00(95), "messenger", null, null));
                                    ((C52742Wq) AbstractC29061Hl.A06(c0134xd7f80ac2.A01, 65699)).A00(null, threadKey6.A04).addResultCallback(new C56232Ryg(C273318u.A00(83051), c0134xd7f80ac2, 13));
                                }
                            }
                            c22724AqU.A03(communityMessagingLoggerModel);
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("payments.p2p.messenger.banner.acceptpendingpaymentcta.PaymentAcceptPendingPaymentHandler", "invoke");
                    PaymentAcceptPendingPaymentHandler paymentAcceptPendingPaymentHandler = c56331S1a.A0I;
                    C273418w c273418wA026 = AbstractC29061Hl.A02(paymentAcceptPendingPaymentHandler.A01, 69307);
                    if (l != null) {
                        ((C140226hG) C273418w.A0D(c273418wA026)).A05(new C56244Ryt(paymentAcceptPendingPaymentHandler, 23), ((C48272Au) C273418w.A0D(paymentAcceptPendingPaymentHandler.A03)).A00("299099118739086"), l.longValue());
                    }
                    j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } catch (Exception e2) {
                throw e2;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [boolean, int] */
    public String[] A03() {
        C56331S1a c56331S1a = this.A00.A00;
        String[] strArr = c56331S1a.A0J;
        if (strArr != null) {
            return strArr;
        }
        int i = c56331S1a.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(C56331S1a.A0H(c56331S1a) ? 1 : 0);
            int i3 = A1N;
            if (C56331S1a.A07(c56331S1a)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (C56331S1a.A0D(c56331S1a)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (C56331S1a.A0C(c56331S1a)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (C56331S1a.A0G(c56331S1a)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (C56331S1a.A0E(c56331S1a)) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (C56331S1a.A03(c56331S1a)) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (C56331S1a.A0B(c56331S1a)) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (C56331S1a.A0A(c56331S1a)) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (C56331S1a.A0F(c56331S1a)) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (C56331S1a.A06(c56331S1a)) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (C56331S1a.A05(c56331S1a)) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (C56331S1a.A04(c56331S1a)) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (C56331S1a.A08(c56331S1a)) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (C56331S1a.A09(c56331S1a)) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (C56331S1a.A02(c56331S1a)) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (C56331S1a.A01(c56331S1a)) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (C56331S1a.A00(c56331S1a)) {
                i19 = i18 + 1;
            }
            c56331S1a.A00 = i19;
            i2 = i19;
        }
        String[] strArr2 = new String[i2];
        int i20 = 0;
        if (C56331S1a.A0H(c56331S1a)) {
            strArr2[0] = "messenger_payments_accept_pending_payments";
            i20 = 1;
        }
        if (C56331S1a.A07(c56331S1a)) {
            strArr2[i20] = "marketplace_banner_open_native";
            i20++;
        }
        if (C56331S1a.A0D(c56331S1a)) {
            strArr2[i20] = "marketplace_server_mutation";
            i20++;
        }
        if (C56331S1a.A0C(c56331S1a)) {
            strArr2[i20] = "marketplace_see_details";
            i20++;
        }
        if (C56331S1a.A0G(c56331S1a)) {
            strArr2[i20] = "marketplace_view_similar_items";
            i20++;
        }
        if (C56331S1a.A0E(c56331S1a)) {
            strArr2[i20] = "marketplace_view_more_items";
            i20++;
        }
        if (C56331S1a.A03(c56331S1a)) {
            strArr2[i20] = "marketplace_create_new_item";
            i20++;
        }
        if (C56331S1a.A0B(c56331S1a)) {
            strArr2[i20] = "marketplace_scaled_rate_seller";
            i20++;
        }
        if (C56331S1a.A0A(c56331S1a)) {
            strArr2[i20] = "marketplace_scaled_rate_buyer";
            i20++;
        }
        if (C56331S1a.A0F(c56331S1a)) {
            strArr2[i20] = "marketplace_view_profile";
            i20++;
        }
        if (C56331S1a.A06(c56331S1a)) {
            strArr2[i20] = "marketplace_more_options";
            i20++;
        }
        if (C56331S1a.A05(c56331S1a)) {
            strArr2[i20] = "marketplace_mark_as_sold_with_txn_survey_scaled";
            i20++;
        }
        if (C56331S1a.A04(c56331S1a)) {
            strArr2[i20] = "marketplace_mark_as_available";
            i20++;
        }
        if (C56331S1a.A08(c56331S1a)) {
            strArr2[i20] = "marketplace_report_buyer";
            i20++;
        }
        if (C56331S1a.A09(c56331S1a)) {
            strArr2[i20] = "marketplace_report_seller";
            i20++;
        }
        if (C56331S1a.A02(c56331S1a)) {
            strArr2[i20] = "pinned_message_show_all_featured";
            i20++;
        }
        if (C56331S1a.A01(c56331S1a)) {
            strArr2[i20] = "navigate_to_pinned_message";
            i20++;
        }
        if (C56331S1a.A00(c56331S1a)) {
            strArr2[i20] = "gcu_countdown_see_community_cta";
        }
        c56331S1a.A0J = strArr2;
        return strArr2;
    }
}
