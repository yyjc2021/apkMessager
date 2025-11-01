package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.avatar.mimicry.plugins.exitnux.AvatarEditorExitNux;
import com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.threadview.BusinessMessagingThreadViewLogger;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.threadviewdeeplink.ThreadViewInitPDPOpener;
import com.facebook.messaging.business.bmcconversionfoundations.pdp.params.PdpInitParams;
import com.facebook.messaging.business.plugins.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController;
import com.facebook.messaging.communitymessaging.plugins.threadleavesurvey.implementation.CommunityChannelLeaveSurveyImplementation;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameDialogFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.draganddrop.plugins.draganddrop.threadviewlifecycle.DragAndDropThreadViewLifecycleImplementation;
import com.facebook.messaging.emoji.plugins.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.mdotme.plugins.analytics.threadviewlifecycle.MDotMePrefillTextThreadViewLifecycleImplementation;
import com.facebook.messaging.media.ephemeralmedia.viewer.EphemeralMediaViewerFragment;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.plugins.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation;
import com.facebook.messaging.msys.errorhandler.plugins.errorhandler.threadviewerrorhandler.ThreadViewErrorHandlerImplementation;
import com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger;
import com.facebook.messaging.nativepagereply.plugins.core.logging.threadview.BusinessInboxThreadViewLoggingImplementation;
import com.facebook.messaging.notify.plugins.threadviewlifecycle.messengeropenedthreadfromnotificationthreadviewlifecycle.MessengerOpenedThreadFromNotificationThreadViewLifecycle;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.plugins.core.threadviewquickpromotion.PollCreationThreadViewQuickPromotionImplementation;
import com.facebook.messaging.presence.plugins.core.threadpresence.trigger.ThreadPresenceTrigger;
import com.facebook.messaging.publicchats.plugins.polls.pollsdiscoverabilitynuxlauncher.PollDiscoverabilityNuxLauncherImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.messageaspagevoiceswitchtoast.MessageAsPageVoiceSwitchToastImplementation;
import com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityNuxFragment;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.plugins.banner.lifecycle.ThreadViewBannerViewController;
import com.facebook.messaging.threadview.plugins.community.joinchannel.CommunityChannelJoinNavigationThreadViewLifecycle;
import com.facebook.messaging.threadview.plugins.debugtools.lifecyclereporter.LifecycleBugReporterImplementation;
import com.facebook.messaging.threadview.plugins.gesturedetector.lifecycle.SystemGestureDetectorLifecycle;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.selfremediation.groupsremediation.plugins.groupblockeemessagesread.GroupBlockeeMessagesReadLogging;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.lifecycle.MessageRequestThreadViewLifecycleImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xac.powerups.avatars.animations.AvatarKeyframeProvider$prefetch$1;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy;
import com.facebook.xapp.messaging.events.common.lifecycle.OnStart;
import com.facebook.xapp.messaging.events.common.lifecycle.OnStop;
import com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollEnded;
import com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollMaybeTriggerLoadMessages;
import com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollStarted;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.79Z */
/* loaded from: classes4.dex */
public abstract class C79Z implements InterfaceC165057nG {
    @Override // p000X.InterfaceC165057nG
    public void Bns() {
        if (!(this instanceof C6VO)) {
            if (this instanceof C134766Ty) {
                C134766Ty c134766Ty = (C134766Ty) this;
                FrameLayout frameLayout = c134766Ty.A00;
                if (frameLayout == null) {
                    throw AnonymousClass001.A0O();
                }
                c134766Ty.A02 = new WeakReference(frameLayout.findViewById(R.id._name_removed__res_0x7f0b16ed));
                return;
            }
            return;
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onActivityCreated");
        try {
            try {
                if (C6VQ.A0E(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.powerups.celebration.threadviewlifecycle.CelebrationPowerupThreadViewLifecycle", "onActivityCreated");
                    try {
                        InterfaceC164967n3 interfaceC164967n3 = c6vq.A1e;
                        AbstractC90674Kz abstractC90674Kz = c6vq.A1W;
                        Context context = c6vq.A1S;
                        C24750yX.A0G(interfaceC164967n3, 1);
                        C24750yX.A0G(abstractC90674Kz, 2);
                        C24750yX.A0G(context, 3);
                        C136226a4 c136226a4 = (C136226a4) abstractC90674Kz.A00(68573);
                        ViewGroup viewGroupAzX = interfaceC164967n3.AzX();
                        if (viewGroupAzX != null) {
                            WeakReference weakReference = c136226a4.A01;
                            if (weakReference != null && weakReference.get() != viewGroupAzX) {
                                c136226a4.A00();
                            }
                            c136226a4.A01 = new WeakReference(viewGroupAzX);
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A0G(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.powerups.giftbox.threadviewlifecycle.GiftBoxPowerupThreadViewLifecycle", "onActivityCreated");
                    InterfaceC164967n3 interfaceC164967n32 = c6vq.A1e;
                    AbstractC90674Kz abstractC90674Kz2 = c6vq.A1W;
                    Context context2 = c6vq.A1S;
                    C24750yX.A0G(interfaceC164967n32, 1);
                    C24750yX.A0G(abstractC90674Kz2, 2);
                    C24750yX.A0G(context2, 3);
                    C136246a6 c136246a6 = (C136246a6) abstractC90674Kz2.A00(67614);
                    ViewGroup viewGroupAzX2 = interfaceC164967n32.AzX();
                    if (viewGroupAzX2 != null) {
                        c136246a6.A01(viewGroupAzX2);
                    }
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C6VQ.A0H(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.powerups.hearts.threadviewlifecycle.HeartsPowerupThreadViewLifecycle", "onActivityCreated");
                    InterfaceC164967n3 interfaceC164967n33 = c6vq.A1e;
                    AbstractC90674Kz abstractC90674Kz3 = c6vq.A1W;
                    Context context3 = c6vq.A1S;
                    C24750yX.A0G(interfaceC164967n33, 1);
                    C24750yX.A0G(abstractC90674Kz3, 2);
                    C24750yX.A0G(context3, 3);
                    C136286aA c136286aA = (C136286aA) abstractC90674Kz3.A00(65929);
                    ViewGroup viewGroupAzX3 = interfaceC164967n33.AzX();
                    if (viewGroupAzX3 != null) {
                        c136286aA.A01(viewGroupAzX3);
                    }
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (C6VQ.A05(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.emoji.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle", "onActivityCreated");
                    EmojiChainingThreadViewLifecycle emojiChainingThreadViewLifecycle = c6vq.A0D;
                    ViewGroup viewGroupAzX4 = emojiChainingThreadViewLifecycle.A06.AzX();
                    if (viewGroupAzX4 != null) {
                        C34172GAp c34172GAp = (C34172GAp) emojiChainingThreadViewLifecycle.A08.getValue();
                        if (!(viewGroupAzX4 instanceof RecyclerView)) {
                            throw AnonymousClass001.A0P("The messages view has to be RecyclerView");
                        }
                        WeakReference weakReference2 = c34172GAp.A00;
                        if (weakReference2 == null) {
                            c34172GAp.A00 = AbstractC93734aB.A1C(viewGroupAzX4);
                        } else if (weakReference2.get() != viewGroupAzX4) {
                            throw AnonymousClass001.A0P("Cannot change the messages view once it's already been set.");
                        }
                    }
                    C18P.A18(c1ye);
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void Bny(int i, Intent intent) {
        if (this instanceof C135146Vk) {
            C135146Vk c135146Vk = (C135146Vk) this;
            ((G7v) C273418w.A0D(c135146Vk.A02)).A00(c135146Vk.A00, intent, c135146Vk.A01);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x008a A[Catch: all -> 0x01ab, TRY_LEAVE, TryCatch #4 {all -> 0x01ab, blocks: (B:129:0x001d, B:131:0x0021, B:152:0x0076, B:154:0x007e, B:149:0x0069, B:221:0x01a7, B:222:0x01aa, B:155:0x0084, B:157:0x008a, B:197:0x0129, B:199:0x0131, B:194:0x0120, B:200:0x0137, B:202:0x013d, B:212:0x018a, B:214:0x0192, B:218:0x019c, B:132:0x002d, B:134:0x0035, B:142:0x004f, B:144:0x005f, B:143:0x005d, B:135:0x003a, B:137:0x0040, B:139:0x0044, B:140:0x0049, B:146:0x0063, B:147:0x0067, B:203:0x0146, B:206:0x014e, B:208:0x0165, B:210:0x016b, B:211:0x016f, B:216:0x019a, B:158:0x0093, B:160:0x009f, B:162:0x00a5, B:164:0x00b3, B:166:0x00b7, B:168:0x00bd, B:170:0x00c5, B:172:0x00c9, B:174:0x00cd, B:176:0x00d5, B:187:0x0107, B:189:0x010d, B:190:0x0113, B:177:0x00e0, B:179:0x00e6, B:181:0x00fa, B:182:0x00fc, B:192:0x011e), top: B:240:0x001d, inners: #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d5 A[Catch: Exception -> 0x011d, all -> 0x011f, TryCatch #0 {Exception -> 0x011d, blocks: (B:158:0x0093, B:160:0x009f, B:162:0x00a5, B:164:0x00b3, B:166:0x00b7, B:168:0x00bd, B:170:0x00c5, B:172:0x00c9, B:174:0x00cd, B:176:0x00d5, B:187:0x0107, B:189:0x010d, B:190:0x0113, B:177:0x00e0, B:179:0x00e6, B:181:0x00fa, B:182:0x00fc), top: B:234:0x0093, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0137 A[Catch: all -> 0x01ab, TryCatch #4 {all -> 0x01ab, blocks: (B:129:0x001d, B:131:0x0021, B:152:0x0076, B:154:0x007e, B:149:0x0069, B:221:0x01a7, B:222:0x01aa, B:155:0x0084, B:157:0x008a, B:197:0x0129, B:199:0x0131, B:194:0x0120, B:200:0x0137, B:202:0x013d, B:212:0x018a, B:214:0x0192, B:218:0x019c, B:132:0x002d, B:134:0x0035, B:142:0x004f, B:144:0x005f, B:143:0x005d, B:135:0x003a, B:137:0x0040, B:139:0x0044, B:140:0x0049, B:146:0x0063, B:147:0x0067, B:203:0x0146, B:206:0x014e, B:208:0x0165, B:210:0x016b, B:211:0x016f, B:216:0x019a, B:158:0x0093, B:160:0x009f, B:162:0x00a5, B:164:0x00b3, B:166:0x00b7, B:168:0x00bd, B:170:0x00c5, B:172:0x00c9, B:174:0x00cd, B:176:0x00d5, B:187:0x0107, B:189:0x010d, B:190:0x0113, B:177:0x00e0, B:179:0x00e6, B:181:0x00fa, B:182:0x00fc, B:192:0x011e), top: B:240:0x001d, inners: #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x013d A[Catch: all -> 0x01ab, TRY_LEAVE, TryCatch #4 {all -> 0x01ab, blocks: (B:129:0x001d, B:131:0x0021, B:152:0x0076, B:154:0x007e, B:149:0x0069, B:221:0x01a7, B:222:0x01aa, B:155:0x0084, B:157:0x008a, B:197:0x0129, B:199:0x0131, B:194:0x0120, B:200:0x0137, B:202:0x013d, B:212:0x018a, B:214:0x0192, B:218:0x019c, B:132:0x002d, B:134:0x0035, B:142:0x004f, B:144:0x005f, B:143:0x005d, B:135:0x003a, B:137:0x0040, B:139:0x0044, B:140:0x0049, B:146:0x0063, B:147:0x0067, B:203:0x0146, B:206:0x014e, B:208:0x0165, B:210:0x016b, B:211:0x016f, B:216:0x019a, B:158:0x0093, B:160:0x009f, B:162:0x00a5, B:164:0x00b3, B:166:0x00b7, B:168:0x00bd, B:170:0x00c5, B:172:0x00c9, B:174:0x00cd, B:176:0x00d5, B:187:0x0107, B:189:0x010d, B:190:0x0113, B:177:0x00e0, B:179:0x00e6, B:181:0x00fa, B:182:0x00fc, B:192:0x011e), top: B:240:0x001d, inners: #2, #3, #6 }] */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Boi(boolean z) {
        long j;
        boolean zA0F;
        String strA0z;
        int i;
        Message messageA04;
        C183838kv c183838kv;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        ThreadSummary threadSummary2;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        String strA0z2;
        boolean zA00;
        Boolean bool;
        Object obj;
        if (!(this instanceof C6VO)) {
            if (this instanceof C135096Vf) {
                C135096Vf c135096Vf = (C135096Vf) this;
                if (c135096Vf.A08) {
                    return;
                }
                c135096Vf.A08 = true;
                return;
            }
            return;
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onAfterMessageListDraw");
        try {
            if (c6vq.A0y == null) {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadview.lifecycle.MessageRequestThreadViewLifecycleImplementation");
                try {
                    try {
                        Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.WellbeingUnknowncontactMessagerequestsThreadviewKillSwitch");
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA00 = (AbstractC182608ic.A00 != i2 || (bool = AbstractC182608ic.A01) == null) ? AbstractC182608ic.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                        }
                        if (zA00) {
                            c6vq.A0b = new MessageRequestThreadViewLifecycleImplementation(c6vq.A1U, c6vq.A1f);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A0y = obj;
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, -1763805368);
                        }
                        if (c6vq.A0y != C1Y5.A03) {
                            if (C6VQ.A0N(c6vq)) {
                            }
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadview.lifecycle.MessageRequestThreadViewLifecycleImplementation", "onAfterMessageListDraw");
                        try {
                            try {
                                MessagesCollection messagesCollection = c6vq.A0b.A00.AiQ().A01;
                                if (messagesCollection != null && (messageA04 = messagesCollection.A04()) != null && (threadSummary = (c183838kv = (C183838kv) C272118f.A01(82826)).A00) != null && (threadKey = threadSummary.A0i) != null) {
                                    if (threadKey.A1F()) {
                                        if (messageA04.A04() == C2A9.A04) {
                                            threadSummary2 = c183838kv.A00;
                                            if (threadSummary2 != null && (threadKey2 = threadSummary2.A0i) != null) {
                                                threadKey3 = messageA04.A0V;
                                                if (!threadKey2.equals(threadKey3)) {
                                                    c183838kv.A02("thread_key", AbstractC93734aB.A14(threadKey2));
                                                    if (threadKey3 != null && (strA0z2 = threadKey3.A0z()) != null) {
                                                        c183838kv.A02("bad_thread_key", strA0z2);
                                                    }
                                                }
                                            }
                                            AbstractC65232xP.A00(c183838kv, new C22377Akd(c183838kv, 0));
                                        }
                                    } else if (threadKey.A1C()) {
                                        C273418w.A0G(c183838kv.A01);
                                        ImmutableSet immutableSet = C2A7.A07;
                                        UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
                                        ParticipantInfo participantInfo = messageA04.A0L;
                                        if (C24750yX.areEqual(userKey, participantInfo != null ? participantInfo.A0G : null)) {
                                            threadSummary2 = c183838kv.A00;
                                            if (threadSummary2 != null) {
                                                threadKey3 = messageA04.A0V;
                                                if (!threadKey2.equals(threadKey3)) {
                                                }
                                            }
                                            AbstractC65232xP.A00(c183838kv, new C22377Akd(c183838kv, 0));
                                        }
                                    }
                                }
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                                if (C6VQ.A0N(c6vq)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.threadview.community.joinchannel.CommunityChannelJoinNavigationThreadViewLifecycle", "onAfterMessageListDraw");
                                    try {
                                        try {
                                            CommunityChannelJoinNavigationThreadViewLifecycle communityChannelJoinNavigationThreadViewLifecycle = c6vq.A0U;
                                            if (communityChannelJoinNavigationThreadViewLifecycle.A00 && z) {
                                                int iHashCode = 0;
                                                communityChannelJoinNavigationThreadViewLifecycle.A00 = false;
                                                ThreadKey threadKeyBIw = communityChannelJoinNavigationThreadViewLifecycle.A04.BIw();
                                                C94784cC c94784cC = (C94784cC) communityChannelJoinNavigationThreadViewLifecycle.A03.A00.get();
                                                FbUserSession fbUserSession = communityChannelJoinNavigationThreadViewLifecycle.A01;
                                                if (threadKeyBIw != null && (strA0z = threadKeyBIw.A0z()) != null) {
                                                    iHashCode = strA0z.hashCode();
                                                }
                                                c94784cC.A04(fbUserSession, "broadcast_community_channel_navigation_end", iHashCode);
                                                ((C49Y) communityChannelJoinNavigationThreadViewLifecycle.A02.A00.get()).Cur(new Intent("com.facebook.orca.ACTION_COMMUNITY_CHANNEL_NAVIGATION_END"));
                                            }
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, 820237276);
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            i = 820237276;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Exception e3) {
                        c6vq.A0y = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c6vq.A0y != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void BrO(ThreadKey threadKey, ThreadKey threadKey2) {
        if (this instanceof C6VO) {
            C24750yX.A0I(threadKey, threadKey2);
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onBeforeChangeThreadWhileOpen");
            try {
                if (C6VQ.A0O(c6vq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation", "onBeforeChangeThreadWhileOpen");
                    try {
                        try {
                            LifecycleBugReporterImplementation.A00(c6vq.A0V, "Changing threads while ThreadView is open");
                            C18P.A18(c1ye);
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
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0086 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #1 {all -> 0x01d5, blocks: (B:112:0x0056, B:114:0x005c, B:120:0x0072, B:122:0x007a, B:171:0x01c2, B:173:0x01ca, B:174:0x01d0, B:123:0x0080, B:125:0x0086, B:129:0x00b5, B:131:0x00bd, B:168:0x01b9, B:132:0x00c3, B:134:0x00c9, B:136:0x00f1, B:138:0x00f9, B:139:0x00ff, B:141:0x0105, B:143:0x0126, B:145:0x012e, B:146:0x0134, B:148:0x013a, B:150:0x015b, B:152:0x0163, B:153:0x0169, B:155:0x016f, B:157:0x017c, B:159:0x0184, B:160:0x018a, B:162:0x0190, B:164:0x01b2, B:126:0x008f, B:128:0x00b2, B:166:0x01b7, B:135:0x00d2, B:142:0x010e, B:149:0x0143, B:156:0x0178, B:163:0x0199, B:115:0x0065, B:117:0x006e), top: B:182:0x0056, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00c9 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #1 {all -> 0x01d5, blocks: (B:112:0x0056, B:114:0x005c, B:120:0x0072, B:122:0x007a, B:171:0x01c2, B:173:0x01ca, B:174:0x01d0, B:123:0x0080, B:125:0x0086, B:129:0x00b5, B:131:0x00bd, B:168:0x01b9, B:132:0x00c3, B:134:0x00c9, B:136:0x00f1, B:138:0x00f9, B:139:0x00ff, B:141:0x0105, B:143:0x0126, B:145:0x012e, B:146:0x0134, B:148:0x013a, B:150:0x015b, B:152:0x0163, B:153:0x0169, B:155:0x016f, B:157:0x017c, B:159:0x0184, B:160:0x018a, B:162:0x0190, B:164:0x01b2, B:126:0x008f, B:128:0x00b2, B:166:0x01b7, B:135:0x00d2, B:142:0x010e, B:149:0x0143, B:156:0x0178, B:163:0x0199, B:115:0x0065, B:117:0x006e), top: B:182:0x0056, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0105 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #1 {all -> 0x01d5, blocks: (B:112:0x0056, B:114:0x005c, B:120:0x0072, B:122:0x007a, B:171:0x01c2, B:173:0x01ca, B:174:0x01d0, B:123:0x0080, B:125:0x0086, B:129:0x00b5, B:131:0x00bd, B:168:0x01b9, B:132:0x00c3, B:134:0x00c9, B:136:0x00f1, B:138:0x00f9, B:139:0x00ff, B:141:0x0105, B:143:0x0126, B:145:0x012e, B:146:0x0134, B:148:0x013a, B:150:0x015b, B:152:0x0163, B:153:0x0169, B:155:0x016f, B:157:0x017c, B:159:0x0184, B:160:0x018a, B:162:0x0190, B:164:0x01b2, B:126:0x008f, B:128:0x00b2, B:166:0x01b7, B:135:0x00d2, B:142:0x010e, B:149:0x0143, B:156:0x0178, B:163:0x0199, B:115:0x0065, B:117:0x006e), top: B:182:0x0056, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x013a A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #1 {all -> 0x01d5, blocks: (B:112:0x0056, B:114:0x005c, B:120:0x0072, B:122:0x007a, B:171:0x01c2, B:173:0x01ca, B:174:0x01d0, B:123:0x0080, B:125:0x0086, B:129:0x00b5, B:131:0x00bd, B:168:0x01b9, B:132:0x00c3, B:134:0x00c9, B:136:0x00f1, B:138:0x00f9, B:139:0x00ff, B:141:0x0105, B:143:0x0126, B:145:0x012e, B:146:0x0134, B:148:0x013a, B:150:0x015b, B:152:0x0163, B:153:0x0169, B:155:0x016f, B:157:0x017c, B:159:0x0184, B:160:0x018a, B:162:0x0190, B:164:0x01b2, B:126:0x008f, B:128:0x00b2, B:166:0x01b7, B:135:0x00d2, B:142:0x010e, B:149:0x0143, B:156:0x0178, B:163:0x0199, B:115:0x0065, B:117:0x006e), top: B:182:0x0056, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x016f A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #1 {all -> 0x01d5, blocks: (B:112:0x0056, B:114:0x005c, B:120:0x0072, B:122:0x007a, B:171:0x01c2, B:173:0x01ca, B:174:0x01d0, B:123:0x0080, B:125:0x0086, B:129:0x00b5, B:131:0x00bd, B:168:0x01b9, B:132:0x00c3, B:134:0x00c9, B:136:0x00f1, B:138:0x00f9, B:139:0x00ff, B:141:0x0105, B:143:0x0126, B:145:0x012e, B:146:0x0134, B:148:0x013a, B:150:0x015b, B:152:0x0163, B:153:0x0169, B:155:0x016f, B:157:0x017c, B:159:0x0184, B:160:0x018a, B:162:0x0190, B:164:0x01b2, B:126:0x008f, B:128:0x00b2, B:166:0x01b7, B:135:0x00d2, B:142:0x010e, B:149:0x0143, B:156:0x0178, B:163:0x0199, B:115:0x0065, B:117:0x006e), top: B:182:0x0056, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0190 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #1 {all -> 0x01d5, blocks: (B:112:0x0056, B:114:0x005c, B:120:0x0072, B:122:0x007a, B:171:0x01c2, B:173:0x01ca, B:174:0x01d0, B:123:0x0080, B:125:0x0086, B:129:0x00b5, B:131:0x00bd, B:168:0x01b9, B:132:0x00c3, B:134:0x00c9, B:136:0x00f1, B:138:0x00f9, B:139:0x00ff, B:141:0x0105, B:143:0x0126, B:145:0x012e, B:146:0x0134, B:148:0x013a, B:150:0x015b, B:152:0x0163, B:153:0x0169, B:155:0x016f, B:157:0x017c, B:159:0x0184, B:160:0x018a, B:162:0x0190, B:164:0x01b2, B:126:0x008f, B:128:0x00b2, B:166:0x01b7, B:135:0x00d2, B:142:0x010e, B:149:0x0143, B:156:0x0178, B:163:0x0199, B:115:0x0065, B:117:0x006e), top: B:182:0x0056, inners: #2, #4 }] */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BuZ() {
        long j;
        boolean zA0F;
        if (this instanceof C134476Sv) {
            C134476Sv c134476Sv = (C134476Sv) this;
            c134476Sv.A0F = null;
            c134476Sv.A0O = null;
            return;
        }
        if (this instanceof C134686Tq) {
            C134686Tq c134686Tq = (C134686Tq) this;
            c134686Tq.A03 = C60U.A0A;
            c134686Tq.A01 = null;
            c134686Tq.A02 = null;
            c134686Tq.A04 = null;
            c134686Tq.A00 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0G(immutableListM410of, 0);
            c134686Tq.A05 = immutableListM410of;
            return;
        }
        if (!(this instanceof C6VO)) {
            if (this instanceof C6UN) {
                ((C6UN) this).A00 = null;
                return;
            }
            return;
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onClearThreadKey");
        try {
            if (!C6VQ.A0O(c6vq)) {
                if (C6VQ.A0E(c6vq)) {
                }
                if (C6VQ.A0F(c6vq)) {
                }
                if (C6VQ.A0G(c6vq)) {
                }
                if (C6VQ.A0H(c6vq)) {
                }
                if (C6VQ.A0J(c6vq)) {
                }
                if (C6VQ.A05(c6vq)) {
                }
                return;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation", "onClearThreadKey");
            try {
                try {
                    LifecycleBugReporterImplementation.A00(c6vq.A0V, "ThreadKey Cleared.");
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                    try {
                        if (C6VQ.A0E(c6vq)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.powerups.celebration.threadviewlifecycle.CelebrationPowerupThreadViewLifecycle", "onClearThreadKey");
                            try {
                                AbstractC90674Kz abstractC90674Kz = c6vq.A1W;
                                Context context = c6vq.A1S;
                                C24750yX.A0G(abstractC90674Kz, 0);
                                C24750yX.A0G(context, 1);
                                C136226a4 c136226a4 = (C136226a4) abstractC90674Kz.A00(68573);
                                c136226a4.A02.clear();
                                c136226a4.A03.clear();
                                if (c136226a4.A00 != null) {
                                    c136226a4.A00();
                                }
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (C6VQ.A0F(c6vq)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.powerups.fire.threadviewlifecycle.FirePowerupThreadViewLifecycle", "onClearThreadKey");
                            AbstractC90674Kz abstractC90674Kz2 = c6vq.A1W;
                            Context context2 = c6vq.A1S;
                            C24750yX.A0G(abstractC90674Kz2, 0);
                            C24750yX.A0G(context2, 1);
                            C7BO c7bo = (C7BO) abstractC90674Kz2.A00(67627);
                            c7bo.A01.clear();
                            c7bo.A00.clear();
                            long j4 = c1ye.A00;
                            if (Systrace.A0F(j4)) {
                                C0CT.A00(j4, 820237276);
                            }
                        }
                        if (C6VQ.A0G(c6vq)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.powerups.giftbox.threadviewlifecycle.GiftBoxPowerupThreadViewLifecycle", "onClearThreadKey");
                            AbstractC90674Kz abstractC90674Kz3 = c6vq.A1W;
                            Context context3 = c6vq.A1S;
                            C24750yX.A0G(abstractC90674Kz3, 0);
                            C24750yX.A0G(context3, 1);
                            ((C136246a6) abstractC90674Kz3.A00(67614)).A00();
                            long j5 = c1ye.A00;
                            if (Systrace.A0F(j5)) {
                                C0CT.A00(j5, 820237276);
                            }
                        }
                        if (C6VQ.A0H(c6vq)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.powerups.hearts.threadviewlifecycle.HeartsPowerupThreadViewLifecycle", "onClearThreadKey");
                            AbstractC90674Kz abstractC90674Kz4 = c6vq.A1W;
                            Context context4 = c6vq.A1S;
                            C24750yX.A0G(abstractC90674Kz4, 0);
                            C24750yX.A0G(context4, 1);
                            ((C136286aA) abstractC90674Kz4.A00(65929)).A00();
                            long j6 = c1ye.A00;
                            if (Systrace.A0F(j6)) {
                                C0CT.A00(j6, 820237276);
                            }
                        }
                        if (C6VQ.A0J(c6vq)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.presence.core.threadpresence.trigger.ThreadPresenceTrigger", "onClearThreadKey");
                            c6vq.A0P.A00 = null;
                            long j7 = c1ye.A00;
                            if (Systrace.A0F(j7)) {
                                C0CT.A00(j7, 820237276);
                            }
                        }
                        if (C6VQ.A05(c6vq)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.emoji.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle", "onClearThreadKey");
                            EmojiChainingThreadViewLifecycle emojiChainingThreadViewLifecycle = c6vq.A0D;
                            C34172GAp c34172GAp = (C34172GAp) emojiChainingThreadViewLifecycle.A08.getValue();
                            c34172GAp.A04.clear();
                            c34172GAp.A01 = false;
                            c34172GAp.A02.removeCallbacksAndMessages(null);
                            emojiChainingThreadViewLifecycle.A09 = false;
                            C18P.A18(c1ye);
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                }
            } catch (Exception e2) {
                throw e2;
            }
            C0CT.A00(j, 820237276);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void C0C() {
        if (!(this instanceof C6VO)) {
            if (this instanceof C6V0) {
                C6V0 c6v0 = (C6V0) this;
                c6v0.A09.A05();
                C6V0.A01(c6v0).A05();
                C6V0.A02(c6v0).A05();
                C6V0.A00(c6v0).A05();
                c6v0.A03.A05();
                return;
            }
            return;
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onDestroyView");
        try {
            if (C6VQ.A0G(c6vq)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.powerups.giftbox.threadviewlifecycle.GiftBoxPowerupThreadViewLifecycle", "onDestroyView");
                try {
                    try {
                        AbstractC90674Kz abstractC90674Kz = c6vq.A1W;
                        C24750yX.A0I(abstractC90674Kz, c6vq.A1S);
                        ((C136246a6) abstractC90674Kz.A00(67614)).A01(null);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (C6VQ.A0H(c6vq)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.powerups.hearts.threadviewlifecycle.HeartsPowerupThreadViewLifecycle", "onDestroyView");
                AbstractC90674Kz abstractC90674Kz2 = c6vq.A1W;
                C24750yX.A0I(abstractC90674Kz2, c6vq.A1S);
                ((C136286aA) abstractC90674Kz2.A00(65929)).A01(null);
                C18P.A18(c1ye);
            }
            if (C6VQ.A03(c6vq)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.business.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController", "onDestroyView");
                InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController = c6vq.A06;
                ((C27360CtO) inThreadContextualSuggestionsLifeCycleController.A07.get()).A00 = null;
                inThreadContextualSuggestionsLifeCycleController.A04 = false;
            }
            if (C6VQ.A04(c6vq)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.business.messengercontextualsuggestion.threadviewlifecycle.MessengerInThreadContextualSuggestionsLifeCycleController", "onDestroyView");
                c6vq.A08.A00 = false;
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0066  */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C8C(ThreadViewMessagesInitParams threadViewMessagesInitParams) {
        ThreadKey threadKey;
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        if (!(this instanceof C6VO)) {
            if (this instanceof C6UN) {
                ((C6UN) this).A00 = threadViewMessagesInitParams.A0G;
                return;
            }
            if (this instanceof C6UB) {
                C6UB c6ub = (C6UB) this;
                String str = threadViewMessagesInitParams.A0F;
                if (str == null || str.length() == 0 || (threadKey = threadViewMessagesInitParams.A07) == null) {
                    return;
                }
                ((HRU) AbstractC93744aC.A0c(c6ub.A00, 1, 101016)).DCE(c6ub.A02.getContext(), new GamesStartConfig(null, threadKey, null, null, null, null, null, null, null, null, null, null, null, str, AbstractC47194Me2.A00(C0RG.A15), null, null, null, null, null, null, true, false));
                return;
            }
            return;
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onHandleInitParams");
        try {
            try {
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = 820237276;
            }
            if (C6VQ.A0C(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.notify.threadviewlifecycle.messengeropenedthreadfromnotificationthreadviewlifecycle.MessengerOpenedThreadFromNotificationThreadViewLifecycle", "onHandleInitParams");
                try {
                    MessengerOpenedThreadFromNotificationThreadViewLifecycle messengerOpenedThreadFromNotificationThreadViewLifecycle = c6vq.A0N;
                    InterfaceC165037nE interfaceC165037nE = c6vq.A1b;
                    C24750yX.A0G(interfaceC165037nE, 1);
                    Activity activityAXY = interfaceC165037nE.AXY();
                    if (activityAXY != null) {
                        Intent intent = activityAXY.getIntent();
                        C24750yX.A0C(intent);
                        try {
                        } catch (BadParcelableException e) {
                            C273418w.A06(messengerOpenedThreadFromNotificationThreadViewLifecycle.A00).softReport("MessengerOpenedThreadFromNotificationThreadViewLifecycle", e);
                        }
                        if (intent.hasExtra("notification_type")) {
                            Serializable serializableExtra = intent.getSerializableExtra("notification_type");
                            EnumC83273tb enumC83273tb = serializableExtra instanceof EnumC83273tb ? (EnumC83273tb) serializableExtra : null;
                            ((C33854Fwx) messengerOpenedThreadFromNotificationThreadViewLifecycle.A01.A00.get()).A00 = enumC83273tb;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                    }
                } catch (Exception e2) {
                    throw e2;
                }
                C0CT.A00(j, i);
                throw th;
            }
            if (C6VQ.A0T(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("payments.p2m.messenger.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet", "onHandleInitParams");
                c6vq.A0c.A01 = threadViewMessagesInitParams.A0I;
                long j3 = c1ye.A00;
                if (Systrace.A0F(j3)) {
                    C0CT.A00(j3, 820237276);
                }
            }
            if (c6vq.A0g == null) {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.threadviewdeeplink.ThreadViewInitPDPOpener");
                try {
                    try {
                        Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.BuyerViewCatalogEntrypointKillSwitch");
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA00 = (AbstractC181928hH.A00 != i2 || (bool = AbstractC181928hH.A01) == null) ? AbstractC181928hH.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                        }
                        if (zA00) {
                            c6vq.A04 = new ThreadViewInitPDPOpener(c6vq.A1S);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A0g = obj;
                        long j4 = c1ye.A00;
                        if (Systrace.A0F(j4)) {
                            C0CT.A00(j4, -1763805368);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                } catch (Exception e3) {
                    c6vq.A0g = C1Y5.A03;
                    throw e3;
                }
            }
            if (c6vq.A0g != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.threadviewdeeplink.ThreadViewInitPDPOpener", "onHandleInitParams");
                ThreadViewInitPDPOpener threadViewInitPDPOpener = c6vq.A04;
                PdpInitParams pdpInitParams = threadViewMessagesInitParams.A01;
                if (pdpInitParams != null) {
                    String str2 = pdpInitParams.A00;
                    String str3 = pdpInitParams.A01;
                    String str4 = pdpInitParams.A03;
                    String str5 = pdpInitParams.A02;
                    if (str2 != null) {
                        Context context = threadViewInitPDPOpener.A00;
                        HXU.A00(context);
                        if (str3 == null) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            HashMap mapA0w3 = AnonymousClass001.A0w();
                            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                            mapA0w.put("page_id", str2);
                            bitSetA1D.set(0);
                            mapA0w.put("referrer", "deeplink");
                            mapA0w.put(ECE.A00(81), str5);
                            AbstractC204349mt.A00(context, new C49946O5f(new C48198Mvn()), bitSetA1D, mapA0w3, mapA0w2, mapA0w);
                        } else {
                            HashMap mapA0w4 = AnonymousClass001.A0w();
                            HashMap mapA0w5 = AnonymousClass001.A0w();
                            HashMap mapA0w6 = AnonymousClass001.A0w();
                            BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
                            mapA0w4.put(C18M.A00(477), str2);
                            mapA0w4.put("product_id", str3);
                            bitSetA1D2.set(0);
                            mapA0w4.put("variant_product_item_id", str4);
                            mapA0w4.put("entrypoint_surface", AbstractC33382Fob.A00(C0RG.A0N));
                            mapA0w4.put(ECE.A00(81), str5);
                            C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
                            if (bitSetA1D2.nextClearBit(0) < 1) {
                                throw AnonymousClass001.A0P(AbstractC76793hO.A00(126));
                            }
                            HashMap mapA01 = C3K5.A01(mapA0w4);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            HashMap mapA0w7 = AnonymousClass001.A0w();
                            mapA0w7.putAll(mapA0w6);
                            L7Y.A02(context, c49946O5f, "com.bloks.www.minishops.pdp", arrayListA0t, mapA0w7, mapA0w5, mapA01);
                        }
                    }
                }
                long j5 = c1ye.A00;
                if (Systrace.A0F(j5)) {
                    C0CT.A00(j5, 820237276);
                }
            }
            if (C6VQ.A08(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.mdotme.analytics.threadviewlifecycle.MDotMePrefillTextThreadViewLifecycleImplementation", "onHandleInitParams");
                MDotMePrefillTextThreadViewLifecycleImplementation mDotMePrefillTextThreadViewLifecycleImplementation = c6vq.A0G;
                ComposerInitParams composerInitParams = threadViewMessagesInitParams.A06;
                mDotMePrefillTextThreadViewLifecycleImplementation.A00 = composerInitParams != null ? composerInitParams.A03 : null;
                boolean z = false;
                if (composerInitParams != null && composerInitParams.A0E) {
                    z = true;
                }
                mDotMePrefillTextThreadViewLifecycleImplementation.A01 = z;
                long j6 = c1ye.A00;
                if (Systrace.A0F(j6)) {
                    C0CT.A00(j6, 820237276);
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CB0(int i) {
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onKeyboardHeightChanged");
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CB1() {
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onKeyboardHidden");
            try {
                if (C6VQ.A0P(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.gesturedetector.lifecycle.SystemGestureDetectorLifecycle", "onKeyboardHidden");
                    try {
                        try {
                            C6YR c6yr = (C6YR) c6vq.A0W.A01.A00.get();
                            View view = c6yr.A01;
                            if (view != null && c6yr.A00 != 0) {
                                view.setVisibility(0);
                                c6yr.A02 = true;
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
    }

    @Override // p000X.InterfaceC165057nG
    public void CB7() {
        if (this instanceof C134826Ue) {
            C134826Ue c134826Ue = (C134826Ue) this;
            if (c134826Ue.A02 != null) {
                C273418w.A07(c134826Ue.A05).A08(c134826Ue.A02, 1000L);
                return;
            }
            return;
        }
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onKeyboardShown");
            try {
                try {
                    if (C6VQ.A0P(c6vq)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadview.gesturedetector.lifecycle.SystemGestureDetectorLifecycle", "onKeyboardShown");
                        try {
                            C6YR c6yr = (C6YR) c6vq.A0W.A01.A00.get();
                            View view = c6yr.A01;
                            if (view != null) {
                                view.setVisibility(8);
                                c6yr.A02 = false;
                            }
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (C6VQ.A0B(c6vq)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.core.logging.threadview.BusinessInboxThreadViewLoggingImplementation", "onKeyboardShown");
                        BusinessInboxMessagingUserFlowLogger businessInboxMessagingUserFlowLogger = (BusinessInboxMessagingUserFlowLogger) C273418w.A0D(c6vq.A0K.A02);
                        if (C18P.A1Q(98344) && !businessInboxMessagingUserFlowLogger.A01 && businessInboxMessagingUserFlowLogger.A00 != 0) {
                            ((UserFlowLogger) businessInboxMessagingUserFlowLogger.A04.get()).flowMarkPoint(businessInboxMessagingUserFlowLogger.A00, "composer_click");
                            businessInboxMessagingUserFlowLogger.A01 = true;
                        }
                        C18P.A18(c1ye);
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0046, code lost:
    
        r1 = null;
     */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CF4(ImmutableList immutableList, ImmutableList immutableList2) {
        ImmutableMap immutableMap;
        InterfaceC141096ir interfaceC141096ir;
        int iA00;
        C181488gO c181488gO;
        C181488gO c181488gO2;
        Message message;
        ThreadKey threadKey;
        if (this instanceof C6VJ) {
            C6VJ c6vj = (C6VJ) this;
            C24750yX.A0G(immutableList2, 1);
            c6vj.A00.CF4(immutableList2, C6VJ.A00(c6vj));
            return;
        }
        if (this instanceof C134686Tq) {
            C24750yX.A0G(immutableList2, 1);
            ((C134686Tq) this).A05 = immutableList2;
            return;
        }
        if (this instanceof C135096Vf) {
            C135096Vf c135096Vf = (C135096Vf) this;
            c135096Vf.A04 = immutableList2;
            C4GG it = immutableList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it.next();
                if (interfaceC22329Ajq instanceof C181488gO) {
                    c181488gO = (C181488gO) interfaceC22329Ajq;
                    if (!c181488gO.A0d) {
                        break;
                    }
                }
            }
            FbUserSession fbUserSession = c135096Vf.A09;
            C135096Vf.A00(fbUserSession, c135096Vf, c181488gO);
            if (((C181618gk) c135096Vf.A0A.get()).A01(fbUserSession)) {
                C4GG it2 = c135096Vf.A04.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) it2.next();
                    if (interfaceC22329Ajq2 instanceof C181488gO) {
                        c181488gO2 = (C181488gO) interfaceC22329Ajq2;
                        if (!c181488gO2.A0d) {
                            break;
                        }
                    }
                }
                c181488gO2 = null;
                C27074CoR c27074CoR = (C27074CoR) C1C7.A04(fbUserSession, 83281);
                if (c181488gO2 == null || (message = c181488gO2.A03) == null || (threadKey = message.A0V) == null) {
                    c27074CoR.A00 = new AtomicReference(null);
                    return;
                } else {
                    c27074CoR.A00.set(new BTS(threadKey, ImmutableList.m411of((Object) new C22571Anq(message.A0F()))));
                    return;
                }
            }
            return;
        }
        if (!(this instanceof C6VL)) {
            if (this instanceof C134766Ty) {
                C134766Ty c134766Ty = (C134766Ty) this;
                C24750yX.A0G(immutableList, 0);
                C24750yX.A0G(immutableList2, 1);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322233479613176L)) {
                    ((Executor) c134766Ty.A0B.A00.get()).execute(new Runnable() { // from class: X.8gV
                        public static final String __redex_internal_original_name = "MessageEffectAnimationHandler$onMessageListChanged$1";
                        public final /* synthetic */ ImmutableList A01;
                        public final /* synthetic */ ImmutableList A02;

                        public RunnableC181548gV(ImmutableList immutableList3, ImmutableList immutableList22) {
                            immutableList = immutableList3;
                            immutableList = immutableList22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C134766Ty.A01(c134766Ty, immutableList, immutableList);
                        }
                    });
                    return;
                } else {
                    C134766Ty.A01(c134766Ty, immutableList3, immutableList22);
                    return;
                }
            }
            return;
        }
        C6VL c6vl = (C6VL) this;
        C24750yX.A0G(immutableList22, 1);
        C4GG it3 = immutableList22.iterator();
        C24750yX.A0C(it3);
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            InterfaceC22329Ajq interfaceC22329Ajq3 = (InterfaceC22329Ajq) it3.next();
            if (interfaceC22329Ajq3 instanceof C181488gO) {
                C181488gO c181488gO3 = (C181488gO) interfaceC22329Ajq3;
                if (c181488gO3.A0d) {
                    Message message2 = c181488gO3.A03;
                    if (message2 != null && (immutableMap = message2.A1C) != null) {
                        String str = (String) immutableMap.get("composer_input_type");
                        if (str == null || !str.equalsIgnoreCase("NUMERIC")) {
                            interfaceC141096ir = c6vl.A02;
                            interfaceC141096ir.Crw();
                        } else {
                            interfaceC141096ir = c6vl.A02;
                            interfaceC141096ir.CxX();
                        }
                        if (c6vl.A00 == null && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321206982559097L)) {
                            c6vl.A00 = new ND9(false);
                            Context context = c6vl.A01;
                            C48037MsX c48037MsX = new C48037MsX(context, interfaceC141096ir, c6vl);
                            ND9 nd9 = c6vl.A00;
                            if (nd9 != null) {
                                LZI lzi = new LZI(c48037MsX);
                                if (context == null || !((iA00 = AbstractC93744aC.A00(context)) == 0 || iA00 == 2)) {
                                    ((L8B) C273418w.A0D(nd9.A00)).A0B("Google Play Service not available");
                                    return;
                                }
                                LZI lzi2 = ND9.A02;
                                if (lzi2 != null) {
                                    try {
                                        context.unregisterReceiver(lzi2);
                                        ND9.A02 = null;
                                    } catch (IllegalArgumentException e) {
                                        ((L8B) C273418w.A0D(nd9.A00)).A0B(e.getMessage());
                                        ND9.A02 = null;
                                    }
                                }
                                AnonymousClass416 anonymousClass416A04 = new M8A(context, InterfaceC33531cC.A00, M8A.A00, C33561cF.A02).A04();
                                C24750yX.A0C(anonymousClass416A04);
                                final C22400Al0 c22400Al0 = new C22400Al0(1, context, lzi, true);
                                anonymousClass416A04.A03(new InterfaceC163287kC() { // from class: X.O3n
                                    @Override // p000X.InterfaceC163287kC
                                    public final /* synthetic */ void onSuccess(Object obj) {
                                        c22400Al0.invoke(obj);
                                    }
                                }, C41O.A00);
                                anonymousClass416A04.A0A(new C49899O3b(nd9, c48037MsX));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
        c6vl.A02.Crw();
    }

    @Override // p000X.InterfaceC165057nG
    public void CF5() {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        int i2;
        if (!(this instanceof C6VO)) {
            return;
        }
        C6VO c6vo = (C6VO) this;
        C6VQ c6vq = c6vo.A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onMessageListDataRendered");
        try {
            try {
                if (C6VQ.A05(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.emoji.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle", "onMessageListDataRendered");
                    try {
                        EmojiChainingThreadViewLifecycle emojiChainingThreadViewLifecycle = c6vq.A0D;
                        if (((C34172GAp) emojiChainingThreadViewLifecycle.A08.getValue()).A01) {
                            ((C34172GAp) emojiChainingThreadViewLifecycle.A08.getValue()).A00(emojiChainingThreadViewLifecycle.A01);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A0S(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.groupsremediation.groupblockeemessagesread.GroupBlockeeMessagesReadLogging", "onMessageListDataRendered");
                    GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging = c6vq.A0Z;
                    C02M.A05("GroupBlockeeMessagesReadLogging.onMessageListDataRendered", -812368856);
                    try {
                        if (!groupBlockeeMessagesReadLogging.A01 || groupBlockeeMessagesReadLogging.A00) {
                            i2 = 41943045;
                        } else {
                            List listA00 = GroupBlockeeMessagesReadLogging.A00(groupBlockeeMessagesReadLogging.A07, groupBlockeeMessagesReadLogging.A08);
                            if (listA00 != null) {
                                Iterator it = listA00.iterator();
                                while (it.hasNext()) {
                                    GroupBlockeeMessagesReadLogging.A01((C181488gO) it.next(), groupBlockeeMessagesReadLogging);
                                    groupBlockeeMessagesReadLogging.A00 = true;
                                }
                            }
                            i2 = 1993832043;
                        }
                        C02M.A00(i2);
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Throwable th) {
                        C02M.A00(1008908345);
                        throw th;
                    }
                }
                if (c6vq.A0e == null) {
                    try {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.avatar.mimicry.exitnux.AvatarEditorExitNux");
                        try {
                            Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.avatar.mimicry.plugins.AvatarMimicryKillSwitch");
                            if (boolBZU != null) {
                                zBooleanValue = boolBZU.booleanValue();
                            } else {
                                int i3 = C1Y5.A00;
                                int i4 = C7NT.A00;
                                if (i4 != i3 || (bool = C7NT.A01) == null) {
                                    if (C7NT.A01 == null || i4 != i3) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A03("messaging.avatar.mimicry.AvatarMimicryKillSwitch");
                                        try {
                                            try {
                                                C7NT.A01 = C18P.A0b(C1CO.A08(), 36320498312954301L);
                                                C7NT.A00 = i3;
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } finally {
                                            c1ye.A01();
                                        }
                                    }
                                    zBooleanValue = C7NT.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                            if (zBooleanValue) {
                                c6vq.A01 = C6VO.A00(c6vq.A1S, c6vq.A1U, c6vq.A1Z, c6vq.A1c, c6vq.A1d, c6vq.A1f);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c6vq.A0e = obj;
                            C18P.A17(c1ye);
                        } catch (Exception e3) {
                            c6vq.A0e = C1Y5.A03;
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c6vq.A0e != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.avatar.mimicry.exitnux.AvatarEditorExitNux", "onMessageListDataRendered");
                    AvatarEditorExitNux avatarEditorExitNux = c6vq.A01;
                    C141576jp c141576jp = (C141576jp) avatarEditorExitNux.A02.A00.get();
                    Integer num = c141576jp.A00;
                    c141576jp.A00 = C0RG.A01;
                    if (num.intValue() == 0) {
                        AbstractC272018e.A05(131907);
                        C157297Zl.A00(avatarEditorExitNux.A01, avatarEditorExitNux.A04);
                        C273418w.A0G(avatarEditorExitNux.A03);
                        C167887tK.A00(avatarEditorExitNux.A01, C0RG.A0C);
                    }
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                c1ye.A00();
                c6vo.A02.Cjl(new OnMessageListDataRendered(null));
            } catch (Throwable th3) {
                th = th3;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = 820237276;
            }
        } catch (Throwable th4) {
            c1ye.A00();
            throw th4;
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CF7() {
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onMessageListItemAnimatorFinished");
            try {
                if (C6VQ.A05(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.emoji.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle", "onMessageListItemAnimatorFinished");
                    try {
                        try {
                            EmojiChainingThreadViewLifecycle emojiChainingThreadViewLifecycle = c6vq.A0D;
                            if (!((C34172GAp) emojiChainingThreadViewLifecycle.A08.getValue()).A01) {
                                ((C34172GAp) emojiChainingThreadViewLifecycle.A08.getValue()).A00(emojiChainingThreadViewLifecycle.A01);
                            }
                            C18P.A18(c1ye);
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
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x003e  */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHG(C60U c60u, ThreadViewParams threadViewParams) {
        ThreadKey threadKey;
        ThreadSummary threadSummary;
        ImmutableList immutableList;
        boolean z;
        if (this instanceof C134476Sv) {
            C134476Sv c134476Sv = (C134476Sv) this;
            c134476Sv.A0F = c60u.A03;
            c134476Sv.A0O = c60u.A05;
            return;
        }
        if (this instanceof C134686Tq) {
            C134686Tq c134686Tq = (C134686Tq) this;
            C24750yX.A0G(c60u, 0);
            c134686Tq.A03 = c60u;
            c134686Tq.A02 = c60u.A03;
            c134686Tq.A04 = c60u.A05;
            c134686Tq.A00 = c60u.A01;
            return;
        }
        if (this instanceof C135096Vf) {
            C135096Vf c135096Vf = (C135096Vf) this;
            c135096Vf.A02 = c60u.A03;
            MessagesCollection messagesCollection = c60u.A01;
            if (messagesCollection != null) {
                z = messagesCollection.A03 ? false : true;
            }
            c135096Vf.A06 = z;
            return;
        }
        if (this instanceof C6V0) {
            C6V0 c6v0 = (C6V0) this;
            C24750yX.A0G(c60u, 0);
            ThreadSummary threadSummary2 = c60u.A03;
            User user = (User) c60u.A06.A02("otherUser", null);
            C60Y c60y = c60u.A04;
            C6V3 c6v3 = c6v0.A09;
            Capabilities capabilitiesBIo = c6v0.A04.BIo();
            C24750yX.A0G(c60y, 2);
            C24750yX.A0G(capabilitiesBIo, 3);
            if (c6v3.A0A == null) {
                c6v3.A0A = C18O.A0e();
            }
            c6v3.A01 = threadSummary2;
            c6v3.A08 = user;
            c6v3.A02 = c60y;
            c6v3.A09 = capabilitiesBIo;
            c6v3.A06 = threadViewParams;
            c6v3.A03 = c60u;
            c6v3.A0C = true;
            c6v3.A06();
            C135646Xp c135646XpA01 = C6V0.A01(c6v0);
            c135646XpA01.A02 = user;
            if (user != null) {
                c135646XpA01.A07 = user.A0D();
            }
            c135646XpA01.A00 = threadSummary2;
            C135646Xp.A02(c135646XpA01);
            if (user != null) {
                C135176Vn c135176VnA00 = C6V0.A00(c6v0);
                FbUserSession fbUserSession = c6v0.A01;
                c135176VnA00.A01 = user;
                c135176VnA00.A00 = threadSummary2;
                if (fbUserSession != null) {
                    C1CL.A02(fbUserSession);
                    if (C1CL.A02(fbUserSession).mIsPageContext) {
                        c135176VnA00.A06(fbUserSession);
                    }
                }
            }
            if (threadSummary2 != null) {
                C6V1 c6v1 = c6v0.A03;
                FbUserSession fbUserSession2 = c6v0.A01;
                C24750yX.A0G(fbUserSession2, 0);
                c6v1.A00 = threadSummary2;
                C6V1.A01(fbUserSession2, c6v1);
            }
            C6V0.A03(c6v0);
            return;
        }
        if (this instanceof C6VH) {
            C6VH c6vh = (C6VH) this;
            C24750yX.A0G(c60u, 0);
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) c60u.A06.A02(null, ThreadThemeInfo.class);
            long j = threadThemeInfo != null ? threadThemeInfo.A0T : -1L;
            if (j != c6vh.A00) {
                c6vh.A00 = j;
                c6vh.A07.A00.get();
                Uri uri = threadThemeInfo != null ? threadThemeInfo.A0W : null;
                if (AbstractC54002ao.A01(uri, c6vh.A01)) {
                    return;
                }
                c6vh.A01 = uri;
                C43961wV c43961wV = c6vh.A03;
                if (uri == null) {
                    if (c43961wV != null) {
                        c43961wV.A03();
                        c6vh.A08.DIO();
                        return;
                    }
                    C24750yX.A0O("customThemeBackgroundImageViewStub");
                    throw C0RU.createAndThrow();
                }
                if (c43961wV != null) {
                    View viewA01 = c43961wV.A01();
                    C24750yX.A0C(viewA01);
                    LithoView lithoView = (LithoView) viewA01;
                    C53E c53eA06 = C53C.A06(lithoView.A0A);
                    c53eA06.A2T(c6vh.A02);
                    c53eA06.A2P(c6vh.A01);
                    c53eA06.A2R(c6vh.A05);
                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                        c53eA06.A0D();
                    }
                    lithoView.A10(c53eA06.A00);
                    lithoView.setVisibility(0);
                    c6vh.A08.DIO();
                    return;
                }
                C24750yX.A0O("customThemeBackgroundImageViewStub");
                throw C0RU.createAndThrow();
            }
            return;
        }
        if (!(this instanceof C6VM)) {
            if (this instanceof C6V9) {
                C6V9 c6v9 = (C6V9) this;
                C24750yX.A0G(c60u, 0);
                if (C6V9.A06(c6v9) && c6v9.A09) {
                    c6v9.A0K.Bja();
                    ThreadSummary threadSummary3 = c60u.A03;
                    if (threadSummary3 == null || threadSummary3.A2G) {
                        return;
                    }
                    c6v9.A09 = false;
                    return;
                }
                return;
            }
            return;
        }
        C6VM c6vm = (C6VM) this;
        C24750yX.A0G(c60u, 0);
        if (c6vm.A01 || (threadKey = c6vm.A00) == null || (threadSummary = c60u.A03) == null || (immutableList = threadSummary.A1B) == null || immutableList.size() != 2) {
            return;
        }
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            if (((ThreadParticipant) it.next()).A05.A08 == C1CR.A08) {
                c6vm.A01 = true;
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348209439L)) {
                    C6VM.A00(threadKey, c6vm);
                    return;
                }
                C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                C1IT c1it = (C1IT) c6vm.A02.A00.get();
                c1i7.A03("FBMMessageAdStatusQuery");
                c1i7.A03 = "GraphQL";
                c1i7.A01 = new Runnable() { // from class: X.8jw
                    public static final String __redex_internal_original_name = "AdContextUpdateHandlerImpl$onNewLoaderResult$2";
                    public final /* synthetic */ ThreadKey A00;
                    public final /* synthetic */ C6VM A01;

                    public RunnableC183338jw(ThreadKey threadKey2, C6VM c6vm2) {
                        c6vm = c6vm2;
                        threadKey = threadKey2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C6VM.A00(threadKey, c6vm);
                    }
                };
                c1it.A03(c1i7.A01(), "None");
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0075 A[Catch: Exception -> 0x010b, all -> 0x010d, TryCatch #2 {all -> 0x010d, blocks: (B:119:0x0032, B:121:0x0038, B:123:0x003e, B:125:0x0046, B:127:0x0053, B:129:0x0070, B:146:0x00c6, B:148:0x00cc, B:150:0x00d4, B:151:0x00e4, B:152:0x00f0, B:153:0x00fa, B:132:0x0075, B:134:0x007a, B:136:0x007e, B:138:0x0087, B:140:0x0092, B:142:0x009a, B:145:0x00b6, B:158:0x010c), top: B:217:0x0029, outer: #0, inners: #1 }] */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHH(C60U c60u, ThreadViewParams threadViewParams) {
        ThreadSummary threadSummary;
        MessageSuggestedReply messageSuggestedReply;
        String str;
        boolean z;
        Capabilities capabilities;
        C21070A1c c21070A1c;
        Context context;
        View view;
        MigColorScheme migColorSchemeA0m;
        C194959Hk c194959Hk;
        if (this instanceof C6VO) {
            C24750yX.A0G(c60u, 0);
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onNewLoaderResultWhileVisible");
            try {
                if (C6VQ.A0L(c6vq)) {
                    try {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadview.messageaspagevoiceswitchtoast.MessageAsPageVoiceSwitchToastImplementation", "onNewLoaderResultWhileVisible");
                        try {
                            MessageAsPageVoiceSwitchToastImplementation messageAsPageVoiceSwitchToastImplementation = c6vq.A0R;
                            ThreadSummary threadSummary2 = c60u.A03;
                            if (threadSummary2 != null) {
                                FbUserSession fbUserSession = messageAsPageVoiceSwitchToastImplementation.A03;
                                if (messageAsPageVoiceSwitchToastImplementation.A01 || !threadSummary2.A0i.A1J()) {
                                    z = false;
                                    if (messageAsPageVoiceSwitchToastImplementation.A01 && (capabilities = threadSummary2.A13) != null && capabilities.A00(254)) {
                                        C273418w.A0G(messageAsPageVoiceSwitchToastImplementation.A05);
                                        if (!C113355Tl.A01(threadSummary2)) {
                                            c21070A1c = C21070A1c.A02;
                                            context = messageAsPageVoiceSwitchToastImplementation.A02;
                                            view = messageAsPageVoiceSwitchToastImplementation.A00;
                                            if (view != null) {
                                                migColorSchemeA0m = AbstractC93734aB.A0m(messageAsPageVoiceSwitchToastImplementation.A07.BJM());
                                                C0M4 c0m4 = messageAsPageVoiceSwitchToastImplementation.A06.A00;
                                                String str2 = ((User) c0m4.get()).A0a.displayName;
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                c194959Hk = new C194959Hk(str2, ((User) c0m4.get()).A06(), true, false);
                                                c21070A1c.A00(context, view, messageAsPageVoiceSwitchToastImplementation.A08.BH4(), fbUserSession, c194959Hk, migColorSchemeA0m);
                                                messageAsPageVoiceSwitchToastImplementation.A01 = z;
                                            }
                                            C24750yX.A0O("rootView");
                                            throw C0RU.createAndThrow();
                                        }
                                    }
                                } else {
                                    messageAsPageVoiceSwitchToastImplementation.A05.A00.get();
                                    if (C113355Tl.A01(threadSummary2)) {
                                        ImmutableList immutableList = threadSummary2.A1B;
                                        C24750yX.A0C(immutableList);
                                        ParticipantInfo participantInfo = ((ThreadParticipant) AbstractC12100Xa.A0U(AbstractC68863Dj.A00(immutableList))).A05;
                                        C24750yX.A0C(participantInfo);
                                        String str3 = participantInfo.A0A.A00;
                                        SecretString secretString = participantInfo.A0C;
                                        String str4 = secretString != null ? secretString.A00 : null;
                                        if (str3 != null && str3.length() != 0) {
                                            c21070A1c = C21070A1c.A02;
                                            context = messageAsPageVoiceSwitchToastImplementation.A02;
                                            view = messageAsPageVoiceSwitchToastImplementation.A00;
                                            if (view != null) {
                                                migColorSchemeA0m = AbstractC93734aB.A0m(messageAsPageVoiceSwitchToastImplementation.A07.BJM());
                                                z = true;
                                                c194959Hk = new C194959Hk(str3, str4, false, true);
                                                c21070A1c.A00(context, view, messageAsPageVoiceSwitchToastImplementation.A08.BH4(), fbUserSession, c194959Hk, migColorSchemeA0m);
                                                messageAsPageVoiceSwitchToastImplementation.A01 = z;
                                            }
                                            C24750yX.A0O("rootView");
                                            throw C0RU.createAndThrow();
                                        }
                                    }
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
                return;
            } finally {
                c1ye.A00();
            }
        }
        if (this instanceof C135096Vf) {
            C135096Vf c135096Vf = (C135096Vf) this;
            c135096Vf.A02 = c60u.A03;
            if (c135096Vf.A0B.get() != C02P.A0X || (threadSummary = c135096Vf.A02) == null || (messageSuggestedReply = threadSummary.A0b) == null) {
                return;
            }
            C135106Vg c135106Vg = c135096Vf.A0F;
            c135106Vg.A05 = threadSummary.A0i;
            RelatedPageThreadData relatedPageThreadData = threadSummary.A0s;
            c135106Vg.A09 = relatedPageThreadData != null ? relatedPageThreadData.A04 : null;
            ArrayList arrayList = c135106Vg.A0J;
            arrayList.clear();
            if (!c135106Vg.A0K.contains(messageSuggestedReply) && (str = messageSuggestedReply.A01) != null && str.length() != 0) {
                arrayList.add(messageSuggestedReply);
            }
            C135106Vg.A01(c135106Vg);
            return;
        }
        if (this instanceof C6V0) {
            C6V0 c6v0 = (C6V0) this;
            C24750yX.A0G(c60u, 0);
            ThreadSummary threadSummary3 = c60u.A03;
            User user = (User) c60u.A06.A02("otherUser", null);
            C60Y c60y = c60u.A04;
            C6V3 c6v3 = c6v0.A09;
            Capabilities capabilitiesBIo = c6v0.A04.BIo();
            C24750yX.A0G(c60y, 2);
            C24750yX.A0G(capabilitiesBIo, 3);
            if (c6v3.A0A == null) {
                c6v3.A0A = C18O.A0e();
            }
            c6v3.A01 = threadSummary3;
            c6v3.A08 = user;
            c6v3.A02 = c60y;
            c6v3.A09 = capabilitiesBIo;
            c6v3.A06 = threadViewParams;
            c6v3.A03 = c60u;
            c6v3.A0C = true;
            c6v3.A06();
            if (user != null) {
                C135176Vn c135176VnA00 = C6V0.A00(c6v0);
                FbUserSession fbUserSession2 = c6v0.A01;
                c135176VnA00.A01 = user;
                c135176VnA00.A00 = threadSummary3;
                if (fbUserSession2 != null) {
                    C1CL.A02(fbUserSession2);
                    if (C1CL.A02(fbUserSession2).mIsPageContext) {
                        c135176VnA00.A06(fbUserSession2);
                    }
                }
            }
            C135156Vl c135156VlA02 = C6V0.A02(c6v0);
            ThreadSummary threadSummary4 = c135156VlA02.A03;
            if (threadSummary4 == null || threadSummary3 == null || !C24750yX.areEqual(threadSummary3.A0i, threadSummary4.A0i)) {
                C141526ji c141526jiA01 = null;
                c135156VlA02.A02 = null;
                c135156VlA02.A0N.set(EnumC135166Vm.A04);
                C135156Vl.A02(c135156VlA02, false, false);
                if (threadSummary3 != null) {
                    C141486je c141486je = (C141486je) c135156VlA02.A0M.A00.get();
                    long j2 = threadSummary3.A0i.A04;
                    FbUserSession fbUserSession3 = c135156VlA02.A0C;
                    c135156VlA02.A05 = c141486je.A01(fbUserSession3, j2);
                    c141526jiA01 = ((C141506jg) c135156VlA02.A0J.A00.get()).A01(fbUserSession3, j2);
                } else {
                    c135156VlA02.A05 = null;
                }
                c135156VlA02.A04 = c141526jiA01;
            }
            c135156VlA02.A03 = threadSummary3;
            c135156VlA02.A07 = user;
            C135156Vl.A00(c135156VlA02.A0C, c135156VlA02);
            if (threadSummary3 != null) {
                C6V1 c6v1 = c6v0.A03;
                FbUserSession fbUserSession4 = c6v0.A01;
                C24750yX.A0G(fbUserSession4, 0);
                c6v1.A00 = threadSummary3;
                C6V1.A01(fbUserSession4, c6v1);
            }
            C6V0.A03(c6v0);
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CNh(ThreadKey threadKey) {
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onQuickBannerUpdate");
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CQC(Bundle bundle) {
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onRestoreInstanceState");
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CTS(C5QV c5qv, Message message) {
        if (this instanceof C6UN) {
            C6UN c6un = (C6UN) this;
            if (AbstractC29281Ij.A0A(c6un.A00)) {
                return;
            }
            Object obj = c6un.A05.get();
            FbUserSession fbUserSession = c6un.A02;
            String str = c6un.A00;
            C84803wu c84803wu = new C84803wu() { // from class: X.7H3
            };
            GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "group_commerce_product_item_id"), ((C84783ws) c84803wu).A00, "input");
            C2AA.A02(new O45(obj, 3), C1O9.A02(fbUserSession).A05(new C99824lL(c84803wu), C1081055s.A01), C1E5.A01);
            C35291fi c35291fi = (C35291fi) c6un.A06.get();
            if (C7CW.A00 == null) {
                synchronized (C7CW.class) {
                    if (C7CW.A00 == null) {
                        C7CW.A00 = new C7CW(c35291fi);
                    }
                }
            }
            C7CW c7cw = C7CW.A00;
            C45075LNs c45075LNs = new C45075LNs("p2p_c2c_platform_context_created");
            c45075LNs.A0E("pigeon_reserved_keyword_module", "p2p_group_commerce_send");
            c45075LNs.A0E("group_commerce_sell_options_id", c6un.A00);
            c7cw.A03(c45075LNs);
            c6un.A00 = null;
            return;
        }
        if (this instanceof C6VL) {
            ((C6VL) this).A02.Crw();
            return;
        }
        if (this instanceof C6V9) {
            C6V9 c6v9 = (C6V9) this;
            if (C6V9.A06(c6v9)) {
                AppBarLayout appBarLayout = c6v9.A06;
                if (appBarLayout != null) {
                    appBarLayout.A03 = 14;
                    appBarLayout.requestLayout();
                }
                C135536Wz c135536WzA00 = C6V9.A00(c6v9);
                if (c135536WzA00 != null) {
                    C3JC c3jc = c135536WzA00.A0D;
                    if (c3jc != null) {
                        C34231dc c34231dc = c3jc.A00;
                        C6SR c6sr = c34231dc.A0b;
                        if (c6sr != null) {
                            c6sr.A1Z();
                        }
                        C7BL c7bl = c34231dc.A0a;
                        if (c7bl != null) {
                            c7bl.A05(false);
                        }
                        C135536Wz c135536Wz = c34231dc.A0N;
                        if (c135536Wz != null) {
                            c135536Wz.A0D = null;
                        }
                    }
                    c6v9.A09 = true;
                }
            }
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZb(ThreadKey threadKey) {
        C0X0 childFragmentManager;
        String strA00;
        C0X0 childFragmentManager2;
        String str;
        C09Z c09z;
        if (this instanceof C134826Ue) {
            C134826Ue c134826Ue = (C134826Ue) this;
            MessageReactionsOverlayFragment messageReactionsOverlayFragment = c134826Ue.A01;
            if (messageReactionsOverlayFragment == null || !messageReactionsOverlayFragment.A1M()) {
                return;
            }
            MessageReactionsOverlayFragment messageReactionsOverlayFragment2 = c134826Ue.A01;
            if (messageReactionsOverlayFragment2 != null) {
                messageReactionsOverlayFragment2.A10();
            }
            c134826Ue.A01 = null;
            return;
        }
        if (this instanceof C135096Vf) {
            C135096Vf c135096Vf = (C135096Vf) this;
            c135096Vf.A0F.A04();
            c135096Vf.A08 = false;
            FbUserSession fbUserSession = c135096Vf.A09;
            C137496cN c137496cN = ((C137456cJ) C1C7.A04(fbUserSession, 69131)).A0B.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137496cN.A0A;
            c1ye.A05("messaging.composer.quickreply.quickreplydataloader.QuickReplyDataLoaderInterfaceSpec", "onThreadClosed");
            try {
                try {
                    if (C137496cN.A00(c137496cN)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.composer.quickreply.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation", "onThreadClosed");
                        try {
                            AvatarGreetingQuickReplyDataLoaderImplementation avatarGreetingQuickReplyDataLoaderImplementation = c137496cN.A01;
                            avatarGreetingQuickReplyDataLoaderImplementation.A00 = null;
                            InterfaceC880948m interfaceC880948m = avatarGreetingQuickReplyDataLoaderImplementation.A01;
                            if (interfaceC880948m != null) {
                                interfaceC880948m.ADv(null);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (C137496cN.A02(c137496cN)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.composer.quickreply.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation", "onThreadClosed");
                        C183658kb c183658kb = (C183658kb) C273418w.A0D(c137496cN.A03.A03);
                        c183658kb.A01.set(null);
                        c183658kb.A00.set(null);
                    }
                    c1ye.A00();
                    if (((C181618gk) c135096Vf.A0A.get()).A01(fbUserSession)) {
                        ((C27074CoR) C1C7.A04(fbUserSession, 83281)).A00 = new AtomicReference(null);
                        return;
                    }
                    return;
                } finally {
                    C18P.A18(c1ye);
                }
            } catch (Throwable th) {
                c1ye.A00();
                throw th;
            }
        }
        if (!(this instanceof C6UF)) {
            if (this instanceof C6UA) {
                childFragmentManager2 = ((C6UA) this).A0D.getChildFragmentManager();
                str = "media_view_fragment";
            } else if (this instanceof C6VN) {
                childFragmentManager2 = ((C6VN) this).A03.getChildFragmentManager();
                str = "ephemeral_media_viewer_fragment";
            } else {
                if (this instanceof C6V8) {
                    C6V8 c6v8 = (C6V8) this;
                    c6v8.A01.get();
                    C0X0 c0x0BH4 = c6v8.A00.BH4();
                    C09Z c09z2 = (C09Z) c0x0BH4.A0a("message_link_menu_dialog");
                    if (c09z2 != null) {
                        c09z2.A10();
                    }
                    C09Z c09z3 = (C09Z) c0x0BH4.A0a("message_mention_menu_dialog");
                    c09z = c09z3;
                    if (c09z3 == null) {
                        return;
                    }
                    c09z.A10();
                    return;
                }
                if (this instanceof C6V0) {
                    C6V0 c6v0 = (C6V0) this;
                    C24750yX.A0G(threadKey, 0);
                    C6V3 c6v3 = c6v0.A09;
                    if (((EDI) c6v3).A00 != null) {
                        C43961wV c43961wV = ((C135626Xn) c6v3.A04()).A00;
                        if (c43961wV == null) {
                            C24750yX.A0O("cardViewHolder");
                            throw C0RU.createAndThrow();
                        }
                        ((LithoView) c43961wV.A01()).A11(null);
                    }
                    C135156Vl c135156VlA02 = C6V0.A02(c6v0);
                    if (C18N.A1X(C1CO.A08(), 2342165281348537124L)) {
                        c135156VlA02.A03 = null;
                        c135156VlA02.A07 = null;
                        c135156VlA02.A02 = null;
                        c135156VlA02.A09 = false;
                        c135156VlA02.A0P = false;
                        return;
                    }
                    return;
                }
                if (this instanceof C6UJ) {
                    childFragmentManager2 = ((C6UJ) this).A08.getChildFragmentManager();
                    str = "m4_thread_customization_picker";
                } else {
                    if (this instanceof C6UM) {
                        C6UM c6um = (C6UM) this;
                        SetNicknameDialogFragment setNicknameDialogFragment = c6um.A00;
                        if (setNicknameDialogFragment != null) {
                            setNicknameDialogFragment.A10();
                            c6um.A00 = null;
                            return;
                        }
                        return;
                    }
                    if (this instanceof C6V9) {
                        C6V9 c6v9 = (C6V9) this;
                        if (C6V9.A06(c6v9)) {
                            c6v9.A01 = 0;
                            c6v9.A00 = 0.0d;
                            c6v9.A07();
                            C6V9.A01(c6v9);
                            c6v9.A09 = false;
                            FbUserSession fbUserSession2 = c6v9.A0B;
                            if (fbUserSession2 != null) {
                                boolean zA0C = c6v9.A0H.A0C(fbUserSession2);
                                C6VF c6vf = c6v9.A0F;
                                if (zA0C) {
                                    c6vf.A02();
                                    return;
                                } else {
                                    c6vf.A08(C0RG.A00);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (!(this instanceof C6UI)) {
                        return;
                    }
                    childFragmentManager = ((C6UI) this).A00.getChildFragmentManager();
                    strA00 = "BlockUserFragment";
                }
            }
            AbstractC48312Ay abstractC48312Ay = (AbstractC48312Ay) childFragmentManager2.A0a(str);
            if (abstractC48312Ay != null) {
                boolean zA1M = abstractC48312Ay.A1M();
                c09z = abstractC48312Ay;
                if (!zA1M) {
                    return;
                }
                c09z.A10();
                return;
            }
            return;
        }
        childFragmentManager = ((C6UF) this).A0D.getChildFragmentManager();
        strA00 = ECE.A00(176);
        C09Z c09z4 = (C09Z) childFragmentManager.A0a(strA00);
        if (c09z4 != null) {
            c09z4.A0z();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZi(ThreadKey threadKey) {
        if (this instanceof C134686Tq) {
            C24750yX.A0G(threadKey, 0);
            ((C134686Tq) this).A01 = threadKey;
            return;
        }
        if (!(this instanceof C6VO)) {
            if (this instanceof C135096Vf) {
                C135096Vf c135096Vf = (C135096Vf) this;
                c135096Vf.A01 = threadKey;
                c135096Vf.A08 = false;
                return;
            } else {
                if (this instanceof C6VM) {
                    C6VM c6vm = (C6VM) this;
                    C24750yX.A0G(threadKey, 0);
                    c6vm.A00 = threadKey;
                    c6vm.A01 = false;
                    return;
                }
                return;
            }
        }
        C24750yX.A0G(threadKey, 0);
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onThreadKeySet");
        try {
            if (C6VQ.A0O(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation", "onThreadKeySet");
                try {
                    try {
                        LifecycleBugReporterImplementation lifecycleBugReporterImplementation = c6vq.A0V;
                        StringBuilder sb = new StringBuilder();
                        sb.append("ThreadKey Set: ");
                        sb.append(threadKey);
                        LifecycleBugReporterImplementation.A00(lifecycleBugReporterImplementation, sb.toString());
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (C6VQ.A0M(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.banner.lifecycle.ThreadViewBannerViewController", "onThreadKeySet");
                ThreadViewBannerViewController threadViewBannerViewController = c6vq.A0T;
                if (!threadKey.equals(threadViewBannerViewController.A00)) {
                    threadViewBannerViewController.A00 = threadKey;
                    C6Y2 c6y2 = threadViewBannerViewController.A02;
                    if (c6y2 != null) {
                        c6y2.A00 = null;
                        C6Y2.A01(c6y2);
                    }
                    threadViewBannerViewController.A01 = null;
                }
                long j2 = c1ye.A00;
                if (Systrace.A0F(j2)) {
                    C0CT.A00(j2, 820237276);
                }
            }
            if (C6VQ.A0N(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.threadview.community.joinchannel.CommunityChannelJoinNavigationThreadViewLifecycle", "onThreadKeySet");
                c6vq.A0U.A00 = ThreadKey.A0a(threadKey);
                long j3 = c1ye.A00;
                if (Systrace.A0F(j3)) {
                    C0CT.A00(j3, 820237276);
                }
            }
            if (C6VQ.A0D(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.polling.core.threadviewquickpromotion.PollCreationThreadViewQuickPromotionImplementation", "onThreadKeySet");
                c6vq.A0O.A00 = threadKey;
                long j4 = c1ye.A00;
                if (Systrace.A0F(j4)) {
                    C0CT.A00(j4, 820237276);
                }
            }
            if (C6VQ.A0K(c6vq)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.publicchats.polls.pollsdiscoverabilitynuxlauncher.PollDiscoverabilityNuxLauncherImplementation", "onThreadKeySet");
                c6vq.A0Q.A00 = threadKey;
                long j5 = c1ye.A00;
                if (Systrace.A0F(j5)) {
                    C0CT.A00(j5, 820237276);
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00bb A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #1 {all -> 0x0150, blocks: (B:94:0x001d, B:96:0x0022, B:129:0x00b2, B:126:0x00a5, B:162:0x014c, B:163:0x014f, B:130:0x00b5, B:132:0x00bb, B:155:0x013a, B:159:0x0141, B:133:0x00c4, B:135:0x00ce, B:136:0x00d0, B:138:0x00d6, B:140:0x00f2, B:142:0x0102, B:144:0x0106, B:146:0x010c, B:147:0x0112, B:149:0x0118, B:151:0x0120, B:152:0x0126, B:153:0x0135, B:154:0x0139, B:157:0x013f, B:97:0x002e, B:99:0x0036, B:115:0x0079, B:116:0x0094, B:114:0x0076, B:100:0x003b, B:102:0x0041, B:104:0x0045, B:105:0x004a, B:111:0x006d, B:108:0x0050, B:110:0x006a, B:120:0x009a, B:121:0x009d, B:123:0x009f, B:124:0x00a3), top: B:170:0x001d, inners: #0, #4 }] */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZj(ThreadKey threadKey) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Long lValueOf;
        ThreadKey threadKey2;
        String strA0g;
        if (this instanceof C6VO) {
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onThreadLeft");
            try {
                if (c6vq.A0k != null) {
                    if (c6vq.A0k != C1Y5.A03) {
                    }
                    return;
                }
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A02("messaging.communitymessaging.threadleavesurvey.implementation.CommunityChannelLeaveSurveyImplementation");
                    try {
                        Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.communitymessaging.plugins.threadleavesurvey.CommunitymessagingThreadleavesurveyKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC155337Ng.A00;
                            if (i3 != i2 || (bool = AbstractC155337Ng.A01) == null) {
                                if (AbstractC155337Ng.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A03("messaging.communitymessaging.threadleavesurvey.CommunitymessagingThreadleavesurveyKillSwitch");
                                    try {
                                        try {
                                            AbstractC155337Ng.A01 = C18P.A0b(C1CO.A08(), 36318797505837658L);
                                            AbstractC155337Ng.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = AbstractC155337Ng.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        if (zBooleanValue) {
                            FbUserSession fbUserSession = c6vq.A1U;
                            Context context = c6vq.A1S;
                            InterfaceC1519378y interfaceC1519378y = c6vq.A1f;
                            AbstractC93764aE.A0j(1, fbUserSession, context, interfaceC1519378y);
                            CommunityChannelLeaveSurveyImplementation communityChannelLeaveSurveyImplementation = new CommunityChannelLeaveSurveyImplementation();
                            communityChannelLeaveSurveyImplementation.A01 = fbUserSession;
                            communityChannelLeaveSurveyImplementation.A00 = context;
                            communityChannelLeaveSurveyImplementation.A02 = interfaceC1519378y;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c6vq.A0A = communityChannelLeaveSurveyImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6vq.A0k = obj;
                        C18P.A17(c1ye);
                        if (c6vq.A0k != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadleavesurvey.implementation.CommunityChannelLeaveSurveyImplementation", "onThreadLeft");
                            try {
                                try {
                                    CommunityChannelLeaveSurveyImplementation communityChannelLeaveSurveyImplementation2 = c6vq.A0A;
                                    InterfaceC1519378y interfaceC1519378y2 = communityChannelLeaveSurveyImplementation2.A02;
                                    ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y2);
                                    if (ThreadKey.A0a(threadSummaryA00 != null ? threadSummaryA00.A0i : null)) {
                                        C21L c21l = (C21L) C272118f.A01(65995);
                                        KH0 kh0 = (KH0) AbstractC272018e.A05(115196);
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        ThreadKey threadKeyBIw = interfaceC1519378y2.BIw();
                                        if (threadKeyBIw == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        mapA0w.put("thread_id", C18O.A0g(threadKeyBIw));
                                        ThreadSummary threadSummaryA002 = InterfaceC1519378y.A00(interfaceC1519378y2);
                                        if (threadSummaryA002 != null && (threadKey2 = threadSummaryA002.A0g) != null && (strA0g = C18O.A0g(threadKey2)) != null) {
                                            mapA0w.put("community_id", strA0g);
                                        }
                                        ThreadSummary threadSummaryA003 = InterfaceC1519378y.A00(interfaceC1519378y2);
                                        if (threadSummaryA003 != null && (lValueOf = Long.valueOf(threadSummaryA003.A06)) != null) {
                                            AbstractC93744aC.A1M(lValueOf, "group_id", mapA0w);
                                        }
                                        C32650FTk c32650FTk = new C32650FTk();
                                        c32650FTk.A00 = mapA0w;
                                        c21l.A01(communityChannelLeaveSurveyImplementation2.A00, c32650FTk, kh0, "333635668855744");
                                    }
                                    C18P.A18(c1ye);
                                } catch (Exception e2) {
                                    throw e2;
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
                        return;
                    } catch (Exception e3) {
                        c6vq.A0k = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
                C0CT.A00(j, i);
                throw th;
            } finally {
                c1ye.A00();
            }
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZk(String str) {
        if (this instanceof C6VO) {
            C24750yX.A0G(str, 0);
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onThreadLoadFailed");
            try {
                if (C6VQ.A0B(c6vq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.core.logging.threadview.BusinessInboxThreadViewLoggingImplementation", "onThreadLoadFailed");
                    try {
                        try {
                            BusinessInboxThreadViewLoggingImplementation businessInboxThreadViewLoggingImplementation = c6vq.A0K;
                            FbUserSession fbUserSession = c6vq.A1U;
                            C24750yX.A0G(fbUserSession, 1);
                            C29131Ht c29131Ht = (C29131Ht) C273418w.A0D(businessInboxThreadViewLoggingImplementation.A00);
                            if (c29131Ht.A00 != 0) {
                                ((UserFlowLogger) c29131Ht.A03.get()).flowEndFail(c29131Ht.A00, "thread_load_failure", str);
                                c29131Ht.A00 = 0L;
                            }
                            C273418w.A0G(businessInboxThreadViewLoggingImplementation.A05);
                            C3MG.A01(fbUserSession, AbstractC93754aD.A0q(C273418w.A0B(businessInboxThreadViewLoggingImplementation.A04), C30721Ph.A02), "thread_load_failure", str);
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                }
                if (C6VQ.A07(c6vq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.lifecycle.threadview.ThreadViewLifecycleObserverImplementation", "onThreadLoadFailed");
                    C0M4 c0m4 = c6vq.A0F.A02.A00;
                    ((C181108fd) c0m4.get()).A03(AbstractC165597oP.A00(493), null);
                    ((C181108fd) c0m4.get()).A05(AbstractC165597oP.A00(494), str);
                    C18P.A18(c1ye);
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZm(ThreadKey threadKey) {
        S3Y s3y;
        C4EB c4eb;
        if (this instanceof C134476Sv) {
            ((C134476Sv) this).A09.Bki(C0RG.A01);
            return;
        }
        if (this instanceof C134696Tr) {
            ((C134696Tr) this).A00 = false;
            return;
        }
        if (this instanceof C6U9) {
            C30454ENx c30454ENx = (C30454ENx) ((C6U9) this).A08.A00.get();
            if (c30454ENx.A00 != null) {
                c30454ENx.AEA();
                return;
            }
            return;
        }
        if (this instanceof C6VO) {
            C6VO c6vo = (C6VO) this;
            C6VQ c6vq = c6vo.A01.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onThreadNoLongerVisible");
            try {
                try {
                    if (C6VQ.A0O(c6vq)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation", "onThreadNoLongerVisible");
                        try {
                            LifecycleBugReporterImplementation lifecycleBugReporterImplementation = c6vq.A0V;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Thread Hidden ");
                            sb.append(threadKey);
                            LifecycleBugReporterImplementation.A00(lifecycleBugReporterImplementation, sb.toString());
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (C6VQ.A0J(c6vq)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.presence.core.threadpresence.trigger.ThreadPresenceTrigger", "onThreadNoLongerVisible");
                        ThreadPresenceTrigger threadPresenceTrigger = c6vq.A0P;
                        ThreadPresenceTrigger.A00(threadPresenceTrigger.A03, threadKey, threadPresenceTrigger, 1);
                        threadPresenceTrigger.A02 = false;
                        threadPresenceTrigger.A01 = false;
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    }
                    if (C6VQ.A0T(c6vq)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("payments.p2m.messenger.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet", "onThreadNoLongerVisible");
                        ThreadViewPaymentNotificationBottomSheet threadViewPaymentNotificationBottomSheet = c6vq.A0c;
                        threadViewPaymentNotificationBottomSheet.A01 = null;
                        if (threadViewPaymentNotificationBottomSheet.A00 != null) {
                            C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(threadViewPaymentNotificationBottomSheet.A03, 16585);
                            AbstractC63362tn abstractC63362tn = threadViewPaymentNotificationBottomSheet.A00;
                            if (abstractC63362tn == null) {
                                C24750yX.A0O("storedProcedureListener");
                                throw C0RU.createAndThrow();
                            }
                            AbstractC45281yp.A01(abstractC63362tn, c4gj);
                        }
                        long j3 = c1ye.A00;
                        if (Systrace.A0F(j3)) {
                            C0CT.A00(j3, 820237276);
                        }
                    }
                    c1ye.A00();
                    c6vo.A02.Cjl(new OnThreadNoLongerVisible(threadKey));
                    return;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        }
        if (this instanceof C135096Vf) {
            ((C135096Vf) this).A07 = false;
            return;
        }
        if (this instanceof C6UC) {
            c4eb = ((C6UC) this).A01;
            if (c4eb == null) {
                return;
            }
        } else {
            if (this instanceof C6UX) {
                C6UX c6ux = (C6UX) this;
                if (c6ux.A00 == -1 || c6ux.A01.getResources().getConfiguration().orientation == c6ux.A00) {
                    ((C82503sC) c6ux.A05.A00.get()).A06();
                    return;
                }
                return;
            }
            if (this instanceof C6V0) {
                C6V0 c6v0 = (C6V0) this;
                C135646Xp c135646XpA01 = C6V0.A01(c6v0);
                c6v0.A09.A07();
                C135156Vl c135156VlA02 = C6V0.A02(c6v0);
                c135156VlA02.A0B = false;
                c135156VlA02.A0N.set(EnumC135166Vm.A04);
                C141496jf c141496jf = c135156VlA02.A05;
                if (c141496jf != null) {
                    c141496jf.A01();
                }
                C141526ji c141526ji = c135156VlA02.A04;
                if (c141526ji != null) {
                    c141526ji.A05(c135156VlA02.A0P);
                }
                Object obj = ((EDI) c135646XpA01).A00;
                if (obj != null) {
                    C0X0 c0x0 = ((C135656Xq) obj).A03;
                    Fragment fragmentA0a = c0x0.A0a("BlockUserFragment");
                    Fragment fragmentA0a2 = c0x0.A0a("ManageMessagesFragment");
                    if (fragmentA0a != null && (fragmentA0a instanceof C09Z)) {
                        ((C09Z) fragmentA0a).A10();
                    }
                    if (fragmentA0a2 != null && (fragmentA0a2 instanceof C09Z)) {
                        ((C09Z) fragmentA0a2).A10();
                    }
                }
                Object obj2 = ((EDI) c6v0.A03).A00;
                if (obj2 != null) {
                    ((C135706Xv) obj2).A00.A03();
                }
                if (!c135646XpA01.A05 || c135646XpA01.A04) {
                    return;
                }
                GDD gdd = (GDD) c6v0.A02.A00.get();
                long j4 = threadKey.A02;
                String str = c135646XpA01.A03;
                String str2 = c135646XpA01.A0I;
                C24750yX.A0G(str, 1);
                C24750yX.A0G(str2, 3);
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) gdd.A00.A00.get()), C1OD.A02, "in_thread_warning_left_thread_while_composer_blocked");
                if (c62112rgA00.isSampled()) {
                    AbstractC93744aC.A1A(c62112rgA00, j4);
                    c62112rgA00.A7f(ECE.A00(417), str);
                    c62112rgA00.A0E("was_shown_report");
                    AbstractC93734aB.A1L(c62112rgA00, str2);
                    c62112rgA00.Beo();
                    return;
                }
                return;
            }
            if (!(this instanceof C6UD)) {
                if (!(this instanceof C134776Tz)) {
                    if (!(this instanceof C134766Ty) || (s3y = ((C134766Ty) this).A01) == null) {
                        return;
                    }
                    s3y.A00();
                    return;
                }
                C134776Tz c134776Tz = (C134776Tz) this;
                C134776Tz.A07(c134776Tz);
                C6U6 c6u6 = c134776Tz.A0U;
                c6u6.A0A.A00.get();
                c6u6.A01();
                ((C181048fV) c6u6.A0H.A00.get()).A05 = false;
                return;
            }
            C6UD c6ud = (C6UD) this;
            C4EB c4eb2 = c6ud.A00;
            if (c4eb2 == null || !c4eb2.BaV()) {
                return;
            }
            c4eb = c6ud.A00;
            C24750yX.A0F(c4eb);
        }
        c4eb.DGl();
    }

    @Override // p000X.InterfaceC165057nG
    public void CZo(ThreadKey threadKey, ThreadViewParams threadViewParams) {
        if (this instanceof C6UF) {
            ((C6UF) this).A06.get();
        } else if (this instanceof C6VM) {
            C24750yX.A0G(threadKey, 0);
            ((C6VM) this).A00 = threadKey;
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZt(ThreadKey threadKey) {
        if (this instanceof C6VO) {
            C24750yX.A0G(threadKey, 0);
            InterfaceC875945w interfaceC875945w = ((C6VO) this).A02;
            OnThreadScrollEnded onThreadScrollEnded = new OnThreadScrollEnded();
            onThreadScrollEnded.A00 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945w.Cjl(onThreadScrollEnded);
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZu(ThreadKey threadKey) {
        if (this instanceof C6VO) {
            C24750yX.A0G(threadKey, 0);
            InterfaceC875945w interfaceC875945w = ((C6VO) this).A02;
            OnThreadScrollMaybeTriggerLoadMessages onThreadScrollMaybeTriggerLoadMessages = new OnThreadScrollMaybeTriggerLoadMessages();
            onThreadScrollMaybeTriggerLoadMessages.A00 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945w.Cjl(onThreadScrollMaybeTriggerLoadMessages);
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void CZv(ThreadKey threadKey) {
        if (this instanceof C6VO) {
            C24750yX.A0G(threadKey, 0);
            InterfaceC875945w interfaceC875945w = ((C6VO) this).A02;
            OnThreadScrollStarted onThreadScrollStarted = new OnThreadScrollStarted();
            onThreadScrollStarted.A00 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945w.Cjl(onThreadScrollStarted);
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void Ca5(InterfaceC187048r6 interfaceC187048r6) {
        if (this instanceof C135096Vf) {
            C135106Vg c135106Vg = ((C135096Vf) this).A0F;
            C24750yX.A0G(interfaceC187048r6, 0);
            if (interfaceC187048r6.B0P() != null) {
                c135106Vg.A07 = interfaceC187048r6.B0P();
                c135106Vg.A0I.A00 = interfaceC187048r6.B0P();
                return;
            }
            return;
        }
        if (this instanceof C6V0) {
            C6V0 c6v0 = (C6V0) this;
            C24750yX.A0G(interfaceC187048r6, 0);
            C6V3 c6v3 = c6v0.A09;
            if (!interfaceC187048r6.equals(c6v3.A00)) {
                c6v3.A00 = interfaceC187048r6;
                C6V3.A00(c6v3);
            }
            C6V1 c6v1 = c6v0.A03;
            FbUserSession fbUserSession = c6v0.A01;
            C24750yX.A0G(fbUserSession, 0);
            c6v1.A01 = interfaceC187048r6.B0P();
            C6V1.A01(fbUserSession, c6v1);
            C135646Xp c135646XpA01 = C6V0.A01(c6v0);
            if (interfaceC187048r6.B0P() != null) {
                c135646XpA01.A01 = interfaceC187048r6.B0P();
            }
            C135646Xp.A02(c135646XpA01);
            C135156Vl c135156VlA02 = C6V0.A02(c6v0);
            MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
            C24750yX.A0C(migColorSchemeB0P);
            boolean z = c135156VlA02.A06 == migColorSchemeB0P;
            FbUserSession fbUserSession2 = c135156VlA02.A0C;
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348537124L) || !z) {
                c135156VlA02.A06 = migColorSchemeB0P;
                C135156Vl.A00(fbUserSession2, c135156VlA02);
            }
            C135176Vn c135176VnA00 = C6V0.A00(c6v0);
            if (interfaceC187048r6.B0P() != null) {
                c135176VnA00.A06(fbUserSession);
            }
            C6V0.A03(c6v0);
            return;
        }
        if (!(this instanceof C6VO)) {
            if (this instanceof C6VH) {
                C24750yX.A0G(interfaceC187048r6, 0);
                ((C6VH) this).A04.setColor(interfaceC187048r6.BJE());
                return;
            } else {
                if (this instanceof C6V9) {
                    C6V9 c6v9 = (C6V9) this;
                    C24750yX.A0G(interfaceC187048r6, 0);
                    if (C6V9.A06(c6v9)) {
                        c6v9.A04 = interfaceC187048r6;
                        if (c6v9.A07) {
                            C6V9.A03(c6v9);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        C24750yX.A0G(interfaceC187048r6, 0);
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onThreadViewThemeChanged");
        try {
            try {
                if (C6VQ.A0M(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.banner.lifecycle.ThreadViewBannerViewController", "onThreadViewThemeChanged");
                    try {
                        C6Y2 c6y2 = c6vq.A0T.A02;
                        if (c6y2 != null) {
                            ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
                            MigColorScheme migColorSchemeB0P2 = interfaceC187048r6.B0P();
                            C24750yX.A0C(migColorSchemeB0P2);
                            C24750yX.A0G(threadThemeInfoBIk, 0);
                            if (!C24750yX.areEqual(c6y2.A04, threadThemeInfoBIk) || !C24750yX.areEqual(c6y2.A02, migColorSchemeB0P2)) {
                                c6y2.A04 = threadThemeInfoBIk;
                                c6y2.A02 = migColorSchemeB0P2;
                                C0K4 c0k4 = c6y2.A09;
                                ((C6Y4) c0k4.getValue()).A01 = migColorSchemeB0P2;
                                c6y2.A03 = C6Y5.A00(c6y2.A07, (C6Y4) c0k4.getValue(), migColorSchemeB0P2, threadThemeInfoBIk);
                                C6Y2.A01(c6y2);
                            }
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A0P(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.gesturedetector.lifecycle.SystemGestureDetectorLifecycle", "onThreadViewThemeChanged");
                    View view = c6vq.A0W.A00;
                    if (view == null) {
                        C24750yX.A0O("gestureSpacerView");
                        throw C0RU.createAndThrow();
                    }
                    view.setBackground(new ColorDrawable(interfaceC187048r6.AfR()));
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x01fe A[Catch: Exception -> 0x02d7, all -> 0x02d9, TryCatch #2 {Exception -> 0x02d7, blocks: (B:245:0x01c7, B:247:0x01d3, B:249:0x01d9, B:251:0x01f0, B:253:0x01f6, B:254:0x01f8, B:256:0x01fe, B:258:0x0204, B:260:0x020a, B:262:0x0210, B:265:0x0219, B:267:0x0223, B:269:0x0229, B:271:0x023c, B:272:0x0261, B:274:0x0269, B:275:0x027a, B:293:0x02c6, B:294:0x02d0, B:278:0x028b, B:280:0x029b, B:281:0x029f, B:282:0x02a3, B:283:0x02a7, B:285:0x02ad, B:287:0x02b9, B:289:0x02bd), top: B:311:0x01c7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x023c A[Catch: Exception -> 0x02d7, all -> 0x02d9, TryCatch #2 {Exception -> 0x02d7, blocks: (B:245:0x01c7, B:247:0x01d3, B:249:0x01d9, B:251:0x01f0, B:253:0x01f6, B:254:0x01f8, B:256:0x01fe, B:258:0x0204, B:260:0x020a, B:262:0x0210, B:265:0x0219, B:267:0x0223, B:269:0x0229, B:271:0x023c, B:272:0x0261, B:274:0x0269, B:275:0x027a, B:293:0x02c6, B:294:0x02d0, B:278:0x028b, B:280:0x029b, B:281:0x029f, B:282:0x02a3, B:283:0x02a7, B:285:0x02ad, B:287:0x02b9, B:289:0x02bd), top: B:311:0x01c7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0269 A[Catch: Exception -> 0x02d7, all -> 0x02d9, TryCatch #2 {Exception -> 0x02d7, blocks: (B:245:0x01c7, B:247:0x01d3, B:249:0x01d9, B:251:0x01f0, B:253:0x01f6, B:254:0x01f8, B:256:0x01fe, B:258:0x0204, B:260:0x020a, B:262:0x0210, B:265:0x0219, B:267:0x0223, B:269:0x0229, B:271:0x023c, B:272:0x0261, B:274:0x0269, B:275:0x027a, B:293:0x02c6, B:294:0x02d0, B:278:0x028b, B:280:0x029b, B:281:0x029f, B:282:0x02a3, B:283:0x02a7, B:285:0x02ad, B:287:0x02b9, B:289:0x02bd), top: B:311:0x01c7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x028b A[Catch: Exception -> 0x02d7, all -> 0x02d9, TryCatch #2 {Exception -> 0x02d7, blocks: (B:245:0x01c7, B:247:0x01d3, B:249:0x01d9, B:251:0x01f0, B:253:0x01f6, B:254:0x01f8, B:256:0x01fe, B:258:0x0204, B:260:0x020a, B:262:0x0210, B:265:0x0219, B:267:0x0223, B:269:0x0229, B:271:0x023c, B:272:0x0261, B:274:0x0269, B:275:0x027a, B:293:0x02c6, B:294:0x02d0, B:278:0x028b, B:280:0x029b, B:281:0x029f, B:282:0x02a3, B:283:0x02a7, B:285:0x02ad, B:287:0x02b9, B:289:0x02bd), top: B:311:0x01c7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x029b A[Catch: Exception -> 0x02d7, all -> 0x02d9, TryCatch #2 {Exception -> 0x02d7, blocks: (B:245:0x01c7, B:247:0x01d3, B:249:0x01d9, B:251:0x01f0, B:253:0x01f6, B:254:0x01f8, B:256:0x01fe, B:258:0x0204, B:260:0x020a, B:262:0x0210, B:265:0x0219, B:267:0x0223, B:269:0x0229, B:271:0x023c, B:272:0x0261, B:274:0x0269, B:275:0x027a, B:293:0x02c6, B:294:0x02d0, B:278:0x028b, B:280:0x029b, B:281:0x029f, B:282:0x02a3, B:283:0x02a7, B:285:0x02ad, B:287:0x02b9, B:289:0x02bd), top: B:311:0x01c7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x029f A[Catch: Exception -> 0x02d7, all -> 0x02d9, TryCatch #2 {Exception -> 0x02d7, blocks: (B:245:0x01c7, B:247:0x01d3, B:249:0x01d9, B:251:0x01f0, B:253:0x01f6, B:254:0x01f8, B:256:0x01fe, B:258:0x0204, B:260:0x020a, B:262:0x0210, B:265:0x0219, B:267:0x0223, B:269:0x0229, B:271:0x023c, B:272:0x0261, B:274:0x0269, B:275:0x027a, B:293:0x02c6, B:294:0x02d0, B:278:0x028b, B:280:0x029b, B:281:0x029f, B:282:0x02a3, B:283:0x02a7, B:285:0x02ad, B:287:0x02b9, B:289:0x02bd), top: B:311:0x01c7, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x02c4  */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Ca8(ThreadKey threadKey) {
        C4EB c4ebA02;
        long j;
        boolean zA0F;
        EnumC198489Zf enumC198489Zf;
        ThreadKey threadKey2;
        String str;
        List listA00;
        Long lValueOf;
        Object a11;
        A11 a112;
        ThreadSummary threadSummary;
        C43961wV c43961wV;
        if (this instanceof C134476Sv) {
            ((C134476Sv) this).A09.Bki(C0RG.A00);
            return;
        }
        if (this instanceof C134696Tr) {
            ((C134696Tr) this).A00 = true;
            return;
        }
        if (this instanceof C135096Vf) {
            C135096Vf c135096Vf = (C135096Vf) this;
            c135096Vf.A01 = threadKey;
            c135096Vf.A07 = true;
            C135106Vg c135106Vg = c135096Vf.A0F;
            ArrayList arrayList = c135106Vg.A0J;
            if (!(!arrayList.isEmpty()) || c135096Vf.A01 == null) {
                return;
            }
            ThreadSummary threadSummary2 = c135096Vf.A02;
            if (threadSummary2 != null && C2P5.A0G(threadSummary2) && (c43961wV = c135096Vf.A03) != null) {
                c43961wV.A03();
                return;
            }
            if (c135096Vf.A0B.get() != C02P.A0X || (threadSummary = c135096Vf.A02) == null || threadSummary.A0b == null) {
                return;
            }
            ThreadKey threadKey3 = c135096Vf.A01;
            C24750yX.A0G(threadKey3, 0);
            ThreadKey threadKey4 = c135106Vg.A05;
            if (threadKey4 != null && !threadKey4.equals(threadKey3)) {
                c135106Vg.A04();
            }
            if (c135106Vg.A05 == null) {
                arrayList.clear();
                c135106Vg.A05 = threadKey3;
                C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(c135106Vg.A0H)).A02(threadKey3);
                c113085RyA02.A01 = CallerContext.A06(C135106Vg.class);
                C4E6 c4e6A03 = C4E6.A03(c113085RyA02.A00());
                C24750yX.A0C(c4e6A03);
                C1E6.A0D(new KJG(c135106Vg, 4), c4e6A03);
            }
            C135106Vg.A01(c135106Vg);
            return;
        }
        if (this instanceof C6UC) {
            C6UC c6uc = (C6UC) this;
            c4ebA02 = c6uc.A01;
            if (c4ebA02 == null) {
                C1Dq c1Dq = new C1Dq((C4DX) c6uc.A02);
                c1Dq.A05(new C30201ECu(c6uc, 13), "open_page_about_extension");
                c4ebA02 = c1Dq.A02();
                c6uc.A01 = c4ebA02;
            }
        } else {
            if (this instanceof C6V0) {
                C6V0 c6v0 = (C6V0) this;
                C6V0.A02(c6v0).A0B = true;
                C6V3 c6v3 = c6v0.A09;
                c6v3.A0A = AbstractC066106z.A00().toString();
                C182128hb c182128hb = c6v3.A07;
                if (c182128hb != null) {
                    C182118ha c182118ha = c182128hb.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c182118ha.A1H;
                    c1ye.A05("messaging.threadview.hintcard.HintCardInterfaceSpec", "markHintCardSeen");
                    String strA0g = null;
                    try {
                        if (C182118ha.A0E(c182118ha)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04(AbstractC165597oP.A00(611), "markHintCardSeen");
                            try {
                                try {
                                    FbUserSession fbUserSession = c182118ha.A1D;
                                    C24750yX.A0G(fbUserSession, 0);
                                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                                    C28051Cd c28051Cd = C1DM.A4D;
                                    C28051Cd c28051CdA0K = C18O.A0K(C1DM.A0b, ((FbUserSessionImpl) fbUserSession).A02);
                                    C18O.A1H(fbSharedPreferencesA0W.edit(), c28051CdA0K, fbSharedPreferencesA0W.Atr(c28051CdA0K, 0));
                                    C18P.A18(c1ye);
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } else if (C182118ha.A0F(c182118ha)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04(AbstractC165597oP.A00(614), "markHintCardSeen");
                            try {
                                try {
                                    ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation = c182118ha.A0Q;
                                    EnumC79923nS enumC79923nS = EnumC79923nS.A04;
                                    List listA002 = ReadOnlyFeatureLimitHintCardImplementation.A00(readOnlyFeatureLimitHintCardImplementation, enumC79923nS);
                                    if ((listA002 instanceof Collection) && listA002.isEmpty()) {
                                        C0M4 c0m4 = readOnlyFeatureLimitHintCardImplementation.A06.A00;
                                        C4IH c4ih = (C4IH) c0m4.get();
                                        ThreadSummary threadSummary3 = readOnlyFeatureLimitHintCardImplementation.A0A;
                                        Integer numA02 = C5T5.A02(threadSummary3);
                                        C24750yX.A0G(numA02, 1);
                                        if (numA02 == C0RG.A00) {
                                            threadKey2 = readOnlyFeatureLimitHintCardImplementation.A0A.A0i;
                                            if (threadKey2 == null) {
                                            }
                                        }
                                    } else {
                                        Iterator it = listA002.iterator();
                                        while (it.hasNext()) {
                                            C21j c21j = ((C51012Nm) it.next()).A04;
                                            if (c21j == C21j.A03 || c21j == C21j.A04) {
                                                enumC198489Zf = EnumC198489Zf.A01;
                                                break;
                                            }
                                        }
                                        C0M4 c0m42 = readOnlyFeatureLimitHintCardImplementation.A06.A00;
                                        C4IH c4ih2 = (C4IH) c0m42.get();
                                        ThreadSummary threadSummary32 = readOnlyFeatureLimitHintCardImplementation.A0A;
                                        Integer numA022 = C5T5.A02(threadSummary32);
                                        C24750yX.A0G(numA022, 1);
                                        enumC198489Zf = (numA022 == C0RG.A00 || !C4IH.A01(c4ih2)) ? !((C4IH) c0m42.get()).A04(C5T5.A02(threadSummary32)) ? EnumC198489Zf.A04 : EnumC198489Zf.A02 : EnumC198489Zf.A03;
                                        threadKey2 = readOnlyFeatureLimitHintCardImplementation.A0A.A0i;
                                        if (threadKey2 == null) {
                                            str = "messenger_direct_thread_details";
                                            listA00 = ReadOnlyFeatureLimitHintCardImplementation.A00(readOnlyFeatureLimitHintCardImplementation, enumC79923nS);
                                            if (!ReadOnlyFeatureLimitHintCardImplementation.A03(listA00) && !ReadOnlyFeatureLimitHintCardImplementation.A02(readOnlyFeatureLimitHintCardImplementation, listA00)) {
                                                C207469sz c207469sz = (C207469sz) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A05);
                                                String str2 = readOnlyFeatureLimitHintCardImplementation.A0B;
                                                Map map = c207469sz.A02;
                                                a11 = map.get(str2);
                                                if (a11 == null) {
                                                    a11 = new A11(c207469sz, new UserFlowConfig("thread_view", false), str2, AbstractC93744aC.A0O(c207469sz.A01).generateNewFlowId(410337274));
                                                    map.put(str2, a11);
                                                }
                                                a112 = (A11) a11;
                                                if (A11.A00(a112)) {
                                                    a112.A00 = true;
                                                    AbstractC93744aC.A0O(a112.A04.A01).flowStartIfNotOngoing(a112.A01, a112.A02);
                                                }
                                            }
                                            A0U a0u = (A0U) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A02);
                                            if (threadKey2 == null) {
                                                lValueOf = Long.valueOf(threadKey2.A02);
                                                strA0g = C18O.A0g(threadKey2);
                                            } else {
                                                lValueOf = null;
                                            }
                                            A0U.A00(enumC198489Zf, a0u, lValueOf, strA0g, str, 1);
                                            C18P.A18(c1ye);
                                        } else {
                                            if (threadKey2.A1L() || threadKey2.A1P()) {
                                                str = "messenger_group_thread_details";
                                            } else if (threadKey2.A1H() || threadKey2.A18()) {
                                                str = "messenger_public_cm_chat";
                                            }
                                            listA00 = ReadOnlyFeatureLimitHintCardImplementation.A00(readOnlyFeatureLimitHintCardImplementation, enumC79923nS);
                                            if (!ReadOnlyFeatureLimitHintCardImplementation.A03(listA00)) {
                                                C207469sz c207469sz2 = (C207469sz) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A05);
                                                String str22 = readOnlyFeatureLimitHintCardImplementation.A0B;
                                                Map map2 = c207469sz2.A02;
                                                a11 = map2.get(str22);
                                                if (a11 == null) {
                                                }
                                                a112 = (A11) a11;
                                                if (A11.A00(a112)) {
                                                }
                                            }
                                            A0U a0u2 = (A0U) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A02);
                                            if (threadKey2 == null) {
                                            }
                                            A0U.A00(enumC198489Zf, a0u2, lValueOf, strA0g, str, 1);
                                            C18P.A18(c1ye);
                                        }
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                c6v3.A0B = AbstractC42681u7.A02(null, null, new C8q5(c6v3, null, 15), c6v3.A0H, 3);
                return;
            }
            if (!(this instanceof C6UD)) {
                if (this instanceof C134776Tz) {
                    ((C181048fV) ((C134776Tz) this).A0U.A0H.A00.get()).A05 = true;
                    return;
                } else {
                    if (this instanceof C6VK) {
                        C6VK c6vk = (C6VK) this;
                        AbstractC29061Hl.A06(c6vk.A00, 66639);
                        ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36593958880610204L);
                        c6vk.A01.DGm(c6vk);
                        return;
                    }
                    return;
                }
            }
            C6UD c6ud = (C6UD) this;
            C4EB c4ebA022 = c6ud.A00;
            if (c4ebA022 == null) {
                C1Dq c1Dq2 = new C1Dq((C4DX) c6ud.A01);
                c1Dq2.A05(new C187628sF(c6ud, 10), "open_game_list_extension");
                c4ebA022 = c1Dq2.A02();
                c6ud.A00 = c4ebA022;
            }
            C24750yX.A0F(c4ebA022);
            if (c4ebA022.BaV()) {
                return;
            }
            c4ebA02 = c6ud.A00;
            C24750yX.A0F(c4ebA02);
        }
        c4ebA02.Cm1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165057nG
    public void CeC(View view) {
        EAJ eaj;
        C6V0 c6v0;
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        boolean zA0F;
        if (this instanceof C134746Tw) {
            view.findViewById(R.id._name_removed__res_0x7f0b10eb);
            return;
        }
        if (!(this instanceof C6VO)) {
            if (this instanceof C135096Vf) {
                C135096Vf c135096Vf = (C135096Vf) this;
                C43961wV c43961wVA00 = C43961wV.A00((ViewStub) view.requireViewById(R.id._name_removed__res_0x7f0b0e17));
                c135096Vf.A03 = c43961wVA00;
                C135106Vg c135106Vg = c135096Vf.A0F;
                c135106Vg.A08 = c43961wVA00;
                c135106Vg.A06 = new C135776Ye(c135096Vf);
                eaj = c135096Vf.A0E;
                c6v0 = c135096Vf;
            } else {
                try {
                    if (this instanceof C6UX) {
                        C6UX c6ux = (C6UX) this;
                        C24750yX.A0G(view, 0);
                        C4MP c4mp = (C4MP) c6ux.A04.A00.get();
                        FbUserSession fbUserSession = c6ux.A02;
                        AbstractC272018e.A0F(c4mp);
                        C135616Xm c135616Xm = new C135616Xm(view, fbUserSession);
                        AbstractC272018e.A0D();
                        c6ux.A09 = c135616Xm;
                        return;
                    }
                    if (!(this instanceof C6V0)) {
                        if (this instanceof C6VH) {
                            C6VH c6vh = (C6VH) this;
                            C24750yX.A0G(view, 0);
                            View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b01e8);
                            if (viewFindViewById == null) {
                                C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.view.ViewStub");
                                throw C0RU.createAndThrow();
                            }
                            C43961wV c43961wVA002 = C43961wV.A00((ViewStub) viewFindViewById);
                            c6vh.A03 = c43961wVA002;
                            c43961wVA002.A02 = new InterfaceC76003eL() { // from class: X.6Xw
                                public C135716Xw() {
                                }

                                @Override // p000X.InterfaceC76003eL
                                public /* bridge */ /* synthetic */ void C98(View view2) {
                                    LithoView lithoView = (LithoView) view2;
                                    C24750yX.A0G(lithoView, 0);
                                    C6VH c6vh2 = c6vh;
                                    c6vh2.A06.A00.get();
                                    c6vh2.A02 = C34911ev.A00(lithoView);
                                    lithoView.A12(new AnonymousClass209(new C41681s6(lithoView.getContext())).A00());
                                }
                            };
                            return;
                        }
                        if (this instanceof C134776Tz) {
                            ((C134776Tz) this).A01 = view;
                            return;
                        }
                        if (this instanceof C134766Ty) {
                            C24750yX.A0G(view, 0);
                            ((C134766Ty) this).A00 = (FrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b0df6);
                            return;
                        } else {
                            if (this instanceof C6V9) {
                                C24750yX.A0G(view, 0);
                                ((C6V9) this).A02 = (FrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b0df6);
                                return;
                            }
                            return;
                        }
                    }
                    C6V0 c6v02 = (C6V0) this;
                    C24750yX.A0G(view, 0);
                    ViewStub viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b09e4);
                    if (viewStub != null) {
                        C135626Xn c135626Xn = (C135626Xn) AbstractC272018e.A05(67521);
                        c135626Xn.A00 = C43961wV.A00(viewStub);
                        ((EDI) c6v02.A09).A00 = c135626Xn;
                    }
                    AbstractC272018e.A05(67511);
                    C135646Xp c135646XpA01 = C6V0.A01(c6v02);
                    Context context = view.getContext();
                    C0X0 childFragmentManager = c6v02.A07.getChildFragmentManager();
                    ViewStub viewStub2 = (ViewStub) view.requireViewById(R.id._name_removed__res_0x7f0b1012);
                    FbUserSession fbUserSession2 = c6v02.A01;
                    C135656Xq c135656Xq = new C135656Xq(context, viewStub2, childFragmentManager, fbUserSession2);
                    ((EDI) c135646XpA01).A00 = c135656Xq;
                    c135656Xq.A00 = c135646XpA01;
                    String str = c135646XpA01.A0I;
                    C24750yX.A0G(str, 0);
                    c135656Xq.A01 = str;
                    AbstractC272018e.A05(82958);
                    C135156Vl c135156VlA02 = C6V0.A02(c6v02);
                    C135676Xs c135676Xs = new C135676Xs(context, childFragmentManager);
                    C24750yX.A0G(c135156VlA02, 0);
                    c135676Xs.A01 = c135156VlA02;
                    ((EDI) c135156VlA02).A00 = c135676Xs;
                    ((C476427v) c135156VlA02.A0G.A00.get()).A01(c135156VlA02);
                    C271918d c271918d = new C271918d(176);
                    C135176Vn c135176VnA00 = C6V0.A00(c6v02);
                    ViewStub viewStub3 = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b1010);
                    if (viewStub3 != null) {
                        C4MP c4mp2 = (C4MP) c271918d.get();
                        Context context2 = c6v02.A05.getContext();
                        AbstractC272018e.A0F(c4mp2);
                        C135686Xt c135686Xt = new C135686Xt(context2, viewStub3, childFragmentManager, fbUserSession2);
                        AbstractC272018e.A0D();
                        ((EDI) c135176VnA00).A00 = c135686Xt;
                        c135686Xt.A00 = c135176VnA00;
                    }
                    ViewStub viewStub4 = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b051b);
                    if (viewStub4 != null) {
                        AbstractC272018e.A05(67369);
                        ((EDI) c6v02.A03).A00 = new C135706Xv(viewStub4, fbUserSession2);
                    }
                    eaj = c6v02.A06;
                    c6v0 = c6v02;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
            c6v0.Ca5(eaj.BJM());
            return;
        }
        C24750yX.A0G(view, 0);
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onViewCreated");
        try {
            try {
                if (C6VQ.A0O(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation", "onViewCreated");
                    try {
                        LifecycleBugReporterImplementation.A00(c6vq.A0V, "UI Created");
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A0M(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.banner.lifecycle.ThreadViewBannerViewController", "onViewCreated");
                    ThreadViewBannerViewController threadViewBannerViewController = c6vq.A0T;
                    C6Y0 c6y0 = (C6Y0) AbstractC272018e.A05(68237);
                    AbstractC272018e.A05(68281);
                    FbUserSession fbUserSession3 = threadViewBannerViewController.A03;
                    C0X0 childFragmentManager2 = threadViewBannerViewController.A07.getChildFragmentManager();
                    InterfaceC187048r6 interfaceC187048r6BJM = threadViewBannerViewController.A06.BJM();
                    C6Y2 c6y2 = new C6Y2(view, childFragmentManager2, fbUserSession3, interfaceC187048r6BJM.B0P(), interfaceC187048r6BJM.BIk());
                    threadViewBannerViewController.A02 = c6y2;
                    c6y2.A01 = new C6YM(threadViewBannerViewController, c6y0);
                    threadViewBannerViewController.A01 = null;
                    ((C135386Wj) threadViewBannerViewController.A04.A00(68280)).A00 = threadViewBannerViewController.A08;
                    c6y0.A00 = (ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b0c80);
                    C40191pC c40191pCAbA = threadViewBannerViewController.A05.AbA();
                    c6y0.A01 = c40191pCAbA;
                    if (c40191pCAbA == null) {
                        C24750yX.A0F(c40191pCAbA);
                    }
                    c40191pCAbA.A08.add(new C44855L8r(c6y0, 0));
                    c6y0.A02 = new C6YN(threadViewBannerViewController);
                    if (zA0F) {
                        C0CT.A00(c1ye.A00, 820237276);
                    }
                }
                if (C6VQ.A0P(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.gesturedetector.lifecycle.SystemGestureDetectorLifecycle", "onViewCreated");
                    SystemGestureDetectorLifecycle systemGestureDetectorLifecycle = c6vq.A0W;
                    View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b162e);
                    if (viewFindViewById2 == null) {
                        C24750yX.A0K(viewFindViewById2, "null cannot be cast to non-null type android.view.ViewStub");
                    } else {
                        systemGestureDetectorLifecycle.A00 = ((ViewStub) viewFindViewById2).inflate();
                        C6YR c6yr = (C6YR) systemGestureDetectorLifecycle.A01.A00.get();
                        View view2 = systemGestureDetectorLifecycle.A00;
                        if (view2 == null) {
                            C24750yX.A0O("gestureSpacerView");
                        } else {
                            c6yr.A02(view2);
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
            try {
                if (C6VQ.A03(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController", "onViewCreated");
                    try {
                        InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController = c6vq.A06;
                        Context context3 = c6vq.A1S;
                        InterfaceC165037nE interfaceC165037nE = c6vq.A1b;
                        AbstractC90674Kz abstractC90674Kz = c6vq.A1W;
                        inThreadContextualSuggestionsLifeCycleController.A03 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b05a5));
                        inThreadContextualSuggestionsLifeCycleController.A01 = interfaceC165037nE;
                        Activity activity = (Activity) AnonymousClass039.A00(context3, Activity.class);
                        Preconditions.checkArgument(activity instanceof LifecycleOwner);
                        Preconditions.checkArgument(activity instanceof ViewModelStoreOwner);
                        inThreadContextualSuggestionsLifeCycleController.A02 = (Q5B) AbstractC93744aC.A0e(abstractC90674Kz, 148048);
                        inThreadContextualSuggestionsLifeCycleController.A03.A02 = new DWA(activity, inThreadContextualSuggestionsLifeCycleController);
                        ((C27360CtO) inThreadContextualSuggestionsLifeCycleController.A07.get()).A00 = inThreadContextualSuggestionsLifeCycleController.A06;
                        C18P.A18(c1ye);
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                if (c6vq.A0m == null) {
                    try {
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.draganddrop.draganddrop.threadviewlifecycle.DragAndDropThreadViewLifecycleImplementation");
                        try {
                            Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.draganddrop.plugins.draganddrop.DraganddropDraganddropKillSwitch");
                            if (boolBZU != null) {
                                zBooleanValue = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                int i3 = C6YT.A00;
                                if (i3 != i2 || (bool = C6YT.A01) == null) {
                                    if (C6YT.A01 == null || i3 != i2) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A03("messaging.draganddrop.draganddrop.DraganddropDraganddropKillSwitch");
                                        try {
                                            try {
                                                C6YT.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316396619050047L));
                                                C6YT.A00 = i2;
                                            } catch (Exception e3) {
                                                throw e3;
                                            }
                                        } finally {
                                            c1ye.A01();
                                        }
                                    }
                                    zBooleanValue = C6YT.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                            if (zBooleanValue) {
                                InterfaceC164467mE interfaceC164467mE = c6vq.A1a;
                                EAJ eaj2 = c6vq.A1c;
                                InterfaceC165037nE interfaceC165037nE2 = c6vq.A1b;
                                c6vq.A0C = new DragAndDropThreadViewLifecycleImplementation(c6vq.A1U, c6vq.A1Y, c6vq.A1Z, interfaceC164467mE, interfaceC165037nE2, eaj2, c6vq.A1f);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c6vq.A0m = obj;
                            long j4 = c1ye.A00;
                            if (Systrace.A0F(j4)) {
                                C0CT.A00(j4, -1763805368);
                            }
                        } catch (Exception e4) {
                            c6vq.A0m = C1Y5.A03;
                            throw e4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c6vq.A0m != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.draganddrop.draganddrop.threadviewlifecycle.DragAndDropThreadViewLifecycleImplementation", "onViewCreated");
                    DragAndDropThreadViewLifecycleImplementation dragAndDropThreadViewLifecycleImplementation = c6vq.A0C;
                    InterfaceC164467mE interfaceC164467mE2 = dragAndDropThreadViewLifecycleImplementation.A03;
                    if (!interfaceC164467mE2.BY9()) {
                        Context context4 = interfaceC164467mE2.getContext();
                        InterfaceC165037nE interfaceC165037nE3 = dragAndDropThreadViewLifecycleImplementation.A04;
                        Fragment fragmentApi = interfaceC165037nE3.Api();
                        View viewFindViewById3 = view.findViewById(R.id._name_removed__res_0x7f0b0716);
                        C24750yX.A0C(viewFindViewById3);
                        String[] strArrA00 = AbstractC105624xc.A00(context4, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                        FbUserSession fbUserSession4 = dragAndDropThreadViewLifecycleImplementation.A00;
                        EAJ eaj3 = dragAndDropThreadViewLifecycleImplementation.A05;
                        viewFindViewById3.setOnDragListener(new C135746Ya(fragmentApi, fbUserSession4, new C6YX(fragmentApi, fbUserSession4, strArrA00), new C6YY(fragmentApi), new C6YW(context4, fbUserSession4, dragAndDropThreadViewLifecycleImplementation.A01, interfaceC165037nE3, dragAndDropThreadViewLifecycleImplementation.A06), new C6YZ(dragAndDropThreadViewLifecycleImplementation.A02), new C6YV(context4, view, fbUserSession4, eaj3), eaj3, strArrA00).A01);
                    }
                    long j5 = c1ye.A00;
                    if (Systrace.A0F(j5)) {
                        C0CT.A00(j5, 820237276);
                    }
                }
                if (C6VQ.A0L(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.publicchats.threadview.messageaspagevoiceswitchtoast.MessageAsPageVoiceSwitchToastImplementation", "onViewCreated");
                    c6vq.A0R.A00 = view;
                    long j6 = c1ye.A00;
                    if (Systrace.A0F(j6)) {
                        C0CT.A00(j6, 820237276);
                    }
                }
            } finally {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                }
                i = 820237276;
                C0CT.A00(j, i);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this instanceof C6UN) {
            C6UN c6un = (C6UN) this;
            if (i == 50 || i == 1000) {
                ((C48388N2b) c6un.A04.get()).A01(intent, c6un.A02, i, i2);
            } else if (i == 1001) {
                ((C48388N2b) c6un.A04.get()).A01(intent, c6un.A02, 1001, i2);
            }
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onAttachFragment(Fragment fragment) {
        if (this instanceof C134826Ue) {
            C134826Ue c134826Ue = (C134826Ue) this;
            C24750yX.A0G(fragment, 0);
            if (fragment instanceof MessageReactionsOverlayFragment) {
                MessageReactionsOverlayFragment messageReactionsOverlayFragment = (MessageReactionsOverlayFragment) fragment;
                c134826Ue.A01 = messageReactionsOverlayFragment;
                messageReactionsOverlayFragment.A03 = c134826Ue.A07.AL4();
                messageReactionsOverlayFragment.A07 = c134826Ue.A00;
                messageReactionsOverlayFragment.A02 = c134826Ue.A09.BJM();
                return;
            }
            return;
        }
        if (this instanceof C6VO) {
            C24750yX.A0G(fragment, 0);
            C6VQ c6vq = ((C6VO) this).A01.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onAttachFragment");
            try {
                if (C6VQ.A0A(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.montage.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation", "onAttachFragment");
                    try {
                        try {
                            CameraThreadViewLifecycleImplementation cameraThreadViewLifecycleImplementation = c6vq.A0I;
                            if (fragment instanceof MontageComposerFragment) {
                                MontageComposerFragment montageComposerFragment = (MontageComposerFragment) fragment;
                                montageComposerFragment.A07 = new ACK(fragment, cameraThreadViewLifecycleImplementation, 1);
                                montageComposerFragment.A05 = new DOR(cameraThreadViewLifecycleImplementation);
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
                return;
            } finally {
                c1ye.A00();
            }
        }
        if (this instanceof C6UF) {
            C6UF c6uf = (C6UF) this;
            if ("manage_message_menu_dialog".equals(fragment.mTag)) {
                ((MenuDialogFragment) fragment).A02 = c6uf.A0B;
                return;
            }
            return;
        }
        if (this instanceof C6UA) {
            C6UA c6ua = (C6UA) this;
            C24750yX.A0G(fragment, 0);
            if (fragment instanceof MediaViewFragment) {
                MediaViewFragment mediaViewFragment = (MediaViewFragment) fragment;
                C1F6 c1f6 = new C1F6();
                c1f6.A07(((AnonymousClass402) C273418w.A0D(c6ua.A06)).A01(InterfaceC1519378y.A00(c6ua.A0E)));
                ImmutableSet immutableSetBuild = c1f6.build();
                C24750yX.A0C(immutableSetBuild);
                mediaViewFragment.A0i = immutableSetBuild;
                mediaViewFragment.A0O = new ACF(c6ua, 1);
                return;
            }
            return;
        }
        if (this instanceof C6VN) {
            C6VN c6vn = (C6VN) this;
            C24750yX.A0G(fragment, 0);
            if (fragment instanceof EphemeralMediaViewerFragment) {
                ((EphemeralMediaViewerFragment) fragment).A00 = new C207119s4(AbstractC29061Hl.A02(c6vn.A00, 66938), c6vn);
                return;
            }
            return;
        }
        if (this instanceof C6UJ) {
            C6UJ c6uj = (C6UJ) this;
            C24750yX.A0G(fragment, 0);
            if (fragment instanceof ThreadCustomizationPickerFragment) {
                ThreadCustomizationPickerFragment threadCustomizationPickerFragment = (ThreadCustomizationPickerFragment) fragment;
                C0X0 childFragmentManager = threadCustomizationPickerFragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                threadCustomizationPickerFragment.A09 = new C27596CyH(fragment, childFragmentManager, threadCustomizationPickerFragment, c6uj);
                threadCustomizationPickerFragment.A06 = new DMF(c6uj);
                return;
            }
            return;
        }
        if (this instanceof C6UM) {
            C6UM c6um = (C6UM) this;
            C24750yX.A0G(fragment, 0);
            if (fragment instanceof SetNicknameDialogFragment) {
                SetNicknameDialogFragment setNicknameDialogFragment = (SetNicknameDialogFragment) fragment;
                c6um.A00 = setNicknameDialogFragment;
                if (setNicknameDialogFragment != null) {
                    setNicknameDialogFragment.A03 = new TAx(c6um);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onCreate(Bundle bundle) {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        if (!(this instanceof C6VO)) {
            if (this instanceof C6UN) {
                ((C6UN) this).A03.Cm1();
                return;
            }
            if (this instanceof C6UK) {
                C6UK c6uk = (C6UK) this;
                c6uk.A02.D4l(new InterfaceC22119Ag1() { // from class: X.6X1
                    public C6X1() {
                    }

                    @Override // p000X.InterfaceC22119Ag1
                    public void C5v() {
                        c6uk.DCX(false);
                    }

                    @Override // p000X.InterfaceC22119Ag1
                    public void CW6() {
                        c6uk.A00 = true;
                    }
                });
                return;
            } else {
                if (this instanceof C6UV) {
                    C6UV c6uv = (C6UV) this;
                    if (c6uv.A00) {
                        throw AnonymousClass001.A0L("Create called twice without destroy. This is an indication of a listener leaking between threadview instances");
                    }
                    c6uv.A00 = true;
                    return;
                }
                return;
            }
        }
        C6VO c6vo = (C6VO) this;
        C6VQ c6vq = c6vo.A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onCreate");
        try {
            try {
                if (C6VQ.A0O(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.debugtools.lifecyclereporter.LifecycleBugReporterImplementation", "onCreate");
                    try {
                        c6vq.A0V.A00 = (C6X4) C272118f.A01(66088);
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A0I(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.powerupsavatar.common.lifecycle.AvatarPowerUpsThreadLifecycle", "onCreate");
                    AbstractC42681u7.A02(null, null, new AvatarKeyframeProvider$prefetch$1((C6X7) C272118f.A01(65813), null), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (c6vq.A0q == null) {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.msys.errorhandler.errorhandler.threadviewerrorhandler.ThreadViewErrorHandlerImplementation");
                    try {
                        try {
                            Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.msys.errorhandler.plugins.errorhandler.MsysErrorhandlerErrorhandlerKillSwitch");
                            if (boolBZU != null) {
                                zA00 = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                zA00 = (AbstractC39541nu.A00 != i2 || (bool = AbstractC39541nu.A01) == null) ? AbstractC39541nu.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                            }
                            if (zA00) {
                                c6vq.A0J = new ThreadViewErrorHandlerImplementation(c6vq.A1S, c6vq.A1T, c6vq.A1U);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c6vq.A0q = obj;
                            long j4 = c1ye.A00;
                            if (Systrace.A0F(j4)) {
                                C0CT.A00(j4, -1763805368);
                            }
                        } catch (Exception e2) {
                            c6vq.A0q = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c6vq.A0q != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.msys.errorhandler.errorhandler.threadviewerrorhandler.ThreadViewErrorHandlerImplementation", "onCreate");
                    ThreadViewErrorHandlerImplementation threadViewErrorHandlerImplementation = c6vq.A0J;
                    C0M4 c0m4 = threadViewErrorHandlerImplementation.A03.A00;
                    c0m4.get();
                    Context context = threadViewErrorHandlerImplementation.A00;
                    FbUserSession fbUserSession = threadViewErrorHandlerImplementation.A02;
                    C37741k8 c37741k8 = new C37741k8(fbUserSession, context);
                    LifecycleOwner lifecycleOwner = threadViewErrorHandlerImplementation.A01;
                    c37741k8.A01(lifecycleOwner, null);
                    c0m4.get();
                    new C37741k8(fbUserSession, context).A00(lifecycleOwner);
                    long j5 = c1ye.A00;
                    if (Systrace.A0F(j5)) {
                        C0CT.A00(j5, 820237276);
                    }
                }
                if (C6VQ.A0T(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("payments.p2m.messenger.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet", "onCreate");
                    ThreadViewPaymentNotificationBottomSheet threadViewPaymentNotificationBottomSheet = c6vq.A0c;
                    threadViewPaymentNotificationBottomSheet.A00 = new EDF(threadViewPaymentNotificationBottomSheet);
                    long j6 = c1ye.A00;
                    if (Systrace.A0F(j6)) {
                        C0CT.A00(j6, 820237276);
                    }
                }
                c1ye.A00();
                c6vo.A02.Cjl(new OnThreadCreate(bundle, c6vo.A00.BJK()));
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = 820237276;
            }
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0072 A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #1 {all -> 0x00b5, blocks: (B:77:0x001c, B:79:0x0020, B:100:0x0069, B:97:0x005d, B:112:0x00b1, B:113:0x00b4, B:101:0x006c, B:103:0x0072, B:105:0x009f, B:109:0x00a6, B:104:0x007b, B:107:0x00a4, B:80:0x002c, B:82:0x0034, B:90:0x004e, B:92:0x0053, B:91:0x0051, B:83:0x0039, B:85:0x003f, B:87:0x0043, B:88:0x0048, B:94:0x0057, B:95:0x005b), top: B:136:0x001c, inners: #0, #3 }] */
    @Override // p000X.InterfaceC165057nG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        if (!(this instanceof C6VO)) {
            if (this instanceof C6UN) {
                ((C6UN) this).A03.DGl();
                return;
            }
            if (this instanceof C135096Vf) {
                ((C135096Vf) this).A0F.A04();
                return;
            } else if (this instanceof C6V0) {
                C6V0.A02((C6V0) this).A05();
                return;
            } else {
                if (this instanceof C6UV) {
                    ((C6UV) this).A00 = false;
                    return;
                }
                return;
            }
        }
        C6VO c6vo = (C6VO) this;
        C6VQ c6vq = c6vo.A01.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onDestroy");
        try {
            if (c6vq.A0w != null) {
                if (c6vq.A0w != C1Y5.A03) {
                }
                c1ye.A00();
                c6vo.A02.Cjl(OnDestroy.A00);
                return;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A02("messaging.threadview.debugtools.cache.CacheForBugReporterImplementation");
            try {
                try {
                    Boolean boolBZU = c6vq.A1V.BZU("com.facebook.messaging.threadview.plugins.debugtools.ThreadviewDebugtoolsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        zA00 = (C6X2.A00 != i2 || (bool = C6X2.A01) == null) ? C6X2.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                    }
                    c6vq.A0w = zA00 ? C1Y5.A02 : C1Y5.A03;
                    C18P.A17(c1ye);
                    if (c6vq.A0w != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.threadview.debugtools.cache.CacheForBugReporterImplementation", "onDestroy");
                        try {
                            try {
                                FbUserSession fbUserSession = c6vq.A1U;
                                C24750yX.A0G(fbUserSession, 1);
                                C140826iL c140826iL = (C140826iL) C1C7.A05(fbUserSession, 49498);
                                C140836iM c140836iM = (C140836iM) C1C7.A05(fbUserSession, 49499);
                                c140826iL.A00 = ImmutableList.m410of();
                                c140836iM.A00 = ImmutableList.m410of();
                                C18P.A18(c1ye);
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
                    c1ye.A00();
                    c6vo.A02.Cjl(OnDestroy.A00);
                    return;
                } catch (Exception e2) {
                    c6vq.A0w = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onPause() {
        if (this instanceof C6VJ) {
            C6VJ c6vj = (C6VJ) this;
            c6vj.A00.Cgg(EnumC105054wK.A2Y, C6VJ.A00(c6vj), c6vj.A01);
            return;
        }
        if (!(this instanceof C6VO)) {
            if (this instanceof C6V0) {
                ((C2Aq) ((C6V0) this).A09.A0G.getValue()).A01();
                return;
            }
            return;
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onPause");
        try {
            try {
                if (C6VQ.A0J(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.presence.core.threadpresence.trigger.ThreadPresenceTrigger", "onPause");
                    try {
                        ThreadPresenceTrigger threadPresenceTrigger = c6vq.A0P;
                        C131666Hs c131666Hs = (C131666Hs) threadPresenceTrigger.A06.A00.get();
                        FbUserSession fbUserSession = threadPresenceTrigger.A03;
                        ThreadSummary threadSummary = threadPresenceTrigger.A00;
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        c131666Hs.A00(contextA00, fbUserSession, threadSummary, false);
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A07(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.graph.lifecycle.threadview.ThreadViewLifecycleObserverImplementation", "onPause");
                    ((C1289365o) c6vq.A0F.A01.A00.get()).A00();
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onResume() {
        Intent intent;
        ThreadKey threadKey;
        Activity activityAXY;
        Intent intent2;
        Activity activityAXY2;
        Intent intent3;
        if (!(this instanceof C6VO)) {
            if (this instanceof C6UX) {
                C6UX c6ux = (C6UX) this;
                c6ux.A00 = c6ux.A01.getResources().getConfiguration().orientation;
                return;
            } else {
                if (this instanceof C6V0) {
                    ((C2Aq) ((C6V0) this).A09.A0G.getValue()).A02();
                    return;
                }
                return;
            }
        }
        C6VQ c6vq = ((C6VO) this).A01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c6vq.A1X;
        c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onResume");
        try {
            try {
                if (C6VQ.A0J(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.presence.core.threadpresence.trigger.ThreadPresenceTrigger", "onResume");
                    try {
                        ThreadPresenceTrigger threadPresenceTrigger = c6vq.A0P;
                        if (threadPresenceTrigger.A02) {
                            C131666Hs c131666Hs = (C131666Hs) threadPresenceTrigger.A06.A00.get();
                            FbUserSession fbUserSession = threadPresenceTrigger.A03;
                            ThreadSummary threadSummary = threadPresenceTrigger.A00;
                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                            C24750yX.A0C(contextA00);
                            c131666Hs.A00(contextA00, fbUserSession, threadSummary, true);
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C6VQ.A0A(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.montage.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation", "onResume");
                    CameraThreadViewLifecycleImplementation cameraThreadViewLifecycleImplementation = c6vq.A0I;
                    MontageComposerFragment montageComposerFragment = (MontageComposerFragment) cameraThreadViewLifecycleImplementation.A03.getChildFragmentManager().A0a("montage_composer");
                    if (montageComposerFragment != null) {
                        InterfaceC164467mE interfaceC164467mE = cameraThreadViewLifecycleImplementation.A01;
                        if (interfaceC164467mE.BY8() && (activityAXY2 = interfaceC164467mE.AXY()) != null && (intent3 = activityAXY2.getIntent()) != null && intent3.getBooleanExtra(AbstractC76793hO.A00(400), false)) {
                            montageComposerFragment.A10();
                        }
                    }
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C6VQ.A02(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.bmcconsiderationgrowth.considerationlogger.threadview.BusinessMessagingThreadViewLogger", "onResume");
                    BusinessMessagingThreadViewLogger businessMessagingThreadViewLogger = c6vq.A02;
                    ((C113065Rv) businessMessagingThreadViewLogger.A02.A00.get()).A01(businessMessagingThreadViewLogger.A00);
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (C6VQ.A0D(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.polling.core.threadviewquickpromotion.PollCreationThreadViewQuickPromotionImplementation", "onResume");
                    PollCreationThreadViewQuickPromotionImplementation pollCreationThreadViewQuickPromotionImplementation = c6vq.A0O;
                    if (pollCreationThreadViewQuickPromotionImplementation.A00 != null) {
                        InterfaceC164467mE interfaceC164467mE2 = pollCreationThreadViewQuickPromotionImplementation.A01;
                        if (interfaceC164467mE2.BY8() && (activityAXY = interfaceC164467mE2.AXY()) != null && (intent2 = activityAXY.getIntent()) != null && AbstractC137886d4.A00("create_poll", intent2)) {
                            ThreadKey threadKey2 = pollCreationThreadViewQuickPromotionImplementation.A00;
                            if (threadKey2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            pollCreationThreadViewQuickPromotionImplementation.A02.Cfe(GPQ.A01(threadKey2, new PollingInputParams(EnumC198449Za.ASK_QUESTION_THREAD_VIEW_QP, threadKey2, null, null, null, false)));
                        }
                    }
                    long j4 = c1ye.A00;
                    if (Systrace.A0F(j4)) {
                        C0CT.A00(j4, 820237276);
                    }
                }
                if (C6VQ.A0K(c6vq)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.publicchats.polls.pollsdiscoverabilitynuxlauncher.PollDiscoverabilityNuxLauncherImplementation", "onResume");
                    PollDiscoverabilityNuxLauncherImplementation pollDiscoverabilityNuxLauncherImplementation = c6vq.A0Q;
                    Activity activityAXY3 = pollDiscoverabilityNuxLauncherImplementation.A01.AXY();
                    if (activityAXY3 != null && (intent = activityAXY3.getIntent()) != null && (threadKey = pollDiscoverabilityNuxLauncherImplementation.A00) != null && AbstractC137886d4.A00("broadcast_channel_polls_nux", intent)) {
                        PollsDiscoverabilityNuxFragment pollsDiscoverabilityNuxFragment = new PollsDiscoverabilityNuxFragment();
                        C0X0 childFragmentManager = pollDiscoverabilityNuxLauncherImplementation.A03.getChildFragmentManager();
                        InterfaceC165037nE interfaceC165037nE = pollDiscoverabilityNuxLauncherImplementation.A02;
                        pollsDiscoverabilityNuxFragment.A00 = threadKey;
                        pollsDiscoverabilityNuxFragment.A01 = interfaceC165037nE;
                        pollsDiscoverabilityNuxFragment.A0x(childFragmentManager, "PollsDiscoverabilityNuxFragment");
                    }
                    long j5 = c1ye.A00;
                    if (Systrace.A0F(j5)) {
                        C0CT.A00(j5, 820237276);
                    }
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onSaveInstanceState(Bundle bundle) {
        if (this instanceof C6VO) {
            C6VO c6vo = (C6VO) this;
            C24750yX.A0G(bundle, 0);
            C6VQ c6vq = c6vo.A01.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onSaveInstanceState");
            c1ye.A00();
            c6vo.A02.Cjl(new OnThreadSaveInstanceState(bundle, c6vo.A00.BJK()));
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onStart() {
        if (this instanceof C6VO) {
            C6VO c6vo = (C6VO) this;
            C6VQ c6vq = c6vo.A01.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onStart");
            c1ye.A00();
            c6vo.A02.Cjl(OnStart.A00);
        }
    }

    @Override // p000X.InterfaceC165057nG
    public void onStop() {
        if (this instanceof C6VO) {
            C6VO c6vo = (C6VO) this;
            C6VQ c6vq = c6vo.A01.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c6vq.A1X;
            c1ye.A05("messaging.threadview.lifecycle.ThreadViewLifecycleInterfaceSpec", "onStop");
            c1ye.A00();
            c6vo.A02.Cjl(OnStop.A00);
        }
    }
}
