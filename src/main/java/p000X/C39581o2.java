package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.communitymessaging.selectivesync.threadlist.eventhandler.SelectiveSyncThreadListHandler$SavedSyncStateData;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetFragment;
import com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxEventsConfigProviderImpl;
import com.facebook.messaging.inbox.loader.event.OnInboxDataChanged;
import com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateEnd;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.publicchats.invites.notification.fragment.ChannelInviteTurnOffBottomsheetFragment;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.eastereggs.C0204x8922d262;
import com.facebook.presence.note.eastereggs.NotesEasterEggManager$fetchServerConfigs$2;
import com.facebook.presence.note.tray.C0214x35d821c0;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState;
import com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered;
import com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged;
import com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterInit;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.1o2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39581o2 implements C4EK, C4F9 {
    public static final Map A0b;
    public C39781oO A00;
    public C39761oM A01;
    public C39921oe A02;
    public C39931of A03;
    public C39831oT A04;
    public C39711oH A05;
    public C39731oJ A06;
    public C39721oI A07;
    public C39741oK A08;
    public C39601o4 A09;
    public C39601o4 A0A;
    public C39851oV A0B;
    public C39751oL A0C;
    public C39671oD A0D;
    public C39801oQ A0E;
    public C39961oi A0F;
    public C39681oE A0G;
    public C39841oU A0H;
    public C39591o3 A0I;
    public C39991ol A0J;
    public C39981ok A0K;
    public C1o6 A0L;
    public C39941og A0M;
    public C39891oa A0N;
    public C39651oB A0O;
    public C39641oA A0P;
    public C39771oN A0Q;
    public C39791oP A0R;
    public C39661oC A0S;
    public C39951oh A0T;
    public C39631o8 A0U;
    public C39811oR A0V;
    public C39901ob A0W;
    public C39911oc A0X;
    public C39881oZ A0Y;
    public C39861oX A0Z;
    public final /* synthetic */ InboxEventsConfigProviderImpl A0a;

    static {
        C03R[] c03rArr = new C03R[28];
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(3), new C1OS(12)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadListAfterDraw", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateEnd", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(31)), 1))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnPause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(3), new C1OS(4)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(32)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(3), new C1OS(4), new C1OS(12), new C1OS(16)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(29)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(32)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(51), new C1OS(52)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(4), new C1OS(7), new C1OS(8), new C1OS(9), new C1OS(12), new C1OS(15), new C1OS(16), new C1OS(18)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(19), new C1OS(20), new C1OS(21), new C1OS(22), new C1OS(23), new C1OS(24), new C1OS(25), new C1OS(27), new C1OS(29)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(32), new C1OS(33), new C1OS(34), new C1OS(42), new C1OS(43), new C1OS(44)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(51), new C1OS(52)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(3)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(53), new C1OS(54)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(8), new C1OS(14)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(19), new C1OS(26), new C1OS(28), new C1OS(30)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(35), new C1OS(36), new C1OS(37), new C1OS(38), new C1OS(39), new C1OS(40), new C1OS(41), new C1OS(45), new C1OS(46), new C1OS(47), new C1OS(48), new C1OS(49), new C1OS(50)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnBeforeCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(13)), 0))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(6), new C1OS(10)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(32)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.xapp.messaging.tray.events.OnInboxTrayVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.tray.events.OnInboxTrayInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.messaging.inbox.loader.event.OnInboxDataChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(11), new C1OS(12)), 0))), new C03R("com.facebook.xapp.messaging.events.common.data.RefreshCurrentData", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3))), new C03R("com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadListTailFetchLoading", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1), new C1OS(8), new C1OS(14), new C1OS(15)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(26), new C1OS(28)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(48)), 2))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnResume", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4), new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterInit", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(6), new C1OS(10)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(32)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(17)), 0))), new C03R("com.facebook.xapp.messaging.events.common.data.OnDataChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 3))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadListFilterVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 4))), new C03R("com.facebook.orca.threadview.events.OnNewLoaderResult", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(54)), 4)))}, 0, c03rArr, 0, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(54)), 4)))}, 0, c03rArr, 27, 1);
        A0b = C05A.A0D(c03rArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0208 A[PHI: r0 r1
      0x0208: PHI (r0v5 java.lang.String) = 
      (r0v4 java.lang.String)
      (r0v7 java.lang.String)
      (r0v8 java.lang.String)
      (r0v9 java.lang.String)
      (r0v10 java.lang.String)
      (r0v14 java.lang.String)
      (r0v16 java.lang.String)
      (r0v18 java.lang.String)
      (r0v20 java.lang.String)
      (r0v22 java.lang.String)
      (r0v24 java.lang.String)
      (r0v25 java.lang.String)
      (r0v27 java.lang.String)
      (r0v29 java.lang.String)
      (r0v31 java.lang.String)
      (r0v33 java.lang.String)
      (r0v35 java.lang.String)
      (r0v37 java.lang.String)
      (r0v39 java.lang.String)
      (r0v41 java.lang.String)
      (r0v43 java.lang.String)
      (r0v45 java.lang.String)
      (r0v47 java.lang.String)
      (r0v49 java.lang.String)
      (r0v51 java.lang.String)
      (r0v53 java.lang.String)
      (r0v55 java.lang.String)
      (r0v57 java.lang.String)
      (r0v59 java.lang.String)
      (r0v61 java.lang.String)
      (r0v63 java.lang.String)
      (r0v65 java.lang.String)
      (r0v67 java.lang.String)
     binds: [B:3:0x0035, B:5:0x0041, B:7:0x004d, B:9:0x0059, B:11:0x0066, B:15:0x007e, B:17:0x008b, B:19:0x0099, B:21:0x00a7, B:23:0x00b5, B:25:0x00c3, B:27:0x00cf, B:29:0x00dd, B:31:0x00eb, B:33:0x00f9, B:35:0x0107, B:37:0x0115, B:39:0x0123, B:41:0x0131, B:43:0x013f, B:45:0x014d, B:47:0x015b, B:49:0x0169, B:51:0x0177, B:53:0x0185, B:55:0x0193, B:57:0x01a1, B:59:0x01af, B:61:0x01bd, B:63:0x01cb, B:65:0x01d9, B:67:0x01e7, B:69:0x01f5] A[DONT_GENERATE, DONT_INLINE]
      0x0208: PHI (r1v3 java.lang.Object) = 
      (r1v2 java.lang.Object)
      (r1v5 java.lang.Object)
      (r1v7 java.lang.Object)
      (r1v9 java.lang.Object)
      (r1v11 java.lang.Object)
      (r1v13 java.lang.Object)
      (r1v15 java.lang.Object)
      (r1v17 java.lang.Object)
      (r1v19 java.lang.Object)
      (r1v21 java.lang.Object)
      (r1v23 java.lang.Object)
      (r1v25 java.lang.Object)
      (r1v27 java.lang.Object)
      (r1v29 java.lang.Object)
      (r1v31 java.lang.Object)
      (r1v33 java.lang.Object)
      (r1v35 java.lang.Object)
      (r1v37 java.lang.Object)
      (r1v39 java.lang.Object)
      (r1v41 java.lang.Object)
      (r1v43 java.lang.Object)
      (r1v45 java.lang.Object)
      (r1v47 java.lang.Object)
      (r1v49 java.lang.Object)
      (r1v51 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v55 java.lang.Object)
      (r1v57 java.lang.Object)
      (r1v59 java.lang.Object)
      (r1v61 java.lang.Object)
      (r1v63 java.lang.Object)
      (r1v65 java.lang.Object)
      (r1v67 java.lang.Object)
     binds: [B:3:0x0035, B:5:0x0041, B:7:0x004d, B:9:0x0059, B:11:0x0066, B:15:0x007e, B:17:0x008b, B:19:0x0099, B:21:0x00a7, B:23:0x00b5, B:25:0x00c3, B:27:0x00cf, B:29:0x00dd, B:31:0x00eb, B:33:0x00f9, B:35:0x0107, B:37:0x0115, B:39:0x0123, B:41:0x0131, B:43:0x013f, B:45:0x014d, B:47:0x015b, B:49:0x0169, B:51:0x0177, B:53:0x0185, B:55:0x0193, B:57:0x01a1, B:59:0x01af, B:61:0x01bd, B:63:0x01cb, B:65:0x01d9, B:67:0x01e7, B:69:0x01f5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C39581o2(InboxEventsConfigProviderImpl inboxEventsConfigProviderImpl) throws Throwable {
        this.A0a = inboxEventsConfigProviderImpl;
        C39591o3 c39591o3 = new C39591o3(inboxEventsConfigProviderImpl.A00, inboxEventsConfigProviderImpl.A01, inboxEventsConfigProviderImpl.A02, inboxEventsConfigProviderImpl.A03);
        C61792r9 c61792r9 = new C61792r9(inboxEventsConfigProviderImpl, 20);
        C1OX c1ox = new C1OX(c39591o3);
        c61792r9.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        ArrayList arrayList2 = c1ox.A01;
        this.A0I = (C39591o3) c4hh;
        Object obj = arrayList.get(0);
        String str = "null cannot be cast to non-null type com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxUiThreadQueueConfig";
        if (obj != null) {
            this.A0L = (C1o6) obj;
            obj = arrayList.get(1);
            str = "null cannot be cast to non-null type com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxCriticalPathAwareBackgroundQueueConfig";
            if (obj != null) {
                this.A0G = (C39681oE) obj;
                obj = arrayList.get(2);
                str = "null cannot be cast to non-null type com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxCriticalPathAwareIdleBackgroundQueueConfig";
                if (obj != null) {
                    this.A0H = (C39841oU) obj;
                    obj = arrayList.get(3);
                    str = "null cannot be cast to non-null type com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxNormalThreadQueueConfig";
                    if (obj != null) {
                        this.A0K = (C39981ok) obj;
                        obj = arrayList.get(4);
                        str = "null cannot be cast to non-null type com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxLoggingQueueConfig";
                        if (obj != null) {
                            this.A0J = (C39991ol) obj;
                            Object obj2 = arrayList2.get(2);
                            if (obj2 != null) {
                                this.A0A = (C39601o4) obj2;
                                obj = arrayList2.get(4);
                                str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.enforcementfairness.event.config.education.safetyintervention.interstitial.EducationSafetyInterventionInterstitialEventConfig";
                                if (obj != null) {
                                    this.A0U = (C39631o8) obj;
                                    obj = arrayList2.get(7);
                                    str = "null cannot be cast to non-null type com.facebook.messaging.lockchat.handler.LockedChatEventHandlerConfig";
                                    if (obj != null) {
                                        this.A0P = (C39641oA) obj;
                                        obj = arrayList2.get(10);
                                        str = "null cannot be cast to non-null type com.facebook.messaging.inboxsubtabs.remediator.ChannelsFolderUnjoinedThreadsRemediatorConfig";
                                        if (obj != null) {
                                            this.A0O = (C39651oB) obj;
                                            obj = arrayList2.get(12);
                                            str = "null cannot be cast to non-null type com.facebook.messaging.reciprocity.handler.ReciprocityRapidFeedbackSurveyEventHandlerConfig";
                                            if (obj != null) {
                                                this.A0S = (C39661oC) obj;
                                                obj = arrayList2.get(14);
                                                str = "null cannot be cast to non-null type com.facebook.messaging.cuckoo.handler.CombinedThreadCreationEventHandlerConfig";
                                                if (obj != null) {
                                                    this.A0D = (C39671oD) obj;
                                                    obj = arrayList2.get(19);
                                                    str = "null cannot be cast to non-null type com.facebook.messaging.business.businesschatdisclosure.eventhandler.BusinessChatDisclosureInboxEventHandlerConfig";
                                                    if (obj != null) {
                                                        this.A05 = (C39711oH) obj;
                                                        obj = arrayList2.get(20);
                                                        str = "null cannot be cast to non-null type com.facebook.messaging.business.rtc.eventhandler.RtcBusinessCallingNuxEventHandlerConfig";
                                                        if (obj != null) {
                                                            this.A07 = (C39721oI) obj;
                                                            obj = arrayList2.get(21);
                                                            str = "null cannot be cast to non-null type com.facebook.messaging.business.rtc.eventhandler.CallSummaryNuxEventHandlerConfig";
                                                            if (obj != null) {
                                                                this.A06 = (C39731oJ) obj;
                                                                obj = arrayList2.get(22);
                                                                str = "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.selectivesync.communitycontainers.eventhandler.inbox.SelectiveSyncInboxCommunityContainersConfig";
                                                                if (obj != null) {
                                                                    this.A08 = (C39741oK) obj;
                                                                    obj = arrayList2.get(23);
                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.contacts.ranking.eventhandler.ValueModelRankingSyncInboxConfig";
                                                                    if (obj != null) {
                                                                        this.A0C = (C39751oL) obj;
                                                                        obj = arrayList2.get(24);
                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.aibot.handlers.AiBotThreadListEventHandlerConfig";
                                                                        if (obj != null) {
                                                                            this.A01 = (C39761oM) obj;
                                                                            obj = arrayList2.get(25);
                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.memories.inboxtray.sync.MemoriesInboxSyncConfig";
                                                                            if (obj != null) {
                                                                                this.A0Q = (C39771oN) obj;
                                                                                obj = arrayList2.get(27);
                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.accountlogin.helper.sessioncookies.eventhandler.ReloadSessionCookiesConfig";
                                                                                if (obj != null) {
                                                                                    this.A00 = (C39781oO) obj;
                                                                                    obj = arrayList2.get(28);
                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.notify.replyreminder.eventhandler.ReplyReminderDigestEventHandlerConfig";
                                                                                    if (obj != null) {
                                                                                        this.A0R = (C39791oP) obj;
                                                                                        obj = arrayList2.get(29);
                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.eventhandler.ThirdPartyChatsUsernameRevocationEventHandlerConfig";
                                                                                        if (obj != null) {
                                                                                            this.A0E = (C39801oQ) obj;
                                                                                            obj = arrayList2.get(30);
                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.facialrecognition.messagerestriction.inboxeventhandler.AppealableMessagingRestrictionsFeatureLimitSyncConfig";
                                                                                            if (obj != null) {
                                                                                                this.A0V = (C39811oR) obj;
                                                                                                obj = arrayList2.get(31);
                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.badging.eventhandler.InboxBadgingUpdateEventHandlerConfig";
                                                                                                if (obj != null) {
                                                                                                    this.A04 = (C39831oT) obj;
                                                                                                    obj = arrayList2.get(32);
                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.selectivesync.threadlist.preload.eventhandler.SelectiveSyncPreloadHandlerConfig";
                                                                                                    if (obj != null) {
                                                                                                        this.A0B = (C39851oV) obj;
                                                                                                        obj = arrayList2.get(33);
                                                                                                        str = "null cannot be cast to non-null type com.facebook.presence.note.eastereggs.NotesEasterEggSyncHandlerConfig";
                                                                                                        if (obj != null) {
                                                                                                            this.A0Z = (C39861oX) obj;
                                                                                                            obj = arrayList2.get(35);
                                                                                                            str = "null cannot be cast to non-null type com.facebook.presence.note.draft.NotesDraftSyncHandlerConfig";
                                                                                                            if (obj != null) {
                                                                                                                this.A0Y = (C39881oZ) obj;
                                                                                                                obj = arrayList2.get(36);
                                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.inboxfolder.sync.InboxFolderShortcutSyncConfig";
                                                                                                                if (obj != null) {
                                                                                                                    this.A0N = (C39891oa) obj;
                                                                                                                    obj = arrayList2.get(37);
                                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncConfig";
                                                                                                                    if (obj != null) {
                                                                                                                        this.A0W = (C39901ob) obj;
                                                                                                                        obj = arrayList2.get(38);
                                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.activefeaturelimits.ActiveFeatureLimitsSyncConfig";
                                                                                                                        if (obj != null) {
                                                                                                                            this.A0X = (C39911oc) obj;
                                                                                                                            obj = arrayList2.get(45);
                                                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.aibot.handlers.ImmersiveTabAiBotPrefetchEventHandlerConfig";
                                                                                                                            if (obj != null) {
                                                                                                                                this.A02 = (C39921oe) obj;
                                                                                                                                obj = arrayList2.get(46);
                                                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.aibot.handlers.ImmersiveTabAiHomePrefetchEventHandlerConfig";
                                                                                                                                if (obj != null) {
                                                                                                                                    this.A03 = (C39931of) obj;
                                                                                                                                    obj = arrayList2.get(48);
                                                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.inbox.jewel.eventhandler.JewelNotificationEventHandlerConfig";
                                                                                                                                    if (obj != null) {
                                                                                                                                        this.A0M = (C39941og) obj;
                                                                                                                                        obj = arrayList2.get(49);
                                                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.common.userconsent.syncservice.UserSafetySettingsSyncConfig";
                                                                                                                                        if (obj != null) {
                                                                                                                                            this.A0T = (C39951oh) obj;
                                                                                                                                            obj = arrayList2.get(50);
                                                                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.exposurebalancer.eventhandler.ExposureBalancerEventHandlerConfig";
                                                                                                                                            if (obj != null) {
                                                                                                                                                this.A0F = (C39961oi) obj;
                                                                                                                                                obj2 = arrayList2.get(51);
                                                                                                                                                if (obj2 != null) {
                                                                                                                                                    this.A09 = (C39601o4) obj2;
                                                                                                                                                    return;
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
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0K(obj, str);
                            }
                            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.selectivesync.threadlist.config.impl.CmmSelectiveSyncThreadListConfig");
                        } else {
                            C24750yX.A0K(obj, str);
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        InterfaceC89224Eb interfaceC89224Eb;
        if (i == 0) {
            interfaceC89224Eb = this.A0L;
        } else if (i == 1) {
            interfaceC89224Eb = this.A0G;
        } else if (i == 2) {
            interfaceC89224Eb = this.A0H;
        } else if (i == 3) {
            interfaceC89224Eb = this.A0K;
        } else {
            if (i != 4) {
                throw C18N.A16();
            }
            interfaceC89224Eb = this.A0J;
        }
        return interfaceC89224Eb.AnB();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 55;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A0b.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 5;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        InterfaceC30531Og c141656jy;
        InterfaceC30531Og c57132hA;
        InterfaceC30531Og interfaceC30531Og;
        InterfaceC30531Og c122645pw;
        InterfaceC30531Og interfaceC30531Og2;
        InterfaceC30531Og interfaceC30531Og3;
        InterfaceC30531Og c3uj;
        InterfaceC30531Og advancedSafeBrowsingUrlSyncHandler;
        InterfaceC30531Og interfaceC30531Og4;
        InterfaceC30531Og interfaceC30531Og5;
        InterfaceC30531Og c119805kq;
        InterfaceC30531Og daJ;
        InterfaceC30531Og interfaceC30531Og6;
        InterfaceC30531Og c28424DaG;
        InterfaceC30531Og c120055lI;
        InterfaceC30531Og c28432DaP;
        InterfaceC30531Og h6i;
        InterfaceC30531Og h6j;
        InterfaceC30531Og c119715kf;
        InterfaceC30531Og c28426DaI;
        InterfaceC30531Og c28435DaU;
        InterfaceC30531Og interfaceC30531Og7;
        InterfaceC30531Og c461921i;
        InterfaceC30531Og interfaceC30531Og8;
        if (i == 0) {
            final FbUserSession fbUserSession = this.A0I.A01;
            c141656jy = new InterfaceC30531Og(fbUserSession) { // from class: X.1op
                public final FbUserSession A00;
                public final C273418w A01 = C273518x.A00(68083);
                public final C273418w A0A = C273518x.A00(67814);
                public final C273418w A08 = C273518x.A00(66921);
                public final C273418w A04 = C273518x.A00(67349);
                public final C273418w A05 = C273518x.A00(67350);
                public final C273418w A02 = C273518x.A00(66247);
                public final C273418w A06 = C273518x.A00(67818);
                public final List A09 = AbstractC16250gj.A1H(A00(), (AbstractC63092tJ) this.A04.A00.get(), (AbstractC63092tJ) this.A05.A00.get());
                public final C273418w A07 = C273518x.A00(67820);
                public final C273418w A03 = C273518x.A00(65824);
                public final C0K4 A0B = AnonymousClass016.A00(C0RG.A0C, C40041oq.A00);

                {
                    this.A00 = fbUserSession;
                }

                private final C1P0 A00() {
                    return (C1P0) this.A0A.A00.get();
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private final void A01(String str) {
                    boolean z;
                    boolean zA0R = ((FbNetworkManager) this.A03.A00.get()).A0R();
                    C23M c23mAg3 = ((C4F2) this.A02.A00.get()).Ag3();
                    if (zA0R) {
                        z = c23mAg3 == C23M.A05;
                    }
                    Iterator it = this.A09.iterator();
                    if (z) {
                        while (it.hasNext()) {
                            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) it.next();
                            long j = abstractC63092tJ.A00;
                            if (j == 0) {
                                abstractC63092tJ.A0X("offline", true);
                                abstractC63092tJ.A0O(str);
                            } else {
                                abstractC63092tJ.A0C(j);
                            }
                        }
                        C0M4 c0m4 = this.A06.A00;
                        long j2 = ((AbstractC63092tJ) c0m4.get()).A00;
                        AbstractC63092tJ abstractC63092tJ2 = (AbstractC63092tJ) c0m4.get();
                        if (j2 != 0) {
                            abstractC63092tJ2.A0C(((AbstractC63092tJ) c0m4.get()).A00);
                            return;
                        }
                        abstractC63092tJ2.A0X("offline", true);
                    } else {
                        while (it.hasNext()) {
                            ((AbstractC63092tJ) it.next()).A0O(str);
                        }
                    }
                    ((AbstractC63092tJ) this.A06.A00.get()).A0O(str);
                }

                private final void A02(boolean z) {
                    C1WM c1wm = (C1WM) this.A04.A00.get();
                    if (c1wm.A00 != 0) {
                        if (z) {
                            c1wm.A0K("thread_list");
                        } else {
                            c1wm.A0L("thread_list");
                        }
                    }
                    C1WN c1wn = (C1WN) this.A05.A00.get();
                    if (c1wn.A00 != 0) {
                        if (z) {
                            c1wn.A0K("thread_list");
                        } else {
                            c1wn.A0L("thread_list");
                        }
                    }
                    C40051os c40051os = (C40051os) this.A01.A00.get();
                    if (c40051os.A00 != 0) {
                        if (z) {
                            c40051os.A0K("thread_list");
                        } else {
                            c40051os.A0L("thread_list");
                        }
                    }
                    C1P0 c1p0A00 = A00();
                    if (C1P0.A00(c1p0A00, "thread_list_drawn") != 0) {
                        if (z) {
                            c1p0A00.A0K("thread_list");
                        } else {
                            c1p0A00.A0L("thread_list");
                        }
                    }
                    synchronized (this.A08.A00.get()) {
                    }
                    C1RX c1rx = (C1RX) this.A06.A00.get();
                    if (c1rx.A02 != 0) {
                        if (z) {
                            c1rx.A0K("thread_list");
                        } else {
                            c1rx.A0L("thread_list");
                        }
                    }
                }

                public static final boolean A03(List list) {
                    if (list == null || list.isEmpty()) {
                        return false;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((C2Q4) it.next()).A00.Auj() == C29L.A1N) {
                            return true;
                        }
                    }
                    return false;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // p000X.InterfaceC30531Og
                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                    AbstractC63092tJ abstractC63092tJ;
                    String str2;
                    String str3;
                    C1P0 c1p0A00;
                    String str4;
                    int iA00;
                    ArrayList arrayList;
                    C24750yX.A0G(interfaceC872644c, 0);
                    C24750yX.A0G(str, 1);
                    switch (str.hashCode()) {
                        case -2099842703:
                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                                abstractC63092tJ = (AbstractC63092tJ) this.A01.A00.get();
                                str2 = "on_pause";
                                abstractC63092tJ.A0O(str2);
                                A01(str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -2096525347:
                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnStart")) {
                                str3 = "InboxFragment_onStart_begin";
                                ((AbstractC63092tJ) this.A01.A00.get()).A0I("InboxFragment_onStart_begin");
                                Iterator it = this.A09.iterator();
                                while (it.hasNext()) {
                                    ((AbstractC63092tJ) it.next()).A0I("InboxFragment_onStart_begin");
                                }
                                ((AbstractC63092tJ) this.A06.A00.get()).A0I(str3);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1778790902:
                            if (str.equals("com.facebook.xapp.messaging.events.common.data.RefreshCurrentData")) {
                                C1P0.A02(A00(), null, "inbox_pull_to_refresh", null);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1439130618:
                            if (str.equals("com.facebook.xapp.messaging.tray.events.OnInboxTrayVisible")) {
                                ((C1RX) this.A06.A00.get()).A0d();
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1286617456:
                            if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate")) {
                                OnInboxLoadStateUpdate onInboxLoadStateUpdate = (OnInboxLoadStateUpdate) interfaceC872644c;
                                C24750yX.A0G(onInboxLoadStateUpdate, 0);
                                String str5 = onInboxLoadStateUpdate.A01;
                                C1P0 c1p0A002 = A00();
                                String str6 = onInboxLoadStateUpdate.A00;
                                String strA0Z = AbstractC10760Rg.A0Z("inbox_load_state/", str5);
                                if (C1P0.A00(c1p0A002, strA0Z) <= 5) {
                                    C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                                    C24750yX.A0G(strA0Z, 1);
                                    C1P0.A02(c1p0A002, null, strA0Z, null);
                                    c1p0A002.A0V("inbox_fragment_ui_state", str5);
                                    if (str6 != null) {
                                        c1p0A002.A0V("inbox_load_error", str6);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case -1027586847:
                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                str3 = "InboxFragment_onCreate_end";
                                ((AbstractC63092tJ) this.A01.A00.get()).A0I("InboxFragment_onCreate_end");
                                Iterator it2 = this.A09.iterator();
                                while (it2.hasNext()) {
                                    ((AbstractC63092tJ) it2.next()).A0I("InboxFragment_onCreate_end");
                                }
                                ((AbstractC63092tJ) this.A06.A00.get()).A0I(str3);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -812952152:
                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                                abstractC63092tJ = (AbstractC63092tJ) this.A01.A00.get();
                                str2 = "on_thread_list_invisible";
                                abstractC63092tJ.A0O(str2);
                                A01(str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -88404751:
                            if (str.equals("com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateStart")) {
                                c1p0A00 = A00();
                                C1P0.A02(c1p0A00, null, "inbox_data_create", "_start");
                                str4 = "inbox_data_create_count";
                                iA00 = C1P0.A00(c1p0A00, "inbox_data_create");
                                c1p0A00.A0P(str4, iA00);
                                return;
                            }
                            throw C18P.A0c(str);
                        case -87584635:
                            if (str.equals("com.facebook.messaging.inbox.loader.event.OnInboxDataChanged")) {
                                OnInboxDataChanged onInboxDataChanged = (OnInboxDataChanged) interfaceC872644c;
                                C24750yX.A0G(onInboxDataChanged, 0);
                                C35581gE c35581gE = onInboxDataChanged.A00;
                                ImmutableList immutableList = c35581gE.A01;
                                int size = c35581gE.A00().size();
                                A00().A0V("inbox_unit_items", c35581gE.toString());
                                A00().A0P("inbox_items_count", immutableList.size());
                                A00().A0P("inbox_thread_items_count", size);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 504288833:
                            if (str.equals("com.facebook.xapp.messaging.tray.events.OnInboxTrayInvisible")) {
                                C1RX c1rx = (C1RX) C273418w.A0D(this.A06);
                                if (c1rx.A0b()) {
                                    c1rx.A0I("inbox_tray/invisible");
                                    if (c1rx.A06) {
                                        return;
                                    }
                                    c1rx.A06 = true;
                                    if (c1rx.A0b()) {
                                        Integer num = ((AbstractC63092tJ) c1rx).A02;
                                        if (num == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        int iIntValue = num.intValue();
                                        Integer num2 = ((AbstractC63092tJ) c1rx).A01;
                                        if (num2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        MPLTracker.removeExpectedPoint(iIntValue, num2.intValue(), "inbox_tray/complete");
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            throw C18P.A0c(str);
                        case 744943903:
                            if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered")) {
                                OnThreadListRendered onThreadListRendered = (OnThreadListRendered) interfaceC872644c;
                                C24750yX.A0G(onThreadListRendered, 0);
                                int i2 = 0;
                                List<C2Q9> list = onThreadListRendered.A00.A00;
                                C24750yX.A0C(list);
                                if (!list.isEmpty()) {
                                    for (C2Q9 c2q9 : list) {
                                        List list2 = c2q9.A06;
                                        ArrayList arrayList2 = null;
                                        if (list2 != null) {
                                            arrayList = new ArrayList();
                                            for (Object obj : list2) {
                                                if (obj instanceof C2Q4) {
                                                    arrayList.add(obj);
                                                }
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                        List list3 = c2q9.A05;
                                        if (list3 != null) {
                                            arrayList2 = new ArrayList();
                                            for (Object obj2 : list3) {
                                                if (obj2 instanceof C2Q4) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                        }
                                        int i3 = c2q9.A03;
                                        if ((i3 != -2 && i3 != 2) || A03(arrayList) || A03(arrayList2)) {
                                            A02(true);
                                            List<ThreadKey> list4 = onThreadListRendered.A01;
                                            if (list4 != null) {
                                                int i4 = 0;
                                                for (ThreadKey threadKey : list4) {
                                                    if (threadKey.A15()) {
                                                        i4++;
                                                    } else if (threadKey.A1S()) {
                                                        i2++;
                                                    }
                                                }
                                                A00().A0P("armadillo_thread_count", i4);
                                                A00().A0P("open_thread_count", i2);
                                                c1p0A00 = A00();
                                                str4 = "total_thread_count";
                                                iA00 = list4.size();
                                                c1p0A00.A0P(str4, iA00);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                A02(false);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 797554198:
                            if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListAfterDraw")) {
                                C40051os c40051os = (C40051os) this.A01.A00.get();
                                if (c40051os.A00 == 0) {
                                    c40051os.A0K("thread_list");
                                }
                                int i5 = c40051os.A00 + 1;
                                c40051os.A00 = i5;
                                c40051os.A0I(AbstractC10760Rg.A0V("thread_list_drawn/", i5));
                                C1P0 c1p0A003 = A00();
                                int iA002 = C1P0.A00(c1p0A003, "thread_list_drawn");
                                if (iA002 <= 5) {
                                    C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                                    C1P0.A02(c1p0A003, null, "thread_list_drawn", null);
                                    if (iA002 == 0) {
                                        c1p0A003.A0K("thread_list");
                                        ((AbstractC63092tJ) c1p0A003).A00 = C273418w.A01(c1p0A003.A0C);
                                    }
                                }
                                C1WM c1wm = (C1WM) this.A04.A00.get();
                                int i6 = c1wm.A00;
                                String strA0V = AbstractC10760Rg.A0V("thread_list_drawn/", i6 + 1);
                                if (i6 <= 5) {
                                    c1wm.A0I(strA0V);
                                }
                                if (c1wm.A00 == 0) {
                                    c1wm.A0K("thread_list");
                                }
                                c1wm.A00++;
                                C1WN c1wn = (C1WN) this.A05.A00.get();
                                int i7 = c1wn.A00;
                                String strA0V2 = AbstractC10760Rg.A0V("thread_list_drawn/", i7 + 1);
                                if (i7 <= 5) {
                                    c1wn.A0I(strA0V2);
                                }
                                if (c1wn.A00 == 0) {
                                    c1wn.A0K("thread_list");
                                }
                                c1wn.A00++;
                                C1RX c1rx2 = (C1RX) this.A06.A00.get();
                                int i8 = c1rx2.A02;
                                if (i8 <= 5) {
                                    c1rx2.A0I(AbstractC10760Rg.A0V("thread_list_drawn/", i8 + 1));
                                    if (c1rx2.A02 == 0) {
                                        c1rx2.A0K("thread_list");
                                        ((AbstractC63092tJ) c1rx2).A00 = C273418w.A01(c1rx2.A0F);
                                    }
                                    c1rx2.A02++;
                                }
                                C1WL c1wl = (C1WL) this.A07.A00.get();
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                FbUserSession fbUserSession2 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                C31621Vq c31621Vq = (C31621Vq) c1wl.A09.A00.get();
                                if (c31621Vq.A00) {
                                    c31621Vq.A0I("thread_list_drawn");
                                } else {
                                    c31621Vq.A0F("thread_list_drawn");
                                }
                                C31601Vo c31601Vo = (C31601Vo) c1wl.A01.A00.get();
                                if (c31601Vo.A01) {
                                    c31601Vo.A0I("thread_list_drawn");
                                } else {
                                    c31601Vo.A0F("thread_list_drawn");
                                }
                                ((AbstractC63092tJ) c1wl.A06.A00.get()).A0F("thread_list_drawn");
                                C1WP c1wp = (C1WP) c1wl.A03.A00.get();
                                if (c1wp.A0b() && !c1wp.A01) {
                                    c1wp.A0F("thread_list");
                                }
                                C1WQ c1wq = (C1WQ) c1wl.A0A.A00.get();
                                if (!c1wq.A0b() || c1wq.A00) {
                                    return;
                                }
                                c1wq.A0F("thread_list");
                                return;
                            }
                            throw C18P.A0c(str);
                        case 1942735149:
                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                Iterator it3 = this.A09.iterator();
                                while (true) {
                                    str3 = "InboxFragment_visible";
                                    if (!it3.hasNext()) {
                                        ((AbstractC63092tJ) this.A06.A00.get()).A0I(str3);
                                        return;
                                    }
                                    ((AbstractC63092tJ) it3.next()).A0I("InboxFragment_visible");
                                }
                            }
                            throw C18P.A0c(str);
                        case 1970841898:
                            if (str.equals("com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateEnd")) {
                                C1P0.A02(A00(), null, "inbox_data_create", "_end");
                                return;
                            }
                            throw C18P.A0c(str);
                        case 2056803712:
                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnBeforeCreate")) {
                                str3 = "InboxFragment_onCreate_begin";
                                ((AbstractC63092tJ) C273418w.A0D(this.A01)).A0I("InboxFragment_onCreate_begin");
                                Iterator it4 = this.A09.iterator();
                                while (it4.hasNext()) {
                                    ((AbstractC63092tJ) it4.next()).A0I("InboxFragment_onCreate_begin");
                                }
                                ((AbstractC63092tJ) this.A06.A00.get()).A0I(str3);
                                return;
                            }
                            throw C18P.A0c(str);
                        case 2098069214:
                            if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread")) {
                                A01("open_thread");
                                ((AbstractC63092tJ) this.A01.A00.get()).A0O("open_thread");
                                return;
                            }
                            throw C18P.A0c(str);
                        case 2118359254:
                            if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged")) {
                                if (C18N.A1X(C1CO.A08(), 36322993690398382L)) {
                                    return;
                                }
                                str2 = "on_thread_filter_type_changed";
                                A01(str2);
                                return;
                            }
                            throw C18P.A0c(str);
                        default:
                            throw C18P.A0c(str);
                    }
                }
            };
        } else if (i == 1) {
            c141656jy = new C2RR(this.A0I.A01);
        } else {
            if (i == 2) {
                if (this.A0A.isEnabled()) {
                    C39591o3 c39591o3 = this.A0I;
                    final Context context = c39591o3.A00;
                    final FbUserSession fbUserSession2 = c39591o3.A01;
                    interfaceC30531Og8 = new InterfaceC30531Og(fbUserSession2, context) { // from class: X.5mU
                        public final FbUserSession A00;
                        public final C273418w A01 = C273518x.A00(65753);
                        public final Context A02;

                        {
                            this.A02 = context;
                            this.A00 = fbUserSession2;
                        }

                        @Override // p000X.InterfaceC30531Og
                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                            long j;
                            C24750yX.A0G(interfaceC872644c, 0);
                            C24750yX.A0G(str, 1);
                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState")) {
                                throw C18P.A0c(str);
                            }
                            OnSaveInstanceState onSaveInstanceState = (OnSaveInstanceState) interfaceC872644c;
                            C24750yX.A0G(onSaveInstanceState, 0);
                            C02M.A05("SelectiveSyncThreadListUiHandler.onSaveInstanceState", -705046758);
                            try {
                                C57222hK c57222hK = (C57222hK) AbstractC29061Hl.A06(this.A00, 67827);
                                long jNow = ((RealtimeSinceBootClock) this.A01.A00.get()).now();
                                ConcurrentHashMap concurrentHashMap = c57222hK.A00;
                                LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(concurrentHashMap.size()));
                                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                                    Object key = entry.getKey();
                                    C2X3 c2x3 = ((C57232hL) entry.getValue()).A01;
                                    synchronized (c2x3) {
                                        j = c2x3.A00;
                                    }
                                    AnonymousClass001.A1B(key, j, linkedHashMap);
                                }
                                onSaveInstanceState.A00.putParcelable("Saved_Sync_State_Data_Key", new OpaqueParcelable(new SelectiveSyncThreadListHandler$SavedSyncStateData(linkedHashMap, jNow)));
                                C02M.A00(-1974069713);
                            } catch (Throwable th) {
                                C02M.A00(1280864951);
                                throw th;
                            }
                        }
                    };
                } else {
                    interfaceC30531Og8 = C40071ov.A00;
                }
                return interfaceC30531Og8;
            }
            if (i == 3) {
                final FbUserSession fbUserSession3 = this.A0I.A01;
                c141656jy = new InterfaceC30531Og(fbUserSession3) { // from class: X.2RT
                    public final C273418w A00 = C273518x.A00(67227);
                    public final FbUserSession A01;

                    {
                        this.A01 = fbUserSession3;
                    }

                    public static final List A00(List list) {
                        C2Q4 c2q4;
                        if (list == null) {
                            return C17700kr.A00;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            InterfaceC877646s interfaceC877646s = null;
                            if ((obj instanceof C2Q4) && (c2q4 = (C2Q4) obj) != null) {
                                interfaceC877646s = c2q4.A00;
                            }
                            if ((interfaceC877646s instanceof C29B) && interfaceC877646s != null) {
                                arrayList.add(interfaceC877646s);
                            }
                        }
                        return arrayList;
                    }

                    public static final List A01(List list) {
                        if (list == null) {
                            return C17700kr.A00;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (obj instanceof C2Q4) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (((C2Q4) obj2).A00.Auj() == C29L.A1H) {
                                arrayList2.add(obj2);
                            }
                        }
                        return arrayList2;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // p000X.InterfaceC30531Og
                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                        AbstractC63092tJ abstractC63092tJ;
                        String str2;
                        C24750yX.A0G(interfaceC872644c, 0);
                        C24750yX.A0G(str, 1);
                        switch (str.hashCode()) {
                            case -2099842703:
                                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                                    abstractC63092tJ = (AbstractC63092tJ) this.A00.A00.get();
                                    str2 = "on_pause";
                                    break;
                                }
                                throw C18P.A0c(str);
                            case -812952152:
                                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                                    abstractC63092tJ = (AbstractC63092tJ) this.A00.A00.get();
                                    str2 = "on_thread_list_invisible";
                                    break;
                                }
                                throw C18P.A0c(str);
                            case 744943903:
                                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered")) {
                                    OnThreadListRendered onThreadListRendered = (OnThreadListRendered) interfaceC872644c;
                                    C24750yX.A0G(onThreadListRendered, 0);
                                    C0M4 c0m4 = this.A00.A00;
                                    C2RU c2ru = (C2RU) c0m4.get();
                                    List<C2Q9> list = onThreadListRendered.A00.A00;
                                    C24750yX.A0C(list);
                                    boolean z = false;
                                    if (!list.isEmpty() && (!(list instanceof Collection) || !list.isEmpty())) {
                                        for (C2Q9 c2q9 : list) {
                                            List listA00 = A00(c2q9.A06);
                                            List listA002 = A00(c2q9.A05);
                                            if (!listA002.isEmpty() && (listA00.size() != listA002.size() || !listA00.equals(listA002))) {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (z) {
                                        if (c2ru.A00 == EnumC28201Db.A02) {
                                            c2ru.A0N("thread_list_rendered");
                                        }
                                        c2ru.A0K("thread_list");
                                        c2ru.A01 = true;
                                    } else if (c2ru.A01) {
                                        c2ru.A0L("thread_list");
                                    }
                                    c2ru.A0N("on_thread_list_rendered_end");
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        if (((C2Q9) it.next()) == null) {
                                            C24750yX.A08();
                                            throw C0RU.createAndThrow();
                                        }
                                        if (!C24750yX.areEqual(A01(r2.A06), A01(r2.A05))) {
                                            ((AbstractC63092tJ) c0m4.get()).A0K("chats_you_should_join_list");
                                        }
                                    }
                                    return;
                                }
                                throw C18P.A0c(str);
                            case 2098069214:
                                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread")) {
                                    abstractC63092tJ = (AbstractC63092tJ) this.A00.A00.get();
                                    str2 = "open_thread";
                                    break;
                                }
                                throw C18P.A0c(str);
                            default:
                                throw C18P.A0c(str);
                        }
                        abstractC63092tJ.A0O(str2);
                    }
                };
            } else {
                if (i == 4) {
                    if (this.A0U.isEnabled()) {
                        C39591o3 c39591o32 = this.A0I;
                        c461921i = new C461921i(c39591o32.A01, c39591o32.A00);
                    } else {
                        c461921i = C40071ov.A00;
                    }
                    return c461921i;
                }
                if (i == 5) {
                    final Context context2 = this.A0I.A00;
                    c141656jy = new InterfaceC30531Og(context2) { // from class: X.2Av
                        public final Context A00;
                        public final C273418w A01 = C273518x.A00(68584);

                        {
                            this.A00 = context2;
                        }

                        @Override // p000X.InterfaceC30531Og
                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                            C24750yX.A0G(str, 1);
                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                                throw C18P.A0c(str);
                            }
                            Context context3 = this.A00;
                            if (context3 instanceof FragmentActivity) {
                                C48292Aw c48292Aw = (C48292Aw) this.A01.A00.get();
                                WeakReference weakReference = c48292Aw.A00;
                                if (weakReference == null || weakReference.get() == null || !C24750yX.areEqual(weakReference.get(), context3)) {
                                    c48292Aw.A00 = new WeakReference(context3);
                                }
                            }
                        }
                    };
                } else if (i == 6) {
                    final FbUserSession fbUserSession4 = this.A0I.A01;
                    c141656jy = new InterfaceC30531Og(fbUserSession4) { // from class: X.1yJ
                        public final FbUserSession A00;
                        public final Context A01;

                        {
                            this.A00 = fbUserSession4;
                            this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        }

                        @Override // p000X.InterfaceC30531Og
                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                            int i2;
                            C35331fn c35331fn;
                            EnumC28201Db enumC28201Db;
                            C24750yX.A0G(interfaceC872644c, 0);
                            C24750yX.A0G(str, 1);
                            if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged")) {
                                OnThreadTypeFilterChanged onThreadTypeFilterChanged = (OnThreadTypeFilterChanged) interfaceC872644c;
                                i2 = 0;
                                C24750yX.A0G(onThreadTypeFilterChanged, 0);
                                c35331fn = (C35331fn) AbstractC29061Hl.A06(this.A00, 69567);
                                enumC28201Db = onThreadTypeFilterChanged.A00;
                            } else {
                                if (!str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterInit")) {
                                    throw C18P.A0c(str);
                                }
                                OnThreadTypeFilterInit onThreadTypeFilterInit = (OnThreadTypeFilterInit) interfaceC872644c;
                                i2 = 0;
                                C24750yX.A0G(onThreadTypeFilterInit, 0);
                                c35331fn = (C35331fn) AbstractC29061Hl.A06(this.A00, 69567);
                                enumC28201Db = onThreadTypeFilterInit.A00;
                            }
                            C24750yX.A0G(enumC28201Db, i2);
                            c35331fn.A00 = enumC28201Db;
                        }
                    };
                } else {
                    if (i == 7) {
                        return this.A0P.isEnabled() ? new InterfaceC30531Og() { // from class: X.3UH
                            public final C273418w A00 = C273518x.A00(99854);

                            @Override // p000X.InterfaceC30531Og
                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                C24750yX.A0G(str, 1);
                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                    throw C18P.A0c(str);
                                }
                                C0M4 c0m4 = this.A00.A00;
                                if (!((AuthLockChatState) c0m4.get()).A00.get() || ((AuthLockChatState) c0m4.get()).A02.get() == C24Z.A03) {
                                    return;
                                }
                                AuthLockChatState authLockChatState = (AuthLockChatState) c0m4.get();
                                authLockChatState.A02.set(C24Z.A02);
                            }
                        } : C40071ov.A00;
                    }
                    if (i == 8) {
                        C39591o3 c39591o33 = this.A0I;
                        c141656jy = new C40061ot(c39591o33.A01, c39591o33.A00);
                    } else if (i == 9) {
                        C39591o3 c39591o34 = this.A0I;
                        final FbUserSession fbUserSession5 = c39591o34.A01;
                        final Context context3 = c39591o34.A00;
                        c141656jy = new InterfaceC30531Og(fbUserSession5, context3) { // from class: X.21v
                            public final Context A00;
                            public final FbUserSession A01;

                            {
                                this.A01 = fbUserSession5;
                                this.A00 = context3;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:29:0x0152 A[Catch: all -> 0x021b, 3mQ -> 0x0223, PHI: r4
                              0x0152: PHI (r4v9 java.time.Instant) = (r4v8 java.time.Instant), (r4v10 java.time.Instant) binds: [B:28:0x0150, B:24:0x0138] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {3mQ -> 0x0223, all -> 0x021b, blocks: (B:9:0x003d, B:11:0x0068, B:13:0x0088, B:15:0x00b6, B:17:0x00dc, B:19:0x00ee, B:21:0x010e, B:23:0x0134, B:29:0x0152, B:31:0x0165, B:32:0x0169, B:34:0x0193, B:62:0x021a, B:36:0x019f, B:38:0x01ad, B:40:0x01c2, B:42:0x01c6, B:44:0x01ca, B:46:0x01ce, B:48:0x01da, B:58:0x0208, B:61:0x0216, B:50:0x01e8, B:51:0x01ee, B:52:0x01f4, B:25:0x013a, B:27:0x014c, B:59:0x020c), top: B:81:0x003d }] */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x019f A[Catch: all -> 0x021b, 3mQ -> 0x0223, TryCatch #2 {3mQ -> 0x0223, all -> 0x021b, blocks: (B:9:0x003d, B:11:0x0068, B:13:0x0088, B:15:0x00b6, B:17:0x00dc, B:19:0x00ee, B:21:0x010e, B:23:0x0134, B:29:0x0152, B:31:0x0165, B:32:0x0169, B:34:0x0193, B:62:0x021a, B:36:0x019f, B:38:0x01ad, B:40:0x01c2, B:42:0x01c6, B:44:0x01ca, B:46:0x01ce, B:48:0x01da, B:58:0x0208, B:61:0x0216, B:50:0x01e8, B:51:0x01ee, B:52:0x01f4, B:25:0x013a, B:27:0x014c, B:59:0x020c), top: B:81:0x003d }] */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x01fd  */
                            @Override // p000X.InterfaceC30531Og
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                FragmentActivity fragmentActivity;
                                AbstractC63672uT c22w;
                                FbUserSession fbUserSession6;
                                String str2;
                                Instant instantOfEpochMilli;
                                C24750yX.A0G(interfaceC872644c, 0);
                                C24750yX.A0G(str, 1);
                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                    throw C18P.A0c(str);
                                }
                                Context context4 = this.A00;
                                if (!(context4 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context4) == null) {
                                    return;
                                }
                                C271818c c271818c = new C271818c(67219);
                                C271918d c271918d = new C271918d(67914);
                                C271818c c271818c2 = new C271818c(131160);
                                C463021w c463021w = new C463021w();
                                try {
                                    fbUserSession6 = this.A01;
                                } catch (AbstractC79343mQ e) {
                                    c463021w.A00();
                                    c22w = new C22W(C22V.A00(c463021w, e));
                                } catch (Throwable th) {
                                    c463021w.A00();
                                    Ma7.A00(th);
                                    throw th;
                                }
                                if (AbstractC12100Xa.A15(AbstractC061004r.A0G(new C21n[]{C21n.A04, C21n.A06}), ((InterfaceC89114Dn) ((C21y) AbstractC29061Hl.A06(fbUserSession6, 82163)).A06().getValue()).BeV())) {
                                    C22F c22f = (C22F) c271918d.get();
                                    AnonymousClass223 anonymousClass223 = (AnonymousClass223) c271818c.get();
                                    if (C22F.A03(c22f).Ac7(AbstractC462821t.A01(C22F.A01(c22f), C1DM.A5r), false)) {
                                        str2 = "User completed bottom sheet upsell successfully";
                                    } else {
                                        C24750yX.A0G(anonymousClass223, 1);
                                        long jAtr = C22F.A03(c22f).Atr(AbstractC462821t.A01(C22F.A01(c22f), C1DM.A5s), 0);
                                        InterfaceC90164Io interfaceC90164IoA06 = anonymousClass223.A06();
                                        C1DO c1do = C1DO.A07;
                                        C24750yX.A0D(c1do);
                                        if (jAtr < ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201596518112L)) {
                                            C22F c22f2 = (C22F) c271918d.get();
                                            InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) c271818c2.get();
                                            AnonymousClass223 anonymousClass2232 = (AnonymousClass223) c271818c.get();
                                            FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22f2);
                                            C28061Ce c28061Ce = C1DM.A5y;
                                            if (fbSharedPreferencesA03.BRj(AbstractC462821t.A01(C22F.A01(c22f2), c28061Ce))) {
                                                long jA06 = C18O.A06(C22F.A03(c22f2), AbstractC462821t.A00(c22f2, c28061Ce));
                                                if (Long.valueOf(jA06) != null) {
                                                    long jNow = interfaceC17960lN.now() - jA06;
                                                    long jA0A = C18N.A0A(c1do, anonymousClass2232.A06(), 36597201600122607L);
                                                    C06q c06q = C06q.A06;
                                                    if (jNow > C065606s.A04(AbstractC065506r.A03(c06q, jA0A))) {
                                                        C22F c22f3 = (C22F) c271918d.get();
                                                        InterfaceC17960lN interfaceC17960lN2 = (InterfaceC17960lN) c271818c2.get();
                                                        AnonymousClass223 anonymousClass2233 = (AnonymousClass223) c271818c.get();
                                                        long jAxM = C22F.A03(c22f3).AxM(AbstractC462821t.A00(c22f3, C1DM.A5t), -1L);
                                                        if (jAxM == -1 || (instantOfEpochMilli = Instant.ofEpochMilli(jAxM)) == null) {
                                                            long jAxM2 = C22F.A03(c22f3).AxM(AbstractC462821t.A00(c22f3, C1DM.A5w), -1L);
                                                            if (jAxM2 != -1 && (instantOfEpochMilli = Instant.ofEpochMilli(jAxM2)) != null) {
                                                                long jA0A2 = C18N.A0A(c1do, anonymousClass2233.A06(), 36597201596583649L);
                                                                Duration durationOfSeconds = Duration.ofSeconds(C065606s.A07(C06q.A08, jA0A2 >= 0 ? AbstractC065506r.A03(c06q, jA0A2) : 0L), C065606s.A01(r0));
                                                                C24750yX.A0C(durationOfSeconds);
                                                                C24750yX.A0G(interfaceC17960lN2, 0);
                                                                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(interfaceC17960lN2.now());
                                                                C24750yX.A0C(instantOfEpochMilli2);
                                                                Duration durationBetween = Duration.between(instantOfEpochMilli, instantOfEpochMilli2);
                                                                if (durationBetween.compareTo(durationOfSeconds) < 0) {
                                                                    durationOfSeconds.minus(durationBetween);
                                                                    c463021w.Cka("Default EB PIN upsell cooldown not met");
                                                                }
                                                            } else if (AnonymousClass223.A00((AnonymousClass223) c271818c.get()) != EnumC25954CLa.A02) {
                                                                C469124m c469124m = (C469124m) AbstractC29061Hl.A06(fbUserSession6, 82162);
                                                                CPT cpt = (CPT) c469124m.A04.getValue();
                                                                if (cpt instanceof C2t) {
                                                                    c469124m.A02();
                                                                    str2 = "Failed to load VD list";
                                                                } else if (cpt instanceof C469224n) {
                                                                    c469124m.A02();
                                                                    str2 = "VD list is not loaded yet";
                                                                } else if (cpt instanceof C2u) {
                                                                    str2 = "VD list is still loading";
                                                                } else {
                                                                    if (!(cpt instanceof C469324p)) {
                                                                        throw C18N.A16();
                                                                    }
                                                                    if (!((C469324p) cpt).A00.contains(CLS.A08)) {
                                                                        C0Es c0Es = C0Es.A00;
                                                                        c463021w.A00();
                                                                        c22w = new C22X(c0Es);
                                                                        if (!(c22w instanceof C22X)) {
                                                                            if (!(c22w instanceof C22W)) {
                                                                                throw C18N.A16();
                                                                            }
                                                                            return;
                                                                        }
                                                                        C0X0 c0x0BH4 = fragmentActivity.BH4();
                                                                        C24750yX.A0C(c0x0BH4);
                                                                        if (c0x0BH4.A0a("EbDefaultUpsellBottomSheetFragment") == null) {
                                                                            new EbDefaultUpsellBottomSheetFragment().A0x(fragmentActivity.BH4(), "EbDefaultUpsellBottomSheetFragment");
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    str2 = "Backup already has PIN set up";
                                                                }
                                                            } else {
                                                                c463021w.Cka("New user flow v2 MC is disabled");
                                                            }
                                                        }
                                                    } else {
                                                        str2 = "Cooldown not passed since user released hard block";
                                                    }
                                                } else {
                                                    str2 = "Hard NUX is not released";
                                                }
                                            }
                                        } else {
                                            str2 = "User has reached the impression limit";
                                        }
                                    }
                                    c463021w.Cka(str2);
                                } else {
                                    c463021w.Cka("Device not onboarded, cannot create a VD");
                                }
                            }
                        };
                    } else {
                        if (i == 10) {
                            if (this.A0O.isEnabled()) {
                                C39591o3 c39591o35 = this.A0I;
                                final Context context4 = c39591o35.A00;
                                final FbUserSession fbUserSession6 = c39591o35.A01;
                                interfaceC30531Og7 = new InterfaceC30531Og(fbUserSession6, context4) { // from class: X.3UL
                                    public final C273418w A00;
                                    public final Context A01;
                                    public final FbUserSession A02;

                                    {
                                        this.A01 = context4;
                                        this.A02 = fbUserSession6;
                                        this.A00 = AbstractC29061Hl.A02(fbUserSession6, 65699);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r6v0 */
                                    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
                                    /* JADX WARN: Type inference failed for: r6v2 */
                                    @Override // p000X.InterfaceC30531Og
                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                        ?? r6;
                                        EnumC28201Db enumC28201Db;
                                        C24750yX.A0I(interfaceC872644c, str);
                                        if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged")) {
                                            OnThreadTypeFilterChanged onThreadTypeFilterChanged = (OnThreadTypeFilterChanged) interfaceC872644c;
                                            r6 = 0;
                                            C24750yX.A0G(onThreadTypeFilterChanged, 0);
                                            enumC28201Db = onThreadTypeFilterChanged.A00;
                                        } else {
                                            if (!str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterInit")) {
                                                throw C18P.A0c(str);
                                            }
                                            OnThreadTypeFilterInit onThreadTypeFilterInit = (OnThreadTypeFilterInit) interfaceC872644c;
                                            r6 = 0;
                                            C24750yX.A0G(onThreadTypeFilterInit, 0);
                                            enumC28201Db = onThreadTypeFilterInit.A00;
                                        }
                                        if (enumC28201Db == EnumC28201Db.A07) {
                                            C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(this.A00);
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, r6);
                                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                            if (interfaceExecutorC879147rA0P.CtE(new EDN(c52742Wq, mailboxFutureImplA04, arrayListA0t, 6))) {
                                                return;
                                            }
                                            mailboxFutureImplA04.cancel(r6);
                                        }
                                    }
                                };
                            } else {
                                interfaceC30531Og7 = C40071ov.A00;
                            }
                            return interfaceC30531Og7;
                        }
                        if (i == 11) {
                            C39591o3 c39591o36 = this.A0I;
                            c141656jy = new C2A0(c39591o36.A01, c39591o36.A00);
                        } else {
                            if (i == 12) {
                                if (this.A0S.isEnabled()) {
                                    C39591o3 c39591o37 = this.A0I;
                                    c28435DaU = new C28435DaU(c39591o37.A01, c39591o37.A00);
                                } else {
                                    c28435DaU = C40071ov.A00;
                                }
                                return c28435DaU;
                            }
                            if (i == 13) {
                                c141656jy = new C45311yv();
                            } else {
                                if (i == 14) {
                                    if (this.A0D.isEnabled()) {
                                        C39591o3 c39591o38 = this.A0I;
                                        c28426DaI = new C28426DaI(c39591o38.A01, c39591o38.A00);
                                    } else {
                                        c28426DaI = C40071ov.A00;
                                    }
                                    return c28426DaI;
                                }
                                if (i == 15) {
                                    final FbUserSession fbUserSession7 = this.A0I.A01;
                                    c141656jy = new InterfaceC30531Og(fbUserSession7) { // from class: X.22Y
                                        public final FbUserSession A01;
                                        public final C273418w A03;
                                        public final C273418w A02 = C273518x.A00(131160);
                                        public long A00 = Long.MIN_VALUE;

                                        {
                                            this.A01 = fbUserSession7;
                                            this.A03 = AbstractC29061Hl.A02(fbUserSession7, 67429);
                                        }

                                        @Override // p000X.InterfaceC30531Og
                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                            C24750yX.A0G(str, 1);
                                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                                                    throw C18P.A0c(str);
                                                }
                                                ((C2ST) C273418w.A0D(this.A03)).A00 = null;
                                                return;
                                            }
                                            long jNow = ((InterfaceC17960lN) this.A02.A00.get()).now();
                                            long j = this.A00;
                                            if (j != Long.MIN_VALUE && jNow - j >= ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622592690816101L) * 1000) {
                                                C272118f.A01(68148);
                                                boolean zA1X = C18N.A1X(C1CO.A03(), 72342990319789447L);
                                                C2ST c2st = (C2ST) C273418w.A0D(this.A03);
                                                if (zA1X) {
                                                    C52082Sn c52082SnA00 = c2st.A00();
                                                    if (c52082SnA00 != null) {
                                                        c52082SnA00.A04(0, -150);
                                                    }
                                                } else {
                                                    C52082Sn c52082SnA002 = c2st.A00();
                                                    if (c52082SnA002 != null) {
                                                        c52082SnA002.A05(0, false);
                                                    }
                                                }
                                            }
                                            this.A00 = jNow;
                                        }
                                    };
                                } else if (i == 16) {
                                    final FbUserSession fbUserSession8 = this.A0I.A01;
                                    c141656jy = new InterfaceC30531Og(fbUserSession8) { // from class: X.22Z
                                        public final C273418w A00;
                                        public final FbUserSession A01;

                                        {
                                            this.A01 = fbUserSession8;
                                            this.A00 = AbstractC29061Hl.A02(fbUserSession8, 68025);
                                        }

                                        @Override // p000X.InterfaceC30531Og
                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                            C24750yX.A0G(str, 1);
                                            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                Iterator it = ((C463322a) this.A00.A00.get()).A00.iterator();
                                                while (it.hasNext()) {
                                                    ((InterfaceC76183ed) it.next()).CeO();
                                                }
                                            } else {
                                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                                                    throw C18P.A0c(str);
                                                }
                                                Iterator it2 = ((C463322a) this.A00.A00.get()).A00.iterator();
                                                while (it2.hasNext()) {
                                                    ((InterfaceC76183ed) it2.next()).CA3();
                                                }
                                            }
                                        }
                                    };
                                } else if (i == 17) {
                                    C39591o3 c39591o39 = this.A0I;
                                    c141656jy = new H6G(c39591o39.A01, c39591o39.A00);
                                } else if (i == 18) {
                                    C39591o3 c39591o310 = this.A0I;
                                    final FbUserSession fbUserSession9 = c39591o310.A01;
                                    final Context context5 = c39591o310.A00;
                                    c141656jy = new InterfaceC30531Og(fbUserSession9, context5) { // from class: X.22b
                                        public final Context A00;
                                        public final FbUserSession A01;

                                        {
                                            this.A01 = fbUserSession9;
                                            this.A00 = context5;
                                        }

                                        @Override // p000X.InterfaceC30531Og
                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                            FragmentActivity fragmentActivity;
                                            C24750yX.A0G(interfaceC872644c, 0);
                                            C24750yX.A0G(str, 1);
                                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                throw C18P.A0c(str);
                                            }
                                            FbUserSession fbUserSession10 = this.A01;
                                            Context context6 = this.A00;
                                            if (!(context6 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context6) == null) {
                                                return;
                                            }
                                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                                            C28051Cd c28051Cd = C1DM.A0U;
                                            if (fbSharedPreferences.Ac7(c28051Cd, false)) {
                                                CHG chg = MigBottomSheetDialogFragment.A00;
                                                C0X0 c0x0BH4 = fragmentActivity.BH4();
                                                C24750yX.A0C(c0x0BH4);
                                                new ChannelInviteTurnOffBottomsheetFragment().A0x(c0x0BH4, "ChannelInviteTurnOffBottomsheetFragment");
                                                C22369AkV.A00.A0D(fbUserSession10, 347, 2);
                                                C18N.A1I(fbSharedPreferences.edit(), c28051Cd, false);
                                            }
                                        }
                                    };
                                } else {
                                    if (i == 19) {
                                        if (AbstractC119615kT.A00()) {
                                            C39591o3 c39591o311 = this.A0I;
                                            c119715kf = new C119715kf(c39591o311.A01, c39591o311.A00);
                                        } else {
                                            c119715kf = C40071ov.A00;
                                        }
                                        return c119715kf;
                                    }
                                    if (i == 20) {
                                        if (AbstractC119995lC.A01(this.A07.A00)) {
                                            C39591o3 c39591o312 = this.A0I;
                                            h6j = new H6J(c39591o312.A01, c39591o312.A00);
                                        } else {
                                            h6j = C40071ov.A00;
                                        }
                                        return h6j;
                                    }
                                    if (i == 21) {
                                        if (AbstractC119995lC.A00(this.A06.A00)) {
                                            C39591o3 c39591o313 = this.A0I;
                                            h6i = new H6I(c39591o313.A01, c39591o313.A00);
                                        } else {
                                            h6i = C40071ov.A00;
                                        }
                                        return h6i;
                                    }
                                    if (i == 22) {
                                        return new C120025lF(this.A0I.A01, this.A08);
                                    }
                                    if (i == 23) {
                                        C39591o3 c39591o314 = this.A0I;
                                        final Context context6 = c39591o314.A00;
                                        final FbUserSession fbUserSession10 = c39591o314.A01;
                                        return new InterfaceC30531Og(fbUserSession10, context6) { // from class: X.5lG
                                            public final Context A00;
                                            public final FbUserSession A01;
                                            public final C120045lH A02 = (C120045lH) AbstractC272018e.A05(49303);

                                            {
                                                this.A00 = context6;
                                                this.A01 = fbUserSession10;
                                            }

                                            @Override // p000X.InterfaceC30531Og
                                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                C24750yX.A0G(str, 1);
                                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                    throw C18P.A0c(str);
                                                }
                                                C120045lH c120045lH = this.A02;
                                                FbUserSession fbUserSession11 = this.A01;
                                                C2SN c2sn = (C2SN) C1C7.A04(fbUserSession11, 67890);
                                                String str2 = ((FbUserSessionImpl) fbUserSession11).A00;
                                                if (c120045lH.A00.now() >= C2SN.A00(c2sn).AxM(C2SN.A0A.A06(str2), 0L)) {
                                                    C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C32G.class, null, "MessengerInboxTrayValueModelWeightsQuery", null, "fbandroid", null, -142019031, 0, 1328207524L, 1328207524L, false, true));
                                                    c84793wtA0F.A0B(600L);
                                                    C1E6.A0E(new C3VN(c2sn, c120045lH, str2, 0), AbstractC93744aC.A0T(fbUserSession11, c84793wtA0F), c120045lH.A01);
                                                }
                                            }
                                        };
                                    }
                                    if (i == 24) {
                                        if (this.A01.isEnabled()) {
                                            C39591o3 c39591o315 = this.A0I;
                                            c28432DaP = new C28432DaP(c39591o315.A01, c39591o315.A00);
                                        } else {
                                            c28432DaP = C40071ov.A00;
                                        }
                                        return c28432DaP;
                                    }
                                    if (i == 25) {
                                        if (this.A0Q.isEnabled()) {
                                            C39591o3 c39591o316 = this.A0I;
                                            c120055lI = new C120055lI(c39591o316.A01, c39591o316.A00);
                                        } else {
                                            c120055lI = C40071ov.A00;
                                        }
                                        return c120055lI;
                                    }
                                    if (i == 26) {
                                        C39591o3 c39591o317 = this.A0I;
                                        c141656jy = new C119755kj(c39591o317.A01, c39591o317.A00);
                                    } else {
                                        if (i == 27) {
                                            if (this.A00.isEnabled()) {
                                                C39591o3 c39591o318 = this.A0I;
                                                c28424DaG = new C28424DaG(c39591o318.A01, c39591o318.A00);
                                            } else {
                                                c28424DaG = C40071ov.A00;
                                            }
                                            return c28424DaG;
                                        }
                                        if (i == 28) {
                                            if (this.A0R.isEnabled()) {
                                                C39591o3 c39591o319 = this.A0I;
                                                final FbUserSession fbUserSession11 = c39591o319.A01;
                                                final Context context7 = c39591o319.A00;
                                                interfaceC30531Og6 = new InterfaceC30531Og(fbUserSession11, context7) { // from class: X.3UM
                                                    public final C273418w A00;
                                                    public final Context A01;
                                                    public final FbUserSession A02;

                                                    {
                                                        this.A02 = fbUserSession11;
                                                        this.A01 = context7;
                                                        this.A00 = AbstractC29061Hl.A02(fbUserSession11, 68058);
                                                    }

                                                    @Override // p000X.InterfaceC30531Og
                                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                        C24750yX.A0G(str, 1);
                                                        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                                                                throw C18P.A0c(str);
                                                            }
                                                            C1OJ c1oj = (C1OJ) C273418w.A0D(this.A00);
                                                            C273418w.A0B(c1oj.A01).DH1(c1oj.A05, C1DM.A2o);
                                                            return;
                                                        }
                                                        C1OJ c1oj2 = (C1OJ) C273418w.A0D(this.A00);
                                                        List listA00 = ((C70103Jh) C273418w.A0D(c1oj2.A04)).A00();
                                                        Set set = c1oj2.A06;
                                                        set.clear();
                                                        set.addAll(listA00);
                                                        C273418w.A0B(c1oj2.A01).CmX(c1oj2.A05, C1DM.A2o);
                                                    }
                                                };
                                            } else {
                                                interfaceC30531Og6 = C40071ov.A00;
                                            }
                                            return interfaceC30531Og6;
                                        }
                                        if (i == 29) {
                                            if (this.A0E.isEnabled()) {
                                                C39591o3 c39591o320 = this.A0I;
                                                daJ = new DaJ(c39591o320.A01, c39591o320.A00);
                                            } else {
                                                daJ = C40071ov.A00;
                                            }
                                            return daJ;
                                        }
                                        if (i == 30) {
                                            if (this.A0V.isEnabled()) {
                                                C39591o3 c39591o321 = this.A0I;
                                                c119805kq = new C119805kq(c39591o321.A01, c39591o321.A00);
                                            } else {
                                                c119805kq = C40071ov.A00;
                                            }
                                            return c119805kq;
                                        }
                                        if (i == 31) {
                                            return this.A04.isEnabled() ? new InterfaceC30531Og() { // from class: X.3UG
                                                public final C273418w A00 = C273518x.A00(16587);

                                                @Override // p000X.InterfaceC30531Og
                                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                    C24750yX.A0I(interfaceC872644c, str);
                                                    if (!str.equals("com.facebook.messaging.inbox.loader.event.OnInboxLoaderResultCreateEnd")) {
                                                        throw C18P.A0c(str);
                                                    }
                                                    OnInboxLoaderResultCreateEnd onInboxLoaderResultCreateEnd = (OnInboxLoaderResultCreateEnd) interfaceC872644c;
                                                    C24750yX.A0G(onInboxLoaderResultCreateEnd, 0);
                                                    if (C24750yX.areEqual(onInboxLoaderResultCreateEnd.A00, AbstractC65732yL.A00(C0RG.A0N))) {
                                                        ((C1OF) C273418w.A0D(this.A00)).A0N(false);
                                                    }
                                                }
                                            } : C40071ov.A00;
                                        }
                                        if (i == 32) {
                                            return C40071ov.A00;
                                        }
                                        if (i == 33) {
                                            if (this.A0Z.isEnabled()) {
                                                C39591o3 c39591o322 = this.A0I;
                                                final Context context8 = c39591o322.A00;
                                                final FbUserSession fbUserSession12 = c39591o322.A01;
                                                interfaceC30531Og5 = new InterfaceC30531Og(fbUserSession12, context8) { // from class: X.5q3
                                                    public final Context A00;
                                                    public final C273418w A01;
                                                    public final FbUserSession A02;

                                                    {
                                                        this.A00 = context8;
                                                        this.A02 = fbUserSession12;
                                                        this.A01 = AbstractC29061Hl.A02(fbUserSession12, 82481);
                                                    }

                                                    @Override // p000X.InterfaceC30531Og
                                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                        C24750yX.A0G(str, 1);
                                                        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                            throw C18P.A0c(str);
                                                        }
                                                        C81343q8 c81343q8 = (C81343q8) this.A01.A00.get();
                                                        Context context9 = this.A00;
                                                        AbstractC42681u7.A02(null, new C0204x8922d262(CoroutineExceptionHandler.Key), new NotesEasterEggManager$fetchServerConfigs$2(context9, c81343q8, null), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 2);
                                                    }
                                                };
                                            } else {
                                                interfaceC30531Og5 = C40071ov.A00;
                                            }
                                            return interfaceC30531Og5;
                                        }
                                        if (i == 34) {
                                            C39591o3 c39591o323 = this.A0I;
                                            final Context context9 = c39591o323.A00;
                                            final FbUserSession fbUserSession13 = c39591o323.A01;
                                            c141656jy = new InterfaceC30531Og(fbUserSession13, context9) { // from class: X.5qA
                                                public final Context A00;
                                                public final C273418w A01;

                                                {
                                                    this.A00 = context9;
                                                    this.A01 = AbstractC29061Hl.A02(fbUserSession13, 83140);
                                                }

                                                @Override // p000X.InterfaceC30531Og
                                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                    Long lValueOf;
                                                    C24750yX.A0G(str, 1);
                                                    if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                        throw C18P.A0c(str);
                                                    }
                                                    C122775qE c122775qE = (C122775qE) this.A01.A00.get();
                                                    Context context10 = this.A00;
                                                    EB7 eb7 = c122775qE.A05;
                                                    FbUserSession fbUserSession14 = c122775qE.A00;
                                                    Note noteB2P = eb7.B2P(Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession14).A02)));
                                                    if (noteB2P == null || (lValueOf = Long.valueOf(noteB2P.A05)) == null) {
                                                        return;
                                                    }
                                                    C273418w.A0G(c122775qE.A03);
                                                    if (C18N.A1V(C1DO.A09, AbstractC93734aB.A0o(fbUserSession14, 0), 72340576553211412L)) {
                                                        double dA00 = C273418w.A00(c122775qE.A01);
                                                        double d = c122775qE.A08.get();
                                                        C273418w.A0G(c122775qE.A03);
                                                        if (dA00 > d + ((MobileConfigUnsafeContext) AbstractC93734aB.A0o(c122775qE.A00, 0)).AkJ(73185001483403454L)) {
                                                            AbstractC42681u7.A02(null, new C0214x35d821c0(CoroutineExceptionHandler.Key, c122775qE), new C22471AmB(((HTL) AbstractC272018e.A05(602)).A1F(context10, fbUserSession14), lValueOf, c122775qE, null, 23), AbstractC93754aD.A10(), 2);
                                                        }
                                                    }
                                                }
                                            };
                                        } else {
                                            if (i == 35) {
                                                return C35791gc.A00(false) != 0 ? new C28422DaE(this.A0I.A01) : C40071ov.A00;
                                            }
                                            if (i == 36) {
                                                if (this.A0N.isEnabled()) {
                                                    final FbUserSession fbUserSession14 = this.A0I.A01;
                                                    interfaceC30531Og4 = new InterfaceC30531Og(fbUserSession14) { // from class: X.5pe
                                                        public final FbUserSession A00;

                                                        {
                                                            this.A00 = fbUserSession14;
                                                        }

                                                        @Override // p000X.InterfaceC30531Og
                                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                            C24750yX.A0G(str, 1);
                                                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                                throw C18P.A0c(str);
                                                            }
                                                            AbstractC272018e.A05(68711);
                                                            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 82242);
                                                            List listA0w = C18O.A0w(C18O.A0k(C1CO.A03(), 72904033307918675L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                            Iterator it = listA0w.iterator();
                                                            while (it.hasNext()) {
                                                                Integer numA0e = AbstractC18180ln.A0e(AnonymousClass001.A0h(it));
                                                                if (numA0e != null) {
                                                                    arrayListA0t.add(numA0e);
                                                                }
                                                            }
                                                            Iterator it2 = arrayListA0t.iterator();
                                                            while (it2.hasNext()) {
                                                                int iA08 = C18P.A08(it2);
                                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EDH(iA08, 3, mailboxFeature, mailboxFutureImplA04), false);
                                                            }
                                                        }
                                                    };
                                                } else {
                                                    interfaceC30531Og4 = C40071ov.A00;
                                                }
                                                return interfaceC30531Og4;
                                            }
                                            if (i == 37) {
                                                if (this.A0W.isEnabled()) {
                                                    C39591o3 c39591o324 = this.A0I;
                                                    advancedSafeBrowsingUrlSyncHandler = new AdvancedSafeBrowsingUrlSyncHandler(c39591o324.A01, c39591o324.A00);
                                                } else {
                                                    advancedSafeBrowsingUrlSyncHandler = C40071ov.A00;
                                                }
                                                return advancedSafeBrowsingUrlSyncHandler;
                                            }
                                            if (i == 38) {
                                                if (this.A0X.isEnabled()) {
                                                    C39591o3 c39591o325 = this.A0I;
                                                    c3uj = new C3UJ(c39591o325.A01, c39591o325.A00);
                                                } else {
                                                    c3uj = C40071ov.A00;
                                                }
                                                return c3uj;
                                            }
                                            if (i == 39) {
                                                C39591o3 c39591o326 = this.A0I;
                                                final Context context10 = c39591o326.A00;
                                                final FbUserSession fbUserSession15 = c39591o326.A01;
                                                c141656jy = new InterfaceC30531Og(fbUserSession15, context10) { // from class: X.5pl
                                                    public final FbUserSession A00;
                                                    public final Context A01;

                                                    {
                                                        this.A01 = context10;
                                                        this.A00 = fbUserSession15;
                                                    }

                                                    @Override // p000X.InterfaceC30531Og
                                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                        EnumC122555pn enumC122555pn;
                                                        C28061Ce c28061Ce;
                                                        C48c c48cEdit;
                                                        C24750yX.A0G(str, 1);
                                                        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                            throw C18P.A0c(str);
                                                        }
                                                        C122545pm c122545pm = (C122545pm) AbstractC29061Hl.A06(this.A00, 82247);
                                                        C273418w.A0G(c122545pm.A01);
                                                        if (C18N.A1X(C1CO.A05(c122545pm.A00), 72341985297637469L)) {
                                                            if (C122545pm.A01(c122545pm).AcA(C122545pm.A02(c122545pm, C1DM.A7Y)).isSet()) {
                                                                C122545pm.A00(c122545pm);
                                                            }
                                                            C273418w.A0G(c122545pm.A01);
                                                            FbUserSession fbUserSession16 = c122545pm.A00;
                                                            int iA08 = C18N.A08(C1CO.A05(fbUserSession16), 72623460274800011L);
                                                            EnumC122555pn[] enumC122555pnArrValues = EnumC122555pn.values();
                                                            int length = enumC122555pnArrValues.length;
                                                            int i2 = 0;
                                                            while (true) {
                                                                if (i2 >= length) {
                                                                    enumC122555pn = EnumC122555pn.A03;
                                                                    break;
                                                                }
                                                                enumC122555pn = enumC122555pnArrValues[i2];
                                                                if (enumC122555pn.value == iA08) {
                                                                    break;
                                                                } else {
                                                                    i2++;
                                                                }
                                                            }
                                                            C273418w.A0G(c122545pm.A01);
                                                            int iA082 = C18N.A08(C1CO.A03(), 72623460274734474L);
                                                            if (enumC122555pn == EnumC122555pn.A03) {
                                                                c48cEdit = C122545pm.A01(c122545pm).edit();
                                                                c28061Ce = C1DM.A7a;
                                                            } else {
                                                                FbSharedPreferences fbSharedPreferencesA01 = C122545pm.A01(c122545pm);
                                                                c28061Ce = C1DM.A7a;
                                                                int iAtr = fbSharedPreferencesA01.Atr(C122545pm.A02(c122545pm, c28061Ce), -1);
                                                                FbSharedPreferences fbSharedPreferencesA012 = C122545pm.A01(c122545pm);
                                                                C28061Ce c28061Ce2 = C1DM.A7b;
                                                                int iAtr2 = fbSharedPreferencesA012.Atr(C122545pm.A02(c122545pm, c28061Ce2), -1);
                                                                if (iA082 != 0 || iAtr == 0) {
                                                                    if (iAtr2 != EnumC122555pn.A04.value && iAtr2 != EnumC122555pn.A05.value && iA082 > iAtr) {
                                                                    }
                                                                    c48cEdit = C122545pm.A01(c122545pm).edit();
                                                                } else {
                                                                    C48c c48cEdit2 = C122545pm.A01(c122545pm).edit();
                                                                    c48cEdit2.Co4(C122545pm.A02(c122545pm, c28061Ce2));
                                                                    c48cEdit2.commit();
                                                                }
                                                                c122545pm.A04(enumC122555pn);
                                                                C272118f.A01(131951);
                                                                D10.A00(fbUserSession16, enumC122555pn, "default_settings");
                                                                c48cEdit = C122545pm.A01(c122545pm).edit();
                                                            }
                                                            c48cEdit.Ck8(C122545pm.A02(c122545pm, c28061Ce), iA082);
                                                            c48cEdit.commit();
                                                        }
                                                    }
                                                };
                                            } else if (i == 40) {
                                                final FbUserSession fbUserSession16 = this.A0I.A01;
                                                c141656jy = new InterfaceC30531Og(fbUserSession16) { // from class: X.5po
                                                    public final C273418w A00;
                                                    public final FbUserSession A01;

                                                    {
                                                        this.A01 = fbUserSession16;
                                                        this.A00 = AbstractC29061Hl.A02(fbUserSession16, 82433);
                                                    }

                                                    @Override // p000X.InterfaceC30531Og
                                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                        C24750yX.A0G(str, 1);
                                                        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                            throw C18P.A0c(str);
                                                        }
                                                        boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A03(), 72341336757574451L);
                                                        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A00);
                                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                        if (interfaceExecutorC879147rARm.CtE(new C56270RzM(1, mailboxFeature, mailboxFutureImplA04, zA1V))) {
                                                            return;
                                                        }
                                                        mailboxFutureImplA04.cancel(false);
                                                    }
                                                };
                                            } else if (i == 41) {
                                                C39591o3 c39591o327 = this.A0I;
                                                final Context context11 = c39591o327.A00;
                                                final FbUserSession fbUserSession17 = c39591o327.A01;
                                                c141656jy = new InterfaceC30531Og(fbUserSession17, context11) { // from class: X.5pr
                                                    public final Context A00;
                                                    public final FbUserSession A01;

                                                    {
                                                        this.A00 = context11;
                                                        this.A01 = fbUserSession17;
                                                    }

                                                    @Override // p000X.InterfaceC30531Og
                                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                        C24750yX.A0G(str, 1);
                                                        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                            throw C18P.A0c(str);
                                                        }
                                                        C271918d c271918dA00 = C271918d.A00(82276);
                                                        C122605ps c122605ps = (C122605ps) AbstractC272018e.A05(100177);
                                                        FbUserSession fbUserSession18 = this.A01;
                                                        int i2 = Calendar.getInstance().get(6);
                                                        String str2 = ((FbUserSessionImpl) fbUserSession18).A02;
                                                        C28081Cg c28081Cg = C28061Ce.A01;
                                                        C28061Ce c28061Ce = AbstractC28041Cc.A0A;
                                                        if (!C24750yX.areEqual(String.valueOf(i2), C273418w.A0B(c122605ps.A00).BGH(AbstractC93744aC.A0N(c28081Cg, c28061Ce, "has_nido_query_run", str2)))) {
                                                            C27175Cq6 c27175Cq6 = (C27175Cq6) c271918dA00.get();
                                                            C28061Ce c28061CeA0N = AbstractC93744aC.A0N(c28081Cg, c28061Ce, ECE.A00(172), str2);
                                                            C28061Ce c28061CeA0N2 = AbstractC93744aC.A0N(c28081Cg, c28061Ce, ECE.A00(88), str2);
                                                            C28061Ce c28061CeA0N3 = AbstractC93744aC.A0N(c28081Cg, c28061Ce, "has_nido_query_run", str2);
                                                            C273418w.A0J(c27175Cq6.A01, new H8S(4, c28061CeA0N3, c28061CeA0N2, c28061CeA0N, fbUserSession18, c27175Cq6), AbstractC93744aC.A0T(fbUserSession18, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C153977Hk.class, null, "IsNidoUser", null, "fbandroid", null, 663192893, 0, 4161759388L, 4161759388L, false, true))));
                                                        }
                                                    }
                                                };
                                            } else if (i == 42) {
                                                C39591o3 c39591o328 = this.A0I;
                                                c141656jy = new C122795qG(c39591o328.A01, c39591o328.A00);
                                            } else if (i == 43) {
                                                C39591o3 c39591o329 = this.A0I;
                                                final Context context12 = c39591o329.A00;
                                                final FbUserSession fbUserSession18 = c39591o329.A01;
                                                c141656jy = new InterfaceC30531Og(fbUserSession18, context12) { // from class: X.5qH
                                                    public final Context A00;
                                                    public final FbUserSession A01;

                                                    {
                                                        this.A00 = context12;
                                                        this.A01 = fbUserSession18;
                                                    }

                                                    @Override // p000X.InterfaceC30531Og
                                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                        C24750yX.A0G(interfaceC872644c, 0);
                                                        C24750yX.A0G(str, 1);
                                                        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                            throw C18P.A0c(str);
                                                        }
                                                        FbUserSession fbUserSession19 = this.A01;
                                                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341693240712701L)) {
                                                            ((HP2) C273318u.A05(this.A00, 98306)).DC7(fbUserSession19, null, EnumC476227t.A02);
                                                        }
                                                    }
                                                };
                                            } else if (i == 44) {
                                                C39591o3 c39591o330 = this.A0I;
                                                c141656jy = new C5qJ(c39591o330.A01, c39591o330.A00);
                                            } else {
                                                if (i == 45) {
                                                    if (this.A02.isEnabled()) {
                                                        final FbUserSession fbUserSession19 = this.A0I.A01;
                                                        interfaceC30531Og3 = new InterfaceC30531Og(fbUserSession19) { // from class: X.3UF
                                                            public final FbUserSession A00;

                                                            {
                                                                this.A00 = fbUserSession19;
                                                            }

                                                            @Override // p000X.InterfaceC30531Og
                                                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                C24750yX.A0G(str, 1);
                                                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                                    throw C18P.A0c(str);
                                                                }
                                                                C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                                                                FbUserSession fbUserSession20 = this.A00;
                                                                if (C18N.A1X(C1CO.A08(), 36325471886727707L)) {
                                                                    ThreadsCollection threadsCollectionA06 = ((C36611i3) C273418w.A0D(AbstractC29061Hl.A02(fbUserSession20, 16671))).A06(fbUserSession20, EnumC28011By.A0M, EnumC28201Db.A02);
                                                                    C24750yX.A0C(threadsCollectionA06);
                                                                    Iterator<E> it = threadsCollectionA06.A00().iterator();
                                                                    while (it.hasNext()) {
                                                                        ThreadKey threadKey = (ThreadKey) it.next();
                                                                        if (threadKey.A13() && !c34781ei.A1T(C18O.A0g(threadKey))) {
                                                                            AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) AbstractC29061Hl.A06(fbUserSession20, 82609);
                                                                            String strValueOf = String.valueOf(threadKey.A02);
                                                                            Map map = aiBotImmersiveRepository.A07;
                                                                            if (!map.containsKey(strValueOf)) {
                                                                                Integer num = C0RG.A00;
                                                                                map.put(strValueOf, AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22550AnU(aiBotImmersiveRepository, strValueOf, null, 10), AbstractC43031uk.A06(num), 2));
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (c34781ei.A11(fbUserSession20) && C34781ei.A0Y(fbUserSession20)) {
                                                                    AiBotImmersiveRepository aiBotImmersiveRepository2 = (AiBotImmersiveRepository) AbstractC29061Hl.A06(fbUserSession20, 82609);
                                                                    boolean zA0X = C34781ei.A0X(fbUserSession20);
                                                                    InterfaceC880948m interfaceC880948m = aiBotImmersiveRepository2.A0A;
                                                                    if (interfaceC880948m != null) {
                                                                        interfaceC880948m.ADv(null);
                                                                    }
                                                                    Integer num2 = C0RG.A00;
                                                                    aiBotImmersiveRepository2.A0A = AbstractC42681u7.A02(null, AbstractC43031uk.A02(num2), new C22438Alc(aiBotImmersiveRepository2, null, 4, zA0X), AbstractC43031uk.A06(num2), 2);
                                                                }
                                                            }
                                                        };
                                                    } else {
                                                        interfaceC30531Og3 = C40071ov.A00;
                                                    }
                                                    return interfaceC30531Og3;
                                                }
                                                if (i == 46) {
                                                    if (this.A03.isEnabled()) {
                                                        C39591o3 c39591o331 = this.A0I;
                                                        final Context context13 = c39591o331.A00;
                                                        final FbUserSession fbUserSession20 = c39591o331.A01;
                                                        interfaceC30531Og2 = new InterfaceC30531Og(fbUserSession20, context13) { // from class: X.3UI
                                                            public final Context A00;
                                                            public final FbUserSession A01;

                                                            {
                                                                this.A00 = context13;
                                                                this.A01 = fbUserSession20;
                                                            }

                                                            @Override // p000X.InterfaceC30531Og
                                                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                C24750yX.A0G(str, 1);
                                                                if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                                    throw C18P.A0c(str);
                                                                }
                                                                AbstractC30195ECn.A00().A01(this.A00, C2ON.A0B, this.A01);
                                                            }
                                                        };
                                                    } else {
                                                        interfaceC30531Og2 = C40071ov.A00;
                                                    }
                                                    return interfaceC30531Og2;
                                                }
                                                if (i == 47) {
                                                    c141656jy = new C122615pt(this.A0I.A01);
                                                } else {
                                                    if (i == 48) {
                                                        if (this.A0M.isEnabled()) {
                                                            C39591o3 c39591o332 = this.A0I;
                                                            c122645pw = new C122645pw(c39591o332.A01, c39591o332.A00);
                                                        } else {
                                                            c122645pw = C40071ov.A00;
                                                        }
                                                        return c122645pw;
                                                    }
                                                    if (i == 49) {
                                                        return this.A0T.isEnabled() ? new H6M(this.A0I.A01) : C40071ov.A00;
                                                    }
                                                    if (i == 50) {
                                                        if (this.A0F.isEnabled()) {
                                                            final FbUserSession fbUserSession21 = this.A0I.A01;
                                                            interfaceC30531Og = new InterfaceC30531Og(fbUserSession21) { // from class: X.5q0
                                                                public final FbUserSession A00;

                                                                {
                                                                    this.A00 = fbUserSession21;
                                                                }

                                                                @Override // p000X.InterfaceC30531Og
                                                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                    C24750yX.A0I(interfaceC872644c, str);
                                                                    if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                                        throw C18P.A0c(str);
                                                                    }
                                                                    C272118f.A01(68701);
                                                                    ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343346802337658L);
                                                                }
                                                            };
                                                        } else {
                                                            interfaceC30531Og = C40071ov.A00;
                                                        }
                                                        return interfaceC30531Og;
                                                    }
                                                    if (i == 51) {
                                                        C39601o4 c39601o4 = this.A09;
                                                        if (c39601o4.isEnabled()) {
                                                            C39591o3 c39591o333 = this.A0I;
                                                            c57132hA = new C57132hA(c39591o333.A00, c39591o333.A01, c39601o4);
                                                        } else {
                                                            c57132hA = C40071ov.A00;
                                                        }
                                                        return c57132hA;
                                                    }
                                                    if (i == 52) {
                                                        C39591o3 c39591o334 = this.A0I;
                                                        c141656jy = new C463622e(c39591o334.A00, c39591o334.A01, c39591o334.A02);
                                                    } else if (i == 53) {
                                                        final FbUserSession fbUserSession22 = this.A0I.A01;
                                                        c141656jy = new InterfaceC30531Og(fbUserSession22) { // from class: X.5kU
                                                            public boolean A01;
                                                            public final FbUserSession A02;
                                                            public final C273418w A03 = C273518x.A00(67225);
                                                            public final C273418w A04 = C273518x.A00(67226);
                                                            public EnumC28201Db A00 = EnumC28201Db.A02;

                                                            {
                                                                this.A02 = fbUserSession22;
                                                            }

                                                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                                            /* JADX WARN: Removed duplicated region for block: B:51:0x0149  */
                                                            /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
                                                            @Override // p000X.InterfaceC30531Og
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                EnumC28201Db enumC28201Db;
                                                                C30591Op c30591Op;
                                                                short s;
                                                                C0M4 c0m4;
                                                                Boolean bool;
                                                                Long l;
                                                                C24750yX.A0G(interfaceC872644c, 0);
                                                                C24750yX.A0G(str, 1);
                                                                switch (str.hashCode()) {
                                                                    case -1286617456:
                                                                        if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate")) {
                                                                            OnInboxLoadStateUpdate onInboxLoadStateUpdate = (OnInboxLoadStateUpdate) interfaceC872644c;
                                                                            C24750yX.A0G(onInboxLoadStateUpdate, 0);
                                                                            if (C24750yX.areEqual(onInboxLoadStateUpdate.A01, "error")) {
                                                                                c30591Op = (C30591Op) C273418w.A0D(this.A04);
                                                                                s = 87;
                                                                                c0m4 = c30591Op.A01.A00;
                                                                                if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(283652050)) {
                                                                                    return;
                                                                                }
                                                                                C18N.A0W(c0m4).markerEnd(283652050, s);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case -812952152:
                                                                        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                                                                            C2RD c2rd = (C2RD) this.A03.A00.get();
                                                                            FbUserSession fbUserSession23 = this.A02;
                                                                            EnumC28201Db enumC28201Db2 = this.A00;
                                                                            C24750yX.A0G(enumC28201Db2, 1);
                                                                            C2RD.A05(fbUserSession23, c2rd, enumC28201Db2, null, 3);
                                                                            return;
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case 422471600:
                                                                        if (str.equals(C18M.A00(1162))) {
                                                                            this.A01 = true;
                                                                            C2RD c2rd2 = (C2RD) C273418w.A0D(this.A03);
                                                                            FbUserSession fbUserSession24 = this.A02;
                                                                            EnumC28201Db enumC28201Db3 = this.A00;
                                                                            C24750yX.A0G(enumC28201Db3, 1);
                                                                            C273418w.A0G(c2rd2.A01);
                                                                            if (C35701gQ.A00(fbUserSession24, enumC28201Db3)) {
                                                                                C2RD.A04(null, C2KS.A0J, enumC28201Db3, null, null, null, null);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case 744943903:
                                                                        if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered")) {
                                                                            c30591Op = (C30591Op) this.A04.A00.get();
                                                                            s = 2;
                                                                            c0m4 = c30591Op.A01.A00;
                                                                            if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(283652050)) {
                                                                            }
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case 826782254:
                                                                        if (str.equals(C18M.A00(1164))) {
                                                                            OnThreadTypeFilterInit onThreadTypeFilterInit = (OnThreadTypeFilterInit) interfaceC872644c;
                                                                            C24750yX.A0G(onThreadTypeFilterInit, 0);
                                                                            enumC28201Db = onThreadTypeFilterInit.A00;
                                                                            this.A00 = enumC28201Db;
                                                                            return;
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case 1942735149:
                                                                        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                                                                            ((C2RD) this.A03.A00.get()).A06(this.A02, this.A00, null, this.A01);
                                                                            return;
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case 2098069214:
                                                                        if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread")) {
                                                                            OnThreadListOpenThread onThreadListOpenThread = (OnThreadListOpenThread) interfaceC872644c;
                                                                            C24750yX.A0G(onThreadListOpenThread, 0);
                                                                            C1736989d c1736989d = onThreadListOpenThread.A00;
                                                                            C2RD c2rd3 = (C2RD) this.A03.A00.get();
                                                                            FbUserSession fbUserSession25 = this.A02;
                                                                            EnumC28201Db enumC28201Db4 = this.A00;
                                                                            Long lValueOf = c1736989d != null ? Long.valueOf(c1736989d.A01.A04) : null;
                                                                            boolean z = this.A01;
                                                                            if (c1736989d != null) {
                                                                                bool = c1736989d.A02;
                                                                                l = c1736989d.A03;
                                                                            } else {
                                                                                bool = null;
                                                                                l = null;
                                                                            }
                                                                            C24750yX.A0G(enumC28201Db4, 1);
                                                                            c2rd3.A01.A00.get();
                                                                            if (!C35701gQ.A00(fbUserSession25, enumC28201Db4)) {
                                                                                C2RD.A05(fbUserSession25, c2rd3, enumC28201Db4, null, 2);
                                                                                return;
                                                                            } else {
                                                                                C2RD.A03(C24750yX.areEqual(bool, true) ? C2RE.UNREAD_THREAD : null, null, C2KS.A0S, C2RD.A02(c2rd3, enumC28201Db4, z), lValueOf, null, l);
                                                                                return;
                                                                            }
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    case 2118359254:
                                                                        if (str.equals(C18M.A00(1163))) {
                                                                            OnThreadTypeFilterChanged onThreadTypeFilterChanged = (OnThreadTypeFilterChanged) interfaceC872644c;
                                                                            C24750yX.A0G(onThreadTypeFilterChanged, 0);
                                                                            enumC28201Db = onThreadTypeFilterChanged.A00;
                                                                            this.A00 = enumC28201Db;
                                                                            return;
                                                                        }
                                                                        throw C18P.A0c(str);
                                                                    default:
                                                                        throw C18P.A0c(str);
                                                                }
                                                            }
                                                        };
                                                    } else {
                                                        if (i != 54) {
                                                            throw new C0zg();
                                                        }
                                                        c141656jy = new C141656jy(this.A0I.A01);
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
        }
        return c141656jy;
    }
}
