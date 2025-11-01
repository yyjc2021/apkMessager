package p000X;

import android.content.Context;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityResume;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnColdStart;
import com.facebook.messaging.analytics.ttrc.surface.connectivity.event.ConnectionStateUpdate;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.InboxLoaderResultCreationSuccess;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackFail;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCreate;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnBroadcastThreadListUpdated;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxFrameDrawn;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayRendered;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PartialFetchThreadListResult;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemNewResult;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadCancel;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadFail;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadSuccess;
import com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate;
import com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchEnd;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchStart;
import com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnRecentSectionDataRendered;
import com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnSuggestedSectionDataRendered;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewAdapterCallback;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.ShowThread;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptStart;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineStart;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnFrameDrawn;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1OP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1OP implements C4EK, C4F9 {
    public static final Map A02;
    public C1OV A00;
    public C1OY A01;

    static {
        C03R[] c03rArr = new C03R[115];
        System.arraycopy(new C03R[]{new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.MainActivityRecreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(2), new C1OS(3), new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1), new C1OS(2), new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1), new C1OS(2), new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1), new C1OS(3), new C1OS(10)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1), new C1OS(3), new C1OS(10)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnColdStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnPossibleLukewarmStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnPossibleWarmStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.IntentHandled", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityResume", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityPause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStop", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentResume", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentPause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentStop", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(3), new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.InboxFragmentOnLayout", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.msys.event.MsysBootstrap", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(5)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0)))}, 0, c03rArr, 0, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackFail", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(4), new C1OS(6)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionScoreSyncStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionScoreSyncEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ActiveUserLoadStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ActiveUserLoadEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnRecentSectionDataRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnSuggestedSectionDataRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxFrameDrawn", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnFrameDrawn", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.ShowThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionError", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchRankScoreStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchRankScoreEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayUnitViewModelReady", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0)))}, 0, c03rArr, 27, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentRenderEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.mailboxthreadsource.MailboxThreadSourceStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.mailboxthreadsource.MailboxThreadSourceEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagescontainer.MessagesContainerCreateViewStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagescontainer.MessagesContainerCreateViewEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewAdapterCallback", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemNewResult", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnBroadcastThreadListUpdated", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PartialFetchThreadListResult", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0)))}, 0, c03rArr, 54, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadSuccess", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadFail", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadCancel", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.InboxLoaderResultCreationSuccess", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(5), new C1OS(7)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.connectivity.event.ConnectionStateUpdate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(7)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(7)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchServerRequest", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchServerResponse", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.common.NavigateToThreadView", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvJumpToMessageCancel", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0)))}, 0, c03rArr, 81, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(9)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.maa.event.LaunchCAAStartupScreen", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(11)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(12)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewFragmentViewCreated", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(12)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayStarted", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(12)), 0))), new C03R("com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayError", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(12)), 0)))}, 0, c03rArr, MinidumpReader.MODULE_FULL_SIZE, 7);
        A02 = C05A.A0D(c03rArr);
    }

    public C1OP() {
        C1OV c1ov = new C1OV();
        C1OW c1ow = C1OW.A00;
        C24750yX.A0G(c1ow, 1);
        C1OX c1ox = new C1OX(c1ov);
        c1ow.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        this.A00 = (C1OV) c4hh;
        Object obj = arrayList.get(0);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.analytics.ttrc.events.controller.config.SurfaceTTRCEventQueueConfig");
            throw C0RU.createAndThrow();
        }
        this.A01 = (C1OY) obj;
    }

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        if (i == 0) {
            return this.A01.A00;
        }
        throw C18N.A16();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 13;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A02.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 1;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        InterfaceC30531Og c42701KHt;
        if (i == 0) {
            c42701KHt = new C33761ch();
        } else if (i == 1) {
            c42701KHt = new C2DD();
        } else if (i == 2) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.1Oo
                public final C273418w A02 = C273318u.A00(67765);
                public final C273418w A00 = C273518x.A00(67814);
                public final C273418w A01 = C273318u.A00(67793);
                public final C273418w A03 = C273518x.A00(67769);

                private final C1Oq A00() {
                    return (C1Oq) this.A03.A00.get();
                }

                public static void A01(FbUserSession fbUserSession, C1Oq c1Oq, C30581Oo c30581Oo, ActivityStart activityStart) {
                    Integer num = C0RG.A0C;
                    C1Oq.A0I = num;
                    c1Oq.A0F.getAndSet(BackgroundStartupDetector.backgroundedCount);
                    C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
                    if (c30651Ow != null) {
                        MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
                        markerEditorA07.annotate("app_start_type", "Warm");
                        markerEditorA07.markerEditingCompleted();
                        if (C18N.A1X(C1CO.A08(), 36323805437842123L)) {
                            new C78623l0(num);
                        }
                    }
                    C1Oq.A00(c1Oq);
                    Set<C1RX> set = c1Oq.A0C;
                    for (C1RX c1rx : set) {
                        long j = ((PRELoggingEvent) activityStart).A00;
                        if (C18N.A1X(C1CO.A08(), 36323702359544388L)) {
                            C1RX.A01(fbUserSession, c1rx, "on_warm_start", 544423579, j);
                        }
                    }
                    set.clear();
                    String str = activityStart.A02;
                    String str2 = activityStart.A05;
                    C1Oq.A01(c1Oq, activityStart.A01, str, str2, activityStart.A04, activityStart.A03, activityStart.A06);
                    c30581Oo.A04(activityStart, false);
                    c30581Oo.A03(activityStart);
                    c30581Oo.A00().A0B(activityStart);
                }

                public static void A02(C30581Oo c30581Oo, MsysThreadListObserverCallbackFail msysThreadListObserverCallbackFail) {
                    Context contextA00 = FbInjector.A00();
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    C3HF c3hf = (C3HF) c30581Oo.A01.A00.get();
                    String str = msysThreadListObserverCallbackFail.A02;
                    if (c3hf.A00) {
                        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) c3hf.A01.A00.get()).ACl("thread_list_observer_callback_failed", 794500483);
                        if (interfaceC09250JqACl.isSampled()) {
                            interfaceC09250JqACl.A8c(AbstractC93724aA.A00(1294), "thread_list_observer_callback_failed");
                            interfaceC09250JqACl.A8c("reason", str);
                            interfaceC09250JqACl.report();
                            c3hf.A00 = false;
                        }
                    }
                    C1P0 c1p0 = (C1P0) c30581Oo.A00.A00.get();
                    C24750yX.A0G(fbUserSessionA06, 0);
                    C1P0.A02(c1p0, Long.valueOf(((PRELoggingEvent) msysThreadListObserverCallbackFail).A00), ((PRELoggingEvent) msysThreadListObserverCallbackFail).A01, null);
                    if (c1p0.A01) {
                        c1p0.A0V("first_thread_list_observer_callback_fail_reason", str);
                        c1p0.A01 = false;
                    }
                }

                private final void A03(PRELoggingEvent pRELoggingEvent) {
                    String str = pRELoggingEvent.A02;
                    String strA0Z = !C24750yX.areEqual(str, "") ? AbstractC10760Rg.A0Z(pRELoggingEvent.A01, str) : pRELoggingEvent.A01;
                    Iterator it = ((Set) ((C1RT) this.A02.A00.get()).A01.getValue()).iterator();
                    while (it.hasNext()) {
                        ((AbstractC63092tJ) it.next()).A0W(strA0Z, TimeUnit.MILLISECONDS, pRELoggingEvent.A00);
                    }
                }

                private final void A04(PRELoggingEvent pRELoggingEvent, boolean z) {
                    String.valueOf(pRELoggingEvent);
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06(interfaceC90234Iy);
                    C1Oq c1OqA00 = A00();
                    C30651Ow c30651Ow = (C30651Ow) c1OqA00.A0G.get();
                    if (c30651Ow != null) {
                        c1OqA00.A08(c30651Ow, pRELoggingEvent, z);
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:244:0x071c  */
                /* JADX WARN: Removed duplicated region for block: B:247:0x0744  */
                /* JADX WARN: Removed duplicated region for block: B:252:0x0753  */
                /* JADX WARN: Removed duplicated region for block: B:265:0x0783  */
                /* JADX WARN: Removed duplicated region for block: B:273:0x079d  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00e3  */
                /* JADX WARN: Removed duplicated region for block: B:284:0x07c3  */
                /* JADX WARN: Removed duplicated region for block: B:294:0x07fb  */
                /* JADX WARN: Removed duplicated region for block: B:300:0x080c  */
                /* JADX WARN: Removed duplicated region for block: B:312:0x0862  */
                /* JADX WARN: Removed duplicated region for block: B:316:0x088b  */
                /* JADX WARN: Removed duplicated region for block: B:434:0x0a78  */
                /* JADX WARN: Removed duplicated region for block: B:492:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x02a0  */
                /* JADX WARN: Type inference failed for: r0v55, types: [com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible, com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r0v59, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r0v60, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent] */
                /* JADX WARN: Type inference failed for: r0v61, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r0v65, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r28v0, types: [X.1Oo] */
                @Override // p000X.InterfaceC30531Og
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    String str2;
                    String str3;
                    MarkerEditor markerEditorA07;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String str8;
                    String str9;
                    PRELoggingEvent pRELoggingEvent;
                    C30651Ow c30651Ow;
                    ?? r0;
                    Integer num;
                    Integer num2;
                    String str10;
                    int i2;
                    ActivityStart activityStart;
                    BeforeActivityCreate beforeActivityCreate;
                    PRELoggingEvent pRELoggingEvent2;
                    C30651Ow c30651Ow2;
                    String strA0Z;
                    boolean z;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    switch (str.hashCode()) {
                        case -2063300019:
                            str9 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn";
                            if (str.equals(str9)) {
                                pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent2, 0);
                                Context contextA00 = FbInjector.A02 != null ? FbInjector.A02 : FbInjector.A00();
                                C24750yX.A0C(contextA00);
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                FbUserSession fbUserSession = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                C1Oq c1OqA00 = A00();
                                c30651Ow2 = (C30651Ow) c1OqA00.A0G.get();
                                if (c30651Ow2 == null) {
                                    String str11 = "thread_list_inbox";
                                    if (pRELoggingEvent2 instanceof OnInboxFrameDrawn) {
                                        AtomicBoolean atomicBoolean = c1OqA00.A0E;
                                        if (!atomicBoolean.get()) {
                                            MPLTracker.queryContentDisplayed(c30651Ow2.A01, c30651Ow2.A00, "thread_list_inbox", pRELoggingEvent2.A00, "");
                                            atomicBoolean.set(true);
                                        }
                                        Set set = c30651Ow2.A04;
                                        if ((set instanceof Collection) && set.isEmpty()) {
                                            return;
                                        }
                                        Iterator it = set.iterator();
                                        while (it.hasNext()) {
                                            if (it.next() instanceof C77163i8) {
                                            }
                                        }
                                        return;
                                    }
                                    if (pRELoggingEvent2 instanceof OnSuggestedSectionDataRendered) {
                                        Set set2 = c30651Ow2.A04;
                                        if ((set2 instanceof Collection) && set2.isEmpty()) {
                                            return;
                                        }
                                        Iterator it2 = set2.iterator();
                                        while (it2.hasNext()) {
                                            if (it2.next() instanceof C3RL) {
                                                strA0Z = "sharing/suggested_section/data_render";
                                            }
                                        }
                                        return;
                                    }
                                    if (pRELoggingEvent2 instanceof OnRecentSectionDataRendered) {
                                        Set set3 = c30651Ow2.A04;
                                        if ((set3 instanceof Collection) && set3.isEmpty()) {
                                            return;
                                        }
                                        Iterator it3 = set3.iterator();
                                        while (it3.hasNext()) {
                                            if (it3.next() instanceof C3RL) {
                                                strA0Z = "sharing/recent_section/data_render";
                                            }
                                        }
                                        return;
                                    }
                                    if (!(pRELoggingEvent2 instanceof OnInboxDataRendered)) {
                                        if (pRELoggingEvent2 instanceof OnInboxTrayFrameDrawn) {
                                            Set set4 = c30651Ow2.A04;
                                            if ((set4 instanceof Collection) && set4.isEmpty()) {
                                                return;
                                            }
                                            Iterator it4 = set4.iterator();
                                            while (it4.hasNext()) {
                                                if (it4.next() instanceof C56792gZ) {
                                                    AtomicBoolean atomicBoolean2 = c1OqA00.A0D;
                                                    if (atomicBoolean2.get()) {
                                                        return;
                                                    }
                                                    atomicBoolean2.set(true);
                                                    MarkerEditor markerEditorA072 = c1OqA00.A07(c30651Ow2);
                                                    markerEditorA072.point("inbox_tray/complete", pRELoggingEvent2.A00);
                                                    markerEditorA072.annotate("inbox_tray_drawn_item_count", ((OnInboxTrayFrameDrawn) pRELoggingEvent2).A00);
                                                    markerEditorA072.markerEditingCompleted();
                                                }
                                            }
                                            return;
                                        }
                                        if (pRELoggingEvent2 instanceof OnInboxTrayRendered) {
                                            if (c1OqA00.A0D.get()) {
                                                c1OqA00.A08(c30651Ow2, pRELoggingEvent2, true);
                                                markerEditorA07 = c1OqA00.A07(c30651Ow2);
                                                OnInboxTrayRendered onInboxTrayRendered = (OnInboxTrayRendered) pRELoggingEvent2;
                                                markerEditorA07.annotate(C24750yX.areEqual(onInboxTrayRendered.A01, "close_connections") ? "close_connections_item_count" : "active_now_item_count", onInboxTrayRendered.A00);
                                                markerEditorA07.markerEditingCompleted();
                                                return;
                                            }
                                            return;
                                        }
                                        str11 = "thread";
                                        if (pRELoggingEvent2 instanceof MessageListOnFrameDrawn) {
                                            MarkerEditor markerEditorA073 = c1OqA00.A07(c30651Ow2);
                                            markerEditorA073.annotate("thread_type", ((MessageListOnFrameDrawn) pRELoggingEvent2).A00.A06.toString());
                                            markerEditorA073.markerEditingCompleted();
                                            Set set5 = c30651Ow2.A04;
                                            if (!(set5 instanceof Collection) || !set5.isEmpty()) {
                                                Iterator it5 = set5.iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        if (it5.next() instanceof C3RN) {
                                                            AbstractC63122tM.A06(c30651Ow2, "message_list/on_data_render", pRELoggingEvent2.A00);
                                                        }
                                                    }
                                                }
                                            }
                                            MPLTracker.queryContentDisplayed(c30651Ow2.A01, c30651Ow2.A00, str11, pRELoggingEvent2.A00, "");
                                            return;
                                        }
                                        if (!(pRELoggingEvent2 instanceof MessageListOnDataRenderEnd)) {
                                            if (pRELoggingEvent2 instanceof RTCCallStartUpComplete) {
                                                MarkerEditor markerEditorA074 = c1OqA00.A07(c30651Ow2);
                                                markerEditorA074.annotate("end_reason", ((RTCCallStartUpComplete) pRELoggingEvent2).A00);
                                                markerEditorA074.markerEditingCompleted();
                                                Set set6 = c30651Ow2.A04;
                                                if ((set6 instanceof Collection) && set6.isEmpty()) {
                                                    return;
                                                }
                                                Iterator it6 = set6.iterator();
                                                while (it6.hasNext()) {
                                                    if (it6.next() instanceof C3RM) {
                                                        strA0Z = "rtc_call/start_up_complete";
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        MarkerEditor markerEditorA075 = c1OqA00.A07(c30651Ow2);
                                        MessageListOnDataRenderEnd messageListOnDataRenderEnd = (MessageListOnDataRenderEnd) pRELoggingEvent2;
                                        markerEditorA075.annotate("thread_type", messageListOnDataRenderEnd.A00.A06.toString());
                                        markerEditorA075.markerEditingCompleted();
                                        Set set7 = c30651Ow2.A04;
                                        if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                                            Iterator it7 = set7.iterator();
                                            while (true) {
                                                if (it7.hasNext()) {
                                                    if (it7.next() instanceof C3RN) {
                                                        AbstractC63122tM.A06(c30651Ow2, "message_list/on_data_render", pRELoggingEvent2.A00);
                                                    }
                                                }
                                            }
                                        }
                                        z = messageListOnDataRenderEnd.A02;
                                    } else if (!c1OqA00.A0E.get()) {
                                        return;
                                    } else {
                                        z = ((OnInboxDataRendered) pRELoggingEvent2).A02;
                                    }
                                    if (!z) {
                                        MPLTracker.queryContentUnchanged(c30651Ow2.A01, c30651Ow2.A00, str11, pRELoggingEvent2.A00);
                                        return;
                                    }
                                    MPLTracker.queryContentDisplayed(c30651Ow2.A01, c30651Ow2.A00, str11, pRELoggingEvent2.A00, "");
                                    return;
                                    AbstractC63122tM.A06(c30651Ow2, strA0Z, pRELoggingEvent2.A00);
                                    return;
                                    strA0Z = pRELoggingEvent2.A01;
                                    AbstractC63122tM.A06(c30651Ow2, strA0Z, pRELoggingEvent2.A00);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1978666013:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate")) {
                                BeforeActivityCreate beforeActivityCreate2 = (BeforeActivityCreate) interfaceC872644c;
                                C24750yX.A0G(beforeActivityCreate2, 0);
                                for (Object obj : (Set) ((C1RT) this.A02.A00.get()).A00.getValue()) {
                                    C1Oq c1OqA002 = A00();
                                    C24750yX.A0G(obj, 0);
                                    c1OqA002.A0C.add(obj);
                                }
                                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA002);
                                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                                FbUserSession fbUserSession2 = C19p.A07;
                                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy2);
                                C1Oq c1OqA003 = A00();
                                C24750yX.A0G(fbUserSessionA06, 0);
                                if (C1Oq.A02(fbUserSessionA06, c1OqA003, beforeActivityCreate2, null, 1034955466, beforeActivityCreate2.A00)) {
                                    Integer num3 = C0RG.A01;
                                    C1Oq.A0I = num3;
                                    c1OqA003.A0F.getAndSet(BackgroundStartupDetector.backgroundedCount);
                                    C30651Ow c30651Ow3 = (C30651Ow) c1OqA003.A0G.get();
                                    if (c30651Ow3 != null) {
                                        MarkerEditor markerEditorA076 = c1OqA003.A07(c30651Ow3);
                                        C08600Gd c08600Gd = C08600Gd.A00;
                                        markerEditorA076.annotate("entrypath_first_component_name", c08600Gd.A09);
                                        markerEditorA076.annotate("entrypath_first_component_type", c08600Gd.A0A);
                                        markerEditorA076.annotate("entrypath_first_intent_action", c08600Gd.A0B);
                                        markerEditorA076.annotate("entrypath_start_reason", c08600Gd.A0C);
                                        if (!C24620yF.A02(BackgroundStartupDetector._coldStartMode)) {
                                            boolean z2 = BackgroundStartupDetector.backgroundedCount == 0;
                                            markerEditorA076.annotate("is_first_foreground", z2);
                                            markerEditorA076.annotate("app_start_type", "Lukewarm");
                                            markerEditorA076.markerEditingCompleted();
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323805437842123L)) {
                                                new C78623l0(num3);
                                            }
                                        }
                                        A04(beforeActivityCreate, false);
                                        A03(beforeActivityCreate);
                                        return;
                                    }
                                    C1Oq.A00(c1OqA003);
                                    Set<C1RX> set8 = c1OqA003.A0C;
                                    for (C1RX c1rx : set8) {
                                        long j = ((PRELoggingEvent) beforeActivityCreate2).A00;
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359544388L) && ((!EndToEnd.A05() && !EndToEnd.A04() && !EndToEnd.isRunningEndToEndTest()) || ((AbstractC63092tJ) c1rx).A02 == null)) {
                                            C1RX.A01(fbUserSessionA06, c1rx, "on_luke_warm_start", 544421695, j);
                                        }
                                    }
                                    set8.clear();
                                }
                                C1Oq.A01(c1OqA003, beforeActivityCreate2.A01, beforeActivityCreate2.A02, beforeActivityCreate2.A05, beforeActivityCreate2.A04, beforeActivityCreate2.A03, beforeActivityCreate2.A06);
                                beforeActivityCreate = beforeActivityCreate2;
                                A04(beforeActivityCreate, false);
                                A03(beforeActivityCreate);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1894644190:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentRenderStart";
                            if (str.equals(str2)) {
                                pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent2, 0);
                                c30651Ow2 = (C30651Ow) A00().A0G.get();
                                if (c30651Ow2 != null) {
                                    strA0Z = AbstractC10760Rg.A0Z(pRELoggingEvent2.A01, pRELoggingEvent2.A02);
                                    AbstractC63122tM.A06(c30651Ow2, strA0Z, pRELoggingEvent2.A00);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1692175497:
                            str9 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxFrameDrawn";
                            if (str.equals(str9)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1577256189:
                            str7 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionRenderStart";
                            if (str.equals(str7)) {
                                PRELoggingEvent pRELoggingEvent3 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent3, 0);
                                A04(pRELoggingEvent3, true);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1569030964:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentInvisible";
                            if (str.equals(str5)) {
                                r0 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(r0, 0);
                                A04(r0, false);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1523268434:
                            str6 = "com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityPause";
                            if (str.equals(str6)) {
                                ?? r02 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(r02, 0);
                                A04(r02, false);
                                A03(r02);
                                Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA003);
                                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA003, null, 65552);
                                FbUserSession fbUserSession3 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy3);
                                activityStart = r02;
                                A00().A0B(activityStart);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1519951078:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart")) {
                                ActivityStart activityStart2 = (ActivityStart) interfaceC872644c;
                                C24750yX.A0G(activityStart2, 0);
                                for (Object obj2 : (Set) ((C1RT) this.A02.A00.get()).A00.getValue()) {
                                    C1Oq c1OqA004 = A00();
                                    C24750yX.A0G(obj2, 0);
                                    c1OqA004.A0C.add(obj2);
                                }
                                Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA004);
                                InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA004, null, 65552);
                                FbUserSession fbUserSession4 = C19p.A07;
                                FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy4);
                                C1Oq c1OqA005 = A00();
                                C24750yX.A0G(fbUserSessionA062, 0);
                                if (C1Oq.A02(fbUserSessionA062, c1OqA005, activityStart2, null, 1034947034, activityStart2.A00)) {
                                    A01(fbUserSessionA062, c1OqA005, this, activityStart2);
                                    return;
                                }
                                C1Oq.A01(c1OqA005, activityStart2.A01, activityStart2.A02, activityStart2.A05, activityStart2.A04, activityStart2.A03, activityStart2.A06);
                                A04(activityStart2, false);
                                A03(activityStart2);
                                activityStart = activityStart2;
                                A00().A0B(activityStart);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1425425890:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd")) {
                                MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd = (MsysThreadListObserverQueryEnd) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverQueryEnd, 0);
                                A04(msysThreadListObserverQueryEnd, true);
                                if (!msysThreadListObserverQueryEnd.A02) {
                                    C1Oq c1OqA006 = A00();
                                    C30651Ow c30651Ow4 = (C30651Ow) c1OqA006.A0G.get();
                                    if (c30651Ow4 != null && ((i2 = c30651Ow4.A01) == 1034955466 || i2 == 1034947034 || c1OqA006.A0E.get())) {
                                        MPLTracker.queryContentUnchanged(i2, c30651Ow4.A00, "thread_list_inbox", ((PRELoggingEvent) msysThreadListObserverQueryEnd).A00);
                                    }
                                }
                                C1P0.A01(((C19p) C272118f.A01(66011)).A02(), (C1P0) this.A00.A00.get(), msysThreadListObserverQueryEnd);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1344634355:
                            str8 = "com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentCreate";
                            if (str.equals(str8)) {
                                ?? r03 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(r03, 0);
                                beforeActivityCreate = r03;
                                A04(beforeActivityCreate, false);
                                A03(beforeActivityCreate);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1342179076:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible")) {
                                r0 = (FragmentInvisible) interfaceC872644c;
                                C24750yX.A0G(r0, 0);
                                C1Oq c1OqA007 = A00();
                                C30651Ow c30651Ow5 = (C30651Ow) c1OqA007.A0G.get();
                                if (c30651Ow5 != null) {
                                    String str12 = r0.A00;
                                    int iHashCode = str12.hashCode();
                                    if (iHashCode != -1654463173) {
                                        if (iHashCode != 100344454) {
                                            str10 = iHashCode == 1931090874 ? "thread_view" : "msys_thread_view";
                                        } else if (str12.equals("inbox")) {
                                            num = c1OqA007.A00;
                                            num2 = C0RG.A00;
                                            if (num == num2) {
                                                c1OqA007.A09(c30651Ow5, r0.A01, r0.A00);
                                            }
                                        }
                                    }
                                    if (str12.equals(str10)) {
                                        num = c1OqA007.A00;
                                        num2 = C0RG.A01;
                                        if (num == num2) {
                                        }
                                    }
                                }
                                A04(r0, false);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1325033159:
                            str9 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered";
                            if (str.equals(str9)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1278434485:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackEnd")) {
                                MsysThreadListObserverCallbackEnd msysThreadListObserverCallbackEnd = (MsysThreadListObserverCallbackEnd) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCallbackEnd, 0);
                                A04(msysThreadListObserverCallbackEnd, true);
                                if (C24750yX.areEqual(msysThreadListObserverCallbackEnd.A01, EnumC28011By.A0M.dbName)) {
                                    Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                    C24750yX.A0C(contextA005);
                                    InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA005, null, 65552);
                                    FbUserSession fbUserSession5 = C19p.A07;
                                    FbUserSession fbUserSessionA063 = C1BN.A06(interfaceC90234Iy5);
                                    C1P0 c1p0 = (C1P0) this.A00.A00.get();
                                    C24750yX.A0G(fbUserSessionA063, 0);
                                    C1P0.A02(c1p0, Long.valueOf(((PRELoggingEvent) msysThreadListObserverCallbackEnd).A00), ((PRELoggingEvent) msysThreadListObserverCallbackEnd).A01, msysThreadListObserverCallbackEnd.A02);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1271970607:
                            str4 = "com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnPossibleLukewarmStart";
                            if (str.equals(str4)) {
                                C24750yX.A0G(null, 0);
                                throw C0RU.createAndThrow();
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1224714762:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1183171881:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.ActiveUserLoadEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1159432442:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnColdStart")) {
                                OnColdStart onColdStart = (OnColdStart) interfaceC872644c;
                                C24750yX.A0G(onColdStart, 0);
                                for (Object obj3 : (Set) ((C1RT) this.A02.A00.get()).A00.getValue()) {
                                    C1Oq c1OqA008 = A00();
                                    C24750yX.A0G(obj3, 0);
                                    c1OqA008.A0C.add(obj3);
                                }
                                Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA006);
                                InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA006, null, 65552);
                                FbUserSession fbUserSession6 = C19p.A07;
                                FbUserSession fbUserSessionA064 = C1BN.A06(interfaceC90234Iy6);
                                C1Oq c1OqA009 = A00();
                                C24750yX.A0G(fbUserSessionA064, 0);
                                long j2 = onColdStart.A01;
                                long j3 = onColdStart.A00;
                                if (C1Oq.A02(fbUserSessionA064, c1OqA009, onColdStart, Long.valueOf(j3), 1034954458, j2)) {
                                    Integer num4 = C0RG.A00;
                                    C1Oq.A0I = num4;
                                    c1OqA009.A0F.getAndSet(0);
                                    AtomicReference atomicReference = c1OqA009.A0G;
                                    C30651Ow c30651Ow6 = (C30651Ow) atomicReference.get();
                                    if (c30651Ow6 != null) {
                                        MarkerEditor markerEditorA077 = c1OqA009.A07(c30651Ow6);
                                        C08600Gd c08600Gd2 = C08600Gd.A00;
                                        markerEditorA077.annotate("entrypath_first_component_name", c08600Gd2.A09);
                                        markerEditorA077.annotate("entrypath_first_component_type", c08600Gd2.A0A);
                                        markerEditorA077.annotate("entrypath_first_intent_action", c08600Gd2.A0B);
                                        markerEditorA077.annotate("entrypath_start_reason", c08600Gd2.A0C);
                                        markerEditorA077.annotate("is_default_process", C17890lF.A00().A05());
                                        markerEditorA077.annotate("app_start_type", "Cold");
                                        markerEditorA077.markerEditingCompleted();
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323805437842123L)) {
                                            new C78623l0(num4);
                                        }
                                        BackgroundStartupDetector.Companion.A04(new C62542sO(c30651Ow6, c1OqA009, 1));
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359609925L) && (c30651Ow = (C30651Ow) atomicReference.get()) != null) {
                                            MarkerEditor markerEditorA078 = c1OqA009.A07(c30651Ow);
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            C0M4 c0m4 = c1OqA009.A08.A00;
                                            long jAxM = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A0V, 0L);
                                            long jAxM2 = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A19, 0L);
                                            long jAxM3 = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A2g, 0L);
                                            long jAxM4 = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A2N, 0L);
                                            long jAxM5 = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A02, 0L);
                                            long jAxM6 = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A2G, 0L);
                                            long jAxM7 = ((FbSharedPreferences) c0m4.get()).AxM(C1DM.A2F, 0L);
                                            if (jAxM > 0) {
                                                markerEditorA078.annotate("chatd_time_since_last_connected", jCurrentTimeMillis - jAxM);
                                            }
                                            if (jAxM2 > 0) {
                                                markerEditorA078.annotate("dgw_time_since_last_connected", jCurrentTimeMillis - jAxM2);
                                            }
                                            if (jAxM3 > 0) {
                                                markerEditorA078.annotate("mqt_time_since_last_connected", jCurrentTimeMillis - jAxM3);
                                            }
                                            if (jAxM4 > 0) {
                                                markerEditorA078.annotate("mailbox_time_since_last_sync_completion", jCurrentTimeMillis - jAxM4);
                                            }
                                            if (jAxM5 > 0) {
                                                markerEditorA078.annotate("act_time_since_last_sync_completion", jCurrentTimeMillis - jAxM5);
                                            }
                                            if (jAxM6 > 0) {
                                                markerEditorA078.annotate("time_since_last_notif", jCurrentTimeMillis - jAxM6);
                                            }
                                            if (jAxM7 > 0) {
                                                markerEditorA078.annotate("time_since_last_e2ee_notif", jCurrentTimeMillis - jAxM7);
                                            }
                                            markerEditorA078.annotate("is_notification_enabled", C1Oq.A03(c1OqA009));
                                            markerEditorA078.markerEditingCompleted();
                                        }
                                        AbstractC63122tM.A04(c30651Ow6, C1VF.A00, c1OqA009, false);
                                    }
                                    Set<C1RX> set9 = c1OqA009.A0C;
                                    for (C1RX c1rx2 : set9) {
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359544388L)) {
                                            C1RX.A00(fbUserSessionA064, c1rx2, j3);
                                        }
                                    }
                                    set9.clear();
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1126711925:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -1075922953:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -976745810:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackFail")) {
                                MsysThreadListObserverCallbackFail msysThreadListObserverCallbackFail = (MsysThreadListObserverCallbackFail) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCallbackFail, 0);
                                A04(msysThreadListObserverCallbackFail, false);
                                if (C24750yX.areEqual(msysThreadListObserverCallbackFail.A01, EnumC28011By.A0M.dbName)) {
                                    A02(this, msysThreadListObserverCallbackFail);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -957228683:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateEnd";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -926766786:
                            str8 = "com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentResume";
                            if (str.equals(str8)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -874870926:
                            str8 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.InboxFragmentOnLayout";
                            if (str.equals(str8)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -775900999:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -760654212:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateStart";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -744697351:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchRankScoreEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -733556539:
                            str9 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayRendered";
                            if (str.equals(str9)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -713574605:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayUnitViewModelReady";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -673418274:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -575338506:
                            str9 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnFrameDrawn";
                            if (str.equals(str9)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -489994521:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCreate")) {
                                MsysThreadListObserverCreate msysThreadListObserverCreate = (MsysThreadListObserverCreate) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCreate, 0);
                                A04(msysThreadListObserverCreate, true);
                                boolean zAreEqual = C24750yX.areEqual(msysThreadListObserverCreate.A00, EnumC28011By.A0M.dbName);
                                pRELoggingEvent = msysThreadListObserverCreate;
                                if (!zAreEqual) {
                                    return;
                                }
                                Context contextA007 = FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA007);
                                InterfaceC90234Iy interfaceC90234Iy7 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA007, null, 65552);
                                FbUserSession fbUserSession7 = C19p.A07;
                                FbUserSession fbUserSessionA065 = C1BN.A06(interfaceC90234Iy7);
                                C1P0 c1p02 = (C1P0) this.A00.A00.get();
                                C24750yX.A0G(fbUserSessionA065, 0);
                                C1P0.A01(fbUserSessionA065, c1p02, pRELoggingEvent);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -425292526:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -233693598:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayVisible")) {
                                C1Oq c1OqA0010 = A00();
                                C30651Ow c30651Ow7 = (C30651Ow) c1OqA0010.A0G.get();
                                if (c30651Ow7 != null) {
                                    AbstractC63122tM.A04(c30651Ow7, C56792gZ.A00, c1OqA0010, false);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -213989955:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.msys.event.MsysBootstrap";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -202656816:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -201784622:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackStart")) {
                                MsysThreadListObserverCallbackStart msysThreadListObserverCallbackStart = (MsysThreadListObserverCallbackStart) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCallbackStart, 0);
                                A04(msysThreadListObserverCallbackStart, true);
                                if (C24750yX.areEqual(msysThreadListObserverCallbackStart.A01, EnumC28011By.A0M.dbName)) {
                                    for (AbstractC63092tJ abstractC63092tJ : (Set) ((C1RT) this.A02.A00.get()).A01.getValue()) {
                                        for (Map.Entry entry : msysThreadListObserverCallbackStart.A04.entrySet()) {
                                            abstractC63092tJ.A0P((String) entry.getKey(), ((Number) entry.getValue()).intValue());
                                        }
                                        Iterator it8 = msysThreadListObserverCallbackStart.A03.entrySet().iterator();
                                        while (it8.hasNext()) {
                                            Map.Entry entryA13 = AnonymousClass001.A13(it8);
                                            abstractC63092tJ.A0X(AnonymousClass001.A0j(entryA13), AnonymousClass001.A1U(entryA13.getValue()));
                                        }
                                        Iterator it9 = msysThreadListObserverCallbackStart.A05.entrySet().iterator();
                                        while (it9.hasNext()) {
                                            Map.Entry entryA132 = AnonymousClass001.A13(it9);
                                            abstractC63092tJ.A0V(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
                                        }
                                    }
                                }
                                Context contextA008 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA008);
                                InterfaceC90234Iy interfaceC90234Iy8 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA008, null, 65552);
                                FbUserSession fbUserSession8 = C19p.A07;
                                FbUserSession fbUserSessionA066 = C1BN.A06(interfaceC90234Iy8);
                                C1P0 c1p03 = (C1P0) this.A00.A00.get();
                                C24750yX.A0G(fbUserSessionA066, 0);
                                C1P0.A02(c1p03, Long.valueOf(((PRELoggingEvent) msysThreadListObserverCallbackStart).A00), ((PRELoggingEvent) msysThreadListObserverCallbackStart).A01, msysThreadListObserverCallbackStart.A02);
                                if (c1p03.A01) {
                                    for (Map.Entry entry2 : msysThreadListObserverCallbackStart.A04.entrySet()) {
                                        c1p03.A0P(AbstractC10760Rg.A0Z("frist_", (String) entry2.getKey()), ((Number) entry2.getValue()).intValue());
                                    }
                                    c1p03.A01 = false;
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case -116738371:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 84213877:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityResume")) {
                                final ActivityResume activityResume = (ActivityResume) interfaceC872644c;
                                C24750yX.A0G(activityResume, 0);
                                A04(activityResume, false);
                                A03(activityResume);
                                Context contextA009 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA009);
                                InterfaceC90234Iy interfaceC90234Iy9 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA009, null, 65552);
                                FbUserSession fbUserSession9 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy9);
                                A00().A0B(activityResume);
                                final C1Oq c1OqA0011 = A00();
                                final C30651Ow c30651Ow8 = (C30651Ow) c1OqA0011.A0G.get();
                                if (c30651Ow8 != null) {
                                    ((Executor) c1OqA0011.A06.A00.get()).execute(new Runnable() { // from class: X.2e0
                                        public static final String __redex_internal_original_name = "AppStartSurfaceTTRCTracker$onActivityResume$1$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AbstractC63122tM.A06(c30651Ow8, ActivityResume.A00.A01, activityResume.A00);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 273395941:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart")) {
                                PRELoggingEvent pRELoggingEvent4 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent4, 0);
                                A04(pRELoggingEvent4, true);
                                pRELoggingEvent = pRELoggingEvent4;
                                if (FbInjector.A02 != null) {
                                }
                                C24750yX.A0C(contextA007);
                                InterfaceC90234Iy interfaceC90234Iy72 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA007, null, 65552);
                                FbUserSession fbUserSession72 = C19p.A07;
                                FbUserSession fbUserSessionA0652 = C1BN.A06(interfaceC90234Iy72);
                                C1P0 c1p022 = (C1P0) this.A00.A00.get();
                                C24750yX.A0G(fbUserSessionA0652, 0);
                                C1P0.A01(fbUserSessionA0652, c1p022, pRELoggingEvent);
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 284048027:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentRenderEnd";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 341357011:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnRecentSectionDataRendered";
                            if (str.equals(str3)) {
                                pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(pRELoggingEvent2, 0);
                                C24750yX.A0C(contextA00);
                                InterfaceC90234Iy interfaceC90234Iy10 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                FbUserSession fbUserSession10 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy10);
                                C1Oq c1OqA0012 = A00();
                                c30651Ow2 = (C30651Ow) c1OqA0012.A0G.get();
                                if (c30651Ow2 == null) {
                                }
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 452771458:
                            str9 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderEnd";
                            if (str.equals(str9)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 665100018:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 704196993:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 705919945:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 723374622:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionScoreSyncStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 846479751:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.appstart.events.IntentHandled";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 965242327:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateViewStart";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1004665171:
                            str8 = "com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentStop";
                            if (str.equals(str8)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1076518597:
                            str8 = "com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentPause";
                            if (str.equals(str8)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1138269310:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1151264606:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.ActiveUserLoadStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1164913119:
                            str7 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionError";
                            if (str.equals(str7)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1239835049:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedStart";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1398209189:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1507134352:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateViewEnd";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1516358626:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedEnd";
                            if (str.equals(str2)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1618492928:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchRankScoreStart";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1681184151:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionScoreSyncEnd";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1713832823:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.sharing.event.OnSuggestedSectionDataRendered";
                            if (str.equals(str3)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1752085066:
                            str6 = "com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStop";
                            if (str.equals(str6)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 1910663505:
                            str5 = "com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentVisible";
                            if (str.equals(str5)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 2031782729:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.ShowThread")) {
                                ShowThread showThread = (ShowThread) interfaceC872644c;
                                C24750yX.A0G(showThread, 0);
                                C1Oq c1OqA0013 = A00();
                                C30651Ow c30651Ow9 = (C30651Ow) c1OqA0013.A0G.get();
                                if (c30651Ow9 != null) {
                                    markerEditorA07 = c1OqA0013.A07(c30651Ow9);
                                    markerEditorA07.point(((PRELoggingEvent) showThread).A01, ((PRELoggingEvent) showThread).A00);
                                    markerEditorA07.annotate("thread_type", showThread.A00.A06.toString());
                                    markerEditorA07.annotate("navigation_source", showThread.A01);
                                    markerEditorA07.annotate("is_mtv", showThread.A02);
                                    markerEditorA07.markerEditingCompleted();
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 2054475156:
                            str4 = "com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnPossibleWarmStart";
                            if (str.equals(str4)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        case 2057604237:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete";
                            if (str.equals(str3)) {
                            }
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                        default:
                            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
                    }
                }
            };
        } else if (i == 3) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.23P
                public final C273418w A01 = C273518x.A00(16494);
                public boolean A00 = true;

                private final void A00(PRELoggingEvent pRELoggingEvent, String str) {
                    if (str != null) {
                        pRELoggingEvent.A02((QuickPerformanceLogger) this.A01.A00.get(), 269815980, str.hashCode());
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
                
                    if (r12.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.ShowThread") != false) goto L36;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00dd, code lost:
                
                    if (p000X.C24750yX.areEqual(r11.A00, "msys_thread_view") != false) goto L36;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x00df, code lost:
                
                    r10.A00 = true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00e1, code lost:
                
                    return;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0181  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x019b A[RETURN] */
                @Override // p000X.InterfaceC30531Og
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    MsysThreadViewObserverQueryEnd msysThreadViewObserverQueryEnd;
                    PRELoggingEvent pRELoggingEvent;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    switch (str.hashCode()) {
                        case -1390901805:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptEnd")) {
                                MessageListAdaptEnd messageListAdaptEnd = (MessageListAdaptEnd) interfaceC872644c;
                                C24750yX.A0G(messageListAdaptEnd, 0);
                                str2 = messageListAdaptEnd.A00;
                                pRELoggingEvent = messageListAdaptEnd;
                                A00(pRELoggingEvent, str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1342179076:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible")) {
                                FragmentInvisible fragmentInvisible = (FragmentInvisible) interfaceC872644c;
                                C24750yX.A0G(fragmentInvisible, 0);
                                if (!C24750yX.areEqual(fragmentInvisible.A00, "msys_thread_view")) {
                                    return;
                                }
                                ((QuickPerformanceLogger) this.A01.A00.get()).endAllInstancesOfMarker(269815980, (short) 4);
                                this.A00 = false;
                                return;
                            }
                            throw C18P.A0c(str);
                        case -908696742:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListAdaptStart")) {
                                MessageListAdaptStart messageListAdaptStart = (MessageListAdaptStart) interfaceC872644c;
                                C24750yX.A0G(messageListAdaptStart, 0);
                                str2 = messageListAdaptStart.A00;
                                pRELoggingEvent = messageListAdaptStart;
                                A00(pRELoggingEvent, str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -793703398:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd")) {
                                MsysThreadViewObserverQueryEnd msysThreadViewObserverQueryEnd2 = (MsysThreadViewObserverQueryEnd) interfaceC872644c;
                                C24750yX.A0G(msysThreadViewObserverQueryEnd2, 0);
                                str4 = msysThreadViewObserverQueryEnd2.A00;
                                boolean z = msysThreadViewObserverQueryEnd2.A02;
                                A00(msysThreadViewObserverQueryEnd2, str4);
                                if (z) {
                                    return;
                                }
                                str5 = "no load data change";
                                msysThreadViewObserverQueryEnd = msysThreadViewObserverQueryEnd2;
                                int iHashCode = str4 == null ? str4.hashCode() : 0;
                                C0M4 c0m4 = this.A01.A00;
                                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(269815980, iHashCode, "endAs", str5);
                                ((QuickPerformanceLogger) c0m4.get()).markerEnd(269815980, iHashCode, (short) 2, ((PRELoggingEvent) msysThreadViewObserverQueryEnd).A00, TimeUnit.MILLISECONDS);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -575338506:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnFrameDrawn";
                            if (str.equals(str3)) {
                                return;
                            }
                            throw C18P.A0c(str);
                        case -299375161:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagescontainer.MessagesContainerCreateViewStart";
                            if (str.equals(str3)) {
                            }
                            throw C18P.A0c(str);
                        case -100607978:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineEnd")) {
                                MessageListCombineEnd messageListCombineEnd = (MessageListCombineEnd) interfaceC872644c;
                                C24750yX.A0G(messageListCombineEnd, 0);
                                str4 = messageListCombineEnd.A00;
                                A00(messageListCombineEnd, str4);
                                if (messageListCombineEnd.A01) {
                                    return;
                                }
                                str5 = "no data change after message list combined";
                                msysThreadViewObserverQueryEnd = messageListCombineEnd;
                                if (str4 == null) {
                                }
                                C0M4 c0m42 = this.A01.A00;
                                ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(269815980, iHashCode, "endAs", str5);
                                ((QuickPerformanceLogger) c0m42.get()).markerEnd(269815980, iHashCode, (short) 2, ((PRELoggingEvent) msysThreadViewObserverQueryEnd).A00, TimeUnit.MILLISECONDS);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 452771458:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderEnd")) {
                                MessageListOnDataRenderEnd messageListOnDataRenderEnd = (MessageListOnDataRenderEnd) interfaceC872644c;
                                C24750yX.A0G(messageListOnDataRenderEnd, 0);
                                str4 = messageListOnDataRenderEnd.A01;
                                A00(messageListOnDataRenderEnd, str4);
                                str5 = "Data rendered";
                                msysThreadViewObserverQueryEnd = messageListOnDataRenderEnd;
                                if (str4 == null) {
                                }
                                C0M4 c0m422 = this.A01.A00;
                                ((QuickPerformanceLogger) c0m422.get()).markerAnnotate(269815980, iHashCode, "endAs", str5);
                                ((QuickPerformanceLogger) c0m422.get()).markerEnd(269815980, iHashCode, (short) 2, ((PRELoggingEvent) msysThreadViewObserverQueryEnd).A00, TimeUnit.MILLISECONDS);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 578027673:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.mailboxthreadsource.MailboxThreadSourceEnd";
                            if (str.equals(str3)) {
                            }
                            throw C18P.A0c(str);
                        case 704196993:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible")) {
                                FragmentVisible fragmentVisible = (FragmentVisible) interfaceC872644c;
                                C24750yX.A0G(fragmentVisible, 0);
                                break;
                            }
                            throw C18P.A0c(str);
                        case 911832675:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewAdapterCallback")) {
                                MsysThreadViewAdapterCallback msysThreadViewAdapterCallback = (MsysThreadViewAdapterCallback) interfaceC872644c;
                                C24750yX.A0G(msysThreadViewAdapterCallback, 0);
                                str4 = msysThreadViewAdapterCallback.A00;
                                str5 = "MsysThreadViewAdapterCallback";
                                A00(msysThreadViewAdapterCallback, str4);
                                msysThreadViewObserverQueryEnd = msysThreadViewAdapterCallback;
                                if (str4 == null) {
                                }
                                C0M4 c0m4222 = this.A01.A00;
                                ((QuickPerformanceLogger) c0m4222.get()).markerAnnotate(269815980, iHashCode, "endAs", str5);
                                ((QuickPerformanceLogger) c0m4222.get()).markerEnd(269815980, iHashCode, (short) 2, ((PRELoggingEvent) msysThreadViewObserverQueryEnd).A00, TimeUnit.MILLISECONDS);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1334783049:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnDataRenderStart")) {
                                MessageListOnDataRenderStart messageListOnDataRenderStart = (MessageListOnDataRenderStart) interfaceC872644c;
                                C24750yX.A0G(messageListOnDataRenderStart, 0);
                                str2 = messageListOnDataRenderStart.A01;
                                ((QuickPerformanceLogger) this.A01.A00.get()).markerAnnotate(269815980, str2 != null ? str2.hashCode() : 0, "threadType", messageListOnDataRenderStart.A00.A06.toString());
                                pRELoggingEvent = messageListOnDataRenderStart;
                                A00(pRELoggingEvent, str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1446921376:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.mailboxthreadsource.MailboxThreadSourceStart";
                            if (str.equals(str3)) {
                            }
                            throw C18P.A0c(str);
                        case 1523695488:
                            str3 = "com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagescontainer.MessagesContainerCreateViewEnd";
                            if (str.equals(str3)) {
                            }
                            throw C18P.A0c(str);
                        case 1768322017:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart")) {
                                MsysThreadViewObserverQueryStart msysThreadViewObserverQueryStart = (MsysThreadViewObserverQueryStart) interfaceC872644c;
                                C24750yX.A0G(msysThreadViewObserverQueryStart, 0);
                                String str6 = msysThreadViewObserverQueryStart.A00;
                                int iHashCode2 = str6.hashCode();
                                if (this.A00) {
                                    C0M4 c0m43 = this.A01.A00;
                                    if (((QuickPerformanceLogger) c0m43.get()).isMarkerOn(269815980, iHashCode2)) {
                                        return;
                                    }
                                    ((QuickPerformanceLogger) c0m43.get()).markerStartWithCancelPolicy(269815980, true, iHashCode2, ((PRELoggingEvent) msysThreadViewObserverQueryStart).A00, TimeUnit.MILLISECONDS);
                                    A00(msysThreadViewObserverQueryStart, str6);
                                    ((QuickPerformanceLogger) c0m43.get()).markerAnnotate(269815980, iHashCode2, msysThreadViewObserverQueryStart.toString(), str6);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 2031782729:
                            break;
                        case 2113089757:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListCombineStart")) {
                                MessageListCombineStart messageListCombineStart = (MessageListCombineStart) interfaceC872644c;
                                C24750yX.A0G(messageListCombineStart, 0);
                                str2 = messageListCombineStart.A00;
                                pRELoggingEvent = messageListCombineStart;
                                A00(pRELoggingEvent, str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        default:
                            throw C18P.A0c(str);
                    }
                }
            };
        } else if (i == 4) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.2B5
                public final C273418w A00 = C273518x.A00(16494);

                private final void A00(PRELoggingEvent pRELoggingEvent, String str) {
                    if (str != null) {
                        pRELoggingEvent.A02((QuickPerformanceLogger) this.A00.A00.get(), 269816131, str.hashCode());
                    }
                }

                private final void A01(String str, String str2, String str3) {
                    if (str != null) {
                        ((QuickPerformanceLogger) this.A00.A00.get()).markerAnnotate(269816131, str.hashCode(), str2, str3);
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:70:0x0211  */
                /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
                @Override // p000X.InterfaceC30531Og
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    short s;
                    String str8;
                    String strValueOf;
                    String str9;
                    MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd;
                    PRELoggingEvent pRELoggingEvent;
                    MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd2;
                    MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd3;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    switch (str.hashCode()) {
                        case -1425425890:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd")) {
                                MsysThreadListObserverQueryEnd msysThreadListObserverQueryEnd4 = (MsysThreadListObserverQueryEnd) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverQueryEnd4, 0);
                                str2 = msysThreadListObserverQueryEnd4.A00;
                                boolean z = msysThreadListObserverQueryEnd4.A02;
                                int iHashCode = str2.hashCode();
                                A00(msysThreadListObserverQueryEnd4, str2);
                                ((QuickPerformanceLogger) this.A00.A00.get()).markerAnnotate(269816131, iHashCode, "is_observer_data_changed", z);
                                if (z) {
                                    return;
                                }
                                str3 = "no_observer_data_change";
                                msysThreadListObserverQueryEnd = msysThreadListObserverQueryEnd4;
                                s = 2;
                                msysThreadListObserverQueryEnd2 = msysThreadListObserverQueryEnd;
                                if (str2 == null) {
                                    A01(str2, "end_reason", str3);
                                    ((QuickPerformanceLogger) this.A00.A00.get()).markerEnd(269816131, str2.hashCode(), s, ((PRELoggingEvent) msysThreadListObserverQueryEnd2).A00, TimeUnit.MILLISECONDS);
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1325033159:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered")) {
                                OnInboxDataRendered onInboxDataRendered = (OnInboxDataRendered) interfaceC872644c;
                                C24750yX.A0G(onInboxDataRendered, 0);
                                str2 = onInboxDataRendered.A01;
                                A00(onInboxDataRendered, str2);
                                A01(str2, "is_data_changed", String.valueOf(onInboxDataRendered.A02));
                                A01(str2, "is_mounted", String.valueOf(onInboxDataRendered.A03));
                                A01(str2, "inbox_unit_items_size", String.valueOf(onInboxDataRendered.A00));
                                str3 = "OnInboxDataRendered";
                                msysThreadListObserverQueryEnd = onInboxDataRendered;
                                s = 2;
                                msysThreadListObserverQueryEnd2 = msysThreadListObserverQueryEnd;
                                if (str2 == null) {
                                }
                            }
                            throw C18P.A0c(str);
                        case -1278434485:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackEnd")) {
                                MsysThreadListObserverCallbackEnd msysThreadListObserverCallbackEnd = (MsysThreadListObserverCallbackEnd) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCallbackEnd, 0);
                                str4 = msysThreadListObserverCallbackEnd.A00;
                                pRELoggingEvent = msysThreadListObserverCallbackEnd;
                                A00(pRELoggingEvent, str4);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -976745810:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackFail")) {
                                MsysThreadListObserverCallbackFail msysThreadListObserverCallbackFail = (MsysThreadListObserverCallbackFail) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCallbackFail, 0);
                                str2 = msysThreadListObserverCallbackFail.A00;
                                A00(msysThreadListObserverCallbackFail, str2);
                                str3 = msysThreadListObserverCallbackFail.A02;
                                msysThreadListObserverQueryEnd3 = msysThreadListObserverCallbackFail;
                                s = 3;
                                msysThreadListObserverQueryEnd2 = msysThreadListObserverQueryEnd3;
                                if (str2 == null) {
                                }
                            }
                            throw C18P.A0c(str);
                        case -281699627:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemNewResult")) {
                                ThreadListItemNewResult threadListItemNewResult = (ThreadListItemNewResult) interfaceC872644c;
                                C24750yX.A0G(threadListItemNewResult, 0);
                                str4 = threadListItemNewResult.A00;
                                pRELoggingEvent = threadListItemNewResult;
                                A00(pRELoggingEvent, str4);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -201784622:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCallbackStart")) {
                                MsysThreadListObserverCallbackStart msysThreadListObserverCallbackStart = (MsysThreadListObserverCallbackStart) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverCallbackStart, 0);
                                str4 = msysThreadListObserverCallbackStart.A00;
                                pRELoggingEvent = msysThreadListObserverCallbackStart;
                                A00(pRELoggingEvent, str4);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -38334497:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsEnd")) {
                                ThreadListItemSupplierGetInboxItemsEnd threadListItemSupplierGetInboxItemsEnd = (ThreadListItemSupplierGetInboxItemsEnd) interfaceC872644c;
                                C24750yX.A0G(threadListItemSupplierGetInboxItemsEnd, 0);
                                str4 = threadListItemSupplierGetInboxItemsEnd.A00;
                                pRELoggingEvent = threadListItemSupplierGetInboxItemsEnd;
                                A00(pRELoggingEvent, str4);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 31434184:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadSuccess")) {
                                ThreadListLoadSuccess threadListLoadSuccess = (ThreadListLoadSuccess) interfaceC872644c;
                                C24750yX.A0G(threadListLoadSuccess, 0);
                                str5 = threadListLoadSuccess.A00;
                                A00(threadListLoadSuccess, str5);
                                str6 = "load_type";
                                str7 = threadListLoadSuccess.A01;
                                A01(str5, str6, str7);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 273395941:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart")) {
                                MsysThreadListObserverQueryStart msysThreadListObserverQueryStart = (MsysThreadListObserverQueryStart) interfaceC872644c;
                                C24750yX.A0G(msysThreadListObserverQueryStart, 0);
                                String str10 = msysThreadListObserverQueryStart.A00;
                                int iHashCode2 = str10.hashCode();
                                C0M4 c0m4 = this.A00.A00;
                                if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(269816131, iHashCode2)) {
                                    return;
                                }
                                ((QuickPerformanceLogger) c0m4.get()).markerStartWithCancelPolicy(269816131, true, iHashCode2, ((PRELoggingEvent) msysThreadListObserverQueryStart).A00, TimeUnit.MILLISECONDS);
                                A00(msysThreadListObserverQueryStart, str10);
                                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(269816131, iHashCode2, "dataInstanceKey", str10);
                                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(269816131, iHashCode2, "folder_name", msysThreadListObserverQueryStart.A01);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 295883579:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.InboxLoaderResultCreationSuccess")) {
                                InboxLoaderResultCreationSuccess inboxLoaderResultCreationSuccess = (InboxLoaderResultCreationSuccess) interfaceC872644c;
                                C24750yX.A0G(inboxLoaderResultCreationSuccess, 0);
                                str5 = inboxLoaderResultCreationSuccess.A00;
                                A00(inboxLoaderResultCreationSuccess, str5);
                                A01(str5, "finder_key", inboxLoaderResultCreationSuccess.A01);
                                str6 = "reason";
                                str7 = inboxLoaderResultCreationSuccess.A02;
                                A01(str5, str6, str7);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 356088853:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadCancel")) {
                                ThreadListLoadCancel threadListLoadCancel = (ThreadListLoadCancel) interfaceC872644c;
                                C24750yX.A0G(threadListLoadCancel, 0);
                                str2 = threadListLoadCancel.A00;
                                A00(threadListLoadCancel, str2);
                                A01(str2, "load_more_state", threadListLoadCancel.A01);
                                str3 = "ThreadListLoadCancel";
                                s = 4;
                                msysThreadListObserverQueryEnd2 = threadListLoadCancel;
                                if (str2 == null) {
                                }
                            }
                            throw C18P.A0c(str);
                        case 581705854:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnBroadcastThreadListUpdated")) {
                                OnBroadcastThreadListUpdated onBroadcastThreadListUpdated = (OnBroadcastThreadListUpdated) interfaceC872644c;
                                C24750yX.A0G(onBroadcastThreadListUpdated, 0);
                                str8 = onBroadcastThreadListUpdated.A00;
                                A00(onBroadcastThreadListUpdated, str8);
                                strValueOf = String.valueOf(onBroadcastThreadListUpdated.A01);
                                str9 = "is_unread_count_changed";
                                A01(str8, str9, strValueOf);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 965527912:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRenderStart")) {
                                OnInboxDataRenderStart onInboxDataRenderStart = (OnInboxDataRenderStart) interfaceC872644c;
                                C24750yX.A0G(onInboxDataRenderStart, 0);
                                str8 = onInboxDataRenderStart.A00;
                                A00(onInboxDataRenderStart, str8);
                                A01(str8, "is_async", String.valueOf(onInboxDataRenderStart.A02));
                                strValueOf = onInboxDataRenderStart.A01;
                                str9 = "update_list_reason";
                                A01(str8, str9, strValueOf);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1521592331:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.PartialFetchThreadListResult")) {
                                PartialFetchThreadListResult partialFetchThreadListResult = (PartialFetchThreadListResult) interfaceC872644c;
                                C24750yX.A0G(partialFetchThreadListResult, 0);
                                str2 = partialFetchThreadListResult.A00;
                                A00(partialFetchThreadListResult, str2);
                                str3 = "cut_by_different_paths";
                                msysThreadListObserverQueryEnd = partialFetchThreadListResult;
                                s = 2;
                                msysThreadListObserverQueryEnd2 = msysThreadListObserverQueryEnd;
                                if (str2 == null) {
                                }
                            }
                            throw C18P.A0c(str);
                        case 1828362854:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsStart")) {
                                ThreadListItemSupplierGetInboxItemsStart threadListItemSupplierGetInboxItemsStart = (ThreadListItemSupplierGetInboxItemsStart) interfaceC872644c;
                                C24750yX.A0G(threadListItemSupplierGetInboxItemsStart, 0);
                                str4 = threadListItemSupplierGetInboxItemsStart.A00;
                                pRELoggingEvent = threadListItemSupplierGetInboxItemsStart;
                                A00(pRELoggingEvent, str4);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1846267769:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadFail")) {
                                ThreadListLoadFail threadListLoadFail = (ThreadListLoadFail) interfaceC872644c;
                                C24750yX.A0G(threadListLoadFail, 0);
                                str2 = threadListLoadFail.A00;
                                A00(threadListLoadFail, str2);
                                boolean z2 = threadListLoadFail.A03;
                                A01(str2, "is_retry", String.valueOf(z2));
                                A01(str2, "load_type", threadListLoadFail.A02);
                                if (z2) {
                                    return;
                                }
                                A01(str2, "error_info", threadListLoadFail.A01);
                                str3 = "ThreadListLoadFail";
                                msysThreadListObserverQueryEnd3 = threadListLoadFail;
                                s = 3;
                                msysThreadListObserverQueryEnd2 = msysThreadListObserverQueryEnd3;
                                if (str2 == null) {
                                }
                            }
                            throw C18P.A0c(str);
                        default:
                            throw C18P.A0c(str);
                    }
                }
            };
        } else if (i == 5) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.1VH
                public final C273418w A00 = C273518x.A00(67763);

                @Override // p000X.InterfaceC30531Og
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1159432442) {
                        if (iHashCode != -213989955) {
                            if (iHashCode == 19839952 && str.equals("com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification")) {
                                OnNotification onNotification = (OnNotification) interfaceC872644c;
                                C24750yX.A0G(onNotification, 0);
                                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA00);
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                FbUserSession fbUserSession = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                C0M4 c0m4 = this.A00.A00;
                                C1VK c1vk = (C1VK) c0m4.get();
                                C30651Ow c30651Ow = c1vk.A00;
                                if (c30651Ow != null) {
                                    c1vk.A08(c30651Ow, onNotification, false);
                                }
                                C1VK c1vk2 = (C1VK) c0m4.get();
                                C30651Ow c30651Ow2 = c1vk2.A00;
                                if (c30651Ow2 != null) {
                                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c1vk2.A02.A00.get();
                                    int i2 = c30651Ow2.A01;
                                    quickPerformanceLogger.markerAnnotate(i2, "notif_type", onNotification.A01);
                                    MPLTracker.endInteraction(i2, c30651Ow2.A00, (short) 2, ((PRELoggingEvent) onNotification).A00);
                                    return;
                                }
                                return;
                            }
                        } else if (str.equals("com.facebook.messaging.analytics.ttrc.surface.msys.event.MsysBootstrap")) {
                            PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                            C24750yX.A0G(pRELoggingEvent, 0);
                            String.valueOf(pRELoggingEvent);
                            Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                            C24750yX.A0C(contextA002);
                            InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                            FbUserSession fbUserSession2 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy2);
                            C1VK c1vk3 = (C1VK) this.A00.A00.get();
                            C30651Ow c30651Ow3 = c1vk3.A00;
                            if (c30651Ow3 != null) {
                                c1vk3.A08(c30651Ow3, pRELoggingEvent, false);
                                return;
                            }
                            return;
                        }
                    } else if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnColdStart")) {
                        final OnColdStart onColdStart = (OnColdStart) interfaceC872644c;
                        C24750yX.A0G(onColdStart, 0);
                        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA003);
                        InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA003, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy3);
                        final C1VK c1vk4 = (C1VK) this.A00.A00.get();
                        C24750yX.A0G(fbUserSessionA06, 0);
                        BackgroundStartupDetector.Companion.A04(new C0KI() { // from class: X.1VL
                            @Override // p000X.C0KI
                            public final void Bw7(int i3, boolean z) {
                                C1VK c1vk5 = c1vk4;
                                C08600Gd c08600Gd = C08600Gd.A00;
                                String str2 = c08600Gd.A09;
                                if (C24750yX.areEqual(str2, "com.facebook.push.fbnslite.FbPushSdkFbnsReceiverShim") || C24750yX.areEqual(str2, "com.google.firebase.iid.FirebaseInstanceIdReceiver")) {
                                    C30651Ow c30651Ow4 = new C30651Ow(1034948195, 0, 0L);
                                    c1vk5.A00 = c30651Ow4;
                                    long j = onColdStart.A00;
                                    C34A c34a = new C34A(c1vk5, 2);
                                    c30651Ow4.A03.clear();
                                    MPLTracker.startInteraction(1034948195, 0, j, c34a);
                                    MarkerEditor markerEditorA07 = c1vk5.A07(c30651Ow4);
                                    markerEditorA07.annotate("first_component_type", c08600Gd.A0A);
                                    markerEditorA07.annotate("first_component_name", c08600Gd.A09);
                                    markerEditorA07.annotate("first_intent_action", c08600Gd.A0B);
                                    markerEditorA07.annotate("start_reason", c08600Gd.A0C);
                                    markerEditorA07.annotate("bsd_cold_start_mode", i3);
                                    markerEditorA07.annotate("bsd_is_background", z);
                                    markerEditorA07.markerEditingCompleted();
                                    C1VK.A00(c1vk5);
                                }
                                C1VK.A00(c1vk5);
                                OnColdStart onColdStart2 = onColdStart;
                                C30651Ow c30651Ow5 = c1vk5.A00;
                                if (c30651Ow5 != null) {
                                    c1vk5.A08(c30651Ow5, onColdStart2, false);
                                }
                            }
                        });
                        return;
                    }
                    throw C18P.A0c(str);
                }
            };
        } else if (i == 6) {
            c42701KHt = new C1P7();
        } else if (i == 7) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.1sX
                public final C273418w A00 = C273518x.A00(67764);

                @Override // p000X.InterfaceC30531Og
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    C28051Cd c28051Cd;
                    C48c c48cEdit;
                    long j;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    int iHashCode = str.hashCode();
                    if (iHashCode == -100951134) {
                        if (str.equals("com.facebook.messaging.analytics.ttrc.surface.connectivity.event.ConnectionStateUpdate")) {
                            ConnectionStateUpdate connectionStateUpdate = (ConnectionStateUpdate) interfaceC872644c;
                            C24750yX.A0G(connectionStateUpdate, 0);
                            String.valueOf(connectionStateUpdate);
                            C41941sa c41941sa = (C41941sa) this.A00.A00.get();
                            ConcurrentHashMap concurrentHashMap = c41941sa.A02;
                            EnumC41891sT enumC41891sT = connectionStateUpdate.A01;
                            concurrentHashMap.put(enumC41891sT, connectionStateUpdate);
                            if (connectionStateUpdate.A02 != C0RG.A01 || !((Boolean) c41941sa.A04.getValue()).booleanValue()) {
                                return;
                            }
                            int iOrdinal = enumC41891sT.ordinal();
                            c28051Cd = iOrdinal != 0 ? iOrdinal != 1 ? C1DM.A2g : C1DM.A19 : C1DM.A0V;
                            c48cEdit = ((FbSharedPreferences) c41941sa.A01.A00.get()).edit();
                            j = connectionStateUpdate.A00;
                            c48cEdit.CkB(c28051Cd, j);
                        }
                        throw C18P.A0c(str);
                    }
                    if (iHashCode != 19839952) {
                        if (iHashCode == 791406030 && str.equals("com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate")) {
                            SyncGroupStatusUpdate syncGroupStatusUpdate = (SyncGroupStatusUpdate) interfaceC872644c;
                            C24750yX.A0G(syncGroupStatusUpdate, 0);
                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                            C24750yX.A0C(contextA00);
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                            FbUserSession fbUserSession = C19p.A07;
                            C1BN.A06(interfaceC90234Iy);
                            C41941sa c41941sa2 = (C41941sa) this.A00.A00.get();
                            AbstractMap abstractMap = (AbstractMap) c41941sa2.A05.getValue();
                            int i2 = syncGroupStatusUpdate.A00;
                            abstractMap.put(Integer.valueOf(i2), syncGroupStatusUpdate);
                            if (syncGroupStatusUpdate.A01 != 2 || !((Boolean) c41941sa2.A04.getValue()).booleanValue()) {
                                return;
                            }
                            if (i2 == 1) {
                                c48cEdit = ((FbSharedPreferences) c41941sa2.A01.A00.get()).edit();
                                c28051Cd = C1DM.A2N;
                            } else {
                                if (i2 != 10000) {
                                    return;
                                }
                                c48cEdit = ((FbSharedPreferences) c41941sa2.A01.A00.get()).edit();
                                c28051Cd = C1DM.A02;
                            }
                            j = syncGroupStatusUpdate.A02;
                            c48cEdit.CkB(c28051Cd, j);
                        }
                    } else if (str.equals("com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification")) {
                        OnNotification onNotification = (OnNotification) interfaceC872644c;
                        C24750yX.A0G(onNotification, 0);
                        String str2 = onNotification.A01;
                        String.valueOf(str2);
                        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA002);
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        C41941sa c41941sa3 = (C41941sa) this.A00.A00.get();
                        c41941sa3.A03.put(str2, onNotification);
                        c41941sa3.A00 = onNotification;
                        if (!((Boolean) c41941sa3.A04.getValue()).booleanValue()) {
                            return;
                        }
                        C0M4 c0m4 = c41941sa3.A01.A00;
                        C48c c48cEdit2 = ((FbSharedPreferences) c0m4.get()).edit();
                        C28051Cd c28051Cd2 = C1DM.A2G;
                        long j2 = onNotification.A00;
                        c48cEdit2.CkB(c28051Cd2, j2);
                        c48cEdit2.commit();
                        if (!C24750yX.areEqual(str2, "secure_message_over_wa")) {
                            return;
                        }
                        c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
                        c48cEdit.CkB(C1DM.A2F, j2);
                    }
                    throw C18P.A0c(str);
                    c48cEdit.commit();
                }
            };
        } else if (i == 8) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.3UN
                public final C273418w A00 = C273518x.A00(16494);

                public static String A00(Integer num) {
                    switch (num.intValue()) {
                        case 0:
                            return "results_rendered";
                        case 1:
                            return "navigate_away";
                        case 2:
                            return AbstractC36434HSp.A00(124);
                        case 3:
                            return "server_error";
                        default:
                            return XplatRemoteAsset.UNKNOWN;
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
                /* JADX WARN: Type inference failed for: r14v3, types: [com.facebook.xapp.messaging.pre.event.PRELoggingEvent, java.lang.Object] */
                @Override // p000X.InterfaceC30531Og
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    String strA0z;
                    String str2;
                    SearchInConversationQuerySearchStart searchInConversationQuerySearchStart;
                    short s;
                    boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
                    switch (str.hashCode()) {
                        case -1235861622:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchStart")) {
                                SearchInConversationQuerySearchStart searchInConversationQuerySearchStart2 = (SearchInConversationQuerySearchStart) interfaceC872644c;
                                C24750yX.A0G(searchInConversationQuerySearchStart2, 0);
                                if (C273418w.A0C(this.A00).isMarkerOn(804272422)) {
                                    C273418w.A0C(this.A00).endAllInstancesOfMarker(804272422, (short) 4);
                                }
                                C273418w.A0C(this.A00).markerStart(804272422, 0, ((PRELoggingEvent) searchInConversationQuerySearchStart2).A00, TimeUnit.MILLISECONDS);
                                MarkerEditor markerEditorWithMarker = C273418w.A0C(this.A00).withMarker(804272422);
                                markerEditorWithMarker.annotate(AbstractC93724aA.A00(100), searchInConversationQuerySearchStart2.A02);
                                ThreadKey threadKey = searchInConversationQuerySearchStart2.A00;
                                if (threadKey == null || (strA0z = threadKey.A0z()) == null) {
                                    strA0z = "";
                                }
                                markerEditorWithMarker.annotate("thread_key", strA0z);
                                markerEditorWithMarker.annotate("is_any_advanced_crypto_type", threadKey != null ? threadKey.A15() : false);
                                markerEditorWithMarker.annotate("consistent_thread_fbid", String.valueOf(searchInConversationQuerySearchStart2.A01));
                                markerEditorWithMarker.markerEditingCompleted();
                                searchInConversationQuerySearchStart = searchInConversationQuerySearchStart2;
                                C273418w.A0C(this.A00).markerPoint(804272422, AbstractC10760Rg.A0Z(((PRELoggingEvent) searchInConversationQuerySearchStart).A01, ((PRELoggingEvent) searchInConversationQuerySearchStart).A02), ((PRELoggingEvent) searchInConversationQuerySearchStart).A00, TimeUnit.MILLISECONDS);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1011027188:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchServerRequest";
                            if (str.equals(str2)) {
                                ?? r14 = (PRELoggingEvent) interfaceC872644c;
                                C24750yX.A0G(r14, 0);
                                searchInConversationQuerySearchStart = r14;
                                C273418w.A0C(this.A00).markerPoint(804272422, AbstractC10760Rg.A0Z(((PRELoggingEvent) searchInConversationQuerySearchStart).A01, ((PRELoggingEvent) searchInConversationQuerySearchStart).A02), ((PRELoggingEvent) searchInConversationQuerySearchStart).A00, TimeUnit.MILLISECONDS);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1330005628:
                            str2 = "com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchServerResponse";
                            if (str.equals(str2)) {
                            }
                            throw C18P.A0c(str);
                        case 2135010819:
                            if (str.equals("com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchEnd")) {
                                SearchInConversationQuerySearchEnd searchInConversationQuerySearchEnd = (SearchInConversationQuerySearchEnd) interfaceC872644c;
                                C24750yX.A0G(searchInConversationQuerySearchEnd, 0);
                                QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
                                String strA0Z = AbstractC10760Rg.A0Z(((PRELoggingEvent) searchInConversationQuerySearchEnd).A01, searchInConversationQuerySearchEnd.A02);
                                long j = ((PRELoggingEvent) searchInConversationQuerySearchEnd).A00;
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                quickPerformanceLoggerA0C.markerPoint(804272422, strA0Z, j, timeUnit);
                                Integer num = searchInConversationQuerySearchEnd.A01;
                                int iIntValue = num.intValue();
                                C273418w c273418w = this.A00;
                                if (iIntValue == 0) {
                                    C273418w.A0C(c273418w).markerAnnotate(804272422, "initial_search_results_count", searchInConversationQuerySearchEnd.A00);
                                    C273418w.A0C(this.A00).markerAnnotate(804272422, "end_reason", A00(num));
                                    s = 2;
                                } else if (iIntValue != zA0Q) {
                                    C273418w.A0C(c273418w).markerAnnotate(804272422, "end_reason", A00(num));
                                    s = 3;
                                } else {
                                    if (!C273418w.A0C(c273418w).isMarkerOn(804272422)) {
                                        return;
                                    }
                                    C273418w.A0C(this.A00).markerAnnotate(804272422, "end_reason", A00(num));
                                    s = 4;
                                }
                                C273418w.A0C(this.A00).markerEnd(804272422, s, j, timeUnit);
                                return;
                            }
                            throw C18P.A0c(str);
                        default:
                            throw C18P.A0c(str);
                    }
                }
            };
        } else if (i == 9) {
            c42701KHt = new C23R();
        } else if (i == 10) {
            c42701KHt = new C5OX();
        } else if (i == 11) {
            c42701KHt = new InterfaceC30531Og() { // from class: X.3UK
                public final C273418w A00 = C273518x.A00(67814);
                public final C273418w A01 = C273518x.A00(66918);
                public final C273418w A02 = C273518x.A00(67818);

                @Override // p000X.InterfaceC30531Og
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    C24750yX.A0I(interfaceC872644c, str);
                    if (!str.equals("com.facebook.messaging.analytics.ttrc.surface.maa.event.LaunchCAAStartupScreen")) {
                        throw C18P.A0c(str);
                    }
                    PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                    C24750yX.A0G(pRELoggingEvent, 0);
                    String str2 = pRELoggingEvent.A01;
                    ((AbstractC63092tJ) C273418w.A0D(this.A00)).A0F(str2);
                    ((AbstractC63092tJ) C273418w.A0D(this.A02)).A0F(str2);
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(this.A01);
                    FbUserSession fbUserSession = C19p.A07;
                    messagingPerformanceLogger.A0j(str2);
                }
            };
        } else {
            if (i != 12) {
                throw C18N.A16();
            }
            c42701KHt = new C42701KHt();
        }
        return c42701KHt;
    }
}
