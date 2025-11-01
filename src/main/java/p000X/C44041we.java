package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.business.plugins.adcreation.quickpromotion.MessagingAdsQuickPromotionBanner;
import com.facebook.messaging.encryptedbackups.plugins.inboxrestorebanner.InboxRestoreBanner;
import com.facebook.messaging.encryptedbackups.plugins.inboxrestoringbanner.InboxRestoringBanner;
import com.facebook.messaging.encryptedbackups.plugins.pinremindersinboxbanner.EbPinReminderInboxBanner;
import com.facebook.messaging.nativepagereply.adcreation.interstitial.MessagingAdsInterstitialActivity;
import com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.chatheads.disclosure.BusinessInboxChatHeadsPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.faq.disclosure.BusinessInboxFAQQuickPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.privatereplytab.upsell.PrivateReplyCommentTabQuickPromotion;
import com.facebook.messaging.nativepagereply.plugins.toolstab.quickpromotion.ToolsTabQuickPromotionBanner;
import com.facebook.messaging.quickpromotion.plugins.threadlist.threadlistbanner.ThreadListBannerImplementation;
import com.facebook.messaging.quickpromotion.plugins.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation;
import com.facebook.messaging.storagemanagement.upsells.plugins.upsellbanner.impl.StorageManagementUpsellBanner;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.1we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44041we {
    public final InterfaceC89864Ha A00;

    public C44041we(final Context context, final C0X0 c0x0, final LifecycleOwner lifecycleOwner, final FbUserSession fbUserSession, final AbstractC90674Kz abstractC90674Kz, final InterfaceC88964Cw interfaceC88964Cw, final C44031wc c44031wc, final ParcelableSecondaryData parcelableSecondaryData, String str) {
        InterfaceC89864Ha lbp;
        if (str.equals("PromotionBanner")) {
            lbp = new InterfaceC89864Ha(context, c0x0, lifecycleOwner, fbUserSession, abstractC90674Kz, interfaceC88964Cw, c44031wc, parcelableSecondaryData) { // from class: X.1wf
                public MessagingAdsQuickPromotionBanner A00;
                public InboxRestoreBanner A01;
                public InboxRestoringBanner A02;
                public EbPinReminderInboxBanner A03;
                public AggregatedReminderNotifQuickPromotionBanner A04;
                public BusinessInboxChatHeadsPromotionBanner A05;
                public BusinessInboxFAQQuickPromotionBanner A06;
                public HMPSQuickPromotionBanner A07;
                public PrivateReplyCommentTabQuickPromotion A08;
                public ToolsTabQuickPromotionBanner A09;
                public ThreadListBannerImplementation A0A;
                public ThreadListQPMsysBannerImplementation A0B;
                public StorageManagementUpsellBanner A0C;
                public Object A0D;
                public Object A0E;
                public Object A0F;
                public Object A0G;
                public Object A0H;
                public Object A0I;
                public Object A0J;
                public Object A0K;
                public Object A0L;
                public Object A0M;
                public Object A0N;
                public Object A0O;
                public Object A0P;
                public Object A0Q;
                public final Context A0R;
                public final C0X0 A0S;
                public final LifecycleOwner A0T;
                public final FbUserSession A0U;
                public final AbstractC90674Kz A0W;
                public final InterfaceC88964Cw A0X;
                public final C44031wc A0Y;
                public final ParcelableSecondaryData A0a;
                public final C4H2 A0V = C1Y9.A02;
                public final C1YE A0Z = C1YE.A01;

                {
                    this.A0R = context;
                    this.A0X = interfaceC88964Cw;
                    this.A0T = lifecycleOwner;
                    this.A0S = c0x0;
                    this.A0W = abstractC90674Kz;
                    this.A0Y = c44031wc;
                    this.A0U = fbUserSession;
                    this.A0a = parcelableSecondaryData;
                }

                public static MessagingAdsQuickPromotionBanner A00(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18P.A1I(context2, interfaceC88964Cw2);
                    MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner = new MessagingAdsQuickPromotionBanner();
                    messagingAdsQuickPromotionBanner.A00 = context2;
                    messagingAdsQuickPromotionBanner.A06 = interfaceC88964Cw2;
                    messagingAdsQuickPromotionBanner.A01 = fbUserSession2;
                    messagingAdsQuickPromotionBanner.A02 = C273318u.A00(68082);
                    messagingAdsQuickPromotionBanner.A05 = C273318u.A00(67245);
                    messagingAdsQuickPromotionBanner.A03 = C18N.A0L();
                    messagingAdsQuickPromotionBanner.A04 = AbstractC29061Hl.A02(fbUserSession2, 132479);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return messagingAdsQuickPromotionBanner;
                }

                public static InboxRestoreBanner A01(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18P.A1I(context2, interfaceC88964Cw2);
                    InboxRestoreBanner inboxRestoreBanner = new InboxRestoreBanner();
                    inboxRestoreBanner.A00 = context2;
                    inboxRestoreBanner.A05 = interfaceC88964Cw2;
                    inboxRestoreBanner.A02 = fbUserSession2;
                    inboxRestoreBanner.A08 = AnonymousClass016.A01(new C22452Als(inboxRestoreBanner, 32));
                    inboxRestoreBanner.A04 = C273518x.A00(67219);
                    inboxRestoreBanner.A03 = C273318u.A00(69401);
                    inboxRestoreBanner.A01 = new C63542uE(inboxRestoreBanner, 0);
                    Integer num = C0RG.A0C;
                    inboxRestoreBanner.A07 = AnonymousClass016.A00(num, new C22452Als(inboxRestoreBanner, 31));
                    inboxRestoreBanner.A06 = AnonymousClass016.A00(num, new C22452Als(inboxRestoreBanner, 30));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return inboxRestoreBanner;
                }

                public static InboxRestoringBanner A02(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18P.A1I(context2, interfaceC88964Cw2);
                    InboxRestoringBanner inboxRestoringBanner = new InboxRestoringBanner();
                    inboxRestoringBanner.A00 = context2;
                    inboxRestoringBanner.A03 = interfaceC88964Cw2;
                    inboxRestoringBanner.A02 = fbUserSession2;
                    inboxRestoringBanner.A04 = AnonymousClass016.A01(new C22452Als(inboxRestoringBanner, 33));
                    inboxRestoringBanner.A01 = new C63542uE(inboxRestoringBanner, 1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return inboxRestoringBanner;
                }

                public static EbPinReminderInboxBanner A03(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C24750yX.A0G(context2, 1);
                    C24750yX.A0G(interfaceC88964Cw2, 2);
                    EbPinReminderInboxBanner ebPinReminderInboxBanner = new EbPinReminderInboxBanner();
                    ebPinReminderInboxBanner.A00 = context2;
                    ebPinReminderInboxBanner.A06 = interfaceC88964Cw2;
                    ebPinReminderInboxBanner.A02 = fbUserSession2;
                    Integer num = C0RG.A0C;
                    ebPinReminderInboxBanner.A07 = AnonymousClass016.A00(num, new C22452Als(ebPinReminderInboxBanner, 36));
                    ebPinReminderInboxBanner.A01 = new C63542uE(ebPinReminderInboxBanner, 2);
                    ebPinReminderInboxBanner.A03 = AbstractC29061Hl.A02(fbUserSession2, 66213);
                    ebPinReminderInboxBanner.A04 = (C462021k) C1C7.A05(fbUserSession2, 82261);
                    ebPinReminderInboxBanner.A08 = AnonymousClass016.A00(num, new C22452Als(ebPinReminderInboxBanner, 37));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return ebPinReminderInboxBanner;
                }

                @NeverInline
                public static AggregatedReminderNotifQuickPromotionBanner A04(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                    C18Q.A0W(context2, interfaceC88964Cw2, fbUserSession2);
                    AggregatedReminderNotifQuickPromotionBanner aggregatedReminderNotifQuickPromotionBanner = new AggregatedReminderNotifQuickPromotionBanner();
                    aggregatedReminderNotifQuickPromotionBanner.A00 = context2;
                    aggregatedReminderNotifQuickPromotionBanner.A03 = interfaceC88964Cw2;
                    aggregatedReminderNotifQuickPromotionBanner.A01 = fbUserSession2;
                    aggregatedReminderNotifQuickPromotionBanner.A02 = C18N.A0L();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return aggregatedReminderNotifQuickPromotionBanner;
                }

                public static BusinessInboxFAQQuickPromotionBanner A05(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18P.A1J(context2, interfaceC88964Cw2);
                    BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = new BusinessInboxFAQQuickPromotionBanner();
                    businessInboxFAQQuickPromotionBanner.A00 = context2;
                    businessInboxFAQQuickPromotionBanner.A01 = fbUserSession2;
                    businessInboxFAQQuickPromotionBanner.A04 = interfaceC88964Cw2;
                    businessInboxFAQQuickPromotionBanner.A03 = C18N.A0L();
                    businessInboxFAQQuickPromotionBanner.A02 = AbstractC29061Hl.A02(fbUserSession2, 67625);
                    String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                    businessInboxFAQQuickPromotionBanner.A07 = str2;
                    C28051Cd c28051CdA0S = C18N.A0S(C23A.A0I.A06(AbstractC10760Rg.A0Z(str2, "/")), "should_show_faq_banner");
                    C24750yX.A0C(c28051CdA0S);
                    businessInboxFAQQuickPromotionBanner.A06 = c28051CdA0S;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return businessInboxFAQQuickPromotionBanner;
                }

                public static HMPSQuickPromotionBanner A06(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18Q.A0W(context2, fbUserSession2, interfaceC88964Cw2);
                    HMPSQuickPromotionBanner hMPSQuickPromotionBanner = new HMPSQuickPromotionBanner();
                    hMPSQuickPromotionBanner.A00 = context2;
                    hMPSQuickPromotionBanner.A01 = fbUserSession2;
                    hMPSQuickPromotionBanner.A04 = interfaceC88964Cw2;
                    hMPSQuickPromotionBanner.A05 = new C69523Gd(hMPSQuickPromotionBanner);
                    hMPSQuickPromotionBanner.A02 = AbstractC29061Hl.A02(fbUserSession2, 163929);
                    hMPSQuickPromotionBanner.A03 = C273318u.A01(context2, 69064);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return hMPSQuickPromotionBanner;
                }

                @NeverInline
                public static PrivateReplyCommentTabQuickPromotion A07(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18P.A1I(context2, interfaceC88964Cw2);
                    PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion = new PrivateReplyCommentTabQuickPromotion();
                    privateReplyCommentTabQuickPromotion.A00 = context2;
                    privateReplyCommentTabQuickPromotion.A03 = interfaceC88964Cw2;
                    privateReplyCommentTabQuickPromotion.A01 = fbUserSession2;
                    privateReplyCommentTabQuickPromotion.A02 = C273318u.A00(67245);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return privateReplyCommentTabQuickPromotion;
                }

                public static ToolsTabQuickPromotionBanner A08(Context context2, FbUserSession fbUserSession2, InterfaceC88964Cw interfaceC88964Cw2) {
                    C18P.A1I(context2, interfaceC88964Cw2);
                    ToolsTabQuickPromotionBanner toolsTabQuickPromotionBanner = new ToolsTabQuickPromotionBanner();
                    toolsTabQuickPromotionBanner.A00 = context2;
                    toolsTabQuickPromotionBanner.A04 = interfaceC88964Cw2;
                    toolsTabQuickPromotionBanner.A01 = fbUserSession2;
                    toolsTabQuickPromotionBanner.A02 = C18N.A0L();
                    toolsTabQuickPromotionBanner.A03 = C273318u.A00(101357);
                    toolsTabQuickPromotionBanner.A05 = AnonymousClass016.A01(new C188458uW(toolsTabQuickPromotionBanner, 47));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return toolsTabQuickPromotionBanner;
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #3 {Exception -> 0x0085, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x006b, B:27:0x0071, B:28:0x007b, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:32:0x0081, B:33:0x0084), top: B:49:0x0013, outer: #2 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A09() {
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    if (this.A0D == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.business.adcreation.quickpromotion.MessagingAdsQuickPromotionBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.business.plugins.adcreation.BusinessAdcreationKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = C23C.A00;
                                    if (i2 != i || (bool = C23C.A01) == null) {
                                        if (C23C.A01 == null || i2 != i) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.business.adcreation.BusinessAdcreationKillSwitch");
                                            try {
                                                try {
                                                    C23C.A01 = true;
                                                    C23C.A00 = i;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = C23C.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    FbUserSession fbUserSession2 = this.A0U;
                                    Context context2 = this.A0R;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    C1tP c1tP = (C1tP) AbstractC272018e.A05(68082);
                                    if (c1tP.A00(fbUserSession2) || c1tP.A03(fbUserSession2, true)) {
                                        this.A00 = A00(context2, fbUserSession2, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0D = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e2) {
                                this.A0D = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0D != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[Catch: Exception -> 0x0072, all -> 0x0078, TryCatch #1 {Exception -> 0x0072, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004a, B:19:0x0060, B:21:0x006f, B:20:0x006d, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:35:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0A() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0E == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.encryptedbackups.inboxrestorebanner.InboxRestoreBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.encryptedbackups.plugins.EncryptedBackupsKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC464822s.A00 != i || (bool = AbstractC464822s.A01) == null) ? AbstractC464822s.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A0U;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    AnonymousClass223 anonymousClass223 = (AnonymousClass223) C272118f.A01(67219);
                                    if (anonymousClass223.A0N(fbUserSession2)) {
                                        InterfaceC90164Io interfaceC90164IoA06 = anonymousClass223.A06();
                                        C1DO c1do = C1DO.A07;
                                        C24750yX.A0D(c1do);
                                        if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726625253493L)) {
                                            obj = C1Y5.A03;
                                        } else {
                                            this.A01 = A01(this.A0R, fbUserSession2, this.A0X);
                                            obj = C1Y5.A02;
                                        }
                                        this.A0E = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                this.A0E = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0E != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x004e, B:20:0x005a, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0B() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0F == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.encryptedbackups.inboxrestoringbanner.InboxRestoringBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.encryptedbackups.plugins.EncryptedBackupsKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC464822s.A00 != i || (bool = AbstractC464822s.A01) == null) ? AbstractC464822s.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A0U;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    if (((AnonymousClass223) C272118f.A01(67219)).A0M(fbUserSession2)) {
                                        this.A02 = A02(this.A0R, fbUserSession2, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0F = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0F = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0F != C1Y5.A03;
                }

                private boolean A0C() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A0G == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.encryptedbackups.nvrestoreinboxbanner.EbNetworkVerificationRestoreInboxBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.encryptedbackups.plugins.EncryptedBackupsKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC464822s.A00 != i || (bool = AbstractC464822s.A01) == null) ? AbstractC464822s.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    C24750yX.A0G(this.A0U, 0);
                                    C272118f.A01(67221);
                                }
                                this.A0G = C1Y5.A03;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } catch (Exception e) {
                                this.A0G = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0G != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x004e, B:20:0x005a, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0D() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0H == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.encryptedbackups.pinremindersinboxbanner.EbPinReminderInboxBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.encryptedbackups.plugins.EncryptedBackupsKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC464822s.A00 != i || (bool = AbstractC464822s.A01) == null) ? AbstractC464822s.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A0U;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    if (((AnonymousClass223) C272118f.A01(67219)).A0A()) {
                                        this.A03 = A03(this.A0R, fbUserSession2, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0H = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0H = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0H != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x004a, B:20:0x0058, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0E() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0I == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.nativepagereply.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.NativepagereplyAggregatedreminderKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AnonymousClass232.A00 != i || (bool = AnonymousClass232.A01) == null) ? AnonymousClass232.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                                    if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                        this.A04 = A04(this.A0R, this.A0U, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0I = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0I = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0I != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x00c8, all -> 0x00ce, TryCatch #1 {Exception -> 0x00c8, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x0076, B:27:0x008a, B:29:0x0096, B:31:0x00a2, B:33:0x00b1, B:34:0x00be, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:38:0x00c4, B:39:0x00c7), top: B:54:0x0013, outer: #2 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0F() {
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    if (this.A0J == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.nativepagereply.chatheads.disclosure.BusinessInboxChatHeadsPromotionBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.nativepagereply.plugins.chatheads.NativepagereplyChatheadsKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = AnonymousClass238.A00;
                                    if (i2 != i || (bool = AnonymousClass238.A01) == null) {
                                        if (AnonymousClass238.A01 == null || i2 != i) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.nativepagereply.chatheads.NativepagereplyChatheadsKillSwitch");
                                            try {
                                                try {
                                                    AnonymousClass238.A01 = true;
                                                    AnonymousClass238.A00 = i;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = AnonymousClass238.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    Context context2 = this.A0R;
                                    FbUserSession fbUserSession2 = this.A0U;
                                    C28051Cd c28051Cd = BusinessInboxChatHeadsPromotionBanner.A08;
                                    C24750yX.A0G(context2, 0);
                                    C24750yX.A0G(fbUserSession2, 1);
                                    AbstractC272018e.A05(68086);
                                    if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                        C273418w c273418wA01 = C273318u.A01(context2, 67037);
                                        if (!AnonymousClass001.A1U(C18N.A0n(context2, 66210)) || ((C48202Ak) C273418w.A0D(c273418wA01)).A01() || C18P.A0W().Ac7(C24N.A09, false) || !C18N.A1X(C1CO.A08(), 36318033001592113L)) {
                                            obj = C1Y5.A03;
                                        } else {
                                            this.A05 = new BusinessInboxChatHeadsPromotionBanner(context2, this.A0S, fbUserSession2, this.A0X);
                                            obj = C1Y5.A02;
                                        }
                                        this.A0J = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                this.A0J = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0J != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0048, B:19:0x0055, B:18:0x0053, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:33:0x0013, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0G() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0K == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.nativepagereply.faq.disclosure.BusinessInboxFAQQuickPromotionBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.nativepagereply.plugins.faq.NativepagereplyFaqKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AnonymousClass236.A00 != i || (bool = AnonymousClass236.A01) == null) ? AnonymousClass236.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    Context context2 = this.A0R;
                                    FbUserSession fbUserSession2 = this.A0U;
                                    C24750yX.A0G(fbUserSession2, 1);
                                    AbstractC272018e.A05(68091);
                                    if (AnonymousClass237.A00()) {
                                        this.A06 = A05(context2, fbUserSession2, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0K = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0K = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0K != C1Y5.A03;
                }

                private boolean A0H() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0L == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.nativepagereply.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.HMPSKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AnonymousClass234.A00 != i || (bool = AnonymousClass234.A01) == null) ? AnonymousClass234.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    this.A07 = A06(this.A0R, this.A0U, this.A0X);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                this.A0L = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } catch (Exception e) {
                                this.A0L = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0L != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0050, B:20:0x005a, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0I() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0M == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.nativepagereply.privatereplytab.upsell.PrivateReplyCommentTabQuickPromotion");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.nativepagereply.plugins.privatereplytab.PrivateReplyTabKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (C1eK.A00 != i || (bool = C1eK.A01) == null) ? C1eK.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A0U;
                                    Context context2 = this.A0R;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    if (((C34611eL) AbstractC272018e.A05(68103)).A00(fbUserSession2)) {
                                        this.A08 = A07(context2, fbUserSession2, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0M = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0M = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0M != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0048, B:19:0x0055, B:18:0x0053, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:33:0x0013, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0J() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0N == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.nativepagereply.toolstab.quickpromotion.ToolsTabQuickPromotionBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.nativepagereply.plugins.toolstab.BusinessInboxToolsTabKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC34591eI.A00 != i || (bool = AbstractC34591eI.A01) == null) ? AbstractC34591eI.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    Context context2 = this.A0R;
                                    FbUserSession fbUserSession2 = this.A0U;
                                    C24750yX.A0G(fbUserSession2, 1);
                                    AbstractC272018e.A05(68105);
                                    if (C34601eJ.A00(fbUserSession2)) {
                                        this.A09 = A08(context2, fbUserSession2, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0N = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0N = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0N != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x0065 A[Catch: Exception -> 0x0089, all -> 0x008f, TryCatch #0 {Exception -> 0x0089, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:20:0x0068, B:22:0x0079, B:23:0x0086, B:19:0x0065, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:37:0x0013, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0K() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A0O == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.quickpromotion.threadlist.threadlistbanner.ThreadListBannerImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.quickpromotion.plugins.threadlist.QuickpromotionThreadlistKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (C22t.A00 != i || (bool = C22t.A01) == null) ? C22t.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A0U;
                                    Context context2 = this.A0R;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                                    C273418w c273418wA00 = C273518x.A00(131091);
                                    boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                    if (!c34331dm.A03(fbUserSession2, 42) || (zBooleanValue && !C18N.A1X((InterfaceC90164Io) C273418w.A0D(c273418wA00), 36314081631739978L))) {
                                        obj = C1Y5.A03;
                                    } else {
                                        this.A0A = new ThreadListBannerImplementation(context2, fbUserSession2, this.A0W, this.A0X);
                                        obj = C1Y5.A02;
                                    }
                                    this.A0O = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A0O = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0O != C1Y5.A03;
                }

                private boolean A0L() {
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    if (this.A0P == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.quickpromotion.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.quickpromotion.plugins.threadlistmsys.QuickpromotionThreadlistmsysKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = AbstractC464222k.A00;
                                    if (i2 != i || (bool = AbstractC464222k.A01) == null) {
                                        if (AbstractC464222k.A01 == null || i2 != i) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.quickpromotion.threadlistmsys.QuickpromotionThreadlistmsysKillSwitch");
                                            try {
                                                try {
                                                    AbstractC464222k.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316087381600793L));
                                                    AbstractC464222k.A00 = i;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = AbstractC464222k.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    this.A0B = new ThreadListQPMsysBannerImplementation(this.A0R, this.A0U, this.A0X);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                this.A0P = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } catch (Exception e2) {
                                this.A0P = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0P != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x00b7 A[Catch: Exception -> 0x00c3, all -> 0x00c9, TryCatch #2 {Exception -> 0x00c3, blocks: (B:5:0x0013, B:7:0x001b, B:25:0x008a, B:27:0x00a9, B:29:0x00b9, B:28:0x00b7, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:23:0x0082, B:16:0x0035, B:22:0x007f, B:33:0x00bf, B:34:0x00c2), top: B:50:0x0013, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A0M() {
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    if (this.A0Q == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0Z;
                        c1ye.A02("messaging.storagemanagement.upsells.upsellbanner.impl.StorageManagementUpsellBanner");
                        try {
                            try {
                                Boolean boolBZU = this.A0V.BZU("com.facebook.messaging.storagemanagement.upsells.plugins.upsellbanner.UpsellBannerKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = C23E.A00;
                                    if (i2 != i || (bool = C23E.A01) == null) {
                                        if (C23E.A01 == null || i2 != i) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.storagemanagement.upsells.upsellbanner.UpsellBannerKillSwitch");
                                            try {
                                                try {
                                                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                    C24750yX.A0C(contextA00);
                                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                    FbUserSession fbUserSession2 = C19p.A07;
                                                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                                    C272118f.A01(67420);
                                                    C24750yX.A0G(fbUserSessionA06, 0);
                                                    C23E.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323852682941191L));
                                                    C23E.A00 = i;
                                                } finally {
                                                    c1ye.A01();
                                                }
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        }
                                        zBooleanValue = C23E.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    FbUserSession fbUserSession3 = this.A0U;
                                    C24750yX.A0G(fbUserSession3, 0);
                                    C272118f.A01(67420);
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323852682941191L)) {
                                        this.A0C = new StorageManagementUpsellBanner(this.A0R, fbUserSession3, this.A0X);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0Q = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e2) {
                                this.A0Q = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0Q != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
                @Override // p000X.InterfaceC89864Ha
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C1GB Ab9(C41681s6 c41681s6, MigColorScheme migColorScheme, String str2) {
                    long j;
                    C40281pO c40281pO;
                    C1GB ls1;
                    C1GB c24992Boj;
                    C1GB c1gb;
                    C1GB c1gb2;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A0Z;
                    c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "getBannerComponent");
                    try {
                        try {
                            try {
                                if (str2.equals("msys_quick_promotion") && A0L()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.quickpromotion.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation", "getBannerComponent");
                                    final ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation = this.A0B;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C86253zw c86253zw = threadListQPMsysBannerImplementation.A00;
                                    if (c86253zw == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    ((C23Q) C273418w.A0D(threadListQPMsysBannerImplementation.A05)).A04(null, null, c86253zw.mResultSet.getLong(0, 0));
                                    FbUserSession fbUserSession2 = threadListQPMsysBannerImplementation.A03;
                                    C86253zw c86253zw2 = threadListQPMsysBannerImplementation.A00;
                                    String string = c86253zw2 != null ? c86253zw2.mResultSet.getString(0, 14) : null;
                                    C86253zw c86253zw3 = threadListQPMsysBannerImplementation.A00;
                                    String string2 = c86253zw3 != null ? c86253zw3.mResultSet.getString(0, 4) : null;
                                    C86253zw c86253zw4 = threadListQPMsysBannerImplementation.A00;
                                    String string3 = c86253zw4 != null ? c86253zw4.mResultSet.getString(0, 5) : null;
                                    C86253zw c86253zw5 = threadListQPMsysBannerImplementation.A00;
                                    String string4 = c86253zw5 != null ? c86253zw5.mResultSet.getString(0, 10) : null;
                                    C86253zw c86253zw6 = threadListQPMsysBannerImplementation.A00;
                                    String string5 = c86253zw6 != null ? c86253zw6.mResultSet.getString(0, 12) : null;
                                    C86253zw c86253zw7 = threadListQPMsysBannerImplementation.A00;
                                    if (c86253zw7 != null) {
                                        boolean z = c86253zw7.mResultSet.getNullableLong(0, 13) != null;
                                        final int i = 2;
                                        C1GB c25134Br1 = new C25134Br1(fbUserSession2, null, null, null, new EAL(threadListQPMsysBannerImplementation, i) { // from class: X.3SK

                                            /* renamed from: $t */
                                            public final int f313$t;
                                            public final Object A00;

                                            {
                                                this.f313$t = i;
                                                this.A00 = threadListQPMsysBannerImplementation;
                                            }

                                            @Override // p000X.EAL
                                            public void C19(View view) {
                                                InterfaceC88964Cw interfaceC88964Cw2;
                                                String str3;
                                                switch (this.f313$t) {
                                                    case 0:
                                                        HMPSQuickPromotionBanner hMPSQuickPromotionBanner = (HMPSQuickPromotionBanner) this.A00;
                                                        hMPSQuickPromotionBanner.A04.Br8("high_messages_per_second_quick_promotion_banner");
                                                        Integer numA01 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01();
                                                        Integer num = C0RG.A01;
                                                        if (numA01 == num) {
                                                            C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02);
                                                            c58453TGs.A0L = true;
                                                            C40431pd c40431pd = c58453TGs.A0G;
                                                            if (c40431pd != null) {
                                                                C24750yX.A0G(c58453TGs.A02, 0);
                                                                C40191pC c40191pC = ((C4LP) c40431pd).A00;
                                                                if (c40191pC != null) {
                                                                    c40191pC.A09(c40431pd);
                                                                }
                                                            }
                                                        }
                                                        ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A0M = false;
                                                        C205829pb c205829pb = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner.A03);
                                                        FbUserSession fbUserSession3 = hMPSQuickPromotionBanner.A01;
                                                        boolean z2 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01() == num;
                                                        C24750yX.A0G(fbUserSession3, 0);
                                                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_qp_dismiss");
                                                        if (c62112rgA0A.isSampled()) {
                                                            C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
                                                            C66482zc c66482zc = new C66482zc();
                                                            c66482zc.A03("is_hmps", Boolean.valueOf(z2));
                                                            C62112rg.A03(c66482zc, c62112rgA0A, fbUserSession3);
                                                            return;
                                                        }
                                                        return;
                                                    case 1:
                                                        interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                        str3 = "biim_private_replies_promotion_banner";
                                                        break;
                                                    default:
                                                        ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                        C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                        C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                        c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 13) : null, null);
                                                        interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                        str3 = "msys_quick_promotion";
                                                        break;
                                                }
                                                interfaceC88964Cw2.Br8(str3);
                                            }

                                            @Override // p000X.EAL
                                            public void CML(View view) {
                                                InterfaceC88964Cw interfaceC88964Cw2;
                                                String str3;
                                                switch (this.f313$t) {
                                                    case 0:
                                                        HMPSQuickPromotionBanner hMPSQuickPromotionBanner = (HMPSQuickPromotionBanner) this.A00;
                                                        C205829pb c205829pb = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner.A03);
                                                        FbUserSession fbUserSession3 = hMPSQuickPromotionBanner.A01;
                                                        boolean zA1W = C18O.A1W(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01(), C0RG.A01);
                                                        C24750yX.A0G(fbUserSession3, 0);
                                                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_qp_click");
                                                        if (c62112rgA0A.isSampled()) {
                                                            C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
                                                            C66472zb c66472zb = new C66472zb();
                                                            c66472zb.A03("is_hmps", Boolean.valueOf(zA1W));
                                                            C62112rg.A03(c66472zb, c62112rgA0A, fbUserSession3);
                                                        }
                                                        AbstractC68983Dw.A00(hMPSQuickPromotionBanner.A00);
                                                        return;
                                                    case 1:
                                                        C070909i c070909iA0M = C18O.A0M();
                                                        Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(471));
                                                        PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion = (PrivateReplyCommentTabQuickPromotion) this.A00;
                                                        c070909iA0M.A0B(privateReplyCommentTabQuickPromotion.A00, intentA07);
                                                        interfaceC88964Cw2 = privateReplyCommentTabQuickPromotion.A03;
                                                        str3 = "biim_private_replies_promotion_banner";
                                                        break;
                                                    default:
                                                        ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                        C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                        C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                        if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 9) : null, null).get())) {
                                                            interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                            str3 = "msys_quick_promotion";
                                                            break;
                                                        } else {
                                                            return;
                                                        }
                                                }
                                                interfaceC88964Cw2.Br8(str3);
                                            }

                                            @Override // p000X.EAL
                                            public void CSS(View view) {
                                                InterfaceC88964Cw interfaceC88964Cw2;
                                                String str3;
                                                switch (this.f313$t) {
                                                    case 0:
                                                        return;
                                                    case 1:
                                                        interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                        str3 = "biim_private_replies_promotion_banner";
                                                        break;
                                                    default:
                                                        ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                        C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                        C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                        if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 11) : null, null).get())) {
                                                            interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                            str3 = "msys_quick_promotion";
                                                            break;
                                                        } else {
                                                            return;
                                                        }
                                                }
                                                interfaceC88964Cw2.Br8(str3);
                                            }
                                        }, migColorScheme, null, string, string2, string3, string4, string5, z, true);
                                        j = c1ye.A00;
                                        c1gb = c25134Br1;
                                        if (Systrace.A0F(j)) {
                                            c1gb2 = c25134Br1;
                                            C0CT.A00(j, 820237276);
                                            c1gb = c1gb2;
                                        }
                                    } else {
                                        final int i2 = 2;
                                        C1GB c25134Br12 = new C25134Br1(fbUserSession2, null, null, null, new EAL(threadListQPMsysBannerImplementation, i2) { // from class: X.3SK

                                            /* renamed from: $t */
                                            public final int f313$t;
                                            public final Object A00;

                                            {
                                                this.f313$t = i2;
                                                this.A00 = threadListQPMsysBannerImplementation;
                                            }

                                            @Override // p000X.EAL
                                            public void C19(View view) {
                                                InterfaceC88964Cw interfaceC88964Cw2;
                                                String str3;
                                                switch (this.f313$t) {
                                                    case 0:
                                                        HMPSQuickPromotionBanner hMPSQuickPromotionBanner = (HMPSQuickPromotionBanner) this.A00;
                                                        hMPSQuickPromotionBanner.A04.Br8("high_messages_per_second_quick_promotion_banner");
                                                        Integer numA01 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01();
                                                        Integer num = C0RG.A01;
                                                        if (numA01 == num) {
                                                            C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02);
                                                            c58453TGs.A0L = true;
                                                            C40431pd c40431pd = c58453TGs.A0G;
                                                            if (c40431pd != null) {
                                                                C24750yX.A0G(c58453TGs.A02, 0);
                                                                C40191pC c40191pC = ((C4LP) c40431pd).A00;
                                                                if (c40191pC != null) {
                                                                    c40191pC.A09(c40431pd);
                                                                }
                                                            }
                                                        }
                                                        ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A0M = false;
                                                        C205829pb c205829pb = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner.A03);
                                                        FbUserSession fbUserSession3 = hMPSQuickPromotionBanner.A01;
                                                        boolean z2 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01() == num;
                                                        C24750yX.A0G(fbUserSession3, 0);
                                                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_qp_dismiss");
                                                        if (c62112rgA0A.isSampled()) {
                                                            C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
                                                            C66482zc c66482zc = new C66482zc();
                                                            c66482zc.A03("is_hmps", Boolean.valueOf(z2));
                                                            C62112rg.A03(c66482zc, c62112rgA0A, fbUserSession3);
                                                            return;
                                                        }
                                                        return;
                                                    case 1:
                                                        interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                        str3 = "biim_private_replies_promotion_banner";
                                                        break;
                                                    default:
                                                        ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                        C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                        C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                        c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 13) : null, null);
                                                        interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                        str3 = "msys_quick_promotion";
                                                        break;
                                                }
                                                interfaceC88964Cw2.Br8(str3);
                                            }

                                            @Override // p000X.EAL
                                            public void CML(View view) {
                                                InterfaceC88964Cw interfaceC88964Cw2;
                                                String str3;
                                                switch (this.f313$t) {
                                                    case 0:
                                                        HMPSQuickPromotionBanner hMPSQuickPromotionBanner = (HMPSQuickPromotionBanner) this.A00;
                                                        C205829pb c205829pb = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner.A03);
                                                        FbUserSession fbUserSession3 = hMPSQuickPromotionBanner.A01;
                                                        boolean zA1W = C18O.A1W(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01(), C0RG.A01);
                                                        C24750yX.A0G(fbUserSession3, 0);
                                                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_qp_click");
                                                        if (c62112rgA0A.isSampled()) {
                                                            C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
                                                            C66472zb c66472zb = new C66472zb();
                                                            c66472zb.A03("is_hmps", Boolean.valueOf(zA1W));
                                                            C62112rg.A03(c66472zb, c62112rgA0A, fbUserSession3);
                                                        }
                                                        AbstractC68983Dw.A00(hMPSQuickPromotionBanner.A00);
                                                        return;
                                                    case 1:
                                                        C070909i c070909iA0M = C18O.A0M();
                                                        Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(471));
                                                        PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion = (PrivateReplyCommentTabQuickPromotion) this.A00;
                                                        c070909iA0M.A0B(privateReplyCommentTabQuickPromotion.A00, intentA07);
                                                        interfaceC88964Cw2 = privateReplyCommentTabQuickPromotion.A03;
                                                        str3 = "biim_private_replies_promotion_banner";
                                                        break;
                                                    default:
                                                        ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                        C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                        C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                        if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 9) : null, null).get())) {
                                                            interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                            str3 = "msys_quick_promotion";
                                                            break;
                                                        } else {
                                                            return;
                                                        }
                                                }
                                                interfaceC88964Cw2.Br8(str3);
                                            }

                                            @Override // p000X.EAL
                                            public void CSS(View view) {
                                                InterfaceC88964Cw interfaceC88964Cw2;
                                                String str3;
                                                switch (this.f313$t) {
                                                    case 0:
                                                        return;
                                                    case 1:
                                                        interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                        str3 = "biim_private_replies_promotion_banner";
                                                        break;
                                                    default:
                                                        ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                        C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                        C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                        if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 11) : null, null).get())) {
                                                            interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                            str3 = "msys_quick_promotion";
                                                            break;
                                                        } else {
                                                            return;
                                                        }
                                                }
                                                interfaceC88964Cw2.Br8(str3);
                                            }
                                        }, migColorScheme, null, string, string2, string3, string4, string5, z, true);
                                        j = c1ye.A00;
                                        c1gb = c25134Br12;
                                        if (Systrace.A0F(j)) {
                                        }
                                    }
                                } else if (str2.equals("ENCRYPTED_BACKUPS_INBOX_RESTORE_BANNER") && A0A()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.encryptedbackups.inboxrestorebanner.InboxRestoreBanner", "getBannerComponent");
                                    InboxRestoreBanner inboxRestoreBanner = this.A01;
                                    C24750yX.A0G(migColorScheme, 1);
                                    AnonymousClass223 anonymousClass223 = (AnonymousClass223) C273418w.A0D(inboxRestoreBanner.A04);
                                    FbUserSession fbUserSession3 = inboxRestoreBanner.A02;
                                    if (C18N.A1V(AbstractC62132rj.A03(), anonymousClass223.A06(), 36315726622369885L)) {
                                        c24992Boj = new C196249Mt(fbUserSession3, (InterfaceC21951AdA) inboxRestoreBanner.A06.getValue(), migColorScheme);
                                    } else {
                                        c24992Boj = new C24992Boj(fbUserSession3, (E7Z) inboxRestoreBanner.A07.getValue(), migColorScheme, ((C78603ky) C272118f.A01(82167)).A01(inboxRestoreBanner.A02) ? 2132023816 : 2132023818);
                                    }
                                    j = c1ye.A00;
                                    c1gb2 = c24992Boj;
                                    c1gb = c24992Boj;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("quick_promotion") && A0K()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.quickpromotion.threadlist.threadlistbanner.ThreadListBannerImplementation", "getBannerComponent");
                                    ThreadListBannerImplementation threadListBannerImplementation = this.A0A;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C41M c41m = threadListBannerImplementation.A00;
                                    QuickPromotionDefinition quickPromotionDefinition = c41m != null ? c41m.A02 : null;
                                    C40391pZ c40391pZ = (C40391pZ) C273418w.A0D(threadListBannerImplementation.A07);
                                    String str3 = quickPromotionDefinition != null ? quickPromotionDefinition._promotionId : null;
                                    if (("767910788638668".equals(str3) || "447190871213065".equals(str3) || "375666685440106".equals(str3) || "417624957564736".equals(str3) || "1138805000872629".equals(str3)) && (c40281pO = c40391pZ.A00) != null) {
                                        c40391pZ.A01 = true;
                                        View view = c40281pO.A00;
                                        if (view != null) {
                                            view.setVisibility(8);
                                        }
                                    }
                                    C465322z c465322z = threadListBannerImplementation.A0B;
                                    final FbUserSession fbUserSession4 = threadListBannerImplementation.A03;
                                    C41M c41m2 = threadListBannerImplementation.A00;
                                    if (c41m2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    Runnable runnable = threadListBannerImplementation.A0D;
                                    C24750yX.A0G(runnable, 4);
                                    AbstractC120575mF abstractC120575mF = c41m2.A01;
                                    final QuickPromotionDefinition quickPromotionDefinition2 = c41m2.A02;
                                    InterstitialTrigger interstitialTrigger = c41m2.A00;
                                    String strAuD = abstractC120575mF.AuD();
                                    NM5 nm5A1H = ((HTL) AbstractC272018e.A05(448)).A1H(c41681s6.A0C, fbUserSession4, interstitialTrigger, quickPromotionDefinition2.A05(), quickPromotionDefinition2, strAuD);
                                    final C3MM c3mm = (C3MM) AbstractC272018e.A05(131662);
                                    C24750yX.A0F(nm5A1H);
                                    if (!C18N.A1X(c465322z.A00.A00, 36310521103909292L) || quickPromotionDefinition2.A01() == null) {
                                        ls1 = new Ls1(fbUserSession4, C29X.A02, null, AbstractC47224MeX.A00(new C3N6(runnable, 6), interstitialTrigger.A01, quickPromotionDefinition2, nm5A1H), new C48036MsW(fbUserSession4, c3mm, quickPromotionDefinition2), quickPromotionDefinition2.template == QuickPromotionDefinition.TemplateType.A0b ? MFO.SECONDARY : MFO.PRIMARY, migColorScheme, true, false);
                                    } else {
                                        C38389IJm c38389IJmA05 = C38678IUt.A05(c41681s6);
                                        c38389IJmA05.A2P(fbUserSession4);
                                        c38389IJmA05.A2Q(interstitialTrigger);
                                        c38389IJmA05.A2T(strAuD);
                                        c38389IJmA05.A2S(runnable);
                                        c38389IJmA05.A2R(quickPromotionDefinition2);
                                        c38389IJmA05.A01.A04 = new InterfaceC50471OUi() { // from class: X.3TT
                                            @Override // p000X.InterfaceC50471OUi
                                            public void BnQ(EnumC46617MHz enumC46617MHz) {
                                                c3mm.A01(enumC46617MHz, quickPromotionDefinition2._promotionId);
                                            }
                                        };
                                        C1GB c1gbA2O = c38389IJmA05.A2O();
                                        C24750yX.A0F(c1gbA2O);
                                        ls1 = c1gbA2O;
                                    }
                                    String str4 = quickPromotionDefinition2._promotionId;
                                    C24750yX.A0G(str4, 1);
                                    long jA00 = C3MM.A00(c3mm, str4);
                                    if (((UserFlowLogger) C273418w.A0D(c3mm.A00)).isOngoingFlow(jA00)) {
                                        ((UserFlowLogger) C273418w.A0D(c3mm.A00)).flowMarkPoint(jA00, "qp_impression");
                                    }
                                    AbstractC47222MeV.A00(null, nm5A1H);
                                    j = c1ye.A00;
                                    c1gb = ls1;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = ls1;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("aggregated_reminder_notification_quick_promotion_banner") && A0E()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner", "getBannerComponent");
                                    AggregatedReminderNotifQuickPromotionBanner aggregatedReminderNotifQuickPromotionBanner = this.A04;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C1GB c25134Br13 = new C25134Br1(aggregatedReminderNotifQuickPromotionBanner.A01, null, null, null, new C3SL(aggregatedReminderNotifQuickPromotionBanner, 0), migColorScheme, null, null, c41681s6.A0P(2132018155), c41681s6.A0P(2132018154), c41681s6.A0P(2132018152), c41681s6.A0P(2132018153), true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br13;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br13;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("high_messages_per_second_quick_promotion_banner") && A0H()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner", "getBannerComponent");
                                    final HMPSQuickPromotionBanner hMPSQuickPromotionBanner = this.A07;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C205829pb c205829pb = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner.A03);
                                    FbUserSession fbUserSession5 = hMPSQuickPromotionBanner.A01;
                                    boolean zA1W = C18O.A1W(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01(), C0RG.A01);
                                    final int i3 = 0;
                                    C24750yX.A0G(fbUserSession5, 0);
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_qp_impression");
                                    if (c62112rgA0A.isSampled()) {
                                        C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
                                        C66492zd c66492zd = new C66492zd();
                                        c66492zd.A03("is_hmps", Boolean.valueOf(zA1W));
                                        C62112rg.A03(c66492zd, c62112rgA0A, fbUserSession5);
                                    }
                                    C1GB c25134Br14 = new C25134Br1(fbUserSession5, null, null, null, new EAL(hMPSQuickPromotionBanner, i3) { // from class: X.3SK

                                        /* renamed from: $t */
                                        public final int f313$t;
                                        public final Object A00;

                                        {
                                            this.f313$t = i3;
                                            this.A00 = hMPSQuickPromotionBanner;
                                        }

                                        @Override // p000X.EAL
                                        public void C19(View view2) {
                                            InterfaceC88964Cw interfaceC88964Cw2;
                                            String str32;
                                            switch (this.f313$t) {
                                                case 0:
                                                    HMPSQuickPromotionBanner hMPSQuickPromotionBanner2 = (HMPSQuickPromotionBanner) this.A00;
                                                    hMPSQuickPromotionBanner2.A04.Br8("high_messages_per_second_quick_promotion_banner");
                                                    Integer numA01 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A01();
                                                    Integer num = C0RG.A01;
                                                    if (numA01 == num) {
                                                        C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02);
                                                        c58453TGs.A0L = true;
                                                        C40431pd c40431pd = c58453TGs.A0G;
                                                        if (c40431pd != null) {
                                                            C24750yX.A0G(c58453TGs.A02, 0);
                                                            C40191pC c40191pC = ((C4LP) c40431pd).A00;
                                                            if (c40191pC != null) {
                                                                c40191pC.A09(c40431pd);
                                                            }
                                                        }
                                                    }
                                                    ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A0M = false;
                                                    C205829pb c205829pb2 = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner2.A03);
                                                    FbUserSession fbUserSession32 = hMPSQuickPromotionBanner2.A01;
                                                    boolean z2 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A01() == num;
                                                    C24750yX.A0G(fbUserSession32, 0);
                                                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c205829pb2.A00), "messenger_business_high_messages_per_second_qp_dismiss");
                                                    if (c62112rgA0A2.isSampled()) {
                                                        C62112rg.A06(c62112rgA0A2, "business_high_messages_per_second");
                                                        C66482zc c66482zc = new C66482zc();
                                                        c66482zc.A03("is_hmps", Boolean.valueOf(z2));
                                                        C62112rg.A03(c66482zc, c62112rgA0A2, fbUserSession32);
                                                        return;
                                                    }
                                                    return;
                                                case 1:
                                                    interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                    str32 = "biim_private_replies_promotion_banner";
                                                    break;
                                                default:
                                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                    C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                    C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                    c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 13) : null, null);
                                                    interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                    str32 = "msys_quick_promotion";
                                                    break;
                                            }
                                            interfaceC88964Cw2.Br8(str32);
                                        }

                                        @Override // p000X.EAL
                                        public void CML(View view2) {
                                            InterfaceC88964Cw interfaceC88964Cw2;
                                            String str32;
                                            switch (this.f313$t) {
                                                case 0:
                                                    HMPSQuickPromotionBanner hMPSQuickPromotionBanner2 = (HMPSQuickPromotionBanner) this.A00;
                                                    C205829pb c205829pb2 = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner2.A03);
                                                    FbUserSession fbUserSession32 = hMPSQuickPromotionBanner2.A01;
                                                    boolean zA1W2 = C18O.A1W(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A01(), C0RG.A01);
                                                    C24750yX.A0G(fbUserSession32, 0);
                                                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c205829pb2.A00), "messenger_business_high_messages_per_second_qp_click");
                                                    if (c62112rgA0A2.isSampled()) {
                                                        C62112rg.A06(c62112rgA0A2, "business_high_messages_per_second");
                                                        C66472zb c66472zb = new C66472zb();
                                                        c66472zb.A03("is_hmps", Boolean.valueOf(zA1W2));
                                                        C62112rg.A03(c66472zb, c62112rgA0A2, fbUserSession32);
                                                    }
                                                    AbstractC68983Dw.A00(hMPSQuickPromotionBanner2.A00);
                                                    return;
                                                case 1:
                                                    C070909i c070909iA0M = C18O.A0M();
                                                    Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(471));
                                                    PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion = (PrivateReplyCommentTabQuickPromotion) this.A00;
                                                    c070909iA0M.A0B(privateReplyCommentTabQuickPromotion.A00, intentA07);
                                                    interfaceC88964Cw2 = privateReplyCommentTabQuickPromotion.A03;
                                                    str32 = "biim_private_replies_promotion_banner";
                                                    break;
                                                default:
                                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                    C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                    C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                    if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 9) : null, null).get())) {
                                                        interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                        str32 = "msys_quick_promotion";
                                                        break;
                                                    } else {
                                                        return;
                                                    }
                                            }
                                            interfaceC88964Cw2.Br8(str32);
                                        }

                                        @Override // p000X.EAL
                                        public void CSS(View view2) {
                                            InterfaceC88964Cw interfaceC88964Cw2;
                                            String str32;
                                            switch (this.f313$t) {
                                                case 0:
                                                    return;
                                                case 1:
                                                    interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                    str32 = "biim_private_replies_promotion_banner";
                                                    break;
                                                default:
                                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                    C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                    C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                    if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 11) : null, null).get())) {
                                                        interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                        str32 = "msys_quick_promotion";
                                                        break;
                                                    } else {
                                                        return;
                                                    }
                                            }
                                            interfaceC88964Cw2.Br8(str32);
                                        }
                                    }, migColorScheme, null, ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01().intValue() == 1 ? "ls://circleicon?icon=message&iconColor=staticwhite&circleColor=honey" : "ls://circleicon?icon=message&iconColor=staticwhite&circleColor=green", c41681s6.A0P(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01().intValue() == 1 ? 2132023544 : 2132023543), c41681s6.A0P(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02)).A01().intValue() == 1 ? 2132023541 : 2132023540), c41681s6.A0P(2132023542), null, true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br14;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br14;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("biim_faq_quick_promotion_banner") && A0G()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.faq.disclosure.BusinessInboxFAQQuickPromotionBanner", "getBannerComponent");
                                    BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = this.A06;
                                    C24750yX.A0G(migColorScheme, 1);
                                    FbUserSession fbUserSession6 = ((GE2) C273418w.A0D(businessInboxFAQQuickPromotionBanner.A02)).A00;
                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_faq_setting_qp_impression");
                                    if (c62112rgA0A2.isSampled()) {
                                        C62112rg.A06(c62112rgA0A2, "business_inbox_faq");
                                        C62112rg.A03(new C66462za(), c62112rgA0A2, fbUserSession6);
                                    }
                                    C28051Cd c28051CdA0S = C18N.A0S(C23A.A0I.A06(AbstractC10760Rg.A0Z(businessInboxFAQQuickPromotionBanner.A07, "/")), "already_showed_faq_banner");
                                    C24750yX.A0C(c28051CdA0S);
                                    C18P.A14(businessInboxFAQQuickPromotionBanner.A03.A00, c28051CdA0S, true);
                                    C1GB c25134Br15 = new C25134Br1(businessInboxFAQQuickPromotionBanner.A01, null, null, null, new C3SL(businessInboxFAQQuickPromotionBanner, 2), migColorScheme, null, null, c41681s6.A0P(2132022537), c41681s6.A0P(2132022536), c41681s6.A0P(2132022535), c41681s6.A0P(2132022534), true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br15;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br15;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("biim_chat_heads_promotion_banner") && A0F()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.chatheads.disclosure.BusinessInboxChatHeadsPromotionBanner", "getBannerComponent");
                                    BusinessInboxChatHeadsPromotionBanner businessInboxChatHeadsPromotionBanner = this.A05;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C69513Gc c69513Gc = (C69513Gc) C273418w.A0D(businessInboxChatHeadsPromotionBanner.A05);
                                    FbUserSession fbUserSession7 = businessInboxChatHeadsPromotionBanner.A02;
                                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_chat_heads_upsell_qp_impression");
                                    if (C273418w.A0K(c69513Gc.A00) && c62112rgA0A3.isSampled()) {
                                        C62112rg.A06(c62112rgA0A3, "biim_chat_heads_upsell");
                                        C62112rg.A03(new C66442zY(), c62112rgA0A3, fbUserSession7);
                                    }
                                    C18N.A1I(C273418w.A0A(businessInboxChatHeadsPromotionBanner.A04), BusinessInboxChatHeadsPromotionBanner.A08, true);
                                    C1GB c25134Br16 = new C25134Br1(fbUserSession7, null, null, null, new C3SL(businessInboxChatHeadsPromotionBanner, 1), migColorScheme, null, "ls://circleicon?icon=chat-heads&iconColor=staticwhite&circleColor=green", c41681s6.A0P(2132019994), c41681s6.A0P(2132019993), c41681s6.A0P(2132019992), c41681s6.A0P(2132019991), true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br16;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br16;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("biim_private_replies_promotion_banner") && A0I()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.privatereplytab.upsell.PrivateReplyCommentTabQuickPromotion", "getBannerComponent");
                                    final PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion = this.A08;
                                    final int i4 = 1;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C3LW c3lw = (C3LW) C273418w.A0D(privateReplyCommentTabQuickPromotion.A02);
                                    FbUserSession fbUserSession8 = privateReplyCommentTabQuickPromotion.A01;
                                    c3lw.A01(fbUserSession8, EnumC25969CLp.A04);
                                    C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                                    c49312FhA05.A2R(C01892.messenger_qps_messenger_side_chats_qp);
                                    C49302Fg c49302FgA2N = c49312FhA05.A2N();
                                    Context context2 = privateReplyCommentTabQuickPromotion.A00;
                                    C1GB c25134Br17 = new C25134Br1(fbUserSession8, c49302FgA2N, null, MFO.SECONDARY, new EAL(privateReplyCommentTabQuickPromotion, i4) { // from class: X.3SK

                                        /* renamed from: $t */
                                        public final int f313$t;
                                        public final Object A00;

                                        {
                                            this.f313$t = i4;
                                            this.A00 = privateReplyCommentTabQuickPromotion;
                                        }

                                        @Override // p000X.EAL
                                        public void C19(View view2) {
                                            InterfaceC88964Cw interfaceC88964Cw2;
                                            String str32;
                                            switch (this.f313$t) {
                                                case 0:
                                                    HMPSQuickPromotionBanner hMPSQuickPromotionBanner2 = (HMPSQuickPromotionBanner) this.A00;
                                                    hMPSQuickPromotionBanner2.A04.Br8("high_messages_per_second_quick_promotion_banner");
                                                    Integer numA01 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A01();
                                                    Integer num = C0RG.A01;
                                                    if (numA01 == num) {
                                                        C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02);
                                                        c58453TGs.A0L = true;
                                                        C40431pd c40431pd = c58453TGs.A0G;
                                                        if (c40431pd != null) {
                                                            C24750yX.A0G(c58453TGs.A02, 0);
                                                            C40191pC c40191pC = ((C4LP) c40431pd).A00;
                                                            if (c40191pC != null) {
                                                                c40191pC.A09(c40431pd);
                                                            }
                                                        }
                                                    }
                                                    ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A0M = false;
                                                    C205829pb c205829pb2 = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner2.A03);
                                                    FbUserSession fbUserSession32 = hMPSQuickPromotionBanner2.A01;
                                                    boolean z2 = ((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A01() == num;
                                                    C24750yX.A0G(fbUserSession32, 0);
                                                    C62112rg c62112rgA0A22 = C18O.A0A(C273418w.A03(c205829pb2.A00), "messenger_business_high_messages_per_second_qp_dismiss");
                                                    if (c62112rgA0A22.isSampled()) {
                                                        C62112rg.A06(c62112rgA0A22, "business_high_messages_per_second");
                                                        C66482zc c66482zc = new C66482zc();
                                                        c66482zc.A03("is_hmps", Boolean.valueOf(z2));
                                                        C62112rg.A03(c66482zc, c62112rgA0A22, fbUserSession32);
                                                        return;
                                                    }
                                                    return;
                                                case 1:
                                                    interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                    str32 = "biim_private_replies_promotion_banner";
                                                    break;
                                                default:
                                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                    C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                    C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                    c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 13) : null, null);
                                                    interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                    str32 = "msys_quick_promotion";
                                                    break;
                                            }
                                            interfaceC88964Cw2.Br8(str32);
                                        }

                                        @Override // p000X.EAL
                                        public void CML(View view2) {
                                            InterfaceC88964Cw interfaceC88964Cw2;
                                            String str32;
                                            switch (this.f313$t) {
                                                case 0:
                                                    HMPSQuickPromotionBanner hMPSQuickPromotionBanner2 = (HMPSQuickPromotionBanner) this.A00;
                                                    C205829pb c205829pb2 = (C205829pb) C273418w.A0D(hMPSQuickPromotionBanner2.A03);
                                                    FbUserSession fbUserSession32 = hMPSQuickPromotionBanner2.A01;
                                                    boolean zA1W2 = C18O.A1W(((C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner2.A02)).A01(), C0RG.A01);
                                                    C24750yX.A0G(fbUserSession32, 0);
                                                    C62112rg c62112rgA0A22 = C18O.A0A(C273418w.A03(c205829pb2.A00), "messenger_business_high_messages_per_second_qp_click");
                                                    if (c62112rgA0A22.isSampled()) {
                                                        C62112rg.A06(c62112rgA0A22, "business_high_messages_per_second");
                                                        C66472zb c66472zb = new C66472zb();
                                                        c66472zb.A03("is_hmps", Boolean.valueOf(zA1W2));
                                                        C62112rg.A03(c66472zb, c62112rgA0A22, fbUserSession32);
                                                    }
                                                    AbstractC68983Dw.A00(hMPSQuickPromotionBanner2.A00);
                                                    return;
                                                case 1:
                                                    C070909i c070909iA0M = C18O.A0M();
                                                    Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(471));
                                                    PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion2 = (PrivateReplyCommentTabQuickPromotion) this.A00;
                                                    c070909iA0M.A0B(privateReplyCommentTabQuickPromotion2.A00, intentA07);
                                                    interfaceC88964Cw2 = privateReplyCommentTabQuickPromotion2.A03;
                                                    str32 = "biim_private_replies_promotion_banner";
                                                    break;
                                                default:
                                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                    C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                    C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                    if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 9) : null, null).get())) {
                                                        interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                        str32 = "msys_quick_promotion";
                                                        break;
                                                    } else {
                                                        return;
                                                    }
                                            }
                                            interfaceC88964Cw2.Br8(str32);
                                        }

                                        @Override // p000X.EAL
                                        public void CSS(View view2) {
                                            InterfaceC88964Cw interfaceC88964Cw2;
                                            String str32;
                                            switch (this.f313$t) {
                                                case 0:
                                                    return;
                                                case 1:
                                                    interfaceC88964Cw2 = ((PrivateReplyCommentTabQuickPromotion) this.A00).A03;
                                                    str32 = "biim_private_replies_promotion_banner";
                                                    break;
                                                default:
                                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = (ThreadListQPMsysBannerImplementation) this.A00;
                                                    C23Q c23q = (C23Q) C273418w.A0D(threadListQPMsysBannerImplementation2.A05);
                                                    C86253zw c86253zw8 = threadListQPMsysBannerImplementation2.A00;
                                                    if (AnonymousClass001.A1U(c23q.A01(threadListQPMsysBannerImplementation2.A02, null, c86253zw8 != null ? c86253zw8.mResultSet.getNullableLong(0, 11) : null, null).get())) {
                                                        interfaceC88964Cw2 = threadListQPMsysBannerImplementation2.A09;
                                                        str32 = "msys_quick_promotion";
                                                        break;
                                                    } else {
                                                        return;
                                                    }
                                            }
                                            interfaceC88964Cw2.Br8(str32);
                                        }
                                    }, migColorScheme, null, null, context2.getString(2132031001), context2.getString(2132031000), context2.getString(2132030999), null, true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br17;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br17;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("messaging_ads_quick_promotion_banner") && A09()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.adcreation.quickpromotion.MessagingAdsQuickPromotionBanner", "getBannerComponent");
                                    final MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner = this.A00;
                                    C24750yX.A0G(migColorScheme, 1);
                                    FbUserSession fbUserSession9 = messagingAdsQuickPromotionBanner.A01;
                                    final C3LC c3lc = (C3LC) AbstractC29061Hl.A06(fbUserSession9, 82258);
                                    C1tP c1tP = (C1tP) C273418w.A0D(messagingAdsQuickPromotionBanner.A02);
                                    C24750yX.A0G(fbUserSession9, 0);
                                    boolean z2 = false;
                                    if (c1tP.A02(fbUserSession9, false) && C18N.A1X(C1CO.A08(), 36320055931912138L)) {
                                        z2 = true;
                                    }
                                    C62112rg c62112rgA0A4 = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_qp_impression");
                                    if (C1CL.A02(fbUserSession9).mIsPageContext && c62112rgA0A4.isSampled()) {
                                        C62112rg.A05(c62112rgA0A4, fbUserSession9);
                                        c62112rgA0A4.A6Z("extra_data", null);
                                        c62112rgA0A4.Beo();
                                    }
                                    ((C48707NLu) C273418w.A0D(messagingAdsQuickPromotionBanner.A04)).A04(messagingAdsQuickPromotionBanner.A00, CLQ.A06);
                                    String strA0P = c41681s6.A0P(z2 ? 2132031282 : 2132031281);
                                    String strA0P2 = c41681s6.A0P(z2 ? 2132031277 : 2132031276);
                                    String strA0P3 = c41681s6.A0P(z2 ? 2132031279 : 2132031278);
                                    EAL eal = new EAL() { // from class: X.3SJ
                                        @Override // p000X.EAL
                                        public void C19(View view2) {
                                            MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner2 = messagingAdsQuickPromotionBanner;
                                            FbUserSession fbUserSession10 = messagingAdsQuickPromotionBanner2.A01;
                                            C62112rg c62112rgA0A5 = C18O.A0A(C18P.A0J(fbUserSession10), "biim_ad_creation_qp_dismiss");
                                            if (C1CL.A02(fbUserSession10).mIsPageContext && c62112rgA0A5.isSampled()) {
                                                C62112rg.A05(c62112rgA0A5, fbUserSession10);
                                                c62112rgA0A5.A6Z("extra_data", null);
                                                c62112rgA0A5.Beo();
                                            }
                                            MessagingAdsQuickPromotionBanner.A00(messagingAdsQuickPromotionBanner2);
                                            messagingAdsQuickPromotionBanner2.A06.Br8("messaging_ads_quick_promotion_banner");
                                        }

                                        @Override // p000X.EAL
                                        public void CML(View view2) {
                                            MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner2 = messagingAdsQuickPromotionBanner;
                                            boolean zA00 = ((C1tP) C273418w.A0D(messagingAdsQuickPromotionBanner2.A02)).A00(messagingAdsQuickPromotionBanner2.A01);
                                            C48707NLu c48707NLu = (C48707NLu) C273418w.A0D(messagingAdsQuickPromotionBanner2.A04);
                                            if (zA00) {
                                                c48707NLu.A03(messagingAdsQuickPromotionBanner2.A00, CLQ.A06);
                                            } else {
                                                C48707NLu.A02(messagingAdsQuickPromotionBanner2.A00, c48707NLu, CLQ.A06, EnumC25889CIj.A02, null, true);
                                            }
                                            MessagingAdsQuickPromotionBanner.A00(messagingAdsQuickPromotionBanner2);
                                            messagingAdsQuickPromotionBanner2.A06.Br8("messaging_ads_quick_promotion_banner");
                                        }

                                        @Override // p000X.EAL
                                        public void CSS(View view2) {
                                            MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner2 = messagingAdsQuickPromotionBanner;
                                            MessagingAdsQuickPromotionBanner.A00(messagingAdsQuickPromotionBanner2);
                                            messagingAdsQuickPromotionBanner2.A06.Br8("messaging_ads_quick_promotion_banner");
                                            C070909i c070909iA0M = C18O.A0M();
                                            Context context3 = messagingAdsQuickPromotionBanner2.A00;
                                            c070909iA0M.A0B(context3, C18N.A0E(context3, MessagingAdsInterstitialActivity.class));
                                        }
                                    };
                                    C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                                    c49312FhA052.A2R(C01892.messenger_qps_messenger_announcement_qp_alpha);
                                    C1GB c25134Br18 = new C25134Br1(fbUserSession9, c49312FhA052.A2N(), null, null, eal, migColorScheme, null, null, strA0P, strA0P2, strA0P3, c41681s6.A0P(2132031280), true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br18;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br18;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("tools_tab_quick_promotion_banner") && A0J()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.toolstab.quickpromotion.ToolsTabQuickPromotionBanner", "getBannerComponent");
                                    ToolsTabQuickPromotionBanner toolsTabQuickPromotionBanner = this.A09;
                                    C24750yX.A0G(migColorScheme, 1);
                                    C273418w.A0G(toolsTabQuickPromotionBanner.A03);
                                    FbUserSession fbUserSession10 = toolsTabQuickPromotionBanner.A01;
                                    C24750yX.A0G(fbUserSession10, 0);
                                    C62112rg c62112rgA0A5 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_tools_tab_qp_impression");
                                    if (c62112rgA0A5.isSampled()) {
                                        C62112rg.A06(c62112rgA0A5, "biim_tools_tab");
                                        C62112rg.A03(new C66592zn(), c62112rgA0A5, fbUserSession10);
                                    }
                                    C49312Fh c49312FhA053 = C49302Fg.A05(c41681s6, 0);
                                    c49312FhA053.A2R(C01892.whatsapp_page_linking_qp_tools);
                                    c49312FhA053.A2Q();
                                    c49312FhA053.A0t(EnumC45451zD.A05.A00());
                                    c49312FhA053.A0a(32.0f);
                                    c49312FhA053.A0p(32.0f);
                                    C1GB c25134Br19 = new C25134Br1(fbUserSession10, c49312FhA053.A2N(), null, null, (C3SL) toolsTabQuickPromotionBanner.A05.getValue(), migColorScheme, null, null, c41681s6.A0P(2132034641), c41681s6.A0P(2132034640), c41681s6.A0P(2132034642), null, true, true);
                                    j = c1ye.A00;
                                    c1gb = c25134Br19;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = c25134Br19;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else if (str2.equals("ENCRYPTED_BACKUPS_INBOX_RESTORING_BANNER") && A0B()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.encryptedbackups.inboxrestoringbanner.InboxRestoringBanner", "getBannerComponent");
                                    InboxRestoringBanner inboxRestoringBanner = this.A02;
                                    C24750yX.A0G(migColorScheme, 1);
                                    FbUserSession fbUserSession11 = inboxRestoringBanner.A02;
                                    C24750yX.A0G(fbUserSession11, 1);
                                    AnonymousClass336 anonymousClass336 = new AnonymousClass336();
                                    anonymousClass336.A00 = fbUserSession11;
                                    anonymousClass336.A01 = migColorScheme;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    j = c1ye.A00;
                                    c1gb = anonymousClass336;
                                    if (Systrace.A0F(j)) {
                                        c1gb2 = anonymousClass336;
                                        C0CT.A00(j, 820237276);
                                        c1gb = c1gb2;
                                    }
                                } else {
                                    if (str2.equals("ENCRYPTED_BACKUPS_NETWORK_VERIFICATION_INBOX_BANNER") && A0C()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.encryptedbackups.nvrestoreinboxbanner.EbNetworkVerificationRestoreInboxBanner", "getBannerComponent");
                                        C24750yX.A0G(migColorScheme, 1);
                                        throw AnonymousClass001.A0R("fbUserSession");
                                    }
                                    if (str2.equals("STORAGE_MANAGEMENT_UPSELL_BANNER") && A0M()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.storagemanagement.upsells.upsellbanner.impl.StorageManagementUpsellBanner", "getBannerComponent");
                                        StorageManagementUpsellBanner storageManagementUpsellBanner = this.A0C;
                                        C24750yX.A0G(migColorScheme, 1);
                                        FbUserSession fbUserSession12 = storageManagementUpsellBanner.A02;
                                        C3Go c3Go = (C3Go) storageManagementUpsellBanner.A07.getValue();
                                        C0K4 c0k4 = storageManagementUpsellBanner.A08;
                                        String str5 = ((C23I) c0k4.getValue()).A04;
                                        String str6 = ((C23I) c0k4.getValue()).A03;
                                        String str7 = ((C23I) c0k4.getValue()).A01;
                                        String str8 = ((C23I) c0k4.getValue()).A02;
                                        C24750yX.A0G(c3Go, 3);
                                        C18P.A1K(str5, str6);
                                        C18O.A1P(str7, 6, str8);
                                        C33K c33k = new C33K();
                                        c33k.A00 = fbUserSession12;
                                        c33k.A02 = migColorScheme;
                                        c33k.A01 = c3Go;
                                        c33k.A06 = str5;
                                        c33k.A05 = str6;
                                        c33k.A03 = str7;
                                        c33k.A04 = str8;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        j = c1ye.A00;
                                        c1gb = c33k;
                                        if (Systrace.A0F(j)) {
                                            c1gb2 = c33k;
                                            C0CT.A00(j, 820237276);
                                            c1gb = c1gb2;
                                        }
                                    } else {
                                        if (!str2.equals("ENCRYPTED_BACKUPS_PIN_REMINDER_INBOX_BANNER") || !A0D()) {
                                            return null;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.encryptedbackups.pinremindersinboxbanner.EbPinReminderInboxBanner", "getBannerComponent");
                                        EbPinReminderInboxBanner ebPinReminderInboxBanner = this.A03;
                                        C24750yX.A0G(migColorScheme, 1);
                                        if (!ebPinReminderInboxBanner.A09) {
                                            C462021k c462021k = ebPinReminderInboxBanner.A04;
                                            C462021k.A01(c462021k).A0C();
                                            int iA00 = C462021k.A00(c462021k);
                                            NP1 np1A01 = C462021k.A01(c462021k);
                                            if (iA00 == 2) {
                                                np1A01.A0A();
                                            } else {
                                                np1A01.A09();
                                            }
                                            ebPinReminderInboxBanner.A09 = true;
                                            C27645CzG c27645CzG = (C27645CzG) AbstractC29061Hl.A06(ebPinReminderInboxBanner.A02, 82203);
                                            ebPinReminderInboxBanner.A05 = c27645CzG;
                                            if (c27645CzG != null) {
                                                c27645CzG.A02("HIGH");
                                                C27645CzG c27645CzG2 = ebPinReminderInboxBanner.A05;
                                                if (c27645CzG2 != null) {
                                                    c27645CzG2.A01("HIGH_FRICTION_QP_IMPRESSION");
                                                }
                                            }
                                            C24750yX.A0O("logger");
                                            throw C0RU.createAndThrow();
                                        }
                                        FbUserSession fbUserSession13 = ebPinReminderInboxBanner.A02;
                                        C26862Ckm c26862Ckm = (C26862Ckm) ebPinReminderInboxBanner.A08.getValue();
                                        C18O.A1L(fbUserSession13, 1, c26862Ckm);
                                        C33C c33c = new C33C();
                                        c33c.A00 = fbUserSession13;
                                        c33c.A02 = migColorScheme;
                                        c33c.A01 = c26862Ckm;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        j = c1ye.A00;
                                        c1gb = c33c;
                                        if (Systrace.A0F(j)) {
                                            c1gb2 = c33c;
                                            C0CT.A00(j, 820237276);
                                            c1gb = c1gb2;
                                        }
                                    }
                                }
                                return c1gb;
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

                /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
                
                    if (com.facebook.systrace.Systrace.A0F(r2) != false) goto L9;
                 */
                @Override // p000X.InterfaceC89864Ha
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean BVa(String str2) {
                    boolean z;
                    long j;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A0Z;
                    c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "isBannerSticky");
                    try {
                        if (!str2.equals("msys_quick_promotion") || !A0L()) {
                            if (str2.equals("ENCRYPTED_BACKUPS_INBOX_RESTORE_BANNER") && A0A()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.inboxrestorebanner.InboxRestoreBanner", "isBannerSticky");
                                z = true;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                return z;
                            }
                            try {
                                try {
                                    if (str2.equals("quick_promotion") && A0K()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.quickpromotion.threadlist.threadlistbanner.ThreadListBannerImplementation", "isBannerSticky");
                                        z = !C18N.A1X(C1CO.A08(), 2342153530318061998L);
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else if (str2.equals("aggregated_reminder_notification_quick_promotion_banner") && A0E()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner", "isBannerSticky");
                                        C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                                        z = true;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else if (str2.equals("high_messages_per_second_quick_promotion_banner") && A0H()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner", "isBannerSticky");
                                        z = true;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else if (str2.equals("biim_faq_quick_promotion_banner") && A0G()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.faq.disclosure.BusinessInboxFAQQuickPromotionBanner", "isBannerSticky");
                                        z = true;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else {
                                        if (str2.equals("biim_chat_heads_promotion_banner") && A0F()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.chatheads.disclosure.BusinessInboxChatHeadsPromotionBanner", "isBannerSticky");
                                            C28051Cd c28051Cd2 = BusinessInboxChatHeadsPromotionBanner.A08;
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str2.equals("biim_private_replies_promotion_banner") && A0I()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.privatereplytab.upsell.PrivateReplyCommentTabQuickPromotion", "isBannerSticky");
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str2.equals("messaging_ads_quick_promotion_banner") && A09()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.business.adcreation.quickpromotion.MessagingAdsQuickPromotionBanner", "isBannerSticky");
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str2.equals("tools_tab_quick_promotion_banner") && A0J()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.toolstab.quickpromotion.ToolsTabQuickPromotionBanner", "isBannerSticky");
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str2.equals("ENCRYPTED_BACKUPS_INBOX_RESTORING_BANNER") && A0B()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.encryptedbackups.inboxrestoringbanner.InboxRestoringBanner", "isBannerSticky");
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str2.equals("ENCRYPTED_BACKUPS_NETWORK_VERIFICATION_INBOX_BANNER") && A0C()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.encryptedbackups.nvrestoreinboxbanner.EbNetworkVerificationRestoreInboxBanner", "isBannerSticky");
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str2.equals("STORAGE_MANAGEMENT_UPSELL_BANNER") && A0M()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.storagemanagement.upsells.upsellbanner.impl.StorageManagementUpsellBanner", "isBannerSticky");
                                            z = false;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else {
                                            if (!str2.equals("ENCRYPTED_BACKUPS_PIN_REMINDER_INBOX_BANNER") || !A0D()) {
                                                c1ye.A00();
                                                return false;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.encryptedbackups.pinremindersinboxbanner.EbPinReminderInboxBanner", "isBannerSticky");
                                            z = true;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                        C0CT.A00(j, 820237276);
                                    }
                                    return z;
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.quickpromotion.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation", "isBannerSticky");
                        z = false;
                        j = c1ye.A00;
                        return z;
                    } finally {
                        c1ye.A00();
                    }
                }

                @Override // p000X.InterfaceC89864Ha
                public void BzF(C35581gE c35581gE) {
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A0Z;
                    c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "onDataChanged");
                    try {
                        if (A0K()) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.quickpromotion.threadlist.threadlistbanner.ThreadListBannerImplementation", "onDataChanged");
                            try {
                                try {
                                    Iterator<E> it = c35581gE.A00().iterator();
                                    int i = 0;
                                    while (it.hasNext()) {
                                        int i2 = i + 1;
                                        C24750yX.A0C(it.next());
                                        if (i == 19) {
                                            break;
                                        } else {
                                            i = i2;
                                        }
                                    }
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:80:0x0312 A[Catch: Exception -> 0x0475, all -> 0x0477, TRY_LEAVE, TryCatch #2 {Exception -> 0x0475, blocks: (B:6:0x001f, B:8:0x0041, B:9:0x0098, B:10:0x00ad, B:17:0x00e0, B:22:0x010d, B:25:0x012f, B:32:0x0163, B:34:0x0174, B:36:0x0182, B:41:0x01a4, B:46:0x01cd, B:51:0x01f3, B:53:0x0207, B:55:0x0216, B:60:0x022e, B:62:0x0242, B:67:0x025b, B:69:0x0271, B:71:0x027d, B:73:0x0299, B:74:0x02d1, B:77:0x02fc, B:80:0x0312, B:78:0x0300, B:85:0x032a, B:87:0x033e, B:92:0x0357, B:94:0x0371, B:95:0x0390, B:100:0x03b0, B:101:0x03b6, B:105:0x03c5, B:107:0x03e9, B:108:0x041f, B:115:0x0448), top: B:129:0x001f, outer: #1 }] */
                @Override // p000X.InterfaceC89864Ha
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void DDt() {
                    Long l;
                    ListenableFuture listenableFutureSubmit;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A0Z;
                    c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "subscribe");
                    try {
                        try {
                            if (A0L()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.quickpromotion.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation", "subscribe");
                                try {
                                    final ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation = this.A0B;
                                    final FbUserSession fbUserSession2 = threadListQPMsysBannerImplementation.A03;
                                    Context context2 = threadListQPMsysBannerImplementation.A02;
                                    final InterstitialTrigger interstitialTrigger = AbstractC464322m.A0B;
                                    final InterfaceC88964Cw interfaceC88964Cw2 = threadListQPMsysBannerImplementation.A09;
                                    C0M4 c0m4 = threadListQPMsysBannerImplementation.A06.A00;
                                    c0m4.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115809772L)) {
                                        C1I7 c1i7 = (C1I7) C273318u.A05(context2, 67032);
                                        C1IT c1it = (C1IT) C272118f.A01(67028);
                                        c0m4.get();
                                        c0m4.get();
                                        String strA00 = C464522p.A00(AbstractC55512dx.A00((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36606921092309001L)));
                                        c1i7.A05 = new CallableC62262rw(interstitialTrigger, threadListQPMsysBannerImplementation, 3);
                                        c1i7.A03("InboxBannerQPSelect");
                                        c1i7.A02(strA00);
                                        listenableFutureSubmit = C2AA.A00(new C63752ui(C55522dy.A00, 3), c1it.A03(c1i7.A01(), "ReplaceExisting"), C1E5.A01);
                                    } else {
                                        listenableFutureSubmit = ((AnonymousClass469) threadListQPMsysBannerImplementation.A07.A00.get()).submit(new Callable() { // from class: X.22q
                                            @Override // java.util.concurrent.Callable
                                            public /* bridge */ /* synthetic */ Object call() {
                                                return ((C23Q) threadListQPMsysBannerImplementation.A05.A00.get()).A02(interstitialTrigger, 11155).get();
                                            }
                                        });
                                        C24750yX.A0F(listenableFutureSubmit);
                                    }
                                    C1E6.A0E(new C4LW() { // from class: X.22r
                                        @Override // p000X.C4LW
                                        public void onFailure(Throwable th) {
                                            threadListQPMsysBannerImplementation.A00 = null;
                                            interfaceC88964Cw2.Br8("msys_quick_promotion");
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r2v3, types: [X.0kr] */
                                        /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Iterable] */
                                        /* JADX WARN: Type inference failed for: r2v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
                                        @Override // p000X.C4LW
                                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                            boolean zA15;
                                            ?? A1R;
                                            C86253zw c86253zw = (C86253zw) obj;
                                            ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation2 = threadListQPMsysBannerImplementation;
                                            threadListQPMsysBannerImplementation2.A00 = c86253zw;
                                            InterfaceC88964Cw interfaceC88964Cw3 = interfaceC88964Cw2;
                                            if (c86253zw == null) {
                                                interfaceC88964Cw3.Br8("msys_quick_promotion");
                                                return;
                                            }
                                            String string = Long.valueOf(c86253zw.mResultSet.getLong(0, 0)).toString();
                                            C0M4 c0m42 = threadListQPMsysBannerImplementation2.A04.A00;
                                            c0m42.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324956488882206L)) {
                                                try {
                                                    List listA0N = AbstractC18130li.A0N(C18O.A0k(C1CO.A09(c0m42), 36887906442348302L), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                                    A1R = AnonymousClass177.A1R(listA0N);
                                                    Iterator it = listA0N.iterator();
                                                    while (it.hasNext()) {
                                                        A1R.add(C18O.A0c(AnonymousClass001.A0h(it)));
                                                    }
                                                } catch (NumberFormatException unused) {
                                                    A1R = C17700kr.A00;
                                                }
                                                C86253zw c86253zw2 = threadListQPMsysBannerImplementation2.A00;
                                                zA15 = AbstractC12100Xa.A15(A1R, c86253zw2 != null ? Long.valueOf(c86253zw2.mResultSet.getLong(0, 0)) : null);
                                            } else {
                                                zA15 = false;
                                            }
                                            interfaceC88964Cw3.CrY("msys_quick_promotion", string, zA15);
                                        }
                                    }, listenableFutureSubmit, (Executor) threadListQPMsysBannerImplementation.A08.A00.get());
                                    threadListQPMsysBannerImplementation.A01 = listenableFutureSubmit;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (A0A()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.inboxrestorebanner.InboxRestoreBanner", "subscribe");
                                InboxRestoreBanner inboxRestoreBanner = this.A01;
                                ((C471925q) inboxRestoreBanner.A08.getValue()).A02();
                                ((C471925q) inboxRestoreBanner.A08.getValue()).A02.observeForever(inboxRestoreBanner.A01);
                                C18P.A18(c1ye);
                            }
                            if (A0K()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.quickpromotion.threadlist.threadlistbanner.ThreadListBannerImplementation", "subscribe");
                                final ThreadListBannerImplementation threadListBannerImplementation = this.A0A;
                                Context context3 = threadListBannerImplementation.A02;
                                boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(66281)).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
                                if (!zBooleanValue || zBooleanValue2) {
                                    threadListBannerImplementation.A01 = ThreadListBannerImplementation.A00(context3, threadListBannerImplementation);
                                    ((AnonymousClass230) threadListBannerImplementation.A04.A00(68138)).A00 = new C4CH() { // from class: X.231
                                        @Override // p000X.C4CH
                                        public void CNM() {
                                            String str2;
                                            ThreadListBannerImplementation threadListBannerImplementation2 = threadListBannerImplementation;
                                            C41M c41m = threadListBannerImplementation2.A00;
                                            if (c41m != null && (str2 = c41m.A02._promotionId) != null) {
                                                C3MM c3mm = (C3MM) C273418w.A0D(threadListBannerImplementation2.A08);
                                                long jA00 = C3MM.A00(c3mm, str2);
                                                if (((UserFlowLogger) C273418w.A0D(c3mm.A00)).isOngoingFlow(jA00)) {
                                                    ((UserFlowLogger) C273418w.A0D(c3mm.A00)).flowMarkPoint(jA00, "pull_to_refresh");
                                                }
                                            }
                                            threadListBannerImplementation2.A0E = ThreadListBannerImplementation.A00(threadListBannerImplementation2.A02, threadListBannerImplementation2);
                                        }
                                    };
                                }
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                            if (A0E()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner", "subscribe");
                                AggregatedReminderNotifQuickPromotionBanner aggregatedReminderNotifQuickPromotionBanner = this.A04;
                                if (C273418w.A0B(aggregatedReminderNotifQuickPromotionBanner.A02).Ac7(AggregatedReminderNotifQuickPromotionBanner.A05, false)) {
                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(aggregatedReminderNotifQuickPromotionBanner.A02);
                                    C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A04;
                                    if (!fbSharedPreferencesA0B.Ac7(c28051Cd, false)) {
                                        aggregatedReminderNotifQuickPromotionBanner.A03.CrY("aggregated_reminder_notification_quick_promotion_banner", null, false);
                                        C18N.A1I(C273418w.A0A(aggregatedReminderNotifQuickPromotionBanner.A02), c28051Cd, true);
                                    }
                                }
                                C18P.A18(c1ye);
                            }
                            if (A0H()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner", "subscribe");
                                HMPSQuickPromotionBanner hMPSQuickPromotionBanner = this.A07;
                                HMPSQuickPromotionBanner.A00(hMPSQuickPromotionBanner);
                                C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02);
                                C69523Gd c69523Gd = hMPSQuickPromotionBanner.A05;
                                C24750yX.A0G(c69523Gd, 0);
                                c58453TGs.A0K.add(c69523Gd);
                                C18P.A18(c1ye);
                            }
                            if (A0G()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.faq.disclosure.BusinessInboxFAQQuickPromotionBanner", "subscribe");
                                BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = this.A06;
                                C63152tP c63152tP = new C63152tP(businessInboxFAQQuickPromotionBanner, 1);
                                businessInboxFAQQuickPromotionBanner.A05 = c63152tP;
                                C273418w.A0B(businessInboxFAQQuickPromotionBanner.A03).CmX(c63152tP, businessInboxFAQQuickPromotionBanner.A06);
                                C18P.A18(c1ye);
                            }
                            if (A0F()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.chatheads.disclosure.BusinessInboxChatHeadsPromotionBanner", "subscribe");
                                BusinessInboxChatHeadsPromotionBanner businessInboxChatHeadsPromotionBanner = this.A05;
                                AbstractC272018e.A05(68086);
                                if (!C18N.A1W(C18P.A0W(), C24N.A09) && !C273418w.A0B(businessInboxChatHeadsPromotionBanner.A04).Ac7(BusinessInboxChatHeadsPromotionBanner.A08, false)) {
                                    businessInboxChatHeadsPromotionBanner.A07.CrY("biim_chat_heads_promotion_banner", null, false);
                                }
                                C18P.A18(c1ye);
                            }
                            if (A0I()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.privatereplytab.upsell.PrivateReplyCommentTabQuickPromotion", "subscribe");
                                PrivateReplyCommentTabQuickPromotion privateReplyCommentTabQuickPromotion = this.A08;
                                if (((C3LW) C273418w.A0D(privateReplyCommentTabQuickPromotion.A02)).A03(privateReplyCommentTabQuickPromotion.A01, EnumC25969CLp.A04)) {
                                    privateReplyCommentTabQuickPromotion.A03.CrY("biim_private_replies_promotion_banner", null, false);
                                }
                                C18P.A18(c1ye);
                            }
                            if (A09()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.business.adcreation.quickpromotion.MessagingAdsQuickPromotionBanner", "subscribe");
                                MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner = this.A00;
                                C3LW c3lw = (C3LW) C273418w.A0D(messagingAdsQuickPromotionBanner.A05);
                                FbUserSession fbUserSession3 = messagingAdsQuickPromotionBanner.A01;
                                EnumC25969CLp enumC25969CLp = EnumC25969CLp.A02;
                                C24750yX.A0G(fbUserSession3, 0);
                                Function1 function1 = enumC25969CLp.resetKeyQuery;
                                if (function1 != null && (l = (Long) function1.invoke(C1CO.A08())) != null) {
                                    long jLongValue = l.longValue();
                                    FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c3lw.A01);
                                    C28061Ce c28061Ce = C23A.A0j;
                                    if (fbSharedPreferencesA0B2.AxM(c28061Ce.A06(enumC25969CLp.storageKey), 0L) < jLongValue) {
                                        C48c c48cEdit = C273418w.A0B(c3lw.A01).edit();
                                        c48cEdit.CkB(c28061Ce.A06(enumC25969CLp.storageKey), jLongValue);
                                        c48cEdit.Ck8(C23A.A0h.A06(enumC25969CLp.storageKey), 0);
                                        c48cEdit.CkB(C23A.A0i.A06(enumC25969CLp.storageKey), 0L);
                                        c48cEdit.putBoolean(C23A.A0g.A06(enumC25969CLp.storageKey), false).commit();
                                    }
                                }
                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) messagingAdsQuickPromotionBanner.A03.A00.get();
                                C28051Cd c28051Cd2 = C23A.A0Z;
                                C24750yX.A0D(c28051Cd2);
                                boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd2, true);
                                FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) messagingAdsQuickPromotionBanner.A03.A00.get();
                                C28051Cd c28051Cd3 = C23A.A0H;
                                C24750yX.A0D(c28051Cd3);
                                if (fbSharedPreferences2.Ac7(c28051Cd3, false)) {
                                    if (((C3LW) messagingAdsQuickPromotionBanner.A05.A00.get()).A03(messagingAdsQuickPromotionBanner.A01, enumC25969CLp)) {
                                    }
                                    C18P.A18(c1ye);
                                } else {
                                    if (zAc7) {
                                        messagingAdsQuickPromotionBanner.A06.CrY("messaging_ads_quick_promotion_banner", null, false);
                                    } else {
                                        MessagingAdsQuickPromotionBanner.A00(messagingAdsQuickPromotionBanner);
                                    }
                                    C18P.A18(c1ye);
                                }
                            }
                            if (A0J()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.toolstab.quickpromotion.ToolsTabQuickPromotionBanner", "subscribe");
                                ToolsTabQuickPromotionBanner toolsTabQuickPromotionBanner = this.A09;
                                FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(toolsTabQuickPromotionBanner.A02);
                                C28051Cd c28051Cd4 = C23A.A0b;
                                C24750yX.A0D(c28051Cd4);
                                if (fbSharedPreferencesA0B3.Ac7(c28051Cd4, true)) {
                                    toolsTabQuickPromotionBanner.A04.CrY("tools_tab_quick_promotion_banner", null, false);
                                }
                            }
                            if (A0B()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.inboxrestoringbanner.InboxRestoringBanner", "subscribe");
                                InboxRestoringBanner inboxRestoringBanner = this.A02;
                                CVN cvn = (CVN) inboxRestoringBanner.A04.getValue();
                                if (((AnonymousClass223) C273418w.A0D(cvn.A02)).A0M(cvn.A00)) {
                                    ((C23K) C273418w.A0D(cvn.A04)).A00(cvn.A06);
                                    ((C23O) C273418w.A0D(cvn.A05)).A00(new C22366AkS(cvn, 15));
                                }
                                ((CVN) inboxRestoringBanner.A04.getValue()).A01.observeForever(inboxRestoringBanner.A01);
                            }
                            if (A0C()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.nvrestoreinboxbanner.EbNetworkVerificationRestoreInboxBanner", "subscribe");
                                throw AnonymousClass001.A0R("dataSource$delegate");
                            }
                            if (A0M()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.storagemanagement.upsells.upsellbanner.impl.StorageManagementUpsellBanner", "subscribe");
                                StorageManagementUpsellBanner storageManagementUpsellBanner = this.A0C;
                                C0K4 c0k4 = storageManagementUpsellBanner.A08;
                                C23I c23i = (C23I) c0k4.getValue();
                                c23i.A0A.A00.get();
                                if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323852682941191L)) {
                                    ((C23K) c23i.A0B.A00.get()).A00(c23i.A0D);
                                    C23I.A00(c23i);
                                    C1Dq c1Dq = new C1Dq((C28251Dj) c23i.A09.A00.get());
                                    c1Dq.A05(new C62222rs(c23i, 8), "com.facebook.orca.CONNECTIVITY_CHANGED");
                                    C28301Dr c28301DrA02 = c1Dq.A02();
                                    c23i.A00 = c28301DrA02;
                                    c28301DrA02.Cm1();
                                }
                                ((C23I) c0k4.getValue()).A06.observeForever(storageManagementUpsellBanner.A01);
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            }
                            if (A0D()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.pinremindersinboxbanner.EbPinReminderInboxBanner", "subscribe");
                                EbPinReminderInboxBanner ebPinReminderInboxBanner = this.A03;
                                C27324Csg c27324Csg = (C27324Csg) ebPinReminderInboxBanner.A07.getValue();
                                ((C23K) C273418w.A0D(c27324Csg.A03)).A00(c27324Csg.A05);
                                C27324Csg.A00(c27324Csg);
                                ((C27324Csg) ebPinReminderInboxBanner.A07.getValue()).A01.observeForever(ebPinReminderInboxBanner.A01);
                                C18P.A18(c1ye);
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    } finally {
                        c1ye.A00();
                    }
                }

                @Override // p000X.InterfaceC89864Ha
                public void DHE() {
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A0Z;
                    c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "unsubscribe");
                    try {
                        try {
                            if (A0L()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.quickpromotion.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation", "unsubscribe");
                                try {
                                    ThreadListQPMsysBannerImplementation threadListQPMsysBannerImplementation = this.A0B;
                                    threadListQPMsysBannerImplementation.A06.A00.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115678699L)) {
                                        ListenableFuture listenableFuture = threadListQPMsysBannerImplementation.A01;
                                        if (listenableFuture != null) {
                                            listenableFuture.cancel(false);
                                        }
                                        threadListQPMsysBannerImplementation.A01 = null;
                                    }
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (A0A()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.inboxrestorebanner.InboxRestoreBanner", "unsubscribe");
                                InboxRestoreBanner inboxRestoreBanner = this.A01;
                                C471925q c471925q = (C471925q) inboxRestoreBanner.A08.getValue();
                                ((C23K) C273418w.A0D(c471925q.A08)).A01(c471925q.A0A);
                                C4EB c4eb = c471925q.A00;
                                if (c4eb != null) {
                                    c4eb.DGl();
                                }
                                ((C471925q) inboxRestoreBanner.A08.getValue()).A02.removeObserver(inboxRestoreBanner.A01);
                                C18P.A18(c1ye);
                            }
                            if (A0K()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.quickpromotion.threadlist.threadlistbanner.ThreadListBannerImplementation", "unsubscribe");
                                ThreadListBannerImplementation threadListBannerImplementation = this.A0A;
                                ((AnonymousClass230) threadListBannerImplementation.A04.A00(68138)).A00 = null;
                                threadListBannerImplementation.A05.A00.get();
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115875309L)) {
                                    ListenableFuture listenableFuture2 = threadListBannerImplementation.A01;
                                    if (listenableFuture2 != null) {
                                        listenableFuture2.cancel(true);
                                    }
                                    threadListBannerImplementation.A01 = null;
                                    ListenableFuture listenableFuture3 = threadListBannerImplementation.A0E;
                                    if (listenableFuture3 != null) {
                                        listenableFuture3.cancel(false);
                                    }
                                    threadListBannerImplementation.A0E = null;
                                }
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                            if (A0H()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.highmessagespersecond.quickpromotion.HMPSQuickPromotionBanner", "unsubscribe");
                                HMPSQuickPromotionBanner hMPSQuickPromotionBanner = this.A07;
                                C58453TGs c58453TGs = (C58453TGs) C273418w.A0D(hMPSQuickPromotionBanner.A02);
                                C69523Gd c69523Gd = hMPSQuickPromotionBanner.A05;
                                C24750yX.A0G(c69523Gd, 0);
                                c58453TGs.A0K.remove(c69523Gd);
                                C18P.A18(c1ye);
                            }
                            if (A0G()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.faq.disclosure.BusinessInboxFAQQuickPromotionBanner", "unsubscribe");
                                BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = this.A06;
                                C4GU c4gu = businessInboxFAQQuickPromotionBanner.A05;
                                if (c4gu != null) {
                                    C273418w.A0B(businessInboxFAQQuickPromotionBanner.A03).DH1(c4gu, businessInboxFAQQuickPromotionBanner.A06);
                                }
                            }
                            if (A0B()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.inboxrestoringbanner.InboxRestoringBanner", "unsubscribe");
                                InboxRestoringBanner inboxRestoringBanner = this.A02;
                                CVN cvn = (CVN) inboxRestoringBanner.A04.getValue();
                                if (((AnonymousClass223) C273418w.A0D(cvn.A02)).A0M(cvn.A00)) {
                                    ((C23K) C273418w.A0D(cvn.A04)).A01(cvn.A06);
                                }
                                ((CVN) inboxRestoringBanner.A04.getValue()).A01.removeObserver(inboxRestoringBanner.A01);
                            }
                            if (A0C()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.nvrestoreinboxbanner.EbNetworkVerificationRestoreInboxBanner", "unsubscribe");
                                throw AnonymousClass001.A0R("dataSource$delegate");
                            }
                            if (A0M()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.storagemanagement.upsells.upsellbanner.impl.StorageManagementUpsellBanner", "unsubscribe");
                                StorageManagementUpsellBanner storageManagementUpsellBanner = this.A0C;
                                C0K4 c0k4 = storageManagementUpsellBanner.A08;
                                C23I c23i = (C23I) c0k4.getValue();
                                ((C23K) c23i.A0B.A00.get()).A01(c23i.A0D);
                                C4EB c4eb2 = c23i.A00;
                                if (c4eb2 != null) {
                                    c4eb2.DGl();
                                }
                                ((C23I) c0k4.getValue()).A06.removeObserver(storageManagementUpsellBanner.A01);
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            }
                            if (A0D()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.encryptedbackups.pinremindersinboxbanner.EbPinReminderInboxBanner", "unsubscribe");
                                EbPinReminderInboxBanner ebPinReminderInboxBanner = this.A03;
                                C27324Csg c27324Csg = (C27324Csg) ebPinReminderInboxBanner.A07.getValue();
                                ((C23K) C273418w.A0D(c27324Csg.A03)).A01(c27324Csg.A05);
                                ((C27324Csg) ebPinReminderInboxBanner.A07.getValue()).A01.removeObserver(ebPinReminderInboxBanner.A01);
                                C18P.A18(c1ye);
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        } else {
            if (!str.equals("FoldersPromotionBanner")) {
                throw C18P.A0h(str);
            }
            lbp = new LBP(context, c0x0, lifecycleOwner, fbUserSession, abstractC90674Kz, interfaceC88964Cw, c44031wc, parcelableSecondaryData);
        }
        this.A00 = lbp;
    }
}
