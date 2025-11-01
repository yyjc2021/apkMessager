package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsRender;
import com.facebook.messaging.analytics.perf.events.events.BubblesToggleThread;
import com.facebook.messaging.analytics.perf.events.events.CallScreenOpenThread;
import com.facebook.messaging.analytics.perf.events.events.CallScreenPictureInPictureEnter;
import com.facebook.messaging.analytics.perf.events.events.ChatHeadToggleThread;
import com.facebook.messaging.analytics.perf.events.events.GroupInviteLinkOpen;
import com.facebook.messaging.analytics.perf.events.events.IntentOpenThread;
import com.facebook.messaging.analytics.perf.events.events.IsCutOverThread;
import com.facebook.messaging.analytics.perf.events.events.LaunchAiBotThreadModal;
import com.facebook.messaging.analytics.perf.events.events.OpenGroupThread;
import com.facebook.messaging.analytics.perf.events.events.ShowThread;
import com.facebook.messaging.analytics.perf.events.events.ThreadItemOnClickStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MediaMessageOnRendered;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadview.ReportThreadViewOpen;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.25X, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C25X implements C4EK, C4F9 {
    public static final Map A04;
    public C470325a A00;
    public C470525c A01;
    public C25Y A02;
    public final FbUserSession A03;

    static {
        C03R[] c03rArr = new C03R[103];
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(5), new C1OS(6)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(4), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(6)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0)))}, 0, c03rArr, 0, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewLayoutStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewLayoutEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadSubscribeStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadSubscribeEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadTranslationStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadTranslationEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnRecentDataLoadedStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnRecentDataLoadedEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadSubscribeStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadSubscribeEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0)))}, 0, c03rArr, 27, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsQueryStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsQueryEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.AIBotNuxCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.AIBotNuxCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.LaunchAiBotThreadModal", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsRender", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.AIBotOnSwipeDownFromNullState", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.RequestFetch", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadItemOnClickStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadItemOnClickEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.CallScreenPictureInPictureEnter", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.CallScreenOpenThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemThreadKeyResolve", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.IntentOpenThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ShowThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(2), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.OpenGroupThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadview.ReportThreadViewOpen", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ChatHeadToggleThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.BubblesToggleThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.GroupInviteLinkOpen", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.MessagesRenderComplete", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(3), new C1OS(4), new C1OS(5), new C1OS(6)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MediaMessageOnRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(5)), 0)))}, 0, c03rArr, 54, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(4), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.qplevent.UiIdle", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.IsCutOverThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.CutoverMigrationState", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnThreadClosed", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(4), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnContentShown", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnReopen", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.common.NavigateToThreadView", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvJumpToMessageCancel", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6)), 0)))}, 0, c03rArr, 81, 22);
        A04 = C05A.A0D(c03rArr);
    }

    public C25X(FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        C25Y c25y = new C25Y(fbUserSession);
        C25Z c25z = C25Z.A00;
        C24750yX.A0G(c25z, 1);
        C1OX c1ox = new C1OX(c25y);
        c25z.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        ArrayList arrayList2 = c1ox.A01;
        this.A02 = (C25Y) c4hh;
        Object obj = arrayList.get(0);
        String str = "null cannot be cast to non-null type com.facebook.messaging.analytics.perf.events.controller.config.MessengerPREBackgroundQueueConfig";
        if (obj != null) {
            this.A00 = (C470325a) obj;
            obj = arrayList2.get(2);
            str = "null cannot be cast to non-null type com.facebook.messaging.analytics.perf.events.controller.config.MessengerTltvCriticalPathConfig";
            if (obj != null) {
                this.A01 = (C470525c) obj;
                return;
            }
        }
        C24750yX.A0K(obj, str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        if (i == 0) {
            return this.A00.A00;
        }
        throw C18N.A16();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 7;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A04.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 1;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        InterfaceC30531Og c23r;
        if (i == 0) {
            final FbUserSession fbUserSession = this.A02.A00;
            c23r = new InterfaceC30531Og(fbUserSession) { // from class: X.5yJ
                public final FbUserSession A00;
                public final C273418w A05 = C273518x.A00(66918);
                public final C273418w A02 = C273518x.A00(68593);
                public final C273418w A01 = C273518x.A00(65725);
                public final C273418w A0B = C273518x.A00(68999);
                public final C273418w A03 = C273518x.A00(68618);
                public final HashMap A0A = new HashMap();
                public final C273418w A07 = C273518x.A00(16750);
                public final C273418w A06 = C273518x.A00(67816);
                public final C273418w A04 = C273518x.A00(65824);
                public final C273418w A08 = C273318u.A00(67792);
                public final C41201r9 A09 = (C41201r9) C272118f.A01(100097);

                {
                    this.A00 = fbUserSession;
                }

                public static final EnumC141786kC A00(ThreadViewParams threadViewParams) {
                    ThreadKey threadKey = threadViewParams.A08;
                    boolean z = threadViewParams.A0D != null;
                    boolean zA19 = threadKey.A19();
                    boolean zA17 = threadKey.A17();
                    boolean zA13 = threadKey.A13();
                    boolean zA14 = threadKey.A14();
                    if (z) {
                        return EnumC141786kC.A0C;
                    }
                    if (zA19) {
                        return EnumC141786kC.A04;
                    }
                    if (zA17) {
                        return EnumC141786kC.A0E;
                    }
                    if (zA13) {
                        return EnumC141786kC.A02;
                    }
                    if (zA14) {
                        return EnumC141786kC.A0F;
                    }
                    return null;
                }

                public static final ThreadPRETltvLogger A01(int i2) {
                    AbstractC187558rz abstractC187558rz;
                    InterfaceC22294AjH interfaceC22294AjH = new InterfaceC22294AjH() { // from class: X.7pY
                        public final C273418w A00 = C273518x.A00(65727);

                        @Override // p000X.InterfaceC163457kU
                        public void Ck1(String str, String str2) {
                            C24750yX.A0G(str2, 1);
                            C273418w.A06(this.A00).Ck2();
                        }

                        @Override // p000X.InterfaceC163457kU
                        public void CqP(String str, String str2, Throwable th) {
                            C24750yX.A0I(str, str2);
                            C273418w.A06(this.A00).softReport(str, str2, th);
                        }

                        @Override // p000X.InterfaceC22294AjH
                        public void report(String str, String str2) {
                            C24750yX.A0G(str2, 1);
                            C273418w.A06(this.A00).DBI(str, str2);
                        }
                    };
                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance == null) {
                        throw AnonymousClass001.A0P("QPL has not been initialized.");
                    }
                    C90754Lj c90754Lj = C90744Li.A00;
                    synchronized (c90754Lj) {
                        ConcurrentHashMap concurrentHashMap = c90754Lj.A00;
                        Integer numValueOf = Integer.valueOf(i2);
                        Object obj = concurrentHashMap.get(numValueOf);
                        if (obj == null) {
                            obj = (AbstractC187558rz) c90754Lj.A01.invoke(qPLInstance, numValueOf, interfaceC22294AjH);
                            concurrentHashMap.put(numValueOf, obj);
                        }
                        abstractC187558rz = (AbstractC187558rz) obj;
                    }
                    return (ThreadPRETltvLogger) abstractC187558rz;
                }

                private final C126865yN A02() {
                    return (C126865yN) this.A0B.A00.get();
                }

                /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x019d  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public static void A03(ShowThread showThread, C5yJ c5yJ, EnumC141786kC enumC141786kC) {
                    C140056gy c140056gy;
                    Boolean bool;
                    int iIntValue;
                    Boolean bool2;
                    String str;
                    ThreadPreviewParams threadPreviewParams;
                    int i2 = ((PRELoggingEvent) showThread).A02;
                    ThreadPRETltvLogger threadPRETltvLoggerA01 = A01(i2);
                    C24750yX.A0C(threadPRETltvLoggerA01);
                    FbUserSession fbUserSession2 = c5yJ.A00;
                    if (!threadPRETltvLoggerA01.isLoggerActive(fbUserSession2)) {
                        C140056gy c140056gy2 = ((PRELoggingEvent) showThread).A01;
                        if (!C24750yX.areEqual(c140056gy2 != null ? c140056gy2.A09 : null, EnumC28021Bz.A24.toString())) {
                            threadPRETltvLoggerA01.startLogging(fbUserSession2, enumC141786kC, ((PRELoggingEvent) showThread).A00);
                            ((C166397px) c5yJ.A02.A00.get()).A00();
                        }
                    }
                    threadPRETltvLoggerA01.logEvent(showThread);
                    ((MessagingPerformanceLogger) c5yJ.A05.A00.get()).A0P(threadPRETltvLoggerA01.getQplIdentifier(), i2);
                    C140056gy c140056gy3 = ((PRELoggingEvent) showThread).A01;
                    threadPRETltvLoggerA01.addMarkerAnnotate("navigation_source", c140056gy3 != null ? c140056gy3.A09 : null);
                    C140056gy c140056gy4 = ((PRELoggingEvent) showThread).A01;
                    threadPRETltvLoggerA01.addMarkerAnnotate("thread_type", c140056gy4 != null ? c140056gy4.A0C : null);
                    C140056gy c140056gy5 = ((PRELoggingEvent) showThread).A01;
                    threadPRETltvLoggerA01.addMarkerAnnotate(AbstractC165597oP.A00(111), c140056gy5 != null ? c140056gy5.A0B : null);
                    C140056gy c140056gy6 = ((PRELoggingEvent) showThread).A01;
                    threadPRETltvLoggerA01.addMarkerAnnotate("position_in_thread", c140056gy6 != null ? c140056gy6.A05 : null);
                    if (threadPRETltvLoggerA01.threadLoggerType == EnumC141786kC.A04) {
                        threadPRETltvLoggerA01.addMarkerAnnotate("act_event_count_since_cold_start", Integer.valueOf(c5yJ.A02().A04.get()));
                        c5yJ.A02().A04.incrementAndGet();
                    }
                    threadPRETltvLoggerA01.addMarkerAnnotate(C18M.A00(1257), Integer.valueOf(c5yJ.A02().A05.get()));
                    String str2 = showThread.A03;
                    if (str2 != null) {
                        threadPRETltvLoggerA01.addMarkerAnnotate("class_preloading_state", str2);
                    }
                    c5yJ.A02().A05.incrementAndGet();
                    C126865yN c126865yNA02 = c5yJ.A02();
                    c126865yNA02.A06.set(0);
                    c126865yNA02.A02.set(false);
                    c126865yNA02.A07.set(0);
                    c126865yNA02.A08.set(0);
                    c126865yNA02.A0B.set(null);
                    c126865yNA02.A01.clear();
                    if (threadPRETltvLoggerA01.threadLoggerType == EnumC141786kC.A0E) {
                        C140056gy c140056gy7 = ((PRELoggingEvent) showThread).A01;
                        threadPRETltvLoggerA01.addMarkerAnnotate("group_id", c140056gy7 != null ? c140056gy7.A06 : null);
                    }
                    if (threadPRETltvLoggerA01.threadLoggerType == EnumC141786kC.A0C && (threadPreviewParams = showThread.A00.A0F) != null) {
                        threadPRETltvLoggerA01.addMarkerAnnotate(AbstractC56223RyW.A00(167), threadPreviewParams.A03);
                    }
                    C0M4 c0m4 = c5yJ.A01.A00;
                    c0m4.get();
                    boolean zA04 = C1GO.A04();
                    String strA00 = C18M.A00(1326);
                    if (!zA04) {
                        c0m4.get();
                        str = C1GO.A05() ? "upgrade" : "install";
                        c140056gy = ((PRELoggingEvent) showThread).A01;
                        if (c140056gy != null && (bool2 = c140056gy.A01) != null) {
                            threadPRETltvLoggerA01.addMarkerAnnotate("eb_onboarded", bool2.booleanValue());
                        }
                        bool = showThread.A02;
                        if (bool != null) {
                            threadPRETltvLoggerA01.addMarkerAnnotate("is_thread_prefetched", bool.booleanValue());
                        }
                        threadPRETltvLoggerA01.addMarkerAnnotate("is_in_rtc_pip", showThread.A04);
                        threadPRETltvLoggerA01.addMarkerAnnotate("mqtt_connection_state", ((C27U) c5yJ.A07.A00.get()).A01().toString());
                        threadPRETltvLoggerA01.addMarkerAnnotate("chatd_connection_state", ((C31461Sv) c5yJ.A06.A00.get()).A03());
                        threadPRETltvLoggerA01.addMarkerAnnotate("is_network_connected", ((FbNetworkManager) c5yJ.A04.A00.get()).A0R());
                        iIntValue = showThread.A00.A01;
                        if (iIntValue == 0) {
                            Number number = (Number) AbstractC126845yL.A00.get(Integer.valueOf(i2));
                            iIntValue = number != null ? number.intValue() : 0;
                        }
                        threadPRETltvLoggerA01.addMarkerAnnotate("group_size", Integer.valueOf(iIntValue));
                    }
                    threadPRETltvLoggerA01.addMarkerAnnotate(strA00, str);
                    c140056gy = ((PRELoggingEvent) showThread).A01;
                    if (c140056gy != null) {
                        threadPRETltvLoggerA01.addMarkerAnnotate("eb_onboarded", bool2.booleanValue());
                    }
                    bool = showThread.A02;
                    if (bool != null) {
                    }
                    threadPRETltvLoggerA01.addMarkerAnnotate("is_in_rtc_pip", showThread.A04);
                    threadPRETltvLoggerA01.addMarkerAnnotate("mqtt_connection_state", ((C27U) c5yJ.A07.A00.get()).A01().toString());
                    threadPRETltvLoggerA01.addMarkerAnnotate("chatd_connection_state", ((C31461Sv) c5yJ.A06.A00.get()).A03());
                    threadPRETltvLoggerA01.addMarkerAnnotate("is_network_connected", ((FbNetworkManager) c5yJ.A04.A00.get()).A0R());
                    iIntValue = showThread.A00.A01;
                    if (iIntValue == 0) {
                    }
                    threadPRETltvLoggerA01.addMarkerAnnotate("group_size", Integer.valueOf(iIntValue));
                }

                public static void A04(C5yJ c5yJ, PRELoggingEvent pRELoggingEvent, ThreadPRETltvLogger threadPRETltvLogger) {
                    C140056gy c140056gy;
                    List list;
                    if (c5yJ.A02().A02.getAndSet(true) || (c140056gy = pRELoggingEvent.A01) == null || (list = c140056gy.A0G) == null) {
                        return;
                    }
                    for (Object obj : list) {
                        C126865yN c126865yNA02 = c5yJ.A02();
                        C24750yX.A0G(obj, 0);
                        Map map = c126865yNA02.A01;
                        if (!map.containsKey(obj)) {
                            map.put(obj, Integer.valueOf(map.size() + 1));
                        }
                        Number number = (Number) map.get(obj);
                        if (number == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        threadPRETltvLogger.attachSimpleComponent(AbstractC10760Rg.A0V("image_render_", number.intValue()), true).A02(-1L);
                    }
                }

                public static void A05(C5yJ c5yJ, Object obj, String str) {
                    String str2;
                    ThreadPreviewParams threadPreviewParams;
                    if (!str.equals(C18M.A00(1134))) {
                        throw C18P.A0c(str);
                    }
                    GroupInviteLinkOpen groupInviteLinkOpen = (GroupInviteLinkOpen) obj;
                    C24750yX.A0G(groupInviteLinkOpen, 0);
                    ThreadViewParams threadViewParams = groupInviteLinkOpen.A00;
                    EnumC141786kC enumC141786kCA00 = A00(threadViewParams);
                    if (enumC141786kCA00 != null) {
                        ThreadPRETltvLogger threadPRETltvLoggerA01 = A01(groupInviteLinkOpen.A02);
                        C24750yX.A0C(threadPRETltvLoggerA01);
                        threadPRETltvLoggerA01.startLogging(c5yJ.A00, enumC141786kCA00, ((PRELoggingEvent) groupInviteLinkOpen).A00);
                        threadPRETltvLoggerA01.addMarkerPoint("group_info_fetched", -1L);
                        FKV fkv = threadViewParams.A0D;
                        int iOrdinal = fkv == null ? -1 : fkv.ordinal();
                        String strA00 = AbstractC165597oP.A00(575);
                        String strA002 = C18M.A00(75);
                        if (iOrdinal == 0) {
                            str2 = "social";
                        } else if (iOrdinal != 1) {
                            return;
                        } else {
                            str2 = "broadcast";
                        }
                        threadPRETltvLoggerA01.addMarkerAnnotate(strA002, str2);
                        if (threadViewParams.A0D == null || (threadPreviewParams = threadViewParams.A0F) == null || !(!threadPreviewParams.A03)) {
                            return;
                        }
                        threadPRETltvLoggerA01.addMarkerAnnotate(strA00, ConstantsKt.CAMERA_ID_BACK);
                    }
                }

                public static void A06(C5yJ c5yJ, Object obj, String str) {
                    if (!str.equals(C18M.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH))) {
                        throw C18P.A0c(str);
                    }
                    LaunchAiBotThreadModal launchAiBotThreadModal = (LaunchAiBotThreadModal) obj;
                    C24750yX.A0G(launchAiBotThreadModal, 0);
                    ThreadPRETltvLogger threadPRETltvLoggerA01 = A01(launchAiBotThreadModal.A02);
                    C24750yX.A0C(threadPRETltvLoggerA01);
                    FbUserSession fbUserSession2 = c5yJ.A00;
                    if (!threadPRETltvLoggerA01.isLoggerActive(fbUserSession2)) {
                        threadPRETltvLoggerA01.startLogging(fbUserSession2, EnumC141786kC.A02, ((PRELoggingEvent) launchAiBotThreadModal).A00);
                        ((C166397px) c5yJ.A02.A00.get()).A00();
                    }
                    c5yJ.A09(launchAiBotThreadModal);
                    threadPRETltvLoggerA01.addMarkerAnnotate("rendered_view", "AI_BOT_THREAD_MODAL");
                    threadPRETltvLoggerA01.addMarkerAnnotate("navigation_source", launchAiBotThreadModal.A01);
                    threadPRETltvLoggerA01.attachSimpleComponent("suggested_prompts/render", true);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:100:0x0252  */
                /* JADX WARN: Removed duplicated region for block: B:169:0x03b1  */
                /* JADX WARN: Removed duplicated region for block: B:265:0x0598  */
                /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public static void A07(C5yJ c5yJ, Object obj, String str, int i2) {
                    String str2;
                    AbstractC187568s0 abstractC187568s0;
                    AbstractC187568s0 abstractC187568s02;
                    AbstractC187568s0 abstractC187568s03;
                    String str3;
                    Map map;
                    String str4;
                    List list;
                    String str5;
                    List list2;
                    Map map2;
                    Integer num;
                    AbstractC187568s0 abstractC187568s04;
                    AbstractC187568s0 abstractC187568s05;
                    List list3;
                    Map map3;
                    FbUserSession fbUserSession2;
                    EnumC141786kC enumC141786kC;
                    IntentOpenThread intentOpenThread;
                    ThreadPRETltvLogger threadPRETltvLoggerA01;
                    IntentOpenThread intentOpenThread2;
                    AbstractC187568s0 perfComponent;
                    ThreadPRETltvLogger threadPRETltvLogger;
                    PRELoggingEvent pRELoggingEvent;
                    AbstractC187568s0 perfComponent2;
                    AbstractC187568s0 abstractC187568s06;
                    AbstractC187568s0 abstractC187568s07;
                    final ThreadPRETltvLogger threadPRETltvLoggerA00;
                    C140056gy c140056gy;
                    AbstractC187568s0 abstractC187568s08;
                    ThreadPRETltvLogger threadPRETltvLogger2;
                    PRELoggingEvent pRELoggingEvent2;
                    switch (i2) {
                        case -2138249377:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.ShowThread")) {
                                ShowThread showThread = (ShowThread) obj;
                                C24750yX.A0G(showThread, 0);
                                EnumC141786kC enumC141786kCA00 = showThread.A01;
                                if (enumC141786kCA00 == null && (enumC141786kCA00 = A00(showThread.A00)) == null) {
                                    return;
                                }
                                A03(showThread, c5yJ, enumC141786kCA00);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -2004802828:
                            A05(c5yJ, obj, str);
                            return;
                        case -1594344421:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadEnd")) {
                                PRELoggingEvent pRELoggingEvent3 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent3, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA002 = C5OY.A00(pRELoggingEvent3.A02);
                                if (threadPRETltvLoggerA002 != null) {
                                    str2 = "msys_thread_view_query_subscriber_preload";
                                    pRELoggingEvent = pRELoggingEvent3;
                                    threadPRETltvLogger = threadPRETltvLoggerA002;
                                    perfComponent2 = threadPRETltvLogger.getPerfComponent(str2);
                                    pRELoggingEvent2 = pRELoggingEvent;
                                    threadPRETltvLogger2 = threadPRETltvLogger;
                                    if (perfComponent2 != null) {
                                        threadPRETltvLogger2.onComponentSucceeded(perfComponent2, pRELoggingEvent2.A00);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1415665606:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.RequestFetch")) {
                                PRELoggingEvent pRELoggingEvent4 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent4, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA003 = C5OY.A00(pRELoggingEvent4.A02);
                                if (threadPRETltvLoggerA003 != null) {
                                    threadPRETltvLoggerA003.logEventWithIndex(pRELoggingEvent4);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1301874247:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown")) {
                                PRELoggingEvent pRELoggingEvent5 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent5, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA004 = C5OY.A00(pRELoggingEvent5.A02);
                                if (threadPRETltvLoggerA004 == null || (abstractC187568s0 = (AbstractC187568s0) c5yJ.A0A.get("chat_head_on_content_shown")) == null) {
                                    return;
                                }
                                threadPRETltvLoggerA004.onComponentStarted(abstractC187568s0, pRELoggingEvent5.A00);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -842643712:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered")) {
                                MessageListOnDataRendered messageListOnDataRendered = (MessageListOnDataRendered) obj;
                                C24750yX.A0G(messageListOnDataRendered, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA005 = C5OY.A00(messageListOnDataRendered.A02);
                                if (threadPRETltvLoggerA005 != null) {
                                    C140056gy c140056gy2 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("context_host_surface", c140056gy2 != null ? c140056gy2.A07 : null);
                                    C140056gy c140056gy3 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("num_messages", c140056gy3 != null ? c140056gy3.A04 : null);
                                    C140056gy c140056gy4 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("message_types", (c140056gy4 == null || (map3 = c140056gy4.A0J) == null) ? null : map3.toString());
                                    C140056gy c140056gy5 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("xma_content_types_list", (c140056gy5 == null || (list3 = c140056gy5.A0I) == null) ? null : list3.toString());
                                    C140056gy c140056gy6 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("send_states", c140056gy6 != null ? c140056gy6.A0A : null);
                                    threadPRETltvLoggerA005.addMarkerAnnotate("message_list_adapt_count", Integer.valueOf(c5yJ.A02().A06.get()));
                                    C140056gy c140056gy7 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("load_more_state_newer", c140056gy7 != null ? c140056gy7.A02 : null);
                                    C140056gy c140056gy8 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    threadPRETltvLoggerA005.addMarkerAnnotate("load_more_state_older", c140056gy8 != null ? c140056gy8.A03 : null);
                                    C140056gy c140056gy9 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    if (c140056gy9 != null) {
                                        AtomicReference atomicReference = c5yJ.A02().A0B;
                                        Map map4 = c140056gy9.A0J;
                                        atomicReference.set(map4 != null ? C05A.A0A(map4) : null);
                                        AtomicInteger atomicInteger = c5yJ.A02().A08;
                                        Integer num2 = c140056gy9.A04;
                                        atomicInteger.set(num2 != null ? num2.intValue() : 0);
                                        AbstractC187568s0 perfComponent3 = threadPRETltvLoggerA005.getPerfComponent("cutover_message_copy");
                                        if (perfComponent3 != null && c5yJ.A0D(perfComponent3)) {
                                            perfComponent3.A03(-1L);
                                        }
                                    }
                                    boolean zA0C = c5yJ.A0C(threadPRETltvLoggerA005);
                                    boolean z = messageListOnDataRendered.A01;
                                    boolean z2 = z;
                                    AbstractC187568s0 abstractC187568s09 = (AbstractC187568s0) c5yJ.A0A.get("selective_sync_remediation");
                                    if (c5yJ.A0B(threadPRETltvLoggerA005) && abstractC187568s09 != null) {
                                        if (z) {
                                            z2 = true;
                                            if (abstractC187568s09.A00 != C0RG.A0C) {
                                                z2 = false;
                                            }
                                        }
                                    }
                                    if (threadPRETltvLoggerA005.threadLoggerType == EnumC141786kC.A04) {
                                        boolean zAreEqual = C24750yX.areEqual(threadPRETltvLoggerA005.isMessageListDataFromNetwork, true);
                                        C166267pk c166267pk = threadPRETltvLoggerA005.threadView;
                                        if (!zAreEqual) {
                                            if (c166267pk != null && (abstractC187568s04 = (AbstractC187568s0) c166267pk.A07.getValue()) != null) {
                                                abstractC187568s04.A04(((PRELoggingEvent) messageListOnDataRendered).A00, zA0C);
                                            }
                                            threadPRETltvLoggerA005.isMessageListDataFromNetwork = true;
                                        } else if (c166267pk != null && (abstractC187568s05 = (AbstractC187568s0) c166267pk.A07.getValue()) != null) {
                                            abstractC187568s05.A05(((PRELoggingEvent) messageListOnDataRendered).A00, zA0C, z);
                                        }
                                    } else {
                                        boolean zA1Y = C18O.A1Y(messageListOnDataRendered.A00, true);
                                        C166267pk c166267pk2 = threadPRETltvLoggerA005.threadView;
                                        if (zA1Y) {
                                            if (c166267pk2 != null && (abstractC187568s03 = (AbstractC187568s0) c166267pk2.A07.getValue()) != null) {
                                                abstractC187568s03.A05(((PRELoggingEvent) messageListOnDataRendered).A00, zA0C, z2);
                                            }
                                        } else if (c166267pk2 != null && (abstractC187568s02 = (AbstractC187568s0) c166267pk2.A07.getValue()) != null) {
                                            abstractC187568s02.A04(((PRELoggingEvent) messageListOnDataRendered).A00, zA0C);
                                        }
                                    }
                                    C7q5 c7q5 = (C7q5) c5yJ.A08.A00.get();
                                    C140056gy c140056gy10 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    int iIntValue = (c140056gy10 == null || (num = c140056gy10.A04) == null) ? 0 : num.intValue();
                                    String string = null;
                                    if (c140056gy10 != null && (map2 = c140056gy10.A0J) != null) {
                                        string = map2.toString();
                                    }
                                    C140056gy c140056gy11 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    String str6 = StrictModeDI.empty;
                                    if (c140056gy11 == null || (list2 = c140056gy11.A0F) == null || (str3 = (String) AbstractC12100Xa.A0a(list2, 0)) == null) {
                                        str3 = StrictModeDI.empty;
                                    }
                                    C140056gy c140056gy12 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    if (c140056gy12 != null && (list = c140056gy12.A0E) != null && (str5 = (String) AbstractC12100Xa.A0a(list, 0)) != null) {
                                        str6 = str5;
                                    }
                                    C140056gy c140056gy13 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    if (c140056gy13 != null && (str4 = c140056gy13.A0A) != null) {
                                        if (AbstractC18130li.A0V(str4, C2ZY.A03.toString(), false)) {
                                            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c7q5.A00)).ACl("message_sent_failed_no_retry", 794496540);
                                            interfaceC09250JqACl.A8c("logview_group_by", "message_sent_failed_no_retry");
                                            interfaceC09250JqACl.A8c("send_states", str4);
                                            interfaceC09250JqACl.A8a("message_list_size", iIntValue);
                                            interfaceC09250JqACl.A8c("message_types", string);
                                            interfaceC09250JqACl.A8c("last_message_send_state", str3);
                                            interfaceC09250JqACl.A8c("last_message_type", str6);
                                            interfaceC09250JqACl.report();
                                        }
                                        if (AbstractC18130li.A0V(str4, C2ZY.A04.toString(), false)) {
                                            InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) C273418w.A0D(c7q5.A00)).ACl("message_sent_failed_retry", 794496540);
                                            interfaceC09250JqACl2.A8c("logview_group_by", "message_sent_failed_retry");
                                            interfaceC09250JqACl2.A8c("send_states", str4);
                                            interfaceC09250JqACl2.A8a("message_list_size", iIntValue);
                                            interfaceC09250JqACl2.A8c("message_types", string);
                                            interfaceC09250JqACl2.A8c("last_message_send_state", str3);
                                            interfaceC09250JqACl2.A8c("last_message_type", str6);
                                            interfaceC09250JqACl2.report();
                                        }
                                    }
                                    C140056gy c140056gy14 = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                    if (c140056gy14 == null || (map = c140056gy14.A0J) == null || !map.containsKey("TombstoneMessage")) {
                                        return;
                                    }
                                    InterfaceC09250Jq interfaceC09250JqACl3 = ((C0NX) C273418w.A0D(c7q5.A00)).ACl("rendered_tombstone_message", 794494040);
                                    interfaceC09250JqACl3.A8a("message_list_size", iIntValue);
                                    interfaceC09250JqACl3.A8c("message_types", map.toString());
                                    interfaceC09250JqACl3.A8c("last_message_type", str6);
                                    interfaceC09250JqACl3.A8c("last_message_send_state", str3);
                                    interfaceC09250JqACl3.report();
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -332001352:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnReopen")) {
                                PRELoggingEvent pRELoggingEvent6 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent6, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA012 = A01(pRELoggingEvent6.A02);
                                C24750yX.A0C(threadPRETltvLoggerA012);
                                threadPRETltvLoggerA012.logEvent(pRELoggingEvent6);
                                if (threadPRETltvLoggerA012.threadLoggerType == EnumC141786kC.A04) {
                                    Boolean bool = (Boolean) c5yJ.A02().A00.get(Integer.valueOf(threadPRETltvLoggerA012.instanceKey));
                                    if (bool != null) {
                                        threadPRETltvLoggerA012.addMarkerAnnotate("is_cut_over_thread", bool.booleanValue());
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -71484466:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.ThreadItemOnClickStart")) {
                                ThreadItemOnClickStart threadItemOnClickStart = (ThreadItemOnClickStart) obj;
                                C24750yX.A0G(threadItemOnClickStart, 0);
                                if (threadItemOnClickStart.A00.A15()) {
                                    fbUserSession2 = c5yJ.A00;
                                    intentOpenThread2 = threadItemOnClickStart;
                                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319016549432174L)) {
                                        return;
                                    }
                                    enumC141786kC = EnumC141786kC.A04;
                                    intentOpenThread = intentOpenThread2;
                                    threadPRETltvLoggerA01 = A01(intentOpenThread.A02);
                                    C24750yX.A0C(threadPRETltvLoggerA01);
                                    if (!threadPRETltvLoggerA01.isLoggerActive(fbUserSession2)) {
                                        threadPRETltvLoggerA01.startLogging(fbUserSession2, enumC141786kC, ((PRELoggingEvent) intentOpenThread).A00);
                                        ((C166397px) c5yJ.A02.A00.get()).A00();
                                    }
                                    threadPRETltvLoggerA01.logEvent(intentOpenThread);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 333603930:
                            if (str.equals(C18M.A00(368))) {
                                MediaMessageOnRendered mediaMessageOnRendered = (MediaMessageOnRendered) obj;
                                C24750yX.A0G(mediaMessageOnRendered, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA006 = C5OY.A00(mediaMessageOnRendered.A02);
                                if (threadPRETltvLoggerA006 != null) {
                                    C126865yN c126865yNA02 = c5yJ.A02();
                                    String str7 = mediaMessageOnRendered.A00;
                                    C24750yX.A0G(str7, 0);
                                    Number number = (Number) c126865yNA02.A01.get(str7);
                                    if (number == null || (perfComponent = threadPRETltvLoggerA006.getPerfComponent(AbstractC10760Rg.A0V("image_render_", number.intValue()))) == null) {
                                        return;
                                    }
                                    perfComponent.A03(-1L);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 395915817:
                            if (str.equals(C18M.A00(358))) {
                                AIBotSuggestedPromptsRender aIBotSuggestedPromptsRender = (AIBotSuggestedPromptsRender) obj;
                                C24750yX.A0G(aIBotSuggestedPromptsRender, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA007 = C5OY.A00(aIBotSuggestedPromptsRender.A02);
                                if (threadPRETltvLoggerA007 == null) {
                                    return;
                                }
                                threadPRETltvLoggerA007.logEventWithIndex(aIBotSuggestedPromptsRender);
                                threadPRETltvLoggerA007.addMarkerAnnotate("num_suggested_prompts", Integer.valueOf(aIBotSuggestedPromptsRender.A00));
                                str2 = "suggested_prompts/render";
                                pRELoggingEvent = aIBotSuggestedPromptsRender;
                                threadPRETltvLogger = threadPRETltvLoggerA007;
                                perfComponent2 = threadPRETltvLogger.getPerfComponent(str2);
                                pRELoggingEvent2 = pRELoggingEvent;
                                threadPRETltvLogger2 = threadPRETltvLogger;
                                if (perfComponent2 != null) {
                                }
                            }
                            throw C18P.A0c(str);
                        case 770893566:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn")) {
                                PRELoggingEvent pRELoggingEvent7 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent7, 0);
                                int i3 = pRELoggingEvent7.A02;
                                ThreadPRETltvLogger threadPRETltvLoggerA008 = C5OY.A00(i3);
                                if (threadPRETltvLoggerA008 != null) {
                                    c5yJ.A09(pRELoggingEvent7);
                                    threadPRETltvLoggerA008.addMarkerAnnotate("is_reuse", true);
                                    threadPRETltvLoggerA008.addMarkerPoint("message_list_frame_drawn", pRELoggingEvent7.A00);
                                    threadPRETltvLoggerA008.addMarkerAnnotate("group_size", Integer.valueOf(C18P.A03((Number) AbstractC93744aC.A0h(AbstractC126845yL.A00, i3))));
                                    C166267pk c166267pk3 = threadPRETltvLoggerA008.threadView;
                                    if (c166267pk3 == null || (abstractC187568s06 = (AbstractC187568s0) c166267pk3.A07.getValue()) == null) {
                                        return;
                                    }
                                    abstractC187568s06.A04(pRELoggingEvent7.A00, c5yJ.A0A.get("selective_sync_remediation") != null ? c5yJ.A0C(threadPRETltvLoggerA008) : true);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 868971073:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart")) {
                                PRELoggingEvent pRELoggingEvent8 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent8, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA009 = C5OY.A00(pRELoggingEvent8.A02);
                                if (threadPRETltvLoggerA009 != null) {
                                    C166267pk c166267pk4 = threadPRETltvLoggerA009.threadView;
                                    if (c166267pk4 != null && (abstractC187568s07 = (AbstractC187568s0) c166267pk4.A07.getValue()) != null) {
                                        abstractC187568s07.A02(pRELoggingEvent8.A00);
                                    }
                                    int iOrdinal = threadPRETltvLoggerA009.threadLoggerType.ordinal();
                                    if ((iOrdinal == 1 || iOrdinal == 0) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317410237231611L)) {
                                        A04(c5yJ, pRELoggingEvent8, threadPRETltvLoggerA009);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 964061864:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.IntentOpenThread")) {
                                IntentOpenThread intentOpenThread3 = (IntentOpenThread) obj;
                                C24750yX.A0G(intentOpenThread3, 0);
                                fbUserSession2 = c5yJ.A00;
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323994416206944L)) {
                                    ThreadKey threadKey = intentOpenThread3.A00;
                                    intentOpenThread2 = intentOpenThread3;
                                    if (threadKey.A15()) {
                                        enumC141786kC = EnumC141786kC.A04;
                                        intentOpenThread = intentOpenThread2;
                                    } else if (threadKey.A1R()) {
                                        if (!c5yJ.A09.A07(threadKey)) {
                                            return;
                                        }
                                        enumC141786kC = EnumC141786kC.A0G;
                                        intentOpenThread = intentOpenThread3;
                                    } else if (threadKey.A17()) {
                                        enumC141786kC = EnumC141786kC.A0E;
                                        intentOpenThread = intentOpenThread3;
                                    } else if (threadKey.A13()) {
                                        enumC141786kC = EnumC141786kC.A02;
                                        intentOpenThread = intentOpenThread3;
                                    } else {
                                        if (!threadKey.A14()) {
                                            return;
                                        }
                                        enumC141786kC = EnumC141786kC.A0F;
                                        intentOpenThread = intentOpenThread3;
                                    }
                                    threadPRETltvLoggerA01 = A01(intentOpenThread.A02);
                                    C24750yX.A0C(threadPRETltvLoggerA01);
                                    if (!threadPRETltvLoggerA01.isLoggerActive(fbUserSession2)) {
                                    }
                                    threadPRETltvLoggerA01.logEvent(intentOpenThread);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1011969682:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadview.ReportThreadViewOpen")) {
                                ReportThreadViewOpen reportThreadViewOpen = (ReportThreadViewOpen) obj;
                                C24750yX.A0G(reportThreadViewOpen, 0);
                                int i4 = reportThreadViewOpen.A02;
                                ThreadPRETltvLogger threadPRETltvLoggerA0010 = C5OY.A00(i4);
                                if (threadPRETltvLoggerA0010 == null || !c5yJ.A0B(threadPRETltvLoggerA0010) || (threadPRETltvLoggerA00 = C5OY.A00(i4)) == null || (c140056gy = reportThreadViewOpen.A01) == null || c140056gy.A00 == null) {
                                    return;
                                }
                                C8WE c8we = (C8WE) AbstractC272018e.A05(66036);
                                final AbstractC187568s0 abstractC187568s0AttachComponentIgnoringTimestamp = threadPRETltvLoggerA00.attachComponentIgnoringTimestamp("selective_sync_remediation", true);
                                abstractC187568s0AttachComponentIgnoringTimestamp.A02(((PRELoggingEvent) reportThreadViewOpen).A00);
                                c5yJ.A0A.put(abstractC187568s0AttachComponentIgnoringTimestamp.A04, abstractC187568s0AttachComponentIgnoringTimestamp);
                                c8we.A00(c5yJ.A00, new E7G() { // from class: X.8WG
                                    @Override // p000X.E7G
                                    public void Bwd(int i5) {
                                        AbstractC187568s0 abstractC187568s010;
                                        String str8;
                                        ThreadPRETltvLogger threadPRETltvLogger3 = threadPRETltvLoggerA00;
                                        C166267pk c166267pk5 = threadPRETltvLogger3.threadView;
                                        Integer num3 = null;
                                        if (c166267pk5 != null) {
                                            abstractC187568s010 = (AbstractC187568s0) c166267pk5.A07.getValue();
                                            if (abstractC187568s010 != null) {
                                                num3 = abstractC187568s010.A00;
                                            }
                                        } else {
                                            abstractC187568s010 = null;
                                        }
                                        if (i5 == 2) {
                                            if (num3 == C0RG.A0N || num3 == C0RG.A0Y) {
                                                abstractC187568s010.A05(AwakeTimeSinceBootClock.INSTANCE.now(), true, false);
                                            }
                                            str8 = "SKIPPED";
                                        } else {
                                            str8 = i5 != 1 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "COMPLETED";
                                        }
                                        threadPRETltvLogger3.addMarkerAnnotate("tpq_status", str8);
                                        abstractC187568s0AttachComponentIgnoringTimestamp.A03(-1L);
                                    }
                                }, reportThreadViewOpen.A00, ((PRELoggingEvent) reportThreadViewOpen).A00);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1228859152:
                            if (str.equals(C18M.A00(353))) {
                                PRELoggingEvent pRELoggingEvent9 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent9, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA0011 = C5OY.A00(pRELoggingEvent9.A02);
                                if (threadPRETltvLoggerA0011 != null) {
                                    c5yJ.A09(pRELoggingEvent9);
                                    threadPRETltvLoggerA0011.addMarkerAnnotate("rendered_view", "NUX");
                                    C166267pk c166267pk5 = threadPRETltvLoggerA0011.threadView;
                                    if (c166267pk5 == null || (abstractC187568s08 = (AbstractC187568s0) c166267pk5.A07.getValue()) == null) {
                                        return;
                                    }
                                    abstractC187568s08.A04(pRELoggingEvent9.A00, true);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1828473310:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.IsCutOverThread")) {
                                IsCutOverThread isCutOverThread = (IsCutOverThread) obj;
                                C24750yX.A0G(isCutOverThread, 0);
                                int i5 = isCutOverThread.A02;
                                ThreadPRETltvLogger threadPRETltvLoggerA0012 = C5OY.A00(i5);
                                if (threadPRETltvLoggerA0012 != null) {
                                    threadPRETltvLoggerA0012.addMarkerAnnotate("is_cut_over_thread", isCutOverThread.A00);
                                }
                                C126865yN c126865yNA022 = c5yJ.A02();
                                boolean z3 = isCutOverThread.A00;
                                LinkedHashMap linkedHashMap = c126865yNA022.A00;
                                if (linkedHashMap.size() >= 10) {
                                    Set setKeySet = linkedHashMap.keySet();
                                    C24750yX.A0C(setKeySet);
                                    linkedHashMap.remove(AbstractC12100Xa.A0N(setKeySet));
                                }
                                linkedHashMap.put(Integer.valueOf(i5), Boolean.valueOf(z3));
                                return;
                            }
                            throw C18P.A0c(str);
                        case 2119743002:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnContentShown")) {
                                PRELoggingEvent pRELoggingEvent10 = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent10, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA0013 = C5OY.A00(pRELoggingEvent10.A02);
                                if (threadPRETltvLoggerA0013 == null) {
                                    return;
                                }
                                perfComponent2 = (AbstractC187568s0) c5yJ.A0A.get("chat_head_on_content_shown");
                                pRELoggingEvent2 = pRELoggingEvent10;
                                threadPRETltvLogger2 = threadPRETltvLoggerA0013;
                                if (perfComponent2 != null) {
                                }
                            }
                            throw C18P.A0c(str);
                        default:
                            A08(c5yJ, obj, str, i2);
                            return;
                    }
                }

                public static void A08(C5yJ c5yJ, Object obj, String str, int i2) {
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    switch (i2) {
                        case -1468682566:
                            if (str.equals(C18M.A00(362))) {
                                return;
                            }
                            break;
                        case -169252521:
                            if (str.equals(C18M.A00(354))) {
                                PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) obj;
                                C24750yX.A0G(pRELoggingEvent, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA00 = C5OY.A00(pRELoggingEvent.A02);
                                if (threadPRETltvLoggerA00 != null) {
                                    c5yJ.A09(pRELoggingEvent);
                                    threadPRETltvLoggerA00.addMarkerAnnotate("is_nux_impression", true);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 628697229:
                            if (str.equals(C18M.A00(1133))) {
                                BubblesToggleThread bubblesToggleThread = (BubblesToggleThread) obj;
                                C24750yX.A0G(bubblesToggleThread, 0);
                                FbUserSession fbUserSession2 = c5yJ.A00;
                                if (C18N.A1X(C1CO.A08(), 36323350171177132L)) {
                                    A0A((short) 615);
                                    int i3 = bubblesToggleThread.A02;
                                    ThreadPRETltvLogger threadPRETltvLoggerA01 = A01(i3);
                                    C24750yX.A0C(threadPRETltvLoggerA01);
                                    threadPRETltvLoggerA01.startLogging(fbUserSession2, EnumC141786kC.A0A, ((PRELoggingEvent) bubblesToggleThread).A00);
                                    ((C166397px) c5yJ.A02.A00.get()).A00();
                                    C140056gy c140056gy = ((PRELoggingEvent) bubblesToggleThread).A01;
                                    if (c140056gy != null) {
                                        str4 = c140056gy.A09;
                                        str5 = c140056gy.A0C;
                                    } else {
                                        str4 = null;
                                        str5 = null;
                                    }
                                    String str6 = bubblesToggleThread.A01;
                                    Boolean boolValueOf = c140056gy != null ? Boolean.valueOf(c140056gy.A0K) : null;
                                    ((MessagingPerformanceLogger) C273418w.A0D(c5yJ.A05)).A0P(threadPRETltvLoggerA01.getQplIdentifier(), i3);
                                    threadPRETltvLoggerA01.addMarkerAnnotate("navigation_source", str4);
                                    threadPRETltvLoggerA01.addMarkerAnnotate("thread_type", str5);
                                    threadPRETltvLoggerA01.addMarkerAnnotate("flow_type", str6);
                                    if (C18O.A1Y(boolValueOf, true)) {
                                        threadPRETltvLoggerA01.addMarkerAnnotate("THREAD_VIEW_IMPL", "STAX");
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1593363950:
                            if (str.equals(C18M.A00(359))) {
                                ChatHeadToggleThread chatHeadToggleThread = (ChatHeadToggleThread) obj;
                                C24750yX.A0G(chatHeadToggleThread, 0);
                                A0A((short) 615);
                                int i4 = ((PRELoggingEvent) chatHeadToggleThread).A02;
                                ThreadPRETltvLogger threadPRETltvLoggerA012 = A01(i4);
                                C24750yX.A0C(threadPRETltvLoggerA012);
                                threadPRETltvLoggerA012.startLogging(c5yJ.A00, chatHeadToggleThread.A02 ? EnumC141786kC.A05 : EnumC141786kC.A0D, ((PRELoggingEvent) chatHeadToggleThread).A00);
                                threadPRETltvLoggerA012.addMarkerAnnotate("mqtt_connection_state", ((C27U) c5yJ.A07.A00.get()).A01().toString());
                                threadPRETltvLoggerA012.addMarkerAnnotate("chatd_connection_state", ((C31461Sv) c5yJ.A06.A00.get()).A03());
                                threadPRETltvLoggerA012.addMarkerAnnotate("is_network_connected", ((FbNetworkManager) c5yJ.A04.A00.get()).A0R());
                                ((C166397px) c5yJ.A02.A00.get()).A00();
                                C140056gy c140056gy2 = ((PRELoggingEvent) chatHeadToggleThread).A01;
                                if (c140056gy2 != null) {
                                    str2 = c140056gy2.A09;
                                    str3 = c140056gy2.A0C;
                                } else {
                                    str2 = null;
                                    str3 = null;
                                }
                                String str7 = chatHeadToggleThread.A01;
                                String str8 = chatHeadToggleThread.A00;
                                Boolean boolValueOf2 = c140056gy2 != null ? Boolean.valueOf(c140056gy2.A0K) : null;
                                ((MessagingPerformanceLogger) C273418w.A0D(c5yJ.A05)).A0P(threadPRETltvLoggerA012.getQplIdentifier(), i4);
                                threadPRETltvLoggerA012.addMarkerAnnotate("navigation_source", str2);
                                threadPRETltvLoggerA012.addMarkerAnnotate("thread_type", str3);
                                threadPRETltvLoggerA012.addMarkerAnnotate("flow_type", str7);
                                if (str8 != null) {
                                    threadPRETltvLoggerA012.addMarkerAnnotate("ch_class_preloading_state", str8);
                                }
                                if (C18O.A1Y(boolValueOf2, true)) {
                                    threadPRETltvLoggerA012.addMarkerAnnotate("THREAD_VIEW_IMPL", "STAX");
                                }
                                c5yJ.A02().A0A.set(str7);
                                return;
                            }
                            break;
                    }
                    throw C18P.A0c(str);
                }

                private final void A09(PRELoggingEvent pRELoggingEvent) {
                    ThreadPRETltvLogger threadPRETltvLoggerA00 = C5OY.A00(pRELoggingEvent.A02);
                    if (threadPRETltvLoggerA00 != null) {
                        threadPRETltvLoggerA00.logEvent(pRELoggingEvent);
                    }
                }

                @NeverInline
                public static final void A0A(short s) {
                    Collection collectionValues = C90744Li.A00.A00.values();
                    C24750yX.A0C(collectionValues);
                    Iterator it = AbstractC12100Xa.A0m(collectionValues).iterator();
                    while (it.hasNext()) {
                        ((AbstractC187558rz) it.next()).loggingEndedWithAction(s, -1L);
                    }
                }

                private final boolean A0B(ThreadPRETltvLogger threadPRETltvLogger) {
                    EnumC141786kC enumC141786kC = threadPRETltvLogger.threadLoggerType;
                    if (enumC141786kC != EnumC141786kC.A0E) {
                        return enumC141786kC == EnumC141786kC.A0C && ((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) this.A03.A00.get())).Ac4(36318990783494965L);
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private final boolean A0C(ThreadPRETltvLogger threadPRETltvLogger) {
                    if (!((FbNetworkManager) this.A04.A00.get()).A0R() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323994416338017L)) {
                        threadPRETltvLogger.addMarkerAnnotate("is_offline", true);
                        return true;
                    }
                    FbUserSession fbUserSession2 = this.A00;
                    boolean isMessageListContentFresh = threadPRETltvLogger.getIsMessageListContentFresh(fbUserSession2);
                    AbstractC187568s0 abstractC187568s0 = (AbstractC187568s0) this.A0A.get("selective_sync_remediation");
                    if (A0B(threadPRETltvLogger) && abstractC187568s0 != null) {
                        if (isMessageListContentFresh) {
                            isMessageListContentFresh = true;
                            if (abstractC187568s0.A00 != C0RG.A0C) {
                                isMessageListContentFresh = false;
                            }
                        }
                    }
                    AbstractC187568s0 perfComponent = threadPRETltvLogger.getPerfComponent("cutover_message_copy");
                    if (perfComponent != null) {
                        isMessageListContentFresh = isMessageListContentFresh && A0D(perfComponent);
                    }
                    if (threadPRETltvLogger.threadLoggerType == EnumC141786kC.A04) {
                        threadPRETltvLogger.addMarkerAnnotate("is_act_content_fresh", threadPRETltvLogger.getIsMessageListContentFresh(fbUserSession2));
                    }
                    return isMessageListContentFresh;
                }

                private final boolean A0D(AbstractC187568s0 abstractC187568s0) {
                    if (abstractC187568s0.A00 == C0RG.A0C) {
                        return true;
                    }
                    Map map = (Map) A02().A0B.get();
                    int i2 = A02().A08.get();
                    if (map == null || i2 == 0) {
                        return false;
                    }
                    return (i2 == 2 && map.containsKey(C6EY.A00(C0RG.A07)) && map.containsKey(C6EY.A00(C0RG.A00))) ? false : true;
                }

                /* JADX WARN: Removed duplicated region for block: B:144:0x0365  */
                /* JADX WARN: Removed duplicated region for block: B:152:0x038c  */
                @Override // p000X.InterfaceC30531Og
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    String strA00;
                    String str2;
                    AbstractC187568s0 abstractC187568s0;
                    String str3;
                    PRELoggingEvent pRELoggingEvent;
                    ThreadPRETltvLogger threadPRETltvLoggerA00;
                    String str4;
                    String strA002;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    int iHashCode = str.hashCode();
                    switch (iHashCode) {
                        case -2136722842:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewEnd";
                            if (str.equals(strA00)) {
                                PRELoggingEvent pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent2, 0);
                                A09(pRELoggingEvent2);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -2093131535:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1981380382:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1973021420:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1913372805:
                            str2 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart";
                            if (str.equals(str2)) {
                                PRELoggingEvent pRELoggingEvent3 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent3, 0);
                                A09(pRELoggingEvent3);
                                A02().A03.set(true);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1888710551:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1705960505:
                            if (str.equals(C18M.A00(361))) {
                                OpenGroupThread openGroupThread = (OpenGroupThread) interfaceC872644c;
                                C24750yX.A0G(openGroupThread, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA01 = A01(openGroupThread.A02);
                                C24750yX.A0C(threadPRETltvLoggerA01);
                                threadPRETltvLoggerA01.addMarkerAnnotate("thread_fbid", Long.valueOf(openGroupThread.A00));
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1592389511:
                            strA00 = C18M.A00(171);
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1536690725:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause")) {
                                pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent, 0);
                                threadPRETltvLoggerA00 = C5OY.A00(pRELoggingEvent.A02);
                                if (threadPRETltvLoggerA00 != null) {
                                    str4 = "end_reason";
                                    strA002 = "threadview_on_pause";
                                    threadPRETltvLoggerA00.addMarkerAnnotate(str4, strA002);
                                    threadPRETltvLoggerA00.loggingCancelled(pRELoggingEvent.A00);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1443385874:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1441601800:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1422926167:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1383008716:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1343162400:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewLayoutEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1270560979:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadSubscribeEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1246153690:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1225279948:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadSubscribeStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1224616385:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -1189323231:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.CutoverMigrationState")) {
                                throw new NullPointerException("getInstanceKey");
                            }
                            throw C18P.A0c(str);
                        case -941190299:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -919174066:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -835645467:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -709776627:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -630360330:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.CallScreenOpenThread")) {
                                CallScreenOpenThread callScreenOpenThread = (CallScreenOpenThread) interfaceC872644c;
                                C24750yX.A0G(callScreenOpenThread, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA012 = A01(((PRELoggingEvent) callScreenOpenThread).A02);
                                C24750yX.A0C(threadPRETltvLoggerA012);
                                FbUserSession fbUserSession2 = this.A00;
                                if (!threadPRETltvLoggerA012.isLoggerActive(fbUserSession2)) {
                                    threadPRETltvLoggerA012.startLogging(fbUserSession2, EnumC141786kC.A04, ((PRELoggingEvent) callScreenOpenThread).A00);
                                    ((C166397px) this.A02.A00.get()).A00();
                                }
                                threadPRETltvLoggerA012.logEvent(callScreenOpenThread);
                                threadPRETltvLoggerA012.addMarkerAnnotate("navigation_source", EnumC28021Bz.A24.toString());
                                threadPRETltvLoggerA012.addMarkerAnnotate("message_list_parallel_fetch_enabled", false);
                                threadPRETltvLoggerA012.addMarkerAnnotate("rtc_other_stack_top_activities", String.valueOf(callScreenOpenThread.A03));
                                threadPRETltvLoggerA012.addMarkerAnnotate("rtc_incall_state", Integer.valueOf(callScreenOpenThread.A01));
                                threadPRETltvLoggerA012.addMarkerAnnotate("rtc_call_state", Integer.valueOf(callScreenOpenThread.A00));
                                return;
                            }
                            throw C18P.A0c(str);
                        case -612883997:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -557892758:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -554751781:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -527408030:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptStart")) {
                                PRELoggingEvent pRELoggingEvent4 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent4, 0);
                                A09(pRELoggingEvent4);
                                A02().A06.incrementAndGet();
                                return;
                            }
                            throw C18P.A0c(str);
                        case -383174867:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -324018593:
                            str2 = "com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationStart";
                            if (str.equals(str2)) {
                            }
                            throw C18P.A0c(str);
                        case -275446102:
                            if (str.equals(C18M.A00(355))) {
                                pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent, 0);
                                threadPRETltvLoggerA00 = C5OY.A00(pRELoggingEvent.A02);
                                if (threadPRETltvLoggerA00 != null) {
                                    str4 = "end_reason";
                                    strA002 = "on_swipe_down_null_state";
                                    threadPRETltvLoggerA00.addMarkerAnnotate(str4, strA002);
                                    threadPRETltvLoggerA00.loggingCancelled(pRELoggingEvent.A00);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -271143281:
                            A06(this, interfaceC872644c, str);
                            return;
                        case -268244153:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadItemOnClickEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -51514161:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case -22198074:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 41279112:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 43917457:
                            if (str.equals(C18M.A00(81))) {
                                pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent, 0);
                                threadPRETltvLoggerA00 = C5OY.A00(pRELoggingEvent.A02);
                                if (threadPRETltvLoggerA00 != null) {
                                    str4 = "end_reason";
                                    strA002 = C18M.A00(2174);
                                    threadPRETltvLoggerA00.addMarkerAnnotate(str4, strA002);
                                    threadPRETltvLoggerA00.loggingCancelled(pRELoggingEvent.A00);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 62788307:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeEnd")) {
                                PRELoggingEvent pRELoggingEvent5 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent5, 0);
                                A09(pRELoggingEvent5);
                                ThreadPRETltvLogger threadPRETltvLoggerA002 = C5OY.A00(pRELoggingEvent5.A02);
                                if ((threadPRETltvLoggerA002 != null ? threadPRETltvLoggerA002.threadLoggerType : null) == EnumC141786kC.A05) {
                                    if (A02().A03.get()) {
                                        threadPRETltvLoggerA002.addMarkerAnnotate("expand_type", "cold");
                                    } else {
                                        threadPRETltvLoggerA002.addMarkerAnnotate("expand_type", "warm");
                                        C166267pk c166267pk = threadPRETltvLoggerA002.threadView;
                                        if (c166267pk != null && (abstractC187568s0 = (AbstractC187568s0) c166267pk.A07.getValue()) != null) {
                                            abstractC187568s0.A04(pRELoggingEvent5.A00, true);
                                        }
                                    }
                                }
                                A02().A03.set(false);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 193720501:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 223129690:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 280680734:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 339634061:
                            strA00 = C18M.A00(357);
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 421545796:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 432265134:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 464453144:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 698439014:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadTranslationEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 755288301:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 800864145:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadSubscribeEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 817570324:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 844406168:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadSubscribeStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 865887131:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.CallScreenPictureInPictureEnter")) {
                                CallScreenPictureInPictureEnter callScreenPictureInPictureEnter = (CallScreenPictureInPictureEnter) interfaceC872644c;
                                C24750yX.A0G(callScreenPictureInPictureEnter, 0);
                                ThreadPRETltvLogger threadPRETltvLoggerA013 = A01(callScreenPictureInPictureEnter.A02);
                                C24750yX.A0C(threadPRETltvLoggerA013);
                                threadPRETltvLoggerA013.addMarkerAnnotate("is_in_rtc_pip", callScreenPictureInPictureEnter.A00);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1000896977:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1027629775:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1151444898:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadStart")) {
                                throw new NullPointerException("getInstanceKey");
                            }
                            throw C18P.A0c(str);
                        case 1160030882:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1197015471:
                            if (str.equals(C18M.A00(369))) {
                                A0A((short) 12);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1198103085:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadTranslationStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1287585575:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataEnd")) {
                                MailboxRequestDataEnd mailboxRequestDataEnd = (MailboxRequestDataEnd) interfaceC872644c;
                                C24750yX.A0G(mailboxRequestDataEnd, 0);
                                int i2 = mailboxRequestDataEnd.A02;
                                int i3 = mailboxRequestDataEnd.A00;
                                Integer numValueOf = Integer.valueOf(i2);
                                Integer numValueOf2 = Integer.valueOf(i3);
                                AbstractC126845yL.A00.put(numValueOf, numValueOf2);
                                A09(mailboxRequestDataEnd);
                                ThreadPRETltvLogger threadPRETltvLoggerA003 = C5OY.A00(i2);
                                if (threadPRETltvLoggerA003 != null) {
                                    int i4 = mailboxRequestDataEnd.A01;
                                    Integer numValueOf3 = Integer.valueOf(i4);
                                    threadPRETltvLoggerA003.addMarkerAnnotate("num_messages_from_source", numValueOf3);
                                    threadPRETltvLoggerA003.addMarkerAnnotate("group_size", numValueOf2);
                                    C7q5 c7q5 = (C7q5) this.A08.A00.get();
                                    if (numValueOf3 == null) {
                                        str3 = "null_message_list_query_result_set";
                                    } else if (i4 == 0) {
                                        str3 = "empty_message_list_query_result_set";
                                    } else if (i4 > 200) {
                                        str3 = "large_message_list_query_result_set";
                                    }
                                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) c7q5.A00.A00.get()).ACl(str3, 794499697);
                                    if (interfaceC09250JqACl.isSampled()) {
                                        interfaceC09250JqACl.A8c("logview_group_by", str3);
                                        interfaceC09250JqACl.report();
                                    }
                                }
                                A02().A07.set(mailboxRequestDataEnd.A01);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1391692939:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1450094357:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1767330924:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1846147782:
                            strA00 = C18M.A00(356);
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1922813450:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 1937595917:
                            strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedEnd";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 2018438834:
                            strA00 = C18M.A00(170);
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 2019198503:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewLayoutStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 2031241555:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.MessagesRenderComplete";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        case 2047607638:
                            strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart";
                            if (str.equals(strA00)) {
                            }
                            throw C18P.A0c(str);
                        default:
                            A07(this, interfaceC872644c, str, iHashCode);
                            return;
                    }
                }
            };
        } else if (i == 1) {
            final FbUserSession fbUserSession2 = this.A02.A00;
            c23r = new InterfaceC30531Og(fbUserSession2) { // from class: X.6ij
                public final FbUserSession A00;
                public final C273418w A01;
                public final C273418w A02;
                public final C273418w A03;
                public final C273418w A04;
                public final C273418w A05;
                public final C273418w A06;
                public final C273418w A07;
                public final C273418w A08;
                public final HashSet A09;
                public final List A0A;

                {
                    this.A00 = fbUserSession2;
                    C273418w c273418wA00 = C273518x.A00(67600);
                    this.A06 = c273418wA00;
                    this.A08 = C273518x.A00(67602);
                    this.A02 = C273518x.A00(67199);
                    this.A04 = C273518x.A00(67201);
                    this.A03 = C273518x.A00(67200);
                    this.A07 = C273518x.A00(68510);
                    this.A0A = AbstractC16250gj.A1H((AbstractC63092tJ) c273418wA00.A00.get(), (AbstractC63092tJ) this.A08.A00.get(), (AbstractC63092tJ) this.A02.A00.get(), (AbstractC63092tJ) this.A03.A00.get(), (AbstractC63092tJ) this.A04.A00.get(), (AbstractC63092tJ) this.A07.A00.get());
                    this.A05 = C273518x.A00(67820);
                    this.A01 = C273518x.A00(66918);
                    this.A09 = new HashSet();
                }

                public static final boolean A00(String str) {
                    InterfaceC90164Io interfaceC90164IoA08;
                    long j;
                    if (C24750yX.areEqual(str, C2M9.A09.toString())) {
                        interfaceC90164IoA08 = C1CO.A08();
                        j = 36319579190476244L;
                    } else {
                        if (!C24750yX.areEqual(str, C2M9.A05.toString())) {
                            return C24750yX.areEqual(str, C2M9.A0M.toString()) || C24750yX.areEqual(str, C2M9.A0D.toString()) || C24750yX.areEqual(str, C2M9.A0H.toString()) || C24750yX.areEqual(str, C2M9.A02.toString()) || C24750yX.areEqual(str, C2M9.A01.toString());
                        }
                        interfaceC90164IoA08 = C1CO.A08();
                        j = 36319579190541781L;
                    }
                    return C18N.A1X(interfaceC90164IoA08, j);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // p000X.InterfaceC30531Og
                public void BUn(InterfaceC872644c interfaceC872644c, String str) throws ClassNotFoundException {
                    FbUserSession fbUserSession3;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    switch (str.hashCode()) {
                        case -2138249377:
                            if (str.equals("com.facebook.messaging.analytics.perf.events.events.ShowThread")) {
                                ShowThread showThread = (ShowThread) interfaceC872644c;
                                C24750yX.A0G(showThread, 0);
                                ThreadViewParams threadViewParams = showThread.A00;
                                ThreadKey threadKey = threadViewParams.A08;
                                C2M9 c2m9 = threadKey.A06;
                                String strName = threadViewParams.A0E.name();
                                AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A02.A00.get();
                                FbUserSession fbUserSession4 = this.A00;
                                long j = ((PRELoggingEvent) showThread).A00;
                                C24750yX.A0G(strName, 3);
                                boolean zA17 = threadKey.A17();
                                int i2 = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                                if (zA17) {
                                    i2 = 1;
                                }
                                abstractC63092tJ.A0A(i2);
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                abstractC63092tJ.A0W("on_show_thread", timeUnit, j);
                                String string = threadKey.A06.toString();
                                abstractC63092tJ.A0V("thread_type", string);
                                abstractC63092tJ.A0V(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                AbstractC63092tJ abstractC63092tJ2 = (AbstractC63092tJ) this.A06.A00.get();
                                abstractC63092tJ2.A0W("on_show_thread", timeUnit, ((PRELoggingEvent) showThread).A00);
                                abstractC63092tJ2.A0V("thread_type", string);
                                abstractC63092tJ2.A0V(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                C1WP c1wp = (C1WP) this.A03.A00.get();
                                long j2 = ((PRELoggingEvent) showThread).A00;
                                String strName2 = c2m9.name();
                                String str2 = strName2;
                                if (c1wp.A0b()) {
                                    if (C24750yX.areEqual(strName2, C2M9.A09.toString())) {
                                        c1wp.A0A(1);
                                    } else {
                                        c1wp.A0A(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                                    }
                                    c1wp.A0W("on_show_thread", timeUnit, j2);
                                    if (strName2 == null) {
                                        str2 = "";
                                    }
                                    c1wp.A0V("thread_type", str2);
                                    c1wp.A0V(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                    c1wp.A01 = true;
                                }
                                C1WQ c1wq = (C1WQ) this.A07.A00.get();
                                long j3 = ((PRELoggingEvent) showThread).A00;
                                String str3 = strName2;
                                if (c1wq.A0b()) {
                                    c1wq.A0W("on_show_thread", timeUnit, j3);
                                    if (strName2 == null) {
                                        str3 = "";
                                    }
                                    c1wq.A0V("thread_type", str3);
                                    c1wq.A0V(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                    c1wq.A00 = true;
                                }
                                AbstractC63092tJ abstractC63092tJ3 = (AbstractC63092tJ) this.A04.A00.get();
                                long j4 = ((PRELoggingEvent) showThread).A00;
                                String str4 = strName2;
                                if (abstractC63092tJ3.A0b()) {
                                    abstractC63092tJ3.A0W("on_show_thread", timeUnit, j4);
                                    if (strName2 == null) {
                                        str4 = "";
                                    }
                                    abstractC63092tJ3.A0V("thread_type", str4);
                                    abstractC63092tJ3.A0V(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                }
                                ((C1WL) this.A05.A00.get()).A00(fbUserSession4, "thread_view_drawn");
                                ((MessagingPerformanceLogger) this.A01.A00.get()).A0n("inbox_ttrc_drop", "thread_view_drawn");
                                AbstractC63092tJ abstractC63092tJ4 = (AbstractC63092tJ) this.A08.A00.get();
                                long j5 = ((PRELoggingEvent) showThread).A00;
                                if (abstractC63092tJ4.A0b()) {
                                    abstractC63092tJ4.A0W("on_show_thread", timeUnit, j5);
                                    if (strName2 == null) {
                                        strName2 = "";
                                    }
                                    abstractC63092tJ4.A0V("thread_type", strName2);
                                    abstractC63092tJ4.A0V(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1913372805:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart")) {
                                PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent, 0);
                                Iterator it = this.A0A.iterator();
                                while (it.hasNext()) {
                                    ((AbstractC63092tJ) it.next()).A0W("thread_view_on_fragment_create_start", TimeUnit.MILLISECONDS, pRELoggingEvent.A00);
                                }
                                fbUserSession3 = this.A00;
                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322993690070699L)) {
                                    return;
                                }
                            }
                            throw C18P.A0c(str);
                        case -1536690725:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause")) {
                                PRELoggingEvent pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent2, 0);
                                Iterator it2 = this.A0A.iterator();
                                while (it2.hasNext()) {
                                    ((AbstractC63092tJ) it2.next()).A0R("on_pause", pRELoggingEvent2.A00);
                                }
                                this.A09.add(Integer.valueOf(pRELoggingEvent2.A02));
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1383008716:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd")) {
                                PRELoggingEvent pRELoggingEvent3 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent3, 0);
                                Iterator it3 = this.A0A.iterator();
                                while (it3.hasNext()) {
                                    ((AbstractC63092tJ) it3.next()).A0W("thread_view_on_fragment_create_end", TimeUnit.MILLISECONDS, pRELoggingEvent3.A00);
                                }
                                this.A09.remove(Integer.valueOf(pRELoggingEvent3.A02));
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1224616385:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewEnd")) {
                                PRELoggingEvent pRELoggingEvent4 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent4, 0);
                                Iterator it4 = this.A0A.iterator();
                                while (it4.hasNext()) {
                                    ((AbstractC63092tJ) it4.next()).A0W("thread_view_on_create_view_end", TimeUnit.MILLISECONDS, pRELoggingEvent4.A00);
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -842643712:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered")) {
                                MessageListOnDataRendered messageListOnDataRendered = (MessageListOnDataRendered) interfaceC872644c;
                                C24750yX.A0G(messageListOnDataRendered, 0);
                                ((C1WL) this.A05.A00.get()).A00(this.A00, "thread_view_drawn");
                                C140056gy c140056gy = ((PRELoggingEvent) messageListOnDataRendered).A01;
                                String str5 = c140056gy != null ? c140056gy.A0C : null;
                                if (!A00(str5)) {
                                    Iterator it5 = this.A0A.iterator();
                                    while (it5.hasNext()) {
                                        ((AbstractC63092tJ) it5.next()).A0W("message_list_on_data_render", TimeUnit.MILLISECONDS, ((PRELoggingEvent) messageListOnDataRendered).A00);
                                    }
                                    return;
                                }
                                boolean z = (C24750yX.areEqual(str5, C2M9.A09.toString()) || C24750yX.areEqual(str5, C2M9.A05.toString())) ? messageListOnDataRendered.A01 : true;
                                C31601Vo c31601Vo = (C31601Vo) this.A02.A00.get();
                                long j6 = ((PRELoggingEvent) messageListOnDataRendered).A00;
                                Boolean bool = messageListOnDataRendered.A00;
                                c31601Vo.A0d(((PRELoggingEvent) messageListOnDataRendered).A01, j6, C24750yX.areEqual(bool, true), z);
                                ((C31621Vq) this.A06.A00.get()).A0d(((PRELoggingEvent) messageListOnDataRendered).A01, ((PRELoggingEvent) messageListOnDataRendered).A00, C24750yX.areEqual(bool, true), z);
                                ((C1WP) this.A03.A00.get()).A0d(((PRELoggingEvent) messageListOnDataRendered).A01, ((PRELoggingEvent) messageListOnDataRendered).A00, C24750yX.areEqual(bool, true), z);
                                ((C1WQ) this.A07.A00.get()).A0d(((PRELoggingEvent) messageListOnDataRendered).A01, ((PRELoggingEvent) messageListOnDataRendered).A00, C24750yX.areEqual(bool, true), z);
                                ((C1WR) this.A04.A00.get()).A0d(((PRELoggingEvent) messageListOnDataRendered).A01, ((PRELoggingEvent) messageListOnDataRendered).A00, C24750yX.areEqual(bool, true), z);
                                ((C1287964y) this.A08.A00.get()).A0d(((PRELoggingEvent) messageListOnDataRendered).A01, ((PRELoggingEvent) messageListOnDataRendered).A00, C24750yX.areEqual(bool, true), z);
                                Iterator it6 = this.A0A.iterator();
                                while (it6.hasNext()) {
                                    ((AbstractC63092tJ) it6.next()).A0W("message_list_on_data_render_end", TimeUnit.MILLISECONDS, ((PRELoggingEvent) messageListOnDataRendered).A00);
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -22198074:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewStart")) {
                                PRELoggingEvent pRELoggingEvent5 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent5, 0);
                                Iterator it7 = this.A0A.iterator();
                                while (it7.hasNext()) {
                                    ((AbstractC63092tJ) it7.next()).A0W("thread_view_on_create_view_start", TimeUnit.MILLISECONDS, pRELoggingEvent5.A00);
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 43917457:
                            if (str.equals(C18M.A00(81))) {
                                PRELoggingEvent pRELoggingEvent6 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent6, 0);
                                Iterator it8 = this.A0A.iterator();
                                while (it8.hasNext()) {
                                    ((AbstractC63092tJ) it8.next()).A0R("on_thread_closed", pRELoggingEvent6.A00);
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 223129690:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart")) {
                                ThreadViewOnResumeStart threadViewOnResumeStart = (ThreadViewOnResumeStart) interfaceC872644c;
                                C24750yX.A0G(threadViewOnResumeStart, 0);
                                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
                                fbUserSession3 = this.A00;
                                messagingPerformanceLogger.A0T(fbUserSession3, threadViewOnResumeStart.A00, null, null, null);
                                if (this.A09.remove(Integer.valueOf(threadViewOnResumeStart.A02))) {
                                    ((C1WR) this.A04.A00.get()).A0d(threadViewOnResumeStart.A01, ((PRELoggingEvent) threadViewOnResumeStart).A00, false, true);
                                    break;
                                }
                            }
                            throw C18P.A0c(str);
                        case 770893566:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn")) {
                                MessageListOnFrameDrawn messageListOnFrameDrawn = (MessageListOnFrameDrawn) interfaceC872644c;
                                C24750yX.A0G(messageListOnFrameDrawn, 0);
                                ((C1WL) this.A05.A00.get()).A00(this.A00, "thread_view_drawn");
                                C140056gy c140056gy2 = messageListOnFrameDrawn.A01;
                                if (A00(c140056gy2 != null ? c140056gy2.A0C : null)) {
                                    return;
                                }
                                C31601Vo c31601Vo2 = (C31601Vo) C273418w.A0D(this.A02);
                                long j7 = ((PRELoggingEvent) messageListOnFrameDrawn).A00;
                                Boolean bool2 = messageListOnFrameDrawn.A00;
                                c31601Vo2.A0d(messageListOnFrameDrawn.A01, j7, C24750yX.areEqual(bool2, true), true);
                                ((C31621Vq) C273418w.A0D(this.A06)).A0d(messageListOnFrameDrawn.A01, ((PRELoggingEvent) messageListOnFrameDrawn).A00, C24750yX.areEqual(bool2, true), true);
                                ((C1WP) C273418w.A0D(this.A03)).A0d(messageListOnFrameDrawn.A01, ((PRELoggingEvent) messageListOnFrameDrawn).A00, C24750yX.areEqual(bool2, true), true);
                                ((C1WQ) C273418w.A0D(this.A07)).A0d(messageListOnFrameDrawn.A01, ((PRELoggingEvent) messageListOnFrameDrawn).A00, C24750yX.areEqual(bool2, true), true);
                                ((C1WR) C273418w.A0D(this.A04)).A0d(messageListOnFrameDrawn.A01, ((PRELoggingEvent) messageListOnFrameDrawn).A00, C24750yX.areEqual(bool2, true), true);
                                ((C1287964y) C273418w.A0D(this.A08)).A0d(messageListOnFrameDrawn.A01, ((PRELoggingEvent) messageListOnFrameDrawn).A00, C24750yX.areEqual(bool2, true), true);
                                Iterator it9 = this.A0A.iterator();
                                while (it9.hasNext()) {
                                    ((AbstractC63092tJ) it9.next()).A0W("message_list_frame_drawn", TimeUnit.MILLISECONDS, ((PRELoggingEvent) messageListOnFrameDrawn).A00);
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 868971073:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart")) {
                                PRELoggingEvent pRELoggingEvent7 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent7, 0);
                                Iterator it10 = this.A0A.iterator();
                                while (it10.hasNext()) {
                                    ((AbstractC63092tJ) it10.next()).A0W("message_list_on_data_render_start", TimeUnit.MILLISECONDS, pRELoggingEvent7.A00);
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1011969682:
                            if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadview.ReportThreadViewOpen")) {
                                ReportThreadViewOpen reportThreadViewOpen = (ReportThreadViewOpen) interfaceC872644c;
                                C24750yX.A0G(reportThreadViewOpen, 0);
                                final C31601Vo c31601Vo3 = (C31601Vo) this.A02.A00.get();
                                final FbUserSession fbUserSession5 = this.A00;
                                long j8 = ((PRELoggingEvent) reportThreadViewOpen).A00;
                                ThreadKey threadKey2 = reportThreadViewOpen.A00;
                                if (threadKey2.A17()) {
                                    c31601Vo3.A0W("selective_sync_remediation_start", TimeUnit.MILLISECONDS, j8);
                                    c31601Vo3.A0a(false, "selective_sync_remediation_end");
                                    ((C8WE) AbstractC272018e.A05(66036)).A00(fbUserSession5, new E7G() { // from class: X.8WI
                                        @Override // p000X.E7G
                                        public void Bwd(int i3) {
                                            if (i3 == 1) {
                                                c31601Vo3.A0a(false, C18M.A00(1937));
                                            }
                                            C31601Vo c31601Vo4 = c31601Vo3;
                                            c31601Vo4.A0V("tpq_status", i3 != 1 ? i3 != 2 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "SKIPPED" : "COMPLETED");
                                            c31601Vo4.A0N(AbstractC93724aA.A00(101));
                                        }
                                    }, threadKey2, j8);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        default:
                            throw C18P.A0c(str);
                    }
                    ((C1WL) this.A05.A00.get()).A00(fbUserSession3, "thread_view_drawn");
                }
            };
        } else {
            if (i == 2) {
                return C40071ov.A00;
            }
            if (i == 3) {
                c23r = new InterfaceC30531Og() { // from class: X.6kB
                    public final C273418w A00 = C273518x.A00(16494);

                    @Override // p000X.InterfaceC30531Og
                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                        C24750yX.A0G(interfaceC872644c, 0);
                        C24750yX.A0G(str, 1);
                        if (!str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered")) {
                            throw C18P.A0c(str);
                        }
                        PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                        C24750yX.A0G(pRELoggingEvent, 0);
                        ThreadPRETltvLogger threadPRETltvLoggerA00 = C5OY.A00(pRELoggingEvent.A02);
                        if ((threadPRETltvLoggerA00 != null ? threadPRETltvLoggerA00.threadLoggerType : null) == EnumC141786kC.A0C) {
                            C273418w.A0C(this.A00).markerEnd(947010271, (short) 2);
                        }
                    }
                };
            } else if (i == 4) {
                final FbUserSession fbUserSession3 = this.A02.A00;
                c23r = new InterfaceC30531Og(fbUserSession3) { // from class: X.6kD
                    public C144956pg A00;
                    public final C273418w A01;
                    public final FbUserSession A02;

                    {
                        this.A02 = fbUserSession3;
                        this.A01 = AbstractC29061Hl.A02(fbUserSession3, 68675);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // p000X.InterfaceC30531Og
                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                        C144956pg c144956pg;
                        long j;
                        String str2;
                        C24750yX.A0G(interfaceC872644c, 0);
                        C24750yX.A0G(str, 1);
                        switch (str.hashCode()) {
                            case -1536690725:
                                if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause")) {
                                    PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                                    C24750yX.A0G(pRELoggingEvent, 0);
                                    C144956pg c144956pg2 = this.A00;
                                    if (c144956pg2 != null) {
                                        c144956pg2.A07.set(null);
                                        c144956pg2.A06.set(0);
                                        c144956pg2.A05.clear();
                                    }
                                    c144956pg = this.A00;
                                    if (c144956pg != null) {
                                        j = pRELoggingEvent.A00;
                                        str2 = "on_pause";
                                        break;
                                    } else {
                                        return;
                                    }
                                }
                                throw C18P.A0c(str);
                            case -842643712:
                                if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered")) {
                                    PRELoggingEvent pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                    C24750yX.A0G(pRELoggingEvent2, 0);
                                    C144956pg c144956pg3 = this.A00;
                                    if (c144956pg3 != null) {
                                        long j2 = pRELoggingEvent2.A00;
                                        C140056gy c140056gy = pRELoggingEvent2.A01;
                                        Integer num = c140056gy != null ? c140056gy.A04 : null;
                                        int iHashCode = c144956pg3.A03.A0z().hashCode();
                                        List listA1H = AbstractC16250gj.A1H(Integer.valueOf(iHashCode), Integer.valueOf(iHashCode + 1));
                                        c144956pg3.A07.set(num);
                                        if (num != null) {
                                            int iIntValue = num.intValue();
                                            Iterator it = listA1H.iterator();
                                            while (it.hasNext()) {
                                                int iIntValue2 = ((Number) it.next()).intValue();
                                                C0M4 c0m4 = c144956pg3.A02.A00;
                                                if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(66070073, iIntValue2)) {
                                                    C18N.A0W(c0m4).markerAnnotate(66070073, iIntValue2, "num_messages_at_end", iIntValue);
                                                }
                                                Number number = (Number) c144956pg3.A05.get(Integer.valueOf(iIntValue2));
                                                if (iIntValue > (number != null ? number.intValue() : 0)) {
                                                    if (((MobileConfigUnsafeContext) c144956pg3.A04).Ac4(72342169982214508L)) {
                                                        components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerEndWithActionIdNative(66070073, iIntValue2, 2);
                                                    }
                                                    MPLTracker.queryContentDisplayed(66070073, iIntValue2, "thread_view", j2, "");
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                throw C18P.A0c(str);
                            case 43917457:
                                if (str.equals(C18M.A00(81))) {
                                    PRELoggingEvent pRELoggingEvent3 = (PRELoggingEvent) interfaceC872644c;
                                    C24750yX.A0G(pRELoggingEvent3, 0);
                                    C144956pg c144956pg4 = this.A00;
                                    if (c144956pg4 != null) {
                                        c144956pg4.A07.set(null);
                                        c144956pg4.A06.set(0);
                                        c144956pg4.A05.clear();
                                    }
                                    c144956pg = this.A00;
                                    if (c144956pg != null) {
                                        j = pRELoggingEvent3.A00;
                                        str2 = "on_thread_closed";
                                        break;
                                    } else {
                                        return;
                                    }
                                }
                                throw C18P.A0c(str);
                            case 223129690:
                                if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart")) {
                                    ThreadViewOnResumeStart threadViewOnResumeStart = (ThreadViewOnResumeStart) interfaceC872644c;
                                    C24750yX.A0G(threadViewOnResumeStart, 0);
                                    this.A00 = ((C144946pf) this.A01.A00.get()).A00(threadViewOnResumeStart.A00);
                                    return;
                                }
                                throw C18P.A0c(str);
                            default:
                                throw C18P.A0c(str);
                        }
                        int iHashCode2 = c144956pg.A03.A0z().hashCode();
                        Iterator it2 = AbstractC16250gj.A1H(Integer.valueOf(iHashCode2), Integer.valueOf(iHashCode2 + 1)).iterator();
                        while (it2.hasNext()) {
                            int iIntValue3 = ((Number) it2.next()).intValue();
                            if (((MobileConfigUnsafeContext) c144956pg.A04).Ac4(72342169982214508L)) {
                                components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerEndWithActionIdNative(66070073, iIntValue3, 4);
                            }
                            MPLTracker.interactionCancel(66070073, iIntValue3, j, str2);
                        }
                    }
                };
            } else if (i == 5) {
                final FbUserSession fbUserSession4 = this.A02.A00;
                c23r = new InterfaceC30531Og(fbUserSession4) { // from class: X.5yK
                    public final FbUserSession A04;
                    public final C273418w A00 = C273518x.A00(32951);
                    public final C273418w A03 = C273518x.A00(16750);
                    public final C273418w A02 = C273518x.A00(67816);
                    public final C273418w A01 = C273518x.A00(65824);

                    {
                        this.A04 = fbUserSession4;
                    }

                    private final void A00(PRELoggingEvent pRELoggingEvent, boolean z) {
                        String string;
                        if (z) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("mqttConnected = ");
                            sb.append(((C27U) this.A03.A00.get()).A01());
                            sb.append(", networkConnected = ");
                            sb.append(((FbNetworkManager) this.A01.A00.get()).A0R());
                            sb.append(", chatD = ");
                            sb.append(((C31461Sv) this.A02.A00.get()).A03());
                            string = sb.toString();
                        } else {
                            string = "";
                        }
                        C4H1 c4h1 = (C4H1) this.A00.A00.get();
                        int i2 = pRELoggingEvent.A02;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(pRELoggingEvent.getClass().getSimpleName());
                        sb2.append(", timestamp = ");
                        sb2.append(pRELoggingEvent.A00);
                        sb2.append(", ");
                        sb2.append(string);
                        String string2 = sb2.toString();
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320085995962369L)) {
                            C4H1.A00(c4h1, null, string2, i2);
                        }
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
                    @Override // p000X.InterfaceC30531Og
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                        String str2;
                        String strA00;
                        C24750yX.A0G(interfaceC872644c, 0);
                        C24750yX.A0G(str, 1);
                        switch (str.hashCode()) {
                            case -2138249377:
                                str2 = "com.facebook.messaging.analytics.perf.events.events.ShowThread";
                                if (str.equals(str2)) {
                                    PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                                    C24750yX.A0G(pRELoggingEvent, 0);
                                    A00(pRELoggingEvent, true);
                                    return;
                                }
                                throw C18P.A0c(str);
                            case -2093131535:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedEnd";
                                if (str.equals(strA00)) {
                                    PRELoggingEvent pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                    C24750yX.A0G(pRELoggingEvent2, 0);
                                    A00(pRELoggingEvent2, false);
                                    return;
                                }
                                throw C18P.A0c(str);
                            case -1973021420:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1913372805:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1594344421:
                                strA00 = "com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1592389511:
                                strA00 = C18M.A00(171);
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1536690725:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1441601800:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadOnDataLoadedStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1415665606:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.RequestFetch";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1383008716:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -1224616385:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -941190299:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -919174066:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -842643712:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -835645467:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -709776627:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -554751781:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -527408030:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -332001352:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnReopen";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -324018593:
                                strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -71484466:
                                str2 = "com.facebook.messaging.analytics.perf.events.events.ThreadItemOnClickStart";
                                if (str.equals(str2)) {
                                }
                                throw C18P.A0c(str);
                            case -51514161:
                                strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case -22198074:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 41279112:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 43917457:
                                strA00 = C18M.A00(81);
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 62788307:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 223129690:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 280680734:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 432265134:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 464453144:
                                strA00 = "com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 770893566:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 817570324:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 868971073:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1000896977:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1027629775:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1151444898:
                                if (str.equals("com.facebook.messaging.analytics.perf.events.events.MsysThreadViewQuerySubscriberPreloadStart")) {
                                    C24750yX.A0G(null, 0);
                                    throw C0RU.createAndThrow();
                                }
                                throw C18P.A0c(str);
                            case 1287585575:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1450094357:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1767330924:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1922813450:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 1937595917:
                                strA00 = "com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedEnd";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 2018438834:
                                strA00 = C18M.A00(170);
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 2031241555:
                                strA00 = "com.facebook.messaging.analytics.perf.events.events.MessagesRenderComplete";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            case 2047607638:
                                strA00 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart";
                                if (str.equals(strA00)) {
                                }
                                throw C18P.A0c(str);
                            default:
                                throw C18P.A0c(str);
                        }
                    }
                };
            } else {
                if (i != 6) {
                    throw C18N.A16();
                }
                c23r = new C23R();
            }
        }
        return c23r;
    }
}
