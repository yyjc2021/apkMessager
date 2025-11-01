package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.graph.threadheader.plugins.core.threadview.ThreadHeaderViewLoggingImplementation;
import com.facebook.messaging.avatar.mimicry.plugins.exitnux.AvatarEditorExitNux;
import com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.threadview.BusinessMessagingThreadViewLogger;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.experimentsettingsloader.ThreadSettingsExperimentSettingsLoader;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.threadviewdeeplink.ThreadViewInitPDPOpener;
import com.facebook.messaging.business.customerfeedback.plugins.autotrigger.threadviewlifecycle.CustomerFeedbackThreadViewLifecycle;
import com.facebook.messaging.business.plugins.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController;
import com.facebook.messaging.business.plugins.igctm.threadviewlifecycle.CtmOnIgThreadViewLifecycleImpl;
import com.facebook.messaging.business.plugins.messengercontextualsuggestion.threadviewlifecycle.MessengerInThreadContextualSuggestionsLifeCycleController;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptainopenthreadviewlifecycle.ChatCaptainOpenThreadViewLifecycleImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadleavesurvey.implementation.CommunityChannelLeaveSurveyImplementation;
import com.facebook.messaging.cutover.analytics.plugins.logging.OpenThreadImpressionLogger;
import com.facebook.messaging.draganddrop.plugins.draganddrop.threadviewlifecycle.DragAndDropThreadViewLifecycleImplementation;
import com.facebook.messaging.emoji.plugins.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle;
import com.facebook.messaging.graph.plugins.contextlines.qpl.ThreadContextLinesLoggingImplementation;
import com.facebook.messaging.graph.plugins.lifecycle.threadview.ThreadViewLifecycleObserverImplementation;
import com.facebook.messaging.mdotme.plugins.analytics.threadviewlifecycle.MDotMePrefillTextThreadViewLifecycleImplementation;
import com.facebook.messaging.media.plugins.resharehub.lifecycle.threadview.ReshareHubThreadViewLifecycleImplementation;
import com.facebook.messaging.montage.plugins.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation;
import com.facebook.messaging.msys.errorhandler.plugins.errorhandler.threadviewerrorhandler.ThreadViewErrorHandlerImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.logging.threadview.BusinessInboxThreadViewLoggingImplementation;
import com.facebook.messaging.newfriendbump.plugins.logging.onsendmessage.NewFriendBumpOnSendMessageImplementation;
import com.facebook.messaging.notify.plugins.mute.autounmute.AutoUnmute;
import com.facebook.messaging.notify.plugins.threadviewlifecycle.messengeropenedthreadfromnotificationthreadviewlifecycle.MessengerOpenedThreadFromNotificationThreadViewLifecycle;
import com.facebook.messaging.polling.plugins.core.threadviewquickpromotion.PollCreationThreadViewQuickPromotionImplementation;
import com.facebook.messaging.presence.plugins.core.threadpresence.trigger.ThreadPresenceTrigger;
import com.facebook.messaging.publicchats.plugins.polls.pollsdiscoverabilitynuxlauncher.PollDiscoverabilityNuxLauncherImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.messageaspagevoiceswitchtoast.MessageAsPageVoiceSwitchToastImplementation;
import com.facebook.messaging.quickpromotion.plugins.quickpromotionbottomsheet.threadviewbottomsheet.ThreadviewBottomSheetImplementation;
import com.facebook.messaging.threadview.plugins.banner.lifecycle.ThreadViewBannerViewController;
import com.facebook.messaging.threadview.plugins.community.joinchannel.CommunityChannelJoinNavigationThreadViewLifecycle;
import com.facebook.messaging.threadview.plugins.debugtools.lifecyclereporter.LifecycleBugReporterImplementation;
import com.facebook.messaging.threadview.plugins.gesturedetector.SystemGestureDetectorKillSwitch;
import com.facebook.messaging.threadview.plugins.gesturedetector.lifecycle.SystemGestureDetectorLifecycle;
import com.facebook.messaging.threadview.plugins.interfaceextensions.conversionthreadviewlifecycle.ConversionThreadViewLifecycleImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.threadviewgroupblock.BlockGroupWarningThreadViewOpenHandler;
import com.facebook.messaging.wellbeing.selfremediation.groupsremediation.plugins.groupblockeemessagesread.GroupBlockeeMessagesReadLogging;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.threadviewlifecycle.UnhiddenMessagesDataThreadViewLifecycleManager;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.lifecycle.MessageRequestThreadViewLifecycleImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6VQ */
/* loaded from: classes4.dex */
public final class C6VQ {
    public ThreadHeaderViewLoggingImplementation A00;
    public AvatarEditorExitNux A01;
    public BusinessMessagingThreadViewLogger A02;
    public ThreadSettingsExperimentSettingsLoader A03;
    public ThreadViewInitPDPOpener A04;
    public CustomerFeedbackThreadViewLifecycle A05;
    public InThreadContextualSuggestionsLifeCycleController A06;
    public CtmOnIgThreadViewLifecycleImpl A07;
    public MessengerInThreadContextualSuggestionsLifeCycleController A08;
    public ChatCaptainOpenThreadViewLifecycleImplementation A09;
    public CommunityChannelLeaveSurveyImplementation A0A;
    public OpenThreadImpressionLogger A0B;
    public DragAndDropThreadViewLifecycleImplementation A0C;
    public EmojiChainingThreadViewLifecycle A0D;
    public ThreadContextLinesLoggingImplementation A0E;
    public ThreadViewLifecycleObserverImplementation A0F;
    public MDotMePrefillTextThreadViewLifecycleImplementation A0G;
    public ReshareHubThreadViewLifecycleImplementation A0H;
    public CameraThreadViewLifecycleImplementation A0I;
    public ThreadViewErrorHandlerImplementation A0J;
    public BusinessInboxThreadViewLoggingImplementation A0K;
    public NewFriendBumpOnSendMessageImplementation A0L;
    public AutoUnmute A0M;
    public MessengerOpenedThreadFromNotificationThreadViewLifecycle A0N;
    public PollCreationThreadViewQuickPromotionImplementation A0O;
    public ThreadPresenceTrigger A0P;
    public PollDiscoverabilityNuxLauncherImplementation A0Q;
    public MessageAsPageVoiceSwitchToastImplementation A0R;
    public ThreadviewBottomSheetImplementation A0S;
    public ThreadViewBannerViewController A0T;
    public CommunityChannelJoinNavigationThreadViewLifecycle A0U;
    public LifecycleBugReporterImplementation A0V;
    public SystemGestureDetectorLifecycle A0W;
    public ConversionThreadViewLifecycleImplementation A0X;
    public BlockGroupWarningThreadViewOpenHandler A0Y;
    public GroupBlockeeMessagesReadLogging A0Z;
    public UnhiddenMessagesDataThreadViewLifecycleManager A0a;
    public MessageRequestThreadViewLifecycleImplementation A0b;
    public ThreadViewPaymentNotificationBottomSheet A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;
    public Object A11;
    public Object A12;
    public Object A13;
    public Object A14;
    public Object A15;
    public Object A16;
    public Object A17;
    public Object A18;
    public Object A19;
    public Object A1A;
    public Object A1B;
    public Object A1C;
    public Object A1D;
    public Object A1E;
    public Object A1F;
    public Object A1G;
    public Object A1H;
    public Object A1I;
    public Object A1J;
    public Object A1K;
    public Object A1L;
    public Object A1M;
    public Object A1N;
    public Object A1O;
    public Object A1P;
    public Object A1Q;
    public Object A1R;
    public final Context A1S;
    public final LifecycleOwner A1T;
    public final FbUserSession A1U;
    public final AbstractC90674Kz A1W;
    public final InterfaceC162517ir A1Y;
    public final InterfaceC141096ir A1Z;
    public final InterfaceC164467mE A1a;
    public final InterfaceC165037nE A1b;
    public final EAJ A1c;
    public final InterfaceC163717ku A1d;
    public final InterfaceC164967n3 A1e;
    public final InterfaceC1519378y A1f;
    public final U89 A1g;
    public final InterfaceC161497hD A1h;
    public final InterfaceC50464OTy A1i;
    public final C4H2 A1V = C1Y9.A02;
    public final C1YE A1X = C1YE.A01;

