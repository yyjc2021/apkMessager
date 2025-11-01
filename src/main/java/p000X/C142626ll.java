package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.advancedcrypto.receiverfetch.nux.ReceiverFetchNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.initparams.metadataprovider.threadviewsource.model.ThreadViewSourceMetadata;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillEventHandler;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.6ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142626ll implements C4EK, C4F9 {
    public static final Map A0x;
    public C144066oD A00;
    public C144026o9 A01;
    public C144016o8 A02;
    public C142976mM A03;
    public C144056oC A04;
    public C144206oR A05;
    public C143926nz A06;
    public C144076oE A07;
    public C144166oN A08;
    public C143956o2 A09;
    public C144236oU A0A;
    public C144006o7 A0B;
    public C144226oT A0C;
    public C144246oV A0D;
    public C144176oO A0E;
    public C143946o1 A0F;
    public C144116oI A0G;
    public C144106oH A0H;
    public C144136oK A0I;
    public C144186oP A0J;
    public C39641oA A0K;
    public C28404DZp A0L;
    public C144046oB A0M;
    public C143976o4 A0N;
    public C143936o0 A0O;
    public C144146oL A0P;
    public C143966o3 A0Q;
    public C39661oC A0R;
    public C144126oJ A0S;
    public C143996o6 A0T;
    public C144156oM A0U;
    public C144036oA A0V;
    public C144266oX A0W;
    public C144276oY A0X;
    public C135086Ve A0Y;
    public C144086oF A0Z;
    public C144306ob A0a;
    public C143986o5 A0b;
    public C6VZ A0c;
    public C144296oa A0d;
    public C144196oQ A0e;
    public C144286oZ A0f;
    public C144256oW A0g;
    public C144096oG A0h;
    public InterfaceC165497o5 A0i;
    public InterfaceC165497o5 A0j;
    public final Context A0k;
    public final LifecycleOwner A0l;
    public final ViewModelStoreOwner A0m;
    public final FbUserSession A0n;
    public final InterfaceC875145m A0o;
    public final C142976mM A0p;
    public final ThreadKey A0q;
    public final InterfaceC89624Gb A0r;
    public final C34251de A0s;
    public final AbstractC1727184t A0t;
    public final EnumC28021Bz A0u;
    public final C143536nK A0v;
    public final C143636nW A0w;

    static {
        C03R[] c03rArr = new C03R[57];
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.jumppill.events.JumpToMessageEvent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(1), new C1OS(2), new C1OS(5), new C1OS(7), new C1OS(12), new C1OS(13)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(88), new C1OS(90)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnResume", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(4), new C1OS(6), new C1OS(9), new C1OS(16), new C1OS(17), new C1OS(19), new C1OS(21), new C1OS(44)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(85), new C1OS(87)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnPause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(4), new C1OS(6), new C1OS(9), new C1OS(16), new C1OS(17), new C1OS(19), new C1OS(21), new C1OS(44)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(49)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(85)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3), new C1OS(8), new C1OS(11), new C1OS(15), new C1OS(46)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(58)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(85), new C1OS(93)), 4))), new C03R("com.facebook.xapp.messaging.threadview.theme.event.OnThemeChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(3)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4), new C1OS(18), new C1OS(20), new C1OS(23), new C1OS(27)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(5)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(7)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8), new C1OS(29), new C1OS(35), new C1OS(42)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(49)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(60), new C1OS(61), new C1OS(75)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(79), new C1OS(82), new C1OS(83)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(86), new C1OS(97), new C1OS(99)), 4))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8), new C1OS(29)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(83)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(86), new C1OS(97), new C1OS(99)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroyView", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(8), new C1OS(46)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(10), new C1OS(22), new C1OS(26), new C1OS(27), new C1OS(28), new C1OS(29), new C1OS(30), new C1OS(31), new C1OS(37), new C1OS(39)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(50)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(58), new C1OS(59), new C1OS(62), new C1OS(69), new C1OS(72), new C1OS(73), new C1OS(74)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(76), new C1OS(78), new C1OS(80), new C1OS(83)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(84), new C1OS(88), new C1OS(89), new C1OS(91), new C1OS(92), new C1OS(94), new C1OS(95), new C1OS(96), new C1OS(98)), 4))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(11), new C1OS(25), new C1OS(33)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(59), new C1OS(64)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(76), new C1OS(81)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(84)), 4))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(11), new C1OS(25), new C1OS(33)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(59), new C1OS(64)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(76), new C1OS(80), new C1OS(81)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(84), new C1OS(95), new C1OS(100)), 4))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateSurface", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(11)), 0))), new C03R("com.facebook.xapp.messaging.powerups.events.OnTapPowerUpInThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(11)), 0))), new C03R("com.facebook.xapp.messaging.powerups.events.OnDoubleTapPowerUpInThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(11)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(14), new C1OS(17), new C1OS(24)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(48), new C1OS(50)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(71)), 2))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(14), new C1OS(17)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(50)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(63), new C1OS(71)), 2))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(17)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnBeforePause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(17)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnStop", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(17)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(50)), 1))), new C03R("com.facebook.xapp.messaging.xma.event.OnXmaRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(26)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 1))), new C03R("com.facebook.xapp.messaging.xma.event.OnXmaLoadingRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(26)), 0))), new C03R("com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(26)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 1))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(29), new C1OS(31), new C1OS(32), new C1OS(39)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(57)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(62), new C1OS(65), new C1OS(66), new C1OS(67), new C1OS(68), new C1OS(70), new C1OS(71), new C1OS(73)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(76), new C1OS(77), new C1OS(80)), 3), new C1OT(AbstractC16250gj.A1H(new C1OS(84), new C1OS(92), new C1OS(94), new C1OS(96)), 4)))}, 0, c03rArr, 0, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(29)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(95)), 4))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnSentMessageDelivered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(34)), 0))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(34), new C1OS(36)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(53)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(76), new C1OS(78), new C1OS(80), new C1OS(81)), 3))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageFailedToSent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(34)), 0))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(38)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(39)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(39)), 0))), new C03R("com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(40), new C1OS(41)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(52)), 1))), new C03R("com.facebook.xapp.messaging.admin.event.OnAdminTextVisibleEvent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(43)), 0))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(45)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(95), new C1OS(99)), 4))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(46)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(88), new C1OS(93)), 4))), new C03R("com.facebook.xapp.messaging.audio.playback.event.OnAudioMessagePlaybackCompleted", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(47)), 0))), new C03R("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageFinishedStreaming", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(50)), 1))), new C03R("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageStartedStreaming", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(50)), 1))), new C03R("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 1))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessagesRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(51)), 1))), new C03R("com.facebook.xapp.messaging.xma.event.XmaClickEvent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(52)), 1))), new C03R("com.facebook.xapp.messaging.xma.event.XmaImpressionEvent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(52), new C1OS(55)), 1))), new C03R("com.facebook.xapp.messaging.message.click.logging.event.ShareButtonClickedEvent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(54)), 1))), new C03R("com.facebook.xapp.messaging.aibot.logging.events.OnAIButtonRailTap", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(56)), 1))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(59)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(76)), 3))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(64)), 2), new C1OT(AbstractC16250gj.A1H(new C1OS(89), new C1OS(94), new C1OS(96)), 4))), new C03R("com.facebook.xapp.messaging.audio.voicetranscription.event.OnRequestVoiceTranscriptionText", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(69)), 2))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadForegrounded", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(76)), 3))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadBackgrounded", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(76)), 3))), new C03R("com.facebook.orca.threadview.events.OnMessageListChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(76)), 3))), new C03R("com.facebook.xapp.messaging.visibility.dialog.events.OnDialogNoLongerShowing", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(83)), 3)))}, 0, c03rArr, 27, 27);
        System.arraycopy(new C03R[]{new C03R("com.facebook.xapp.messaging.visibility.dialog.events.OnDialogShowing", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(83)), 3))), new C03R("com.facebook.messaging.msys.thread.chatheads.events.OnChatHeadContentHiddenEvent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(89)), 4))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadDestroyed", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(99)), 4)))}, 0, c03rArr, 54, 3);
        A0x = C05A.A0D(c03rArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x02e0 A[PHI: r0 r1
      0x02e0: PHI (r0v12 java.lang.String) = 
      (r0v11 java.lang.String)
      (r0v14 java.lang.String)
      (r0v15 java.lang.String)
      (r0v16 java.lang.String)
      (r0v17 java.lang.String)
      (r0v22 java.lang.String)
      (r0v24 java.lang.String)
      (r0v26 java.lang.String)
      (r0v28 java.lang.String)
      (r0v30 java.lang.String)
      (r0v32 java.lang.String)
      (r0v34 java.lang.String)
      (r0v36 java.lang.String)
      (r0v38 java.lang.String)
      (r0v40 java.lang.String)
      (r0v42 java.lang.String)
      (r0v44 java.lang.String)
      (r0v46 java.lang.String)
      (r0v48 java.lang.String)
      (r0v50 java.lang.String)
      (r0v52 java.lang.String)
      (r0v57 java.lang.String)
      (r0v59 java.lang.String)
      (r0v61 java.lang.String)
      (r0v63 java.lang.String)
      (r0v65 java.lang.String)
      (r0v67 java.lang.String)
      (r0v69 java.lang.String)
      (r0v71 java.lang.String)
      (r0v73 java.lang.String)
      (r0v75 java.lang.String)
      (r0v77 java.lang.String)
      (r0v79 java.lang.String)
      (r0v81 java.lang.String)
      (r0v83 java.lang.String)
      (r0v85 java.lang.String)
      (r0v87 java.lang.String)
      (r0v89 java.lang.String)
      (r0v91 java.lang.String)
      (r0v93 java.lang.String)
      (r0v95 java.lang.String)
      (r0v97 java.lang.String)
      (r0v99 java.lang.String)
     binds: [B:3:0x0052, B:5:0x005f, B:7:0x006c, B:9:0x0079, B:11:0x0086, B:15:0x00a2, B:17:0x00b1, B:19:0x00c0, B:21:0x00cf, B:23:0x00de, B:25:0x00ed, B:27:0x00fc, B:29:0x010b, B:31:0x011a, B:33:0x0129, B:35:0x0138, B:37:0x0147, B:39:0x0156, B:41:0x0165, B:43:0x0174, B:45:0x0183, B:49:0x019e, B:51:0x01ad, B:53:0x01bc, B:55:0x01cb, B:57:0x01da, B:59:0x01e9, B:61:0x01f8, B:63:0x0207, B:65:0x0216, B:67:0x0225, B:69:0x0234, B:71:0x0243, B:73:0x0252, B:75:0x0261, B:77:0x0270, B:79:0x027f, B:81:0x028e, B:83:0x029d, B:85:0x02ac, B:87:0x02bb, B:89:0x02ca, B:91:0x02d9] A[DONT_GENERATE, DONT_INLINE]
      0x02e0: PHI (r1v3 java.lang.Object) = 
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
      (r1v69 java.lang.Object)
      (r1v71 java.lang.Object)
      (r1v73 java.lang.Object)
      (r1v75 java.lang.Object)
      (r1v77 java.lang.Object)
      (r1v79 java.lang.Object)
      (r1v81 java.lang.Object)
      (r1v83 java.lang.Object)
      (r1v85 java.lang.Object)
      (r1v87 java.lang.Object)
     binds: [B:3:0x0052, B:5:0x005f, B:7:0x006c, B:9:0x0079, B:11:0x0086, B:15:0x00a2, B:17:0x00b1, B:19:0x00c0, B:21:0x00cf, B:23:0x00de, B:25:0x00ed, B:27:0x00fc, B:29:0x010b, B:31:0x011a, B:33:0x0129, B:35:0x0138, B:37:0x0147, B:39:0x0156, B:41:0x0165, B:43:0x0174, B:45:0x0183, B:49:0x019e, B:51:0x01ad, B:53:0x01bc, B:55:0x01cb, B:57:0x01da, B:59:0x01e9, B:61:0x01f8, B:63:0x0207, B:65:0x0216, B:67:0x0225, B:69:0x0234, B:71:0x0243, B:73:0x0252, B:75:0x0261, B:77:0x0270, B:79:0x027f, B:81:0x028e, B:83:0x029d, B:85:0x02ac, B:87:0x02bb, B:89:0x02ca, B:91:0x02d9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C142626ll(Context context, LifecycleOwner lifecycleOwner, ViewModelStoreOwner viewModelStoreOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C142976mM c142976mM, ThreadKey threadKey, InterfaceC89624Gb interfaceC89624Gb, C34251de c34251de, AbstractC1727184t abstractC1727184t, EnumC28021Bz enumC28021Bz, C143536nK c143536nK, C143636nW c143636nW) {
        this.A0k = context;
        this.A0p = c142976mM;
        this.A0q = threadKey;
        this.A0n = fbUserSession;
        this.A0u = enumC28021Bz;
        this.A0l = lifecycleOwner;
        this.A0o = interfaceC875145m;
        this.A0r = interfaceC89624Gb;
        this.A0w = c143636nW;
        this.A0t = abstractC1727184t;
        this.A0s = c34251de;
        this.A0m = viewModelStoreOwner;
        this.A0v = c143536nK;
        C186608qJ c186608qJ = new C186608qJ(this, 28);
        C1OX c1ox = new C1OX(c142976mM);
        c186608qJ.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        ArrayList arrayList2 = c1ox.A01;
        this.A03 = (C142976mM) c4hh;
        Object obj = arrayList.get(0);
        String str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewUiThreadQueueConfig";
        if (obj != null) {
            this.A06 = (C143926nz) obj;
            obj = arrayList.get(1);
            str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewLoggingQueueConfig";
            if (obj != null) {
                this.A04 = (C144056oC) obj;
                obj = arrayList.get(2);
                str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.provider.ThreadViewCriticalPathAwareBackgroundQueueConfig";
                if (obj != null) {
                    this.A07 = (C144076oE) obj;
                    obj = arrayList.get(3);
                    str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.provider.ThreadViewCriticalPathAwareIdleBackgroundQueueConfig";
                    if (obj != null) {
                        this.A08 = (C144166oN) obj;
                        obj = arrayList.get(4);
                        str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewNonUiThreadQueueConfig";
                        if (obj != null) {
                            this.A05 = (C144206oR) obj;
                            Object obj2 = arrayList2.get(8);
                            if (obj2 != null) {
                                this.A0j = (InterfaceC165497o5) obj2;
                                obj = arrayList2.get(10);
                                str = "null cannot be cast to non-null type com.facebook.messaging.msys.thread.mediablur.statushandler.MediaBlurStatusesHandlerConfig";
                                if (obj != null) {
                                    this.A0O = (C143936o0) obj;
                                    obj = arrayList2.get(14);
                                    str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.seenstate.BroadcastSeenStateConfig";
                                    if (obj != null) {
                                        this.A0F = (C143946o1) obj;
                                        obj = arrayList2.get(15);
                                        str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.bottomsheet.firstentry.CutoverEducationInterstitialThreadViewFirstEntryConfig";
                                        if (obj != null) {
                                            this.A09 = (C143956o2) obj;
                                            obj = arrayList2.get(17);
                                            str = "null cannot be cast to non-null type com.facebook.messaging.msys.thread.screenshot.screenshotdetection.threadviewlifecycle.ScreenshotDetectionHandlerConfig";
                                            if (obj != null) {
                                                this.A0Q = (C143966o3) obj;
                                                obj = arrayList2.get(18);
                                                str = "null cannot be cast to non-null type com.facebook.messaging.msys.thread.dismiss.events.reaction.AutoDismissReactionConfig";
                                                if (obj != null) {
                                                    this.A0N = (C143976o4) obj;
                                                    obj = arrayList2.get(19);
                                                    str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.supportinclusion.proactivewarning.msys.lifecycle.ProactiveWarningMsysThreadViewLifecycleConfig";
                                                    if (obj != null) {
                                                        this.A0b = (C143986o5) obj;
                                                        obj = arrayList2.get(21);
                                                        str = "null cannot be cast to non-null type com.facebook.messaging.threadlist.observer.msys.ListObserverConfig";
                                                        if (obj != null) {
                                                            this.A0T = (C143996o6) obj;
                                                            obj = arrayList2.get(23);
                                                            str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.DisappearingMessageAdminMessageEventHandlerConfig";
                                                            if (obj != null) {
                                                                this.A0B = (C144006o7) obj;
                                                                obj = arrayList2.get(25);
                                                                str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.receiverfetch.nux.ReceiverFetchNuxConfig";
                                                                if (obj != null) {
                                                                    this.A02 = (C144016o8) obj;
                                                                    obj = arrayList2.get(26);
                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.receiverfetch.dispatch.ReceiverFetchDispatchConfig";
                                                                    if (obj != null) {
                                                                        this.A01 = (C144026o9) obj;
                                                                        obj = arrayList2.get(27);
                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.lockchat.handler.LockedChatEventHandlerConfig";
                                                                        if (obj != null) {
                                                                            this.A0K = (C39641oA) obj;
                                                                            obj = arrayList2.get(29);
                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.reciprocity.handler.ReciprocityRapidFeedbackSurveyEventHandlerConfig";
                                                                            if (obj != null) {
                                                                                this.A0R = (C39661oC) obj;
                                                                                obj = arrayList2.get(45);
                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.AiLookupFloatingPillConfig";
                                                                                if (obj != null) {
                                                                                    this.A0V = (C144036oA) obj;
                                                                                    obj = arrayList2.get(46);
                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.msys.thread.chatheads.draghandler.ChatHeadDragToDismissConfig";
                                                                                    if (obj != null) {
                                                                                        this.A0M = (C144046oB) obj;
                                                                                        obj = arrayList2.get(55);
                                                                                        str = "null cannot be cast to non-null type com.facebook.growth.messaging.xma.logging.videouimetadatalogging.VideoXmaUiDebuggingEventHandlerConfig";
                                                                                        if (obj != null) {
                                                                                            this.A00 = (C144066oD) obj;
                                                                                            obj = arrayList2.get(63);
                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.video.videoplayer.PauseVideosOnExitE2EEHandlerConfig";
                                                                                            if (obj != null) {
                                                                                                this.A0Z = (C144086oF) obj;
                                                                                                obj2 = arrayList2.get(64);
                                                                                                if (obj2 != null) {
                                                                                                    this.A0i = (InterfaceC165497o5) obj2;
                                                                                                    obj = arrayList2.get(65);
                                                                                                    str = "null cannot be cast to non-null type com.facebook.xapp.messaging.reactions.animated.preload.AnimatedReactionsPreloadHandlerConfig";
                                                                                                    if (obj != null) {
                                                                                                        this.A0h = (C144096oG) obj;
                                                                                                        obj = arrayList2.get(66);
                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.plugins.nvrestorethreadbanner.renderhanlder.ThreadViewRestoreBannerConfig";
                                                                                                        if (obj != null) {
                                                                                                            this.A0H = (C144106oH) obj;
                                                                                                            obj = arrayList2.get(67);
                                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.dma.messagerequestnux.DMAMessageRequestNuxConfig";
                                                                                                            if (obj != null) {
                                                                                                                this.A0G = (C144116oI) obj;
                                                                                                                obj = arrayList2.get(68);
                                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.secretconversations.threadviewbanner.ThreadViewSecretConversationDeprecationBannerConfig";
                                                                                                                if (obj != null) {
                                                                                                                    this.A0S = (C144126oJ) obj;
                                                                                                                    obj = arrayList2.get(70);
                                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.plugins.restorebigcard.RestoreBigCardVisibilityHandlerConfig";
                                                                                                                    if (obj != null) {
                                                                                                                        this.A0I = (C144136oK) obj;
                                                                                                                        obj = arrayList2.get(71);
                                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.msys.thread.nux.ThreadDetailsNuxHandlerConfig";
                                                                                                                        if (obj != null) {
                                                                                                                            this.A0P = (C144146oL) obj;
                                                                                                                            obj = arrayList2.get(72);
                                                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.threadlist.pin.handler.PinnedThreadNuxHandlerConfig";
                                                                                                                            if (obj != null) {
                                                                                                                                this.A0U = (C144156oM) obj;
                                                                                                                                obj = arrayList2.get(75);
                                                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.magicwords.eventhandler.DefaultMagicWordsConfig";
                                                                                                                                if (obj != null) {
                                                                                                                                    this.A0L = (C28404DZp) obj;
                                                                                                                                    obj = arrayList2.get(78);
                                                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.quickpromotion.StaxE2eeThreadViewMessageSentQpTriggerHandlerConfig";
                                                                                                                                    if (obj != null) {
                                                                                                                                        this.A0E = (C144176oO) obj;
                                                                                                                                        obj = arrayList2.get(80);
                                                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.intentdetection.handlers.IntentDetectionStaxEventHandlerConfig";
                                                                                                                                        if (obj != null) {
                                                                                                                                            this.A0J = (C144186oP) obj;
                                                                                                                                            obj = arrayList2.get(81);
                                                                                                                                            str = "null cannot be cast to non-null type com.facebook.xapp.messaging.contextualmessage.eventhandler.ContextualMessageDetectionEventHandlerConfig";
                                                                                                                                            if (obj != null) {
                                                                                                                                                this.A0e = (C144196oQ) obj;
                                                                                                                                                obj = arrayList2.get(83);
                                                                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.ondevicenudity.banners.eventhandler.ODNCBannerThreadStateConfig";
                                                                                                                                                if (obj != null) {
                                                                                                                                                    this.A0a = (C144306ob) obj;
                                                                                                                                                    obj = arrayList2.get(86);
                                                                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.ephemeral.MessageImmediatelyDisappearAfterSeenHandlerConfig";
                                                                                                                                                    if (obj != null) {
                                                                                                                                                        this.A0C = (C144226oT) obj;
                                                                                                                                                        obj = arrayList2.get(87);
                                                                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.cutovermigration.ThreadViewCutoverMigrationTriggerConfig";
                                                                                                                                                        if (obj != null) {
                                                                                                                                                            this.A0A = (C144236oU) obj;
                                                                                                                                                            obj = arrayList2.get(89);
                                                                                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.messagelist.ResetMsysMessageListConfig";
                                                                                                                                                            if (obj != null) {
                                                                                                                                                                this.A0D = (C144246oV) obj;
                                                                                                                                                                obj = arrayList2.get(92);
                                                                                                                                                                str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.unknowncontact.messagerequests.invitemodel.nux.InviteModelNuxEventHandlerConfig";
                                                                                                                                                                if (obj != null) {
                                                                                                                                                                    this.A0c = (C6VZ) obj;
                                                                                                                                                                    obj = arrayList2.get(94);
                                                                                                                                                                    str = "null cannot be cast to non-null type com.facebook.xapp.messaging.message.unreadcontent.eventhandler.UnreadContentHandlerConfig";
                                                                                                                                                                    if (obj != null) {
                                                                                                                                                                        this.A0g = (C144256oW) obj;
                                                                                                                                                                        obj = arrayList2.get(95);
                                                                                                                                                                        str = "null cannot be cast to non-null type com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.AiSummaryFloatingPillConfig";
                                                                                                                                                                        if (obj != null) {
                                                                                                                                                                            this.A0W = (C144266oX) obj;
                                                                                                                                                                            obj = arrayList2.get(96);
                                                                                                                                                                            str = "null cannot be cast to non-null type com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillConfig";
                                                                                                                                                                            if (obj != null) {
                                                                                                                                                                                this.A0X = (C144276oY) obj;
                                                                                                                                                                                obj = arrayList2.get(98);
                                                                                                                                                                                str = "null cannot be cast to non-null type com.facebook.xapp.messaging.message.hidden.reset.eventhandler.HiddenMessageResetHandlerConfig";
                                                                                                                                                                                if (obj != null) {
                                                                                                                                                                                    this.A0f = (C144286oZ) obj;
                                                                                                                                                                                    obj = arrayList2.get(99);
                                                                                                                                                                                    str = "null cannot be cast to non-null type com.facebook.messaging.threadview.viewport.eventhandler.ThreadMessageViewPortEventHandlerConfig";
                                                                                                                                                                                    if (obj != null) {
                                                                                                                                                                                        this.A0Y = (C135086Ve) obj;
                                                                                                                                                                                        obj = arrayList2.get(100);
                                                                                                                                                                                        str = "null cannot be cast to non-null type com.facebook.xapp.messaging.aibot.marketplace.handler.MarketplaceMetaAITrustPillMessageEventHandlerConfig";
                                                                                                                                                                                        if (obj != null) {
                                                                                                                                                                                            this.A0d = (C144296oa) obj;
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
                            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.particles.controller.handlerconfig.api.CombinedParticleHandlerConfig");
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
            interfaceC89224Eb = this.A06;
        } else if (i == 1) {
            interfaceC89224Eb = this.A04;
        } else if (i == 2) {
            interfaceC89224Eb = this.A07;
        } else if (i == 3) {
            interfaceC89224Eb = this.A08;
        } else {
            if (i != 4) {
                throw C18N.A16();
            }
            interfaceC89224Eb = this.A05;
        }
        return interfaceC89224Eb.AnB();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 101;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A0x.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 5;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        InterfaceC30531Og aki;
        InterfaceC30531Og akm;
        InterfaceC30531Og c141636jw;
        InterfaceC30531Og peopleSummaryFloatingPillEventHandler;
        InterfaceC30531Og c28438Daa;
        InterfaceC30531Og akp;
        InterfaceC30531Og c146466sc;
        InterfaceC30531Og c167577sl;
        InterfaceC30531Og akf;
        InterfaceC30531Og akt;
        InterfaceC30531Og c8a8;
        InterfaceC30531Og c22604AoN;
        InterfaceC30531Og c28433DaQ;
        InterfaceC30531Og c28428DaL;
        InterfaceC30531Og c82i;
        InterfaceC30531Og c22588Ao7;
        InterfaceC30531Og h6l;
        InterfaceC30531Og c7r7;
        InterfaceC30531Og c28427DaK;
        InterfaceC30531Og aks;
        InterfaceC30531Og h6k;
        InterfaceC30531Og c28436DaV;
        InterfaceC30531Og daY;
        InterfaceC30531Og daR;
        InterfaceC30531Og c1721481w;
        InterfaceC30531Og interfaceC30531Og;
        InterfaceC30531Og c77e;
        InterfaceC30531Og c78e;
        InterfaceC30531Og h6h;
        InterfaceC30531Og c1721381u;
        if (i == 0) {
            C142976mM c142976mM = this.A03;
            c141636jw = new AKQ(c142976mM.A00, c142976mM.A02, c142976mM.A03, c142976mM.A0A);
        } else if (i == 1) {
            C142976mM c142976mM2 = this.A03;
            c141636jw = new C145016pm(c142976mM2.A02, c142976mM2.A00);
        } else if (i == 2) {
            C142976mM c142976mM3 = this.A03;
            c141636jw = new C145026pn(c142976mM3.A00, this.A06.A00, c142976mM3.A02, c142976mM3.A03);
        } else if (i == 3) {
            c141636jw = new C74K(this.A03.A00);
        } else if (i == 4) {
            C142976mM c142976mM4 = this.A03;
            c141636jw = new C74P(c142976mM4.A00, c142976mM4.A02, c142976mM4.A03, c142976mM4.A04);
        } else if (i == 5) {
            C142976mM c142976mM5 = this.A03;
            c141636jw = new C145046pp(c142976mM5.A00, c142976mM5.A01, this.A06.A00, c142976mM5.A03, c142976mM5.A09);
        } else if (i == 6) {
            C142976mM c142976mM6 = this.A03;
            c141636jw = new C77z(c142976mM6.A00, c142976mM6.A02, c142976mM6.A03);
        } else if (i == 7) {
            C142976mM c142976mM7 = this.A03;
            c141636jw = new C145076pt(c142976mM7.A00, this.A06.A00, c142976mM7.A02);
        } else {
            if (i == 8) {
                InterfaceC165497o5 interfaceC165497o5 = this.A0j;
                return interfaceC165497o5.isEnabled() ? new C74L(interfaceC165497o5) : C40071ov.A00;
            }
            if (i == 9) {
                InterfaceC89624Gb interfaceC89624Gb = this.A06.A03;
                C142976mM c142976mM8 = this.A03;
                c141636jw = new AnonymousClass782(c142976mM8.A00, c142976mM8.A02, c142976mM8.A03, interfaceC89624Gb, c142976mM8.A0A);
            } else {
                if (i == 10) {
                    if (this.A0O.isEnabled()) {
                        C142976mM c142976mM9 = this.A03;
                        c1721381u = new C1721381u(c142976mM9.A02, c142976mM9.A03);
                    } else {
                        c1721381u = C40071ov.A00;
                    }
                    return c1721381u;
                }
                if (i == 11) {
                    C142976mM c142976mM10 = this.A03;
                    c141636jw = new C145116py(c142976mM10.A00, c142976mM10.A02, c142976mM10.A03);
                } else if (i == 12) {
                    C142976mM c142976mM11 = this.A03;
                    c141636jw = new C145086pu(c142976mM11.A00, this.A06.A00, c142976mM11.A02, c142976mM11.A03);
                } else if (i == 13) {
                    c141636jw = new C145096pv(this.A03.A02);
                } else {
                    if (i == 14) {
                        C143946o1 c143946o1 = this.A0F;
                        C142976mM c142976mM12 = this.A03;
                        return new C77n(c142976mM12.A02, c143946o1, c142976mM12.A09);
                    }
                    if (i == 15) {
                        if (this.A09.isEnabled()) {
                            C142976mM c142976mM13 = this.A03;
                            h6h = new H6H(c142976mM13.A00, this.A06.A00, c142976mM13.A02, c142976mM13.A03);
                        } else {
                            h6h = C40071ov.A00;
                        }
                        return h6h;
                    }
                    if (i == 16) {
                        C142976mM c142976mM14 = this.A03;
                        c141636jw = new AnonymousClass784(c142976mM14.A00, c142976mM14.A09);
                    } else {
                        if (i == 17) {
                            return new C77o(this.A0Q);
                        }
                        if (i == 18) {
                            C143976o4 c143976o4 = this.A0N;
                            return c143976o4.A00.A15() ? new C74R(c143976o4, this.A03.A07) : C40071ov.A00;
                        }
                        if (i == 19) {
                            if (this.A0b.isEnabled()) {
                                C142976mM c142976mM15 = this.A03;
                                c78e = new C78E(c142976mM15.A00, c142976mM15.A02, c142976mM15.A0A);
                            } else {
                                c78e = C40071ov.A00;
                            }
                            return c78e;
                        }
                        if (i == 20) {
                            C142976mM c142976mM16 = this.A03;
                            c141636jw = new C77c(c142976mM16.A02, c142976mM16.A03, c142976mM16.A07);
                        } else {
                            if (i == 21) {
                                return this.A0T.isEnabled() ? new C78H(this.A03.A02) : C40071ov.A00;
                            }
                            if (i == 22) {
                                C142976mM c142976mM17 = this.A03;
                                c141636jw = new C81v(c142976mM17.A00, this.A06.A00, c142976mM17.A02, c142976mM17.A03);
                            } else {
                                if (i == 23) {
                                    if (this.A0B.isEnabled()) {
                                        C142976mM c142976mM18 = this.A03;
                                        c77e = new C77e(c142976mM18.A00, this.A06.A00, c142976mM18.A02, c142976mM18.A03);
                                    } else {
                                        c77e = C40071ov.A00;
                                    }
                                    return c77e;
                                }
                                if (i == 24) {
                                    C142976mM c142976mM19 = this.A03;
                                    c141636jw = new C77p(c142976mM19.A00, c142976mM19.A03, c142976mM19.A07);
                                } else {
                                    if (i == 25) {
                                        if (this.A02.isEnabled()) {
                                            C142976mM c142976mM20 = this.A03;
                                            final Context context = c142976mM20.A00;
                                            final InterfaceC90084Ig interfaceC90084Ig = c142976mM20.A0B;
                                            interfaceC30531Og = new InterfaceC30531Og(context, interfaceC90084Ig) { // from class: X.7z5
                                                public final C273418w A00;
                                                public final InterfaceC90084Ig A01;
                                                public final Context A02;

                                                {
                                                    C24750yX.A0G(context, 1);
                                                    C24750yX.A0G(interfaceC90084Ig, 2);
                                                    this.A02 = context;
                                                    this.A01 = interfaceC90084Ig;
                                                    this.A00 = C273518x.A00(65663);
                                                }

                                                @Override // p000X.InterfaceC30531Og
                                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                    C0X0 c0x0BjJ;
                                                    C0M4 c0m4;
                                                    C28051Cd c28051Cd;
                                                    List list;
                                                    C186318pn c186318pn;
                                                    C24750yX.A0G(interfaceC872644c, 0);
                                                    C24750yX.A0G(str, 1);
                                                    if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                                                        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                                                            throw C18P.A0c(str);
                                                        }
                                                        OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                                                        C24750yX.A0G(onNewMessagesRendered, 0);
                                                        Iterator it = onNewMessagesRendered.A00.iterator();
                                                        while (it.hasNext()) {
                                                            if (it.next() instanceof C113955Wf) {
                                                                c0x0BjJ = this.A01.BjJ();
                                                                c0m4 = this.A00.A00;
                                                                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                                                                c28051Cd = C1DM.A5F;
                                                                if (!(!fbSharedPreferencesA0R.Ac7(c28051Cd, false)) || c0x0BjJ == null) {
                                                                }
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                                                    C24750yX.A0G(onInitialMessagesRendered, 0);
                                                    for (InterfaceC164647mX interfaceC164647mX : onInitialMessagesRendered.A00) {
                                                        if (interfaceC164647mX instanceof C113955Wf) {
                                                            C186288pk c186288pk = (C186288pk) ((AbstractC187088rA) interfaceC164647mX).B09(C69U.A00);
                                                            if (((c186288pk == null || (list = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) AbstractC12100Xa.A0V(list)) == null) ? null : c186318pn.A01) instanceof C7pW) {
                                                                continue;
                                                            } else {
                                                                c0x0BjJ = this.A01.BjJ();
                                                                c0m4 = this.A00.A00;
                                                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                                                                c28051Cd = C1DM.A5F;
                                                                if (!(!fbSharedPreferences.Ac7(c28051Cd, false)) || c0x0BjJ == null) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    return;
                                                    new ReceiverFetchNuxFragment().A0x(c0x0BjJ, "ReceiverFetchNuxFragment");
                                                    C18P.A14(c0m4, c28051Cd, true);
                                                }
                                            };
                                        } else {
                                            interfaceC30531Og = C40071ov.A00;
                                        }
                                        return interfaceC30531Og;
                                    }
                                    if (i == 26) {
                                        if (this.A01.isEnabled()) {
                                            C142976mM c142976mM21 = this.A03;
                                            c1721481w = new C1721481w(c142976mM21.A00, c142976mM21.A02, c142976mM21.A03);
                                        } else {
                                            c1721481w = C40071ov.A00;
                                        }
                                        return c1721481w;
                                    }
                                    if (i == 27) {
                                        if (this.A0K.isEnabled()) {
                                            C142976mM c142976mM22 = this.A03;
                                            daR = new DaR(c142976mM22.A00, this.A06.A00, c142976mM22.A03);
                                        } else {
                                            daR = C40071ov.A00;
                                        }
                                        return daR;
                                    }
                                    if (i == 28) {
                                        C142976mM c142976mM23 = this.A03;
                                        c141636jw = new C1721581x(c142976mM23.A00, c142976mM23.A02, c142976mM23.A03);
                                    } else {
                                        if (i == 29) {
                                            if (this.A0R.isEnabled()) {
                                                C142976mM c142976mM24 = this.A03;
                                                daY = new DaY(c142976mM24.A02, c142976mM24.A00);
                                            } else {
                                                daY = C40071ov.A00;
                                            }
                                            return daY;
                                        }
                                        if (i == 30) {
                                            final FbUserSession fbUserSession = this.A03.A02;
                                            c141636jw = new InterfaceC30531Og(fbUserSession) { // from class: X.81y
                                                public final FbUserSession A00;

                                                {
                                                    C24750yX.A0G(fbUserSession, 1);
                                                    this.A00 = fbUserSession;
                                                }

                                                @Override // p000X.InterfaceC30531Og
                                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                    C24750yX.A0G(str, 1);
                                                    if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                                                        throw C18P.A0c(str);
                                                    }
                                                    FbUserSession fbUserSession2 = this.A00;
                                                    C02M.A05("FBNTextS2STracingHelper.maybeCancelUnifiedLogger", -521193130);
                                                    try {
                                                        C1C7.A02(null, fbUserSession2, 148519);
                                                        C02M.A00(-209396374);
                                                    } catch (Throwable th) {
                                                        C02M.A00(-2092277022);
                                                        throw th;
                                                    }
                                                }
                                            };
                                        } else if (i == 31) {
                                            c141636jw = new C77l();
                                        } else if (i == 32) {
                                            C142976mM c142976mM25 = this.A03;
                                            c141636jw = new C77m(c142976mM25.A02, c142976mM25.A00);
                                        } else if (i == 33) {
                                            C142976mM c142976mM26 = this.A03;
                                            c141636jw = new C171287z6(c142976mM26.A00, c142976mM26.A02, c142976mM26.A03);
                                        } else if (i == 34) {
                                            c141636jw = new C1720381e(this.A03.A00);
                                        } else if (i == 35) {
                                            C142976mM c142976mM27 = this.A03;
                                            c141636jw = new C77s(c142976mM27.A00, c142976mM27.A02, c142976mM27.A03, c142976mM27.A0B);
                                        } else if (i == 36) {
                                            C142976mM c142976mM28 = this.A03;
                                            c141636jw = new C1720481f(c142976mM28.A00, this.A06.A00, c142976mM28.A02, c142976mM28.A03, c142976mM28.A06);
                                        } else if (i == 37) {
                                            c141636jw = new C1721681z(this.A03.A03);
                                        } else if (i == 38) {
                                            C142976mM c142976mM29 = this.A03;
                                            c141636jw = new H6G(c142976mM29.A02, c142976mM29.A00);
                                        } else if (i == 39) {
                                            c141636jw = new C6XF();
                                        } else if (i == 40) {
                                            C142976mM c142976mM30 = this.A03;
                                            final ThreadKey threadKey = c142976mM30.A03;
                                            final Context context2 = c142976mM30.A00;
                                            final FbUserSession fbUserSession2 = c142976mM30.A02;
                                            c141636jw = new InterfaceC30531Og(context2, fbUserSession2, threadKey) { // from class: X.2x5
                                                public final FbUserSession A00;
                                                public final C273418w A01;
                                                public final C273418w A02;
                                                public final C273418w A03;
                                                public final ThreadKey A04;
                                                public final Context A05;

                                                {
                                                    C18Q.A0W(threadKey, context2, fbUserSession2);
                                                    this.A04 = threadKey;
                                                    this.A05 = context2;
                                                    this.A00 = fbUserSession2;
                                                    this.A03 = AbstractC29061Hl.A02(fbUserSession2, 100662);
                                                    this.A02 = C273318u.A01(context2, 67054);
                                                    this.A01 = C273318u.A00(100515);
                                                }

                                                @Override // p000X.InterfaceC30531Og
                                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                    C24750yX.A0I(interfaceC872644c, str);
                                                    if (!str.equals("com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked")) {
                                                        throw C18P.A0c(str);
                                                    }
                                                    OnXmaCtaClicked onXmaCtaClicked = (OnXmaCtaClicked) interfaceC872644c;
                                                    C24750yX.A0G(onXmaCtaClicked, 0);
                                                    C113955Wf c113955Wf = onXmaCtaClicked.A01;
                                                    if (this.A04.A15()) {
                                                        C0M4 c0m4 = this.A03.A00;
                                                        C30380EKn c30380EKn = (C30380EKn) c0m4.get();
                                                        String str2 = ((AbstractC187088rA) c113955Wf).A08;
                                                        C24750yX.A0G(str2, 0);
                                                        C0M4 c0m42 = c30380EKn.A00.A00;
                                                        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                                                        C28051Cd c28051Cd = C1DM.A2q;
                                                        if (C24750yX.areEqual(fbSharedPreferencesA0R.BGH(c28051Cd), str2)) {
                                                            C48c c48cA0U = C18P.A0U(c0m42);
                                                            c48cA0U.Co4(c28051Cd);
                                                            c48cA0U.commit();
                                                            ((AnonymousClass531) C273418w.A0D(this.A02)).A06(43858);
                                                            C5JT c5jt = (C5JT) C273418w.A0D(this.A01);
                                                            String strBGH = C273418w.A0B(((C30380EKn) c0m4.get()).A00).BGH(C1DM.A2s);
                                                            String strBGH2 = C273418w.A0B(((C30380EKn) c0m4.get()).A00).BGH(C1DM.A2r);
                                                            String strBGH3 = C273418w.A0B(((C30380EKn) c0m4.get()).A00).BGH(C1DM.A2p);
                                                            if (strBGH3 == null) {
                                                                strBGH3 = XplatRemoteAsset.UNKNOWN;
                                                            }
                                                            C5JT.A04(c5jt, "notification_cleared", XplatRemoteAsset.UNKNOWN, strBGH, strBGH3, null, null, "unopened", null, strBGH2, null);
                                                        }
                                                    }
                                                }
                                            };
                                        } else if (i == 41) {
                                            C142976mM c142976mM31 = this.A03;
                                            c141636jw = new C91D(c142976mM31.A00, c142976mM31.A02, c142976mM31.A03);
                                        } else if (i == 42) {
                                            C142976mM c142976mM32 = this.A03;
                                            c141636jw = new C77t(c142976mM32.A02, c142976mM32.A00);
                                        } else if (i == 43) {
                                            C142976mM c142976mM33 = this.A03;
                                            c141636jw = new C8A6(c142976mM33.A00, c142976mM33.A02, c142976mM33.A03);
                                        } else if (i == 44) {
                                            c141636jw = new C78K(this.A03.A03);
                                        } else {
                                            if (i == 45) {
                                                if (this.A0V.isEnabled()) {
                                                    C142976mM c142976mM34 = this.A03;
                                                    c28436DaV = new C28436DaV(c142976mM34.A00, this.A06.A00, c142976mM34.A02, c142976mM34.A03, c142976mM34.A0B);
                                                } else {
                                                    c28436DaV = C40071ov.A00;
                                                }
                                                return c28436DaV;
                                            }
                                            if (i == 46) {
                                                C144046oB c144046oB = this.A0M;
                                                if (c144046oB.isEnabled()) {
                                                    Context context3 = this.A03.A00;
                                                    C143926nz c143926nz = this.A06;
                                                    h6k = new H6K(context3, c144046oB, c143926nz.A03, c143926nz.A04);
                                                } else {
                                                    h6k = C40071ov.A00;
                                                }
                                                return h6k;
                                            }
                                            if (i == 47) {
                                                C142976mM c142976mM35 = this.A03;
                                                c141636jw = new AKN(c142976mM35.A00, c142976mM35.A02, c142976mM35.A03);
                                            } else if (i == 48) {
                                                C142976mM c142976mM36 = this.A03;
                                                c141636jw = new C168577uS(c142976mM36.A00, c142976mM36.A02, c142976mM36.A03, c142976mM36.A06);
                                            } else if (i == 49) {
                                                c141636jw = new C141606jt();
                                            } else if (i == 50) {
                                                C142976mM c142976mM37 = this.A03;
                                                c141636jw = new C168597uU(c142976mM37.A00, c142976mM37.A02, c142976mM37.A03, c142976mM37.A06);
                                            } else if (i == 51) {
                                                C142976mM c142976mM38 = this.A03;
                                                c141636jw = new C169197vX(c142976mM38.A02, c142976mM38.A03, c142976mM38.A08);
                                            } else if (i == 52) {
                                                C142976mM c142976mM39 = this.A03;
                                                c141636jw = new AnonymousClass871(c142976mM39.A00, c142976mM39.A02, c142976mM39.A03, c142976mM39.A06);
                                            } else if (i == 53) {
                                                C142976mM c142976mM40 = this.A03;
                                                c141636jw = new C1720581g(c142976mM40.A00, c142976mM40.A02, c142976mM40.A03);
                                            } else if (i == 54) {
                                                C142976mM c142976mM41 = this.A03;
                                                c141636jw = new AKH(c142976mM41.A00, c142976mM41.A02, c142976mM41.A03);
                                            } else {
                                                if (i == 55) {
                                                    if (this.A00.isEnabled()) {
                                                        C142976mM c142976mM42 = this.A03;
                                                        aks = new AKS(c142976mM42.A00, c142976mM42.A03);
                                                    } else {
                                                        aks = C40071ov.A00;
                                                    }
                                                    return aks;
                                                }
                                                if (i == 56) {
                                                    c141636jw = new AKC(this.A03.A03);
                                                } else if (i == 57) {
                                                    C142976mM c142976mM43 = this.A03;
                                                    c141636jw = new C168567uR(c142976mM43.A00, c142976mM43.A02, c142976mM43.A03);
                                                } else if (i == 58) {
                                                    C142976mM c142976mM44 = this.A03;
                                                    c141636jw = new C166387pw(c142976mM44.A00, c142976mM44.A02, c142976mM44.A03, c142976mM44.A0B);
                                                } else if (i == 59) {
                                                    C142976mM c142976mM45 = this.A03;
                                                    c141636jw = new C171297z7(c142976mM45.A00, c142976mM45.A02, c142976mM45.A03, c142976mM45.A0B);
                                                } else if (i == 60) {
                                                    C142976mM c142976mM46 = this.A03;
                                                    c141636jw = new C141806kE(c142976mM46.A02, c142976mM46.A00);
                                                } else if (i == 61) {
                                                    C142976mM c142976mM47 = this.A03;
                                                    c141636jw = new C141826kG(c142976mM47.A02, c142976mM47.A00);
                                                } else if (i == 62) {
                                                    C142976mM c142976mM48 = this.A03;
                                                    c141636jw = new C7qF(c142976mM48.A00, c142976mM48.A02, c142976mM48.A03, c142976mM48.A0B);
                                                } else {
                                                    if (i == 63) {
                                                        return this.A0Z.A00.A19() ? new C1721081p(this.A03.A00) : C40071ov.A00;
                                                    }
                                                    if (i == 64) {
                                                        InterfaceC165497o5 interfaceC165497o52 = this.A0i;
                                                        return interfaceC165497o52.isEnabled() ? new C166307po(this.A03.A00, interfaceC165497o52) : C40071ov.A00;
                                                    }
                                                    if (i == 65) {
                                                        return this.A0h.isEnabled() ? new C28430DaN(this.A03.A02) : C40071ov.A00;
                                                    }
                                                    if (i == 66) {
                                                        this.A0H.isEnabled();
                                                        return C40071ov.A00;
                                                    }
                                                    if (i == 67) {
                                                        if (this.A0G.isEnabled()) {
                                                            C142976mM c142976mM49 = this.A03;
                                                            c28427DaK = new C28427DaK(c142976mM49.A00, c142976mM49.A02, c142976mM49.A0B);
                                                        } else {
                                                            c28427DaK = C40071ov.A00;
                                                        }
                                                        return c28427DaK;
                                                    }
                                                    if (i == 68) {
                                                        if (AbstractC166547qR.A00(this.A0S.A00)) {
                                                            C142976mM c142976mM50 = this.A03;
                                                            c7r7 = new C7r7(c142976mM50.A00, c142976mM50.A02, c142976mM50.A03);
                                                        } else {
                                                            c7r7 = C40071ov.A00;
                                                        }
                                                        return c7r7;
                                                    }
                                                    if (i == 69) {
                                                        C142976mM c142976mM51 = this.A03;
                                                        c141636jw = new AnonymousClass825(c142976mM51.A00, c142976mM51.A02, c142976mM51.A03, c142976mM51.A07);
                                                    } else {
                                                        if (i == 70) {
                                                            if (this.A0I.isEnabled()) {
                                                                C142976mM c142976mM52 = this.A03;
                                                                h6l = new H6L(c142976mM52.A00, c142976mM52.A02, c142976mM52.A03);
                                                            } else {
                                                                h6l = C40071ov.A00;
                                                            }
                                                            return h6l;
                                                        }
                                                        if (i == 71) {
                                                            if (this.A0P.isEnabled()) {
                                                                C142976mM c142976mM53 = this.A03;
                                                                c22588Ao7 = new C22588Ao7(c142976mM53.A00, c142976mM53.A02, c142976mM53.A0B);
                                                            } else {
                                                                c22588Ao7 = C40071ov.A00;
                                                            }
                                                            return c22588Ao7;
                                                        }
                                                        if (i == 72) {
                                                            if (this.A0U.isEnabled()) {
                                                                C142976mM c142976mM54 = this.A03;
                                                                c82i = new C82I(c142976mM54.A02, c142976mM54.A0B);
                                                            } else {
                                                                c82i = C40071ov.A00;
                                                            }
                                                            return c82i;
                                                        }
                                                        if (i == 73) {
                                                            C142976mM c142976mM55 = this.A03;
                                                            c141636jw = new C166997rX(c142976mM55.A02, c142976mM55.A00);
                                                        } else if (i == 74) {
                                                            C142976mM c142976mM56 = this.A03;
                                                            c141636jw = new C28431DaO(c142976mM56.A00, c142976mM56.A02, c142976mM56.A03);
                                                        } else {
                                                            if (i == 75) {
                                                                C28404DZp c28404DZp = this.A0L;
                                                                if (c28404DZp.isEnabled()) {
                                                                    C142976mM c142976mM57 = this.A03;
                                                                    c28428DaL = new C28428DaL(c142976mM57.A00, c142976mM57.A02, c28404DZp);
                                                                } else {
                                                                    c28428DaL = C40071ov.A00;
                                                                }
                                                                return c28428DaL;
                                                            }
                                                            if (i == 76) {
                                                                C142976mM c142976mM58 = this.A03;
                                                                c141636jw = new C141746k7(c142976mM58.A02, c142976mM58.A00);
                                                            } else if (i == 77) {
                                                                C142976mM c142976mM59 = this.A03;
                                                                c141636jw = new C171747zw(c142976mM59.A00, c142976mM59.A02, c142976mM59.A0B);
                                                            } else {
                                                                if (i == 78) {
                                                                    if (this.A0E.isEnabled()) {
                                                                        C142976mM c142976mM60 = this.A03;
                                                                        c28433DaQ = new C28433DaQ(c142976mM60.A00, c142976mM60.A02, c142976mM60.A03, c142976mM60.A0B);
                                                                    } else {
                                                                        c28433DaQ = C40071ov.A00;
                                                                    }
                                                                    return c28433DaQ;
                                                                }
                                                                if (i == 79) {
                                                                    C142976mM c142976mM61 = this.A03;
                                                                    c141636jw = new C141856kJ(c142976mM61.A02, c142976mM61.A00);
                                                                } else {
                                                                    if (i == 80) {
                                                                        if (this.A0J.isEnabled()) {
                                                                            C142976mM c142976mM62 = this.A03;
                                                                            c22604AoN = new C22604AoN(c142976mM62.A00, c142976mM62.A02, c142976mM62.A03);
                                                                        } else {
                                                                            c22604AoN = C40071ov.A00;
                                                                        }
                                                                        return c22604AoN;
                                                                    }
                                                                    if (i == 81) {
                                                                        if (this.A0e.isEnabled()) {
                                                                            C142976mM c142976mM63 = this.A03;
                                                                            c8a8 = new C8A8(c142976mM63.A02, c142976mM63.A03);
                                                                        } else {
                                                                            c8a8 = C40071ov.A00;
                                                                        }
                                                                        return c8a8;
                                                                    }
                                                                    if (i == 82) {
                                                                        c141636jw = new C141876kL(this.A03.A02);
                                                                    } else {
                                                                        if (i == 83) {
                                                                            if (this.A0a.isEnabled()) {
                                                                                C142976mM c142976mM64 = this.A03;
                                                                                akt = new AKT(c142976mM64.A02, c142976mM64.A03);
                                                                            } else {
                                                                                akt = C40071ov.A00;
                                                                            }
                                                                            return akt;
                                                                        }
                                                                        if (i == 84) {
                                                                            C142976mM c142976mM65 = this.A03;
                                                                            c141636jw = new C165717ob(c142976mM65.A00, c142976mM65.A02, c142976mM65.A03);
                                                                        } else if (i == 85) {
                                                                            C142976mM c142976mM66 = this.A03;
                                                                            c141636jw = new C74Q(c142976mM66.A00, c142976mM66.A02, c142976mM66.A03);
                                                                        } else {
                                                                            if (i == 86) {
                                                                                if (this.A0C.isEnabled()) {
                                                                                    C142976mM c142976mM67 = this.A03;
                                                                                    akf = new AKF(c142976mM67.A02, c142976mM67.A00);
                                                                                } else {
                                                                                    akf = C40071ov.A00;
                                                                                }
                                                                                return akf;
                                                                            }
                                                                            if (i == 87) {
                                                                                if (this.A0A.isEnabled()) {
                                                                                    C142976mM c142976mM68 = this.A03;
                                                                                    c167577sl = new C167577sl(c142976mM68.A00, c142976mM68.A02, c142976mM68.A03);
                                                                                } else {
                                                                                    c167577sl = C40071ov.A00;
                                                                                }
                                                                                return c167577sl;
                                                                            }
                                                                            if (i == 88) {
                                                                                C142976mM c142976mM69 = this.A03;
                                                                                c141636jw = new C145136q1(c142976mM69.A02, c142976mM69.A03, c142976mM69.A09);
                                                                            } else {
                                                                                if (i == 89) {
                                                                                    if (this.A0D.isEnabled()) {
                                                                                        C142976mM c142976mM70 = this.A03;
                                                                                        c146466sc = new C146466sc(c142976mM70.A00, c142976mM70.A02, c142976mM70.A0A);
                                                                                    } else {
                                                                                        c146466sc = C40071ov.A00;
                                                                                    }
                                                                                    return c146466sc;
                                                                                }
                                                                                if (i == 90) {
                                                                                    final Context context4 = this.A03.A00;
                                                                                    c141636jw = new InterfaceC30531Og(context4) { // from class: X.6q4
                                                                                        public final C273418w A00;
                                                                                        public final Context A01;

                                                                                        {
                                                                                            C24750yX.A0G(context4, 1);
                                                                                            this.A01 = context4;
                                                                                            this.A00 = C273318u.A00(69505);
                                                                                        }

                                                                                        @Override // p000X.InterfaceC30531Og
                                                                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                                            C24750yX.A0G(interfaceC872644c, 0);
                                                                                            C24750yX.A0G(str, 1);
                                                                                            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                                                                                                throw C18P.A0c(str);
                                                                                            }
                                                                                            this.A00.A00.get();
                                                                                            C145166q5.A03 = false;
                                                                                            C145166q5.A02 = false;
                                                                                        }
                                                                                    };
                                                                                } else if (i == 91) {
                                                                                    final Context context5 = this.A03.A00;
                                                                                    c141636jw = new InterfaceC30531Og(context5) { // from class: X.821
                                                                                        public final Context A00;

                                                                                        {
                                                                                            C24750yX.A0G(context5, 1);
                                                                                            this.A00 = context5;
                                                                                        }

                                                                                        @Override // p000X.InterfaceC30531Og
                                                                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                                            C24750yX.A0G(interfaceC872644c, 0);
                                                                                            C24750yX.A0G(str, 1);
                                                                                            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                                                                                                throw C18P.A0c(str);
                                                                                            }
                                                                                            C273418w c273418w = AbstractC131636Hp.A00;
                                                                                        }
                                                                                    };
                                                                                } else {
                                                                                    if (i == 92) {
                                                                                        if (this.A0c.isEnabled()) {
                                                                                            C142976mM c142976mM71 = this.A03;
                                                                                            akp = new AKP(c142976mM71.A00, c142976mM71.A02, c142976mM71.A03, c142976mM71.A0B);
                                                                                        } else {
                                                                                            akp = C40071ov.A00;
                                                                                        }
                                                                                        return akp;
                                                                                    }
                                                                                    if (i == 93) {
                                                                                        C142976mM c142976mM72 = this.A03;
                                                                                        final FbUserSession fbUserSession3 = c142976mM72.A02;
                                                                                        final Context context6 = c142976mM72.A00;
                                                                                        final EnumC28021Bz enumC28021Bz = c142976mM72.A06;
                                                                                        final ThreadKey threadKey2 = c142976mM72.A03;
                                                                                        c141636jw = new InterfaceC30531Og(context6, fbUserSession3, threadKey2, enumC28021Bz) { // from class: X.78g
                                                                                            public final FbUserSession A00;
                                                                                            public final C273418w A01;
                                                                                            public final ThreadKey A02;
                                                                                            public final EnumC28021Bz A03;
                                                                                            public final Context A04;

                                                                                            {
                                                                                                C24750yX.A0G(fbUserSession3, 1);
                                                                                                C24750yX.A0G(context6, 2);
                                                                                                C24750yX.A0G(threadKey2, 4);
                                                                                                this.A00 = fbUserSession3;
                                                                                                this.A04 = context6;
                                                                                                this.A03 = enumC28021Bz;
                                                                                                this.A02 = threadKey2;
                                                                                                this.A01 = C273518x.A00(65663);
                                                                                            }

                                                                                            /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
                                                                                            @Override // p000X.InterfaceC30531Og
                                                                                            /*
                                                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                                                            */
                                                                                            public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                                                                                EnumC28021Bz enumC28021Bz2;
                                                                                                String string;
                                                                                                C24750yX.A0G(interfaceC872644c, 0);
                                                                                                C24750yX.A0G(str, 1);
                                                                                                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
                                                                                                    enumC28021Bz2 = this.A03;
                                                                                                } else {
                                                                                                    if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened")) {
                                                                                                        throw C18P.A0c(str);
                                                                                                    }
                                                                                                    OnThreadReopened onThreadReopened = (OnThreadReopened) interfaceC872644c;
                                                                                                    C24750yX.A0G(onThreadReopened, 0);
                                                                                                    ThreadViewSourceMetadata threadViewSourceMetadata = (ThreadViewSourceMetadata) onThreadReopened.A00.A00(ThreadViewSourceMetadata.A01);
                                                                                                    if (threadViewSourceMetadata == null || (enumC28021Bz2 = threadViewSourceMetadata.A00) == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                                if (this.A02.A15()) {
                                                                                                    if (enumC28021Bz2 == null) {
                                                                                                        string = EnumC28021Bz.A1r.toString();
                                                                                                    } else if (enumC28021Bz2 != EnumC28021Bz.A2V) {
                                                                                                        switch (enumC28021Bz2.ordinal()) {
                                                                                                            case 49:
                                                                                                                string = "highlights_tab:thread_view_local_event";
                                                                                                                break;
                                                                                                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                                                                                                string = "highlights_tab:thread_view_friends_update";
                                                                                                                break;
                                                                                                            case 52:
                                                                                                                string = "highlights_tab:thread_view_birthday";
                                                                                                                break;
                                                                                                            case 53:
                                                                                                                string = "highlights_tab:thread_view_note";
                                                                                                                break;
                                                                                                            case 54:
                                                                                                                string = "highlights_tab:thread_view_chat_with_friends";
                                                                                                                break;
                                                                                                            case 75:
                                                                                                                string = "montage_and_active_now:see_all_active";
                                                                                                                break;
                                                                                                            default:
                                                                                                                string = enumC28021Bz2.toString();
                                                                                                                if (string == null) {
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return;
                                                                                                    }
                                                                                                    C48c c48cEdit = ((FbSharedPreferences) this.A01.A00.get()).edit();
                                                                                                    c48cEdit.CkF(C28061Ce.A01.A03(C1DM.A7c, ((FbUserSessionImpl) this.A00).A00), string);
                                                                                                    c48cEdit.commit();
                                                                                                }
                                                                                            }
                                                                                        };
                                                                                    } else {
                                                                                        if (i == 94) {
                                                                                            this.A0g.isEnabled();
                                                                                            C142976mM c142976mM73 = this.A03;
                                                                                            return new C146476sd(c142976mM73.A00, c142976mM73.A02, c142976mM73.A03, c142976mM73.A08, c142976mM73.A0A);
                                                                                        }
                                                                                        if (i == 95) {
                                                                                            if (this.A0W.isEnabled()) {
                                                                                                C142976mM c142976mM74 = this.A03;
                                                                                                c28438Daa = new C28438Daa(c142976mM74.A00, c142976mM74.A02, c142976mM74.A03, c142976mM74.A0B);
                                                                                            } else {
                                                                                                c28438Daa = C40071ov.A00;
                                                                                            }
                                                                                            return c28438Daa;
                                                                                        }
                                                                                        if (i == 96) {
                                                                                            if (this.A0X.isEnabled()) {
                                                                                                C142976mM c142976mM75 = this.A03;
                                                                                                peopleSummaryFloatingPillEventHandler = new PeopleSummaryFloatingPillEventHandler(c142976mM75.A00, c142976mM75.A02, c142976mM75.A03);
                                                                                            } else {
                                                                                                peopleSummaryFloatingPillEventHandler = C40071ov.A00;
                                                                                            }
                                                                                            return peopleSummaryFloatingPillEventHandler;
                                                                                        }
                                                                                        if (i != 97) {
                                                                                            if (i == 98) {
                                                                                                if (this.A0f.isEnabled()) {
                                                                                                    C142976mM c142976mM76 = this.A03;
                                                                                                    akm = new AKM(c142976mM76.A00, c142976mM76.A02, c142976mM76.A03);
                                                                                                } else {
                                                                                                    akm = C40071ov.A00;
                                                                                                }
                                                                                                return akm;
                                                                                            }
                                                                                            if (i != 99) {
                                                                                                if (i == 100) {
                                                                                                    return this.A0d.isEnabled() ? new AKB(this.A03.A07) : C40071ov.A00;
                                                                                                }
                                                                                                throw new C0zg();
                                                                                            }
                                                                                            if (this.A0Y.isEnabled()) {
                                                                                                C142976mM c142976mM77 = this.A03;
                                                                                                aki = new AKI(c142976mM77.A02, c142976mM77.A00);
                                                                                            } else {
                                                                                                aki = C40071ov.A00;
                                                                                            }
                                                                                            return aki;
                                                                                        }
                                                                                        C142976mM c142976mM78 = this.A03;
                                                                                        c141636jw = new C141636jw(c142976mM78.A02, c142976mM78.A00);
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
        return c141636jw;
    }
}
