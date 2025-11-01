package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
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
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.payments.p2p.messenger.plugins.banner.acceptpendingpaymentcta.PaymentAcceptPendingPaymentHandler;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.S1a, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56331S1a {
    public C0134xd7f80ac2 A01;
    public PinnedMessageBannerNavigateClickHandlerImplementation A02;
    public PinnedMessageBannerShowAllClickHandlerImplementation A03;
    public MarketplaceCreateNewItemCtaHandler A04;
    public MarketplaceMarkAsAvailableCtaHandler A05;
    public MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler A06;
    public MarketplaceMoreOptionsCtaHandler A07;
    public MarketplaceOpenNativeCtaHandler A08;
    public MarketplaceReportBuyerCtaHandler A09;
    public MarketplaceReportSellerCtaHandler A0A;
    public MarketplaceScaledRateBuyerCtaHandler A0B;
    public MarketplaceScaledRateSellerCtaHandler A0C;
    public MarketplaceSeeDetailsCtaHandler A0D;
    public MarketplaceServerMutationCtaHandler A0E;
    public MarketplaceViewMoreItemsCtaHandler A0F;
    public MarketplaceViewProfileCtaHandler A0G;
    public MarketplaceViewSimilarItemsCtaHandler A0H;
    public PaymentAcceptPendingPaymentHandler A0I;
    public String[] A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public final Context A0e;
    public final FbUserSession A0f;
    public final ThreadKey A0g;
    public final InterfaceC165037nE A0h;
    public final C4H2 A0c = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0d = C1YE.A01;

    public C56331S1a(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        this.A0e = context;
        this.A0h = interfaceC165037nE;
        this.A0f = fbUserSession;
        this.A0g = threadKey;
    }

    public static boolean A00(C56331S1a c56331S1a) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c56331S1a.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            String strA00 = AbstractC165597oP.A00(164);
            c1ye.A02("messaging.communitymessaging.groupchatupgrades.seecommunitythreadviewbannerctahandler.GroupChatUpgradeSeeCommunityThreadViewBannerCtaHandlerImplementation");
            try {
                try {
                    Boolean boolBZU = c56331S1a.A0c.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCQ.A00 != i || (bool = LCQ.A01) == null) ? LCQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        C0134xd7f80ac2 c0134xd7f80ac2 = new C0134xd7f80ac2();
                        c0134xd7f80ac2.A00 = context;
                        c0134xd7f80ac2.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A01 = c0134xd7f80ac2;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0K = obj;
                } catch (Exception e) {
                    c56331S1a.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0K != C1Y5.A03;
    }

    public static boolean A01(C56331S1a c56331S1a) {
        boolean zA00;
        Boolean bool;
        Object obj;
        InterfaceC165037nE interfaceC165037nE;
        if (c56331S1a.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.communitymessaging.pinnedmessages.pinnedmessagebannernavigateclickhandler.PinnedMessageBannerNavigateClickHandlerImplementation");
            try {
                try {
                    Boolean boolBZU = c56331S1a.A0c.BZU("com.facebook.messaging.communitymessaging.plugins.pinnedmessages.CommunitymessagingPinnedmessagesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCP.A00 != i || (bool = LCP.A01) == null) ? LCP.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (!zA00 || (interfaceC165037nE = c56331S1a.A0h) == null) {
                        obj = C1Y5.A03;
                    } else {
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0G(fbUserSession, 1);
                        PinnedMessageBannerNavigateClickHandlerImplementation pinnedMessageBannerNavigateClickHandlerImplementation = new PinnedMessageBannerNavigateClickHandlerImplementation();
                        pinnedMessageBannerNavigateClickHandlerImplementation.A00 = fbUserSession;
                        pinnedMessageBannerNavigateClickHandlerImplementation.A02 = interfaceC165037nE;
                        pinnedMessageBannerNavigateClickHandlerImplementation.A01 = C273318u.A00(83048);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A02 = pinnedMessageBannerNavigateClickHandlerImplementation;
                        obj = C1Y5.A02;
                    }
                    c56331S1a.A0L = obj;
                } catch (Exception e) {
                    c56331S1a.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[Catch: Exception -> 0x005c, all -> 0x0062, TryCatch #1 {Exception -> 0x005c, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x003a, B:19:0x0052, B:21:0x0059, B:20:0x0057, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:33:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C56331S1a c56331S1a) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c56331S1a.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.communitymessaging.pinnedmessages.pinnedmessagebannershowallclickhandler.PinnedMessageBannerShowAllClickHandlerImplementation");
            try {
                try {
                    Boolean boolBZU = c56331S1a.A0c.BZU("com.facebook.messaging.communitymessaging.plugins.pinnedmessages.CommunitymessagingPinnedmessagesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCP.A00 != i || (bool = LCP.A01) == null) ? LCP.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        InterfaceC165037nE interfaceC165037nE = c56331S1a.A0h;
                        if (interfaceC165037nE != null) {
                            C24750yX.A0G(fbUserSession, 1);
                            PinnedMessageBannerShowAllClickHandlerImplementation pinnedMessageBannerShowAllClickHandlerImplementation = new PinnedMessageBannerShowAllClickHandlerImplementation();
                            pinnedMessageBannerShowAllClickHandlerImplementation.A00 = fbUserSession;
                            pinnedMessageBannerShowAllClickHandlerImplementation.A02 = interfaceC165037nE;
                            pinnedMessageBannerShowAllClickHandlerImplementation.A01 = C273318u.A00(83048);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c56331S1a.A03 = pinnedMessageBannerShowAllClickHandlerImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c56331S1a.A0M = obj;
                    }
                } catch (Exception e) {
                    c56331S1a.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0M != C1Y5.A03;
    }

    public static boolean A03(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.createnewitemcta.MarketplaceCreateNewItemCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceCreateNewItemCtaHandler marketplaceCreateNewItemCtaHandler = new MarketplaceCreateNewItemCtaHandler();
                        marketplaceCreateNewItemCtaHandler.A00 = context;
                        marketplaceCreateNewItemCtaHandler.A01 = fbUserSession;
                        marketplaceCreateNewItemCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A04 = marketplaceCreateNewItemCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0N = obj;
                } catch (Exception e) {
                    c56331S1a.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0N != C1Y5.A03;
    }

    public static boolean A04(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.markasavailablecta.MarketplaceMarkAsAvailableCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceMarkAsAvailableCtaHandler marketplaceMarkAsAvailableCtaHandler = new MarketplaceMarkAsAvailableCtaHandler();
                        marketplaceMarkAsAvailableCtaHandler.A00 = context;
                        marketplaceMarkAsAvailableCtaHandler.A01 = fbUserSession;
                        marketplaceMarkAsAvailableCtaHandler.A02 = C273318u.A00(147746);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A05 = marketplaceMarkAsAvailableCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0O = obj;
                } catch (Exception e) {
                    c56331S1a.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0O != C1Y5.A03;
    }

    public static boolean A05(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.marksoldwithtxnsurveyscaledcta.MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0G(fbUserSession, 1);
                        MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler = new MarketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler();
                        marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler.A00 = fbUserSession;
                        marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler.A01 = C273318u.A00(147746);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A06 = marketplaceMarkAsSoldWithTxnSurveyScaledCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0P = obj;
                } catch (Exception e) {
                    c56331S1a.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0P != C1Y5.A03;
    }

    public static boolean A06(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.moreoptionscta.MarketplaceMoreOptionsCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        InterfaceC165037nE interfaceC165037nE = c56331S1a.A0h;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        ThreadKey threadKey = c56331S1a.A0g;
                        AbstractC93764aE.A0k(1, context, fbUserSession, threadKey);
                        MarketplaceMoreOptionsCtaHandler marketplaceMoreOptionsCtaHandler = new MarketplaceMoreOptionsCtaHandler();
                        marketplaceMoreOptionsCtaHandler.A00 = context;
                        marketplaceMoreOptionsCtaHandler.A0A = interfaceC165037nE;
                        marketplaceMoreOptionsCtaHandler.A01 = fbUserSession;
                        marketplaceMoreOptionsCtaHandler.A09 = threadKey;
                        marketplaceMoreOptionsCtaHandler.A05 = C273318u.A00(147805);
                        marketplaceMoreOptionsCtaHandler.A08 = AbstractC165607oQ.A0K();
                        marketplaceMoreOptionsCtaHandler.A07 = C273518x.A00(16414);
                        marketplaceMoreOptionsCtaHandler.A04 = C273318u.A00(69317);
                        marketplaceMoreOptionsCtaHandler.A06 = C273518x.A00(67424);
                        marketplaceMoreOptionsCtaHandler.A03 = AbstractC29061Hl.A00(context, fbUserSession, 69307);
                        marketplaceMoreOptionsCtaHandler.A0B = S1Z.A00(context, fbUserSession, threadKey, interfaceC165037nE);
                        C271818c.A00(68574).get();
                        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "267235184257586");
                        C24750yX.A0C(privacyContextNewPrivacyContextNative);
                        marketplaceMoreOptionsCtaHandler.A0C = privacyContextNewPrivacyContextNative;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A07 = marketplaceMoreOptionsCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0Q = obj;
                } catch (Exception e) {
                    c56331S1a.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0Q != C1Y5.A03;
    }

    public static boolean A07(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.opennativecta.MarketplaceOpenNativeCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceOpenNativeCtaHandler marketplaceOpenNativeCtaHandler = new MarketplaceOpenNativeCtaHandler();
                        marketplaceOpenNativeCtaHandler.A00 = context;
                        marketplaceOpenNativeCtaHandler.A01 = fbUserSession;
                        marketplaceOpenNativeCtaHandler.A03 = C27791Ba.A00(context, 99832);
                        marketplaceOpenNativeCtaHandler.A02 = C273318u.A00(69317);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A08 = marketplaceOpenNativeCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0R = obj;
                } catch (Exception e) {
                    c56331S1a.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0R != C1Y5.A03;
    }

    public static boolean A08(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.reportbuyercta.MarketplaceReportBuyerCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceReportBuyerCtaHandler marketplaceReportBuyerCtaHandler = new MarketplaceReportBuyerCtaHandler();
                        marketplaceReportBuyerCtaHandler.A00 = context;
                        marketplaceReportBuyerCtaHandler.A01 = fbUserSession;
                        marketplaceReportBuyerCtaHandler.A04 = C273318u.A01(context, 98789);
                        marketplaceReportBuyerCtaHandler.A05 = C273318u.A00(67946);
                        marketplaceReportBuyerCtaHandler.A02 = C273318u.A01(context, 65696);
                        marketplaceReportBuyerCtaHandler.A07 = AbstractC165607oQ.A0K();
                        marketplaceReportBuyerCtaHandler.A03 = C273318u.A00(69317);
                        marketplaceReportBuyerCtaHandler.A06 = C273518x.A00(65894);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A09 = marketplaceReportBuyerCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0S = obj;
                } catch (Exception e) {
                    c56331S1a.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0S != C1Y5.A03;
    }

    public static boolean A09(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.reportsellercta.MarketplaceReportSellerCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceReportSellerCtaHandler marketplaceReportSellerCtaHandler = new MarketplaceReportSellerCtaHandler();
                        marketplaceReportSellerCtaHandler.A00 = context;
                        marketplaceReportSellerCtaHandler.A01 = fbUserSession;
                        marketplaceReportSellerCtaHandler.A04 = C273318u.A01(context, 98789);
                        marketplaceReportSellerCtaHandler.A05 = C273318u.A00(67946);
                        marketplaceReportSellerCtaHandler.A07 = AbstractC165607oQ.A0K();
                        marketplaceReportSellerCtaHandler.A03 = C273318u.A00(69317);
                        marketplaceReportSellerCtaHandler.A02 = C273318u.A01(context, 65696);
                        marketplaceReportSellerCtaHandler.A06 = C273518x.A00(65894);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0A = marketplaceReportSellerCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0T = obj;
                } catch (Exception e) {
                    c56331S1a.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0T != C1Y5.A03;
    }

    public static boolean A0A(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.scaledratebuyercta.MarketplaceScaledRateBuyerCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceScaledRateBuyerCtaHandler marketplaceScaledRateBuyerCtaHandler = new MarketplaceScaledRateBuyerCtaHandler();
                        marketplaceScaledRateBuyerCtaHandler.A00 = context;
                        marketplaceScaledRateBuyerCtaHandler.A01 = fbUserSession;
                        marketplaceScaledRateBuyerCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0B = marketplaceScaledRateBuyerCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0U = obj;
                } catch (Exception e) {
                    c56331S1a.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0U != C1Y5.A03;
    }

    public static boolean A0B(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.scaledratesellercta.MarketplaceScaledRateSellerCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceScaledRateSellerCtaHandler marketplaceScaledRateSellerCtaHandler = new MarketplaceScaledRateSellerCtaHandler();
                        marketplaceScaledRateSellerCtaHandler.A00 = context;
                        marketplaceScaledRateSellerCtaHandler.A01 = fbUserSession;
                        marketplaceScaledRateSellerCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0C = marketplaceScaledRateSellerCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0V = obj;
                } catch (Exception e) {
                    c56331S1a.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0V != C1Y5.A03;
    }

    public static boolean A0C(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.seedetailscta.MarketplaceSeeDetailsCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceSeeDetailsCtaHandler marketplaceSeeDetailsCtaHandler = new MarketplaceSeeDetailsCtaHandler();
                        marketplaceSeeDetailsCtaHandler.A00 = context;
                        marketplaceSeeDetailsCtaHandler.A01 = fbUserSession;
                        marketplaceSeeDetailsCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0D = marketplaceSeeDetailsCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0W = obj;
                } catch (Exception e) {
                    c56331S1a.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0W != C1Y5.A03;
    }

    public static boolean A0D(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.servermutationcta.MarketplaceServerMutationCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceServerMutationCtaHandler marketplaceServerMutationCtaHandler = new MarketplaceServerMutationCtaHandler();
                        marketplaceServerMutationCtaHandler.A00 = context;
                        marketplaceServerMutationCtaHandler.A01 = fbUserSession;
                        marketplaceServerMutationCtaHandler.A02 = C273318u.A00(69317);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0E = marketplaceServerMutationCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0X = obj;
                } catch (Exception e) {
                    c56331S1a.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0X != C1Y5.A03;
    }

    public static boolean A0E(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.viewmoreitemscta.MarketplaceViewMoreItemsCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceViewMoreItemsCtaHandler marketplaceViewMoreItemsCtaHandler = new MarketplaceViewMoreItemsCtaHandler();
                        marketplaceViewMoreItemsCtaHandler.A00 = context;
                        marketplaceViewMoreItemsCtaHandler.A01 = fbUserSession;
                        marketplaceViewMoreItemsCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0F = marketplaceViewMoreItemsCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0Y = obj;
                } catch (Exception e) {
                    c56331S1a.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0Y != C1Y5.A03;
    }

    public static boolean A0F(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.viewprofilecta.MarketplaceViewProfileCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceViewProfileCtaHandler marketplaceViewProfileCtaHandler = new MarketplaceViewProfileCtaHandler();
                        marketplaceViewProfileCtaHandler.A00 = context;
                        marketplaceViewProfileCtaHandler.A01 = fbUserSession;
                        marketplaceViewProfileCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0G = marketplaceViewProfileCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0Z = obj;
                } catch (Exception e) {
                    c56331S1a.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0Z != C1Y5.A03;
    }

    public static boolean A0G(C56331S1a c56331S1a) {
        Object obj;
        if (c56331S1a.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("messaging.marketplace.banner.viewsimilaritemscta.MarketplaceViewSimilarItemsCtaHandler");
            try {
                try {
                    if (A0I(c56331S1a, c1ye, atomicIntegerA15)) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceViewSimilarItemsCtaHandler marketplaceViewSimilarItemsCtaHandler = new MarketplaceViewSimilarItemsCtaHandler();
                        marketplaceViewSimilarItemsCtaHandler.A00 = context;
                        marketplaceViewSimilarItemsCtaHandler.A01 = fbUserSession;
                        marketplaceViewSimilarItemsCtaHandler.A02 = AbstractC165607oQ.A0Q();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0H = marketplaceViewSimilarItemsCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0a = obj;
                } catch (Exception e) {
                    c56331S1a.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0a != C1Y5.A03;
    }

    public static boolean A0H(C56331S1a c56331S1a) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c56331S1a.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c56331S1a.A0d;
            c1ye.A02("payments.p2p.messenger.banner.acceptpendingpaymentcta.PaymentAcceptPendingPaymentHandler");
            try {
                try {
                    Boolean boolBZU = c56331S1a.A0c.BZU("com.facebook.payments.p2p.messenger.plugins.banner.P2pMessengerBannerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCL.A00 != i || (bool = LCL.A01) == null) ? LCL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c56331S1a.A0e;
                        FbUserSession fbUserSession = c56331S1a.A0f;
                        C24750yX.A0H(context, 1, fbUserSession);
                        PaymentAcceptPendingPaymentHandler paymentAcceptPendingPaymentHandler = new PaymentAcceptPendingPaymentHandler();
                        paymentAcceptPendingPaymentHandler.A00 = context;
                        paymentAcceptPendingPaymentHandler.A01 = fbUserSession;
                        paymentAcceptPendingPaymentHandler.A02 = AbstractC165607oQ.A0Q();
                        paymentAcceptPendingPaymentHandler.A03 = C273518x.A00(68574);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56331S1a.A0I = paymentAcceptPendingPaymentHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c56331S1a.A0b = obj;
                } catch (Exception e) {
                    c56331S1a.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c56331S1a.A0b != C1Y5.A03;
    }

    public static boolean A0I(C56331S1a c56331S1a, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c56331S1a.A0c.BZU(AbstractC165597oP.A00(478));
        return (boolBZU == null && (boolBZU = LC9.A00((i = C1Y5.A00))) == null) ? LC9.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }
}
