package p000X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.analytics.perf.MessagingInteractionStateManager;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewLayoutEnd;
import com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewLayoutStart;
import com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureEnd;
import com.facebook.messaging.analytics.perf.events.events.MessageListRecyclerViewMeasureStart;
import com.facebook.messaging.avatar.plugins.dataload.thread.AvatarInThreadDataLoad;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.avatar.socialstickers.plugins.disclaimer.secondarydata.SocialStickersDataLoad;
import com.facebook.messaging.business.agent.plugins.biim.secondarydata.AiAgentActiveSecondaryDataLoader;
import com.facebook.messaging.business.bizrtc.plugins.entrypoint.dataload.PageRtcEntrypointDataLoad;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.business.plugins.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader;
import com.facebook.messaging.business.plugins.p2bdifferentiation.secondarydata.P2BDifferentiationDataLoad;
import com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.secondarydataload.MessagingInThreadTranslationsToggleSecondaryDataLoad;
import com.facebook.messaging.communitymessaging.plugins.participation.secondarydata.ParticipationSecondaryDataImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadview.pinnedmessagescountsecondarydata.PinnedMessagesCountSecondaryDataImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadview.titlebarviewstatesecondarydata.TitleBarViewStateSecondaryDataImplementation;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.block.BlockComposerView;
import com.facebook.messaging.composer.edittext.ComposerEditText;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.composer.quickreply.QuickReplyContainerView;
import com.facebook.messaging.contextbanner.plugins.core.threadviewdata.ContextBannerThreadData;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.events.plugins.threadview.eventssecondarydata.EventsSecondaryData;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyTypePlatformMetadata;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.msys.plugins.storiesthreadviewdata.StoriesThreadViewData;
import com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader;
import com.facebook.messaging.nativepagereply.plugins.core.composerlifecyclewatcher.BusinessInboxComposerLifecycleImplementation;
import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.facebook.messaging.presence.plugins.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData;
import com.facebook.messaging.presence.plugins.core.groupthreadsubtitledata.GroupThreadSubtitleData;
import com.facebook.messaging.presence.plugins.core.threadpresence.loader.ThreadPresenceDataLoad;
import com.facebook.messaging.presence.plugins.core.threadsubtitledata.ThreadSubtitleData;
import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcddbsource.CMCDDBSourceImplementation;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.messaging.publicchats.join.DiscoverablePublicChatJoinNuxFragment;
import com.facebook.messaging.publicchats.plugins.seencount.secondarydataloader.BroadcastChannelSeenCountDataLoader;
import com.facebook.messaging.publicchats.plugins.threadview.threadentrypointdata.secondarydata.ThreadEntrypointSecondaryDataImplementation;
import com.facebook.messaging.quickpromotion.chatentity.plugins.quickreplies.dataload.ChatEntityQuickRepliesDataLoad;
import com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.usercontroldataload.UserControlDataLoad;
import com.facebook.messaging.reactions.plugins.reactions.messagenux.dataload.MessageNuxDataLoad;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.message.detail.plugins.core.secondarydataload.MessageDetailThreadViewDataManager;
import com.facebook.messaging.threadview.message.edithistory.plugins.core.secondarydataload.MessageEditHistoryThreadViewDataManager;
import com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;
import com.facebook.messaging.threadview.messagelist.layoutmanager.ThreadMessageListLayoutManager;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.translation.plugins.dataloader.MessengerTranslationToggleSecondaryToggleDataLoader;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.dataload.UnhiddenMessagesItemSecondaryDataLoad;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.nuxsecondarydataloadinterface.GroupProtectionsNuxSecondaryDataLoad;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.secondarydataloadinterface.UnhiddenMessagesSecondaryDataLoad;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pages.app.commshub.ipc.CommsHubNavigationSource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.plugins.thread.threadsubtitledata.NotesThreadSubtitleData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.AdvancedVerticalLinearLayout;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn;
import com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadSubscribeEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.primarydataload.PrimaryDataLoadSubscribeStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadSubscribeEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadSubscribeStart;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.zero.messenger.plugins.messenger.threadviewprefsdata.ThreadViewPrefsData;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.6SR */
/* loaded from: classes4.dex */
public final class C6SR extends C62082rd implements C4Ib, C4CL, CallerContextable {
    public static final ImmutableSet A4C = ImmutableSet.A07("xma_rtc_ended_audio", "xma_rtc_missed_audio", "xma_rtc_ended_video", "xma_rtc_missed_video", "xma_rtc_audio", "xma_rtc_video", "xma_rtc_new_audio_default", "rtc_call_summary");
    public static final String __redex_internal_original_name = "ThreadViewMessagesFragment";
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public Context A07;
    public View A08;
    public View A09;
    public View A0A;
    public ViewGroup A0B;
    public FrameLayout A0C;
    public AbstractC10740Re A0D;
    public FbUserSession A0F;
    public C49Y A0G;
    public C2NS A0H;
    public C1E4 A0I;
    public TriState A0J;
    public InterfaceC76143eZ A0K;
    public C186188pa A0L;
    public C186188pa A0M;
    public C186188pa A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C136646ar A0a;
    public ComposerInitParams A0c;
    public C182398i9 A0d;
    public Message A0e;
    public Message A0f;
    public ThreadKey A0g;
    public MontageBucketInfo A0h;
    public C141106is A0i;
    public NavigationTrigger A0j;
    public C134266Sa A0k;
    public C134376Sl A0l;
    public C135386Wj A0m;
    public C60O A0n;
    public C60U A0o;
    public C60U A0p;
    public C6TQ A0q;
    public C6T5 A0r;
    public C134366Sk A0s;
    public C135996Ze A0t;
    public C6TO A0v;
    public C6TP A0w;
    public ThreadViewVideoDialogFragment A0x;
    public C134476Sv A0y;
    public C6ZH A0z;
    public C134346Si A10;
    public MessageDeepLinkInfo A11;
    public ThreadViewMessagesInitParams A12;
    public C135396Wk A13;
    public EnumC28021Bz A14;
    public ThreadViewSurfaceOptions A15;
    public C181768gz A16;
    public C6ZJ A17;
    public C6XM A18;
    public C135436Wo A19;
    public C135406Wl A1A;
    public C135426Wn A1B;
    public C6ZE A1C;
    public C7ZQ A1D;
    public C135506Ww A1E;
    public C135206Vq A1F;
    public C6XK A1G;
    public InterfaceC165107nL A1H;
    public Name A1I;
    public C43961wV A1J;
    public EmptyListViewItem A1K;
    public EmptyListViewItem A1L;
    public Capabilities A1M;
    public EnumC40731qI A1N;
    public String A1O;
    public String A1P;
    public List A1Q;
    public C0K4 A1R;
    public boolean A1S;
    public boolean A1V;
    public boolean A1W;
    public boolean A1X;
    public boolean A1Y;
    public boolean A1Z;
    public boolean A1a;
    public boolean A1b;
    public boolean A1c;
    public boolean A1d;
    public boolean A1e;
    public boolean A1f;
    public boolean A1g;
    public boolean A1h;
    public boolean A1i;
    public boolean A1j;
    public boolean A1k;
    public int A1l;
    public int A1m;
    public ValueAnimator A1n;
    public View.OnAttachStateChangeListener A1o;
    public ViewGroup A1p;
    public ViewTreeObserver.OnGlobalFocusChangeListener A1q;
    public C4EB A1r;
    public C186188pa A1s;
    public C186188pa A1t;
    public C186188pa A1u;
    public C0M4 A1v;
    public C0M4 A1w;
    public C0M4 A1x;
    public C0M4 A1y;
    public C0M4 A1z;
    public C136426aV A20;
    public C181138fg A21;
    public C134406So A22;
    public Q5F A23;
    public C40431JEa A24;
    public AdvancedVerticalLinearLayout A25;
    public C31481Sx A26;
    public boolean A27;
    public final ViewTreeObserver.OnPreDrawListener A28;
    public final Set A3b;
    public final Set A3c;
    public final Set A3d;
    public final SortedSet A3e;
    public final C0M4 A40;
    public final Comparator A49;
    public final List A4A;
    public final boolean A3f = true;
    public final AtomicReference A4B = new AtomicReference(null);
    public final InterfaceC162357ib A46 = new InterfaceC162357ib() { // from class: X.6SS
        public C6SS() {
        }

        @Override // p000X.InterfaceC162357ib
        public void CZz() {
            C6SR c6sr = this.A00;
            C6SR.A0l(c6sr);
            C136646ar c136646ar = c6sr.A0a;
            if (c136646ar != null) {
                c136646ar.A1q((InterfaceC187048r6) c6sr.A3E.get());
            }
            C134346Si c134346Si = c6sr.A10;
            if (c134346Si != null && c134346Si != C134346Si.A04) {
                C6SR.A0s(c6sr, false);
            }
            C6TQ c6tq = c6sr.A0q;
            C0M4 c0m4 = c6sr.A3E;
            InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c0m4.get();
            C24750yX.A0G(interfaceC187048r6, 0);
            C6UA c6ua = c6tq.A0D;
            if (c6ua.BZB()) {
                MediaViewFragment mediaViewFragment = (MediaViewFragment) c6ua.A0D.getChildFragmentManager().A0a("media_view_fragment");
                if (mediaViewFragment == null) {
                    throw AnonymousClass001.A0O();
                }
                mediaViewFragment.A1T(C6UA.A00(interfaceC187048r6, c6ua));
            }
            c6sr.A3S.Ca5((InterfaceC187048r6) c0m4.get());
            C135206Vq c135206Vq = c6sr.A1F;
            if (c135206Vq != null) {
                c135206Vq.A03((InterfaceC187048r6) c0m4.get());
            }
        }
    };
    public final Set A3a = new C0SN(0);
    public final InterfaceC164267lr A47 = new InterfaceC164267lr() { // from class: X.6ST
        public C6ST() {
        }

        @Override // p000X.InterfaceC164267lr
        public void C8Y() {
            C6SR.A0c(this.A00);
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x002a  */
        @Override // p000X.InterfaceC164267lr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void C8Z(C7RM c7rm) {
            C6SR c6sr = this.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            ThreadKey threadKey = c6sr.A0g;
            if (threadKey == null) {
                C6T5 c6t5 = c6sr.A0r;
                String str = c6t5.A01;
                if (str != null) {
                    C6T5.A03(c6t5, str);
                }
                if (c6sr.A0g == null) {
                    return;
                }
            } else if (!threadKey.A1L() && !threadKey.A1P() && !threadKey.A18()) {
                User user = C6SR.A03(c6sr).A04;
                if (user == null || user.A02() == C2MA.NOT_BLOCKED) {
                    if (c6sr.A0J == TriState.NO) {
                        if ((AbstractC93734aB.A0k(c6sr) == null ? c6sr.A0E : AbstractC93734aB.A0k(c6sr).Adv()) == C2MO.A02) {
                        }
                    }
                }
            }
            c6sr.A0a.A1u(c7rm);
            AbstractC93734aB.A0f(c6sr.A2n).A0b(c6sr.A0g, c7rm.A03, "hotlike", C5QV.A0E.toString());
            c6sr.A0a.A0B.DJ6();
        }

        @Override // p000X.InterfaceC164267lr
        public void C8a() {
            C6SR.A0c(this.A00);
        }
    };
    public final ViewTreeObserver.OnGlobalLayoutListener A3g = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.6SU
        public C6SU() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C6SR c6sr = this.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            int i = c6sr.A04 | 1;
            c6sr.A04 = i;
            if ((i & 2) > 0) {
                c6sr.A04 = 1;
                C6SR.A0e(c6sr);
            }
            if (c6sr.A1j) {
                c6sr.A1j = false;
                C134266Sa c134266Sa = c6sr.A3R;
                if (c134266Sa.A00 && c134266Sa.A01) {
                    int iA1r = c6sr.A0y.A07.A1r();
                    C6SR.A0n(c6sr, iA1r, (c6sr.A0y.A07.A1t() - iA1r) + 1, c6sr.A0y.A0Q.size());
                }
            }
        }
    };
    public final C6SV A3V = new C6SV(this);
    public InterfaceC163737kw A0u = new InterfaceC163737kw() { // from class: X.6SW
        public C6SW() {
        }

        @Override // p000X.InterfaceC163737kw
        public void BeB(int i) {
            InterfaceC165357np interfaceC165357np = C6SR.A02(this.A00).A03;
            AnonymousClass066.A00(interfaceC165357np);
            interfaceC165357np.BeM("user_explicit_action", i);
        }

        @Override // p000X.InterfaceC163737kw
        public void BeN() {
            InterfaceC165357np interfaceC165357np = C6SR.A02(this.A00).A03;
            AnonymousClass066.A00(interfaceC165357np);
            interfaceC165357np.DH9("jump_to_present");
        }
    };
    public final C6SX A3T = new C6SX("onThreadOpened");
    public final C6SX A3U = new C6SX("onThreadVisible");
    public final C134266Sa A3R = C6SZ.A00(AbstractC35081fI.A00(this, C35101fK.A0A).getLifecycle(), new C6SY(this));
    public final C134276Sb A3W = new C134276Sb(this);
    public final C134286Sc A3X = new C134286Sc(this);
    public final C134296Sd A3Y = new C134296Sd(this);
    public final Runnable A3Z = new Runnable() { // from class: X.6Se
        public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$10";

        public RunnableC134306Se() {
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0025  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            AppBarLayout appBarLayout;
            C6SR c6sr = this.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            MessageDeepLinkInfo messageDeepLinkInfo = c6sr.A11;
            if (messageDeepLinkInfo == null || AbstractC29281Ij.A0A(messageDeepLinkInfo.A04)) {
                C6SR.A0c(c6sr);
            } else {
                int iA07 = C6SR.A02(c6sr).A07(c6sr.A11.A04);
                C6SR.A0P(c6sr.A11, c6sr, true);
                if (iA07 > -1) {
                }
            }
            C6V9 c6v9 = c6sr.A0q.A02;
            if (!C6V9.A06(c6v9) || (appBarLayout = c6v9.A06) == null) {
                return;
            }
            appBarLayout.setVisibility(8);
        }
    };
    public final C134316Sf A3S = new C134316Sf();
    public final C4GU A48 = new C4GU() { // from class: X.6Sg
        public C134326Sg() {
        }

        @Override // p000X.C4GU
        public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
            C6SR.A0c(this.A00);
        }
    };
    public final C0M4 A3A = new C27801Bb(this, 99976);
    public final C0M4 A2O = new C271818c(49288);
    public final C0M4 A2T = new C271818c(65727);
    public final C0M4 A3D = new C271818c(67345);
    public final C0M4 A3I = new C271918d(16396);
    public final C0M4 A2h = new C271918d(67811);
    public final C0M4 A2i = new C271818c(32873);
    public final C0M4 A3s = new C271818c(16759);
    public final C0M4 A2r = new C271818c(68226);
    public final C0M4 A3u = new C271918d(68277);
    public final C0M4 A2x = new C27801Bb(this, 69572);
    public final C0M4 A35 = new C271918d(115050);
    public final C0M4 A2I = new C271918d(164255);
    public final C0M4 A2F = new C271818c(68283);
    public final C0M4 A2c = new C271918d(this, 49367);
    public final C0M4 A43 = new C27801Bb(this, 66562);
    public final C02P A2A = (C02P) C272118f.A01(131141);
    public final C0M4 A2J = new C271918d(this, 98446);
    public final C0M4 A2K = new C27801Bb(this, 101205);
    public final C0M4 A3F = new C271918d(49363);
    public final C0M4 A44 = new C271918d(65802);
    public final C0M4 A2W = new C271818c(49291);
    public final C0M4 A2Q = new C271818c(98397);
    public final C0M4 A3K = new C27801Bb(this, 49495);
    public final C0M4 A2N = new C271818c(67031);
    public final C0M4 A3o = new C271818c(67028);
    public final C0M4 A3m = new C271918d(67032);
    public final C0M4 A2X = new C27801Bb(this, 67953);
    public final C0M4 A2M = new C271818c(49500);
    public final C0M4 A2L = new C271918d(66812);
    public final C0M4 A2k = new C271918d(66541);
    public final C0M4 A2Z = new C271918d(148192);
    public final C0M4 A3B = new C271918d(65926);
    public final C0M4 A32 = new C271818c(66537);
    public final C0M4 A36 = new C271918d(99185);
    public final C83383tz A3Q = (C83383tz) AbstractC272018e.A05(100073);
    public final C0M4 A3i = new C271818c(67673);
    public final C0M4 A2D = new C271818c(147528);
    public final C0M4 A2V = new C271818c(65663);
    public final C0M4 A2a = new C27801Bb(this, 131209);
    public final C0M4 A2m = new C271918d(67794);
    public final C0M4 A2n = new C271818c(66918);
    public final C0M4 A2o = new C271818c(66919);
    public final C0M4 A39 = new C271818c(66652);
    public final C0M4 A2C = new C271818c(68630);
    public final C0M4 A2G = new C271818c(68083);
    public final C0M4 A2e = new C271818c(67814);
    public final C0M4 A3M = new C271818c(67599);
    public final C0M4 A2f = new C271818c(67349);
    public final C0M4 A2g = new C271818c(67350);
    public final C0M4 A3N = new C271818c(67601);
    public final C0M4 A2p = new C271818c(67347);
    public final C0M4 A2q = new C271818c(67348);
    public final C0M4 A2s = new C271818c(66920);
    public final C0M4 A2t = new C271818c(66921);
    public final C0M4 A2v = new C271818c(98435);
    public final C0M4 A38 = new C271818c(66055);
    public final C0M4 A3n = new C271818c(98315);
    public final C0M4 A3y = new C271818c(16474);
    public final C0M4 A2z = new C271918d(this, 131867);
    public final C0M4 A3E = new C271918d(this, 65720);
    public final C0M4 A3k = new C271818c(83013);
    public final C0M4 A45 = new C271918d(148033);
    public final C0M4 A3t = new C271818c(67791);
    public final C0M4 A37 = new C271818c(98440);
    public final C0M4 A3C = new C271918d(this, 66627);
    public final C0M4 A42 = new C271818c(67706);
    public final C0M4 A3P = new C27801Bb(this, 65558);
    public final C0M4 A3z = new C271918d(131137);
    public final C0M4 A2l = new C27801Bb(this, 114696);
    public final C0M4 A2E = new C271918d(67788);
    public final C0M4 A2H = new C271818c(65958);
    public final C0M4 A3l = new C271818c(68133);
    public final C0M4 A3O = new C271818c(65559);
    public final C0M4 A2P = new C271818c(49362);
    public final C0M4 A33 = new C271918d(49243);
    public final C0M4 A3L = new C271918d(this, 66264);
    public final C0M4 A2U = new C271918d(65845);
    public final C0M4 A31 = new C271818c(16494);
    public final C0M4 A3h = new C271818c(82826);
    public final C0M4 A2d = new C271918d(69168);
    public final C0M4 A3J = new C271918d(this, 67048);
    public final C0M4 A3w = new C271918d(this, 100698);
    public final C0M4 A2j = new C271918d(67465);
    public final C0M4 A3v = new C27801Bb(this, 68048);
    public final C0M4 A2B = new C271818c(67365);
    public final C0M4 A3j = new C271918d(this, 132832);
    public final C0M4 A3r = new C27801Bb(this, 68629);
    public final C0M4 A2w = new C271918d(this, 82787);
    public final C0M4 A2u = new C271918d(this, 98740);
    public final C0M4 A3q = new C271918d(67533);
    public final C0M4 A3G = new C271818c(66917);
    public final C0M4 A3H = new C271818c(67346);
    public final C0M4 A2R = new C271818c(67425);
    public final C0M4 A34 = new C271918d(101073);
    public final C0M4 A2y = new C271818c(115407);
    public final C0M4 A3x = new C271918d(66038);
    public final C0M4 A2S = new C271918d(66046);
    public final C0M4 A41 = new C271918d(66109);
    public final C0M4 A2Y = new C27801Bb(this, 68367);
    public final C0M4 A30 = new C27801Bb(this, 66930);
    public final C0M4 A2b = new C271918d(147659);
    public final C0M4 A3p = new C271818c(100191);
    public final C34921ew A29 = new C34921ew(this, __redex_internal_original_name);
    public EnumC84483wH A0b = EnumC84483wH.A04;
    public C2MO A0E = C2MO.A0B;
    public boolean A1T = false;
    public boolean A1U = false;

    public C6SR() {
        C60U c60u = C60U.A0A;
        this.A0o = c60u;
        this.A0p = c60u;
        this.A3b = new C0SN(0);
        this.A3c = new C0SN(0);
        this.A28 = new ViewTreeObserver.OnPreDrawListener() { // from class: X.6Sh
            public ViewTreeObserverOnPreDrawListenerC134336Sh() {
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                C6SR c6sr = this.A00;
                ImmutableSet immutableSet = C6SR.A4C;
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
                if (threadViewMessagesRecyclerView != null) {
                    threadViewMessagesRecyclerView.getViewTreeObserver().removeOnPreDrawListener(c6sr.A28);
                }
                C6XM c6xm = c6sr.A18;
                if (c6xm == null) {
                    return true;
                }
                C134476Sv c134476Sv = c6sr.A0y;
                int iA1r = c134476Sv.A07.A1r();
                int iA1t = c134476Sv.A07.A1t();
                if (!c6xm.A03 || !c6xm.A04) {
                    return true;
                }
                C02M.A05("MessageEventMonitor.onViewportChanged", -1449730538);
                try {
                    HashSet hashSet = c6xm.A07;
                    int size = hashSet.size();
                    ArrayList arrayList = c6xm.A02;
                    if (arrayList != null) {
                        c6xm.A02 = null;
                    } else {
                        arrayList = new ArrayList(size);
                    }
                    arrayList.addAll(hashSet);
                    int iA00 = C6XM.A00(c134476Sv);
                    c6xm.A00 = iA1r;
                    c6xm.A01 = iA1t;
                    while (iA1r != -1 && iA1r <= c6xm.A01 && iA1r < iA00) {
                        Object objA01 = C6XM.A01(c134476Sv, iA1r);
                        if (objA01 != null) {
                            Object objApply = c6xm.A05.apply(objA01);
                            if (objApply != null && hashSet.add(objApply)) {
                                C6XM.A02(c6xm, objApply);
                            }
                            arrayList.remove(objApply);
                        }
                        iA1r++;
                    }
                    int size2 = arrayList.size();
                    for (int i = 0; i < size2; i++) {
                        Object obj = arrayList.get(i);
                        if (obj != null && hashSet.remove(obj)) {
                            C6XM.A03(c6xm, obj);
                        }
                    }
                    if (c6xm.A02 == null) {
                        arrayList.clear();
                        c6xm.A02 = arrayList;
                    }
                    C02M.A00(-832754656);
                    return true;
                } catch (Throwable th) {
                    C02M.A00(1427169400);
                    throw th;
                }
            }
        };
        this.A1l = -1;
        this.A1m = 0;
        this.A05 = 0;
        this.A01 = 0;
        this.A00 = 0;
        this.A10 = C134346Si.A04;
        this.A3d = new HashSet();
        C134356Sj c134356Sj = new Comparator() { // from class: X.6Sj
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ImmutableSet immutableSet = C6SR.A4C;
                return (int) (((Message) obj2).A05 - ((Message) obj).A05);
            }
        };
        this.A49 = c134356Sj;
        this.A3e = new TreeSet(c134356Sj);
        this.A0f = null;
        this.A40 = new C271818c(16429);
        this.A4A = new ArrayList(1);
        this.A1j = false;
        this.A1Z = false;
        this.A04 = 0;
        this.A02 = -1;
        this.A03 = -1;
        this.A1S = true;
        this.A1d = false;
        this.A1M = AbstractC84663wf.A02;
        this.A06 = 0L;
    }

    private int A01() {
        int i = this.A1l;
        if (i != -1) {
            return i;
        }
        int iNextInt = ((Random) this.A3z.get()).nextInt(Integer.MAX_VALUE);
        this.A1l = iNextInt;
        return iNextInt;
    }

    public static C60O A02(C6SR c6sr) {
        C60O c60o = c6sr.A0n;
        if (c60o != null) {
            return c60o;
        }
        throw AnonymousClass001.A0L("Valid mThreadViewMessagesDataManager cannot be null");
    }

    public static C60Y A03(C6SR c6sr) {
        C60O c60oA02 = c6sr.A0n;
        if (c60oA02 == null) {
            c60oA02 = A02(c6sr);
        }
        return c60oA02.A08().A04;
    }

    public static final C181138fg A04(C6SR c6sr) {
        C181138fg c181138fg = c6sr.A21;
        if (c181138fg == null) {
            C186188pa c186188pa = c6sr.A1s;
            ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
            FbUserSession fbUserSession = c6sr.A0F;
            if (fbUserSession == null) {
                AnonymousClass066.A00(fbUserSession);
                throw C0RU.createAndThrow();
            }
            AbstractC272018e.A0F(c186188pa);
            try {
                c181138fg = new C181138fg(threadViewMessagesRecyclerView, fbUserSession);
                AbstractC272018e.A0D();
                c6sr.A21 = c181138fg;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return c181138fg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C142326lE A05(Message message, C6SR c6sr) {
        if (message != null) {
            ImmutableList immutableListA0B = A0B(c6sr);
            int size = immutableListA0B.size();
            for (int i = 0; i < size; i++) {
                C142326lE c142326lE = (C142326lE) immutableListA0B.get(i);
                Message message2 = c142326lE.A01;
                if (message2 != null && Objects.equal(message.A1q, message2.A1q)) {
                    return c142326lE;
                }
            }
        }
        return null;
    }

    private C181708gt A06() {
        if (!this.A0y.A0Q.isEmpty()) {
            List listA05 = AbstractC29301Ir.A05(this.A0y.A0R);
            int i = 0;
            while (i < listA05.size()) {
                if (!(listA05.get(i) instanceof C181708gt)) {
                    i++;
                    if (i >= 2) {
                        break;
                    }
                } else {
                    return (C181708gt) listA05.get(i);
                }
            }
        }
        return null;
    }

    private InterfaceC22329Ajq A07() {
        InterfaceC22329Ajq interfaceC22329Ajq;
        ImmutableList immutableList = this.A0y.A0Q;
        if (immutableList.isEmpty() || !((interfaceC22329Ajq = (InterfaceC22329Ajq) C18N.A0p(immutableList)) == C182448iI.A06 || interfaceC22329Ajq == C182448iI.A07 || interfaceC22329Ajq == C182448iI.A04 || interfaceC22329Ajq == C182448iI.A03 || interfaceC22329Ajq == C182448iI.A0A)) {
            return null;
        }
        return interfaceC22329Ajq;
    }

    private InterfaceC22329Ajq A08() {
        InterfaceC22329Ajq interfaceC22329Ajq;
        ImmutableList immutableList = this.A0y.A0Q;
        if (immutableList.isEmpty() || !((interfaceC22329Ajq = (InterfaceC22329Ajq) immutableList.get(immutableList.size() - 1)) == C182448iI.A08 || interfaceC22329Ajq == C182448iI.A09 || interfaceC22329Ajq == C182448iI.A05 || interfaceC22329Ajq == C182448iI.A0B)) {
            return null;
        }
        return interfaceC22329Ajq;
    }

    @NeverInline
    public static C7ZQ A09(MessageDeepLinkInfo messageDeepLinkInfo, C6SR c6sr, int i) {
        if (messageDeepLinkInfo == null) {
            return null;
        }
        String str = messageDeepLinkInfo.A04;
        long j = messageDeepLinkInfo.A01;
        int iA00 = C134476Sv.A00(c6sr.A0y);
        C7ZQ c7zq = new C7ZQ();
        c7zq.A03 = str;
        c7zq.A00 = i;
        c7zq.A01 = iA00;
        c7zq.A04 = false;
        c7zq.A02 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7zq;
    }

    @NeverInline
    public static C7ZQ A0A(C7ZQ c7zq, int i) {
        String str = c7zq.A03;
        int i2 = c7zq.A01;
        boolean z = c7zq.A04;
        long j = c7zq.A02;
        C7ZQ c7zq2 = new C7ZQ();
        c7zq2.A03 = str;
        c7zq2.A00 = i;
        c7zq2.A01 = i2;
        c7zq2.A04 = z;
        c7zq2.A02 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7zq2;
    }

    public static ImmutableList A0B(C6SR c6sr) {
        ImmutableList.Builder builder = ImmutableList.builder();
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
        if (threadViewMessagesRecyclerView != null) {
            int childCount = threadViewMessagesRecyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = threadViewMessagesRecyclerView.getChildAt(i);
                if (childAt instanceof C142326lE) {
                    builder.add((Object) childAt);
                }
            }
            builder.addAll(c6sr.A3a);
        }
        return builder.build();
    }

    @NeverInline
    public static String A0C(C6SR c6sr) {
        ThreadKey threadKey = c6sr.A0g;
        if (threadKey == null) {
            return "";
        }
        return Long.toString(ThreadKey.A0q(threadKey) ? threadKey.A02 : threadKey.A04);
    }

    private void A0D() {
        if (this.A1G == null) {
            C186188pa c186188pa = this.A1t;
            Context contextRequireContext = requireContext();
            C0X0 c0x0 = this.mFragmentManager;
            AbstractC272018e.A0F(c186188pa);
            try {
                C6XK c6xk = new C6XK(contextRequireContext, c0x0);
                AbstractC272018e.A0D();
                this.A1G = c6xk;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    private void A0E() throws Resources.NotFoundException {
        C136646ar c136646ar;
        if (!this.A1b || (c136646ar = this.A0a) == null) {
            return;
        }
        c136646ar.A0V = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b075c));
        C136646ar c136646ar2 = this.A0a;
        C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b04b1));
        c136646ar2.A12.get();
        this.A0a.A1o(EnumC84483wH.A04);
        A0i(this);
        A0p(this, "initial_setup");
    }

    private void A0F() {
        ThreadSummary threadSummary = A03(this).A02;
        if (threadSummary != null) {
            C54182bI c54182bI = (C54182bI) this.A2R.get();
            ThreadKey threadKey = threadSummary.A0i;
            if (!c54182bI.A00(threadKey) ? ((C142136ks) this.A0Y.get()).A00(threadSummary) : !(!C2P5.A0H(threadSummary) || threadSummary.A0N <= this.A06)) {
                this.A06 = threadSummary.A0N;
                C180528eM c180528eM = (C180528eM) this.A32.get();
                AnonymousClass066.A00(this.A0F);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585367482L)) {
                    ((InterfaceC17960lN) c180528eM.A00.get()).now();
                    C180528eM.A00(new C157797ad(threadKey), c180528eM);
                }
                C117575fp.A01(threadSummary, (C117575fp) this.A1w.get(), true, true);
                C8X9 c8x9 = new Runnable() { // from class: X.8X9
                    public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$43";
                    public final /* synthetic */ C0M4 A00;
                    public final /* synthetic */ ThreadKey A01;
                    public final /* synthetic */ C6SR A02;

                    public C8X9(C0M4 c0m4, ThreadKey threadKey2, C6SR this) {
                        c6sr = this;
                        c0m4 = c0m4;
                        threadKey = threadKey2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ((C45E) c0m4.get()).AFz(threadKey, "ReadLocally");
                    }
                };
                C1IT c1it = (C1IT) this.A3o.get();
                C1I7 c1i7 = (C1I7) this.A3m.get();
                c1i7.A01 = c8x9;
                c1i7.A03("ClearNotification");
                c1i7.A02("ForUiThread");
                c1i7.A04 = threadKey2.toString();
                c1it.A03(c1i7.A01(), "KeepExisting");
                return;
            }
        }
        C180528eM c180528eM2 = (C180528eM) this.A32.get();
        ThreadKey threadKey2 = threadSummary != null ? threadSummary.A0i : null;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585367482L)) {
            if (threadKey2 == null || !C180528eM.A04(c180528eM2, threadKey2, "cancel_thread_not_unread")) {
                ((InterfaceC17960lN) c180528eM2.A00.get()).now();
                String str = threadKey2 == null ? "cancel_null_thread_summary" : "cancel_thread_not_unread";
                if (threadSummary != null) {
                    C2P5.A0H(threadSummary);
                }
                C180528eM.A00(new C157797ad(threadKey2, str), c180528eM2);
            }
        }
    }

    private void A0G() {
        EmptyListViewItem emptyListViewItem = this.A1L;
        if (emptyListViewItem == null) {
            this.A1k = true;
            return;
        }
        emptyListViewItem.setVisibility(0);
        boolean z = this.A1d;
        EmptyListViewItem emptyListViewItem2 = this.A1L;
        if (z) {
            emptyListViewItem2.A0G(true);
        } else {
            emptyListViewItem2.A0F(emptyListViewItem2.getResources().getString(2132034198));
        }
        this.A1k = false;
    }

    private void A0H() {
        View view = this.A09;
        if (view != null) {
            if (A11() && this.A09.getVisibility() == 8) {
                A1X();
                return;
            }
            if (A11() || this.A09.getVisibility() == 8) {
                return;
            }
            view = this.A09;
            if (view != null) {
                view.setVisibility(8);
                A0K(EnumC84483wH.A04);
                this.A0A.requestFocus();
                ((InputMethodManager) this.A2a.get()).hideSoftInputFromWindow(this.A0A.getWindowToken(), 0);
                return;
            }
        }
        AnonymousClass066.A00(view);
        throw C0RU.createAndThrow();
    }

    private void A0I() {
        if (A03(this).A02 == null || this.A0y == null) {
            return;
        }
        this.A41.get();
        Capabilities capabilities = this.A1M;
        FbUserSession fbUserSession = this.A0F;
        if (fbUserSession == null) {
            AnonymousClass066.A00(fbUserSession);
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(capabilities, 0);
        boolean zA00 = capabilities.A00(20);
        if (zA00 != this.A1V) {
            this.A42.get();
            this.A1V = zA00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:512:0x01a4 A[Catch: all -> 0x05cd, TryCatch #3 {all -> 0x05cd, blocks: (B:506:0x018b, B:508:0x0191, B:510:0x019e, B:513:0x01ab, B:515:0x01af, B:528:0x01ff, B:529:0x0206, B:531:0x0218, B:533:0x021e, B:535:0x0226, B:536:0x022d, B:538:0x0260, B:541:0x0268, B:544:0x0270, B:547:0x027c, B:550:0x0288, B:553:0x0294, B:556:0x02a0, B:558:0x02a5, B:560:0x02b4, B:561:0x02b7, B:563:0x02bf, B:565:0x02ce, B:566:0x02d1, B:568:0x0306, B:570:0x0315, B:572:0x031b, B:576:0x032c, B:578:0x0332, B:580:0x033a, B:581:0x0354, B:584:0x0365, B:585:0x0372, B:593:0x037f, B:595:0x0390, B:605:0x03cc, B:599:0x03b2, B:600:0x03b6, B:602:0x03bc, B:604:0x03c8, B:606:0x03cf, B:608:0x040e, B:610:0x0416, B:612:0x041e, B:614:0x0426, B:616:0x042f, B:618:0x0437, B:625:0x045e, B:621:0x044e, B:623:0x0459, B:622:0x0455, B:624:0x045a, B:626:0x0464, B:628:0x046a, B:630:0x0477, B:632:0x047f, B:633:0x0490, B:634:0x0494, B:636:0x049a, B:637:0x04a9, B:639:0x04bc, B:640:0x04c8, B:642:0x04e1, B:643:0x04eb, B:645:0x04f6, B:647:0x0506, B:648:0x0509, B:651:0x0513, B:653:0x051b, B:655:0x0525, B:657:0x0530, B:665:0x0585, B:658:0x0536, B:660:0x0573, B:661:0x0575, B:668:0x0596, B:667:0x0591, B:669:0x05a4, B:672:0x05ba, B:592:0x037c, B:517:0x01b5, B:519:0x01bb, B:521:0x01d2, B:522:0x01dc, B:525:0x01e6, B:526:0x01f1, B:512:0x01a4, B:619:0x043f), top: B:684:0x018b, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:624:0x045a A[Catch: all -> 0x05cd, TryCatch #3 {all -> 0x05cd, blocks: (B:506:0x018b, B:508:0x0191, B:510:0x019e, B:513:0x01ab, B:515:0x01af, B:528:0x01ff, B:529:0x0206, B:531:0x0218, B:533:0x021e, B:535:0x0226, B:536:0x022d, B:538:0x0260, B:541:0x0268, B:544:0x0270, B:547:0x027c, B:550:0x0288, B:553:0x0294, B:556:0x02a0, B:558:0x02a5, B:560:0x02b4, B:561:0x02b7, B:563:0x02bf, B:565:0x02ce, B:566:0x02d1, B:568:0x0306, B:570:0x0315, B:572:0x031b, B:576:0x032c, B:578:0x0332, B:580:0x033a, B:581:0x0354, B:584:0x0365, B:585:0x0372, B:593:0x037f, B:595:0x0390, B:605:0x03cc, B:599:0x03b2, B:600:0x03b6, B:602:0x03bc, B:604:0x03c8, B:606:0x03cf, B:608:0x040e, B:610:0x0416, B:612:0x041e, B:614:0x0426, B:616:0x042f, B:618:0x0437, B:625:0x045e, B:621:0x044e, B:623:0x0459, B:622:0x0455, B:624:0x045a, B:626:0x0464, B:628:0x046a, B:630:0x0477, B:632:0x047f, B:633:0x0490, B:634:0x0494, B:636:0x049a, B:637:0x04a9, B:639:0x04bc, B:640:0x04c8, B:642:0x04e1, B:643:0x04eb, B:645:0x04f6, B:647:0x0506, B:648:0x0509, B:651:0x0513, B:653:0x051b, B:655:0x0525, B:657:0x0530, B:665:0x0585, B:658:0x0536, B:660:0x0573, B:661:0x0575, B:668:0x0596, B:667:0x0591, B:669:0x05a4, B:672:0x05ba, B:592:0x037c, B:517:0x01b5, B:519:0x01bb, B:521:0x01d2, B:522:0x01dc, B:525:0x01e6, B:526:0x01f1, B:512:0x01a4, B:619:0x043f), top: B:684:0x018b, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0J(C5QV c5qv, Message message, C6SR c6sr) {
        String string;
        C02P c02p;
        C02P c02p2;
        C114775aW c114775aW;
        String strA00;
        C81163pn c81163pn;
        C81163pn c81163pn2;
        String str = message.A1r;
        ImmutableList immutableList = message.A18;
        int i = C0DB.A00(immutableList) ? 4 : 1;
        ThreadKey threadKey = message.A0V;
        boolean z = false;
        if (threadKey == null) {
            C0M4 c0m4 = c6sr.A0Z;
            AnonymousClass066.A00(c0m4);
            C273418w.A06(((C179828co) c0m4.get()).A01).softReport("send_null_threadkey", AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("null targetThreadKey. mThreadKey = %s, source = %s", c6sr.A0g, c6sr.A14)));
        } else if (threadKey.equals(c6sr.A0g)) {
            z = true;
        } else {
            C0M4 c0m42 = c6sr.A0Z;
            AnonymousClass066.A00(c0m42);
            C179828co c179828co = (C179828co) c0m42.get();
            ThreadKey threadKey2 = c6sr.A0g;
            EnumC28021Bz enumC28021Bz = c6sr.A14;
            String string2 = c5qv.toString();
            if (string2 == null) {
                string2 = "n/a";
            }
            try {
                string = C56292fH.A00((C56292fH) C273418w.A0D(c179828co.A02), 10).toString();
            } catch (JSONException unused) {
                string = "";
            }
            C273418w.A06(c179828co.A01).softReport("send_incorrect_threadkey", AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("outgoingMessage.threadKey and mThreadKey are different. mThreadKey = %s, targetThreadKey = %s, trigger = %s, source = %s, navigation = %s", threadKey2, threadKey, string2, enumC28021Bz, string)));
            C0M4 c0m43 = c6sr.A0W;
            if (c0m43 != null) {
                C2PX c2px = (C2PX) c0m43.get();
                ThreadKey threadKey3 = c6sr.A0g;
                C24750yX.A0G(threadKey3, 0);
                c2px.A01(null, threadKey3, null);
                ((C2PX) c6sr.A0W.get()).A01(null, threadKey, null);
            }
        }
        if (!z) {
            if (!TextUtils.isEmpty(str)) {
                if (c6sr.A1M.A00(162)) {
                    c6sr.A3x.get();
                    C24750yX.A0G(str, 2);
                    TraceLogger.logCrucialCheckpoint(null, i, null, 2221, str, 0, null);
                }
                ((C105094wT) c6sr.A3x.get()).A06(str, Collections.singletonList(1000L), i, 2202);
            }
            MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(c6sr.A2n);
            String str2 = message.A1q;
            AnonymousClass066.A00(str2);
            messagingPerformanceLoggerA0f.A0k(str2);
            return;
        }
        C0M4 c0m44 = c6sr.A2n;
        MessagingPerformanceLogger messagingPerformanceLoggerA0f2 = AbstractC93734aB.A0f(c0m44);
        String str3 = message.A1q;
        AnonymousClass066.A00(str3);
        messagingPerformanceLoggerA0f2.A0p(str3, "send_message_announcer_delegate_start");
        c6sr.A3S.CTS(c5qv, message);
        C135396Wk c135396Wk = c6sr.A13;
        C24750yX.A0G(A03(c6sr), 1);
        Iterator it = c135396Wk.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC164597mS) it.next()).CFF(message);
        }
        MessagingPerformanceLogger messagingPerformanceLoggerA0f3 = AbstractC93734aB.A0f(c0m44);
        AnonymousClass066.A00(str3);
        messagingPerformanceLoggerA0f3.A0p(str3, "send_message_announcer_delegate_end");
        InterfaceC165357np interfaceC165357np = A02(c6sr).A03;
        if (interfaceC165357np != null) {
            interfaceC165357np.DH9(AbstractC76793hO.A00(14));
        }
        if (AbstractC879047q.A00(c6sr.A07)) {
            A04(c6sr).A0i(message);
        }
        AbstractC93734aB.A0f(c0m44).A0l(str3);
        boolean zA1S = AbstractC93744aC.A1S(c6sr);
        if (zA1S) {
            AbstractC93734aB.A0f(c0m44).A0o(str3, "thread_view_in_chat_heads");
        }
        C02M.A05("ThreadViewMessagesFragment.onMessageSent", -1953553829);
        try {
            if (!C2A7.A0b(message)) {
                c6sr.A2O.get();
                if (C114085Wt.A00(message.A1B) != null || AbstractC156117Tx.A00(message)) {
                    c6sr.A0r.A08.remove(str3);
                }
            }
            NavigationTrigger navigationTriggerA01 = c6sr.A0j;
            if (navigationTriggerA01 == null || (c02p = c6sr.A2A) == (c02p2 = C02P.A0X)) {
                c02p = c6sr.A2A;
                c02p2 = C02P.A0X;
                if (c02p == c02p2) {
                    CommsHubNavigationSource commsHubNavigationSource = (CommsHubNavigationSource) AbstractC27652CzN.A00(c6sr.requireActivity().getIntent(), CommsHubNavigationSource.class, "CommsHubConstants_extra_comm_source");
                    String lowerCase = commsHubNavigationSource != null ? commsHubNavigationSource.toString().toLowerCase(Locale.US) : "";
                    String string3 = c5qv.toString();
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    navigationTriggerA01 = NavigationTrigger.A01(ImmutableList.m411of((Object) lowerCase), string3, "messenger_inbox:in_thread");
                    c6sr.A0j = navigationTriggerA01;
                } else {
                    navigationTriggerA01 = NavigationTrigger.A01(null, "thread_view_messages_fragment_unknown", "messenger_inbox:in_thread");
                    c6sr.A0j = navigationTriggerA01;
                }
            }
            if (navigationTriggerA01 == null) {
                navigationTriggerA01 = NavigationTrigger.A03("thread_view_messages_fragment_unknown");
            }
            c6sr.A0j = null;
            C0M4 c0m45 = c6sr.A2m;
            C81163pn c81163pn3 = ((C35211fZ) c0m45.get()).A03.A00;
            if (c81163pn3 != null) {
                if (C2A7.A0H(message)) {
                    c81163pn3.A02("has_text");
                }
                if (navigationTriggerA01 != null) {
                    c81163pn3.A02(navigationTriggerA01.toString());
                }
                c81163pn3.A01(c5qv, "message_send_trigger");
                C3Im c3ImA01 = C35231fb.A01(message);
                int i2 = c3ImA01.A03;
                int i3 = c3ImA01.A06;
                int i4 = c3ImA01.A00;
                int i5 = c3ImA01.A05;
                int i6 = c3ImA01.A01;
                int i7 = c3ImA01.A04;
                int i8 = c3ImA01.A02;
                ImmutableListMultimap.A02(c3ImA01.A08);
                ImmutableList.copyOf((Collection) c3ImA01.A09);
                if (i6 > 0) {
                    c81163pn3.A02("has_like");
                }
                if (i5 > 0) {
                    c81163pn3.A02("has_sticker");
                }
                if (i2 > 0) {
                    c81163pn3.A01(Integer.valueOf(i2), "num_photos");
                }
                if (i3 > 0) {
                    c81163pn3.A01(Integer.valueOf(i3), "num_videos");
                }
                if (i4 > 0) {
                    c81163pn3.A01(Integer.valueOf(i4), "num_audio_clips");
                }
                if (i7 > 0) {
                    c81163pn3.A01(Integer.valueOf(i7), "num_share_attachments");
                }
                if (i8 > 0) {
                    c81163pn3.A02("has_payment");
                }
            }
            if (zA1S && (c81163pn2 = ((C35211fZ) c0m45.get()).A03.A00) != null) {
                c81163pn2.A02("chat_heads");
            }
            if (!c6sr.A0y.BYj() && (c81163pn = ((C35211fZ) c0m45.get()).A03.A00) != null) {
                c81163pn.A02("not_scrolled_to_bottom");
            }
            GS1 gs1 = (GS1) c6sr.A3r.get();
            Integer num = C0RG.A00;
            String string4 = c5qv.toString();
            gs1.A04(threadKey, num, str3, string4);
            String strA002 = AbstractC33405Fp5.A00(AbstractC93734aB.A0k(c6sr));
            Preconditions.checkNotNull(navigationTriggerA01, AbstractC22351AkC.A00(592));
            CUD cud = new CUD();
            cud.A03 = "thread_view";
            cud.A01 = navigationTriggerA01;
            cud.A00 = c5qv;
            cud.A02 = strA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean zA0T = ((C5QQ) c6sr.A0X.get()).A0T(message);
            boolean z2 = threadKey != null && (threadKey.A1U() || ((C54182bI) c6sr.A2R.get()).A00(threadKey));
            if (!TextUtils.isEmpty(str)) {
                if (c6sr.A1M.A00(162)) {
                    c6sr.A3x.get();
                    C24750yX.A0G(str, 2);
                    TraceLogger.logCrucialCheckpoint(null, i, null, 2221, str, 0, null);
                }
                ((C105094wT) c6sr.A3x.get()).A06(str, null, i, 2202);
            }
            if (zA0T || z2) {
                A0L(message, cud, c6sr);
            } else {
                Runnable runnableA01 = C0w1.A01(new RunnableC28832DhV(message, cud, c6sr), __redex_internal_original_name, 0);
                List list = c6sr.A4A;
                synchronized (list) {
                    try {
                        list.add(runnableA01);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            c6sr.A1a();
            if (!A03(c6sr).equals(C60Y.A09)) {
                c6sr.A3B.get();
                C60O c60oA02 = A02(c6sr);
                C60P c60p = (C60P) c60oA02.A0S.getValue();
                C24750yX.A0G(c60p, 0);
                List list2 = c60p.A05;
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) message);
                if (list2 != null) {
                    if (str3 == null) {
                        builder.addAll(list2);
                    } else {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            Message messageA0h = AbstractC93734aB.A0h(it2);
                            if (!str3.equals(messageA0h.A1q)) {
                                builder.add((Object) messageA0h);
                            }
                        }
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                User user = c60p.A04;
                ThreadSummary threadSummary = c60p.A02;
                MessagesCollection messagesCollection = c60p.A01;
                DataFetchDisposition dataFetchDisposition = c60p.A00;
                boolean z3 = c60p.A06;
                C60Q c60q = c60p.A03;
                C24750yX.A0G(dataFetchDisposition, 4);
                C24750yX.A0G(c60q, 6);
                C60P c60p2 = new C60P(dataFetchDisposition, messagesCollection, threadSummary, c60q, user, immutableListA01, z3);
                C60S c60s = c60oA02.A0U.A00;
                c60s.A00 = false;
                C60O.A04(c60oA02, c60p2);
                c60s.A00 = true;
                MediatorLiveData mediatorLiveData = c60oA02.A0F;
                if (mediatorLiveData.hasActiveObservers()) {
                    if (c60oA02.A08().A03 == null || c60oA02.A08().A01 == null) {
                        c60oA02.A09();
                    } else {
                        MessagesCollection messagesCollection2 = c60oA02.A08().A01;
                        if (messagesCollection2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (messagesCollection2.A01.size() >= 4 && ((ImmutableList) mediatorLiveData.getValue()) != null) {
                            C02M.A05("ThreadViewFragmentViewModel.computeRowItemsForPendingSend", -1886387846);
                            try {
                                c60oA02.A0V.Cty(c60oA02.A08(), C60O.A01(c60oA02));
                                C02M.A00(1990567870);
                            } catch (Throwable th2) {
                                C02M.A00(-525906881);
                                throw th2;
                            }
                        }
                    }
                }
            }
            if (!C2A7.A0b(message)) {
                c6sr.A2O.get();
                if (C114085Wt.A00(message.A1B) == null) {
                    if (C5x9.A04(message.A1w)) {
                        c114775aW = (C114775aW) c6sr.A2r.get();
                        AbstractC93734aB.A1P(c6sr);
                        strA00 = AbstractC76793hO.A00(610);
                    } else if (C2A7.A0c(message)) {
                        c114775aW = (C114775aW) c6sr.A2r.get();
                        strA00 = AbstractC165597oP.A00(214);
                    } else {
                        C0M4 c0m46 = c6sr.A2i;
                        C82883ss c82883ss = (C82883ss) c0m46.get();
                        AbstractC93734aB.A1P(c6sr);
                        if (C82883ss.A00(c82883ss, message) == C4DA.AUDIO_CLIP) {
                            c114775aW = (C114775aW) c6sr.A2r.get();
                            strA00 = "audio_clip_send";
                        } else {
                            C82883ss c82883ss2 = (C82883ss) c0m46.get();
                            AbstractC93734aB.A1P(c6sr);
                            C4DA c4daA00 = C82883ss.A00(c82883ss2, message);
                            C4DA c4da = C4DA.VIDEO_CLIP;
                            C114775aW c114775aW2 = (C114775aW) c6sr.A2r.get();
                            if (c4daA00 == c4da) {
                                c114775aW2.A0C(AbstractC165597oP.A00(231));
                            } else {
                                Context context = c6sr.A07;
                                C24750yX.A0G(context, 0);
                                if (c114775aW2.A0D()) {
                                    AbstractC93754aD.A13(context);
                                    C273418w c273418wA00 = C273318u.A00(65848);
                                    if (AbstractC879047q.A00(context)) {
                                        C273418w.A0G(c273418wA00);
                                    }
                                    c114775aW2.A0A("send");
                                }
                            }
                        }
                    }
                    c114775aW.A0C(strA00);
                }
            }
            if (c02p == c02p2 && threadKey != null) {
                String upperCase = "";
                if (C0DB.A00(immutableList)) {
                    MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
                    upperCase = (mediaResourceA0r.A0t != null || "image/gif".equalsIgnoreCase(mediaResourceA0r.A0y)) ? "GIF".toUpperCase(Locale.US) : mediaResourceA0r.A0R.toString();
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("contains_text", !AbstractC29281Ij.A0A(AbstractC93734aB.A13(message)));
                bundleA0G.putString("sticker_id", message.A1w);
                bundleA0G.putString("message_media_type", upperCase);
                bundleA0G.putString("offline_threading_id", str3);
                bundleA0G.putString("thread_id", A0C(c6sr));
                ThreadKey threadKey4 = c6sr.A0g;
                bundleA0G.putLong("page_id", ThreadKey.A0q(threadKey4) ? threadKey4.A05 : -1L);
                bundleA0G.putLong("attachment_count", C0DB.A01(immutableList) ? -1L : immutableList.size());
                bundleA0G.putString("message_send_trigger", string4);
                c6sr.A3B.get();
            }
            C145146q2 c145146q2 = (C145146q2) C1C7.A04(AbstractC93734aB.A0M(c6sr), 67411);
            ThreadSummary threadSummaryA0k = AbstractC93734aB.A0k(c6sr);
            NavigationTrigger navigationTrigger = c145146q2.A01;
            if (navigationTrigger == null) {
                navigationTrigger = navigationTriggerA01;
            }
            C145146q2.A01(c145146q2, threadKey, threadSummaryA0k, navigationTrigger, ImmutableList.m410of(), 0, 0);
            C02M.A00(-1584463606);
        } catch (Throwable th3) {
            C02M.A00(1980473317);
            throw th3;
        }
    }

    private void A0K(EnumC84483wH enumC84483wH) {
        this.A0a.A1o(enumC84483wH);
        Iterator it = this.A13.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC164597mS) it.next()).Bwq();
        }
        this.A25.requestLayout();
    }

    public static void A0L(Message message, CUD cud, C6SR c6sr) throws NumberFormatException {
        String str = message.A1q;
        AnonymousClass066.A00(str);
        C0M4 c0m4 = c6sr.A2n;
        MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(c0m4);
        AbstractC93734aB.A1P(c6sr);
        C24750yX.A0G(str, 1);
        C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLoggerA0f);
        boolean zIsMarkerOn = C102184ps.A00(c102184psA03).isMarkerOn(5505076, str.hashCode());
        if (zIsMarkerOn) {
            AbstractC93734aB.A0f(c0m4).A0p(str, "schedule_message_async_send_start");
        }
        C5QQ c5qq = (C5QQ) c6sr.A0X.get();
        c6sr.A3p.get();
        Boolean boolValueOf = Boolean.valueOf(C35571gD.A00(c6sr.A0F));
        NavigationTrigger navigationTrigger = cud.A01;
        c5qq.A0N(cud.A00, null, message, null, navigationTrigger, "thread_view", cud.A02, boolValueOf.booleanValue());
        if (zIsMarkerOn) {
            AbstractC93734aB.A0f(c0m4).A0p(str, "schedule_message_async_send_end");
        }
    }

    public static void A0M(final Message message, final C6SR c6sr) {
        Message message2 = c6sr.A0f;
        if (message2 == null || !message2.equals(message)) {
            final C142326lE c142326lEA05 = A05(message, c6sr);
            if (c142326lEA05 == null) {
                SortedSet sortedSet = c6sr.A3e;
                if (sortedSet.size() == 1) {
                    sortedSet.remove(message);
                    return;
                } else if (sortedSet.size() >= 2) {
                    while (sortedSet.size() > 1) {
                        sortedSet.remove(message);
                        message = (Message) sortedSet.first();
                        c142326lEA05 = A05(message, c6sr);
                        if (c142326lEA05 == null) {
                        }
                    }
                    return;
                }
            }
            Runnable runnable = new Runnable() { // from class: X.HEP
                public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C123085qr c123085qr;
                    C6SR c6sr2 = c6sr;
                    C142326lE c142326lE = c142326lEA05;
                    Message message3 = message;
                    if (c142326lE != null) {
                        c6sr2.A3X.Cgh();
                        EnumC105054wK enumC105054wK = EnumC105054wK.A1R;
                        C138126dU c138126dU = c142326lE.A02;
                        if (c138126dU != null) {
                            AbstractC152457Bd abstractC152457Bd = AbstractC152457Bd.$redex_init_class;
                            String str = "threadViewRichPlayer";
                            Message message4 = c138126dU.A0Z;
                            if (message4 != null && (c123085qr = c138126dU.A0W) != null) {
                                Integer num = C0RG.A0u;
                                FbUserSession fbUserSession = c138126dU.A0I;
                                if (fbUserSession == null) {
                                    str = "fbUserSession";
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                if (c123085qr.A0D(fbUserSession, message4, num)) {
                                }
                            }
                            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
                            if (threadViewVideoAttachmentRichPlayer != null) {
                                RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
                                richVideoPlayer.Cub(enumC105054wK, 0);
                                richVideoPlayer.D1c(enumC105054wK, true);
                                richVideoPlayer.ChJ(enumC105054wK);
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        c6sr2.A0f = message3;
                    }
                }
            };
            C1IT c1it = (C1IT) c6sr.A3o.get();
            C1I7 c1i7 = (C1I7) c6sr.A3m.get();
            c1i7.A01 = runnable;
            c1i7.A03("AutoplayInlineVideo");
            c1i7.A02("ForUiThread");
            c1i7.A04 = message.A1f;
            c1it.A03(c1i7.A01(), "ReplaceExisting");
        }
    }

    public static void A0N(ThreadKey threadKey, C6SR c6sr) {
        ThreadKey threadKey2;
        ImmutableList.Builder builder = ImmutableList.builder();
        List<MontageBucketInfo> list = c6sr.A1Q;
        if (list != null) {
            for (MontageBucketInfo montageBucketInfo : list) {
                if (((C6GH) c6sr.A3v.get()).A0H(montageBucketInfo)) {
                    builder.add((Object) String.valueOf(montageBucketInfo.A01));
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C34365GKb c34365GKbA02 = ((C145666r4) c6sr.A2w.get()).A02(AbstractC93734aB.A0M(c6sr), ThreadKey.A0q(threadKey) ? EnumC143056mU.A08 : EnumC143056mU.A07);
            c34365GKbA02.A0K = immutableListBuild;
            c34365GKbA02.A05 = threadKey;
            c34365GKbA02.A02(c6sr.getChildFragmentManager());
            ThreadSummary threadSummaryA0k = AbstractC93734aB.A0k(c6sr);
            if (threadSummaryA0k != null && (threadKey2 = threadSummaryA0k.A0i) != null && AbstractC93734aB.A0M(c6sr) != null) {
                ((C145676r5) c6sr.A3w.get()).A00(AbstractC93734aB.A0M(c6sr), C18O.A0g(threadKey2));
            }
            C145676r5 c145676r5 = (C145676r5) c6sr.A3w.get();
            FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
            List list2 = c6sr.A1Q;
            C24750yX.A0G(fbUserSessionA0M, 0);
            if (list2 != null) {
                MontageBucketPreview montageBucketPreviewA0A = ((C6GH) c145676r5.A01.get()).A0A(fbUserSessionA0M, (MontageBucketInfo) list2.get(0));
                if (threadSummaryA0k == null || threadSummaryA0k.A0i == null || montageBucketPreviewA0A == null) {
                    return;
                }
                C24750yX.A0C(montageBucketPreviewA0A.A04.A0G);
                C27791Ba.A02(c145676r5.A00, 100808);
            }
        }
    }

    public static void A0O(MessageDeepLinkInfo messageDeepLinkInfo, C6SR c6sr, int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (i >= 0) {
            if (messageDeepLinkInfo == null || !messageDeepLinkInfo.A07) {
                A0g(c6sr);
                return;
            }
            c6sr.A0l.A01();
            View viewA17 = c6sr.A0y.A07.A17(i);
            View viewFindViewWithTag = viewA17 != null ? viewA17.findViewWithTag(AbstractC165597oP.A00(39)) : null;
            C134376Sl c134376Sl = c6sr.A0l;
            C113475Ty c113475Ty = c134376Sl.A06;
            c113475Ty.A08.A01();
            c113475Ty.A04();
            c113475Ty.A02();
            C134376Sl.A00(c134376Sl);
            if (viewFindViewWithTag != null) {
                c134376Sl.A00 = viewFindViewWithTag;
                if (viewA17 != null) {
                    if (viewA17.getTag(R.id._name_removed__res_0x7f0b0df1) != null) {
                        Object tag = viewA17.getTag(R.id._name_removed__res_0x7f0b0df1);
                        C24750yX.A0K(tag, C18M.A00(5));
                        c134376Sl.A03 = (String) tag;
                    }
                    ViewGroup viewGroup4 = viewA17 instanceof ViewGroup ? (ViewGroup) viewA17 : null;
                    C155807Qs c155807Qs = new C155807Qs();
                    c155807Qs.A00 = viewGroup4;
                    c155807Qs.A01 = viewGroup4 != null ? viewGroup4.getClipChildren() : true;
                    c155807Qs.A02 = viewGroup4 != null ? viewGroup4.getClipToPadding() : true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c134376Sl.A02 = c155807Qs;
                    ViewParent parent = viewA17.getParent();
                    ViewGroup viewGroup5 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    C155807Qs c155807Qs2 = new C155807Qs();
                    c155807Qs2.A00 = viewGroup5;
                    c155807Qs2.A01 = viewGroup5 != null ? viewGroup5.getClipChildren() : true;
                    c155807Qs2.A02 = viewGroup5 != null ? viewGroup5.getClipToPadding() : true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c134376Sl.A01 = c155807Qs2;
                }
                C155807Qs c155807Qs3 = c134376Sl.A02;
                if (c155807Qs3 != null && (viewGroup3 = c155807Qs3.A00) != null) {
                    viewGroup3.setClipChildren(false);
                }
                C155807Qs c155807Qs4 = c134376Sl.A02;
                if (c155807Qs4 != null && (viewGroup2 = c155807Qs4.A00) != null) {
                    viewGroup2.setClipToPadding(false);
                }
                C155807Qs c155807Qs5 = c134376Sl.A01;
                if (c155807Qs5 != null && (viewGroup = c155807Qs5.A00) != null) {
                    viewGroup.setClipChildren(false);
                }
                c134376Sl.A04 = false;
                c113475Ty.A0A(c134376Sl.A05);
                View view = c134376Sl.A00;
                if (view != null) {
                    view.postDelayed(new KSJ(c134376Sl), 100L);
                }
            }
        }
    }

    public static void A0P(MessageDeepLinkInfo messageDeepLinkInfo, C6SR c6sr, boolean z) {
        String strA00;
        boolean z2;
        C134476Sv c134476Sv;
        AnonymousClass066.A00(messageDeepLinkInfo);
        String str = messageDeepLinkInfo.A04;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c6sr.A11 = messageDeepLinkInfo;
        int iA07 = A02(c6sr).A07(str);
        if (iA07 > -1 && (c134476Sv = c6sr.A0y) != null && c134476Sv.A09(iA07)) {
            A0O(messageDeepLinkInfo, c6sr, iA07);
            return;
        }
        c6sr.A1O = str;
        c6sr.A1D = A09(messageDeepLinkInfo, c6sr, iA07);
        if (iA07 > -1) {
            A0e(c6sr);
            return;
        }
        if (z) {
            if (c6sr.A1h && c6sr.A1g) {
                A0R(C182448iI.A05, c6sr);
            }
            InterfaceC165357np interfaceC165357np = A02(c6sr).A03;
            AnonymousClass066.A00(interfaceC165357np);
            AbstractC93734aB.A1P(c6sr);
            if (c6sr.A1h) {
                strA00 = AbstractC56223RyW.A00(44);
                z2 = true;
                if (!c6sr.A1g) {
                }
                interfaceC165357np.ANO(messageDeepLinkInfo, strA00, z2);
            }
            strA00 = "message_reply";
            z2 = false;
            interfaceC165357np.ANO(messageDeepLinkInfo, strA00, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0Q(InterfaceC22329Ajq interfaceC22329Ajq, C6SR c6sr) {
        boolean z;
        boolean zA1S = AnonymousClass001.A1S(c6sr.A07());
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) interfaceC22329Ajq);
        C134406So c134406So = c6sr.A22;
        c6sr.A0y.A0Q.size();
        C134396Sn c134396Sn = c134406So.A00.A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c134396Sn.A00;
        c1ye.A05("messaging.threadview.oldmessageslogger.OldMessagesLoggerSpec", "startQPLEvent");
        c1ye.A00();
        ImmutableList immutableList = c6sr.A0y.A0Q;
        builder.addAll(immutableList.subList(zA1S ? 1 : 0, immutableList.size()));
        ComponentsSystrace.A01("ThreadViewMessagesFragment.setLoadMoreState");
        C134476Sv c134476Sv = c6sr.A0y;
        ThreadKey threadKey = c6sr.A0g;
        Capabilities capabilities = c6sr.A1M;
        ImmutableList immutableListBuild = builder.build();
        if (c6sr.A1D == null) {
            z = c6sr.A11 != null;
        }
        c134476Sv.A08(threadKey, capabilities, immutableListBuild, null, !z, true);
        ComponentsSystrace.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0R(InterfaceC22329Ajq interfaceC22329Ajq, C6SR c6sr) {
        boolean z;
        boolean zA1S = AnonymousClass001.A1S(c6sr.A08());
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = c6sr.A0y.A0Q;
        int size = immutableList.size();
        if (zA1S) {
            size--;
        }
        builder.addAll(immutableList.subList(0, size));
        builder.add((Object) interfaceC22329Ajq);
        ComponentsSystrace.A01("ThreadViewMessagesFragment.setLoadMoreRecentMessagesState");
        C134476Sv c134476Sv = c6sr.A0y;
        ThreadKey threadKey = c6sr.A0g;
        Capabilities capabilities = c6sr.A1M;
        ImmutableList immutableListBuild = builder.build();
        if (c6sr.A1D == null) {
            z = c6sr.A11 != null;
        }
        c134476Sv.A08(threadKey, capabilities, immutableListBuild, null, !z, true);
        ComponentsSystrace.A00();
    }

    public static void A0X(C6SR c6sr) {
        ValueAnimator valueAnimator = c6sr.A1n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = c6sr.A01;
        if (i != 0) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
            c6sr.A1n = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(100L);
            AbstractC93744aC.A13(c6sr.A1n, c6sr, 3);
            C0ID.A00(c6sr.A1n);
        }
    }

    @NeverInline
    public static void A0Y(C6SR c6sr) {
        c6sr.A1O = null;
        C134376Sl c134376Sl = c6sr.A0l;
        if (c134376Sl.A04) {
            return;
        }
        c134376Sl.A01();
    }

    public static void A0Z(C6SR c6sr) {
        C6ZH c6zh = c6sr.A0z;
        c6zh.A02.setVisibility(8);
        c6zh.A00.A00 = true;
        C134346Si c134346Si = C134346Si.A04;
        c6sr.A10 = c134346Si;
        C135506Ww c135506Ww = c6sr.A1E;
        AnonymousClass066.A00(c135506Ww);
        C34231dc c34231dc = c135506Ww.A00;
        LinearLayout linearLayout = c34231dc.A06;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            C7BL c7bl = c34231dc.A0a;
            if (c7bl != null) {
                c7bl.A06(true);
            } else {
                C18960nH.A0G(C34231dc.__redex_internal_original_name, "mThreadViewFragmentListener is null in showTitleBar()!");
            }
        }
        c6sr.A1F.A05(EnumC135216Vr.NULL_STATE, true);
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
        if (threadViewMessagesRecyclerView != null) {
            threadViewMessagesRecyclerView.setImportantForAccessibility(c6sr.A10 == c134346Si ? 0 : 4);
        }
    }

    public static void A0a(C6SR c6sr) {
        Runnable runnable;
        while (true) {
            List list = c6sr.A4A;
            synchronized (list) {
                runnable = list.isEmpty() ? null : (Runnable) list.remove(0);
            }
            if (runnable == null) {
                return;
            } else {
                AbstractC93734aB.A0I(c6sr.A3I).post(runnable);
            }
        }
    }

    public static void A0b(C6SR c6sr) {
        if (c6sr.A17 == null) {
            Context context = c6sr.getContext();
            FbUserSession fbUserSession = c6sr.A0F;
            if (fbUserSession == null) {
                AnonymousClass066.A00(fbUserSession);
                throw C0RU.createAndThrow();
            }
            C6ZJ c6zj = new C6ZJ(context, c6sr, fbUserSession);
            c6sr.A17 = c6zj;
            c6zj.A01 = A03(c6sr).A02;
            C6ZJ c6zj2 = c6sr.A17;
            c6zj2.A02 = new C6ZK(c6sr);
            C135466Wr c135466Wr = (C135466Wr) c6sr.A2U.get();
            C24750yX.A0G(c135466Wr, 0);
            c6zj2.A00 = c135466Wr;
        }
    }

    @Deprecated
    public static void A0c(C6SR c6sr) {
        C136376aO c136376aO = (C136376aO) c6sr.A3F.get();
        if (!c136376aO.A00) {
            c136376aO.A01 = true;
            return;
        }
        C02M.A05("ThreadViewMessagesFragment.forceUpdateMessageListUi", 283454212);
        try {
            A02(c6sr).A09();
            C02M.A00(723667854);
        } catch (Throwable th) {
            C02M.A00(-1460889890);
            throw th;
        }
    }

    public static void A0d(C6SR c6sr) {
        if (c6sr.A0q.A0K.A00 && c6sr.A0y.BYj() && !c6sr.A0y()) {
            c6sr.A0F();
            return;
        }
        C180528eM c180528eM = (C180528eM) c6sr.A32.get();
        ThreadKey threadKey = A03(c6sr).A02 != null ? A03(c6sr).A02.A0i : null;
        c6sr.A0z();
        c6sr.A0y.BYj();
        c6sr.A0y();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585367482L) || C180528eM.A04(c180528eM, threadKey, "cancel_not_fully_visible")) {
            return;
        }
        ((InterfaceC17960lN) c180528eM.A00.get()).now();
        C180528eM.A00(new C157797ad(threadKey, "cancel_not_fully_visible"), c180528eM);
    }

    public static void A0e(C6SR c6sr) {
        C134476Sv c134476Sv;
        int iA00;
        int i;
        C7ZQ c7zq = c6sr.A1D;
        if (c7zq != null) {
            if ((c6sr.A04 & 1) == 0) {
                c6sr.A04 = 2;
                return;
            }
            int iA002 = C134476Sv.A00(c6sr.A0y);
            if (!c7zq.A04 && c7zq.A00 > -1 && (i = c7zq.A01) > -1 && i <= iA002) {
                C137416cF.A00(AbstractC93744aC.A0J(c6sr.A0a));
                C7ZQ c7zq2 = c6sr.A1D;
                C7ZQ c7zq3 = new C7ZQ(c7zq2.A00, c7zq2.A01, c7zq2.A03, c7zq2.A02);
                c6sr.A1D = c7zq3;
                c134476Sv = c6sr.A0y;
                iA00 = c7zq3.A00;
            } else if (c6sr.A1D.A00 == -1 && c6sr.A1h && c6sr.A1g && c6sr.A08() == C182448iI.A05) {
                c134476Sv = c6sr.A0y;
                iA00 = C134476Sv.A00(c134476Sv) - 1;
            } else {
                if (c6sr.A1D.A00 != -1 || c6sr.A07() != C182448iI.A04) {
                    return;
                }
                c134476Sv = c6sr.A0y;
                iA00 = 0;
            }
            c134476Sv.A07.CuE(iA00, c134476Sv.A0N.getHeight() / 2);
        }
    }

    public static void A0f(C6SR c6sr) {
        String str;
        String str2;
        if (c6sr.A1E != null) {
            c6sr.A0H();
            ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
            if (threadViewMessagesRecyclerView != null) {
                threadViewMessagesRecyclerView.setImportantForAccessibility(c6sr.A10 == C134346Si.A04 ? 0 : 4);
            }
            c6sr.A1F.A05(EnumC135216Vr.NULL_STATE, c6sr.A10.A02 == C0RG.A00);
            int iIntValue = c6sr.A10.A02.intValue();
            C34231dc c34231dc = c6sr.A1E.A00;
            if (iIntValue != 0) {
                LinearLayout linearLayout = c34231dc.A06;
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(8);
                C7BL c7bl = c34231dc.A0a;
                if (c7bl != null) {
                    c7bl.A06(false);
                    return;
                } else {
                    str = C34231dc.__redex_internal_original_name;
                    str2 = "mThreadViewFragmentListener is null in hideTitleBar()!";
                }
            } else {
                LinearLayout linearLayout2 = c34231dc.A06;
                if (linearLayout2 == null) {
                    return;
                }
                linearLayout2.setVisibility(0);
                C7BL c7bl2 = c34231dc.A0a;
                if (c7bl2 != null) {
                    c7bl2.A06(true);
                    return;
                } else {
                    str = C34231dc.__redex_internal_original_name;
                    str2 = "mThreadViewFragmentListener is null in showTitleBar()!";
                }
            }
            C18960nH.A0G(str, str2);
        }
    }

    @NeverInline
    public static void A0g(C6SR c6sr) {
        c6sr.A1D = null;
        C135506Ww c135506Ww = c6sr.A1E;
        if (c135506Ww != null) {
            c135506Ww.A00.A0S = null;
        }
        A0Y(c6sr);
    }

    public static void A0h(C6SR c6sr) {
        if (A14(c6sr)) {
            return;
        }
        A0m(c6sr);
        C43961wV c43961wV = c6sr.A0q.A0G.A03;
        if (c43961wV == null || !c43961wV.A05()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c6sr.A0B.getLayoutParams();
        if (marginLayoutParams.bottomMargin != 0) {
            marginLayoutParams.bottomMargin = 0;
            c6sr.A0B.setLayoutParams(marginLayoutParams);
        }
    }

    public static void A0i(C6SR c6sr) {
        int iA1X = c6sr.A0a.A1X();
        View view = c6sr.A09;
        if (view == null) {
            AnonymousClass066.A00(view);
            throw C0RU.createAndThrow();
        }
        C79703n6 c79703n6 = (C79703n6) view.getLayoutParams();
        if (c79703n6.A00 != iA1X) {
            c79703n6.A00 = iA1X;
            c6sr.A09.setLayoutParams(c79703n6);
        }
        A0h(c6sr);
    }

    public static void A0j(C6SR c6sr) {
        String strA0l;
        Name name;
        EmptyListViewItem emptyListViewItem = c6sr.A1K;
        if (emptyListViewItem != null) {
            ThreadKey threadKey = c6sr.A0g;
            if (threadKey != null) {
                if (ThreadKey.A0t(threadKey) || ThreadKey.A0s(threadKey)) {
                    strA0l = null;
                } else if (!ThreadKey.A0m(threadKey) && !ThreadKey.A0o(threadKey) && (name = c6sr.A1I) != null && !AbstractC29281Ij.A0A(name.firstName)) {
                    boolean zA02 = ((C5UL) c6sr.A3u.get()).A02(AbstractC93734aB.A0M(c6sr), C18N.A0a(Long.toString(c6sr.A0g.A02)));
                    emptyListViewItem = c6sr.A1K;
                    int i = zA02 ? 2132034240 : 2132034239;
                    Resources resourcesA05 = AbstractC93744aC.A05(c6sr);
                    Name name2 = c6sr.A1I;
                    AnonymousClass066.A00(name2);
                    strA0l = AbstractC93744aC.A0l(resourcesA05, name2.firstName, i);
                }
                emptyListViewItem.A0F(strA0l);
                return;
            }
            c6sr.A1K.A0E(2132034242);
        }
    }

    public static void A0k(C6SR c6sr) {
        C0M4 c0m4 = c6sr.A2X;
        if (c0m4 != null) {
            C6XO c6xo = (C6XO) c0m4.get();
            if (!c6sr.A0z()) {
                c6xo.A06.clear();
            }
        }
        C6XM c6xm = c6sr.A18;
        if (c6xm != null) {
            c6xm.A04 = c6sr.A0z();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0l(C6SR c6sr) {
        C0M4 c0m4 = c6sr.A3E;
        int iBJE = ((InterfaceC22259Aif) c0m4.get()).BJE();
        if (c6sr.A0C != null) {
            if (iBJE == C0DE.A01(c6sr.A07, R.attr._name_removed__res_0x7f040d80, -1)) {
                c6sr.A0C.setBackgroundDrawable(null);
            } else {
                C43961wV c43961wV = c6sr.A0q.A08.A03;
                if (c43961wV == null) {
                    C24750yX.A0O("customThemeBackgroundImageViewStub");
                    throw C0RU.createAndThrow();
                }
                if (!c43961wV.A06()) {
                    c6sr.A0C.setBackground(new ColorDrawable(iBJE));
                }
            }
        }
        int iBOW = ((InterfaceC22259Aif) c0m4.get()).BOW();
        EmptyListViewItem emptyListViewItem = c6sr.A1L;
        if (emptyListViewItem != null) {
            emptyListViewItem.setBackgroundColor(iBJE);
            c6sr.A1L.setTextColor(iBOW);
        }
        EmptyListViewItem emptyListViewItem2 = c6sr.A1K;
        if (emptyListViewItem2 != null) {
            emptyListViewItem2.setBackgroundColor(iBJE);
            c6sr.A1K.setTextColor(iBOW);
        }
    }

    public static void A0m(C6SR c6sr) {
        int iA1X = c6sr.A0a.A1X() + c6sr.A0q.A0G.A00 + c6sr.A01 + c6sr.A05 + c6sr.A00;
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
        if (threadViewMessagesRecyclerView != null && iA1X != c6sr.A1m) {
            threadViewMessagesRecyclerView.setPadding(0, 0, 0, iA1X);
            c6sr.A1m = iA1X;
        }
        C6ZH c6zh = c6sr.A0z;
        if (!c6sr.A11()) {
            iA1X = c6sr.A0q.A0G.A00;
        }
        ViewGroup viewGroup = c6zh.A02;
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), iA1X);
    }

    public static void A0n(C6SR c6sr, int i, int i2, int i3) {
        InterfaceC165357np interfaceC165357np = A02(c6sr).A03;
        if (c6sr.A0y.A0N.isLayoutRequested()) {
            c6sr.A1j = true;
            return;
        }
        if (i <= 0 && i2 > 0 && i3 > 0) {
            E e = c6sr.A0y.A0Q.get(0);
            if ((e != C182448iI.A07 && e != C182448iI.A06 && e != C182448iI.A03 && e != C182448iI.A0A) || c6sr.A1E == null) {
                return;
            }
            String strA00 = e == C182448iI.A03 ? AbstractC76793hO.A00(450) : "on_scroll";
            C134396Sn c134396Sn = c6sr.A22.A00.A00;
            C1Y5.A04.getAndIncrement();
            C1YE c1ye = c134396Sn.A00;
            c1ye.A05("messaging.threadview.oldmessageslogger.OldMessagesLoggerSpec", "startEndToEndUserFlow");
            c1ye.A00();
            if (interfaceC165357np == null) {
                return;
            } else {
                interfaceC165357np.BeL(strA00);
            }
        } else {
            if ((i3 - i) - i2 > 0 || i2 <= 0 || i3 <= 0) {
                return;
            }
            E e2 = c6sr.A0y.A0Q.get(i3 - 1);
            if ((e2 != C182448iI.A09 && e2 != C182448iI.A08 && e2 != C182448iI.A0B) || c6sr.A1E == null) {
                return;
            }
            A02(c6sr).A0D = true;
            if (interfaceC165357np == null) {
                return;
            } else {
                interfaceC165357np.BeK("on_scroll");
            }
        }
        c6sr.A1Z = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0o(C6SR c6sr, ImmutableList immutableList, Runnable runnable) {
        ImmutableList.Builder builder;
        boolean z;
        ImmutableList immutableList2;
        User user;
        Integer num;
        if (immutableList == null) {
            if (c6sr.A1V()) {
                C18N.A0I(c6sr.A2T).DBI(__redex_internal_original_name, "rowItems shouldn't be null in configureMessageListToReflectRowItems() method when fragment is active.");
                return;
            }
            return;
        }
        ImmutableList immutableListReverse = immutableList.reverse();
        int i = -1;
        if (c6sr.A1D != null) {
            c6sr.A1D = A09(c6sr.A11, c6sr, -1);
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        int size = immutableListReverse.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) immutableListReverse.get(i2);
            if (interfaceC22329Ajq instanceof C181488gO) {
                C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                C6TO c6to = c6sr.A0v;
                C181488gO c181488gOA00 = c181488gO;
                C24750yX.A0G(c181488gO, 0);
                Message message = c181488gO.A03;
                C6CV c6cv = new C6CV(message.A1f, message.A1q);
                if (!C6TO.A00(c6cv, c6to.A01)) {
                    boolean z2 = C6TO.A00(c6cv, c6to.A00);
                    if (z2 != c181488gO.A0b) {
                        C8Z6 c8z6 = new C8Z6(c181488gO);
                        c8z6.A00();
                        c8z6.A0f = z2;
                        c181488gOA00 = new C181488gO(c8z6);
                    }
                    if (c6sr.A1T) {
                        c181488gOA00 = c6sr.A1B.A02(AbstractC93734aB.A0M(c6sr), c6sr.A1A.A00(AbstractC93734aB.A0M(c6sr), c181488gO));
                    } else if (c6sr.A1U) {
                        c181488gOA00 = c6sr.A19.A00(AbstractC93734aB.A0M(c6sr), c181488gOA00);
                    }
                    C6TP c6tp = c6sr.A0w;
                    C24750yX.A0G(c181488gOA00, 0);
                    Message message2 = c181488gOA00.A03;
                    boolean zContains = c6tp.A00.contains(new C10230Ou(message2.A1f, message2.A1q));
                    C8Z6 c8z62 = new C8Z6(c181488gOA00);
                    c8z62.A00();
                    c8z62.A0b = zContains;
                    builder2.add((Object) new C181488gO(c8z62));
                    C7ZQ c7zq = c6sr.A1D;
                    if (c7zq != null) {
                        String str = c7zq.A03;
                        Message message3 = c181488gO.A03;
                        if (Objects.equal(str, message3.A1f) || c7zq.A02 == message3.A05) {
                            c6sr.A1D = A0A(c6sr.A1D, i2);
                        }
                    }
                }
            } else {
                builder2.add((Object) interfaceC22329Ajq);
            }
            if (interfaceC22329Ajq.BBO() == EnumC181448gJ.A0O) {
                i = i2;
            }
        }
        ImmutableList immutableListBuild = builder2.build();
        C181438gI c181438gI = c6sr.A0y.A0L;
        if (c181438gI != null) {
            if (i == -1) {
                builder = ImmutableList.builder();
                builder.addAll(immutableListBuild);
                builder.add((Object) c181438gI);
                immutableListBuild = builder.build();
            }
        } else if (i != -1) {
            builder = ImmutableList.builder();
            builder.addAll(immutableListBuild.subList(0, i));
            builder.addAll(immutableListBuild.subList(i + 1, immutableListBuild.size()));
            immutableListBuild = builder.build();
        }
        C134406So c134406So = c6sr.A22;
        immutableListBuild.size();
        C134396Sn c134396Sn = c134406So.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c134396Sn.A00;
        c1ye.A05("messaging.threadview.oldmessageslogger.OldMessagesLoggerSpec", "markAnnotateUserFlow");
        c1ye.A00();
        C134406So c134406So2 = c6sr.A22;
        immutableListBuild.size();
        C134396Sn c134396Sn2 = c134406So2.A00.A00;
        atomicInteger.getAndIncrement();
        C1YE c1ye2 = c134396Sn2.A00;
        c1ye2.A05("messaging.threadview.oldmessageslogger.OldMessagesLoggerSpec", "maybeEndQPLEvent");
        c1ye2.A00();
        ((C140836iM) c6sr.A1z.get()).A00 = immutableListBuild;
        c6sr.hashCode();
        immutableListBuild.hashCode();
        immutableListBuild.size();
        boolean z3 = A03(c6sr).A01 != null ? A03(c6sr).A01.A03 : true;
        ((MessagingPerformanceLogger) c6sr.A2n.get()).A0g("litho_components_generation_start");
        ComponentsSystrace.A01("ThreadViewMessagesFragment.configureMessageListToReflectRowItems");
        C134476Sv c134476Sv = c6sr.A0y;
        ThreadKey threadKey = c6sr.A0g;
        Capabilities capabilities = c6sr.A1M;
        if (c6sr.A1D == null && c6sr.A11 == null) {
            z = true;
            if (!z3) {
            }
        } else {
            z = false;
        }
        c134476Sv.A08(threadKey, capabilities, immutableListBuild, runnable, z, true);
        ComponentsSystrace.A00();
        C134406So c134406So3 = c6sr.A22;
        immutableListBuild.size();
        C134396Sn c134396Sn3 = c134406So3.A00.A00;
        atomicInteger.getAndIncrement();
        C1YE c1ye3 = c134396Sn3.A00;
        c1ye3.A05("messaging.threadview.oldmessageslogger.OldMessagesLoggerSpec", "maybeFinishEndToEndUserFlow");
        c1ye3.A00();
        c6sr.A1K.setVisibility(immutableListBuild.isEmpty() ? 0 : 8);
        User user2 = c6sr.A0q.A0I.A04;
        if (user2 != null && (immutableList2 = user2.A0t) != null && immutableList2.contains(FL3.COMMERCE_NUX_ENABLED) && (user = c6sr.A0q.A0I.A04) != null && user.A1e && (A03(c6sr).A01 == null || A03(c6sr).A01.A01.isEmpty())) {
            c6sr.A1K.setVisibility(8);
            User user3 = c6sr.A0q.A0I.A04;
            if (user3 == null || (num = user3.A0z) == null || num != C0RG.A00) {
                c6sr.A2I.get();
                AbstractC93734aB.A1P(c6sr);
                AnonymousClass066.A00(c6sr.A0g);
            }
        }
        A0r(c6sr, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0p(C6SR c6sr, String str) throws Resources.NotFoundException {
        ThreadKey threadKey;
        boolean z;
        EnumC28021Bz enumC28021Bz;
        if (c6sr.A0a == null || (threadKey = c6sr.A0g) == null) {
            return;
        }
        if (str.equals("initial_setup") && (enumC28021Bz = c6sr.A14) != null && enumC28021Bz == EnumC28021Bz.A1p && ThreadKey.A0q(threadKey)) {
            z = true;
            if (!C18P.A1Q(98344)) {
            }
        } else {
            z = false;
        }
        C136646ar c136646ar = c6sr.A0a;
        ThreadKey threadKey2 = c6sr.A0g;
        ThreadSummary threadSummary = A03(c6sr).A02;
        C60O c60oA02 = c6sr.A0n;
        if (c60oA02 == null) {
            c60oA02 = A02(c6sr);
        }
        C60X c60x = c60oA02.A08().A07;
        c136646ar.A1t(A03(c6sr).A01, threadKey2, threadSummary, A03(c6sr).A04, c6sr.A1M, c60x, str, z);
        if (c6sr.A0c == null) {
            c6sr.A0a.A1c();
            return;
        }
        c6sr.A1c();
        c6sr.A0a.A1p(c6sr.A0c);
        c6sr.A0c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0q(C6SR c6sr, boolean z) {
        if (c6sr.A1E != null) {
            List list = c6sr.A1Q;
            if (list != null) {
                ThreadKey threadKey = c6sr.A0g;
                MontageBucketInfo montageBucketInfo = (ThreadKey.A0m(threadKey) || ThreadKey.A0b(threadKey)) ? null : (MontageBucketInfo) list.get(0);
                c6sr.A1E.A00.A0Y.D1S(montageBucketInfo);
            }
        }
        if (c6sr.A0q != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            List<MontageBucketInfo> list2 = c6sr.A1Q;
            if (list2 != null) {
                for (MontageBucketInfo montageBucketInfo2 : list2) {
                    C6GH c6gh = (C6GH) c6sr.A3v.get();
                    FbUserSession fbUserSession = c6sr.A0F;
                    AnonymousClass066.A00(fbUserSession);
                    MontageBucketPreview montageBucketPreviewA0A = c6gh.A0A(fbUserSession, montageBucketInfo2);
                    if (montageBucketPreviewA0A != null && montageBucketPreviewA0A.A0B) {
                        builder.add((Object) montageBucketPreviewA0A);
                    }
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C6TQ c6tq = c6sr.A0q;
            C24750yX.A0G(immutableListBuild, 0);
            c6tq.A0G.A05 = immutableListBuild;
        }
        if (z) {
            return;
        }
        A0c(c6sr);
    }

    public static void A0r(C6SR c6sr, boolean z) {
        C181708gt c181708gtA06;
        if (c6sr.getContext() == null || (c181708gtA06 = c6sr.A06()) == null || !c181708gtA06.A03) {
            return;
        }
        long jA00 = (C2A7.A00(c181708gtA06.A00) + 60000) - C18P.A0D(c6sr.A3n);
        if (jA00 > 0) {
            AbstractC93734aB.A0I(c6sr.A3I).postDelayed(new KST(c6sr), jA00);
        } else if (z) {
            AbstractC93734aB.A0I(c6sr.A3I).post(new KSU(c6sr));
        } else {
            A0c(c6sr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:283:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0s(C6SR c6sr, boolean z) {
        C134346Si c134346Si;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        String str;
        String str2;
        String str3 = null;
        ThreadKey threadKey2 = c6sr.A0g;
        C24750yX.A0G(threadKey2, 0);
        ThreadSummary threadSummary2 = A03(c6sr).A02;
        MessagesCollection messagesCollection = A03(c6sr).A01;
        NavigationTrigger navigationTrigger = c6sr.A0j;
        PlatformRefParams platformRefParams = c6sr.A1G.A00;
        MigColorScheme migColorSchemeB0P = ((InterfaceC187048r6) c6sr.A3E.get()).B0P();
        C0X0 childFragmentManager = c6sr.mHost != null ? c6sr.mChildFragmentManager : c6sr.getChildFragmentManager();
        ThreadViewMessagesInitParams threadViewMessagesInitParams = c6sr.A12;
        if (threadViewMessagesInitParams != null && (str2 = threadViewMessagesInitParams.A0H) != null) {
            str3 = str2;
        }
        C6ZH c6zh = c6sr.A0z;
        FbUserSession fbUserSession = c6sr.A0F;
        AnonymousClass066.A00(fbUserSession);
        C181718gu c181718gu = new C181718gu(childFragmentManager, platformRefParams, messagesCollection, threadKey2, threadSummary2, navigationTrigger, migColorSchemeB0P, str3);
        for (C181728gv c181728gv : c6zh.A03) {
            if (!((Boolean) AbstractC272018e.A09(c181728gv.A00.A00.A00, 98344)).booleanValue()) {
                C48332Ba c48332Ba = (C48332Ba) c181728gv.A06.A00.get();
                ThreadKey threadKey3 = c181718gu.A03;
                User userA00 = c48332Ba.A00(ThreadKey.A0R(threadKey3));
                if (userA00 != null && userA00.A0D() && !userA00.A1k && ((threadSummary = c181718gu.A04) == null || threadSummary.A1p == null)) {
                    NavigationTrigger navigationTrigger2 = c181718gu.A05;
                    if (navigationTrigger2 != null) {
                        String str4 = navigationTrigger2.A05;
                        if ("fb_page_cta_newsfeed_sponsored_bypasslp".equalsIgnoreCase(str4) || "instagram_ctm_ad_cta_bypass_landing_page".equalsIgnoreCase(str4) || AbstractC36434HSp.A00(325).equalsIgnoreCase(str4)) {
                        }
                    }
                    if (!userA00.A2C) {
                        if (navigationTrigger2 == null || (str = navigationTrigger2.A05) == null || !AbstractC18130li.A0V(str, "_page_smcta_thread_creation", false)) {
                            C273418w.A0G(c181728gv.A02);
                            if (threadSummary == null || !threadSummary.A2C) {
                            }
                        }
                    }
                    MessagesCollection messagesCollection2 = c181718gu.A02;
                    if (messagesCollection2 != null) {
                        ImmutableList immutableList = messagesCollection2.A01;
                        if (!immutableList.isEmpty()) {
                            if (messagesCollection2.A02) {
                                if (!immutableList.isEmpty()) {
                                    for (int size = immutableList.size() - 1; size >= 0; size--) {
                                        if (!C2A7.A0I(AbstractC93734aB.A0i(immutableList, size))) {
                                            break;
                                        }
                                    }
                                    if (z) {
                                        break;
                                    }
                                }
                            }
                            c6zh.A02.setVisibility(8);
                            c134346Si = C134346Si.A04;
                        } else if (z) {
                            C134346Si c134346Si2 = c181728gv.A07;
                            C6ZI c6zi = c6zh.A00;
                            if (c6zi.A01 == null || (threadKey = c6zi.A02) == null || !c6zi.A03.equals(c134346Si2) || !threadKey.equals(threadKey3) || c6zi.A04 != c181718gu.A06 || c6zh.A00.A00) {
                                c6zh.A00 = C6ZH.A00(fbUserSession, c181728gv, c6zh.A00, c6zh, c134346Si2, c181718gu);
                            } else {
                                c6zh.A02.setVisibility(0);
                            }
                            c134346Si = c6zh.A00.A03;
                        } else {
                            c6zh.A02.setVisibility(8);
                            c134346Si = C134346Si.A04;
                        }
                    }
                    c6sr.A10 = c134346Si;
                }
            }
        }
        c6zh.A02.setVisibility(8);
        c134346Si = C134346Si.A04;
        c6sr.A10 = c134346Si;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0t(C6SR c6sr, boolean z) throws Resources.NotFoundException {
        boolean z2;
        LinearLayout linearLayout;
        float f;
        if (c6sr.A1E != null) {
            C0M4 c0m4 = c6sr.A1F.A0A;
            C40191pC c40191pC = (C40191pC) c0m4.get();
            synchronized (c40191pC) {
                View view = c40191pC.A00;
                if (view != null) {
                    z2 = view.getVisibility() == 0;
                }
            }
            if ((z2 && ((C40191pC) c0m4.get()).A02().BWh()) || c6sr.A3X.BVH() || !z) {
                linearLayout = c6sr.A1E.A00.A06;
                if (linearLayout == null) {
                    return;
                } else {
                    f = 0.0f;
                }
            } else {
                C34231dc c34231dc = c6sr.A1E.A00;
                int dimensionPixelSize = c34231dc.requireContext().getResources().getDimensionPixelSize(2132344832);
                linearLayout = c34231dc.A06;
                if (linearLayout == null) {
                    return;
                } else {
                    f = dimensionPixelSize;
                }
            }
            linearLayout.setElevation(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0u(C6SR c6sr, boolean z, boolean z2) {
        boolean z3;
        ThreadKey threadKey;
        ListenableFuture listenableFutureBeC;
        if (z || c6sr.A1S) {
            c6sr.A1S = false;
            if (((C34581eE) c6sr.A2v.get()).A00() && c6sr.A0g != null) {
                User user = A03(c6sr).A04;
                if (user == null) {
                    z3 = false;
                    threadKey = c6sr.A0g;
                    if (!ThreadKey.A0q(threadKey)) {
                        boolean z4 = threadKey.A1X() ? false : true;
                        if (z3 && z4) {
                            User user2 = A03(c6sr).A04;
                            C177578Vt c177578Vt = (C177578Vt) c6sr.A3J.get();
                            FbUserSession fbUserSession = c6sr.A0F;
                            if (fbUserSession == null) {
                                AnonymousClass066.A00(fbUserSession);
                                throw C0RU.createAndThrow();
                            }
                            InterfaceC76673fl interfaceC76673fl = c177578Vt.A00.A00.A00;
                            User user3 = (User) AbstractC272018e.A09(interfaceC76673fl, 66265);
                            if (user3 == null) {
                                listenableFutureBeC = C1FJ.A01;
                                C24750yX.A0C(listenableFutureBeC);
                            } else {
                                c177578Vt.A01.A00.get();
                                AnonymousClass443 anonymousClass443 = (AnonymousClass443) C1C7.A03(interfaceC76673fl, fbUserSession, 65743);
                                String str = user3.A17;
                                C24750yX.A0C(str);
                                listenableFutureBeC = anonymousClass443.BeC(str);
                            }
                            ListenableFuture listenableFutureBeC2 = ((AnonymousClass443) c6sr.A0U.get()).BeC(user2.A17);
                            C1E6.A05(listenableFutureBeC, listenableFutureBeC2).A01(new Callable() { // from class: X.8Vu
                                public final /* synthetic */ ListenableFuture A01;
                                public final /* synthetic */ ListenableFuture A02;
                                public final /* synthetic */ boolean A03;

                                public C8Vu(ListenableFuture listenableFutureBeC3, ListenableFuture listenableFutureBeC22, boolean z22) {
                                    listenableFuture = listenableFutureBeC3;
                                    listenableFuture = listenableFutureBeC22;
                                    z = z22;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:54:0x002d  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x0039  */
                                @Override // java.util.concurrent.Callable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public /* bridge */ /* synthetic */ Object call() {
                                    ImmutableList immutableListBuild;
                                    boolean z5;
                                    boolean z6;
                                    MontageBucketInfo montageBucketInfo = (MontageBucketInfo) AbstractC85763z2.A00(listenableFuture);
                                    Object objA00 = AbstractC85763z2.A00(listenableFuture);
                                    if (objA00 != null) {
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        builder.add(objA00);
                                        immutableListBuild = builder.build();
                                    } else {
                                        immutableListBuild = null;
                                    }
                                    C6SR c6sr2 = this.A00;
                                    ImmutableSet immutableSet = C6SR.A4C;
                                    MontageBucketInfo montageBucketInfo2 = c6sr2.A0h;
                                    if (montageBucketInfo2 != null) {
                                        z5 = montageBucketInfo2.A02.isEmpty();
                                    }
                                    if (montageBucketInfo != null) {
                                        z6 = montageBucketInfo.A02.isEmpty();
                                    }
                                    List list = c6sr2.A1Q;
                                    boolean z7 = true;
                                    if (list != null) {
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            if (!((MontageBucketInfo) it.next()).A02.isEmpty()) {
                                                z7 = false;
                                                break;
                                            }
                                        }
                                    }
                                    boolean z8 = true;
                                    if (immutableListBuild != null) {
                                        Iterator<E> it2 = immutableListBuild.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            if (!((MontageBucketInfo) it2.next()).A02.isEmpty()) {
                                                z8 = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z5 || !z6 || !z7 || !z8) {
                                        c6sr2.A0h = montageBucketInfo;
                                        c6sr2.A1Q = immutableListBuild;
                                        C6SR.A0q(c6sr2, z);
                                        return null;
                                    }
                                    c6sr2.A1Q = null;
                                    C6TQ c6tq = c6sr2.A0q;
                                    ImmutableList immutableListM410of = ImmutableList.m410of();
                                    C24750yX.A0G(immutableListM410of, 0);
                                    c6tq.A0G.A05 = immutableListM410of;
                                    return null;
                                }
                            }, C1E5.A01);
                            return;
                        }
                    }
                } else if (c6sr.A0F != null) {
                    c6sr.A37.get();
                    if (!C54932cd.A00(c6sr.A0F)) {
                        if (!user.A0D()) {
                            if (!user.A1l && !user.A1i) {
                                boolean zA01 = ((C57772iK) c6sr.A0S.get()).A01(user.A0n);
                                z3 = true;
                                if (zA01) {
                                }
                                threadKey = c6sr.A0g;
                                if (!ThreadKey.A0q(threadKey)) {
                                }
                            }
                        }
                    }
                }
            }
            if (c6sr.A0h == null && c6sr.A1Q == null) {
                return;
            }
            c6sr.A0h = null;
            c6sr.A1Q = null;
            A0q(c6sr, z22);
        }
    }

    public static void A0v(C6SR c6sr, boolean z, boolean z2) {
        if (A13(c6sr)) {
            A0w(c6sr, true, z2, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x000f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0030 A[PHI: r3
      0x0030: PHI (r3v4 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v5 boolean) binds: [B:118:0x0017, B:119:0x0019, B:116:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0w(C6SR c6sr, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        C181708gt c181708gtA06 = c6sr.A06();
        if (c181708gtA06 != null) {
            z4 = c181708gtA06.A02.isEmpty() ? false : true;
        }
        boolean z7 = true;
        if (!z4) {
            z5 = true;
            if (!z3) {
                z5 = false;
                if (!z4 || z3) {
                    z7 = false;
                } else if (z) {
                    ((Handler) c6sr.A3I.get()).postDelayed(new RunnableC21578ASc(c6sr, z2), 1000L);
                    return;
                }
            }
        }
        if (z2 || z5 || z7) {
            A0c(c6sr);
            C181138fg c181138fgA04 = A04(c6sr);
            C181708gt c181708gtA062 = c6sr.A06();
            if (c181708gtA062 != null) {
                z6 = c181708gtA062.A02.isEmpty() ? false : true;
            }
            c181138fgA04.A04 = z6;
            if (A03(c6sr).A07 && z5) {
                c6sr.A45.get();
                FbUserSession fbUserSession = c6sr.A0F;
                if (fbUserSession != null) {
                    ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316993619505102L);
                    if (!z2 || !c6sr.isResumed() || !c6sr.isVisible()) {
                        return;
                    }
                    C136086Zo c136086Zo = (C136086Zo) c6sr.A3A.get();
                    fbUserSession = c6sr.A0F;
                    if (fbUserSession != null) {
                        if (c136086Zo.A03(fbUserSession).size() > 0) {
                            ((C114775aW) c6sr.A2r.get()).A0C("typing");
                            return;
                        } else {
                            ((QuickPerformanceLogger) c6sr.A31.get()).markerEnd(1072834769, (short) 4);
                            return;
                        }
                    }
                }
                AnonymousClass066.A00(fbUserSession);
                throw C0RU.createAndThrow();
            }
        }
    }

    private boolean A0x() {
        ThreadSummary threadSummary;
        if (this.A26 == null) {
            this.A26 = (C31481Sx) AbstractC272018e.A05(68485);
        }
        if (C31481Sx.A00() || (threadSummary = A03(this).A02) == null) {
            return false;
        }
        return threadSummary.A2L;
    }

    private boolean A0y() {
        C136426aV c136426aVA00;
        C0M4 c0m4 = this.A2U;
        C136426aV c136426aVA002 = C135466Wr.A00((C135466Wr) c0m4.get());
        return c136426aVA002 != null && c136426aVA002.A0L && (c136426aVA00 = C135466Wr.A00((C135466Wr) c0m4.get())) != null && c136426aVA00.A1Z();
    }

    private boolean A0z() {
        if (!this.mUserVisibleHint || !isVisible()) {
            return false;
        }
        Fragment fragment = this.mParentFragment;
        return fragment == null || !fragment.isHidden();
    }

    private boolean A10() {
        C34331dm c34331dm = (C34331dm) this.A2B.get();
        FbUserSession fbUserSession = this.A0F;
        if (fbUserSession != null) {
            return c34331dm.A03(fbUserSession, 42) && !A14(this);
        }
        AnonymousClass066.A00(fbUserSession);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A11() {
        C134346Si c134346Si;
        FbUserSession fbUserSession;
        Enum r1;
        Enum r0;
        if (!this.A0q.A02() && !this.A1d && ((c134346Si = this.A10) == null || C0RG.A01 != c134346Si.A00)) {
            if (A0x() || A14(this)) {
                this.A0J = TriState.NO;
                this.A0E = C2MO.A09;
                return false;
            }
            if ((A03(this).A02 != null && ThreadKey.A0a(A03(this).A02.A0i)) || this.A0g == null) {
                return true;
            }
            User user = A03(this).A04;
            if (user == null) {
                AtomicReference atomicReference = this.A4B;
                atomicReference.set(true);
                fbUserSession = this.A0F;
                if (fbUserSession != null) {
                    AnonymousClass066.A00(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321855522490764L) && this.A2A == C02P.A0X) {
                    r1 = this.A0J;
                    r0 = TriState.NO;
                } else if (this.A0J == TriState.NO) {
                    if ((AbstractC93734aB.A0k(this) == null ? this.A0E : AbstractC93734aB.A0k(this).Adv()) != C2MO.A05) {
                        return false;
                    }
                    if (!Boolean.TRUE.equals(atomicReference.get())) {
                        return true;
                    }
                } else {
                    r1 = this.A0E;
                    r0 = C2MO.A02;
                }
                if (r1 == r0) {
                    return false;
                }
                if (!Boolean.TRUE.equals(atomicReference.get())) {
                }
            } else if (!user.A1k) {
                if (user.A0D()) {
                    return true;
                }
                AtomicReference atomicReference2 = this.A4B;
                atomicReference2.set(true);
                fbUserSession = this.A0F;
                if (fbUserSession != null) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:357:0x0314  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A12(final Parcelable parcelable, MotionEvent motionEvent, final View view, InterfaceC22329Ajq interfaceC22329Ajq, C6SR c6sr) {
        float[] fArr;
        String str;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Long click on ");
        sbA0k.append(interfaceC22329Ajq.BBO());
        sbA0k.append(": ");
        sbA0k.append(interfaceC22329Ajq.Auf());
        C134986Uu.A00(c6sr.A2F, sbA0k.toString());
        if (motionEvent != null) {
            fArr = new float[2];
            if (view == null || EnumC40731qI.A02 != c6sr.A1N) {
                fArr[0] = motionEvent.getRawX();
                fArr[1] = motionEvent.getRawY();
            } else {
                ((D4T) c6sr.A3k.get()).A00(motionEvent, view, fArr);
            }
        } else {
            fArr = null;
        }
        if (!c6sr.isAdded() || !C0A8.A01(c6sr.getChildFragmentManager())) {
            str = "onItemLongClicked: long click menu disabled due to !isAdded()\n        || !FragmentManagerHacks.isSafeToCommitStatefulTransactions";
        } else if (interfaceC22329Ajq instanceof C181488gO) {
            final C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
            final Message message = c181488gO.A03;
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA11 = c118275hOA0y.A11()) == null || !A4C.contains(c118285hPA11.A0t(3575610))) {
                C6TQ c6tq = c6sr.A0q;
                final Capabilities capabilities = c6sr.A1M;
                C24750yX.A0G(capabilities, 6);
                final C134776Tz c134776Tz = c6tq.A07;
                C205929pn c205929pn = (C205929pn) c134776Tz.A0K.get();
                FbUserSession fbUserSession = c134776Tz.A06;
                C0M4 c0m4 = c205929pn.A00.A00;
                if (!C18N.A0W(c0m4).isMarkerOn(5505181)) {
                    C18N.A0W(c0m4).markerStart(5505181, "entry_point", "forward_longclick");
                }
                InterfaceC1519378y interfaceC1519378y = c134776Tz.A0X;
                ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y);
                boolean z = false;
                if ((threadSummaryA00 == null || !C2TH.A04(threadSummaryA00) || threadSummaryA00.A2W) && !Boolean.TRUE.equals(message.A1F) && !((C141176j1) c134776Tz.A0G.get()).A02(fbUserSession, threadSummaryA00)) {
                    if (threadSummaryA00 != null && (threadKey = message.A0V) != null) {
                        C139736gO c139736gO = (C139736gO) c134776Tz.A0H.get();
                        boolean z2 = threadSummaryA00.A2L;
                        C24750yX.A0G(fbUserSession, 0);
                        C139736gO.A05(fbUserSession, c139736gO, threadKey, null, false, z2);
                    }
                    ThreadKey threadKey2 = message.A0V;
                    ThreadSummary threadSummary2 = threadSummaryA00;
                    final boolean z3 = false;
                    if (threadKey2 != null && c181488gO.A04.A02(AbstractC165597oP.A00(698)) && ((!ThreadKey.A0a(threadKey2) || ((threadSummary = c181488gO.A05) != null && threadSummary.A2W)) && message.A08().A02 != C5QL.PERMANENT_FAILURE && !((C4IH) c134776Tz.A0E.get()).A03(C5T5.A02(threadSummaryA00)) && !AbstractC209759yW.A00(fbUserSession, InterfaceC1519378y.A00(interfaceC1519378y)))) {
                        c134776Tz.A07.get();
                        ThreadSummary threadSummaryA002 = InterfaceC1519378y.A00(interfaceC1519378y);
                        if (!C52952Xu.A00(threadSummaryA002) && !C2TH.A0C(threadSummaryA002)) {
                            ThreadSummary threadSummaryA003 = InterfaceC1519378y.A00(interfaceC1519378y);
                            if (threadSummaryA003 != null) {
                                threadSummary2 = threadSummaryA003;
                            } else if (threadSummaryA00 == null) {
                                z3 = true;
                            }
                            if (!threadSummary2.A2M) {
                            }
                        }
                    }
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("rowMessage", message);
                    final C1518378o c1518378o = new C1518378o();
                    c1518378o.A00 = 2132025746;
                    c1518378o.A01 = bundleA0G;
                    C6U6 c6u6 = c134776Tz.A0U;
                    Context context = c134776Tz.A0S.getContext();
                    boolean zD8k = c6u6.D8k(context, parcelable, message, threadSummaryA00, capabilities, false);
                    if (C4IA.A03(message)) {
                        if (zD8k) {
                            c1518378o.A03.add(c6u6.AK6(context, parcelable, message, "forward_longclick"));
                        }
                        C134776Tz.A05(c1518378o, message, c134776Tz);
                    } else {
                        boolean zA1N = AnonymousClass001.A1N(((C182088hX) c134776Tz.A0F.get()).A01(fbUserSession, c181488gO, null) ? 1 : 0);
                        C0M4 c0m42 = c134776Tz.A0I;
                        boolean z4 = ((C182098hY) c0m42.get()).A00(fbUserSession, c181488gO, null);
                        if (!zA1N && !z4) {
                            String str2 = message.A1w;
                            if (str2 != null) {
                                c134776Tz.A0C.get();
                                try {
                                    final float[] fArr2 = fArr;
                                    ((C169467w0) c134776Tz.A0B.get()).A01(fbUserSession, new E91() { // from class: X.ALc
                                        @Override // p000X.E91
                                        public final void BwT(boolean z5, boolean z6) {
                                            C134776Tz c134776Tz2 = c134776Tz;
                                            boolean z7 = z3;
                                            C1518378o c1518378o2 = c1518378o;
                                            Message message2 = message;
                                            C181488gO c181488gO2 = c181488gO;
                                            C134776Tz.A03(parcelable, view, c1518378o2, message2, c134776Tz2, c181488gO2, capabilities, Boolean.valueOf(z7), Boolean.valueOf(z6), fArr2);
                                        }
                                    }, str2, false, false);
                                    return true;
                                } catch (NumberFormatException unused) {
                                    C134776Tz.A03(parcelable, view, c1518378o, message, c134776Tz, c181488gO, capabilities, Boolean.valueOf(z3), null, fArr);
                                    return true;
                                }
                            }
                            if (threadKey2 != null) {
                                C0M4 c0m43 = c134776Tz.A0N;
                                if (((C183858kx) c0m43.get()).A00(fbUserSession, threadKey2, threadSummaryA00)) {
                                    c0m43.get();
                                    if (C18N.A1X(C1CO.A0A(fbUserSession), 36320811847271291L)) {
                                        final float[] fArr3 = fArr;
                                        ((C27647CzI) c134776Tz.A0M.get()).A05(threadKey2, new Function1() { // from class: X.AWB
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                final C134776Tz c134776Tz2 = c134776Tz;
                                                final boolean z5 = z3;
                                                final C1518378o c1518378o2 = c1518378o;
                                                final Message message2 = message;
                                                final C181488gO c181488gO2 = c181488gO;
                                                final Parcelable parcelable2 = parcelable;
                                                final float[] fArr4 = fArr3;
                                                final View view2 = view;
                                                final Capabilities capabilities2 = capabilities;
                                                c134776Tz2.A05 = C18O.A1T(AnonymousClass001.A01(obj));
                                                c134776Tz2.A0Y.execute(new Runnable() { // from class: X.AVf
                                                    public static final String __redex_internal_original_name = "ThreadItemContextMenuHandler$$ExternalSyntheticLambda0";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C134776Tz c134776Tz3 = c134776Tz2;
                                                        boolean z6 = z5;
                                                        C1518378o c1518378o3 = c1518378o2;
                                                        Message message3 = message2;
                                                        C181488gO c181488gO3 = c181488gO2;
                                                        C134776Tz.A03(parcelable2, view2, c1518378o3, message3, c134776Tz3, c181488gO3, capabilities2, Boolean.valueOf(z6), null, fArr4);
                                                    }
                                                });
                                                return C0Es.A00;
                                            }
                                        });
                                        return true;
                                    }
                                }
                            }
                            C134776Tz.A03(parcelable, view, c1518378o, message, c134776Tz, c181488gO, capabilities, Boolean.valueOf(z3), null, fArr);
                            return true;
                        }
                        if (!c181488gO.A0a && ((C182098hY) c0m42.get()).A00(fbUserSession, c181488gO, null)) {
                            z = true;
                        }
                        if (zD8k) {
                            c1518378o.A03.add(c6u6.AK6(context, parcelable, message, "forward_longclick"));
                        }
                        if (z) {
                            GSX gsx = new GSX();
                            gsx.A02 = FN2.A0f.f1747id;
                            gsx.A01 = ((C45761zk) C272118f.A01(16710)).A04(EnumC34131dQ.A1h);
                            gsx.A03 = 2132025736;
                            C1518378o.A01(gsx, c1518378o, "report_app_attribution");
                        }
                        if (!zD8k && !z) {
                            return true;
                        }
                        if (z4) {
                            GSX gsx2 = new GSX();
                            gsx2.A02 = FN2.A10.f1747id;
                            gsx2.A03 = 2132025754;
                            C1518378o.A01(gsx2, c1518378o, "Why this is hidden");
                        }
                    }
                    MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                    c134776Tz.A03 = menuDialogFragmentA06;
                    menuDialogFragmentA06.A02 = new AC9(c134776Tz, 1);
                    menuDialogFragmentA06.A0x(c134776Tz.A0W.getChildFragmentManager(), "message_menu_dialog");
                    return true;
                }
                return false;
            }
            AbstractC272018e.A05(147969);
            AbstractC93734aB.A1P(c6sr);
            str = "onItemLongClicked: long click menu disabled due to rtcXmaConfig.shouldDisableLongPressRtcXma()";
        } else {
            str = "onItemLongClicked: long click menu disabled due to rowItem not being RowMessageItem";
        }
        C18960nH.A0F(__redex_internal_original_name, str);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A13(C6SR c6sr) {
        boolean z;
        ThreadKey threadKey;
        ParticipantInfo participantInfo;
        MessagesCollection messagesCollection = A03(c6sr).A01;
        if (messagesCollection != null) {
            if (messagesCollection.A01.size() == 1) {
                Message messageA04 = messagesCollection.A04();
                User user = A03(c6sr).A04;
                z = (user == null || messageA04 == null || (participantInfo = messageA04.A0L) == null || !user.A0n.equals(participantInfo.A0G) || !user.A1e) ? false : true;
            }
        }
        if (z || !A03(c6sr).A07 || (threadKey = c6sr.A0g) == null) {
            return false;
        }
        return !threadKey.A1X() || threadKey.A1H();
    }

    public static boolean A14(C6SR c6sr) {
        if (c6sr.A0g == null) {
            return false;
        }
        c6sr.A3l.get();
        return C51682Qq.A00(String.valueOf(c6sr.A0g.A0w()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        C6XM c6xm;
        int iA1r;
        int iA1t;
        super.A1P(z, z2);
        A0k(this);
        if (!A0z() && (c6xm = this.A18) != null) {
            C134476Sv c134476Sv = this.A0y;
            int iA00 = C6XM.A00(c134476Sv);
            boolean z3 = c134476Sv instanceof InterfaceC182428iC;
            if (z3) {
                iA1r = ((C35874H5m) ((InterfaceC182428iC) c134476Sv)).A00.getFirstVisiblePosition();
            } else {
                if (!(c134476Sv instanceof InterfaceC161507hE)) {
                    throw new IllegalArgumentException();
                }
                iA1r = c134476Sv.A07.A1r();
            }
            c6xm.A00 = iA1r;
            if (z3) {
                iA1t = ((C35874H5m) ((InterfaceC182428iC) c134476Sv)).A00.getLastVisiblePosition();
            } else {
                if (!(c134476Sv instanceof InterfaceC161507hE)) {
                    throw new IllegalArgumentException();
                }
                iA1t = c134476Sv.A07.A1t();
            }
            c6xm.A01 = iA1t;
            for (int i = c6xm.A00; i != -1 && i <= c6xm.A01 && i < iA00; i++) {
                Object objA01 = C6XM.A01(c134476Sv, i);
                if (objA01 != null) {
                    Object objApply = c6xm.A05.apply(objA01);
                    if (c6xm.A07.remove(objApply)) {
                        C6XM.A03(c6xm, objApply);
                    }
                }
            }
            c6xm.A07.clear();
        }
        C180528eM c180528eM = (C180528eM) this.A32.get();
        ThreadKey threadKey = this.A0g;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C180528eM.A02(c180528eM, threadKey);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A3S.onCreate(bundle);
        this.A1R = AnonymousClass016.A01(new C63842us(this, 11));
        C1Dq c1Dq = new C1Dq((C4DX) this.A0G);
        c1Dq.A05(new C187628sF(this, 13), "com.facebook.orca.ACTION_MY_MONTAGE_FBID_ACQUIRED");
        c1Dq.A05(new C187628sF(this, 12), "MONTAGE_MESSAGE_UPDATED_FOR_UI");
        c1Dq.A05(new InterfaceC09450Kv() { // from class: X.6XH
            public C6XH() {
            }

            @Override // p000X.InterfaceC09450Kv
            public void CO9(Context context, Intent intent, C0NL c0nl) {
                int iA00 = C0D8.A00(-551466591);
                Message message = (Message) intent.getParcelableExtra("outgoing_message");
                if (message != null && message.A04() == C2A9.A0A) {
                    C6SR c6sr = this.A00;
                    ImmutableSet immutableSet = C6SR.A4C;
                    C114775aW c114775aW = (C114775aW) c6sr.A2r.get();
                    Context context2 = c6sr.A07;
                    C24750yX.A0G(context2, 0);
                    if (c114775aW.A0D()) {
                        AbstractC93754aD.A13(context2);
                        C271918d c271918dA00 = C271918d.A00(65848);
                        if (AbstractC879047q.A00(context2)) {
                            c271918dA00.get();
                        }
                    }
                    SendError sendErrorA08 = message.A08();
                    String str = message.A1q;
                    Bundle bundleA0G = C18N.A0G();
                    ThreadKey threadKey = c6sr.A0g;
                    bundleA0G.putLong("page_id", ThreadKey.A0q(threadKey) ? threadKey.A05 : -1L);
                    bundleA0G.putString("thread_id", C6SR.A0C(c6sr));
                    if (str != null) {
                        bundleA0G.putString("offline_threading_id", str);
                    }
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putAll(bundleA0G);
                    if (sendErrorA08 != null) {
                        String str2 = sendErrorA08.A03;
                        if (str2 == null) {
                            str2 = sendErrorA08.A02.serializedString;
                        }
                        bundleA0G2.putSerializable("exception", new Throwable(str2));
                    }
                    c6sr.A3B.get();
                }
                C0D8.A01(91858631, iA00);
            }
        }, "com.facebook.orca.ACTION_MESSAGE_TYPE_UPDATED");
        this.A1r = c1Dq.A02();
        C0M4 c0m4 = this.A2n;
        ((MessagingPerformanceLogger) c0m4.get()).A0Q(5505049, A01(), "onFragmentCreate");
        this.A1r.Cm1();
        if (A10()) {
            this.A1F.A04(new C6XI(this));
            C135206Vq c135206Vq = this.A1F;
            c135206Vq.A01 = new InterfaceC89984Hr() { // from class: X.6XJ
                public C6XJ() {
                }

                @Override // p000X.InterfaceC89984Hr
                public void BrA() throws Resources.NotFoundException {
                    C6SR c6sr = this.A00;
                    C6SR.A0t(c6sr, true);
                    C6V9 c6v9 = c6sr.A0q.A02;
                    if (C6V9.A06(c6v9)) {
                        C6V9.A02(c6v9);
                        C135536Wz c135536WzA00 = C6V9.A00(c6v9);
                        if (c135536WzA00 == null || !c135536WzA00.A1V()) {
                            return;
                        }
                        c135536WzA00.A0H = true;
                        if (c135536WzA00.A0I) {
                            C135536Wz.A02(c135536WzA00);
                        }
                    }
                }

                @Override // p000X.InterfaceC89984Hr
                public void BrB(View view, Class cls) throws Resources.NotFoundException {
                    C6SR c6sr = this.A00;
                    C6SR.A0t(c6sr, true);
                    C6V9 c6v9 = c6sr.A0q.A02;
                    if (C6V9.A06(c6v9)) {
                        C6V9.A01(c6v9);
                        C135536Wz c135536WzA00 = C6V9.A00(c6v9);
                        if (c135536WzA00 == null || !c135536WzA00.A1V()) {
                            return;
                        }
                        c135536WzA00.A0H = false;
                        if (c135536WzA00.A0I) {
                            C135536Wz.A02(c135536WzA00);
                        }
                    }
                }
            };
            c135206Vq.A03((InterfaceC187048r6) this.A3E.get());
            this.A1F.A00 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        }
        A0D();
        this.A1G.A03 = new Object() { // from class: X.6XL
            public C6XL() {
            }
        };
        ((MessagingPerformanceLogger) c0m4.get()).A0R(5505049, A01(), (short) 44);
        C186188pa c186188pa = this.A0N;
        C187318rZ c187318rZ = new C187318rZ(this, 13);
        AbstractC272018e.A0F(c186188pa);
        try {
            C6XM c6xm = new C6XM(c187318rZ);
            AbstractC272018e.A0D();
            this.A18 = c6xm;
            c6xm.A08(((C6XN) this.A2P.get()).A00);
            C6XM c6xm2 = this.A18;
            C0M4 c0m42 = this.A2X;
            c6xm2.A08(((C6XO) c0m42.get()).A04);
            C6XM c6xm3 = this.A18;
            C6XP c6xp = ((C6XO) c0m42.get()).A03;
            ArrayList arrayList = c6xm3.A06;
            if (!arrayList.contains(c6xp)) {
                arrayList.add(c6xp);
            }
            this.A18.A08(((C6XR) this.A2H.get()).A02);
            this.A18.A08(((C6XT) this.A3O.get()).A00);
            this.A18.A08(((C6XU) this.A0O.get()).A03);
            this.A18.A03 = false;
            this.A0K = new InterfaceC76143eZ() { // from class: X.6XV
                public C6XV() {
                }

                @Override // p000X.InterfaceC76143eZ
                public void onAfterDialtoneStateChanged(boolean z, Context context) {
                    ImmutableSet immutableSet = C6SR.A4C;
                }

                @Override // p000X.InterfaceC76143eZ
                public void onBeforeDialtoneStateChanged(boolean z) {
                }
            };
            ((AbstractC90794Lp) this.A2Q.get()).A0K(this.A0K);
            ((C6XO) c0m42.get()).A01 = this.A0y;
            C6XW c6xw = (C6XW) this.A3j.get();
            FbUserSession fbUserSession = this.A0F;
            C4GU c4gu = this.A48;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(c4gu, 1);
            C64B.A00(C6XW.A00(c6xw)).CmX(c4gu, C64B.A01(fbUserSession, C5U1.A09));
            this.A3B.get();
            new Bundle();
            this.A3t.get();
            ((C135586Xg) C1C7.A04(this.A0F, 81975)).A00(this, "msgr_thread_view_messages");
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public void A1X() {
        if (A11()) {
            EnumC84483wH enumC84483wH = this.A0b;
            EnumC84483wH enumC84483wH2 = EnumC84483wH.A04;
            if (enumC84483wH == enumC84483wH2) {
                View view = this.A09;
                AnonymousClass066.A00(view);
                if (view.getVisibility() != 8) {
                    return;
                }
            }
            View view2 = this.A09;
            AnonymousClass066.A00(view2);
            view2.setVisibility(0);
            A0K(enumC84483wH2);
            this.A0b = enumC84483wH2;
            this.A0A.requestFocus();
            ((InputMethodManager) this.A2a.get()).hideSoftInputFromWindow(this.A0A.getWindowToken(), 0);
        }
    }

    public void A1Y() throws Resources.NotFoundException {
        if (this.A0a == null) {
            C0A7 c0a7 = new C0A7(this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager());
            c0a7.A0O(new C136646ar(), R.id._name_removed__res_0x7f0b0e20);
            c0a7.A09();
            A0E();
        }
    }

    public void A1Z() {
        ThreadSummary threadSummary;
        AbstractC93734aB.A0I(this.A3I).removeCallbacks(this.A3Z);
        this.A1h = false;
        this.A1g = false;
        ((View) this.A0a.A0B).setVisibility(0);
        this.A0a.A1d();
        this.A11 = null;
        this.A0q.A02.A07();
        A0c(this);
        C135996Ze c135996Ze = this.A0t;
        if (c135996Ze == null || c135996Ze.A01 == null) {
            return;
        }
        C136016Zg c136016Zg = c135996Ze.A0C;
        if (C136016Zg.A03(c136016Zg)) {
            C136016Zg.A02(c136016Zg);
        }
        C136026Zh c136026Zh = c135996Ze.A0D;
        if (c136026Zh != null && (threadSummary = c136026Zh.A00) != null && ThreadKey.A0k(threadSummary.A0i)) {
            C136026Zh.A00(c136026Zh);
        }
        C136036Zi c136036Zi = c135996Ze.A0B;
        c136036Zi.A07 = false;
        C136036Zi.A02(c136036Zi);
        C136046Zj c136046Zj = c135996Ze.A0F;
        c136046Zj.A04 = false;
        C136046Zj.A01(c136046Zj);
        UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
        if (unopenedContentPillController != null) {
            unopenedContentPillController.onLeaveSearchInChat();
        }
    }

    public void A1a() {
        C02M.A05("ThreadViewMessagesFragment.maybeScrollRVToBottom", 1644410463);
        try {
            C134476Sv c134476Sv = this.A0y;
            if (c134476Sv.A0N != null && c134476Sv.A07.A0W() != 0) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    c134476Sv.A0u.run();
                } else {
                    c134476Sv.A04.post(c134476Sv.A0u);
                }
            }
            C02M.A00(-2084318054);
        } catch (Throwable th) {
            C02M.A00(1128425071);
            throw th;
        }
    }

    public void A1b() {
        User userA02;
        C154917Le c154917Le;
        C154917Le c154917Le2;
        long j;
        int i;
        C7T8 c7t8;
        boolean zBooleanValue;
        if (this.A1f) {
            this.A1f = false;
            this.A1Q = null;
            this.A1S = true;
            this.A3R.A02();
            this.A3S.CZb(this.A0g);
            this.A0q.A07.A09();
            ((C136086Zo) this.A3A.get()).A05(AbstractC93734aB.A0M(this), false);
            this.A1T = false;
            this.A1U = false;
            Iterator itA10 = AnonymousClass001.A10(C6WT.A02((C6WT) this.A1F.A0G.get()));
            while (itA10.hasNext()) {
                KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager = (KidThreadBannerNotificationsManager) C18P.A0g(itA10);
                if (kidThreadBannerNotificationsManager != null) {
                    synchronized (kidThreadBannerNotificationsManager) {
                        kidThreadBannerNotificationsManager.A02 = null;
                    }
                }
            }
            if (this.A0b == EnumC84483wH.A02) {
                A1X();
            }
            C136646ar c136646ar = this.A0a;
            C137126bg c137126bg = c136646ar.A0N;
            if (c137126bg != null) {
                C137116bf c137116bf = c137126bg.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c137116bf.A0r;
                c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onThreadClosed");
                try {
                    if (c137116bf.A0S == null) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A02("messaging.nativepagereply.core.composerlifecyclewatcher.BusinessInboxComposerLifecycleImplementation");
                        try {
                            try {
                                Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.nativepagereply.plugins.core.BusinessInboxCoreKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i2 = C1Y5.A00;
                                    Boolean boolA00 = C2AN.A00(i2);
                                    zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicIntegerA15, i2);
                                }
                                if (zBooleanValue) {
                                    EBB ebb = c137116bf.A0q;
                                    InterfaceC161447h8 interfaceC161447h8 = c137116bf.A0o;
                                    C24750yX.A0H(ebb, 1, interfaceC161447h8);
                                    BusinessInboxComposerLifecycleImplementation businessInboxComposerLifecycleImplementation = new BusinessInboxComposerLifecycleImplementation();
                                    businessInboxComposerLifecycleImplementation.A01 = ebb;
                                    businessInboxComposerLifecycleImplementation.A00 = interfaceC161447h8;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c137116bf.A0F = businessInboxComposerLifecycleImplementation;
                                    c137116bf.A0S = C1Y5.A02;
                                } else {
                                    c137116bf.A0S = C1Y5.A03;
                                }
                                C18P.A17(c1ye);
                            } catch (Exception e) {
                                c137116bf.A0S = C1Y5.A03;
                                throw e;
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
                    try {
                        if (c137116bf.A0S != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.core.composerlifecyclewatcher.BusinessInboxComposerLifecycleImplementation", "onThreadClosed");
                            try {
                                BusinessInboxComposerLifecycleImplementation businessInboxComposerLifecycleImplementation2 = c137116bf.A0F;
                                C137556cT c137556cT = ((OneLineComposerView) ((C136686aw) businessInboxComposerLifecycleImplementation2.A00).A00).A0k;
                                if (c137556cT != null && (c7t8 = (C7T8) c137556cT.A04.get("business_inbox_replies")) != null && c7t8.A04) {
                                    businessInboxComposerLifecycleImplementation2.A01.BSc("business_inbox_replies");
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }
                        if (C137116bf.A03(c137116bf)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation", "onThreadClosed");
                            PersistentNavigationComposerLifecycleImplementation persistentNavigationComposerLifecycleImplementation = c137116bf.A02;
                            C137826cw c137826cw = (C137826cw) C273418w.A0D(persistentNavigationComposerLifecycleImplementation.A02);
                            FbUserSession fbUserSession = persistentNavigationComposerLifecycleImplementation.A00;
                            if (c137826cw.A04 != null) {
                                C137866d0 c137866d0 = c137826cw.A02;
                                if (c137866d0 == null) {
                                    C24750yX.A0O("buyerPersistentNavigationInterface");
                                    throw C0RU.createAndThrow();
                                }
                                C137856cz c137856cz = c137866d0.A00.A00;
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye2 = c137856cz.A0A;
                                c1ye2.A05("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.buyerpersistentnavigationinterface.BuyerPersistentNavigationInterfaceSpec", "onThreadClosed");
                                try {
                                    if (C137856cz.A02(c137856cz)) {
                                        try {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye2.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation", "onThreadClosed");
                                            try {
                                                BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = c137856cz.A01;
                                                if (buyerPersistentNavigationCartImplementation.A08 != null && buyerPersistentNavigationCartImplementation.A06 != null) {
                                                    C4GJ c4gj = (C4GJ) AbstractC29061Hl.A04(buyerPersistentNavigationCartImplementation.A00, buyerPersistentNavigationCartImplementation.A01, 16585);
                                                    InterfaceC76223ei interfaceC76223ei = buyerPersistentNavigationCartImplementation.A06;
                                                    if (interfaceC76223ei == null) {
                                                        C24750yX.A0O("storedProcedureChangedListener");
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    AbstractC45281yp.A01(interfaceC76223ei, c4gj);
                                                }
                                                C18P.A18(c1ye2);
                                            } catch (Exception e3) {
                                                throw e3;
                                            }
                                        } catch (Throwable th2) {
                                            C18P.A18(c1ye2);
                                            throw th2;
                                        }
                                    }
                                    c1ye2.A00();
                                    c137826cw.A01(fbUserSession);
                                } catch (Throwable th3) {
                                    c1ye2.A00();
                                    throw th3;
                                }
                            }
                            C18P.A18(c1ye);
                        }
                        if (C137116bf.A0C(c137116bf)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.spam.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher", "onThreadClosed");
                            c137116bf.A0H.A00.BSc("business_inbox_spam_instruction");
                            C18P.A18(c1ye);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                } finally {
                    c1ye.A00();
                }
            }
            C137416cF c137416cFA0J = AbstractC93744aC.A0J(c136646ar);
            C181748gx c181748gxA00 = C137416cF.A00(c137416cFA0J);
            QuickReplyContainerView quickReplyContainerView = c181748gxA00.A0B;
            if (quickReplyContainerView != null) {
                AbstractC93754aD.A17(quickReplyContainerView.A03);
            }
            c181748gxA00.A0E = null;
            c181748gxA00.A0J = false;
            c181748gxA00.A0D = null;
            c181748gxA00.A0H = null;
            c181748gxA00.A04 = -1L;
            c181748gxA00.A0I = null;
            c137416cFA0J.A07 = false;
            ThreadViewVideoDialogFragment threadViewVideoDialogFragment = this.A0x;
            if (threadViewVideoDialogFragment != null) {
                threadViewVideoDialogFragment.A10();
                this.A0x = null;
            }
            this.A0e = null;
            C0AH.A0B(this.A0y.A0N, null);
            C135996Ze c135996Ze = this.A0t;
            if (c135996Ze != null && c135996Ze.A01 != null) {
                boolean zA01 = C135996Ze.A01(c135996Ze.A02, c135996Ze);
                c135996Ze.A01 = null;
                c135996Ze.A02 = null;
                c135996Ze.A04 = false;
                c135996Ze.A00 = 0L;
                if (zA01) {
                    C136016Zg c136016Zg = c135996Ze.A0C;
                    c136016Zg.A06 = C18O.A0e();
                    C136016Zg.A01(c136016Zg);
                    c136016Zg.A05 = null;
                    c136016Zg.A07 = false;
                    ((C35301fk) AbstractC29061Hl.A06(c136016Zg.A0A, 68397)).A01(c136016Zg.A0D);
                    c136016Zg.A0F.clear();
                }
                C136026Zh c136026Zh = c135996Ze.A0D;
                if (c136026Zh != null) {
                    if (c136026Zh.A03 && (c154917Le2 = c136026Zh.A01) != null) {
                        AbstractC41102JcB.A01(c154917Le2);
                    }
                    c136026Zh.A03 = false;
                    c136026Zh.A00 = null;
                    ((C35301fk) AbstractC29061Hl.A06(c136026Zh.A04, 68397)).A01(c136026Zh.A06);
                }
                C136036Zi c136036Zi = c135996Ze.A0B;
                c136036Zi.A05 = null;
                c136036Zi.A01 = TriState.UNSET;
                c136036Zi.A00 = 0;
                C136036Zi.A01(c136036Zi);
                ((C35301fk) AbstractC29061Hl.A06(c136036Zi.A0C, 68397)).A01(c136036Zi.A0F);
                C136046Zj c136046Zj = c135996Ze.A0F;
                c136046Zj.A01 = null;
                c136046Zj.A03 = false;
                c136046Zj.A00 = 0;
                if (c136046Zj.A05 && (c154917Le = c136046Zj.A02) != null) {
                    AbstractC41102JcB.A01(c154917Le);
                }
                c136046Zj.A05 = false;
                ((C35301fk) AbstractC29061Hl.A06(c136046Zj.A06, 68397)).A01(c136046Zj.A09);
                UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
                if (unopenedContentPillController != null) {
                    unopenedContentPillController.onThreadClosed();
                }
            }
            ((C135466Wr) this.A2U.get()).AOh(null, C0RG.A1O);
            A0X(this);
            ThreadSummary threadSummaryA0k = AbstractC93734aB.A0k(this);
            C1072752b c1072752b = (C1072752b) this.A1y.get();
            if (threadSummaryA0k != null && (userA02 = c1072752b.A02(threadSummaryA0k.A0i)) != null && userA02.A0D() && !AbstractC93744aC.A1S(this)) {
                C181158fi c181158fi = (C181158fi) this.A1v.get();
                c181158fi.A00 = threadSummaryA0k;
                c181158fi.A01 = userA02;
            }
            this.A0p = C60U.A0A;
            this.A3e.clear();
            this.A0f = null;
            this.A0w.A00.clear();
            if (!this.A1c || this.A0g == null) {
                return;
            }
            this.A2S.get();
        }
    }

    public void A1c() {
        if (A11()) {
            View view = this.A09;
            if (view == null) {
                AnonymousClass066.A00(view);
                throw C0RU.createAndThrow();
            }
            view.setVisibility(0);
            EnumC84483wH enumC84483wH = EnumC84483wH.A02;
            A0K(enumC84483wH);
            this.A0b = enumC84483wH;
            BetterEditTextView betterEditTextView = ((OneLineComposerView) this.A0a.A0B).A0Z.A0Q;
            if ((betterEditTextView instanceof ComposerEditText) && ((ComposerEditText) betterEditTextView).A00) {
                A1a();
            }
        }
    }

    public void A1d(ThreadKey threadKey, C6HV c6hv, MontageComposerFragmentParams.Builder builder, NavigationTrigger navigationTrigger) {
        builder.A0V = C18O.A1W(EnumC40731qI.A02, this.A1N);
        ThreadSummary threadSummaryA0k = AbstractC93734aB.A0k(this);
        if (threadSummaryA0k != null) {
            builder.A06 = threadSummaryA0k;
        }
        if (getContext() != null) {
            AbstractC157367Zs.A00(getContext(), getChildFragmentManager(), threadKey, c6hv, builder, navigationTrigger, this.A0q);
        }
    }

    public void A1e(NavigationTrigger navigationTrigger) {
        this.A0j = navigationTrigger;
        ((C6Wu) this.A0q.A00.A00.get()).A00 = navigationTrigger;
    }

    public void A1f(C60U c60u) {
        if (((Boolean) C272118f.A01(65719)).booleanValue()) {
            ThreadCustomization threadCustomization = c60u.A02;
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) c60u.A06.A02(null, ThreadThemeInfo.class);
            if (threadCustomization == null || threadThemeInfo == null) {
                return;
            }
            ((InterfaceC187048r6) this.A3E.get()).CyA(this.A0g, threadCustomization, threadThemeInfo);
        }
    }

    public void A1g(ThreadViewParams threadViewParams) {
        boolean zAc4;
        int i;
        ThreadKey threadKey;
        TriState triStateValueOf;
        TriState triStateValueOf2;
        long j;
        C02M.A05("ThreadViewMessagesFragment.onThreadOpened", -1832334087);
        try {
            if (this.A1f) {
                i = -499990405;
            } else {
                this.A1f = true;
                if (this.A0g == null) {
                    C18N.A0I(this.A2T).DBR(__redex_internal_original_name, "onThreadOpened called while thread key is null.");
                    i = 1753619187;
                } else {
                    C02M.A05("DelegateeAnnouncer.onThreadOpened", 2083870119);
                    C6SX c6sx = this.A3T;
                    FbUserSession fbUserSession = this.A0F;
                    if (fbUserSession == null) {
                        AnonymousClass066.A00(fbUserSession);
                        throw C0RU.createAndThrow();
                    }
                    if (this.A1N == EnumC40731qI.A03) {
                        zAc4 = false;
                    } else {
                        zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(this.A0g.A17() ? 36321176917853548L : 36321176917656937L);
                    }
                    c6sx.A00(new Runnable() { // from class: X.8f4
                        public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$$ExternalSyntheticLambda2";
                        public final /* synthetic */ ThreadViewParams A00;
                        public final /* synthetic */ C6SR A01;

                        public /* synthetic */ RunnableC180858f4(ThreadViewParams threadViewParams2, C6SR this) {
                            c6sr = this;
                            threadViewParams = threadViewParams2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C6SR c6sr = c6sr;
                            c6sr.A3S.CZo(c6sr.A0g, threadViewParams);
                        }
                    }, zAc4);
                    C02M.A00(-624637146);
                    C02M.A05("ThreadVisibilityLifeCycleAdapter.onThreadKeySet", 908819485);
                    this.A3R.A03(this.A0g);
                    C02M.A00(-592257008);
                    Iterator it = C6WT.A02((C6WT) this.A1F.A0G.get()).entrySet().iterator();
                    while (it.hasNext()) {
                        ((Map.Entry) it.next()).getValue();
                    }
                    this.A0r.A00 = this.A47;
                    C135996Ze c135996Ze = this.A0t;
                    if (c135996Ze != null) {
                        if (threadViewParams2 != null) {
                            threadKey = this.A0g;
                            MessagesCollection messagesCollection = A03(this).A01;
                            triStateValueOf = messagesCollection == null ? TriState.UNSET : TriState.valueOf(messagesCollection.A04);
                            MessagesCollection messagesCollection2 = A03(this).A01;
                            triStateValueOf2 = messagesCollection2 == null ? TriState.UNSET : TriState.valueOf(messagesCollection2.A03);
                            j = threadViewParams2.A07;
                        } else {
                            threadKey = this.A0g;
                            MessagesCollection messagesCollection3 = A03(this).A01;
                            triStateValueOf = messagesCollection3 == null ? TriState.UNSET : TriState.valueOf(messagesCollection3.A04);
                            MessagesCollection messagesCollection4 = A03(this).A01;
                            triStateValueOf2 = messagesCollection4 == null ? TriState.UNSET : TriState.valueOf(messagesCollection4.A03);
                            j = 0;
                        }
                        c135996Ze.A02(triStateValueOf, triStateValueOf2, threadKey, j);
                    }
                    A0F();
                    ((C181158fi) this.A1v.get()).A00 = null;
                    i = 1407679384;
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1652982056);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:594:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x040c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1h(ThreadViewParams threadViewParams, Capabilities capabilities, String str) {
        boolean z;
        ThreadSummary threadSummary;
        ThreadSummary threadSummary2;
        ParticipantInfo participantInfo;
        String string;
        MessagesCollection messagesCollection;
        NavigationTrigger navigationTrigger;
        ThreadKey threadKey;
        ThreadSummary threadSummary3;
        ThreadSummary threadSummary4;
        ThreadKey threadKey2;
        this.A1M = capabilities;
        C6TQ c6tq = this.A0q;
        C24750yX.A0G(capabilities, 0);
        c6tq.A04.A00 = capabilities;
        this.A0o = A02(this).A08();
        if (!this.A1b) {
            this.A27 = true;
            return;
        }
        C0M4 c0m4 = this.A0Z;
        AnonymousClass066.A00(c0m4);
        C179828co c179828co = (C179828co) c0m4.get();
        C60U c60u = this.A0o;
        ThreadSummary threadSummary5 = c60u.A03;
        boolean z2 = c60u.A09;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("event", "setThreadResult");
        jsonObject.addProperty("reason", str);
        String string2 = null;
        if (threadSummary5 != null && (threadKey2 = threadSummary5.A0i) != null) {
            string2 = threadKey2.toString();
        }
        jsonObject.addProperty("thread_key", string2);
        jsonObject.addProperty("is_partial", Boolean.valueOf(z2));
        jsonObject.addProperty("timestampMS", Long.valueOf(((InterfaceC17960lN) c179828co.A00.A00.get()).now()));
        String string3 = jsonObject.toString();
        C24750yX.A0C(string3);
        C179828co.A00(c179828co, string3);
        if (this.A1L.getVisibility() == 0) {
            if (!this.A1d) {
                this.A1k = false;
                this.A1L.setVisibility(8);
            }
            if (this.A0g != null) {
                C94784cC c94784cC = (C94784cC) this.A3G.get();
                FbUserSession fbUserSession = this.A0F;
                AnonymousClass066.A00(fbUserSession);
                c94784cC.A04(fbUserSession, "loading_view_end", this.A0g.A0z().hashCode());
            }
        }
        C135996Ze c135996Ze = this.A0t;
        if (c135996Ze != null && (threadSummary4 = this.A0o.A03) != null) {
            MessagesCollection messagesCollection2 = A03(this).A01;
            TriState triStateValueOf = messagesCollection2 == null ? TriState.UNSET : TriState.valueOf(messagesCollection2.A04);
            MessagesCollection messagesCollection3 = A03(this).A01;
            TriState triStateValueOf2 = messagesCollection3 == null ? TriState.UNSET : TriState.valueOf(messagesCollection3.A03);
            c135996Ze.A02 = threadSummary4;
            ThreadKey threadKey3 = c135996Ze.A01;
            if (threadKey3 != null) {
                if (c135996Ze.A04) {
                    if (C135996Ze.A01(threadSummary4, c135996Ze)) {
                        C136016Zg c136016Zg = c135996Ze.A0C;
                        if (c136016Zg.A05 != null) {
                            c136016Zg.A05 = threadSummary4;
                        }
                        c136016Zg.A04 = triStateValueOf2;
                    }
                    C136026Zh c136026Zh = c135996Ze.A0D;
                    if (c136026Zh != null && c136026Zh.A00 != null) {
                        c136026Zh.A00 = threadSummary4;
                    }
                    C136036Zi c136036Zi = c135996Ze.A0B;
                    if (c136036Zi.A05 != null) {
                        c136036Zi.A05 = threadSummary4;
                        c136036Zi.A02 = triStateValueOf;
                        c136036Zi.A01 = triStateValueOf2;
                        if (c136036Zi.A0A && c136036Zi.A06 == C0RG.A00) {
                            C136036Zi.A00(null, c136036Zi);
                        }
                    }
                    C136046Zj c136046Zj = c135996Ze.A0F;
                    if (c136046Zj.A01 != null) {
                        c136046Zj.A01 = threadSummary4;
                    }
                    UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
                    if (unopenedContentPillController != null) {
                        unopenedContentPillController.onThreadSummaryUpdated(threadSummary4, triStateValueOf, triStateValueOf2);
                    }
                } else if (threadKey3.equals(threadSummary4.A0i)) {
                    C135996Ze.A00(triStateValueOf, triStateValueOf2, threadSummary4, c135996Ze);
                }
            }
        }
        C6XK c6xk = this.A1G;
        ThreadKey threadKey4 = this.A0g;
        User user = A03(this).A04;
        NavigationTrigger navigationTrigger2 = this.A0j;
        String str2 = this.A1P;
        c6xk.A01 = threadKey4;
        c6xk.A04 = user;
        c6xk.A02 = navigationTrigger2;
        c6xk.A05 = str2;
        if (this.A0o.A03 != null) {
            C6HS c6hs = (C6HS) this.A2J.get();
            FbUserSession fbUserSession2 = this.A0F;
            AnonymousClass066.A00(fbUserSession2);
            c6hs.A06(fbUserSession2, this.A0q.A0I.A04, null);
        }
        ThreadSummary threadSummary6 = A03(this).A02;
        if (threadSummary6 == null || (threadSummary3 = this.A0p.A03) == null) {
            z = true;
        } else {
            boolean zEqual = Objects.equal(threadSummary3.A0i, threadSummary6.A0i);
            z = false;
            if (!zEqual) {
            }
        }
        if (z && (navigationTrigger = this.A0j) != null && navigationTrigger.A05.equals("public_channels_direct_join_trigger") && this.A0y.A0N != null && (threadKey = this.A0g) != null && threadKey.A18()) {
            C32798Fc6 c32798Fc6 = (C32798Fc6) C1C7.A04(AbstractC93734aB.A0M(this), 100645);
            Context context = this.A07;
            ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A0y.A0N;
            C0X0 parentFragmentManager = getParentFragmentManager();
            MigColorScheme migColorSchemeB0P = ((InterfaceC187048r6) this.A3E.get()).B0P();
            ThreadKey threadKey5 = this.A0g;
            AnonymousClass066.A00(threadKey5);
            C24750yX.A0G(context, 0);
            AbstractC93764aE.A0k(1, threadViewMessagesRecyclerView, migColorSchemeB0P, threadKey5);
            LL8 ll8A00 = AbstractC33110Fk6.A00(parentFragmentManager, "remove_member");
            Handler handlerA0I = AbstractC93754aD.A0I(c32798Fc6.A06);
            HFE hfe = new HFE(context, threadViewMessagesRecyclerView, ll8A00, threadKey5, c32798Fc6, migColorSchemeB0P);
            C273418w.A0G(c32798Fc6.A01);
            handlerA0I.postDelayed(hfe, C18N.A0B(C1CO.A0B(c32798Fc6.A00, 0), 36603463644093266L));
        }
        if (this.A3f && this.A0I == null) {
            InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) this.A2D.get();
            RunnableC182078hW runnableC182078hW = new Runnable() { // from class: X.8hW
                public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$38";

                public RunnableC182078hW() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C6SR c6sr = this.A00;
                    ImmutableSet immutableSet = C6SR.A4C;
                    FbVpsController fbVpsController = (FbVpsController) c6sr.A2W.get();
                    AnonymousClass066.A00(c6sr.A0F);
                    fbVpsController.A0D();
                }
            };
            Integer num = C0RG.A01;
            this.A0I = interfaceC88614Az.DDo(num, num, runnableC182078hW, "Video Player Service");
        }
        C02M.A05("ThreadViewMessagesFragment.update", 336506918);
        try {
            if (!this.A0o.A09) {
                A0u(this, false, true);
            }
            C02M.A05("ThreadViewMessagesFragment.forceUpdateMessageListState", 1465994608);
            try {
                C60Y c60yA03 = A03(this);
                C180528eM c180528eM = (C180528eM) this.A32.get();
                ThreadKey threadKey6 = this.A0g;
                ThreadSummary threadSummary7 = A03(this).A02;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (threadSummary7 != null) {
                    threadSummary7.A0i.toString();
                }
                C180528eM.A02(c180528eM, threadKey6);
                if (!c60yA03.A08 || (messagesCollection = c60yA03.A01) == null || messagesCollection.A01.size() <= 1) {
                    ThreadSummary threadSummary8 = A03(this).A02;
                    ThreadSummary threadSummary9 = A03(this).A02;
                    if ((threadSummary9 == null || (threadSummary2 = this.A0p.A03) == null || !Objects.equal(threadSummary2.A0i, threadSummary9.A0i)) && threadSummary8 != null) {
                        this.A2Y.get();
                        this.A1T = C182088hX.A00(threadSummary8);
                        C0M4 c0m42 = this.A30;
                        c0m42.get();
                        if (ThreadKey.A0a(threadSummary8.A0i)) {
                            C182098hY c182098hY = (C182098hY) c0m42.get();
                            FbUserSession fbUserSession4 = this.A0F;
                            AnonymousClass066.A00(fbUserSession4);
                            C24750yX.A0G(fbUserSession4, 0);
                            c182098hY.A00.A00.get();
                            boolean z3 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322443933010819L);
                            this.A1U = z3;
                        }
                    }
                    C134316Sf c134316Sf = this.A3S;
                    c134316Sf.CHG(A02(this).A08(), threadViewParams);
                    C134266Sa c134266Sa = this.A3R;
                    if (c134266Sa.A00 && c134266Sa.A01) {
                        c134316Sf.CHH(A02(this).A08(), threadViewParams);
                    }
                    A04(this).A01 = c60yA03.A02;
                    C136646ar c136646ar = this.A0a;
                    if (c136646ar != null) {
                        ThreadKey threadKey7 = this.A0g;
                        A02(this).A08();
                        c136646ar.A1t(A03(this).A01, threadKey7, threadSummary8, A03(this).A04, this.A1M, C60V.A00, "loader_result_update", false);
                    }
                    if (threadSummary8 == null) {
                        if (AnonymousClass001.A1U(C272118f.A01(65719))) {
                            InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) this.A3E.get();
                            ThreadCustomization threadCustomization = new ThreadCustomization();
                            C56762gV c56762gV = InterfaceC56752gU.A00;
                            interfaceC187048r6.CyA(this.A0g, threadCustomization, C56762gV.A00);
                        }
                        C135206Vq c135206Vq = this.A1F;
                        C135206Vq.A00(null, c135206Vq);
                        C135206Vq.A01(null, c135206Vq);
                        if (this.A0g != null) {
                            C33794Fvp c33794Fvp = (C33794Fvp) this.A36.get();
                            FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(this);
                            C24750yX.A0G(fbUserSessionA0M, 0);
                            C273418w.A0G(((C30403ELm) C273418w.A0D(c33794Fvp.A00)).A00);
                            if (C182508iO.A00(fbUserSessionA0M)) {
                                C135206Vq c135206Vq2 = this.A1F;
                                ThreadKey threadKey8 = this.A0g;
                                if (threadKey8 == null) {
                                    Preconditions.checkNotNull(threadKey8);
                                    throw C0RU.createAndThrow();
                                }
                                C135206Vq.A00(threadKey8, c135206Vq2);
                            }
                        }
                    } else {
                        if (this.A1c && this.A0W != null && getContext() != null && (threadSummary = A03(this).A02) != null) {
                            ((C2PX) this.A0W.get()).A00(threadSummary.A0i, threadSummary);
                            this.A2S.get();
                        }
                        C135206Vq c135206Vq3 = this.A1F;
                        ThreadSummary threadSummary10 = A02(this).A08().A03;
                        Preconditions.checkNotNull(threadSummary10);
                        if (threadSummary10.A0i != null) {
                            boolean z4 = threadSummary10.A0c != EnumC28011By.A0Q;
                            Preconditions.checkArgument(z4);
                            C135206Vq.A01(threadSummary10, c135206Vq3);
                            C6ZJ c6zj = this.A17;
                            if (c6zj != null) {
                                c6zj.A01 = threadSummary8;
                            }
                            AnonymousClass066.A05(threadSummary8.A0c != EnumC28011By.A0Q);
                            A0I();
                            A1f(A02(this).A08());
                        }
                    }
                }
                C60Y c60yA032 = A03(this);
                MessagesCollection messagesCollection4 = this.A0p.A01;
                MessagesCollection messagesCollection5 = c60yA032.A01;
                if (messagesCollection4 != messagesCollection5) {
                    C60O c60oA02 = A02(this);
                    C182328i2 c182328i2 = (C182328i2) c60oA02.A0O.A00.get();
                    MessagesCollection messagesCollection6 = c60oA02.A08().A01;
                    DataFetchDisposition dataFetchDisposition = c60oA02.A08().A00;
                    C24750yX.A0G(dataFetchDisposition, 1);
                    ImmutableList immutableList = messagesCollection6 != null ? messagesCollection6.A01 : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append("{messages: ");
                    if (immutableList != null) {
                        List listSubList = immutableList.subList(0, Math.min(20, immutableList.size()));
                        C24750yX.A0G(listSubList, 0);
                        string = AbstractC29301Ir.A04(C182328i2.A01, listSubList).toString();
                    } else {
                        string = StrictModeDI.empty;
                    }
                    sb.append(string);
                    sb.append(", dataFetchDisposition: ");
                    sb.append(dataFetchDisposition);
                    sb.append('}');
                    String string4 = sb.toString();
                    synchronized (c182328i2) {
                        try {
                            ArrayDeque arrayDeque = c182328i2.A00;
                            arrayDeque.addFirst(string4);
                            if (arrayDeque.size() > 20) {
                                arrayDeque.removeLast();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (messagesCollection5 != null) {
                    Message messageA04 = messagesCollection5.A04();
                    FbUserSession fbUserSession5 = this.A0F;
                    AnonymousClass066.A00(fbUserSession5);
                    ((C182348i4) C1C7.A04(fbUserSession5, 65537)).A01(messageA04, EnumC182358i5.LOADED_BY_THREADVIEW);
                    AnonymousClass066.A00(this.A0F);
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316692971793764L) && messageA04 != null && (participantInfo = messageA04.A0L) != null) {
                        C136086Zo c136086Zo = (C136086Zo) this.A3A.get();
                        UserKey userKey = participantInfo.A0G;
                        C24750yX.A0G(userKey, 0);
                        Map map = c136086Zo.A05;
                        if (map.containsKey(userKey)) {
                            map.remove(userKey);
                        }
                    }
                }
                C0M4 c0m43 = this.A2V;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m43.get();
                C28051Cd c28051Cd = C1DM.A2R;
                long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (A03(this).A01 != null && jUptimeMillis - jAxM >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                    C35211fZ c35211fZ = (C35211fZ) this.A2m.get();
                    int size = A03(this).A01.A01.size();
                    ThreadKey threadKey9 = this.A0g;
                    C2R7 c2r7 = new C2R7("android_messages_collection_size");
                    c2r7.A0C("size", size);
                    c2r7.A0A(threadKey9, "thread_key");
                    C182368i6.A00((C35291fi) c35211fZ.A05.A00.get()).A03(c2r7);
                    ((FbSharedPreferences) c0m43.get()).edit().CkB(c28051Cd, jUptimeMillis);
                }
                this.A0a.A0B.DJ6();
                C136086Zo c136086Zo2 = (C136086Zo) this.A3A.get();
                FbUserSession fbUserSession6 = this.A0F;
                AnonymousClass066.A00(fbUserSession6);
                ThreadSummary threadSummary11 = c60yA032.A02;
                c136086Zo2.A04(fbUserSession6, threadSummary11);
                if (((C180958fI) this.A34.get()).A03()) {
                    this.A2E.get();
                    this.A0J = TriState.YES;
                    this.A0E = C2MO.A0B;
                } else if (threadSummary11 != null) {
                    this.A0J = threadSummary11.A29 ? TriState.YES : TriState.NO;
                    this.A0E = threadSummary11.Adv();
                } else {
                    User user2 = this.A0q.A0I.A04;
                    if (user2 == null || !user2.A1k) {
                        this.A0J = TriState.YES;
                        this.A0E = C2MO.A0B;
                    } else {
                        this.A0J = TriState.NO;
                        this.A0E = C2MO.A09;
                    }
                }
                C6XK c6xk2 = this.A1G;
                ThreadKey threadKey10 = this.A0g;
                User user3 = A03(this).A04;
                NavigationTrigger navigationTrigger3 = this.A0j;
                String str3 = this.A1P;
                c6xk2.A01 = threadKey10;
                c6xk2.A04 = user3;
                c6xk2.A02 = navigationTrigger3;
                c6xk2.A05 = str3;
                C02M.A00(1812458305);
                C6HS c6hs2 = (C6HS) this.A2J.get();
                if (this.A0o.A03 == null && !c6hs2.A01) {
                    c6hs2.A02 = true;
                }
                A1k(z);
                if (z) {
                    C135206Vq c135206Vq4 = this.A1F;
                    if (c135206Vq4.A03 != null) {
                        c135206Vq4.A0D.get();
                    }
                    ThreadSummary threadSummary12 = this.A0o.A03;
                    C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
                    Context context2 = getContext();
                    NavigationTrigger navigationTrigger4 = this.A0j;
                    if (context2 != null) {
                        if (C2TH.A08(threadSummary12)) {
                            DiscoverablePublicChatJoinNuxFragment discoverablePublicChatJoinNuxFragment = new DiscoverablePublicChatJoinNuxFragment();
                            Long lValueOf = Long.valueOf(threadSummary12.A0i.A04);
                            C24750yX.A0G(childFragmentManager, 0);
                            discoverablePublicChatJoinNuxFragment.A00 = lValueOf;
                            C271918d c271918dA00 = C271918d.A00(148181);
                            if (!childFragmentManager.A1S()) {
                                QF5 qf5 = (QF5) c271918dA00.get();
                                if (C18N.A1X(C1CO.A0B(discoverablePublicChatJoinNuxFragment.fbUserSession, 0), 36318990780218140L)) {
                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(qf5.A00);
                                    C28051Cd c28051Cd2 = C1DM.A1L;
                                    if (fbSharedPreferencesA0B.Ac7(c28051Cd2, true)) {
                                        QF5 qf52 = (QF5) c271918dA00.get();
                                        C24750yX.A0G(discoverablePublicChatJoinNuxFragment.fbUserSession, 0);
                                        if (C1CO.A0C(36318990780218140L)) {
                                            C18P.A14(qf52.A00.A00, c28051Cd2, false);
                                        }
                                        discoverablePublicChatJoinNuxFragment.A0x(childFragmentManager, "DISCOVERABLE_PUBLIC_CHAT_JOIN_NUX_FRAGMENT");
                                        ((C30185ECc) C272118f.A01(100340)).A0E(discoverablePublicChatJoinNuxFragment.fbUserSession, discoverablePublicChatJoinNuxFragment.A00);
                                        ((C179708cY) C273418w.A0D(discoverablePublicChatJoinNuxFragment.A01)).A0B("showing_join_nux_started");
                                    }
                                }
                            }
                        } else if (C2TH.A07(threadSummary12) && navigationTrigger4 != null && navigationTrigger4.A05.equals("public_channels_direct_join_trigger")) {
                            C27777D3q c27777D3q = DiscoverablePublicBroadcastChatJoinNuxFragment.A02;
                            C27777D3q.A00(childFragmentManager);
                        }
                    }
                }
                C02M.A00(-1598168499);
                C135996Ze c135996Ze2 = this.A0t;
                if (c135996Ze2 != null && c135996Ze2.A04) {
                    C135996Ze.A01(c135996Ze2.A02, c135996Ze2);
                    C136036Zi.A02(c135996Ze2.A0B);
                }
                this.A0o = C60U.A0A;
                this.A0p = A02(this).A08();
            } catch (Throwable th2) {
                C02M.A00(1657401851);
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(2001043525);
            throw th3;
        }
    }

    public void A1i(ThreadViewColorScheme threadViewColorScheme) {
        ((InterfaceC187048r6) this.A3E.get()).CxP(threadViewColorScheme);
        ((C135466Wr) this.A2U.get()).A04 = threadViewColorScheme;
        C135996Ze c135996Ze = this.A0t;
        if (c135996Ze != null) {
            MigColorScheme migColorScheme = threadViewColorScheme.A0E;
            C24750yX.A0G(migColorScheme, 0);
            C136026Zh c136026Zh = c135996Ze.A0D;
            if (c136026Zh != null) {
                c136026Zh.A02 = migColorScheme;
                if (c136026Zh.A03) {
                    C136026Zh.A00(c136026Zh);
                }
            }
        }
    }

    public void A1j(String str, String str2) {
        if (AbstractC93734aB.A0k(this) != null && this.A3b.remove(str)) {
            A0c(this);
        }
        Bundle bundleA0G = C18N.A0G();
        ThreadKey threadKey = this.A0g;
        bundleA0G.putLong("page_id", ThreadKey.A0q(threadKey) ? threadKey.A05 : -1L);
        bundleA0G.putString("thread_id", A0C(this));
        if (str2 != null) {
            bundleA0G.putSerializable("exception", new Throwable(str2));
        }
        if (str != null) {
            bundleA0G.putString("offline_threading_id", str);
        }
        C18N.A0G().putAll(bundleA0G);
        this.A3B.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:357:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:514:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1k(boolean z) {
        boolean z2;
        C182398i9 c182398i9;
        ThreadSummary threadSummary;
        ImmutableList immutableList;
        C134346Si c134346Si;
        C157227Yy c157227Yy;
        TextView textView;
        Map map;
        String strValueOf;
        UserKey userKey;
        A0H();
        User user = (User) A03(this).A05.A02("otherUser", null);
        C6ZE c6ze = this.A1C;
        AnonymousClass066.A00(c6ze);
        ThreadSummary threadSummary2 = A03(this).A02;
        Capabilities capabilities = this.A1M;
        C24750yX.A0G(capabilities, 2);
        c6ze.A02 = capabilities;
        ThreadSummary threadSummary3 = c6ze.A00;
        if (threadSummary3 == null || threadSummary2 == null || !C24750yX.areEqual(threadSummary3.A0i, threadSummary2.A0i)) {
            z2 = false;
        } else {
            C0M4 c0m4 = c6ze.A0F;
            c0m4.get();
            if (C2P5.A0G(threadSummary3)) {
                c0m4.get();
                z2 = true;
                if (C2P5.A0G(threadSummary2)) {
                }
            }
        }
        if (!z2) {
            ThreadSummary threadSummary4 = c6ze.A00;
            if (threadSummary2 == null || threadSummary4 == null || !C24750yX.areEqual(threadSummary4.A0i, threadSummary2.A0i)) {
                c6ze.A04 = false;
            }
        }
        c6ze.A00 = threadSummary2;
        c6ze.A01 = user;
        if (C6ZE.A01(threadSummary2, c6ze) && (userKey = c6ze.A0L) != null) {
            GF1.A01(new C35064Gjv(c6ze, 1), (C30299EHe) C273418w.A0D(c6ze.A0J), c6ze.A00, userKey);
        }
        c6ze.A03(false);
        if (A11() || this.A0q.A02() || ((c134346Si = this.A10) != null && C0RG.A01 == c134346Si.A00)) {
            this.A1J.A03();
            A02(this).A0D = false;
            if (z) {
                C0M4 c0m42 = this.A3A;
                C136086Zo c136086Zo = (C136086Zo) c0m42.get();
                FbUserSession fbUserSession = this.A0F;
                if (fbUserSession != null) {
                    c136086Zo.A05(fbUserSession, true);
                    A0v(this, ((C136086Zo) c0m42.get()).A06(), false);
                } else {
                    AnonymousClass066.A00(fbUserSession);
                }
            }
            c182398i9 = this.A0d;
            if (c182398i9 == null) {
                C186188pa c186188pa = this.A0M;
                FbUserSession fbUserSession2 = this.A0F;
                AnonymousClass066.A00(fbUserSession2);
                Context contextRequireContext = requireContext();
                C182388i8 c182388i8 = new C182388i8(this);
                AbstractC272018e.A0F(c186188pa);
                c182398i9 = new C182398i9(contextRequireContext, fbUserSession2, c182388i8);
                AbstractC272018e.A0D();
                this.A0d = c182398i9;
            }
            FbUserSession fbUserSession3 = this.A0F;
            AnonymousClass066.A00(fbUserSession3);
            Context context = getContext();
            C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
            threadSummary = A03(this).A02;
            if (!c182398i9.A01 && threadSummary != null && ThreadKey.A0s(threadSummary.A0i)) {
                immutableList = threadSummary.A1B;
                if (!immutableList.isEmpty()) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                        if (!threadParticipantA0j.A0E) {
                            UserKey userKey2 = threadParticipantA0j.A05.A0G;
                            C24750yX.A0B(userKey2);
                            arrayListA0t.add(userKey2);
                        }
                    }
                    if (!arrayListA0t.isEmpty()) {
                        c182398i9.A01 = true;
                        C118305hR c118305hR = (C118305hR) C272118f.A01(82800);
                        C473126d c473126dA00 = ((C472926b) AbstractC272018e.A05(16740)).A00("cantMessageUsers in group thread");
                        c473126dA00.A06 = arrayListA0t;
                        c473126dA00.A0H = true;
                        C1E6.A0C(c182398i9.A06, new H8S(0, context, childFragmentManager, fbUserSession3, c182398i9, threadSummary), c118305hR.A02(fbUserSession3, c473126dA00));
                    }
                }
            }
            if (A03(this).A04 != null) {
                String str = A03(this).A04.A1U;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    AbstractC10200Or.A09(this.A07, ThreadViewActivity.A1A(this.A07, ThreadKey.A0N(Long.parseLong(str), Long.parseLong(((ViewerContext) this.A3L.get()).mUserId))));
                    FragmentActivity activity = getActivity();
                    if (activity == null || activity.isFinishing()) {
                        return;
                    }
                    activity.finish();
                    return;
                } catch (NumberFormatException unused) {
                    return;
                }
            }
            return;
        }
        User user2 = this.A0q.A0I.A04;
        C186188pa c186188pa2 = this.A0L;
        Context context2 = getContext();
        AbstractC272018e.A0F(c186188pa2);
        try {
            C24750yX.A0G(context2, 1);
            C271918d c271918dA00 = C271918d.A00(100598);
            AbstractC272018e.A0D();
            User user3 = this.A0q.A0I.A04;
            if (user3 == null || !user3.A1k) {
                if (!A0x() && !A14(this) && !this.A1d) {
                    if (user2 != null) {
                        user2.A0a.A00();
                    }
                    A03(this);
                    c157227Yy = new C157227Yy();
                    c157227Yy.A04 = C18N.A0t(context2, 2132029660);
                    c157227Yy.A01 = C01872._name_removed__res_0x7f180003;
                    c157227Yy.A00 = C01872._name_removed__res_0x7f1802a5;
                    c157227Yy.A02 = 2132029661;
                    C34356GJr c34356GJr = (C34356GJr) c271918dA00.get();
                    C273418w.A0G(c34356GJr.A00);
                    c157227Yy.A03 = C34356GJr.A00(c34356GJr, ECE.A00(236));
                }
                this.A1J.A03();
                A02(this).A0D = false;
                if (z) {
                }
                c182398i9 = this.A0d;
                if (c182398i9 == null) {
                }
                FbUserSession fbUserSession32 = this.A0F;
                AnonymousClass066.A00(fbUserSession32);
                Context context3 = getContext();
                if (this.mHost != null) {
                }
                threadSummary = A03(this).A02;
                if (!c182398i9.A01) {
                    immutableList = threadSummary.A1B;
                    if (!immutableList.isEmpty()) {
                    }
                }
                if (A03(this).A04 != null) {
                }
            } else {
                c157227Yy = new C157227Yy();
                c157227Yy.A04 = C18N.A0t(context2, 2132029659);
                c157227Yy.A01 = C01872._name_removed__res_0x7f180003;
                c157227Yy.A00 = C01872._name_removed__res_0x7f1802a5;
            }
            C157247Zb c157247Zb = new C157247Zb(c157227Yy);
            BlockComposerView blockComposerView = (BlockComposerView) this.A1J.A01();
            FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(this);
            C24750yX.A0G(fbUserSessionA0M, 0);
            C157247Zb c157247Zb2 = blockComposerView.A02;
            if (c157247Zb2 == null || !c157247Zb2.equals(c157247Zb)) {
                blockComposerView.A02 = c157247Zb;
                BlockComposerView.A01(blockComposerView);
                C157247Zb c157247Zb3 = blockComposerView.A02;
                if (c157247Zb3 != null) {
                    boolean z3 = c157247Zb3.A03 != null;
                    BlockComposerView.A01(blockComposerView);
                    C157247Zb c157247Zb4 = blockComposerView.A02;
                    if (c157247Zb4 != null) {
                        Resources resources = blockComposerView.getResources();
                        TextView textView2 = blockComposerView.A00;
                        if (z3) {
                            if (textView2 != null) {
                                C24750yX.A0C(resources);
                                C0DK c0dk = new C0DK(resources);
                                C157247Zb c157247Zb5 = blockComposerView.A02;
                                c0dk.A03(c157247Zb5 != null ? c157247Zb5.A04 : null);
                                C157247Zb c157247Zb6 = blockComposerView.A02;
                                if (c157247Zb6 != null) {
                                    int i = c157247Zb6.A02;
                                    if (Integer.valueOf(i) != null) {
                                        String string = resources.getString(i);
                                        C44998LIt c44998LIt = new C44998LIt();
                                        c44998LIt.A00 = new FG6(fbUserSessionA0M, blockComposerView);
                                        c0dk.A06(c44998LIt, "[[link_learn_more]]", string, 33);
                                        textView2.setText(c0dk.A00());
                                        TextView textView3 = blockComposerView.A00;
                                        if (textView3 != null) {
                                            textView3.setLinkTextColor(resources.getColor(c157247Zb4.A01));
                                            TextView textView4 = blockComposerView.A00;
                                            if (textView4 != null) {
                                                textView4.setMovementMethod(LinkMovementMethod.getInstance());
                                                TextView textView5 = blockComposerView.A00;
                                                if (textView5 != null) {
                                                    C2KC.A01(textView5, C0RG.A01);
                                                    textView = blockComposerView.A00;
                                                    if (textView != null) {
                                                        textView.setTextColor(resources.getColor(c157247Zb4.A01));
                                                        TextView textView6 = blockComposerView.A00;
                                                        if (textView6 != null) {
                                                            textView6.setBackgroundResource(c157247Zb4.A00);
                                                            TextView textView7 = blockComposerView.A00;
                                                            if (textView7 != null) {
                                                                C2KC.A01(textView7, C0RG.A01);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                throw AnonymousClass001.A0O();
                            }
                            C24750yX.A0O("textView");
                        } else {
                            if (textView2 != null) {
                                textView2.setText(c157247Zb4.A04);
                                TextView textView8 = blockComposerView.A00;
                                if (textView8 != null) {
                                    textView8.setMovementMethod(null);
                                    textView = blockComposerView.A00;
                                    if (textView != null) {
                                    }
                                }
                            }
                            C24750yX.A0O("textView");
                        }
                    }
                }
            }
            this.A1J.A04();
            C156967Xg c156967Xg = (C156967Xg) this.A2Z.get();
            FbUserSession fbUserSessionA0M2 = AbstractC93734aB.A0M(this);
            String string2 = this.A0E.toString();
            C18O.A1L(fbUserSessionA0M2, 0, string2);
            C18640ma c18640ma = AbstractC47589Mkt.A01;
            InterfaceC18620mY interfaceC18620mY = AbstractC47589Mkt.A00;
            Object objA01 = c18640ma.A01(interfaceC18620mY);
            C24750yX.A0C(objA01);
            long jA00 = ((C48348Mzl) objA01).A00();
            Object objA012 = c18640ma.A01(interfaceC18620mY);
            C24750yX.A0C(objA012);
            C48348Mzl c48348Mzl = (C48348Mzl) objA012;
            synchronized (c48348Mzl) {
                map = c48348Mzl.A00;
            }
            Object obj = map.get(Long.valueOf(jA00));
            if (obj == null) {
                obj = SXU.A01;
            }
            if (obj == SXU.A02) {
                Object objA013 = c18640ma.A01(interfaceC18620mY);
                C24750yX.A0C(objA013);
                strValueOf = String.valueOf(((C48348Mzl) objA013).A00());
            } else {
                strValueOf = ((FbUserSessionImpl) fbUserSessionA0M2).A02;
            }
            long j = Long.parseLong(strValueOf);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c156967Xg.A00), "business_inbox_message_composer_disable");
            if (c62112rgA0A.isSampled()) {
                C62112rg.A06(c62112rgA0A, AbstractC22351AkC.A00(50));
                c62112rgA0A.A5q(EnumC52251Piw.MESSENGER, AbstractC22351AkC.A00(65));
                C152737Ck c152737Ck = new C152737Ck();
                c152737Ck.A07("reason", string2);
                c62112rgA0A.A7h(c152737Ck, "event_data");
                AbstractC93744aC.A1A(c62112rgA0A, j);
                c62112rgA0A.A7f("thread_id", "");
                c62112rgA0A.A7f("consumer_id", "");
                c62112rgA0A.Beo();
            }
            A02(this).A0D = false;
            if (z) {
            }
            c182398i9 = this.A0d;
            if (c182398i9 == null) {
            }
            FbUserSession fbUserSession322 = this.A0F;
            AnonymousClass066.A00(fbUserSession322);
            Context context32 = getContext();
            if (this.mHost != null) {
            }
            threadSummary = A03(this).A02;
            if (!c182398i9.A01) {
            }
            if (A03(this).A04 != null) {
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
        throw C0RU.createAndThrow();
    }

    public void A1l(boolean z, boolean z2, boolean z3) {
        String str;
        if (this.A0g != null) {
            C02M.A05("ThreadViewMessagesFragment.resetFragmentAndListAdapter", -2130949119);
            try {
                this.A0k.A02();
                C135206Vq c135206Vq = this.A1F;
                C135206Vq.A00(null, c135206Vq);
                C135206Vq.A01(null, c135206Vq);
                ThreadViewVideoDialogFragment threadViewVideoDialogFragment = this.A0x;
                if (threadViewVideoDialogFragment != null) {
                    threadViewVideoDialogFragment.A10();
                    this.A0x = null;
                }
                this.A0e = null;
                if (z) {
                    C134476Sv c134476Sv = this.A0y;
                    c134476Sv.A0E = null;
                    c134476Sv.A0W = false;
                    C6TP c6tp = c134476Sv.A0n;
                    if (c6tp != null) {
                        c6tp.A00.clear();
                    }
                    C136646ar c136646ar = this.A0a;
                    if (c136646ar != null && z2) {
                        c136646ar.A1k();
                    }
                    if (z3) {
                        A0G();
                    }
                }
                C6T5 c6t5 = this.A0r;
                if (c6t5 != null && (str = c6t5.A01) != null) {
                    C6T5.A03(c6t5, str);
                }
                this.A3b.clear();
                this.A3S.BuZ();
                C6ZE c6ze = this.A1C;
                if (c6ze != null) {
                    C43961wV c43961wV = c6ze.A0K.A01;
                    if (c43961wV.A06()) {
                        c43961wV.A03();
                    }
                }
                this.A0g = null;
                this.A1M = AbstractC84663wf.A02;
                C60O c60oA02 = A02(this);
                c60oA02.A03 = null;
                ((C6HM) c60oA02.A0N.A00.get()).A06(c60oA02.A0G);
                C60P c60p = C60P.A07;
                c60oA02.A04 = c60p;
                c60oA02.A01 = null;
                C60O.A04(c60oA02, c60p);
                C33901cz c33901cz = C33901cz.A01;
                C24750yX.A0D(c33901cz);
                C181238fx c181238fx = (C181238fx) c60oA02.A0R.A00.get();
                InterfaceC162507iq interfaceC162507iq = c60oA02.A0T;
                C24750yX.A0G(interfaceC162507iq, 0);
                C60Z c60z = (C60Z) interfaceC162507iq;
                if (((C1CI) c181238fx.A00.A00.get()).A0A()) {
                    c60z.A00.setValue(c33901cz);
                } else {
                    c60z.A00.postValue(c33901cz);
                }
                ((C22G) c60oA02.A0J.A00.get()).A00(c60oA02.A0F, ImmutableList.m410of());
                C182328i2 c182328i2 = (C182328i2) c60oA02.A0O.A00.get();
                synchronized (c182328i2) {
                    c182328i2.A00.clear();
                }
                c60oA02.A0W.clear();
                c60oA02.A02 = null;
                c60oA02.A05 = null;
                c60oA02.A07 = null;
                this.A1I = null;
                ((C171527zV) this.A1F.A0H.get()).A00 = null;
                C0M4 c0m4 = this.A3A;
                if (c0m4 != null) {
                    C136086Zo c136086Zo = (C136086Zo) c0m4.get();
                    FbUserSession fbUserSession = this.A0F;
                    AnonymousClass066.A00(fbUserSession);
                    c136086Zo.A04(fbUserSession, null);
                }
                ((InterfaceC187048r6) this.A3E.get()).Crx();
                C6ZH c6zh = this.A0z;
                if (c6zh != null) {
                    c6zh.A02.setVisibility(8);
                    this.A10 = C134346Si.A04;
                    A0f(this);
                }
                ((C135466Wr) this.A2U.get()).AOh(null, C0RG.A02);
                A0X(this);
                this.A1j = false;
                this.A0c = null;
                this.A1I = null;
                C6XM c6xm = this.A18;
                if (c6xm != null) {
                    c6xm.A07.clear();
                }
                C94784cC c94784cC = (C94784cC) this.A3G.get();
                if (c94784cC.A00 == C0RG.A0Y) {
                    c94784cC.A05(C0RG.A0N);
                }
                C02M.A00(392871593);
            } catch (Throwable th) {
                C02M.A00(288844656);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A1m() {
        String str;
        View view;
        View rootView;
        C6T5 c6t5 = this.A0r;
        String str2 = c6t5.A01;
        if (str2 != null) {
            C6T5.A03(c6t5, str2);
        }
        C6XK c6xk = this.A1G;
        c6xk.A00 = null;
        c6xk.A05 = null;
        C6HS c6hs = (C6HS) this.A2J.get();
        c6hs.A02 = false;
        c6hs.A00 = null;
        A0Y(this);
        AbstractC65232xP abstractC65232xP = (AbstractC65232xP) this.A3h.get();
        AbstractC93734aB.A1P(this);
        abstractC65232xP.A01("back_out");
        ImmutableList immutableListA0B = A0B(this);
        int size = immutableListA0B.size();
        int i = 0;
        boolean z = false;
        while (true) {
            if (i >= size) {
                if (!z) {
                    AbstractC93734aB.A1P(this);
                    if (C18N.A1X(C1CO.A08(), 36316765987221014L) && (view = this.mView) != null && (rootView = view.getRootView()) != null) {
                        KeyEvent.Callback callbackFindViewById = rootView.findViewById(C8AS.A00);
                        if (callbackFindViewById instanceof C8AS) {
                            ((C8AS) callbackFindViewById).onBackPressed();
                        }
                    }
                    if (!this.A0a.A1y()) {
                        C135466Wr c135466Wr = (C135466Wr) this.A2U.get();
                        AbstractC93734aB.A1P(this);
                        C136426aV c136426aVA00 = C135466Wr.A00(c135466Wr);
                        if (c136426aVA00 == null) {
                            ImmutableList immutableListA0B2 = A0B(this);
                            int size2 = immutableListA0B2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                C138126dU c138126dU = ((C142326lE) immutableListA0B2.get(i2)).A02;
                                if (c138126dU != null) {
                                    C113475Ty c113475Ty = c138126dU.A0v;
                                    str = "fullScreenSpring";
                                    if (c113475Ty != null) {
                                        if (c113475Ty.A09.A00 > 0.001d) {
                                            c113475Ty.A02();
                                            C138126dU.A07(c138126dU);
                                            C39187IiC c39187IiC = c138126dU.A13;
                                            if (c39187IiC != null) {
                                                c138126dU.post(new KSK(c39187IiC));
                                                c138126dU.A13 = null;
                                            }
                                            C138126dU.A08(c138126dU);
                                            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
                                            if (threadViewVideoAttachmentRichPlayer == null) {
                                                str = "threadViewRichPlayer";
                                            } else {
                                                threadViewVideoAttachmentRichPlayer.A05.Cgd(EnumC105054wK.A2g);
                                                c138126dU.post(new HBI(c138126dU));
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                            return false;
                        }
                        if (!c136426aVA00.A1a()) {
                            c135466Wr.AOh(null, C0RG.A0Y);
                            return true;
                        }
                    }
                }
                return true;
            }
            C138126dU c138126dU2 = ((C142326lE) immutableListA0B.get(i)).A02;
            if (c138126dU2 != null) {
                C113475Ty c113475Ty2 = c138126dU2.A0v;
                if (c113475Ty2 == null) {
                    str = "fullScreenSpring";
                    break;
                }
                if (c113475Ty2.A01 == 1.0d) {
                    C138126dU.A04(c138126dU2);
                    z = true;
                }
            }
            i++;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0011  */
    @Override // p000X.C4Ib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ADi(MotionEvent motionEvent) {
        boolean z;
        S3Y s3y;
        C136646ar c136646ar = this.A0a;
        C7Sm c7Sm = c136646ar.A0A.A02;
        if (c7Sm != null) {
            z = c7Sm.A03.D8K();
        }
        if (!z && ((s3y = this.A0q.A03.A01) == null || !s3y.A04())) {
            if (!AbstractC57457Snn.A00(c136646ar.mView, motionEvent)) {
                return this.A0y.BYj();
            }
            BetterEditTextView betterEditTextView = ((OneLineComposerView) c136646ar.A0B).A0Z.A0Q;
            if (AbstractC57457Snn.A00(betterEditTextView, motionEvent) && (betterEditTextView.getLineCount() <= 1 || ((betterEditTextView.getHeight() + betterEditTextView.getScrollY()) - betterEditTextView.getTotalPaddingBottom()) - betterEditTextView.getTotalPaddingTop() >= betterEditTextView.getLayout().getLineBottom(betterEditTextView.getLineCount() - 1))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C44B
    public Map Ail() {
        HashMap mapA0w = AnonymousClass001.A0w();
        C136426aV c136426aV = this.A20;
        return (c136426aV == null || !(c136426aV instanceof C4CL)) ? mapA0w : c136426aV.Ail();
    }

    /* JADX WARN: Removed duplicated region for block: B:492:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x06bd  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        C4FK c56451S8b;
        Intent intent;
        int iA02 = C0DX.A02(1627479139);
        super.onActivityCreated(bundle);
        this.A25 = (AdvancedVerticalLinearLayout) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b17d8);
        this.A0A = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b05e9);
        this.A0C = (FrameLayout) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0df6);
        this.A1p = (ViewGroup) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0fab);
        ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0df7);
        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e07ae);
        C134476Sv c134476Sv = this.A0y;
        C135786Yf c135786Yf = (C135786Yf) this.A3q.get();
        FbUserSession fbUserSession = this.A0F;
        AnonymousClass066.A00(fbUserSession);
        C134476Sv c134476Sv2 = this.A0y;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c134476Sv2, 1);
        c135786Yf.A02.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315129603696100L)) {
            c135786Yf.A00.A00.get();
            c56451S8b = new C135816Yi(fbUserSession, c134476Sv2);
        } else {
            C273418w.A0G(c135786Yf.A01);
            c56451S8b = new C56451S8b(c134476Sv2);
        }
        c134476Sv.A03 = new Handler();
        c134476Sv.A04 = new Handler(Looper.getMainLooper());
        c134476Sv.A0N = (ThreadViewMessagesRecyclerView) viewStub.inflate().findViewById(R.id._name_removed__res_0x7f0b16ed);
        C135876Yr c135876Yr = (C135876Yr) AbstractC272018e.A05(68583);
        FbUserSession fbUserSession2 = c134476Sv.A0c;
        c135876Yr.A00(c134476Sv.A0N, fbUserSession2);
        c134476Sv.A08 = c56451S8b;
        c134476Sv.A0N.A1D(c56451S8b);
        c134476Sv.A0N.setClipChildren(false);
        Context context = c134476Sv.A0Z;
        c134476Sv.A0A = new C44101wk(context);
        C135896Yt c135896Yt = new ThreadMessageListLayoutManager(context, fbUserSession2, c134476Sv) { // from class: X.6Yt
            public final /* synthetic */ C134476Sv A00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C135896Yt(Context context2, FbUserSession fbUserSession22, C134476Sv c134476Sv3) {
                super(context2, 1);
                this.A00 = c134476Sv3;
                C24750yX.A0H(context2, 1, fbUserSession22);
                ((ThreadMessageListLayoutManager) this).A00 = fbUserSession22;
                C272118f.A01(67762);
                ((ThreadMessageListLayoutManager) this).A01 = new C135906Yv(context2, this, C18N.A08(C1CO.A08(), 36602527342008597L), true);
                ((ThreadMessageListLayoutManager) this).A02 = AnonymousClass016.A00(C0RG.A0C, new C22443Alj(this, 17));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        };
        c134476Sv3.A07 = c135896Yt;
        c135896Yt.A23(true);
        if (((C135916Yw) c134476Sv3.A0g.get()).A00()) {
            C135936Yy c135936Yy = new C135936Yy(context2, fbUserSession22, new C135926Yx(c134476Sv3));
            c134476Sv3.A0G = c135936Yy;
            C6Z1 c6z1 = new C6Z1(context2, c135936Yy);
            c134476Sv3.A0i.get();
            C24750yX.A0G(fbUserSession22, 0);
            c6z1.A06 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316422388853834L);
            ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c134476Sv3.A0N;
            threadViewMessagesRecyclerView.A16.add(c6z1.A08);
            threadViewMessagesRecyclerView.A1E(c6z1.A0A);
        }
        c134476Sv3.A09 = new C1071651o();
        C44121wm c44121wm = new C44121wm();
        c44121wm.A03 = new C44141wo(c134476Sv3.A07);
        C44261x0 c44261x0 = new C44261x0(C44241wy.A0F);
        c44261x0.A02 = new InterfaceC78173k9() { // from class: X.6Z4
            public C6Z4() {
            }

            @Override // p000X.InterfaceC78173k9
            public InterfaceC873444p AKm(C4Ln c4Ln) {
                if (Boolean.TRUE.equals(c4Ln.AiD("thread_safe"))) {
                    return null;
                }
                return new C81303q4((C28371Dz) c134476Sv.A0d.get());
            }

            @Override // p000X.InterfaceC78173k9
            public boolean D98(C4Ln c4Ln, C4Ln c4Ln2) {
                return !Objects.equal(c4Ln.AiD("thread_safe"), c4Ln2.AiD("thread_safe"));
            }
        };
        C44241wy c44241wyA00 = c44261x0.A00();
        C24750yX.A0G(c44241wyA00, 0);
        c44121wm.A05 = c44241wyA00;
        InterfaceC78153k7 interfaceC78153k7 = c134476Sv3.A09;
        C24750yX.A0G(interfaceC78153k7, 0);
        c44121wm.A02 = interfaceC78153k7;
        C44291x3 c44291x3A00 = c44121wm.A00(c134476Sv3.A0A);
        c134476Sv3.A0D = c44291x3A00;
        C44471xQ c44471xQ = new C44471xQ(c44291x3A00, false);
        c134476Sv3.A0C = c44471xQ;
        c44471xQ.A00.Bka(c134476Sv3.A0N);
        C44101wk c44101wk = c134476Sv3.A0A;
        C44471xQ c44471xQ2 = c134476Sv3.A0C;
        String name = c134476Sv3.getClass().getName();
        if (name == null) {
            name = "";
        }
        c134476Sv3.A0B = new C44481xR(c44101wk, c44471xQ2, null, name, false, false, false);
        c134476Sv3.A0N.A1S(new InterfaceC876045x() { // from class: X.6Z5
            public C6Z5() {
            }

            /* JADX WARN: Removed duplicated region for block: B:121:0x0087  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x0022  */
            @Override // p000X.InterfaceC876045x
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean BoX() {
                boolean z;
                int i;
                C6ZA c6za = c134476Sv.A0M;
                if (c6za == null) {
                    return false;
                }
                C6SR c6sr = c6za.A00;
                if (!c6sr.isAdded()) {
                    return true;
                }
                ImmutableSet immutableSet = C6SR.A4C;
                if (c6sr.A0g == null) {
                    return true;
                }
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView2 = c6sr.A0y.A0N;
                if (threadViewMessagesRecyclerView2 != null) {
                    z = threadViewMessagesRecyclerView2.getChildCount() > 0;
                }
                if (c6sr.A1Y) {
                    z &= c6sr.A1L.getVisibility() != 0;
                }
                c6sr.A3S.Boi(z);
                C7ZQ c7zq = c6sr.A1D;
                if (c7zq != null) {
                    int iA1r = c6sr.A0y.A07.A1r();
                    int iA1t = c6sr.A0y.A07.A1t();
                    int iA00 = C134476Sv.A00(c6sr.A0y);
                    int i2 = c7zq.A00;
                    if (i2 > -1 && (i = c7zq.A01) > -1 && i2 >= iA1r && i2 <= iA1t && i <= iA00 && i2 < iA00) {
                        InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c6sr.A0y, c6sr.A1D.A00);
                        if (interfaceC22329AjqA01 instanceof C181488gO) {
                            C7ZQ c7zq2 = c6sr.A1D;
                            String str = c7zq2.A03;
                            Message message = ((C181488gO) interfaceC22329AjqA01).A03;
                            if (Objects.equal(str, message.A1f) || c7zq2.A02 == message.A05) {
                                c6sr.A1D = null;
                                C135506Ww c135506Ww = c6sr.A1E;
                                if (c135506Ww != null) {
                                    c135506Ww.A00.A0S = null;
                                }
                            }
                        }
                    }
                }
                if (z) {
                    ((Handler) c6sr.A3I.get()).postAtFrontOfQueue(C0w1.A01(new Runnable() { // from class: X.8iK
                        public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$MessageListHelperListener$1";

                        public RunnableC182468iK() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            String strA00;
                            C6ZA c6za2 = c6za;
                            C02M.A05("ThreadViewMessagesFragment.MessageListHelperListener.endThreadLoadingPerfLogging", -525718382);
                            try {
                                C6SR c6sr2 = c6za2.A00;
                                ImmutableSet immutableSet2 = C6SR.A4C;
                                boolean z2 = true;
                                c6sr2.A0y.A0W = true;
                                C35211fZ c35211fZ = (C35211fZ) c6sr2.A2m.get();
                                FbUserSession fbUserSession3 = c6sr2.A0F;
                                AnonymousClass066.A00(fbUserSession3);
                                c35211fZ.A03(fbUserSession3, "thread");
                                C0M4 c0m4 = c6sr2.A2n;
                                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
                                AnonymousClass066.A00(c6sr2.A0F);
                                ThreadKey threadKey = c6sr2.A0g;
                                AnonymousClass066.A00(threadKey);
                                String strA0z = threadKey.A0z();
                                C24750yX.A0G(strA0z, 1);
                                int iHashCode = strA0z.hashCode();
                                C94784cC c94784cCA04 = MessagingPerformanceLogger.A04(messagingPerformanceLogger);
                                if (!C94784cC.A01(c94784cCA04).isMarkerOn(5505032, iHashCode) && !C94784cC.A00(c94784cCA04).A03(iHashCode) && !MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505028) && !MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505026) && !MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505027) && !MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505175)) {
                                    z2 = false;
                                }
                                if (z2) {
                                    C0M4 c0m42 = c6sr2.A2k;
                                    ((C182478iL) c0m42.get()).A02(c6sr2.A0y.A07());
                                    strA00 = ((C182478iL) c0m42.get()).A00();
                                } else {
                                    strA00 = null;
                                }
                                ThreadKey threadKey2 = c6sr2.A0g;
                                if (threadKey2 != null && threadKey2.A1L()) {
                                    AnonymousClass066.A00(c6sr2.A0F);
                                    if (C18N.A1X(C1CO.A08(), 36323990121501788L)) {
                                        C4DQ c4dq = (C4DQ) c6sr2.A3H.get();
                                        ThreadKey threadKey3 = c6sr2.A0g;
                                        int iA03 = C18O.A03(threadKey3);
                                        long j = threadKey3.A04;
                                        String strA002 = C18M.A00(247);
                                        C4D5 c4d5A00 = C4DQ.A00(c4dq, iA03);
                                        if (c4d5A00 != null) {
                                            c4d5A00.BiZ(strA002, j);
                                        }
                                    }
                                }
                                MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c0m4.get();
                                FbUserSession fbUserSession4 = c6sr2.A0F;
                                AnonymousClass066.A00(fbUserSession4);
                                messagingPerformanceLogger2.A0T(fbUserSession4, c6sr2.A0g, c6sr2.A1N, c6sr2.A0y.A07(), strA00);
                                C1NX c1nx = (C1NX) c6sr2.A2o.get();
                                ThreadKey threadKey4 = c6sr2.A0g;
                                synchronized (c1nx) {
                                    try {
                                        C24750yX.A0G(threadKey4, 0);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                synchronized (((C83893v6) c6sr2.A2s.get())) {
                                }
                                C2RQ c2rq = (C2RQ) c6sr2.A2t.get();
                                FbUserSession fbUserSession5 = c6sr2.A0F;
                                AnonymousClass066.A00(fbUserSession5);
                                ThreadKey threadKey5 = c6sr2.A0g;
                                synchronized (c2rq) {
                                    try {
                                        C18O.A1K(fbUserSession5, 0, threadKey5);
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (c6sr2.A0g != null) {
                                    String string = C2TH.A04(C6SR.A03(c6sr2).A02) ? C2M9.A05.toString() : c6sr2.A0g.A06.toString();
                                    int iA032 = C18O.A03(c6sr2.A0g);
                                    C0M4 c0m43 = c6sr2.A3D;
                                    c0m43.get();
                                    int iA033 = C18O.A03(c6sr2.A0g);
                                    Map map = C141046ik.A00;
                                    C32q c32q = (C32q) map.get(Integer.valueOf(iA033));
                                    if (c32q == null) {
                                        c32q = new C32q(ImmutableList.m410of());
                                    }
                                    Boolean boolValueOf = Boolean.valueOf(!c32q.A02);
                                    c0m43.get();
                                    if (((C32q) AbstractC93744aC.A0h(map, C18O.A03(c6sr2.A0g))) == null) {
                                        new C32q(ImmutableList.m410of());
                                    }
                                    MessageListOnFrameDrawn messageListOnFrameDrawn = new MessageListOnFrameDrawn(boolValueOf, iA032);
                                    C140056gy c140056gyA00 = AbstractC141026ih.A00();
                                    EnumC40731qI enumC40731qI = c6sr2.A1N;
                                    c140056gyA00.A07 = enumC40731qI != null ? enumC40731qI.name() : null;
                                    c140056gyA00.A0C = string;
                                    c140056gyA00.A0J = ((C182478iL) c6sr2.A2k.get()).A01();
                                    C25W.A01(c140056gyA00, messageListOnFrameDrawn);
                                }
                                c6sr2.A3D.get();
                                int iA034 = C18O.A03(c6sr2.A0g);
                                Map map2 = C141046ik.A00;
                                Integer numValueOf = Integer.valueOf(iA034);
                                C32q c32q2 = (C32q) map2.get(numValueOf);
                                if (c32q2 == null) {
                                    c32q2 = new C32q(ImmutableList.m410of());
                                }
                                c32q2.A02 = false;
                                map2.put(numValueOf, c32q2);
                                ((C141566jn) c6sr2.A39.get()).A01();
                                C206749rI c206749rI = (C206749rI) c6sr2.A2C.get();
                                AbstractC93744aC.A0O(c206749rI.A01).flowEndSuccess(c206749rI.A00);
                                c206749rI.A00 = 0L;
                                ((C1P0) c6sr2.A2e.get()).A0F("thread_view_drawn");
                                ((C31551Vi) c6sr2.A3M.get()).A0F("thread_view_drawn");
                                ((C1WM) c6sr2.A2f.get()).A0F("thread_view_drawn");
                                ((C1WN) c6sr2.A2g.get()).A0F("thread_view_drawn");
                                ((C1WO) c6sr2.A3N.get()).A0F("thread_view_drawn");
                                ((C40051os) c6sr2.A2G.get()).A0G("thread_view_drawn");
                                synchronized (((C44991yK) c6sr2.A2p.get())) {
                                }
                                synchronized (((C45001yL) c6sr2.A2q.get())) {
                                }
                                C0M4 c0m44 = c6sr2.A2N;
                                ((C29321Iv) c0m44.get()).A05(5505032, (short) 2);
                                ((C29321Iv) c0m44.get()).A05(937170214, (short) 2);
                                synchronized (((C21C) c6sr2.A0T.get()).A00) {
                                }
                                C02M.A00(-1357067482);
                            } catch (Throwable th3) {
                                C02M.A00(28668008);
                                throw th3;
                            }
                        }
                    }, C6SR.__redex_internal_original_name, 0));
                }
                c6sr.A2h.get();
                ArrayList arrayList = new ArrayList();
                int iA1r2 = c6sr.A0y.A07.A1r();
                int iA1t2 = c6sr.A0y.A07.A1t();
                int size = c6sr.A0y.A0Q.size();
                if (!c6sr.A0y.A0Q.isEmpty() && iA1r2 < size && iA1t2 < size) {
                    while (iA1r2 < iA1t2) {
                        InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c6sr.A0y.A0Q.get(iA1r2);
                        if (interfaceC22329Ajq != null && interfaceC22329Ajq.BBO() == EnumC181448gJ.A0G) {
                            Message message2 = ((C181488gO) interfaceC22329Ajq).A03;
                            String str2 = message2 == null ? null : ((C54182bI) c6sr.A2R.get()).A00(message2.A0V) ? message2.A1g : message2.A1q;
                            if (message2.A1I.intValue() > 0) {
                                str2 = message2.A1q;
                            } else if (str2 != null) {
                            }
                            arrayList.add(str2);
                        }
                        iA1r2++;
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c6sr.A2n.get();
                    C24750yX.A0G(str3, 0);
                    Context contextA00 = FbInjector.A00();
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                    FbUserSession fbUserSession3 = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
                    C24750yX.A0G(fbUserSessionA06, 0);
                    int iHashCode = str3.hashCode();
                    C102184ps.A03(c102184psA03, str3);
                    ((C29321Iv) c102184psA03.A01.A00.get()).A05(5505076, (short) 2);
                    C102184ps.A00(c102184psA03).markerEnd(5505076, iHashCode, (short) 2);
                    if (C102184ps.A04(c102184psA03, str3)) {
                        C102184ps.A00(c102184psA03).markerEnd(231283540, iHashCode, (short) 2);
                    }
                    c102184psA03.A08.remove(str3);
                    c102184psA03.A05.remove(str3);
                    C273418w.A0G(c102184psA03.A03);
                    C102424qM.A00.remove(Integer.valueOf(iHashCode));
                }
                C6SR.A0a(c6sr);
                return false;
            }
        });
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView2 = c134476Sv3.A0N;
        ((BetterRecyclerView) threadViewMessagesRecyclerView2).A03 = new InterfaceC88774Bv() { // from class: X.6Z6
            public C6Z6() {
            }

            @Override // p000X.InterfaceC88774Bv
            public void Bof(RecyclerView recyclerView) {
                C134476Sv c134476Sv3 = c134476Sv;
                ThreadKey threadKey = c134476Sv3.A0E;
                if (threadKey != null) {
                    C25W.A01(null, new MessageListRecyclerViewLayoutEnd(threadKey.A0z().hashCode()));
                    ((MessagingPerformanceLogger) c134476Sv3.A0h.get()).A0S(c134476Sv3.A0E.A0z().hashCode(), "message_list_recycler_view_layout_end");
                }
            }

            @Override // p000X.InterfaceC88774Bv
            public void BrV(RecyclerView recyclerView) {
                C134476Sv c134476Sv3 = c134476Sv;
                ThreadKey threadKey = c134476Sv3.A0E;
                if (threadKey != null) {
                    C25W.A01(null, new MessageListRecyclerViewLayoutStart(threadKey.A0z().hashCode()));
                    ((MessagingPerformanceLogger) c134476Sv3.A0h.get()).A0S(c134476Sv3.A0E.A0z().hashCode(), "message_list_recycler_view_layout_start");
                }
            }

            @Override // p000X.InterfaceC88774Bv
            public void CDp() {
                C134476Sv c134476Sv3 = c134476Sv;
                ThreadKey threadKey = c134476Sv3.A0E;
                if (threadKey != null) {
                    C25W.A01(null, new MessageListRecyclerViewMeasureStart(threadKey.A0z().hashCode()));
                    ((MessagingPerformanceLogger) c134476Sv3.A0h.get()).A0S(c134476Sv3.A0E.A0z().hashCode(), "message_list_recycler_view_measure_start");
                }
                int measuredWidth = c134476Sv3.A0N.getMeasuredWidth();
                int measuredHeight = c134476Sv3.A0N.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0 && (measuredWidth != c134476Sv3.A02 || measuredHeight != c134476Sv3.A01)) {
                    c134476Sv3.A0C.D4j(measuredWidth, measuredHeight);
                    c134476Sv3.A02 = measuredWidth;
                    c134476Sv3.A01 = measuredHeight;
                }
                ThreadKey threadKey2 = c134476Sv3.A0E;
                if (threadKey2 != null) {
                    C25W.A01(null, new MessageListRecyclerViewMeasureEnd(threadKey2.A0z().hashCode()));
                    ((MessagingPerformanceLogger) c134476Sv3.A0h.get()).A0S(c134476Sv3.A0E.A0z().hashCode(), "message_list_recycler_view_measure_end");
                }
            }
        };
        threadViewMessagesRecyclerView2.A0Y = true;
        threadViewMessagesRecyclerView2.A1J(c134476Sv3.A0b);
        c134476Sv3.A0o.A04 = new C6E6() { // from class: X.6Z7
            public C6Z7() {
            }

            @Override // p000X.C6E6
            public String AU2(String str) {
                C134476Sv c134476Sv3 = c134476Sv;
                C6Z8 c6z8 = (C6Z8) c134476Sv3.A0j.get();
                C24750yX.A0G(c134476Sv3.A0c, 0);
                synchronized (c6z8) {
                    if (c6z8.A02) {
                        C6E6 c6e6 = c6z8.A00;
                        if (str == null) {
                            C24750yX.A0F(str);
                        }
                        return c6e6.AU2(str);
                    }
                    Iterator it = c6z8.A04.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        C24750yX.A0C(next);
                        ((C6Z9) next).A00 = true;
                    }
                    if (!c6z8.A02 && c6z8.A01 == null) {
                        c6z8.A01 = ((ExecutorService) c6z8.A03.A00.get()).submit(new Runnable() { // from class: X.8l2
                            public static final String __redex_internal_original_name = "WebViewPerfHelper$beginAsyncInit$2";

                            public RunnableC183908l2() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                C6Z8 c6z82 = c6z8;
                                C02M.A05("WebViewPerfHelper#init", 1119869457);
                                try {
                                    WebView.findAddress("1 Hacker Way");
                                } catch (RuntimeException unused) {
                                } catch (Throwable th) {
                                    C02M.A00(-600456785);
                                    throw th;
                                }
                                C02M.A00(-975429839);
                                synchronized (c6z82) {
                                    c6z82.A02 = true;
                                    c6z82.A01 = null;
                                    ArrayList arrayList = c6z82.A04;
                                    Iterator it2 = arrayList.iterator();
                                    C24750yX.A0C(it2);
                                    while (it2.hasNext()) {
                                        Object next2 = it2.next();
                                        C24750yX.A0C(next2);
                                        C6Z9 c6z9 = (C6Z9) next2;
                                        if (c6z9.A00) {
                                            c6z9.A01.A0N.post(new RunnableC183948l6(c6z9));
                                        }
                                    }
                                    arrayList.clear();
                                }
                            }
                        });
                    }
                    return null;
                }
            }
        };
        C6Z8 c6z8 = (C6Z8) c134476Sv3.A0j.get();
        C6Z9 c6z9 = c134476Sv3.A0J;
        if (c6z9 == null) {
            c6z9 = new C6Z9(c134476Sv3);
            c134476Sv3.A0J = c6z9;
        }
        synchronized (c6z8) {
            if (!c6z8.A02) {
                c6z8.A04.add(c6z9);
            } else if (c6z9.A00) {
                c6z9.A01.A0N.post(new RunnableC183948l6(c6z9));
            }
        }
        c134476Sv3.A0N.A0x(0);
        c134476Sv3.A0N.A1R();
        c134476Sv3.A0U = true;
        C134476Sv c134476Sv3 = this.A0y;
        C0M4 c0m4 = this.A3E;
        InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c0m4.get();
        C6TK c6tk = c134476Sv3.A0p;
        InterfaceC187048r6 interfaceC187048r62 = c6tk.A01;
        if (interfaceC187048r62 != null) {
            interfaceC187048r62.Cot(c134476Sv3.A0k);
        }
        c6tk.A01 = interfaceC187048r6;
        C6T5 c6t5 = c6tk.A07;
        if (interfaceC187048r6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        c6t5.A05.A02(interfaceC187048r6);
        interfaceC187048r6.A6K(c134476Sv3.A0k);
        C134476Sv.A04(c134476Sv3);
        this.A3y.get();
        boolean z = AbstractC28351Dx.A01;
        ExtensionParams extensionParams = null;
        C134476Sv c134476Sv4 = this.A0y;
        c134476Sv4.A0M = z ? new C38948Ics(this) : new C6ZA(this);
        c134476Sv4.A0H = this.A0q;
        C135486Wt c135486Wt = (C135486Wt) this.A44.get();
        C6T9 c6t9 = c134476Sv4.A0o;
        C24750yX.A0G(c135486Wt, 0);
        c6t9.A03 = c135486Wt;
        this.A1K = (EmptyListViewItem) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b16ee);
        this.A1L = (EmptyListViewItem) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0cc5);
        View viewA02 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0e21);
        this.A08 = viewA02;
        viewA02.setVisibility(4);
        this.A1X = false;
        if (A10()) {
            ((C135316Wb) this.A1F.A0B.get()).A07 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b1264));
        }
        AbstractC272018e.A05(67547);
        FbUserSession fbUserSession3 = this.A0F;
        AnonymousClass066.A00(fbUserSession3);
        C6ZC c6zc = new C6ZC(requireContext(), (ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0e0d), fbUserSession3, (InterfaceC187048r6) c0m4.get());
        AbstractC272018e.A05(67546);
        Context contextRequireContext = requireContext();
        C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        this.A3s.get();
        ImmutableSet immutableSet = C2A7.A07;
        UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
        FbUserSession fbUserSession4 = this.A0F;
        AnonymousClass066.A00(fbUserSession4);
        this.A1C = new C6ZE(contextRequireContext, childFragmentManager, fbUserSession4, c6zc, userKey);
        A0D();
        this.A1J = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b1011));
        C186188pa c186188pa = this.A1u;
        ViewGroup viewGroup = this.A1p;
        C6ZG c6zg = new C6ZG(this);
        AbstractC272018e.A0F(c186188pa);
        try {
            C6ZH c6zh = new C6ZH(viewGroup, c6zg);
            AbstractC272018e.A0D();
            this.A0z = c6zh;
            A0b(this);
            C6ZJ c6zj = this.A17;
            if (c6zj != null) {
                ImmutableMap immutableMapA00 = c6zj.A00();
                this.A3d.addAll(immutableMapA00.values());
                C6TL c6tl = (C6TL) this.A2l.get();
                for (Map.Entry entry : immutableMapA00.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    C24750yX.A0G(value, 0);
                    Map map = c6tl.A00;
                    Set hashSet = (Set) map.get(key);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(key, hashSet);
                    }
                    hashSet.add(value);
                }
                C134476Sv c134476Sv5 = this.A0y;
                C0X0 c0x0 = this.mFragmentManager;
                c134476Sv5.A06 = c0x0;
                C6TK c6tk2 = c134476Sv5.A0p;
                C24750yX.A0G(c0x0, 0);
                c6tk2.A00 = c0x0;
                c134476Sv5.A0o.A00 = c0x0;
                C134476Sv c134476Sv6 = this.A0y;
                C0X0 childFragmentManager2 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
                c134476Sv6.A05 = childFragmentManager2;
                C6ZT c6zt = new C6ZT((C6ZR) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_messagelistlongclickoutside_MessageListLongClickOutsideInterfaceSpec", "Listener", new Object[]{c134476Sv6.A0c, c134476Sv6.A0Z, childFragmentManager2}));
                c134476Sv6.A0K = c6zt;
                c134476Sv6.A0o.A02 = c6zt;
                C134476Sv c134476Sv7 = this.A0y;
                C6ZU c6zu = new C6ZU(this.A0q, this);
                C6ZV c6zv = new C6ZV(this);
                C6TK c6tk3 = c134476Sv7.A0p;
                c6tk3.A02 = c6zu;
                c6tk3.A03 = c6zv;
                C135936Yy c135936Yy2 = c134476Sv7.A0G;
                if (c135936Yy2 != null) {
                    c135936Yy2.A00 = c6zu;
                }
                this.A1K.setVisibility(8);
                this.A09 = AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0e20);
                A0I();
                ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView3 = this.A0y.A0N;
                if (threadViewMessagesRecyclerView3 != null) {
                    threadViewMessagesRecyclerView3.setOnCreateContextMenuListener(this);
                    C6ZW c6zw = new View.OnAttachStateChangeListener() { // from class: X.6ZW
                        public C6ZW() {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(View view) {
                            C6SR.A0k(this.A00);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(View view) {
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            C6SR c6sr = this.A00;
                            ImmutableSet immutableSet2 = C6SR.A4C;
                            viewTreeObserver.removeOnPreDrawListener(c6sr.A28);
                            view.removeOnAttachStateChangeListener(this);
                        }
                    };
                    this.A1o = c6zw;
                    threadViewMessagesRecyclerView3.addOnAttachStateChangeListener(c6zw);
                }
                A0j(this);
                if (A10()) {
                    ((C40191pC) this.A1F.A0A.get()).A01 = (ViewGroup) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b17d8);
                }
                this.A1q = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: X.6ZX
                    public C6ZX() {
                    }

                    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
                    public void onGlobalFocusChanged(View view, View view2) {
                        C6SR c6sr = this.A00;
                        ImmutableSet immutableSet2 = C6SR.A4C;
                        if (view2 != null) {
                            for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
                                if (parent == c6sr.A09) {
                                    c6sr.A1c();
                                    return;
                                }
                            }
                        }
                    }
                };
                this.A0u = new InterfaceC163737kw() { // from class: X.6ZY
                    public C6ZY() {
                    }

                    @Override // p000X.InterfaceC163737kw
                    public void BeB(int i) {
                        InterfaceC165357np interfaceC165357np = C6SR.A02(this.A00).A03;
                        AnonymousClass066.A00(interfaceC165357np);
                        interfaceC165357np.BeM("user_explicit_action", i);
                    }

                    @Override // p000X.InterfaceC163737kw
                    public void BeN() {
                        InterfaceC165357np interfaceC165357np = C6SR.A02(this.A00).A03;
                        AnonymousClass066.A00(interfaceC165357np);
                        interfaceC165357np.DH9("jump_to_present");
                    }
                };
                C6ZZ c6zz = new C6ZZ(this);
                C135956Za c135956Za = new Object() { // from class: X.6Za
                    public C135956Za() {
                    }
                };
                C135966Zb c135966Zb = new C135966Zb(this);
                C135976Zc c135976Zc = new Object() { // from class: X.6Zc
                    public C135976Zc() {
                    }
                };
                C135986Zd c135986Zd = new C135986Zd(this);
                C4MP c4mp = (C4MP) AbstractC272018e.A05(201);
                Context context2 = this.A07;
                FbUserSession fbUserSession5 = this.A0F;
                AnonymousClass066.A00(fbUserSession5);
                FrameLayout frameLayout = this.A0C;
                C134476Sv c134476Sv8 = this.A0y;
                C0X0 childFragmentManager3 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
                AbstractC272018e.A0F(c4mp);
                C135996Ze c135996Ze = new C135996Ze(context2, frameLayout, childFragmentManager3, fbUserSession5, c135986Zd, c134476Sv8, c6zz, c135956Za, c135966Zb, c135976Zc);
                AbstractC272018e.A0D();
                this.A0t = c135996Ze;
                MigColorScheme migColorSchemeB0P = ((InterfaceC187048r6) c0m4.get()).B0P();
                C24750yX.A0G(migColorSchemeB0P, 0);
                C136026Zh c136026Zh = c135996Ze.A0D;
                if (c136026Zh != null) {
                    c136026Zh.A02 = migColorSchemeB0P;
                    if (c136026Zh.A03) {
                        C136026Zh.A00(c136026Zh);
                    }
                }
                C6TQ c6tq = this.A0q;
                C134276Sb c134276Sb = this.A3W;
                C24750yX.A0G(c134276Sb, 0);
                c6tq.A02.A05 = c134276Sb;
                if (this.A14 != EnumC28021Bz.A1V) {
                    C6TQ c6tq2 = this.A0q;
                    InterfaceC187048r6 interfaceC187048r63 = (InterfaceC187048r6) c0m4.get();
                    C24750yX.A0G(interfaceC187048r63, 0);
                    C6V9 c6v9 = c6tq2.A02;
                    if (C6V9.A06(c6v9)) {
                        c6v9.A04 = interfaceC187048r63;
                        if (c6v9.A0L.BH4().A0a("search_in_chat") == null) {
                            C6V9.A02(c6v9);
                        }
                    }
                }
                AEL ael = new AEL(this, 2);
                C136086Zo c136086Zo = (C136086Zo) this.A3A.get();
                FbUserSession fbUserSession6 = this.A0F;
                C24750yX.A0G(fbUserSession6, 0);
                c136086Zo.A01 = ael;
                C136136Zt c136136Zt = new InterfaceC162637j3() { // from class: X.6Zt
                    public final /* synthetic */ FbUserSession A00;
                    public final /* synthetic */ C136086Zo A01;

                    public C136136Zt(FbUserSession fbUserSession62, C136086Zo c136086Zo2) {
                        c136086Zo = c136086Zo2;
                        fbUserSession = fbUserSession62;
                    }

                    @Override // p000X.InterfaceC162637j3
                    public final void CWI(C56K c56k, UserKey userKey2) {
                        C24750yX.A0I(userKey2, c56k);
                        C136086Zo c136086Zo2 = c136086Zo;
                        ThreadKey threadKey = c136086Zo2.A00;
                        if (threadKey != null) {
                            if (threadKey.A1L() || threadKey.A1P() || threadKey.A1H()) {
                                if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36310482449924477L)) {
                                    return;
                                }
                            }
                            Map map2 = c136086Zo2.A05;
                            C56K c56k2 = (C56K) map2.get(userKey2);
                            if (c56k2 != c56k) {
                                if (c56k2 != null && c56k2.A06 == c56k.A06 && c56k2.A05.get(threadKey) == c56k.A05.get(threadKey)) {
                                    return;
                                }
                                if (map2.containsKey(userKey2)) {
                                    map2.remove(userKey2);
                                }
                                if (c56k.A00(threadKey)) {
                                    map2.put(userKey2, c56k);
                                }
                                InterfaceC162637j3 interfaceC162637j3 = c136086Zo2.A01;
                                if (interfaceC162637j3 != null) {
                                    interfaceC162637j3.CWI(c56k, userKey2);
                                }
                            }
                        }
                    }
                };
                ((C79H) c136086Zo2.A03).A00 = c136136Zt;
                ((C79H) c136086Zo2.A04).A00 = c136136Zt;
                if (bundle != null) {
                    this.A3S.CQC(bundle);
                    boolean z2 = bundle.getBoolean("is_opened", false);
                    this.A1f = z2;
                    if (z2) {
                        AnonymousClass066.A00(this.A0g);
                        this.A3R.A03(this.A0g);
                    }
                    this.A0b = (EnumC84483wH) bundle.getSerializable("composeMode");
                    this.A0J = (TriState) bundle.getSerializable("canReplyTo");
                    this.A0E = (C2MO) EnumHelper.A00(bundle.getString("cannotReplyReason"), C2MO.A0B);
                    if (this.A0b != EnumC84483wH.A04) {
                        A1c();
                    }
                    if (bundle.containsKey("trigger")) {
                        A1e((NavigationTrigger) bundle.getParcelable("trigger"));
                    }
                    if (bundle.containsKey("threadMessagesInitParams") && bundle.getParcelable("threadMessagesInitParams") != null) {
                        ThreadViewMessagesInitParams threadViewMessagesInitParams = (ThreadViewMessagesInitParams) bundle.getParcelable("threadMessagesInitParams");
                        this.A12 = threadViewMessagesInitParams;
                        this.A1G.A00 = threadViewMessagesInitParams.A04;
                    }
                    if (bundle.containsKey("currentFullScreenInlineVideoMessage") && bundle.containsKey("currentFullScreenVideoTimeStamp")) {
                        Parcelable parcelable = bundle.getParcelable("currentFullScreenInlineVideoMessage");
                        Parcelable parcelable2 = bundle.getParcelable("currentFullScreenVideoTimeStamp");
                        if (parcelable2 != null && parcelable != null) {
                            ThreadViewVideoDialogFragment threadViewVideoDialogFragment = (ThreadViewVideoDialogFragment) getChildFragmentManager().A0a("RestoreVideoOnRotationDialog");
                            this.A0x = threadViewVideoDialogFragment;
                            if (threadViewVideoDialogFragment == null) {
                                AbstractC93734aB.A1P(this);
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("messageKey", parcelable);
                                bundleA0G.putParcelable("videoStateKey", parcelable2);
                                ThreadViewVideoDialogFragment threadViewVideoDialogFragment2 = new ThreadViewVideoDialogFragment();
                                threadViewVideoDialogFragment2.setArguments(bundleA0G);
                                this.A0x = threadViewVideoDialogFragment2;
                                threadViewVideoDialogFragment2.A0x(getChildFragmentManager(), "RestoreVideoOnRotationDialog");
                            }
                        }
                    }
                    if (this.A0t != null && bundle.containsKey("jumpPillSavedState")) {
                        C135996Ze c135996Ze2 = this.A0t;
                        Bundle bundle2 = bundle.getBundle("jumpPillSavedState");
                        C24750yX.A0G(bundle2, 0);
                        boolean z3 = bundle2.getBoolean("should_show_unread_pill");
                        C136046Zj c136046Zj = c135996Ze2.A0F;
                        c136046Zj.A03 = z3;
                        C136046Zj.A01(c136046Zj);
                        ThreadKey threadKey = (ThreadKey) bundle2.getParcelable("thread_key");
                        if (threadKey != null) {
                            TriState triState = TriState.UNSET;
                            c135996Ze2.A02(triState, triState, threadKey, 0L);
                        }
                    }
                    this.A11 = (MessageDeepLinkInfo) bundle.getParcelable("deep_linked_message");
                }
                A0l(this);
                C136646ar c136646ar = this.A0a;
                if (c136646ar != null) {
                    c136646ar.A1q((InterfaceC187048r6) c0m4.get());
                }
                ((InterfaceC187048r6) c0m4.get()).A6K(this.A46);
                boolean z4 = this.A1b;
                this.A1b = true;
                A0E();
                C134776Tz c134776Tz = this.A0q.A07;
                MenuDialogFragment menuDialogFragment = (MenuDialogFragment) c134776Tz.A0W.getChildFragmentManager().A0a("message_menu_dialog");
                c134776Tz.A03 = menuDialogFragment;
                if (menuDialogFragment != null) {
                    menuDialogFragment.A02 = new AC9(c134776Tz, 1);
                }
                if (!z4 && this.A27) {
                    A1h(null, this.A1M, "initial_setup");
                }
                ((C136146Zv) this.A2z.get()).A00 = new InterfaceC36276HMc() { // from class: X.6a1
                    public C136206a1() {
                    }

                    @Override // p000X.InterfaceC36276HMc
                    public void CEy(ContentAppAttribution contentAppAttribution, ThreadKey threadKey2, List list) {
                        C6SR c6sr = this.A00;
                        ImmutableSet immutableSet2 = C6SR.A4C;
                        C6SR.A0J(C5QV.A16, ((A6P) c6sr.A2x.get()).A0D(AbstractC93734aB.A0M(c6sr), contentAppAttribution, threadKey2, "", list), c6sr);
                    }
                };
                ((MessagingPerformanceLogger) this.A2n.get()).A0R(5505049, A01(), (short) 46);
                Context contextRequireContext2 = requireContext();
                if (this.A0F != null) {
                    boolean z5 = ((C81553qT) this.A38.get()).A00(this.A0F);
                    C6Ht.A00(contextRequireContext2, "com.facebook.messenger.intents.MediaEditShareIntentHandler", z5);
                    if (this.A2A == C02P.A0Q) {
                        Context contextRequireContext3 = requireContext();
                        C34331dm c34331dm = (C34331dm) this.A2B.get();
                        FbUserSession fbUserSession7 = this.A0F;
                        if (fbUserSession7 == null) {
                            AnonymousClass066.A00(fbUserSession7);
                        } else if (!c34331dm.A03(fbUserSession7, 45)) {
                            boolean z6 = ((C40851JVd) this.A2y.get()).A00(AbstractC93734aB.A0M(this));
                            C6Ht.A00(contextRequireContext3, "com.facebook.messenger.intents.ShareIntentHandler", z6);
                        }
                    }
                    this.A0B = (ViewGroup) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0582);
                    if (this.A1k) {
                        A0G();
                    }
                    if (bundle == null && EnumC40731qI.A03 != this.A1N && (intent = requireActivity().getIntent()) != null) {
                        extensionParams = (ExtensionParams) intent.getParcelableExtra("extra_extension_params");
                    }
                    C0M4 c0m42 = this.A2U;
                    C135466Wr c135466Wr = (C135466Wr) c0m42.get();
                    int id = requireView().getId();
                    Context context3 = getContext();
                    C0X0 childFragmentManager4 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
                    ThreadViewColorScheme threadViewColorSchemeAf5 = ((InterfaceC22259Aif) c0m4.get()).Af5();
                    C24750yX.A0G(context3, 1);
                    C24750yX.A0G(childFragmentManager4, 2);
                    C24750yX.A0G(threadViewColorSchemeAf5, 3);
                    c135466Wr.A00 = id;
                    c135466Wr.A01 = context3;
                    c135466Wr.A02 = childFragmentManager4;
                    c135466Wr.A04 = threadViewColorSchemeAf5;
                    if (extensionParams != null) {
                        ((C135466Wr) c0m42.get()).A01(extensionParams);
                    }
                    if (this.A1c && bundle != null) {
                        bundle.getBundle("draftLooggerState");
                        this.A2S.get();
                    }
                    this.A3S.Bns();
                    C0DX.A08(-320743344, iA02);
                    return;
                }
            } else {
                AnonymousClass066.A00(c6zj);
            }
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        this.A3S.onActivityResult(i, i2, intent);
        if (i == 1003) {
            ((C136146Zv) this.A2z.get()).A02(intent, this, AbstractC93734aB.A0M(this), this.A0g);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A0F = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
        C34921ew c34921ew = this.A29;
        c34921ew.A00 = context;
        this.A07 = C0DE.A06(context, R.attr._name_removed__res_0x7f040d7f, C01942._name_removed__res_0x7f1f036b);
        C02M.A05("ThreadViewMessagesFragment.injectMe", -2013580509);
        try {
            this.A0G = (C49Y) C28231Dh.A01(context, 65619);
            this.A0M = (C186188pa) AbstractC272018e.A05(200);
            this.A0s = (C134366Sk) AbstractC272018e.A05(66683);
            this.A0l = (C134376Sl) AbstractC272018e.A05(68279);
            this.A0L = (C186188pa) AbstractC272018e.A05(65544);
            this.A1t = (C186188pa) AbstractC272018e.A05(207);
            this.A23 = (Q5F) AbstractC272018e.A05(148045);
            this.A0N = (C186188pa) AbstractC272018e.A05(205);
            this.A1s = (C186188pa) AbstractC272018e.A05(202);
            this.A1u = (C186188pa) AbstractC272018e.A05(204);
            this.A24 = (C40431JEa) AbstractC272018e.A05(114979);
            FbUserSession fbUserSession = this.A0F;
            Integer num = C1C7.A00;
            this.A1x = new C29931Lm(fbUserSession, 66124);
            this.A0V = new C29931Lm(fbUserSession, 99856);
            this.A1w = new C29931Lm(fbUserSession, 49297);
            this.A0X = new C29931Lm(fbUserSession, 49653);
            this.A0U = new C29931Lm(fbUserSession, 65741);
            this.A0P = new C29931Lm(fbUserSession, 67155);
            this.A0Q = new C29931Lm(fbUserSession, 68317);
            this.A0S = new C29931Lm(fbUserSession, 99682);
            this.A0Y = new C29931Lm(fbUserSession, 49551);
            this.A1y = new C29931Lm(fbUserSession, 49244);
            this.A1z = new C29931Lm(fbUserSession, 49499);
            this.A0R = new C29931Lm(fbUserSession, 66539);
            this.A0T = new C29931Lm(fbUserSession, 100807);
            this.A1v = new C29931Lm(fbUserSession, 66538);
            this.A0W = new C29931Lm(fbUserSession, 67375);
            this.A0Z = new C29931Lm(fbUserSession, 68611);
            this.A22 = new C134406So((C134386Sm) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_oldmessageslogger_OldMessagesLoggerSpec", "All", new Object[0]));
            this.A0O = new C29931Lm(fbUserSession, 68134);
            AbstractC272018e.A05(66045);
            this.A1c = true;
            C02M.A00(-6320466);
            this.A1Y = true;
            this.A1N = AbstractC40711qG.A00(context);
            this.A07 = new C5Z2(this.A07, C01942._name_removed__res_0x7f1f036e);
            this.A0k = C6SZ.A00(AbstractC35081fI.A00(this, C35101fK.A0A).getLifecycle(), new InterfaceC163687kr() { // from class: X.6Sp
                public C134416Sp() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
                @Override // p000X.InterfaceC163687kr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void CZw(ThreadKey threadKey) {
                    C35544Gu7 c35544Gu7;
                    ThreadPreviewParams threadPreviewParams;
                    Pj8 pj8;
                    C6SR c6sr = this.A00;
                    ImmutableSet immutableSet = C6SR.A4C;
                    C135506Ww c135506Ww = c6sr.A1E;
                    if (c135506Ww == null) {
                        AnonymousClass066.A00(c135506Ww);
                        throw C0RU.createAndThrow();
                    }
                    C34231dc c34231dc = c135506Ww.A00;
                    ThreadKey threadKey2 = c34231dc.A0H;
                    if (threadKey2 != null) {
                        ThreadViewParams threadViewParams = c34231dc.A0V;
                        String str = (threadViewParams == null || (threadPreviewParams = threadViewParams.A0F) == null || (pj8 = threadPreviewParams.A01) == null) ? null : pj8.mValue;
                        C60K c60k = c34231dc.A0c;
                        c60k.A00 = threadKey2;
                        if (!c60k.A02) {
                            c60k.A02 = true;
                            c60k.A03.Cm1();
                        }
                        C02M.A05("ThreadViewDataManager.subscribeToThread", 1960456818);
                        c34231dc.A1J.A0a(c34231dc.A0H, "data_manager_subscribe_to_thread");
                        C60O c60o = c34231dc.A0R;
                        if (c60o == null) {
                            Preconditions.checkNotNull(c60o);
                            throw C0RU.createAndThrow();
                        }
                        ThreadKey threadKey3 = c34231dc.A0H;
                        MessageDeepLinkInfo messageDeepLinkInfo = c34231dc.A0S;
                        String str2 = c34231dc.A0i;
                        ThreadViewSurfaceOptions threadViewSurfaceOptionsA04 = C34231dc.A04(c34231dc);
                        C34921ew c34921ew2 = c34231dc.A0b.A29;
                        C24750yX.A0G(threadKey3, 0);
                        C24750yX.A0G(c34921ew2, 4);
                        ThreadKey threadKey4 = c60o.A02;
                        if (threadKey4 != null && !threadKey4.equals(threadKey3)) {
                            throw C18N.A0k();
                        }
                        c60o.A02 = threadKey3;
                        if (c60o.A05 == null) {
                            Context context2 = c60o.A0E;
                            FbUserSession fbUserSession2 = c60o.A0G;
                            C180548eO c180548eO = new C180548eO(threadKey3, c60o);
                            InterfaceC165037nE interfaceC165037nE = c60o.A06;
                            if (interfaceC165037nE == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c60o.A05 = new C180598eT(context2, new InterfaceC22169Agx(context2, fbUserSession2, c34921ew2, threadKey3, c180548eO, interfaceC165037nE, threadViewSurfaceOptionsA04, str2, str) { // from class: X.8eP
                                public final C180588eS A00;

                                public C180558eP(Context context22, FbUserSession fbUserSession22, AbstractC90674Kz c34921ew22, ThreadKey threadKey32, C180548eO c180548eO2, InterfaceC165037nE interfaceC165037nE2, ThreadViewSurfaceOptions threadViewSurfaceOptionsA042, String str22, String str3) {
                                    this.A00 = new C180588eS((C180568eQ) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_data_secondaryload_SecondaryDataLoadInterfaceSpec", "All", new Object[]{context22, fbUserSession22, threadKey32, c180548eO2, interfaceC165037nE2, c34921ew22, str3 == null ? "" : str3, threadViewSurfaceOptionsA042, str22}));
                                }

                                /* JADX WARN: Removed duplicated region for block: B:1034:0x0a25  */
                                /* JADX WARN: Removed duplicated region for block: B:770:0x0402  */
                                /* JADX WARN: Removed duplicated region for block: B:805:0x04f7  */
                                /* JADX WARN: Removed duplicated region for block: B:811:0x0558 A[Catch: Exception -> 0x0a57, all -> 0x0a59, TryCatch #7 {Exception -> 0x0a57, blocks: (B:640:0x018c, B:642:0x019b, B:644:0x01a1, B:646:0x01b5, B:648:0x01bb, B:650:0x01c3, B:655:0x01d2, B:651:0x01c6, B:660:0x0217, B:662:0x021d, B:664:0x0223, B:666:0x0227, B:668:0x022e, B:670:0x0232, B:672:0x024b, B:674:0x0259, B:676:0x0268, B:681:0x0291, B:683:0x0297, B:684:0x029a, B:686:0x02ad, B:688:0x02b2, B:691:0x02ba, B:693:0x02be, B:695:0x02c2, B:697:0x02cc, B:698:0x02d7, B:700:0x02df, B:701:0x02ea, B:703:0x02ee, B:705:0x02f4, B:707:0x02fa, B:716:0x0322, B:718:0x0326, B:721:0x032f, B:723:0x0337, B:708:0x02fd, B:710:0x0316, B:712:0x031a, B:713:0x031e, B:714:0x0320, B:728:0x0358, B:730:0x035b, B:753:0x03cc, B:813:0x0568, B:815:0x0575, B:816:0x0578, B:818:0x057c, B:819:0x0580, B:734:0x036a, B:739:0x0373, B:741:0x037f, B:743:0x0385, B:745:0x03b4, B:747:0x03ba, B:749:0x03c0, B:751:0x03c4, B:811:0x0558, B:754:0x03d0, B:756:0x03d6, B:758:0x03dc, B:760:0x03e2, B:762:0x03e8, B:764:0x03f1, B:766:0x03f5, B:768:0x03f9, B:773:0x0409, B:775:0x041b, B:777:0x0421, B:781:0x043a, B:782:0x043e, B:784:0x0449, B:785:0x044d, B:786:0x046c, B:787:0x047a, B:789:0x047e, B:791:0x0486, B:793:0x0498, B:795:0x049e, B:799:0x04b7, B:800:0x04bb, B:802:0x04c6, B:803:0x04ca, B:804:0x04e9, B:806:0x04f9, B:807:0x0503, B:809:0x0509, B:810:0x051a, B:1050:0x0a51, B:1051:0x0a52, B:824:0x059a, B:826:0x05a4, B:828:0x05a8, B:829:0x05b3, B:831:0x05b9, B:833:0x05c3, B:835:0x05c9, B:837:0x05cf, B:840:0x05db, B:842:0x05df, B:844:0x05e5, B:846:0x05eb, B:848:0x05f4, B:850:0x05fa, B:852:0x0600, B:854:0x0605, B:839:0x05d4, B:855:0x060d, B:857:0x061a, B:862:0x0642, B:867:0x0657, B:869:0x065d, B:871:0x0664, B:876:0x068f, B:878:0x0695, B:880:0x069c, B:885:0x06c7, B:887:0x06d1, B:889:0x06da, B:894:0x0709, B:896:0x070f, B:898:0x0747, B:900:0x074b, B:901:0x074f, B:907:0x0791, B:909:0x079b, B:911:0x079f, B:913:0x07a3, B:915:0x07b3, B:920:0x07c9, B:925:0x07fb, B:927:0x0805, B:929:0x0811, B:931:0x0816, B:933:0x081a, B:934:0x0822, B:936:0x0828, B:938:0x0831, B:939:0x0834, B:941:0x0838, B:942:0x083c, B:944:0x0848, B:946:0x0851, B:951:0x085c, B:952:0x0860, B:954:0x0866, B:956:0x0872, B:958:0x087a, B:960:0x087e, B:962:0x0898, B:964:0x089c, B:965:0x08a0, B:970:0x08b9, B:975:0x08d1, B:977:0x08d7, B:979:0x08db, B:981:0x08e5, B:983:0x08e9, B:984:0x08f6, B:986:0x0928, B:987:0x0930, B:992:0x0985, B:993:0x0992, B:995:0x0996, B:1004:0x09ad, B:1006:0x09c3, B:1008:0x09c8, B:1010:0x09ce, B:1012:0x09d5, B:1014:0x09d9, B:1015:0x09db, B:1018:0x09e4, B:1020:0x09e8, B:1021:0x09f8, B:1023:0x09fc, B:1026:0x0a04, B:1028:0x0a08, B:1030:0x0a14, B:1032:0x0a18, B:1035:0x0a26, B:1040:0x0a3f, B:1042:0x0a47, B:1044:0x0a4b), top: B:1079:0x018c, outer: #6 }] */
                                @Override // p000X.InterfaceC22169Agx
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void CMQ(C60P c60p) {
                                    long j;
                                    boolean zA0F;
                                    Message messageA04;
                                    PlatformMetadata platformMetadata;
                                    PlatformMetadata platformMetadata2;
                                    boolean z;
                                    UserKey userKey;
                                    ThreadKey threadKey5;
                                    String string;
                                    ImmutableList immutableList;
                                    Object objPrevious;
                                    Uri uri;
                                    ThreadSummary threadSummary;
                                    ThreadKey threadKey6;
                                    String str3;
                                    MessagesCollection messagesCollection;
                                    Long lA0c;
                                    C118265hN c118265hNBG0;
                                    I8V i8vBHs;
                                    String strA0t;
                                    Long lA0c2;
                                    InterfaceC182638if interfaceC182638if;
                                    ListenableFuture listenableFutureA00;
                                    ImmutableList immutableList2;
                                    String str4;
                                    ThreadKey threadKey7;
                                    ThreadKey threadKey8;
                                    boolean zA0m;
                                    ImmutableList immutableList3;
                                    C180578eR c180578eR = this.A00.A00.A00;
                                    AtomicInteger atomicInteger = C1Y5.A04;
                                    atomicInteger.getAndIncrement();
                                    C1YE c1ye = c180578eR.A1C;
                                    c1ye.A05("messaging.threadview.data.secondaryload.SecondaryDataLoadInterfaceSpec", "onPrimaryDataLoaded");
                                    try {
                                        try {
                                            if (C180578eR.A0W(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.quickpromotion.chatentity.usercontrol.usercontroldataload.UserControlDataLoad", "onPrimaryDataLoaded");
                                                try {
                                                    UserControlDataLoad userControlDataLoad = c180578eR.A0P;
                                                    MessagesCollection messagesCollection2 = c60p.A01;
                                                    if (messagesCollection2 != null && (immutableList3 = messagesCollection2.A01) != null) {
                                                        int size = immutableList3.size();
                                                        int i = 0;
                                                        while (true) {
                                                            if (i >= size) {
                                                                break;
                                                            }
                                                            Message message = (Message) AbstractC93744aC.A0g(immutableList3, i);
                                                            if (((C181278g2) C273418w.A0D(userControlDataLoad.A03)).A00(message)) {
                                                                i++;
                                                            } else {
                                                                String str5 = message.A1f;
                                                                if (str5 != null) {
                                                                    userControlDataLoad.A08 = str5;
                                                                    C479629e c479629e = (C479629e) C273418w.A0D(userControlDataLoad.A02);
                                                                    String str6 = userControlDataLoad.A08;
                                                                    if (str6 == null) {
                                                                        C24750yX.A0O("mostRecentMessageId");
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    c479629e.A02(userControlDataLoad.A07, str6);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            if (C180578eR.A0Q(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.threadpresence.loader.ThreadPresenceDataLoad", "onPrimaryDataLoaded");
                                                ThreadPresenceDataLoad threadPresenceDataLoad = c180578eR.A0J;
                                                ThreadSummary threadSummary2 = c60p.A02;
                                                if (threadSummary2 != null && ((zA0m = ThreadKey.A0m((threadKey8 = threadSummary2.A0i))) || ThreadKey.A0o(threadKey8) || ThreadKey.A0b(threadKey8))) {
                                                    A19 a19 = (A19) C273418w.A0D(threadPresenceDataLoad.A01);
                                                    FbUserSession fbUserSession3 = threadPresenceDataLoad.A00;
                                                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(a19.A03);
                                                    if (zA0m && threadSummary2.A1B.size() <= 10 && threadKey8 != null) {
                                                        C125295v3 c125295v3 = (C125295v3) c0m4A0I.get();
                                                        String strA0g = C18O.A0g(threadKey8);
                                                        C205869pf c205869pf = a19.A04;
                                                        C24750yX.A0C(FbInjector.A00());
                                                        c125295v3.A04(fbUserSession3, c205869pf, strA0g);
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0R(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.threadsubtitledata.ThreadSubtitleData", "onPrimaryDataLoaded");
                                                ThreadSubtitleData threadSubtitleData = c180578eR.A0K;
                                                ThreadSummary threadSummary3 = c60p.A02;
                                                if (threadSummary3 != null && ((C136096Zp) C273418w.A0D(threadSubtitleData.A04)).A00 == null) {
                                                    ((C136096Zp) C273418w.A0D(threadSubtitleData.A04)).A06(threadSubtitleData.A01, ((C5TM) C273418w.A0D(threadSubtitleData.A03)).A04(threadSummary3));
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0P(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.groupthreadsubtitledata.GroupThreadSubtitleData", "onPrimaryDataLoaded");
                                                GroupThreadSubtitleData groupThreadSubtitleData = c180578eR.A0I;
                                                ThreadSummary threadSummary4 = c60p.A02;
                                                if (threadSummary4 != null) {
                                                    C34224GDh c34224GDh = groupThreadSubtitleData.A03;
                                                    if (c34224GDh.A00 == null) {
                                                        c34224GDh.A00(threadSummary4);
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0a(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadview.banner.data.ThreadViewBannerDataManager", "onPrimaryDataLoaded");
                                                ThreadViewBannerDataManager threadViewBannerDataManager = c180578eR.A0T;
                                                FbUserSession fbUserSession4 = threadViewBannerDataManager.A05;
                                                ThreadSummary threadSummary5 = c60p.A02;
                                                if (AbstractC171517zU.A02(fbUserSession4, threadSummary5)) {
                                                    AbstractC171517zU.A01(threadViewBannerDataManager.A04, fbUserSession4, (threadSummary5 == null || (threadKey7 = threadSummary5.A0i) == null) ? null : AbstractC165617oR.A0r(threadKey7.A04), new C22371AkX(29, c60p, threadViewBannerDataManager));
                                                } else {
                                                    C273418w.A07(threadViewBannerDataManager.A07).A06(new LCV(c60p, threadViewBannerDataManager));
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            try {
                                                if (C180578eR.A0A(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.business.bizrtc.entrypoint.dataload.PageRtcEntrypointDataLoad", "onPrimaryDataLoaded");
                                                    try {
                                                        PageRtcEntrypointDataLoad pageRtcEntrypointDataLoad = c180578eR.A03;
                                                        C180548eO c180548eO2 = c180578eR.A1D;
                                                        ThreadKey threadKey9 = c180578eR.A1B;
                                                        int iA04 = AbstractC93754aD.A04(c180548eO2, threadKey9, 1);
                                                        User user = c60p.A04;
                                                        if ((user != null && user.A0D()) || C1CL.A00(pageRtcEntrypointDataLoad.A00).mIsPageContext) {
                                                            C03G c03g = new C03G();
                                                            String strA15 = AbstractC93734aB.A15(threadKey9);
                                                            c03g.element = strA15;
                                                            final FbUserSession fbUserSession5 = pageRtcEntrypointDataLoad.A00;
                                                            String str7 = ((FbUserSessionImpl) fbUserSession5).A00;
                                                            if (user != null && user.A0F() && C1CL.A00(fbUserSession5).mIsPageContext) {
                                                                c03g.element = str7;
                                                                str7 = strA15;
                                                            }
                                                            final FWW fww = (FWW) C273418w.A0D(pageRtcEntrypointDataLoad.A01);
                                                            String str8 = (String) c03g.element;
                                                            final C99D c99d = new C99D(pageRtcEntrypointDataLoad, c180548eO2, c03g);
                                                            C24750yX.A0G(str8, 1);
                                                            C24750yX.A0G(str7, iA04);
                                                            final C99G c99g = new C99G();
                                                            GraphQlQueryParamSet graphQlQueryParamSet = c99g.A01;
                                                            graphQlQueryParamSet.A06("page_id", str8);
                                                            graphQlQueryParamSet.A06("user_id", str7);
                                                            AbstractC165627oS.A0N().A06(new Runnable() { // from class: X.99E
                                                                public static final String __redex_internal_original_name = "PageRtcEntrypointV2Fetcher$fetchPageRTCButtonVisibility$1";

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    FWW fww2 = fww;
                                                                    C5LB c5lb = (C5LB) C273418w.A0D(fww2.A02);
                                                                    FbUserSession fbUserSession6 = fbUserSession5;
                                                                    C273418w.A0G(fww2.A01);
                                                                    c5lb.A04(new C99F(c99d, 0), AbstractC119455kA.A00(C1O9.A02(fbUserSession6).A06(C84793wt.A00(((AbstractC91064Mx) c99g.ACR()).A03()))), "biz_rtc_entrypoint_setting_query_v2");
                                                                }
                                                            });
                                                        }
                                                        C18P.A18(c1ye);
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                }
                                                if (C180578eR.A0C(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.business.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad", "onPrimaryDataLoaded");
                                                    IceBreakerReEngagementDataLoad iceBreakerReEngagementDataLoad = c180578eR.A05;
                                                    User user2 = c60p.A04;
                                                    if (user2 != null && user2.A0D() && !iceBreakerReEngagementDataLoad.A00) {
                                                        iceBreakerReEngagementDataLoad.A00 = true;
                                                        ThreadSummary threadSummary6 = c60p.A02;
                                                        if (threadSummary6 != null && (str4 = threadSummary6.A1p) != null) {
                                                            long j2 = threadSummary6.A0A;
                                                            C0M4 c0m4A0I2 = AbstractC165607oQ.A0I(iceBreakerReEngagementDataLoad.A03);
                                                            FbUserSession fbUserSession6 = iceBreakerReEngagementDataLoad.A01;
                                                            if (C18N.A08(C1CO.A08(), 36595505069230906L) > 0 && j2 + (r5 * 60000) <= System.currentTimeMillis() && !C18N.A1X(C1CO.A09(c0m4A0I2), 36322950739152426L)) {
                                                                ((C22991Av2) C273418w.A0D(iceBreakerReEngagementDataLoad.A02)).A00(fbUserSession6, new ABT(iceBreakerReEngagementDataLoad, str4), AbstractC93734aB.A15(iceBreakerReEngagementDataLoad.A04), null);
                                                            }
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0J(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.contextbanner.core.threadviewdata.ContextBannerThreadData", "onPrimaryDataLoaded");
                                                    ContextBannerThreadData contextBannerThreadData = c180578eR.A0C;
                                                    ListenableFuture listenableFuture = contextBannerThreadData.A00;
                                                    if (listenableFuture != null) {
                                                        listenableFuture.cancel(false);
                                                    }
                                                    contextBannerThreadData.A00 = null;
                                                    FbUserSession fbUserSession7 = contextBannerThreadData.A02;
                                                    C182528iT c182528iT = (C182528iT) AbstractC29061Hl.A06(fbUserSession7, 67224);
                                                    C182538iU c182538iU = c182528iT.A01;
                                                    if (c182538iU != null) {
                                                        User user3 = c60p.A04;
                                                        String str9 = (user3 == null || !user3.A0C()) ? "FACEBOOK" : "INSTAGRAM";
                                                        ThreadSummary threadSummary7 = c60p.A02;
                                                        boolean z2 = (threadSummary7 == null || threadSummary7.A1p == null) ? false : true;
                                                        if (c182538iU.A00 != 0) {
                                                            AbstractC93744aC.A0O(c182538iU.A03).flowAnnotate(c182538iU.A00, "context_lines_receiver_user_type", str9);
                                                        }
                                                        if (c182538iU.A00 != 0) {
                                                            AbstractC93744aC.A0O(c182538iU.A03).flowAnnotate(c182538iU.A00, "context_lines_is_existing_thread", z2);
                                                        }
                                                    }
                                                    C182548iV c182548iV = c182528iT.A00;
                                                    if (c182548iV != null) {
                                                        ThreadSummary threadSummary8 = c60p.A02;
                                                        if (threadSummary8 == null || threadSummary8.A0A <= 0) {
                                                            User user4 = c60p.A04;
                                                            String str10 = (user4 == null || !user4.A0C()) ? "FACEBOOK" : "INSTAGRAM";
                                                            if (C182548iV.A00(c182548iV)) {
                                                                C273418w.A0C(c182548iV.A01).markerAnnotate(431691035, "context_lines_receiver_user_type", str10);
                                                            }
                                                        } else {
                                                            c182548iV.A01();
                                                        }
                                                    }
                                                    C123615rp c123615rp = (C123615rp) AbstractC29061Hl.A06(fbUserSession7, 67209);
                                                    Context context3 = contextBannerThreadData.A01;
                                                    ThreadSummary threadSummary9 = c60p.A02;
                                                    ThreadKey threadKey10 = contextBannerThreadData.A03;
                                                    User user5 = c60p.A04;
                                                    MessagesCollection messagesCollection3 = c60p.A01;
                                                    Message messageA05 = null;
                                                    if (messagesCollection3 != null && messagesCollection3.A02) {
                                                        messageA05 = messagesCollection3.A05();
                                                    }
                                                    SparseArray sparseArray = c123615rp.A00;
                                                    synchronized (sparseArray) {
                                                        try {
                                                            interfaceC182638if = (InterfaceC182638if) sparseArray.get(C18O.A03(threadKey10));
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                    if (interfaceC182638if != null) {
                                                        listenableFutureA00 = new C1FJ(interfaceC182638if);
                                                    } else if (user5 != null) {
                                                        boolean z3 = true;
                                                        boolean zA1S = AnonymousClass001.A1S(messageA05);
                                                        if (threadSummary9 != null && threadSummary9.A1p != null) {
                                                            z3 = false;
                                                        }
                                                        if (zA1S || z3) {
                                                            FbUserSession fbUserSession8 = c123615rp.A01;
                                                            C47690Mma c47690Mma = (C47690Mma) C1Y5.A00("com_facebook_messaging_contextbanner_plugins_interfaces_fetcher_ContextItemFetcherInterfaceSpec", "All", new Object[]{context3, threadKey10, threadSummary9, user5, fbUserSession8});
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            MVM mvm = c47690Mma.A00;
                                                            atomicInteger.getAndIncrement();
                                                            C1YE c1ye2 = mvm.A05;
                                                            c1ye2.A05("messaging.contextbanner.fetcher.ContextItemFetcherInterfaceSpec", "fetchContextItems");
                                                            listenableFutureA00 = null;
                                                            c1ye2.A00();
                                                            Object objA0D = C273418w.A0D(c123615rp.A02);
                                                            if (threadSummary9 == null) {
                                                                if (ThreadKey.A0q(threadKey10) && (!user5.A0D() || (immutableList2 = user5.A0t) == null || !immutableList2.contains(FL3.COMMERCE_NUX_ENABLED))) {
                                                                    listenableFutureA00 = ((GCo) C273418w.A0D(c123615rp.A03)).A00(fbUserSession8, threadSummary9, user5);
                                                                }
                                                            } else if (((C177378Uo) objA0D).A00(threadKey10, threadSummary9, user5, AnonymousClass001.A1S(messageA05))) {
                                                                if (ThreadKey.A0n(threadKey10) || ThreadKey.A0a(threadKey10)) {
                                                                    MarketplaceThreadData marketplaceThreadData = threadSummary9.A0l;
                                                                    String str11 = ((FbUserSessionImpl) fbUserSession8).A02;
                                                                    if (marketplaceThreadData != null && marketplaceThreadData.A08) {
                                                                        MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A00;
                                                                        if (marketplaceThreadUserData != null) {
                                                                            boolean z4 = str11.equals(marketplaceThreadUserData.A08);
                                                                            if (z4) {
                                                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC93724aA.A00(42));
                                                                                MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A01;
                                                                                if (marketplaceThreadUserData2 != null) {
                                                                                    if (c62112rgA0A.isSampled()) {
                                                                                        String str12 = marketplaceThreadData.A05;
                                                                                        String str13 = marketplaceThreadUserData2.A08;
                                                                                        c62112rgA0A.A7f(AbstractC93724aA.A00(10), AbstractC93724aA.A00(1369));
                                                                                        c62112rgA0A.A6X("productItemID", Long.valueOf(str12 != null ? Long.parseLong(str12) : 0L));
                                                                                        c62112rgA0A.A6X(ECE.A00(17), Long.valueOf(str13 != null ? Long.parseLong(str13) : 0L));
                                                                                        c62112rgA0A.A7f("surface", "messenger_thread_view");
                                                                                        c62112rgA0A.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                                                                                        c62112rgA0A.Beo();
                                                                                    }
                                                                                    listenableFutureA00 = ((GCo) C273418w.A0D(c123615rp.A03)).A01(marketplaceThreadUserData2, true);
                                                                                }
                                                                            } else {
                                                                                MarketplaceThreadUserData marketplaceThreadUserData3 = marketplaceThreadData.A01;
                                                                                if (marketplaceThreadUserData3 != null && str11.equals(marketplaceThreadUserData3.A08)) {
                                                                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), AbstractC93724aA.A00(42));
                                                                                    MarketplaceThreadUserData marketplaceThreadUserData4 = marketplaceThreadData.A00;
                                                                                    if (marketplaceThreadUserData4 != null) {
                                                                                        if (c62112rgA0A2.isSampled()) {
                                                                                            String str14 = marketplaceThreadData.A05;
                                                                                            String str15 = marketplaceThreadUserData4.A08;
                                                                                            c62112rgA0A2.A7f(AbstractC93724aA.A00(10), AbstractC93724aA.A00(1366));
                                                                                            c62112rgA0A2.A6X("productItemID", Long.valueOf(str14 != null ? Long.parseLong(str14) : 0L));
                                                                                            c62112rgA0A2.A6X(ECE.A00(17), Long.valueOf(str15 != null ? Long.parseLong(str15) : 0L));
                                                                                            c62112rgA0A2.A7f("surface", "messenger_thread_view");
                                                                                            c62112rgA0A2.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                                                                                            c62112rgA0A2.Beo();
                                                                                        }
                                                                                        listenableFutureA00 = ((GCo) C273418w.A0D(c123615rp.A03)).A01(marketplaceThreadUserData4, false);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (messageA05 != null) {
                                                                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                                                        C4GG c4ggA0e = C18N.A0e(threadSummary9.A1B);
                                                                        while (c4ggA0e.hasNext()) {
                                                                            ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e.next();
                                                                            C24750yX.A0F(threadParticipant);
                                                                            builderA0x.add((Object) C2NN.A00(threadParticipant));
                                                                        }
                                                                        ListenableFuture listenableFutureA002 = ((C114305Yu) AbstractC93754aD.A0l(66827)).A00(C1C4.A01(builderA0x)).A00();
                                                                        AO8 ao8 = AO8.A00;
                                                                        C0M4 c0m4 = c123615rp.A04.A00;
                                                                        listenableFutureA00 = C2AA.A00(new C35928H7s(context3, fbUserSession8, c123615rp, messageA05, threadSummary9), C2AA.A02(ao8, listenableFutureA002, (Executor) c0m4.get()), (Executor) c0m4.get());
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            C182538iU c182538iU2 = ((C182528iT) AbstractC29061Hl.A06(c123615rp.A01, 67224)).A01;
                                                            if (c182538iU2 != null) {
                                                                c182538iU2.A02 = true;
                                                            }
                                                            listenableFutureA00 = null;
                                                        }
                                                    } else {
                                                        listenableFutureA00 = null;
                                                    }
                                                    contextBannerThreadData.A00 = listenableFutureA00;
                                                    if (listenableFutureA00 == null) {
                                                        contextBannerThreadData.A04.A01(InterfaceC182638if.class, C141266jF.A00);
                                                        C182538iU c182538iU3 = c182528iT.A01;
                                                        if (c182538iU3 != null) {
                                                            c182538iU3.A00();
                                                        }
                                                        C182548iV c182548iV2 = c182528iT.A00;
                                                        if (c182548iV2 != null) {
                                                            c182548iV2.A01();
                                                        }
                                                    } else {
                                                        C1E6.A0D(new AnonymousClass949(c182528iT, contextBannerThreadData, 1), listenableFutureA00);
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0L(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.montage.msys.storiesthreadviewdata.StoriesThreadViewData", "onPrimaryDataLoaded");
                                                    StoriesThreadViewData storiesThreadViewData = c180578eR.A0E;
                                                    if (storiesThreadViewData.A03.get() && (messagesCollection = c60p.A01) != null) {
                                                        C1F6 c1f6 = new C1F6();
                                                        C4GG c4ggA0e2 = C18N.A0e(messagesCollection.A01);
                                                        while (c4ggA0e2.hasNext()) {
                                                            Message message2 = (Message) c4ggA0e2.next();
                                                            String str16 = message2.A1k;
                                                            if (str16 != null) {
                                                                try {
                                                                    if (!AbstractC18130li.A0Q(str16) && (lA0c = C18O.A0c(str16)) != null) {
                                                                        c1f6.A08(lA0c);
                                                                    }
                                                                } catch (NumberFormatException e3) {
                                                                    C18960nH.A0Q("StoriesThreadViewData", e3, "Story ID is not a number");
                                                                }
                                                            }
                                                            InterfaceC22304AjR interfaceC22304AjR = message2.A09;
                                                            if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (i8vBHs = c118265hNBG0.BHs()) != null && (strA0t = i8vBHs.A0t(1717754021)) != null) {
                                                                try {
                                                                    if (!AbstractC18130li.A0Q(strA0t) && (lA0c2 = C18O.A0c(strA0t)) != null) {
                                                                        c1f6.A08(lA0c2);
                                                                    }
                                                                } catch (NumberFormatException e4) {
                                                                    C18960nH.A0Q("StoriesThreadViewData", e4, "Story ID is not a number");
                                                                }
                                                            }
                                                        }
                                                        ImmutableSet immutableSetBuild = c1f6.build();
                                                        C24750yX.A0F(immutableSetBuild);
                                                        if (!immutableSetBuild.isEmpty()) {
                                                            ((C51442Pk) C273418w.A0D(storiesThreadViewData.A00)).BeF(immutableSetBuild, C273418w.A0E(storiesThreadViewData.A01), new C29959E3a(storiesThreadViewData, 4));
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0Y(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.threadview.message.detail.core.secondarydataload.MessageDetailThreadViewDataManager", "onPrimaryDataLoaded");
                                                    c180578eR.A0R.A00 = c60p;
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0B(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad", "onPrimaryDataLoaded");
                                                    BuyerViewCatalogEntrypointDataLoad buyerViewCatalogEntrypointDataLoad = c180578eR.A04;
                                                    User user6 = c60p.A04;
                                                    if (user6 != null && user6.A0D()) {
                                                        ((C30449ENp) C273418w.A0D(buyerViewCatalogEntrypointDataLoad.A01)).A00(buyerViewCatalogEntrypointDataLoad.A00, AbstractC93734aB.A15(buyerViewCatalogEntrypointDataLoad.A02), new C22557Anc(buyerViewCatalogEntrypointDataLoad, 44));
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0E(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.business.p2bdifferentiation.secondarydata.P2BDifferentiationDataLoad", "onPrimaryDataLoaded");
                                                    final P2BDifferentiationDataLoad p2BDifferentiationDataLoad = c180578eR.A07;
                                                    User user7 = c60p.A04;
                                                    if (user7 != null && user7.A0D()) {
                                                        ((C22991Av2) C273418w.A0D(p2BDifferentiationDataLoad.A01)).A00(p2BDifferentiationDataLoad.A00, new EA4() { // from class: X.99C
                                                            @Override // p000X.EA4
                                                            public void C4R() {
                                                                C18960nH.A0E("P2BDifferentiationDataLoad", "Error querying Page Vertical");
                                                            }

                                                            @Override // p000X.EA4
                                                            public void CD1() {
                                                            }

                                                            @Override // p000X.EA4
                                                            public void CXm(C99H c99h) {
                                                                String strA0t2;
                                                                boolean booleanValue;
                                                                EnumC198309Yl enumC198309Yl;
                                                                HT4 ht4A0J;
                                                                HT4 ht4 = (HT4) c99h.A0T(C58462jc.class, -370149678);
                                                                try {
                                                                    if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, 979033755, -2040825773)) == null) {
                                                                        strA0t2 = null;
                                                                        if (ht4 == null) {
                                                                            booleanValue = false;
                                                                        }
                                                                        enumC198309Yl = EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                                        p2BDifferentiationDataLoad.A03.A02(new C99A(enumC198309Yl, strA0t2, booleanValue));
                                                                        return;
                                                                    }
                                                                    strA0t2 = ht4A0J.A0t(394336687);
                                                                    p2BDifferentiationDataLoad.A03.A02(new C99A(enumC198309Yl, strA0t2, booleanValue));
                                                                    return;
                                                                } catch (IllegalArgumentException e5) {
                                                                    C18960nH.A0H("P2BDifferentiationDataLoad", "Error calling change notifier for P2B differentiation secondary data", e5);
                                                                    return;
                                                                }
                                                                booleanValue = ht4.getBooleanValue(2057852070);
                                                                enumC198309Yl = (EnumC198309Yl) ht4.A0h(EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1695123733);
                                                                if (enumC198309Yl == null) {
                                                                    enumC198309Yl = EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                                }
                                                            }
                                                        }, AbstractC93734aB.A15(p2BDifferentiationDataLoad.A02), null);
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0K(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.events.threadview.eventssecondarydata.EventsSecondaryData", "onPrimaryDataLoaded");
                                                    EventsSecondaryData eventsSecondaryData = c180578eR.A0D;
                                                    if (C2TH.A08(c60p.A02) && !eventsSecondaryData.A05.getAndSet(true)) {
                                                        LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(((N3J) AbstractC29061Hl.A06(eventsSecondaryData.A02, 131658)).A01(eventsSecondaryData.A03.A04));
                                                        eventsSecondaryData.A00 = liveDataDistinctUntilChanged;
                                                        liveDataDistinctUntilChanged.observeForever(eventsSecondaryData.A01);
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0N(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader", "onPrimaryDataLoaded");
                                                    BiimThreadActionSystemDataLoader biimThreadActionSystemDataLoader = c180578eR.A0G;
                                                    if (!biimThreadActionSystemDataLoader.A02) {
                                                        biimThreadActionSystemDataLoader.A02 = true;
                                                        C187458rp c187458rp = new C187458rp(biimThreadActionSystemDataLoader, 41);
                                                        long jA0w = biimThreadActionSystemDataLoader.A07.A0w();
                                                        C9T2 c9t2 = (C9T2) AbstractC29061Hl.A06(biimThreadActionSystemDataLoader.A03, 69396);
                                                        boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36321597824452319L);
                                                        User userAwz = ((C4BJ) C273418w.A0D(biimThreadActionSystemDataLoader.A05)).Awz();
                                                        long j3 = (userAwz == null || (str3 = userAwz.A17) == null) ? -1L : Long.parseLong(str3);
                                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c9t2, 0);
                                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new AF6(mailboxFutureImplA04, new AbstractC89134Dp(interfaceExecutorC879147rA0P) { // from class: X.9T6
                                                            public final /* synthetic */ C9T2 A00;

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            public C9T6(InterfaceExecutorC879147r interfaceExecutorC879147rA0P2, C9T2 c9t22) {
                                                                super(interfaceExecutorC879147rA0P2);
                                                                c9t2 = c9t22;
                                                            }

                                                            @Override // p000X.AbstractC89134Dp
                                                            public C4AO A00() {
                                                                C9T2 c9t22 = c9t2;
                                                                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c9t22.mMailboxApiHandleMetaProvider.ARm(0);
                                                                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                                if (!interfaceExecutorC879147rARm.CtE(new C190858yi(3, c9t22, mailboxFutureImplA042, this))) {
                                                                    mailboxFutureImplA042.cancel(false);
                                                                }
                                                                return mailboxFutureImplA042;
                                                            }
                                                        }, c9t22, jA0w, j3, zA1V), false);
                                                        mailboxFutureImplA04.addResultCallback(C273418w.A0E(biimThreadActionSystemDataLoader.A06), new C187358rd((Function1) c187458rp, 14));
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0G(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.communitymessaging.participation.secondarydata.ParticipationSecondaryDataImplementation", "onPrimaryDataLoaded");
                                                    ParticipationSecondaryDataImplementation participationSecondaryDataImplementation = c180578eR.A09;
                                                    if (participationSecondaryDataImplementation.A05.get() && (threadSummary = c60p.A02) != null && (threadKey6 = threadSummary.A0g) != null) {
                                                        LiveData liveDataA01 = ((C30392ELa) participationSecondaryDataImplementation.A06.getValue()).A01(threadKey6);
                                                        participationSecondaryDataImplementation.A01 = liveDataA01;
                                                        if (liveDataA01 != null) {
                                                            liveDataA01.observeForever(participationSecondaryDataImplementation.A02);
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0M(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.msys.contacts.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation", "onPrimaryDataLoaded");
                                                    ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation = c180578eR.A0F;
                                                    AbstractC165617oR.A0L(threadViewOtherUserLoaderImplementation.A05).A00(threadViewOtherUserLoaderImplementation.A00, threadViewOtherUserLoaderImplementation.A01, AbstractC93744aC.A0P(threadViewOtherUserLoaderImplementation.A06.A02)).A02(new C90O(threadViewOtherUserLoaderImplementation, 1));
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A08(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.avatar.socialstickers.disclaimer.secondarydata.SocialStickersDataLoad", "onPrimaryDataLoaded");
                                                    SocialStickersDataLoad socialStickersDataLoad = c180578eR.A01;
                                                    if (socialStickersDataLoad.A05.get() && !((C141246jD) C273418w.A0D(socialStickersDataLoad.A02)).A01) {
                                                        MessagesCollection messagesCollection4 = c60p.A01;
                                                        String string2 = null;
                                                        if (messagesCollection4 != null && (immutableList = messagesCollection4.A01) != null) {
                                                            ListIterator listIterator = immutableList.listIterator(immutableList.size());
                                                            loop3: while (true) {
                                                                if (!listIterator.hasPrevious()) {
                                                                    objPrevious = null;
                                                                    break;
                                                                }
                                                                objPrevious = listIterator.previous();
                                                                Message message3 = (Message) objPrevious;
                                                                if (message3 == null) {
                                                                    C24750yX.A0F(message3);
                                                                }
                                                                ParticipantInfo participantInfo = message3.A0L;
                                                                if (C24750yX.areEqual(participantInfo != null ? participantInfo.A0G.f3830id : null, AbstractC93734aB.A15(socialStickersDataLoad.A04))) {
                                                                    ImmutableList immutableList4 = message3.A10;
                                                                    C24750yX.A0C(immutableList4);
                                                                    if (!(immutableList4 instanceof Collection) || !immutableList4.isEmpty()) {
                                                                        Iterator<E> it = immutableList4.iterator();
                                                                        while (it.hasNext()) {
                                                                            Attachment attachment = (Attachment) it.next();
                                                                            if (attachment.A04 == EnumC55002cn.STICKER && attachment.A01 > 1) {
                                                                                break loop3;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Message message4 = (Message) objPrevious;
                                                            if (message4 != null) {
                                                                Sticker stickerA02 = ((C139266fc) C273418w.A0D(socialStickersDataLoad.A03)).A02(message4.A1w);
                                                                C141246jD c141246jD = (C141246jD) C273418w.A0D(socialStickersDataLoad.A02);
                                                                ThreadKey threadKey11 = socialStickersDataLoad.A04;
                                                                if (stickerA02 != null && (uri = stickerA02.A08) != null) {
                                                                    string2 = uri.toString();
                                                                }
                                                                c141246jD.A00(new DisclaimerTriggerSource.StickerReceive(string2), threadKey11);
                                                            }
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0T(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.publicchats.seencount.secondarydataloader.BroadcastChannelSeenCountDataLoader", "onPrimaryDataLoaded");
                                                    BroadcastChannelSeenCountDataLoader broadcastChannelSeenCountDataLoader = c180578eR.A0M;
                                                    broadcastChannelSeenCountDataLoader.A00 = c60p;
                                                    broadcastChannelSeenCountDataLoader.A00();
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A09(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.business.agent.biim.secondarydata.AiAgentActiveSecondaryDataLoader", "onPrimaryDataLoaded");
                                                    AiAgentActiveSecondaryDataLoader aiAgentActiveSecondaryDataLoader = c180578eR.A02;
                                                    ThreadSummary threadSummary10 = c60p.A02;
                                                    if (threadSummary10 != null && (threadKey5 = threadSummary10.A0i) != null && (string = AbstractC165617oR.A0j(threadKey5).toString()) != null) {
                                                        C206779rM c206779rM = aiAgentActiveSecondaryDataLoader.A02;
                                                        if (c206779rM != null) {
                                                            ((C207639tI) C273418w.A0D(aiAgentActiveSecondaryDataLoader.A01)).A03.remove(c206779rM);
                                                        }
                                                        C206779rM c206779rM2 = new C206779rM(aiAgentActiveSecondaryDataLoader, string);
                                                        aiAgentActiveSecondaryDataLoader.A02 = c206779rM2;
                                                        ((C207639tI) C273418w.A0D(aiAgentActiveSecondaryDataLoader.A01)).A03.add(c206779rM2);
                                                        C207639tI c207639tI = (C207639tI) C273418w.A0D(aiAgentActiveSecondaryDataLoader.A01);
                                                        C24750yX.A0G(aiAgentActiveSecondaryDataLoader.A00, 0);
                                                        if (C24750yX.areEqual(c207639tI.A02.get(string), false)) {
                                                            aiAgentActiveSecondaryDataLoader.A03.A03(false, "BUSINESS_AI_BOT_THREAD_HANDLED");
                                                        } else {
                                                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                            graphQlQueryParamSetA0U.A06("id", string);
                                                            C1E6.A0E(new AOH(string, c207639tI, 1), AbstractC93744aC.A0T(c207639tI.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9EW.class, null, "IsThreadHandledByAiAgentQuery", null, "fbandroid", null, -1890601057, 0, 675962257L, 675962257L, false, true))), (ExecutorService) C273418w.A0D(c207639tI.A01));
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0F(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.communitymessaging.inthreadtranslation.secondarydataload.MessagingInThreadTranslationsToggleSecondaryDataLoad", "onPrimaryDataLoaded");
                                                    AbstractC1926596o abstractC1926596o = (AbstractC1926596o) AbstractC29061Hl.A06(c180578eR.A08.A00, 69323);
                                                    synchronized (abstractC1926596o) {
                                                        try {
                                                            abstractC1926596o.A03();
                                                        } finally {
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0V(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.quickpromotion.chatentity.quickreplies.dataload.ChatEntityQuickRepliesDataLoad", "onPrimaryDataLoaded");
                                                    ChatEntityQuickRepliesDataLoad chatEntityQuickRepliesDataLoad = c180578eR.A0O;
                                                    C0M4 c0m4A0I3 = AbstractC165607oQ.A0I(chatEntityQuickRepliesDataLoad.A00);
                                                    if (C24750yX.areEqual(C18O.A0g(chatEntityQuickRepliesDataLoad.A01), "272444046603812")) {
                                                        MessagesCollection messagesCollection5 = c60p.A01;
                                                        if (messagesCollection5 != null && (messageA04 = messagesCollection5.A04()) != null) {
                                                            c0m4A0I3.get();
                                                            ParticipantInfo participantInfo2 = messageA04.A0L;
                                                            if (C24750yX.areEqual((participantInfo2 == null || (userKey = participantInfo2.A0G) == null) ? null : userKey.f3830id, "272444046603812")) {
                                                                ImmutableMap immutableMap = messageA04.A1D;
                                                                if (immutableMap != null) {
                                                                    platformMetadata = (PlatformMetadata) immutableMap.get(EnumC113895Vy.A0B);
                                                                    platformMetadata2 = (PlatformMetadata) immutableMap.get(EnumC113895Vy.A0C);
                                                                } else {
                                                                    platformMetadata = null;
                                                                    platformMetadata2 = null;
                                                                }
                                                                ThreadSummary threadSummary11 = c60p.A02;
                                                                String str17 = threadSummary11 != null ? threadSummary11.A1p : null;
                                                                if (platformMetadata != null && (platformMetadata instanceof QuickRepliesPlatformMetadata)) {
                                                                    C180548eO c180548eO3 = chatEntityQuickRepliesDataLoad.A02;
                                                                    ImmutableList immutableListA0d = C18N.A0d(((QuickRepliesPlatformMetadata) platformMetadata).A00);
                                                                    if (platformMetadata2 == null || !(platformMetadata2 instanceof QuickReplyTypePlatformMetadata)) {
                                                                        z = true;
                                                                        c180548eO3.A02(new C8ZF(immutableListA0d, str17, z));
                                                                    } else {
                                                                        boolean zContains = ((QuickReplyTypePlatformMetadata) platformMetadata2).A00.contains("horizontal");
                                                                        z = false;
                                                                        if (!zContains) {
                                                                        }
                                                                        c180548eO3.A02(new C8ZF(immutableListA0d, str17, z));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (C180578eR.A0b(c180578eR)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.translation.dataloader.MessengerTranslationToggleSecondaryToggleDataLoader", "onPrimaryDataLoaded");
                                                    AbstractC1926596o abstractC1926596oA00 = MessengerTranslationToggleSecondaryToggleDataLoader.A00(c180578eR.A0U);
                                                    if (abstractC1926596oA00 != null) {
                                                        synchronized (abstractC1926596oA00) {
                                                            try {
                                                                abstractC1926596oA00.A03();
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } finally {
                                        c1ye.A00();
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:326:0x017c A[Catch: Exception -> 0x052d, all -> 0x052f, TryCatch #2 {Exception -> 0x052d, blocks: (B:272:0x0023, B:277:0x0043, B:282:0x005d, B:284:0x0081, B:286:0x0085, B:287:0x0088, B:292:0x00aa, B:293:0x00ac, B:296:0x00b0, B:297:0x00b1, B:466:0x04d4, B:467:0x04d5, B:302:0x00d4, B:304:0x00fe, B:306:0x0104, B:307:0x010b, B:312:0x011f, B:314:0x0133, B:316:0x0137, B:318:0x013d, B:321:0x014d, B:323:0x0156, B:324:0x0169, B:326:0x017c, B:328:0x019a, B:333:0x01b8, B:338:0x01f0, B:343:0x0213, B:351:0x0245, B:362:0x028c, B:367:0x02a5, B:368:0x02ab, B:370:0x02b5, B:371:0x02b6, B:373:0x02be, B:375:0x02c4, B:377:0x02ca, B:379:0x02d0, B:390:0x0305, B:392:0x0313, B:406:0x037d, B:411:0x0396, B:416:0x03bc, B:421:0x03e2, B:426:0x0406, B:431:0x041f, B:436:0x0435, B:444:0x0462, B:452:0x0498, B:457:0x04be, B:458:0x04c4, B:460:0x04ce, B:472:0x04e7, B:474:0x04ef, B:479:0x0507, B:484:0x0521), top: B:521:0x0023, outer: #7 }] */
                                @Override // p000X.InterfaceC22169Agx
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void DDz() {
                                    long j;
                                    boolean zA0F;
                                    ThreadKey threadKey5;
                                    Note noteA00;
                                    C180578eR c180578eR = this.A00.A00.A00;
                                    AtomicInteger atomicInteger = C1Y5.A04;
                                    atomicInteger.getAndIncrement();
                                    C1YE c1ye = c180578eR.A1C;
                                    c1ye.A05("messaging.threadview.data.secondaryload.SecondaryDataLoadInterfaceSpec", "subscribe");
                                    try {
                                        try {
                                            if (C180578eR.A0W(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.quickpromotion.chatentity.usercontrol.usercontroldataload.UserControlDataLoad", "subscribe");
                                                try {
                                                    UserControlDataLoad userControlDataLoad = c180578eR.A0P;
                                                    ((C23K) C273418w.A0D(userControlDataLoad.A04)).A00(userControlDataLoad.A06);
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            if (C180578eR.A0X(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.reactions.reactions.messagenux.dataload.MessageNuxDataLoad", "subscribe");
                                                MessageNuxDataLoad messageNuxDataLoad = c180578eR.A0Q;
                                                messageNuxDataLoad.A01.DDw(messageNuxDataLoad.A00);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A07(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.avatar.dataload.thread.AvatarInThreadDataLoad", "subscribe");
                                                AvatarInThreadDataLoad avatarInThreadDataLoad = c180578eR.A00;
                                                avatarInThreadDataLoad.A02 = true;
                                                C1927396x c1927396x = avatarInThreadDataLoad.A08;
                                                ((C476427v) C273418w.A0D(c1927396x.A00)).A01(c1927396x);
                                                if (((C34331dm) C273418w.A0D(avatarInThreadDataLoad.A04)).A03(avatarInThreadDataLoad.A03, 15)) {
                                                    InterfaceC880948m interfaceC880948m = avatarInThreadDataLoad.A01;
                                                    if (interfaceC880948m != null) {
                                                        interfaceC880948m.ADv(null);
                                                    }
                                                    avatarInThreadDataLoad.A01 = AbstractC42681u7.A02(null, null, new C22429AlT(avatarInThreadDataLoad, null, 37), AbstractC93754aD.A10(), 3);
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0O(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData", "subscribe");
                                                CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData = c180578eR.A0H;
                                                synchronized (communityPresenceThreadSubtitleData) {
                                                    try {
                                                        communityPresenceThreadSubtitleData.A00 = true;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                AbstractC45281yp.A00(communityPresenceThreadSubtitleData.A09, (C4GJ) C273418w.A0D(communityPresenceThreadSubtitleData.A05));
                                                CommunityPresenceThreadSubtitleData.A00(communityPresenceThreadSubtitleData.A07, communityPresenceThreadSubtitleData);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0f(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("presence.note.thread.threadsubtitledata.NotesThreadSubtitleData", "subscribe");
                                                NotesThreadSubtitleData notesThreadSubtitleData = c180578eR.A0Y;
                                                notesThreadSubtitleData.A05.set(true);
                                                EB7 eb7 = (EB7) AbstractC29061Hl.A06(notesThreadSubtitleData.A01, 65623);
                                                eb7.CmL(notesThreadSubtitleData.A04);
                                                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                                                Note noteB2P = eb7.B2P(Long.valueOf(notesThreadSubtitleData.A02.A02));
                                                if (noteB2P != null && (noteA00 = noteB2P.A00(interfaceC17960lNA0P)) != null) {
                                                    notesThreadSubtitleData.A03.A03(noteA00, "note");
                                                }
                                                NotesThreadSubtitleData.A00(notesThreadSubtitleData);
                                                C18P.A18(c1ye);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                        }
                                        if (C180578eR.A0Q(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.presence.core.threadpresence.loader.ThreadPresenceDataLoad", "subscribe");
                                            ThreadPresenceDataLoad threadPresenceDataLoad = c180578eR.A0J;
                                            A19 a19 = (A19) C273418w.A0D(threadPresenceDataLoad.A01);
                                            FbUserSession fbUserSession3 = threadPresenceDataLoad.A00;
                                            ThreadKey threadKey6 = threadPresenceDataLoad.A02;
                                            C206949rk c206949rk = threadPresenceDataLoad.A03;
                                            C182418iB c182418iB = a19.A00;
                                            if (c182418iB == null || (threadKey5 = c182418iB.A00) == null) {
                                                a19.A00 = new C182418iB(threadKey6, AnonymousClass001.A0x());
                                                a19.A01 = c206949rk;
                                                if (AbstractC182258hr.A00(threadKey6)) {
                                                    C125295v3 c125295v3 = (C125295v3) C273418w.A0D(a19.A03);
                                                    String strA0g = C18O.A0g(threadKey6);
                                                    C205869pf c205869pf = a19.A04;
                                                    C24750yX.A0C(FbInjector.A00());
                                                    c125295v3.A04(fbUserSession3, c205869pf, strA0g);
                                                    UserKey userKeyA0R = ThreadKey.A0R(threadKey6);
                                                    if (userKeyA0R != null) {
                                                        ((C46M) C273418w.A0D(a19.A02)).A6w(a19.A05, userKeyA0R);
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            } else {
                                                if (!threadKey5.equals(threadKey6)) {
                                                    C125295v3 c125295v32 = (C125295v3) C273418w.A0D(a19.A03);
                                                    String strA0g2 = C18O.A0g(threadKey6);
                                                    if (strA0g2 == null) {
                                                        strA0g2 = "";
                                                    }
                                                    FbInjector.A00();
                                                    if (!C125295v3.A02(fbUserSession3, c125295v32)) {
                                                        C273418w.A07(c125295v32.A03).A01();
                                                        c125295v32.A0B.CoB(strA0g2);
                                                        c125295v32.A0C.remove(strA0g2);
                                                    }
                                                    a19.A00 = new C182418iB(threadKey6, AnonymousClass001.A0x());
                                                    a19.A01 = c206949rk;
                                                    if (AbstractC182258hr.A00(threadKey6)) {
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                        if (C180578eR.A0R(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.presence.core.threadsubtitledata.ThreadSubtitleData", "subscribe");
                                            ThreadSubtitleData threadSubtitleData = c180578eR.A0K;
                                            C56K c56k = C56K.A08;
                                            threadSubtitleData.A00 = c56k;
                                            C180548eO c180548eO2 = threadSubtitleData.A06;
                                            C24750yX.A0D(c56k);
                                            c180548eO2.A02(c56k);
                                            ((C136096Zp) C273418w.A0D(threadSubtitleData.A04)).A07(threadSubtitleData.A01, true);
                                            ((C1Z9) C273418w.A0D(threadSubtitleData.A02)).A09();
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0P(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.presence.core.groupthreadsubtitledata.GroupThreadSubtitleData", "subscribe");
                                            GroupThreadSubtitleData groupThreadSubtitleData = c180578eR.A0I;
                                            C180548eO c180548eO3 = groupThreadSubtitleData.A02;
                                            C56K c56k2 = C56K.A08;
                                            C24750yX.A0D(c56k2);
                                            c180548eO3.A02(c56k2);
                                            groupThreadSubtitleData.A03.A02(true);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0a(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadview.banner.data.ThreadViewBannerDataManager", "subscribe");
                                            ThreadViewBannerDataManager threadViewBannerDataManager = c180578eR.A0T;
                                            C273418w.A07(threadViewBannerDataManager.A07).A06(new RunnableC44909LBo(threadViewBannerDataManager));
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0A(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.bizrtc.entrypoint.dataload.PageRtcEntrypointDataLoad", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0g(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("zero.messenger.messenger.threadviewprefsdata.ThreadViewPrefsData", "subscribe");
                                            ThreadViewPrefsData threadViewPrefsData = c180578eR.A0Z;
                                            ThreadViewPrefsData.A00(threadViewPrefsData);
                                            C273418w.A0B(threadViewPrefsData.A00).CmX(threadViewPrefsData.A01, AbstractC165637oT.A0h());
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0C(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0J(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.contextbanner.core.threadviewdata.ContextBannerThreadData", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0L(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.montage.msys.storiesthreadviewdata.StoriesThreadViewData", "subscribe");
                                            c180578eR.A0E.A03.set(true);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0Y(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadview.message.detail.core.secondarydataload.MessageDetailThreadViewDataManager", "subscribe");
                                            MessageDetailThreadViewDataManager messageDetailThreadViewDataManager = c180578eR.A0R;
                                            C6TO c6to = messageDetailThreadViewDataManager.A08;
                                            C97D c97d = messageDetailThreadViewDataManager.A06;
                                            synchronized (c6to) {
                                                try {
                                                    C24750yX.A0G(c97d, 0);
                                                    c6to.A02.add(c97d);
                                                } finally {
                                                }
                                            }
                                            ThreadKey threadKey7 = messageDetailThreadViewDataManager.A04;
                                            if (threadKey7.A17() || threadKey7.A1L() || threadKey7.A1P() || threadKey7.A18()) {
                                                ((LBZ) AbstractC29061Hl.A06(messageDetailThreadViewDataManager.A01, 69386)).A02();
                                            }
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0B(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0S(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.privacyframework.cmcd.messenger.cmcddbsource.cmcddbsource.CMCDDBSourceImplementation", "subscribe");
                                            CMCDDBSourceImplementation cMCDDBSourceImplementation = c180578eR.A0L;
                                            if (((C1LO) C273418w.A0D(cMCDDBSourceImplementation.A02)).A05) {
                                                FbUserSession fbUserSession4 = cMCDDBSourceImplementation.A01;
                                                ((C37771kB) AbstractC29061Hl.A06(fbUserSession4, 98354)).A04(cMCDDBSourceImplementation.A05, 32, cMCDDBSourceImplementation.A03.A0x());
                                                ((C23K) AbstractC29061Hl.A06(fbUserSession4, 66145)).A00(cMCDDBSourceImplementation.A04);
                                            }
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0E(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.p2bdifferentiation.secondarydata.P2BDifferentiationDataLoad", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0K(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.events.threadview.eventssecondarydata.EventsSecondaryData", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0N(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0G(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.participation.secondarydata.ParticipationSecondaryDataImplementation", "subscribe");
                                            c180578eR.A09.A05.set(true);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0M(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msys.contacts.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation", "subscribe");
                                            ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation = c180578eR.A0F;
                                            threadViewOtherUserLoaderImplementation.A09.set(true);
                                            ((C23K) C273418w.A0D(threadViewOtherUserLoaderImplementation.A04)).A00(threadViewOtherUserLoaderImplementation.A08);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0e(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.secondarydataloadinterface.UnhiddenMessagesSecondaryDataLoad", "subscribe");
                                            UnhiddenMessagesSecondaryDataLoad unhiddenMessagesSecondaryDataLoad = c180578eR.A0X;
                                            C135406Wl c135406Wl = (C135406Wl) unhiddenMessagesSecondaryDataLoad.A00.A00(68366);
                                            C97E c97e = unhiddenMessagesSecondaryDataLoad.A02;
                                            C24750yX.A0G(c97e, 0);
                                            c135406Wl.A01 = c97e;
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0d(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.nuxsecondarydataloadinterface.GroupProtectionsNuxSecondaryDataLoad", "subscribe");
                                            GroupProtectionsNuxSecondaryDataLoad groupProtectionsNuxSecondaryDataLoad = c180578eR.A0W;
                                            groupProtectionsNuxSecondaryDataLoad.A01.A03(AbstractC93754aD.A0q(groupProtectionsNuxSecondaryDataLoad.A03, C135426Wn.A00()), "group_protections_nux_secondary_data_load");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A08(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.avatar.socialstickers.disclaimer.secondarydata.SocialStickersDataLoad", "subscribe");
                                            c180578eR.A01.A05.set(true);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0T(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.seencount.secondarydataloader.BroadcastChannelSeenCountDataLoader", "subscribe");
                                            c180578eR.A0M.A00();
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0U(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.threadview.threadentrypointdata.secondarydata.ThreadEntrypointSecondaryDataImplementation", "subscribe");
                                            ThreadEntrypointSecondaryDataImplementation threadEntrypointSecondaryDataImplementation = c180578eR.A0N;
                                            threadEntrypointSecondaryDataImplementation.A00.A03(threadEntrypointSecondaryDataImplementation.A01, "thread_entrypoint");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A09(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.agent.biim.secondarydata.AiAgentActiveSecondaryDataLoader", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0F(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.inthreadtranslation.secondarydataload.MessagingInThreadTranslationsToggleSecondaryDataLoad", "subscribe");
                                            MessagingInThreadTranslationsToggleSecondaryDataLoad messagingInThreadTranslationsToggleSecondaryDataLoad = c180578eR.A08;
                                            ((AbstractC1926596o) AbstractC29061Hl.A06(messagingInThreadTranslationsToggleSecondaryDataLoad.A00, 69323)).A05(messagingInThreadTranslationsToggleSecondaryDataLoad.A01, messagingInThreadTranslationsToggleSecondaryDataLoad.A03);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0V(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.quickpromotion.chatentity.quickreplies.dataload.ChatEntityQuickRepliesDataLoad", "subscribe");
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0c(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.dataload.UnhiddenMessagesItemSecondaryDataLoad", "subscribe");
                                            UnhiddenMessagesItemSecondaryDataLoad unhiddenMessagesItemSecondaryDataLoad = c180578eR.A0V;
                                            C135436Wo c135436Wo = (C135436Wo) unhiddenMessagesItemSecondaryDataLoad.A00.A00(66932);
                                            C97H c97h = unhiddenMessagesItemSecondaryDataLoad.A02;
                                            C24750yX.A0G(c97h, 0);
                                            c135436Wo.A01 = c97h;
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0Z(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadview.message.edithistory.core.secondarydataload.MessageEditHistoryThreadViewDataManager", "subscribe");
                                            MessageEditHistoryThreadViewDataManager messageEditHistoryThreadViewDataManager = c180578eR.A0S;
                                            C6TP c6tp = messageEditHistoryThreadViewDataManager.A02;
                                            C97L c97l = messageEditHistoryThreadViewDataManager.A01;
                                            synchronized (c6tp) {
                                                try {
                                                    C24750yX.A0G(c97l, 0);
                                                    c6tp.A01.add(c97l);
                                                } finally {
                                                }
                                            }
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0b(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.translation.dataloader.MessengerTranslationToggleSecondaryToggleDataLoader", "subscribe");
                                            MessengerTranslationToggleSecondaryToggleDataLoader messengerTranslationToggleSecondaryToggleDataLoader = c180578eR.A0U;
                                            AbstractC1926596o abstractC1926596oA00 = MessengerTranslationToggleSecondaryToggleDataLoader.A00(messengerTranslationToggleSecondaryToggleDataLoader);
                                            if (abstractC1926596oA00 != null) {
                                                abstractC1926596oA00.A05(messengerTranslationToggleSecondaryToggleDataLoader.A00, messengerTranslationToggleSecondaryToggleDataLoader.A02);
                                            }
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0H(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadview.pinnedmessagescountsecondarydata.PinnedMessagesCountSecondaryDataImplementation", "subscribe");
                                            PinnedMessagesCountSecondaryDataImplementation pinnedMessagesCountSecondaryDataImplementation = c180578eR.A0A;
                                            pinnedMessagesCountSecondaryDataImplementation.A00.observeForever(pinnedMessagesCountSecondaryDataImplementation.A01);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0I(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadview.titlebarviewstatesecondarydata.TitleBarViewStateSecondaryDataImplementation", "subscribe");
                                            TitleBarViewStateSecondaryDataImplementation titleBarViewStateSecondaryDataImplementation = c180578eR.A0B;
                                            titleBarViewStateSecondaryDataImplementation.A03.A00.observeForever(titleBarViewStateSecondaryDataImplementation.A01);
                                            C18P.A18(c1ye);
                                        }
                                        if (C180578eR.A0D(c180578eR)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader", "subscribe");
                                            try {
                                                try {
                                                    MMCTMComposerDefaultOptInSecondaryDataLoader mMCTMComposerDefaultOptInSecondaryDataLoader = c180578eR.A06;
                                                    FbUserSession fbUserSession5 = c180578eR.A1A;
                                                    ThreadKey threadKey8 = c180578eR.A1B;
                                                    C24750yX.A0I(fbUserSession5, threadKey8);
                                                    String string = AbstractC165617oR.A0j(threadKey8).toString();
                                                    String strA0r = AbstractC165617oR.A0r(threadKey8.A02);
                                                    if (string != null && strA0r != null) {
                                                        C97T c97t = mMCTMComposerDefaultOptInSecondaryDataLoader.A00;
                                                        if (c97t != null) {
                                                            ((C97Q) C273418w.A0D(mMCTMComposerDefaultOptInSecondaryDataLoader.A03)).A01.remove(c97t);
                                                        }
                                                        C97T c97t2 = new C97T(mMCTMComposerDefaultOptInSecondaryDataLoader, string);
                                                        mMCTMComposerDefaultOptInSecondaryDataLoader.A00 = c97t2;
                                                        C0M4 c0m4 = mMCTMComposerDefaultOptInSecondaryDataLoader.A03.A00;
                                                        ((C97Q) c0m4.get()).A01.add(c97t2);
                                                        C205569p4 c205569p4 = (C205569p4) mMCTMComposerDefaultOptInSecondaryDataLoader.A02.A00(67848);
                                                        C22807As1 c22807As1 = mMCTMComposerDefaultOptInSecondaryDataLoader.A04;
                                                        C24750yX.A0G(c22807As1, 0);
                                                        c205569p4.A00 = c22807As1;
                                                        Boolean boolA01 = ((C97Q) c0m4.get()).A01(fbUserSession5, strA0r, string);
                                                        if (boolA01 != null) {
                                                            mMCTMComposerDefaultOptInSecondaryDataLoader.A05.A03(boolA01, "mm_ctm_default_opt_in_hint_card_eligiblity");
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e2) {
                                                    throw e2;
                                                }
                                            } finally {
                                                th = th;
                                                if (!zA0F) {
                                                }
                                            }
                                        }
                                    } finally {
                                        c1ye.A00();
                                    }
                                }

                                @Override // p000X.InterfaceC22169Agx
                                public void DHE() {
                                    int length;
                                    int i;
                                    UserKey userKeyA0R;
                                    C180578eR c180578eR = this.A00.A00.A00;
                                    AtomicInteger atomicInteger = C1Y5.A04;
                                    atomicInteger.getAndIncrement();
                                    C1YE c1ye = c180578eR.A1C;
                                    c1ye.A05("messaging.threadview.data.secondaryload.SecondaryDataLoadInterfaceSpec", "unsubscribe");
                                    try {
                                        try {
                                            if (C180578eR.A0W(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.quickpromotion.chatentity.usercontrol.usercontroldataload.UserControlDataLoad", "unsubscribe");
                                                try {
                                                    UserControlDataLoad userControlDataLoad = c180578eR.A0P;
                                                    ((C23K) C273418w.A0D(userControlDataLoad.A04)).A01(userControlDataLoad.A06);
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            if (C180578eR.A0X(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.reactions.reactions.messagenux.dataload.MessageNuxDataLoad", "unsubscribe");
                                                c180578eR.A0Q.A01.DHE();
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A07(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.avatar.dataload.thread.AvatarInThreadDataLoad", "unsubscribe");
                                                AvatarInThreadDataLoad avatarInThreadDataLoad = c180578eR.A00;
                                                avatarInThreadDataLoad.A02 = false;
                                                C1927396x c1927396x = avatarInThreadDataLoad.A08;
                                                ((C476427v) C273418w.A0D(c1927396x.A00)).A02(c1927396x);
                                                InterfaceC880948m interfaceC880948m = avatarInThreadDataLoad.A01;
                                                if (interfaceC880948m != null) {
                                                    interfaceC880948m.ADv(null);
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0O(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData", "unsubscribe");
                                                CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData = c180578eR.A0H;
                                                synchronized (communityPresenceThreadSubtitleData) {
                                                    try {
                                                        communityPresenceThreadSubtitleData.A00 = false;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                AbstractC45281yp.A01(communityPresenceThreadSubtitleData.A09, (C4GJ) C273418w.A0D(communityPresenceThreadSubtitleData.A05));
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0f(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("presence.note.thread.threadsubtitledata.NotesThreadSubtitleData", "unsubscribe");
                                                NotesThreadSubtitleData notesThreadSubtitleData = c180578eR.A0Y;
                                                notesThreadSubtitleData.A05.set(false);
                                                ((EB7) AbstractC29061Hl.A06(notesThreadSubtitleData.A01, 65623)).DGu(notesThreadSubtitleData.A04);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0Q(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.threadpresence.loader.ThreadPresenceDataLoad", "unsubscribe");
                                                ThreadPresenceDataLoad threadPresenceDataLoad = c180578eR.A0J;
                                                A19 a19 = (A19) C273418w.A0D(threadPresenceDataLoad.A01);
                                                FbUserSession fbUserSession3 = threadPresenceDataLoad.A00;
                                                C182418iB c182418iB = a19.A00;
                                                if (c182418iB != null) {
                                                    ThreadKey threadKey5 = c182418iB.A00;
                                                    if (threadKey5 != null) {
                                                        C125295v3 c125295v3 = (C125295v3) C273418w.A0D(a19.A03);
                                                        String strA0g = C18O.A0g(threadKey5);
                                                        FbInjector.A00();
                                                        if (strA0g != null && !C125295v3.A02(fbUserSession3, c125295v3)) {
                                                            C273418w.A07(c125295v3.A03).A01();
                                                            c125295v3.A0B.CoB(strA0g);
                                                            c125295v3.A0C.remove(strA0g);
                                                        }
                                                        if (AbstractC182258hr.A00(threadKey5) && (userKeyA0R = ThreadKey.A0R(threadKey5)) != null) {
                                                            ((C46M) C273418w.A0D(a19.A02)).CpB(a19.A05, userKeyA0R);
                                                        }
                                                        UserKey userKey = c182418iB.A03;
                                                        if (userKey != null) {
                                                            String str3 = userKey.f3830id;
                                                            C201659hZ c201659hZA01 = c182418iB.A01();
                                                            C24750yX.A0C(c201659hZA01);
                                                            A19.A00(fbUserSession3, a19, c201659hZA01, strA0g, str3, false);
                                                        }
                                                    }
                                                    a19.A01 = null;
                                                    a19.A00 = null;
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0R(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.threadsubtitledata.ThreadSubtitleData", "unsubscribe");
                                                ThreadSubtitleData threadSubtitleData = c180578eR.A0K;
                                                threadSubtitleData.A00 = C56K.A08;
                                                C136096Zp c136096Zp = (C136096Zp) C273418w.A0D(threadSubtitleData.A04);
                                                FbUserSession fbUserSession4 = threadSubtitleData.A01;
                                                c136096Zp.A07(fbUserSession4, false);
                                                ((C136096Zp) C273418w.A0D(threadSubtitleData.A04)).A06(fbUserSession4, null);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0P(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.presence.core.groupthreadsubtitledata.GroupThreadSubtitleData", "unsubscribe");
                                                C34224GDh c34224GDh = c180578eR.A0I.A03;
                                                c34224GDh.A02(false);
                                                c34224GDh.A00(null);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0a(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadview.banner.data.ThreadViewBannerDataManager", "unsubscribe");
                                                ThreadViewBannerDataManager threadViewBannerDataManager = c180578eR.A0T;
                                                C273418w.A07(threadViewBannerDataManager.A07).A06(new LGV(threadViewBannerDataManager));
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0A(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.bizrtc.entrypoint.dataload.PageRtcEntrypointDataLoad", "unsubscribe");
                                                ((C5LB) C273418w.A0D(((FWW) C273418w.A0D(c180578eR.A03.A01)).A02)).A06("biz_rtc_entrypoint_setting_query_v2");
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0g(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("zero.messenger.messenger.threadviewprefsdata.ThreadViewPrefsData", "unsubscribe");
                                                ThreadViewPrefsData threadViewPrefsData = c180578eR.A0Z;
                                                C273418w.A0B(threadViewPrefsData.A00).DH1(threadViewPrefsData.A01, AbstractC165637oT.A0h());
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0C(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad", "unsubscribe");
                                                IceBreakerReEngagementDataLoad iceBreakerReEngagementDataLoad = c180578eR.A05;
                                                ((C5LB) C273418w.A0D(((C22991Av2) C273418w.A0D(iceBreakerReEngagementDataLoad.A02)).A03)).A02();
                                                iceBreakerReEngagementDataLoad.A00 = false;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0J(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.contextbanner.core.threadviewdata.ContextBannerThreadData", "unsubscribe");
                                                ContextBannerThreadData contextBannerThreadData = c180578eR.A0C;
                                                ListenableFuture listenableFuture = contextBannerThreadData.A00;
                                                if (listenableFuture != null) {
                                                    listenableFuture.cancel(false);
                                                }
                                                contextBannerThreadData.A00 = null;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0L(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.montage.msys.storiesthreadviewdata.StoriesThreadViewData", "unsubscribe");
                                                c180578eR.A0E.A03.set(false);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0Y(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadview.message.detail.core.secondarydataload.MessageDetailThreadViewDataManager", "unsubscribe");
                                                MessageDetailThreadViewDataManager messageDetailThreadViewDataManager = c180578eR.A0R;
                                                C6TO c6to = messageDetailThreadViewDataManager.A08;
                                                C97D c97d = messageDetailThreadViewDataManager.A06;
                                                synchronized (c6to) {
                                                    try {
                                                        C24750yX.A0G(c97d, 0);
                                                        c6to.A02.remove(c97d);
                                                    } finally {
                                                    }
                                                }
                                                LBZ lbz = (LBZ) AbstractC29061Hl.A06(messageDetailThreadViewDataManager.A01, 69386);
                                                lbz.A04(messageDetailThreadViewDataManager.A07);
                                                lbz.A03();
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0B(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad", "unsubscribe");
                                                ((C5LB) C273418w.A0D(((C30449ENp) C273418w.A0D(c180578eR.A04.A01)).A03)).A06("bmc_conversion_foundations_buyer_view_catalog_entry");
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0S(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.privacyframework.cmcd.messenger.cmcddbsource.cmcddbsource.CMCDDBSourceImplementation", "unsubscribe");
                                                CMCDDBSourceImplementation cMCDDBSourceImplementation = c180578eR.A0L;
                                                if (((C1LO) C273418w.A0D(cMCDDBSourceImplementation.A02)).A05) {
                                                    ((C23K) AbstractC29061Hl.A06(cMCDDBSourceImplementation.A01, 66145)).A01(cMCDDBSourceImplementation.A04);
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0E(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.p2bdifferentiation.secondarydata.P2BDifferentiationDataLoad", "unsubscribe");
                                                ((C5LB) C273418w.A0D(((C22991Av2) C273418w.A0D(c180578eR.A07.A01)).A03)).A02();
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0K(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.events.threadview.eventssecondarydata.EventsSecondaryData", "unsubscribe");
                                                EventsSecondaryData eventsSecondaryData = c180578eR.A0D;
                                                eventsSecondaryData.A05.set(false);
                                                LiveData liveData = eventsSecondaryData.A00;
                                                if (liveData != null) {
                                                    liveData.removeObserver(eventsSecondaryData.A01);
                                                }
                                                eventsSecondaryData.A00 = null;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0N(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader", "unsubscribe");
                                                BiimThreadActionSystemDataLoader biimThreadActionSystemDataLoader = c180578eR.A0G;
                                                C9T6 c9t6 = biimThreadActionSystemDataLoader.A00;
                                                if (c9t6 != null) {
                                                    c9t6.DGk();
                                                }
                                                biimThreadActionSystemDataLoader.A02 = false;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0G(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.participation.secondarydata.ParticipationSecondaryDataImplementation", "unsubscribe");
                                                ParticipationSecondaryDataImplementation participationSecondaryDataImplementation = c180578eR.A09;
                                                participationSecondaryDataImplementation.A05.set(false);
                                                LiveData liveData2 = participationSecondaryDataImplementation.A01;
                                                if (liveData2 != null) {
                                                    liveData2.removeObserver(participationSecondaryDataImplementation.A02);
                                                }
                                                participationSecondaryDataImplementation.A01 = null;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0M(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.msys.contacts.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation", "unsubscribe");
                                                ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation = c180578eR.A0F;
                                                threadViewOtherUserLoaderImplementation.A09.set(false);
                                                ((C23K) C273418w.A0D(threadViewOtherUserLoaderImplementation.A04)).A01(threadViewOtherUserLoaderImplementation.A08);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0e(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.secondarydataloadinterface.UnhiddenMessagesSecondaryDataLoad", "unsubscribe");
                                                C135406Wl c135406Wl = (C135406Wl) c180578eR.A0X.A00.A00(68366);
                                                C135416Wm c135416Wm = C135416Wm.A01;
                                                C97E c97e = c135406Wl.A01;
                                                if (c97e != null) {
                                                    C24750yX.A0G(c135416Wm, 0);
                                                    c97e.A00.A01.A01(C135416Wm.class, c135416Wm);
                                                }
                                                c135406Wl.A00 = c135416Wm;
                                                c135406Wl.A01 = null;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0d(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.nuxsecondarydataloadinterface.GroupProtectionsNuxSecondaryDataLoad", "unsubscribe");
                                                GroupProtectionsNuxSecondaryDataLoad groupProtectionsNuxSecondaryDataLoad = c180578eR.A0W;
                                                C180548eO c180548eO2 = groupProtectionsNuxSecondaryDataLoad.A01;
                                                C135426Wn c135426Wn = groupProtectionsNuxSecondaryDataLoad.A02;
                                                ThreadKey threadKey6 = groupProtectionsNuxSecondaryDataLoad.A00;
                                                C28051Cd c28051CdA00 = C135426Wn.A00();
                                                C0M4 c0m4 = c135426Wn.A02.A00;
                                                String strA0q = AbstractC93754aD.A0q(C18N.A0R(c0m4), c28051CdA00);
                                                String strA0z = threadKey6.A0z();
                                                C24750yX.A0C(strA0z);
                                                if (!AbstractC18130li.A0V(strA0q, strA0z, false)) {
                                                    GLG glg = (GLG) C273418w.A0D(c135426Wn.A01);
                                                    int iA0A = (int) (GLG.A00(glg, false) ? C18N.A0A(C1DO.A0A, AbstractC93744aC.A0L(glg.A00), 36600654735152645L) : 0L);
                                                    int i2 = 0;
                                                    int i3 = 0;
                                                    while (true) {
                                                        length = strA0q.length();
                                                        if (i2 >= length) {
                                                            break;
                                                        }
                                                        if (strA0q.charAt(i2) == ',') {
                                                            i3++;
                                                        }
                                                        i2++;
                                                    }
                                                    if (i3 < iA0A) {
                                                        strA0q = AbstractC10760Rg.A0Z(strA0q, AbstractC10760Rg.A0M(strA0z, ','));
                                                        C48c c48cA0U = C18P.A0U(c0m4);
                                                        c48cA0U.CkH(c28051CdA00, strA0q);
                                                        c48cA0U.commit();
                                                        C18N.A0R(c0m4).AFq(AbstractC23750vr.A07(C18O.A0K(AbstractC28041Cc.A03.A06(AbstractC93724aA.A00(358)).A06("group_protections_messages_shown/"), AbstractC10760Rg.A0M(threadKey6.A0z(), '/')), C135426Wn.A01(threadKey6)));
                                                    } else {
                                                        int iA04 = AbstractC18130li.A04(strA0q, ',', 0);
                                                        if (iA04 > 0 && (i = iA04 + 1) < length) {
                                                            strA0q = AbstractC93734aB.A18(strA0q, i);
                                                            strA0q = AbstractC10760Rg.A0Z(strA0q, AbstractC10760Rg.A0M(strA0z, ','));
                                                        }
                                                        C48c c48cA0U2 = C18P.A0U(c0m4);
                                                        c48cA0U2.CkH(c28051CdA00, strA0q);
                                                        c48cA0U2.commit();
                                                        C18N.A0R(c0m4).AFq(AbstractC23750vr.A07(C18O.A0K(AbstractC28041Cc.A03.A06(AbstractC93724aA.A00(358)).A06("group_protections_messages_shown/"), AbstractC10760Rg.A0M(threadKey6.A0z(), '/')), C135426Wn.A01(threadKey6)));
                                                    }
                                                }
                                                c180548eO2.A03(strA0q, "group_protections_nux_secondary_data_load");
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A08(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.avatar.socialstickers.disclaimer.secondarydata.SocialStickersDataLoad", "unsubscribe");
                                                c180578eR.A01.A05.set(false);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0T(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.publicchats.seencount.secondarydataloader.BroadcastChannelSeenCountDataLoader", "unsubscribe");
                                                BroadcastChannelSeenCountDataLoader broadcastChannelSeenCountDataLoader = c180578eR.A0M;
                                                C0M4 c0m42 = broadcastChannelSeenCountDataLoader.A01.A00;
                                                ((LBZ) c0m42.get()).A04(broadcastChannelSeenCountDataLoader.A02);
                                                ((LBZ) c0m42.get()).A03();
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0U(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.publicchats.threadview.threadentrypointdata.secondarydata.ThreadEntrypointSecondaryDataImplementation", "unsubscribe");
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A09(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.agent.biim.secondarydata.AiAgentActiveSecondaryDataLoader", "unsubscribe");
                                                AiAgentActiveSecondaryDataLoader aiAgentActiveSecondaryDataLoader = c180578eR.A02;
                                                C206779rM c206779rM = aiAgentActiveSecondaryDataLoader.A02;
                                                if (c206779rM != null) {
                                                    ((C207639tI) C273418w.A0D(aiAgentActiveSecondaryDataLoader.A01)).A03.remove(c206779rM);
                                                }
                                                aiAgentActiveSecondaryDataLoader.A02 = null;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0F(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.inthreadtranslation.secondarydataload.MessagingInThreadTranslationsToggleSecondaryDataLoad", "unsubscribe");
                                                AbstractC1926596o abstractC1926596o = (AbstractC1926596o) AbstractC29061Hl.A06(c180578eR.A08.A00, 69323);
                                                synchronized (abstractC1926596o) {
                                                    try {
                                                        AbstractC1926596o.A01(abstractC1926596o);
                                                        abstractC1926596o.A00 = null;
                                                    } finally {
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0V(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.quickpromotion.chatentity.quickreplies.dataload.ChatEntityQuickRepliesDataLoad", "unsubscribe");
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0c(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.dataload.UnhiddenMessagesItemSecondaryDataLoad", "unsubscribe");
                                                C135436Wo c135436Wo = (C135436Wo) c180578eR.A0V.A00.A00(66932);
                                                C135446Wp c135446Wp = C135446Wp.A01;
                                                C97H c97h = c135436Wo.A01;
                                                if (c97h != null) {
                                                    C24750yX.A0G(c135446Wp, 0);
                                                    c97h.A00.A01.A01(C135446Wp.class, c135446Wp);
                                                }
                                                c135436Wo.A00 = c135446Wp;
                                                c135436Wo.A01 = null;
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0Z(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadview.message.edithistory.core.secondarydataload.MessageEditHistoryThreadViewDataManager", "unsubscribe");
                                                MessageEditHistoryThreadViewDataManager messageEditHistoryThreadViewDataManager = c180578eR.A0S;
                                                C6TP c6tp = messageEditHistoryThreadViewDataManager.A02;
                                                C97L c97l = messageEditHistoryThreadViewDataManager.A01;
                                                synchronized (c6tp) {
                                                    try {
                                                        C24750yX.A0G(c97l, 0);
                                                        c6tp.A01.remove(c97l);
                                                    } finally {
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0b(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.translation.dataloader.MessengerTranslationToggleSecondaryToggleDataLoader", "unsubscribe");
                                                AbstractC1926596o abstractC1926596oA00 = MessengerTranslationToggleSecondaryToggleDataLoader.A00(c180578eR.A0U);
                                                if (abstractC1926596oA00 != null) {
                                                    synchronized (abstractC1926596oA00) {
                                                        try {
                                                            AbstractC1926596o.A01(abstractC1926596oA00);
                                                            abstractC1926596oA00.A00 = null;
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0H(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.threadview.pinnedmessagescountsecondarydata.PinnedMessagesCountSecondaryDataImplementation", "unsubscribe");
                                                PinnedMessagesCountSecondaryDataImplementation pinnedMessagesCountSecondaryDataImplementation = c180578eR.A0A;
                                                pinnedMessagesCountSecondaryDataImplementation.A00.removeObserver(pinnedMessagesCountSecondaryDataImplementation.A01);
                                                C18P.A18(c1ye);
                                            }
                                            if (C180578eR.A0I(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.threadview.titlebarviewstatesecondarydata.TitleBarViewStateSecondaryDataImplementation", "unsubscribe");
                                                TitleBarViewStateSecondaryDataImplementation titleBarViewStateSecondaryDataImplementation = c180578eR.A0B;
                                                titleBarViewStateSecondaryDataImplementation.A03.A00.removeObserver(titleBarViewStateSecondaryDataImplementation.A01);
                                            }
                                            if (C180578eR.A0D(c180578eR)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader", "unsubscribe");
                                                MMCTMComposerDefaultOptInSecondaryDataLoader mMCTMComposerDefaultOptInSecondaryDataLoader = c180578eR.A06;
                                                C97T c97t = mMCTMComposerDefaultOptInSecondaryDataLoader.A00;
                                                if (c97t != null) {
                                                    ((C97Q) C273418w.A0D(mMCTMComposerDefaultOptInSecondaryDataLoader.A03)).A01.remove(c97t);
                                                }
                                                ((C205569p4) mMCTMComposerDefaultOptInSecondaryDataLoader.A02.A00(67848)).A00 = null;
                                                mMCTMComposerDefaultOptInSecondaryDataLoader.A00 = null;
                                                C18P.A18(c1ye);
                                            }
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    } finally {
                                        c1ye.A00();
                                    }
                                }
                            });
                        }
                        if (c60o.A07 == null) {
                            c60o.A07 = new C180638eX((C180618eV) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_data_secondarytransform_SecondaryDataTransformInterfaceSpec", "All", new Object[]{c60o.A0G, c60o.A0E, threadKey32, threadViewSurfaceOptionsA042}));
                        }
                        int iA03 = C18O.A03(threadKey32);
                        C0M4 c0m4 = c60o.A0Q.A00;
                        C94784cC c94784cC = (C94784cC) c0m4.get();
                        FbUserSession fbUserSession3 = c60o.A0G;
                        c94784cC.A04(fbUserSession3, "secondary_data_load_subscribe_start", iA03);
                        C0M4 c0m42 = c60o.A0M.A00;
                        ((C1NX) c0m42.get()).A00("secondary_data_load_subscribe_start");
                        C25W.A01(null, new SecondaryDataLoadSubscribeStart(iA03));
                        InterfaceC22169Agx interfaceC22169Agx = c60o.A05;
                        if (interfaceC22169Agx == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        interfaceC22169Agx.DDz();
                        C25W.A01(null, new SecondaryDataLoadSubscribeEnd(iA03));
                        ((C94784cC) c0m4.get()).A04(fbUserSession3, "secondary_data_load_subscribe_end", iA03);
                        ((C1NX) c0m42.get()).A00("secondary_data_load_subscribe_end");
                        if (c60o.A03 == null) {
                            if (((C54182bI) C272118f.A01(67425)).A00(threadKey32)) {
                                Context context3 = c60o.A0E;
                                C180648ea c180648ea = (C180648ea) C273318u.A05(context3, 66620);
                                if (!AbstractC31971Xk.A00(context3)) {
                                    boolean z = AbstractC40721qH.A00(context3);
                                    c180648ea.A00.set(z);
                                    c35544Gu7 = c180648ea;
                                }
                            } else {
                                AbstractC272018e.A05(148039);
                                c35544Gu7 = new C35544Gu7(fbUserSession3, c60o.A0E);
                            }
                            c60o.A03 = c35544Gu7;
                        }
                        ((C94784cC) c0m4.get()).A04(fbUserSession3, "primary_data_load_subscribe_start", iA03);
                        ((C1NX) c0m42.get()).A00("primary_data_load_subscribe_start");
                        C25W.A01(null, new PrimaryDataLoadSubscribeStart(iA03));
                        InterfaceC165357np interfaceC165357np = c60o.A03;
                        if (interfaceC165357np == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        interfaceC165357np.DDy(fbUserSession3, threadKey32, new C180658ec(c60o), messageDeepLinkInfo, str22);
                        ((C94784cC) c0m4.get()).A04(fbUserSession3, "primary_data_load_subscribe_end", iA03);
                        ((C1NX) c0m42.get()).A00("primary_data_load_subscribe_end");
                        C25W.A01(null, new PrimaryDataLoadSubscribeEnd(iA03));
                        c60o.A0H.Cm1();
                        C02M.A00(-887792845);
                    }
                    C134266Sa c134266Sa = c34231dc.A0b.A3R;
                    if (c134266Sa.A00 && c134266Sa.A01) {
                        c135506Ww.A01();
                    }
                }

                @Override // p000X.InterfaceC163687kr
                public void CZx(ThreadKey threadKey) {
                    C6SR c6sr = this.A00;
                    ImmutableSet immutableSet = C6SR.A4C;
                    C135506Ww c135506Ww = c6sr.A1E;
                    if (c135506Ww == null) {
                        AnonymousClass066.A00(c135506Ww);
                        throw C0RU.createAndThrow();
                    }
                    C34231dc c34231dc = c135506Ww.A00;
                    C134266Sa c134266Sa = c34231dc.A0b.A3R;
                    if (c134266Sa.A00 && c134266Sa.A01) {
                        c135506Ww.A00();
                    }
                    C60K c60k = c34231dc.A0c;
                    if (c60k.A02) {
                        c60k.A02 = false;
                        c60k.A03.DGl();
                    }
                    C60O c60o = c34231dc.A0R;
                    if (c60o == null) {
                        Preconditions.checkNotNull(c60o);
                        throw C0RU.createAndThrow();
                    }
                    InterfaceC165357np interfaceC165357np = c60o.A03;
                    if (interfaceC165357np == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC165357np.DHF(c60o.A0G);
                    InterfaceC22169Agx interfaceC22169Agx = c60o.A05;
                    if (interfaceC22169Agx == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC22169Agx.DHE();
                    c60o.A0V.clear();
                    c60o.A0H.DGl();
                }
            });
            this.A0H = new C2NS((ScheduledExecutorService) this.A40.get(), 200L, 0L);
            if (A1W()) {
                this.A0D = C09a.A00().A05().A08(new C0NP() { // from class: X.6Sq
                    public /* synthetic */ C134426Sq() {
                    }

                    @Override // p000X.C0NP
                    public final void Bnz(Object obj) {
                        ActivityResult activityResult = (ActivityResult) obj;
                        this.A00.A3S.Bny(activityResult.A00, activityResult.A01);
                    }
                }, this, new C069708t());
            }
            C134436Sr c134436Sr = (C134436Sr) AbstractC272018e.A05(49322);
            c134436Sr.A00 = ((((HTD) C272118f.A01(67301)).A05() - requireContext().getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070055)) - requireContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039)) - C43411vV.A00(requireContext().getResources());
            C4MP c4mp = (C4MP) AbstractC272018e.A05(203);
            Context context2 = this.A07;
            C0M4 c0m4 = this.A3E;
            InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c0m4.get();
            C134316Sf c134316Sf = this.A3S;
            FbUserSession fbUserSession2 = this.A0F;
            AnonymousClass066.A00(fbUserSession2);
            C134446Ss c134446Ss = new HPX() { // from class: X.6Ss
                public C134446Ss() {
                }

                @Override // p000X.HPX
                public void CCZ() {
                    InterfaceC165357np interfaceC165357np = C6SR.A02(this.A00).A03;
                    AnonymousClass066.A00(interfaceC165357np);
                    interfaceC165357np.BeL("user_explicit_action");
                }

                @Override // p000X.HPX
                public void CCa() {
                    C6SR c6sr = this.A00;
                    C6SR.A02(c6sr).A0D = true;
                    InterfaceC165357np interfaceC165357np = C6SR.A02(c6sr).A03;
                    AnonymousClass066.A00(interfaceC165357np);
                    interfaceC165357np.BeK("user_explicit_action");
                }
            };
            C134456St c134456St = new InterfaceC21998Adv() { // from class: X.6St
                public C134456St() {
                }

                @Override // p000X.InterfaceC21998Adv
                public void DFM(C152537Bm c152537Bm, boolean z) {
                    C6SR c6sr = this.A00;
                    C60O c60oA02 = C6SR.A02(c6sr);
                    C24750yX.A0G(c152537Bm, 0);
                    if (c60oA02.A0W.contains(c152537Bm) ^ z) {
                        Set set = C6SR.A02(c6sr).A0W;
                        if (z) {
                            set.add(c152537Bm);
                        } else {
                            set.remove(c152537Bm);
                        }
                        C6SR.A0c(c6sr);
                        C206199qI c206199qI = (C206199qI) c6sr.A2L.get();
                        ThreadKey threadKey = c6sr.A0g;
                        if (threadKey != null) {
                            ImmutableList immutableList = c152537Bm.A00;
                            if (immutableList.isEmpty()) {
                                return;
                            }
                            C35291fi c35291fi = (C35291fi) C273418w.A0D(c206199qI.A00);
                            if (C7CO.A00 == null) {
                                synchronized (C7CO.class) {
                                    if (C7CO.A00 == null) {
                                        C7CO.A00 = new C7CO(c35291fi);
                                    }
                                }
                            }
                            AbstractC62122ri abstractC62122riA3q = C7CO.A00.A00.A3q(C18M.A00(z ? 1572 : 1571));
                            C24750yX.A0F(abstractC62122riA3q);
                            int size = immutableList.size();
                            if (abstractC62122riA3q.A0C()) {
                                abstractC62122riA3q.A08("thread_id", threadKey.A0w());
                                abstractC62122riA3q.A07("num_messages", size);
                                abstractC62122riA3q.A03();
                            }
                        }
                    }
                }
            };
            C134286Sc c134286Sc = this.A3X;
            C134466Su c134466Su = new InterfaceC30148EAi() { // from class: X.6Su
                public C134466Su() {
                }

                public static MigColorScheme A00(C6SR c6sr) {
                    ImmutableSet immutableSet = C6SR.A4C;
                    return ((InterfaceC187048r6) c6sr.A3E.get()).B0P();
                }

                public static C93834aM A01(Fragment fragment) {
                    return (C93834aM) AbstractC272018e.A07(fragment.getContext(), 67082);
                }

                @Override // p000X.InterfaceC30148EAi
                public void BnG() {
                    C6SR c6sr = this.A00;
                    if (c6sr.getContext() == null || c6sr.mView == null) {
                        return;
                    }
                    A01(c6sr).A03(c6sr.mView, A00(c6sr), c6sr.getContext().getString(2132020805));
                }

                @Override // p000X.InterfaceC30148EAi
                public void BtB() {
                    C6SR c6sr = this.A00;
                    if (c6sr.getContext() == null || c6sr.mView == null) {
                        return;
                    }
                    A01(c6sr).A03(c6sr.mView, A00(c6sr), c6sr.getContext().getString(2132020810));
                }

                @Override // p000X.InterfaceC30148EAi
                public void BtH() {
                    C6SR c6sr = this.A00;
                    if (c6sr.getContext() == null || c6sr.mView == null) {
                        return;
                    }
                    A01(c6sr).A03(c6sr.mView, A00(c6sr), c6sr.getContext().getString(2132020811));
                }

                @Override // p000X.InterfaceC30148EAi
                public void C77() {
                    C6SR c6sr = this.A00;
                    if (c6sr.getContext() == null || c6sr.mView == null) {
                        return;
                    }
                    A01(c6sr).A03(c6sr.mView, A00(c6sr), c6sr.getContext().getString(2132020839));
                }

                @Override // p000X.InterfaceC30148EAi
                public void CTW() {
                    C6SR c6sr = this.A00;
                    if (c6sr.getContext() == null || c6sr.mView == null) {
                        return;
                    }
                    A01(c6sr).A03(c6sr.mView, A00(c6sr), c6sr.getContext().getString(2132020840));
                }
            };
            AbstractC10740Re abstractC10740Re = this.A0D;
            AbstractC272018e.A0F(c4mp);
            try {
                C134476Sv c134476Sv = new C134476Sv(context2, abstractC10740Re, fbUserSession2, c34921ew, interfaceC187048r6, c134466Su, c134316Sf, c134286Sc, c134446Ss, c134456St, c134436Sr);
                AbstractC272018e.A0D();
                this.A0y = c134476Sv;
                AbstractC272018e.A05(148040);
                Context context3 = this.A07;
                C0X0 c0x0 = this.mFragmentManager;
                C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
                Capabilities capabilities = this.A1M;
                InterfaceC187048r6 interfaceC187048r62 = (InterfaceC187048r6) c0m4.get();
                C134476Sv c134476Sv2 = this.A0y;
                C63912uz c63912uz = new C63912uz(this, 4);
                C134266Sa c134266Sa = this.A3R;
                FbUserSession fbUserSession3 = this.A0F;
                AnonymousClass066.A00(fbUserSession3);
                C6TQ c6tq = new C6TQ(context3, this, c0x0, childFragmentManager, c134266Sa, fbUserSession3, c34921ew, interfaceC187048r62, c134316Sf, c134476Sv2, c134286Sc, capabilities, c63912uz);
                this.A0q = c6tq;
                C6SV c6sv = this.A3V;
                C24750yX.A0G(c6sv, 0);
                C6V0 c6v0 = c6tq.A0C;
                C6V0.A02(c6v0).A08 = new WeakReference(c6sv);
                C6V0.A00(c6v0).A02 = new WeakReference(c6sv);
                c6v0.A03.A03 = new WeakReference(c6sv);
                c6v0.A09.A04 = new C135196Vp(c6v0, c6sv);
                C134476Sv c134476Sv3 = this.A0y;
                C134776Tz c134776Tz = this.A0q.A07;
                C6T9 c6t9 = c134476Sv3.A0o;
                C24750yX.A0G(c134776Tz, 0);
                c6t9.A01 = c134776Tz;
                C4MP c4mp2 = (C4MP) AbstractC272018e.A05(206);
                Context contextRequireContext = requireContext();
                InterfaceC187048r6 interfaceC187048r63 = (InterfaceC187048r6) c0m4.get();
                FbUserSession fbUserSession4 = this.A0F;
                AnonymousClass066.A00(fbUserSession4);
                AbstractC272018e.A0F(c4mp2);
                C135206Vq c135206Vq = new C135206Vq(contextRequireContext, fbUserSession4, interfaceC187048r63);
                AbstractC272018e.A0D();
                this.A1F = c135206Vq;
                requireContext();
                this.A0m = (C135386Wj) c34921ew.A00(68280);
                requireContext();
                this.A13 = (C135396Wk) c34921ew.A00(68248);
                requireContext();
                this.A1A = (C135406Wl) c34921ew.A00(68366);
                this.A1B = (C135426Wn) C28231Dh.A01(requireContext(), 68369);
                requireContext();
                this.A19 = (C135436Wo) c34921ew.A00(66932);
                C28231Dh.A01(requireContext(), 68332);
                C134476Sv c134476Sv4 = this.A0y;
                this.A0r = c134476Sv4.A0l;
                this.A0v = c134476Sv4.A0m;
                this.A0w = c134476Sv4.A0n;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-1921003829);
            throw th2;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        this.A3S.onAttachFragment(fragment);
        if (fragment instanceof C136646ar) {
            C136646ar c136646ar = (C136646ar) fragment;
            this.A0a = c136646ar;
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = ComposerInitParamsSpec$ComposerLaunchSource.A05;
            c136646ar.A0K = composerInitParamsSpec$ComposerLaunchSource;
            ComposerKeyboardManager composerKeyboardManager = c136646ar.A0A;
            if (composerKeyboardManager != null) {
                composerKeyboardManager.A04 = composerInitParamsSpec$ComposerLaunchSource;
            }
            C141106is c141106is = this.A0i;
            C137246bx c137246bx = c136646ar.A09;
            if (c137246bx == null) {
                c137246bx = new C137246bx();
                c136646ar.A09 = c137246bx;
            }
            c137246bx.A00 = c141106is;
            c136646ar.A01 = this.A29;
            c136646ar.A0G = new C137256by(this);
            C137266bz c137266bz = (C137266bz) this.A2c.get();
            C136646ar c136646ar2 = this.A0a;
            c137266bz.A02 = c136646ar2;
            C181768gz c181768gz = this.A16;
            if (c181768gz != null) {
                c136646ar2.A1v(c181768gz);
                this.A16 = null;
            }
            C136646ar c136646ar3 = this.A0a;
            C135466Wr c135466Wr = (C135466Wr) this.A2U.get();
            c136646ar3.A0Q = c135466Wr;
            EBB ebb = c136646ar3.A1a;
            C24750yX.A0G(ebb, 0);
            c135466Wr.A03 = ebb;
            this.A0y.A0o.A05 = this.A0q.A05.AfU();
        } else if (fragment instanceof C136426aV) {
            C136426aV c136426aV = (C136426aV) fragment;
            this.A20 = c136426aV;
            Fragment fragment2 = this.mParentFragment;
            c136426aV.A0X.add(new ACC(fragment2 == null ? this.mView : fragment2.mView, this));
            this.A20.A0C = new C35112Gkm(this);
        }
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A2n.get();
        String simpleName = fragment.getClass().getSimpleName();
        messagingPerformanceLogger.A0h(simpleName);
        ((C1NX) this.A2o.get()).A00(simpleName);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1704113977);
        C02M.A05("ThreadViewMessagesFragment.onCreateView", -1733142995);
        try {
            C0M4 c0m4 = this.A2n;
            ((MessagingPerformanceLogger) c0m4.get()).A0Q(5505049, A01(), "onCreateView");
            View viewInflate = layoutInflater.cloneInContext(this.A07).inflate(C01932._name_removed__res_0x7f1e05c2, viewGroup, false);
            ((C34911ev) this.A3i.get()).A01(viewInflate, this, "thread");
            ((MessagingPerformanceLogger) c0m4.get()).A0R(5505049, A01(), (short) 45);
            C02M.A00(-923032328);
            C0DX.A08(-840725905, iA02);
            return viewInflate;
        } catch (Throwable th) {
            C02M.A00(1627277405);
            C0DX.A08(-49173760, iA02);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(968720395);
        super.onDestroy();
        this.A3S.onDestroy();
        ((C136086Zo) this.A3A.get()).A05(AbstractC93734aB.A0M(this), false);
        this.A1E = null;
        this.A1r.DGl();
        C135206Vq c135206Vq = this.A1F;
        Iterator itA10 = AnonymousClass001.A10(C6WT.A02((C6WT) c135206Vq.A0G.get()));
        while (itA10.hasNext()) {
            AnonymousClass001.A13(itA10).getValue();
        }
        c135206Vq.A05 = true;
        c135206Vq.A04(null);
        c135206Vq.A01 = null;
        ((C5LB) C273418w.A0D(((C6HS) this.A2J.get()).A06)).A02();
        ((InterfaceC187048r6) this.A3E.get()).Cot(this.A46);
        C6TL c6tl = (C6TL) this.A2l.get();
        Set set = this.A3d;
        C24750yX.A0G(set, 0);
        for (Object obj : set) {
            C24750yX.A0G(obj, 0);
            Iterator itA0u = C18O.A0u(c6tl.A00);
            while (itA0u.hasNext()) {
                Set set2 = (Set) itA0u.next();
                if (set2.contains(obj)) {
                    set2.remove(obj);
                }
            }
        }
        C140846iN c140846iN = (C140846iN) this.A43.get();
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) c140846iN.A01.values());
        while (c4ggA0e.hasNext()) {
            ((InterfaceC163777l0) ((C0M4) c4ggA0e.next()).get()).AFM();
        }
        ((InterfaceC163777l0) C273418w.A0D(c140846iN.A00)).AFM();
        AbstractC93734aB.A0S(this.A2Q).A0L(this.A0K);
        C138246dg c138246dg = (C138246dg) this.A3K.get();
        c138246dg.A01.clear();
        c138246dg.A00 = null;
        C1E4 c1e4 = this.A0I;
        if (c1e4 != null) {
            c1e4.cancel(false);
            this.A0I = null;
        }
        C134376Sl c134376Sl = this.A0l;
        AbstractC93734aB.A1P(this);
        c134376Sl.A06.A01();
        C6XO c6xo = (C6XO) this.A2X.get();
        C134476Sv c134476Sv = this.A0y;
        if (c134476Sv == c6xo.A01) {
            c6xo.A01 = null;
        }
        InterfaceC187048r6 interfaceC187048r6 = c134476Sv.A0p.A01;
        if (interfaceC187048r6 != null) {
            interfaceC187048r6.Cot(c134476Sv.A0k);
        }
        if (c134476Sv.A0U) {
            C44471xQ c44471xQ = c134476Sv.A0C;
            c44471xQ.A00.DGg(c134476Sv.A0N);
            C44481xR c44481xR = c134476Sv.A0B;
            if (c44481xR != null) {
                c44481xR.A0N();
                c134476Sv.A0B = null;
            }
            C44471xQ c44471xQ2 = c134476Sv.A0C;
            boolean z = c44471xQ2.A01;
            C44291x3 c44291x3 = c44471xQ2.A00;
            if (z) {
                C44291x3.A0I(c44291x3);
                if (AbstractC45071yS.A00) {
                    c44291x3.hashCode();
                }
                synchronized (c44291x3) {
                    c44291x3.A1D = true;
                    List list = c44291x3.A0i;
                    int size = list.size();
                    list.clear();
                    C44291x3.A0F(new C140466hh(0, size), c44291x3);
                }
            } else {
                c44291x3.A0V(0, c44291x3.getItemCount());
            }
            Runnable runnable = c134476Sv.A0S;
            if (runnable != null) {
                c134476Sv.A03.removeCallbacks(runnable);
            }
            c134476Sv.A0v.clear();
            c134476Sv.hashCode();
            c134476Sv.A0S = null;
            c134476Sv.A0M = null;
            c134476Sv.A0T = null;
            c134476Sv.A0G = null;
            c134476Sv.A0I = null;
            if (c134476Sv.A0J != null) {
                C6Z8 c6z8 = (C6Z8) c134476Sv.A0j.get();
                C6Z9 c6z9 = c134476Sv.A0J;
                synchronized (c6z8) {
                    C24750yX.A0G(c6z9, 0);
                    c6z8.A04.remove(c6z9);
                }
                c134476Sv.A0J = null;
            }
        }
        C6XW c6xw = (C6XW) this.A3j.get();
        FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(this);
        C4GU c4gu = this.A48;
        C24750yX.A0G(fbUserSessionA0M, 0);
        C24750yX.A0G(c4gu, 1);
        C64B.A00(C6XW.A00(c6xw)).DH1(c4gu, C64B.A01(fbUserSessionA0M, C5U1.A09));
        AbstractC93734aB.A0I(this.A3I).removeCallbacksAndMessages(null);
        ArrayDeque arrayDeque = ((C140946iX) this.A2M.get()).A03;
        synchronized (arrayDeque) {
            arrayDeque.clear();
        }
        C0DX.A08(-261438481, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        int iA02 = C0DX.A02(2053921668);
        super.onDestroyView();
        this.A3S.C0C();
        ((AnonymousClass463) this.A1x.get()).A0G();
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A0y.A0N;
        if (threadViewMessagesRecyclerView != null && (onAttachStateChangeListener = this.A1o) != null) {
            threadViewMessagesRecyclerView.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        C0DX.A08(862804990, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-365512036);
        super.onDetach();
        ((AnonymousClass463) this.A1x.get()).A0G();
        this.A1N = null;
        C0DX.A08(1966560349, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (isResumed() && z) {
            A0Y(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Activity activityA1Q;
        C142326lE c142326lEA05;
        C138126dU c138126dU;
        ViewOnClickListenerC34501GaZ viewOnClickListenerC34501GaZ;
        int iA02 = C0DX.A02(-2055703138);
        super.onPause();
        this.A3S.onPause();
        ((C136376aO) this.A3F.get()).A00 = false;
        C0M4 c0m4 = this.A2n;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
        C24750yX.A0G(fbUserSessionA06, 0);
        MessagingInteractionStateManager messagingInteractionStateManager = (MessagingInteractionStateManager) c102184psA03.A04.A00.get();
        long j = 5505025 << 32;
        AnonymousClass033 anonymousClass033 = messagingInteractionStateManager.A00;
        synchronized (anonymousClass033) {
            int iA01 = anonymousClass033.A01();
            while (true) {
                iA01--;
                if (iA01 < 0) {
                    break;
                } else if (j == (anonymousClass033.A03(iA01) & (-4294967296L))) {
                    anonymousClass033.A09(iA01);
                    messagingInteractionStateManager.A01.dropAllInstancesOfMarker(5505025);
                }
            }
        }
        MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c0m4.get();
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552));
        C102184ps c102184psA032 = MessagingPerformanceLogger.A03(messagingPerformanceLogger2);
        C24750yX.A0G(fbUserSessionA062, 0);
        Set set = c102184psA032.A08;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C102184ps.A03(c102184psA032, (String) it.next());
        }
        C102184ps.A00(c102184psA032).endAllInstancesOfMarker(5505076, (short) 615);
        C102184ps.A00(c102184psA032).endAllInstancesOfMarker(231283540, (short) 615);
        C102184ps.A00(c102184psA032).endAllInstancesOfMarker(5513931, (short) 615);
        C102184ps.A00(c102184psA032).endAllInstancesOfMarker(231288954, (short) 615);
        set.clear();
        c102184psA032.A05.clear();
        c102184psA032.A07.clear();
        c102184psA032.A03.A00.get();
        C102424qM.A00.clear();
        MessagingPerformanceLogger.A0F(messagingPerformanceLogger2);
        C135206Vq c135206Vq = this.A1F;
        ((C40191pC) c135206Vq.A0A.get()).A03();
        Iterator it2 = C6WT.A02((C6WT) c135206Vq.A0G.get()).entrySet().iterator();
        while (it2.hasNext()) {
            ((Map.Entry) it2.next()).getValue();
        }
        this.A3B.get();
        new Bundle();
        requireView().getViewTreeObserver().removeOnGlobalFocusChangeListener(this.A1q);
        A0Y(this);
        if (AbstractC31971Xk.A00(getContext())) {
            ((AnonymousClass463) this.A1x.get()).A0G();
        }
        Iterator it3 = ((C136416aU) this.A3P.get()).A00.keySet().iterator();
        while (it3.hasNext()) {
            it3.next();
        }
        A0a(this);
        C6XM c6xm = this.A18;
        if (c6xm != null) {
            c6xm.A03 = false;
        }
        ((InterfaceC164137le) this.A1R.getValue()).disable();
        if (this.A0e != null && (activityA1Q = A1Q()) != null && activityA1Q.isChangingConfigurations() && (c142326lEA05 = A05(this.A0e, this)) != null && (c138126dU = c142326lEA05.A02) != null && (viewOnClickListenerC34501GaZ = c138126dU.A12) != null) {
            viewOnClickListenerC34501GaZ.A01();
        }
        C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        C24750yX.A0G(childFragmentManager, 0);
        Fragment fragmentA0a = childFragmentManager.A0a("CreateGroupWithoutBlockersDialog");
        if (fragmentA0a != null) {
            C0A7 c0a7 = new C0A7(childFragmentManager);
            c0a7.A0L(fragmentA0a);
            c0a7.A06();
        }
        C6ZH c6zh = this.A0z;
        if (c6zh != null) {
            c6zh.A00 = C6ZH.A04;
        }
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A0y.A0N;
        if (threadViewMessagesRecyclerView != null) {
            threadViewMessagesRecyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this.A3g);
        }
        this.A3e.clear();
        this.A0f = null;
        C0DX.A08(54222354, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0140 A[PHI: r1
      0x0140: PHI (r1v7 com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment) = 
      (r1v6 com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment)
      (r1v17 com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment)
     binds: [B:244:0x012c, B:249:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        Intent intent;
        C138126dU c138126dU;
        int iA02 = C0DX.A02(928528572);
        super.onResume();
        this.A3S.onResume();
        C0M4 c0m4 = this.A3F;
        ((C136376aO) c0m4.get()).A00 = true;
        if (((C136376aO) c0m4.get()).A01) {
            A0c(this);
            ((C136376aO) c0m4.get()).A01 = false;
        }
        if (!AbstractC31971Xk.A00(getContext())) {
            ((AnonymousClass463) this.A1x.get()).A0G();
        }
        requireView().getViewTreeObserver().addOnGlobalFocusChangeListener(this.A1q);
        C135396Wk c135396Wk = this.A13;
        FbUserSession fbUserSession = this.A0F;
        AnonymousClass066.A00(fbUserSession);
        requireContext();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        C24750yX.A0G(fbUserSession, 0);
        if (!c135396Wk.A00) {
            AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C186478q6(AbstractC272018e.A05(68140), fbUserSession, null, 9), AbstractC43061un.A00(viewLifecycleOwner, AbstractC43031uk.A01()), 2);
            c135396Wk.A00 = true;
        }
        Iterator it = c135396Wk.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC164597mS) it.next()).onResume();
        }
        C135206Vq c135206Vq = this.A1F;
        c135206Vq.A05 = false;
        ((C40191pC) c135206Vq.A0A.get()).A04();
        Iterator it2 = C6WT.A02((C6WT) c135206Vq.A0G.get()).entrySet().iterator();
        while (it2.hasNext()) {
            KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager = (KidThreadBannerNotificationsManager) ((Map.Entry) it2.next()).getValue();
            if (kidThreadBannerNotificationsManager != null) {
                FbUserSession fbUserSession2 = kidThreadBannerNotificationsManager.A07;
                if (kidThreadBannerNotificationsManager.A02 != null) {
                    KidThreadBannerNotificationsManager.A00(fbUserSession2, kidThreadBannerNotificationsManager);
                }
            }
        }
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) this.A2n.get()).markerEnd(5505049, A01(), (short) 42);
        Set set = this.A3c;
        if (!set.isEmpty()) {
            ImmutableList immutableListA0B = A0B(this);
            int size = immutableListA0B.size();
            for (int i = 0; i < size; i++) {
                C142326lE c142326lE = (C142326lE) immutableListA0B.get(i);
                Message message = c142326lE.A01;
                if (message != null && (c138126dU = c142326lE.A02) != null && AbstractC12100Xa.A15(set, message.A1q)) {
                    C138126dU.A0E(c138126dU);
                }
            }
        }
        ThreadViewVideoDialogFragment threadViewVideoDialogFragment = this.A0x;
        if (threadViewVideoDialogFragment != null) {
            threadViewVideoDialogFragment.A02 = new C156957Xf(this);
        } else {
            threadViewVideoDialogFragment = (ThreadViewVideoDialogFragment) (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A0a("RestoreVideoOnRotationDialog");
            this.A0x = threadViewVideoDialogFragment;
            if (threadViewVideoDialogFragment != null) {
            }
        }
        if (this.A0e != null) {
            ImmutableList immutableListA0B2 = A0B(this);
            int size2 = immutableListA0B2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C142326lE c142326lE2 = (C142326lE) immutableListA0B2.get(i2);
                String str = this.A0e.A1q;
                C24750yX.A0G(str, 0);
                C138126dU c138126dU2 = c142326lE2.A02;
                if (c138126dU2 != null) {
                    Message message2 = c138126dU2.A0Z;
                    if (C24750yX.areEqual(message2 != null ? message2.A1q : null, str)) {
                        c138126dU2.A0W();
                    }
                }
            }
        }
        ((C136146Zv) this.A2z.get()).A03(this);
        Iterator it3 = ((C136416aU) this.A3P.get()).A00.keySet().iterator();
        while (it3.hasNext()) {
            it3.next();
        }
        C6XM c6xm = this.A18;
        if (c6xm != null) {
            c6xm.A03 = true;
        }
        if (this.A0a != null && A1W() && (intent = requireActivity().getIntent()) != null && intent.hasExtra("private_reply_comment_id")) {
            String stringExtra = intent.getStringExtra("private_reply_comment_id");
            intent.removeExtra("private_reply_comment_id");
            if (stringExtra != null) {
                this.A0a.A0Z = stringExtra;
            }
        }
        C136426aV c136426aVA00 = C135466Wr.A00((C135466Wr) this.A2U.get());
        if (c136426aVA00 != null && c136426aVA00.A0L) {
            ((OneLineComposerView) this.A0a.A0B).A17 = false;
        }
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = this.A0y.A0N;
        if (threadViewMessagesRecyclerView != null) {
            threadViewMessagesRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(this.A3g);
        }
        C0DX.A08(3549135, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Activity activityA1Q;
        C142326lE c142326lEA05;
        this.A3S.onSaveInstanceState(bundle);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_opened", this.A1f);
        bundle.putSerializable("composeMode", this.A0b);
        bundle.putSerializable("canReplyTo", this.A0J);
        bundle.putString("cannotReplyReason", this.A0E.toString());
        bundle.putParcelable("trigger", this.A0j);
        bundle.putParcelable("threadMessagesInitParams", this.A12);
        if (this.A0e != null && (activityA1Q = A1Q()) != null && activityA1Q.isChangingConfigurations() && (c142326lEA05 = A05(this.A0e, this)) != null) {
            bundle.putParcelable("currentFullScreenInlineVideoMessage", this.A0e);
            C138126dU c138126dU = c142326lEA05.A02;
            bundle.putParcelable("currentFullScreenVideoTimeStamp", c138126dU != null ? c138126dU.A0V() : null);
        }
        C135996Ze c135996Ze = this.A0t;
        if (c135996Ze != null) {
            Bundle bundle2 = new Bundle(2);
            bundle2.putParcelable("thread_key", c135996Ze.A01);
            bundle2.putBoolean("should_show_unread_pill", c135996Ze.A0F.A03);
            bundle.putBundle("jumpPillSavedState", bundle2);
        }
        bundle.putParcelable("deep_linked_message", this.A11);
        if (this.A1c) {
            this.A2S.get();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2107862086);
        C0M4 c0m4 = this.A2n;
        ((MessagingPerformanceLogger) c0m4.get()).A0Q(5505049, A01(), "onStart");
        super.onStart();
        this.A3S.onStart();
        this.A0r.A00 = this.A47;
        C0M4 c0m42 = this.A3A;
        C136086Zo c136086Zo = (C136086Zo) c0m42.get();
        FbUserSession fbUserSession = this.A0F;
        AnonymousClass066.A00(fbUserSession);
        c136086Zo.A05(fbUserSession, true);
        A0v(this, ((C136086Zo) c0m42.get()).A06(), false);
        ((MessagingPerformanceLogger) c0m4.get()).A0R(5505049, A01(), (short) 47);
        C0DX.A08(837201115, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(111335425);
        this.A0r.A00 = null;
        C136086Zo c136086Zo = (C136086Zo) this.A3A.get();
        FbUserSession fbUserSession = this.A0F;
        AnonymousClass066.A00(fbUserSession);
        c136086Zo.A05(fbUserSession, false);
        C6HS c6hs = (C6HS) this.A2J.get();
        c6hs.A02 = false;
        c6hs.A00 = null;
        this.A3S.onStop();
        super.onStop();
        C0DX.A08(-1346081795, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        if (bundle == null && !(!AbstractC31971Xk.A00(requireContext()))) {
            A1Y();
        }
        this.A3S.CeC(view);
    }
}