    public C6VQ(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, U89 u89, InterfaceC162517ir interfaceC162517ir, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC164967n3 interfaceC164967n3, InterfaceC1519378y interfaceC1519378y, InterfaceC161497hD interfaceC161497hD, InterfaceC50464OTy interfaceC50464OTy) {
        this.A1S = context;
        this.A1a = interfaceC164467mE;
        this.A1d = interfaceC163717ku;
        this.A1f = interfaceC1519378y;
        this.A1h = interfaceC161497hD;
        this.A1i = interfaceC50464OTy;
        this.A1c = eaj;
        this.A1e = interfaceC164967n3;
        this.A1Y = interfaceC162517ir;
        this.A1g = u89;
        this.A1b = interfaceC165037nE;
        this.A1Z = interfaceC141096ir;
        this.A1W = abstractC90674Kz;
        this.A1T = lifecycleOwner;
        this.A1U = fbUserSession;
    }

    public static EmojiChainingThreadViewLifecycle A00(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, EAJ eaj, InterfaceC164967n3 interfaceC164967n3, InterfaceC1519378y interfaceC1519378y) {
        C18Q.A0J(1, context, fbUserSession, eaj, interfaceC1519378y);
        C24750yX.A0G(interfaceC164967n3, 5);
        C24750yX.A0G(abstractC90674Kz, 6);
        EmojiChainingThreadViewLifecycle emojiChainingThreadViewLifecycle = new EmojiChainingThreadViewLifecycle();
        emojiChainingThreadViewLifecycle.A00 = context;
        emojiChainingThreadViewLifecycle.A01 = fbUserSession;
        emojiChainingThreadViewLifecycle.A05 = eaj;
        emojiChainingThreadViewLifecycle.A07 = interfaceC1519378y;
        emojiChainingThreadViewLifecycle.A06 = interfaceC164967n3;
        emojiChainingThreadViewLifecycle.A02 = abstractC90674Kz;
        emojiChainingThreadViewLifecycle.A08 = AnonymousClass016.A01(new C29687Dwg(emojiChainingThreadViewLifecycle, 6));
        emojiChainingThreadViewLifecycle.A04 = C273518x.A00(16759);
        emojiChainingThreadViewLifecycle.A03 = C273318u.A00(147750);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return emojiChainingThreadViewLifecycle;
    }

    public static boolean A01(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A0z == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.analytics.graph.threadheader.core.threadview.ThreadHeaderViewLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.analytics.graph.threadheader.plugins.core.AnalyticsGraphThreadheaderCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC180918fB.A00;
                        if (i2 != i || (bool = AbstractC180918fB.A01) == null) {
                            if (AbstractC180918fB.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.analytics.graph.threadheader.core.AnalyticsGraphThreadheaderCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC180918fB.A01 = true;
                                        AbstractC180918fB.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC180918fB.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A00 = new ThreadHeaderViewLoggingImplementation(c6vq.A1U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A0z = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A0z = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A0z != C1Y5.A03;
    }

    public static boolean A02(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A10 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.considerationlogger.threadview.BusinessMessagingThreadViewLogger");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.BusinessBmcconsiderationgrowthConsiderationloggerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC113055Ru.A00 != i || (bool = AbstractC113055Ru.A01) == null) ? AbstractC113055Ru.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c6vq.A02 = new BusinessMessagingThreadViewLogger(c6vq.A1U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A10 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A10 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A10 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C6VQ c6vq) {
        boolean zAc4;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A11 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.business.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.business.plugins.contextualsuggestions.ContextualSuggestionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C6YS.A00;
                        if (i2 != i || (bool = C6YS.A01) == null) {
                            if (C6YS.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.business.contextualsuggestions.ContextualSuggestionsKillSwitch");
                                try {
                                    try {
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                                        FbUserSession fbUserSession = C19p.A07;
                                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                        String str = (String) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66270);
                                        boolean z = true;
                                        if (((C02P) C272118f.A01(131141)).equals(C02P.A0Q)) {
                                            if (C1CL.A02(fbUserSessionA06).mIsPageContext) {
                                                zAc4 = C18N.A1X(C1CO.A08(), 36317478951006797L);
                                                if (!zAc4) {
                                                }
                                                C6YS.A01 = Boolean.valueOf(z);
                                                C6YS.A00 = i;
                                            }
                                            z = false;
                                            C6YS.A01 = Boolean.valueOf(z);
                                            C6YS.A00 = i;
                                        } else {
                                            C272118f.A01(148088);
                                            if (!AbstractC29281Ij.A0A(str)) {
                                                Long.parseLong(str);
                                                C24750yX.A0G(fbUserSessionA06, 0);
                                                zAc4 = AbstractC112195Nk.A00(fbUserSessionA06).Ac4(54324687688695872L);
                                                if (!zAc4) {
                                                }
                                                C6YS.A01 = Boolean.valueOf(z);
                                                C6YS.A00 = i;
                                            }
                                            z = false;
                                            C6YS.A01 = Boolean.valueOf(z);
                                            C6YS.A00 = i;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C6YS.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A06 = new InThreadContextualSuggestionsLifeCycleController(c6vq.A1U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A11 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A11 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A11 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A12 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.business.messengercontextualsuggestion.threadviewlifecycle.MessengerInThreadContextualSuggestionsLifeCycleController");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.business.plugins.messengercontextualsuggestion.MessengerContextualSuggestionKillswitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC140796iI.A00;
                        if (i2 != i || (bool = AbstractC140796iI.A01) == null) {
                            if (AbstractC140796iI.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.business.messengercontextualsuggestion.MessengerContextualSuggestionKillswitch");
                                try {
                                    try {
                                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                        C24750yX.A0C(contextA00);
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                        C273418w c273418wA00 = C273518x.A00(131091);
                                        ViewerContext viewerContextBO7 = interfaceC90234Iy.BO7();
                                        if (viewerContextBO7 != null) {
                                            boolean z = true;
                                            if (!viewerContextBO7.mIsPageContext || !C18N.A1X(AbstractC93744aC.A0L(c273418wA00), 36317478950875723L)) {
                                                z = false;
                                            }
                                            AbstractC140796iI.A01 = Boolean.valueOf(z);
                                            AbstractC140796iI.A00 = i;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC140796iI.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A08 = new MessengerInThreadContextualSuggestionsLifeCycleController(c6vq.A1U, c6vq.A1S);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A12 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A12 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A12 != C1Y5.A03;
    }

    public static boolean A05(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A13 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.emoji.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.emoji.plugins.chaining.EmojiChainingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC136326aE.A00;
                        if (i2 != i || (bool = AbstractC136326aE.A01) == null) {
                            if (AbstractC136326aE.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.emoji.chaining.EmojiChainingKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(67906);
                                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                        C24750yX.A0C(contextA00);
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                        FbUserSession fbUserSession = C19p.A07;
                                        C1BN.A06(interfaceC90234Iy);
                                        AbstractC136326aE.A01 = false;
                                        AbstractC136326aE.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC136326aE.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0D = A00(c6vq.A1S, c6vq.A1U, c6vq.A1W, c6vq.A1c, c6vq.A1e, c6vq.A1f);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A13 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A13 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A13 != C1Y5.A03;
    }

    public static boolean A06(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A14 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.graph.contextlines.qpl.ThreadContextLinesLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.graph.plugins.contextlines.GraphContextlinesKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC180938fF.A00;
                        if (i2 != i || (bool = AbstractC180938fF.A01) == null) {
                            if (AbstractC180938fF.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.graph.contextlines.GraphContextlinesKillSwitch");
                                try {
                                    try {
                                        AbstractC180938fF.A01 = true;
                                        AbstractC180938fF.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC180938fF.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0E = new ThreadContextLinesLoggingImplementation(c6vq.A1U, c6vq.A1S);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A14 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A14 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A14 != C1Y5.A03;
    }

    public static boolean A07(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A15 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.graph.lifecycle.threadview.ThreadViewLifecycleObserverImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.graph.plugins.lifecycle.GraphLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC138666eW.A00 != i || (bool = AbstractC138666eW.A01) == null) ? AbstractC138666eW.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c6vq.A0F = new ThreadViewLifecycleObserverImplementation(c6vq.A1U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A15 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A15 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A15 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0075 A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #3 {Exception -> 0x0081, blocks: (B:54:0x0015, B:56:0x001d, B:70:0x0053, B:72:0x006b, B:74:0x0077, B:73:0x0075, B:57:0x0022, B:59:0x0028, B:61:0x002c, B:62:0x0031, B:68:0x004b, B:65:0x0037, B:67:0x0048, B:78:0x007d, B:79:0x0080), top: B:95:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A16 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.mdotme.analytics.threadviewlifecycle.MDotMePrefillTextThreadViewLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.mdotme.plugins.analytics.MdotmeAnalyticsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C7O3.A00;
                        if (i2 != i || (bool = C7O3.A01) == null) {
                            if (C7O3.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.mdotme.analytics.MdotmeAnalyticsKillSwitch");
                                try {
                                    try {
                                        C7O3.A01 = true;
                                        C7O3.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = C7O3.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c6vq.A1S;
                        FbUserSession fbUserSession = c6vq.A1U;
                        C24750yX.A0G(fbUserSession, 1);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320305039360184L)) {
                            c6vq.A0G = new MDotMePrefillTextThreadViewLifecycleImplementation(fbUserSession, context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A16 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c6vq.A16 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A16 != C1Y5.A03;
    }

    public static boolean A09(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        if (c6vq.A17 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.media.ephemeralmedia.core.threadview.mutation.EphemeralMediaMutationThreadViewTrigger");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.media.ephemeralmedia.plugins.core.EphemeralMediaCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180878f6.A00 != i || (bool = AbstractC180878f6.A01) == null) ? AbstractC180878f6.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c6vq.A17 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A17 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A17 != C1Y5.A03;
    }

    public static boolean A0A(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A18 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.montage.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.montage.plugins.camera.MontageCameraKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC136346aH.A00;
                        if (i2 != i || (bool = AbstractC136346aH.A01) == null) {
                            if (AbstractC136346aH.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.montage.camera.MontageCameraKillSwitch");
                                try {
                                    try {
                                        AbstractC136346aH.A01 = true;
                                        AbstractC136346aH.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC136346aH.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0I = new CameraThreadViewLifecycleImplementation(c6vq.A1Z, c6vq.A1a, c6vq.A1b, c6vq.A1d);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A18 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A18 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A18 != C1Y5.A03;
    }

    public static boolean A0B(C6VQ c6vq) {
        boolean zBooleanValue;
        Object obj;
        if (c6vq.A19 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.nativepagereply.core.logging.threadview.BusinessInboxThreadViewLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.nativepagereply.plugins.core.BusinessInboxCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c6vq.A0K = new BusinessInboxThreadViewLoggingImplementation(c6vq.A1U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A19 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A19 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A19 != C1Y5.A03;
    }

    public static boolean A0C(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A1A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.notify.threadviewlifecycle.messengeropenedthreadfromnotificationthreadviewlifecycle.MessengerOpenedThreadFromNotificationThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.notify.plugins.threadviewlifecycle.MessengerOpenedThreadFromNotificationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C7OT.A00;
                        if (i2 != i || (bool = C7OT.A01) == null) {
                            if (C7OT.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.notify.threadviewlifecycle.MessengerOpenedThreadFromNotificationKillSwitch");
                                try {
                                    try {
                                        C7OT.A01 = Boolean.valueOf(((C1A9) C272118f.A01(66220)).A06(28, false));
                                        C7OT.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C7OT.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0N = new MessengerOpenedThreadFromNotificationThreadViewLifecycle(c6vq.A1U);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1A = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A1A = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1A != C1Y5.A03;
    }

    public static boolean A0D(C6VQ c6vq) {
        boolean zBooleanValue;
        Object obj;
        if (c6vq.A1B == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.polling.core.threadviewquickpromotion.PollCreationThreadViewQuickPromotionImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.polling.plugins.core.PollingCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC136356aK.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC136356aK.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c6vq.A0O = new PollCreationThreadViewQuickPromotionImplementation(c6vq.A1a, c6vq.A1b);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1B = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1B = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1B != C1Y5.A03;
    }

    public static boolean A0E(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        if (c6vq.A1C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.powerups.celebration.threadviewlifecycle.CelebrationPowerupThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.powerups.plugins.celebration.PowerupsCelebrationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136216a3.A00 != i || (bool = AbstractC136216a3.A01) == null) ? AbstractC136216a3.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c6vq.A1C = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1C = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1C != C1Y5.A03;
    }

    public static boolean A0F(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        if (c6vq.A1D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.powerups.fire.threadviewlifecycle.FirePowerupThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.powerups.plugins.fire.PowerupsFireKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181558gX.A00 != i || (bool = AbstractC181558gX.A01) == null) ? AbstractC181558gX.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c6vq.A1D = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1D = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1D != C1Y5.A03;
    }

    public static boolean A0G(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        if (c6vq.A1E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.powerups.giftbox.threadviewlifecycle.GiftBoxPowerupThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.powerups.plugins.giftbox.PowerupsGiftboxKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136236a5.A00 != i || (bool = AbstractC136236a5.A01) == null) ? AbstractC136236a5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c6vq.A1E = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1E != C1Y5.A03;
    }

    public static boolean A0H(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        if (c6vq.A1F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.powerups.hearts.threadviewlifecycle.HeartsPowerupThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.powerups.plugins.hearts.HeartsPowerupKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136266a8.A00 != i || (bool = AbstractC136266a8.A01) == null) ? AbstractC136266a8.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c6vq.A1F = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1F = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1F != C1Y5.A03;
    }

    public static boolean A0I(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        if (c6vq.A1G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.powerupsavatar.common.lifecycle.AvatarPowerUpsThreadLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.powerupsavatar.plugins.common.CommonAvatarPowerUpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6X5.A00 != i || (bool = C6X5.A01) == null) ? C6X5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c6vq.A1G = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1G != C1Y5.A03;
    }

    public static boolean A0J(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A1H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.presence.core.threadpresence.trigger.ThreadPresenceTrigger");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.presence.plugins.core.PresenceCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c6vq.A0P = new ThreadPresenceTrigger(c6vq.A1U, c6vq.A1S);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1H = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1H != C1Y5.A03;
    }

    public static boolean A0K(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A1I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.publicchats.polls.pollsdiscoverabilitynuxlauncher.PollDiscoverabilityNuxLauncherImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.publicchats.plugins.polls.PublicchatsPollsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC136366aM.A00;
                        if (i2 != i || (bool = AbstractC136366aM.A01) == null) {
                            if (AbstractC136366aM.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.publicchats.polls.PublicchatsPollsKillSwitch");
                                try {
                                    try {
                                        AbstractC136366aM.A01 = true;
                                        AbstractC136366aM.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC136366aM.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0Q = new PollDiscoverabilityNuxLauncherImplementation(c6vq.A1a, c6vq.A1b, c6vq.A1d);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1I = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A1I = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005d A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:39:0x0015, B:41:0x001d, B:47:0x0035, B:49:0x004d, B:51:0x005f, B:50:0x005d, B:42:0x0022, B:44:0x002a, B:45:0x002f), top: B:65:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0L(C6VQ c6vq) {
        boolean zBooleanValue;
        Object obj;
        if (c6vq.A1J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.publicchats.threadview.messageaspagevoiceswitchtoast.MessageAsPageVoiceSwitchToastImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        Context context = c6vq.A1S;
                        FbUserSession fbUserSession = c6vq.A1U;
                        C24750yX.A0G(fbUserSession, 1);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318990785657663L)) {
                            c6vq.A0R = new MessageAsPageVoiceSwitchToastImplementation(context, fbUserSession, c6vq.A1c, c6vq.A1d, c6vq.A1f);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A1J = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c6vq.A1J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0064 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:42:0x0015, B:44:0x001d, B:52:0x0037, B:54:0x0050, B:56:0x0066, B:55:0x0064, B:45:0x0022, B:47:0x0028, B:49:0x002c, B:50:0x0031), top: B:70:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0M(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A1K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.threadview.banner.lifecycle.ThreadViewBannerViewController");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.threadview.plugins.banner.ThreadviewBannerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC135726Xx.A00 != i || (bool = AbstractC135726Xx.A01) == null) ? AbstractC135726Xx.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c6vq.A1U;
                        C24750yX.A0G(fbUserSession, 0);
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316765986434577L)) {
                            c6vq.A0T = new ThreadViewBannerViewController(c6vq.A1S, fbUserSession, c6vq.A1W, c6vq.A1b, c6vq.A1c, c6vq.A1d);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A1K = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c6vq.A1K = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1K != C1Y5.A03;
    }

    public static boolean A0N(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A1L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.threadview.community.joinchannel.CommunityChannelJoinNavigationThreadViewLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.threadview.plugins.community.ThreadviewCommunityKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC179898cz.A00;
                        if (i2 != i || (bool = AbstractC179898cz.A01) == null) {
                            if (AbstractC179898cz.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.community.ThreadviewCommunityKillSwitch");
                                try {
                                    try {
                                        AbstractC179898cz.A01 = true;
                                        AbstractC179898cz.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC179898cz.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0U = new CommunityChannelJoinNavigationThreadViewLifecycle(c6vq.A1S, c6vq.A1U, c6vq.A1f);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1L = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A1L = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1L != C1Y5.A03;
    }

    public static boolean A0O(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A1M == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.threadview.plugins.debugtools.ThreadviewDebugtoolsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6X2.A00 != i || (bool = C6X2.A01) == null) ? C6X2.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c6vq.A0V = new LifecycleBugReporterImplementation(c6vq.A1U, c6vq.A1b);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1M = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1M = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1M != C1Y5.A03;
    }

    public static boolean A0P(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A1N == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.threadview.gesturedetector.lifecycle.SystemGestureDetectorLifecycle");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.threadview.plugins.gesturedetector.SystemGestureDetectorKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C6YO.A00;
                        if (i2 != i || (bool = C6YO.A01) == null) {
                            if (C6YO.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.gesturedetector.SystemGestureDetectorKillSwitch");
                                try {
                                    try {
                                        C6YO.A01 = Boolean.valueOf(SystemGestureDetectorKillSwitch.A00());
                                        C6YO.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C6YO.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6vq.A0W = new SystemGestureDetectorLifecycle();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1N = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6vq.A1N = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1N != C1Y5.A03;
    }

    public static boolean A0Q(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A1O == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.threadview.interfaceextensions.conversionthreadviewlifecycle.ConversionThreadViewLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c6vq.A0X = new ConversionThreadViewLifecycleImplementation(c6vq.A1S);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1O = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1O = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1O != C1Y5.A03;
    }

    public static boolean A0R(C6VQ c6vq) {
        boolean zBooleanValue;
        Object obj;
        if (c6vq.A1P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.threadviewgroupblock.BlockGroupWarningThreadViewOpenHandler");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.WellbeingSelfremediationBlockCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC114005Wl.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC114005Wl.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c6vq.A0Y = new BlockGroupWarningThreadViewOpenHandler(c6vq.A1S, c6vq.A1U, c6vq.A1d);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6vq.A1P = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c6vq.A1P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x007d A[Catch: Exception -> 0x0089, all -> 0x008f, TryCatch #1 {Exception -> 0x0089, blocks: (B:54:0x0015, B:56:0x001d, B:70:0x0053, B:72:0x0071, B:74:0x007f, B:73:0x007d, B:57:0x0022, B:59:0x0028, B:61:0x002c, B:62:0x0031, B:68:0x004b, B:65:0x0037, B:67:0x0048, B:78:0x0085, B:79:0x0088), top: B:94:0x0015, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0S(C6VQ c6vq) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6vq.A1Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("messaging.wellbeing.selfremediation.groupsremediation.groupblockeemessagesread.GroupBlockeeMessagesReadLogging");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.wellbeing.selfremediation.groupsremediation.plugins.WellbeingSelfremediationGroupsremediationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC180948fH.A00;
                        if (i2 != i || (bool = AbstractC180948fH.A01) == null) {
                            if (AbstractC180948fH.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.selfremediation.groupsremediation.WellbeingSelfremediationGroupsremediationKillSwitch");
                                try {
                                    try {
                                        AbstractC180948fH.A01 = true;
                                        AbstractC180948fH.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC180948fH.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c6vq.A1U;
                        Context context = c6vq.A1S;
                        if (((MobileConfigUnsafeContext) C180958fI.A00((C180958fI) AbstractC272018e.A05(101073))).Ac4(36318071656363355L)) {
                            c6vq.A0Z = new GroupBlockeeMessagesReadLogging(context, fbUserSession, c6vq.A1e);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A1Q = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c6vq.A1Q = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:41:0x0015, B:43:0x001d, B:51:0x0037, B:53:0x0051, B:55:0x0061, B:54:0x005f, B:44:0x0022, B:46:0x0028, B:48:0x002c, B:49:0x0031), top: B:69:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0T(C6VQ c6vq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c6vq.A1R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A02("payments.p2m.messenger.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.payments.p2m.messenger.plugins.quickpromotion.P2mMessengerQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6XA.A00 != i || (bool = C6XA.A01) == null) ? C6XA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c6vq.A1S;
                        FbUserSession fbUserSession = c6vq.A1U;
                        C24750yX.A0G(fbUserSession, 1);
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319089564138408L)) {
                            c6vq.A0c = new ThreadViewPaymentNotificationBottomSheet(context, fbUserSession, c6vq.A1d, c6vq.A1f);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A1R = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c6vq.A1R = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6vq.A1R != C1Y5.A03;
    }
}
