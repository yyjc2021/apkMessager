package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.Patterns;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.plugins.core.imagine.textwatcher.ImagineTextWatcher;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.audio.plugins.voiceclip.composerlifecycle.VoiceClipComposerLifecycleImplementation;
import com.facebook.messaging.avatar.hotlike.plugins.impl.HotLikeAvatarExtensionImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.composertextwatcher.WhatsAppNumberSharingComposerTextWatcherImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import com.facebook.messaging.business.ads.whatsapp.model.WhatsAppNumberSharingTopSheetOpenParams;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation;
import com.facebook.messaging.business.bmop.plugins.bmopcomposerlifecycle.BmopComposerLifeCycleImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher;
import com.facebook.messaging.business.plugins.suggestasyoutype.composertextwatcher.SAYTComposerTextWatcher;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.composertextwatcher.SuggestedReplyComposerTextWatcher;
import com.facebook.messaging.business.plugins.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation;
import com.facebook.messaging.communitymessaging.plugins.events.composerlifecycle.CommunityMessagingEventComposerLifecycleImplementation;
import com.facebook.messaging.composer.ComposerActionBar;
import com.facebook.messaging.composer.ComposerActionButton;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.composer.avatar.plugins.stickersuggestions.composerlifecycle.StickerSuggestionsComposerLifecycleImplementation;
import com.facebook.messaging.composer.combinedexpression.plugins.buttons.textwatcher.ExpressionButtonTextWatcher;
import com.facebook.messaging.composer.hotlike.plugins.base.impl.HotLikeBaseExtensionImplementation;
import com.facebook.messaging.composer.imagine.plugins.appendfieldsonsend.ImagineAppendFieldsOnSend;
import com.facebook.messaging.composer.mediasends.MediaSender$sendMediaMessage$2;
import com.facebook.messaging.composer.messagereply.MessageReplySummaryView;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuSavedState;
import com.facebook.messaging.composer.platformmenu.view.PlatformMenuView;
import com.facebook.messaging.composer.plugins.analytics.analyticstextwatcher.AnalyticsTextWatcherImplementation;
import com.facebook.messaging.composer.plugins.core.composerlifecycle.ComposerCoreLifecycleImplementation;
import com.facebook.messaging.composer.quickreply.QuickReplyContainerView;
import com.facebook.messaging.composer.richtext.plugins.implementations.composertextwatcher.RichTextComposerPreviewTextWatcherImplementation;
import com.facebook.messaging.composer.stax.plugins.core.lifecycle.StaxComposerLifecycleImplementation;
import com.facebook.messaging.composer.triggers.mentions.MentionsSearchResultsView;
import com.facebook.messaging.composer.triggers.mentions.plugins.core.composertextwatcher.MentionsTextWatcherImplementation;
import com.facebook.messaging.composer.writewithai.plugins.appendfieldsonsend.WriteWithAiAppendFieldsOnSend;
import com.facebook.messaging.composer.writewithai.plugins.composerlifecycle.WriteWithAiComposerLifecycleImplementation;
import com.facebook.messaging.composer.writewithai.plugins.textwatcher.WriteWithAiTextWatcher;
import com.facebook.messaging.creatormessaging.plugins.threadview.composerlifecycle.OptimisticMessageRequestAcceptComposerLifecycleImplementation;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.magicwords.plugins.consumption.composerlifecycle.MagicWordsComposerLifecycle;
import com.facebook.messaging.magicwords.plugins.consumption.composertextwatcher3.MagicWordsTextWatcher3;
import com.facebook.messaging.magicwords.plugins.production.composermessageappendfields.AppendMagicWordRangesOnSentMessages;
import com.facebook.messaging.media.plugins.swipeablemediatray.composerlifecycle.SwipeableMediaTrayComposerLifecycleImplementation;
import com.facebook.messaging.media.resharehub.model.ReshareHubExtensionParams;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.mentions.plugins.composer.composerlifecycle.MentionsComposerLifecycleImplementation;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.nativepagereply.plugins.richmedia.composerlifecycle.BusinessInboxSendFileComposerLifecycleImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher;
import com.facebook.messaging.presence.plugins.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation;
import com.facebook.messaging.presence.plugins.typingindicator.composertextwatcher.TypingIndicatorComposerTextWatcherImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.composerlifecycle.TextOnlyComposerLifeCycleImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.FbImageView;
import com.facebook.widget.OverlayLayout;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.draft.event.MessageDraftSavingEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ComposerOnKeyDispatchedEvent;
import com.facebook.xapp.messaging.composer.text.event.SelectTextEvent;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.gson.JsonObject;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.6ar */
/* loaded from: classes4.dex */
public final class C136646ar extends C62082rd implements C0LR, CallerContextable {
    public static final String __redex_internal_original_name = "ComposeFragment";
    public FbUserSession A00;
    public AbstractC90674Kz A01;
    public C84553wO A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C136146Zv A08;
    public C137246bx A09;
    public ComposerKeyboardManager A0A;
    public InterfaceC164957n2 A0B;
    public C136866bE A0C;
    public C137016bT A0D;
    public C136996bR A0E;
    public C137176bl A0F;
    public C7n9 A0G;
    public C137916d8 A0H;
    public C180208df A0I;
    public C137006bS A0J;
    public C136916bJ A0L;
    public C137156bj A0M;
    public C137126bg A0N;
    public C137096bd A0O;
    public InterfaceC187048r6 A0P;
    public C135466Wr A0Q;
    public MessageDraft A0R;
    public InterfaceC165107nL A0S;
    public ComposerAppAttribution A0T;
    public OverlayLayout A0U;
    public C43961wV A0V;
    public C43961wV A0W;
    public String A0Y;
    public String A0Z;
    public ExecutorService A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public int A0e;
    public Context A0f;
    public Bundle A0g;
    public C0M4 A0h;
    public C0M4 A0i;
    public C136906bI A0j;
    public C136886bG A0k;
    public C2PX A0l;
    public C180208df A0m;
    public ComposerInitParams A0n;
    public C118425hg A0o;
    public C136856bD A0p;
    public Runnable A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public final C0M4 A1N = new C271818c(3);
    public final C0M4 A11 = new C271818c(65681);
    public final C0M4 A1c = new C271818c(68502);
    public final L0J A1R = new L0J() { // from class: X.6as
        public static final String __redex_internal_original_name = "ComposeFragment$1";

        public C136656as() {
        }

        @Override // p000X.L0J
        public void Bt5() {
        }

        @Override // p000X.L0J
        public void BxF(Object obj) {
            C136646ar c136646ar = this.A00;
            AbstractC93734aB.A0S(c136646ar.A17).A0N(null, "upgrade_to_paid_from_location_service", null);
            C180208df c180208df = c136646ar.A0I;
            ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
            String string = obj == null ? StrictModeDI.empty : obj.toString();
            if (c136646ar.A0Q == null) {
                C18N.A0I(c136646ar.A18).DBR(C136646ar.__redex_internal_original_name, "Extensions: No extension controller to open live location.");
                return;
            }
            Preconditions.checkNotNull(threadKey);
            C24750yX.A0G(threadKey, 0);
            c136646ar.A0Q.A01(AbstractC33136FkZ.A00(new LiveLocationParams(threadKey, string)));
        }
    };
    public Integer A0X = C0RG.A00;
    public final C0M4 A1k = new C271918d(16396);
    public final C0M4 A1g = new C271818c(148438);
    public final C0M4 A1i = new C271918d(67775);
    public final C0M4 A10 = new C271818c(131187);
    public final C0M4 A18 = new C271818c(65727);
    public final C0M4 A1C = new C27801Bb(this, 131209);
    public final C0M4 A1D = new C271818c(66715);
    public final C0M4 A1n = new C271918d(66050);
    public final C0M4 A1f = new C271818c(69541);
    public final C0M4 A1H = new C271918d(100813);
    public final C0M4 A1I = new C271818c(16618);
    public final C0M4 A1J = new C271818c(16658);
    public final C0M4 A1K = new C271818c(68224);
    public final C0M4 A1L = new C27801Bb(this, 69572);
    public final C0M4 A1O = new C27801Bb(this, 49494);
    public final C0M4 A1r = new C271818c(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    public final C0M4 A19 = new C271818c(16691);
    public final C0M4 A1A = new C271918d(82114);
    public final C0M4 A1M = new C271918d(82515);
    public final C0M4 A17 = new C271818c(98397);
    public final C0M4 A1E = new C271818c(66918);
    public final C0M4 A16 = new C271818c(67876);
    public final C0M4 A1F = new C271818c(66919);
    public final C0M4 A1p = new C271818c(65608);
    public final C0M4 A13 = new C27801Bb(this, 66651);
    public final C0M4 A1s = new C271918d(115075);
    public final C0M4 A1G = C273518x.A00(131091);
    public final C0M4 A1d = new C271818c(67365);
    public final C0M4 A1o = new C271918d(66038);
    public final C0M4 A1m = new C271918d(this, 98826);
    public final C0M4 A1P = new C271818c(68070);
    public final C0M4 A1q = new C271818c(131141);
    public final C0M4 A1l = new C271818c(67656);
    public final C0M4 A14 = new C27801Bb(this, 69136);
    public ComposerInitParamsSpec$ComposerLaunchSource A0K = ComposerInitParamsSpec$ComposerLaunchSource.A06;
    public final C0M4 A0z = new C271918d(67378);
    public final C0M4 A1j = new C271818c(67424);
    public final AbstractC90674Kz A0y = new C34921ew(this, __redex_internal_original_name);
    public final C0M4 A12 = new C271918d(67999);
    public final C0M4 A1B = new C271818c(68544);
    public final C0M4 A1h = new C27801Bb(this, 66723);
    public final C0M4 A1e = new C27801Bb(this, 67780);
    public final C136666au A1b = (C136666au) AbstractC272018e.A05(68499);
    public final C0M4 A15 = new C271818c(67877);
    public final C134266Sa A1y = C6SZ.A00(AbstractC35081fI.A00(this, C35101fK.A0A).getLifecycle(), new InterfaceC163687kr() { // from class: X.6av
        public C136676av() {
        }

        @Override // p000X.InterfaceC163687kr
        public void CZw(ThreadKey threadKey) {
            C136646ar c136646ar = this.A00;
            C137126bg c137126bg = c136646ar.A0N;
            Preconditions.checkNotNull(c137126bg);
            C137116bf c137116bf = c137126bg.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onThreadVisible");
            try {
                if (C137116bf.A05(c137116bf)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher", "onThreadVisible");
                    try {
                        try {
                            SAYTComposerLifecycleWatcher sAYTComposerLifecycleWatcher = c137116bf.A04;
                            C41863Jqj c41863Jqj = sAYTComposerLifecycleWatcher.A01;
                            FbUserSession fbUserSession = sAYTComposerLifecycleWatcher.A00;
                            c41863Jqj.A04 = threadKey;
                            c41863Jqj.A01.Cm1();
                            ((C34422GQo) C1C7.A04(fbUserSession, 83014)).A04();
                            C41863Jqj.A01(fbUserSession, c41863Jqj);
                        } finally {
                            C18P.A18(c1ye);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C137116bf.A08(c137116bf)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.composer.avatar.stickersuggestions.composerlifecycle.StickerSuggestionsComposerLifecycleImplementation", "onThreadVisible");
                    StickerSuggestionsComposerLifecycleImplementation stickerSuggestionsComposerLifecycleImplementation = c137116bf.A06;
                    if ((!ThreadKey.A0m(threadKey) || !C18N.A1X(C273418w.A09(stickerSuggestionsComposerLifecycleImplementation.A03), 36320339399622900L)) && !ThreadKey.A0i(threadKey)) {
                        Context context = stickerSuggestionsComposerLifecycleImplementation.A00;
                        if (!AbstractC31971Xk.A00(context)) {
                            C0M4 c0m4 = stickerSuggestionsComposerLifecycleImplementation.A02.A00;
                            ((StickerSuggestionsController) c0m4.get()).A03 = stickerSuggestionsComposerLifecycleImplementation.A04;
                            ((StickerSuggestionsController) c0m4.get()).A05(context, threadKey);
                        }
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                }
                if (C137116bf.A02(c137116bf)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.ads.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher", "onThreadVisible");
                    C180348dv c180348dv = c137116bf.A01.A02;
                    c180348dv.A01 = threadKey;
                    boolean z = false;
                    boolean zBooleanValue = ((Boolean) C273318u.A00(98344).A00.get()).booleanValue();
                    if (ThreadKey.A0q(threadKey) && zBooleanValue && C18N.A1X(C1CO.A08(), 36321181212624237L)) {
                        z = true;
                    }
                    c180348dv.A07 = z;
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C137116bf.A0B(c137116bf)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.richmedia.composerlifecycle.BusinessInboxSendFileComposerLifecycleImplementation", "onThreadVisible");
                    BusinessInboxSendFileComposerLifecycleImplementation businessInboxSendFileComposerLifecycleImplementation = c137116bf.A0G;
                    if (C18P.A1O()) {
                        CBH cbh = (CBH) AbstractC29061Hl.A06(businessInboxSendFileComposerLifecycleImplementation.A01, 82385);
                        long jA0x = threadKey.A0x();
                        C159087d3 c159087d3 = new MailboxCallback() { // from class: X.7d3
                            @Override // com.facebook.msys.mca.MailboxCallback
                            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                            }
                        };
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cbh, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c159087d3);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new Rz1(31, jA0x, cbh, mailboxFutureImplA06), false);
                    }
                    C18P.A18(c1ye);
                }
                c1ye.A00();
                if (!((OneLineComposerView) c136646ar.A0B).A0Z.A0P.A08()) {
                    ((C152497Bi) c136646ar.A13.get()).A00(threadKey, C0RG.A00);
                }
                C137176bl c137176bl = c136646ar.A0F;
                String strA00 = C137176bl.A00(c137176bl);
                if (strA00 != null) {
                    C137206bo c137206bo = c137176bl.A00;
                    if (c137206bo == null) {
                        C24750yX.A0O("extension");
                        throw C0RU.createAndThrow();
                    }
                    C137196bn c137196bn = c137206bo.A00.A00;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye2 = c137196bn.A06;
                    c1ye2.A05("messaging.composer.hotlike.HotLikeExtensionInterfaceSpec", "onThreadVisible");
                    try {
                        try {
                            try {
                                if (strA00.equals("avatar_hot_like") && C137196bn.A00(c137196bn)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.avatar.hotlike.impl.HotLikeAvatarExtensionImplementation", "onThreadVisible");
                                    HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation = c137196bn.A01;
                                    InterfaceC187048r6 interfaceC187048r6 = hotLikeAvatarExtensionImplementation.A07.A00.A0P;
                                    HotLikeAvatarExtensionImplementation.A02(hotLikeAvatarExtensionImplementation, interfaceC187048r6.Ars(), interfaceC187048r6.Aaj());
                                } else if (strA00.equals("base_hot_like") && C137196bn.A01(c137196bn)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye2.A04("messaging.composer.hotlike.base.impl.HotLikeBaseExtensionImplementation", "onThreadVisible");
                                    HotLikeBaseExtensionImplementation hotLikeBaseExtensionImplementation = c137196bn.A02;
                                    HotLikeBaseExtensionImplementation.A00(hotLikeBaseExtensionImplementation, hotLikeBaseExtensionImplementation.A07.A00.A0P.Ars());
                                }
                                long j3 = c1ye2.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye2);
                            throw th;
                        }
                    } finally {
                        c1ye2.A00();
                    }
                }
                ((C180778es) c136646ar.A15.get()).A00 = c136646ar.A1a;
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x00e2 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #3 {all -> 0x015b, blocks: (B:76:0x0025, B:78:0x002b, B:86:0x0051, B:88:0x0059, B:83:0x0047, B:125:0x0133, B:126:0x0139, B:89:0x005f, B:91:0x0065, B:93:0x0091, B:123:0x012b, B:94:0x0094, B:96:0x009a, B:104:0x00d9, B:105:0x00dc, B:107:0x00e2, B:109:0x00f8, B:110:0x00fb, B:112:0x0101, B:117:0x0119, B:119:0x0121, B:79:0x0034, B:81:0x0045, B:92:0x006e, B:121:0x0129, B:97:0x00a3, B:99:0x00af, B:100:0x00b2, B:102:0x00cb, B:103:0x00d1, B:108:0x00eb, B:113:0x010a, B:115:0x0112, B:116:0x0114), top: B:138:0x0025, inners: #0, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0101 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #3 {all -> 0x015b, blocks: (B:76:0x0025, B:78:0x002b, B:86:0x0051, B:88:0x0059, B:83:0x0047, B:125:0x0133, B:126:0x0139, B:89:0x005f, B:91:0x0065, B:93:0x0091, B:123:0x012b, B:94:0x0094, B:96:0x009a, B:104:0x00d9, B:105:0x00dc, B:107:0x00e2, B:109:0x00f8, B:110:0x00fb, B:112:0x0101, B:117:0x0119, B:119:0x0121, B:79:0x0034, B:81:0x0045, B:92:0x006e, B:121:0x0129, B:97:0x00a3, B:99:0x00af, B:100:0x00b2, B:102:0x00cb, B:103:0x00d1, B:108:0x00eb, B:113:0x010a, B:115:0x0112, B:116:0x0114), top: B:138:0x0025, inners: #0, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0065 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #3 {all -> 0x015b, blocks: (B:76:0x0025, B:78:0x002b, B:86:0x0051, B:88:0x0059, B:83:0x0047, B:125:0x0133, B:126:0x0139, B:89:0x005f, B:91:0x0065, B:93:0x0091, B:123:0x012b, B:94:0x0094, B:96:0x009a, B:104:0x00d9, B:105:0x00dc, B:107:0x00e2, B:109:0x00f8, B:110:0x00fb, B:112:0x0101, B:117:0x0119, B:119:0x0121, B:79:0x0034, B:81:0x0045, B:92:0x006e, B:121:0x0129, B:97:0x00a3, B:99:0x00af, B:100:0x00b2, B:102:0x00cb, B:103:0x00d1, B:108:0x00eb, B:113:0x010a, B:115:0x0112, B:116:0x0114), top: B:138:0x0025, inners: #0, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x009a A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #3 {all -> 0x015b, blocks: (B:76:0x0025, B:78:0x002b, B:86:0x0051, B:88:0x0059, B:83:0x0047, B:125:0x0133, B:126:0x0139, B:89:0x005f, B:91:0x0065, B:93:0x0091, B:123:0x012b, B:94:0x0094, B:96:0x009a, B:104:0x00d9, B:105:0x00dc, B:107:0x00e2, B:109:0x00f8, B:110:0x00fb, B:112:0x0101, B:117:0x0119, B:119:0x0121, B:79:0x0034, B:81:0x0045, B:92:0x006e, B:121:0x0129, B:97:0x00a3, B:99:0x00af, B:100:0x00b2, B:102:0x00cb, B:103:0x00d1, B:108:0x00eb, B:113:0x010a, B:115:0x0112, B:116:0x0114), top: B:138:0x0025, inners: #0, #2 }] */
        @Override // p000X.InterfaceC163687kr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void CZx(ThreadKey threadKey) {
            long j;
            boolean zA0F;
            C136646ar c136646ar = this.A00;
            ((C180778es) c136646ar.A15.get()).A00 = null;
            C137126bg c137126bg = c136646ar.A0N;
            if (c137126bg == null) {
                Preconditions.checkNotNull(c137126bg);
                throw C0RU.createAndThrow();
            }
            C137116bf c137116bf = c137126bg.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onThreadNoLongerVisible");
            try {
                if (!C137116bf.A0D(c137116bf)) {
                    if (C137116bf.A06(c137116bf)) {
                    }
                    if (C137116bf.A05(c137116bf)) {
                    }
                    if (C137116bf.A08(c137116bf)) {
                    }
                    if (C137116bf.A02(c137116bf)) {
                    }
                    c1ye.A00();
                    C152497Bi c152497Bi = (C152497Bi) c136646ar.A13.get();
                    UserFlowLogger userFlowLogger = c152497Bi.A02;
                    userFlowLogger.flowEndCancel(c152497Bi.A00, CancelReason.USER_CANCELLED);
                    userFlowLogger.flowEndCancel(c152497Bi.A01, CancelReason.USER_CANCELLED);
                    c152497Bi.A00 = 0L;
                    c152497Bi.A01 = 0L;
                    return;
                }
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.presence.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation", "onThreadNoLongerVisible");
                try {
                    try {
                        TypingIndicatorComposerLifecycleImplementation typingIndicatorComposerLifecycleImplementation = c137116bf.A0I;
                        C180228di.A00(typingIndicatorComposerLifecycleImplementation.A02, (C180228di) typingIndicatorComposerLifecycleImplementation.A03.getValue());
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (C137116bf.A06(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.suggestedreply.composerlifecyclewatcher.SuggestedReplyComposerLifecycleWatcher", "onThreadNoLongerVisible");
                            try {
                                try {
                                    AbstractC90674Kz abstractC90674Kz = c137116bf.A0n;
                                    EBB ebb = c137116bf.A0q;
                                    C18P.A1I(abstractC90674Kz, ebb);
                                    C41858Jqd c41858Jqd = (C41858Jqd) abstractC90674Kz.A00(115341);
                                    c41858Jqd.A02 = "";
                                    c41858Jqd.A01 = null;
                                    c41858Jqd.A03 = false;
                                    c41858Jqd.A00 = 0L;
                                    ebb.BSc("suggested_reply");
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                        if (C137116bf.A05(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher", "onThreadNoLongerVisible");
                            SAYTComposerLifecycleWatcher sAYTComposerLifecycleWatcher = c137116bf.A04;
                            C41863Jqj c41863Jqj = sAYTComposerLifecycleWatcher.A01;
                            EBB ebb2 = sAYTComposerLifecycleWatcher.A02;
                            FbUserSession fbUserSession = sAYTComposerLifecycleWatcher.A00;
                            C4AW c4aw = c41863Jqj.A02;
                            if (c4aw != null) {
                                c4aw.dispose();
                            }
                            c41863Jqj.A01.DGl();
                            ((C34422GQo) C1C7.A04(fbUserSession, 83014)).A05();
                            if (!c41863Jqj.A05.isEmpty()) {
                                c41863Jqj.A05 = ImmutableList.m410of();
                            }
                            ebb2.BSc("biim_suggest_as_you_type");
                            c41863Jqj.A04 = null;
                            C18P.A18(c1ye);
                        }
                        if (C137116bf.A08(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.avatar.stickersuggestions.composerlifecycle.StickerSuggestionsComposerLifecycleImplementation", "onThreadNoLongerVisible");
                            ((StickerSuggestionsController) C273418w.A0D(c137116bf.A06.A02)).A04();
                            C18P.A18(c1ye);
                        }
                        if (C137116bf.A02(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.ads.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher", "onThreadNoLongerVisible");
                            C180348dv c180348dv = c137116bf.A01.A02;
                            if (c180348dv.A01 != null) {
                                c180348dv.A01 = null;
                            }
                            c180348dv.A07 = false;
                            c180348dv.A06 = false;
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                        }
                        c1ye.A00();
                        C152497Bi c152497Bi2 = (C152497Bi) c136646ar.A13.get();
                        UserFlowLogger userFlowLogger2 = c152497Bi2.A02;
                        userFlowLogger2.flowEndCancel(c152497Bi2.A00, CancelReason.USER_CANCELLED);
                        userFlowLogger2.flowEndCancel(c152497Bi2.A01, CancelReason.USER_CANCELLED);
                        c152497Bi2.A00 = 0L;
                        c152497Bi2.A01 = 0L;
                        return;
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Throwable th) {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
                C0CT.A00(j, 820237276);
                throw th;
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        }
    });
    public final C136686aw A1Y = new C136686aw();
    public final InterfaceC161457h9 A1Z = new C136696ax(this);
    public final C136706ay A1V = new C136706ay(this);
    public final C136716az A1u = new C136716az(this);
    public final EBB A1a = new C136726b0(this);
    public final C136736b1 A1W = new C136736b1(this);
    public final C136746b2 A1x = new C136746b2(this);
    public final C136756b3 A1X = new C136756b3(this);
    public final C136766b4 A1v = new C136766b4(this);
    public final C136776b5 A1w = new C136776b5(this);
    public final C136786b6 A1t = new C136786b6(this);
    public final L0J A1T = new L0J() { // from class: X.6b7
        public static final String __redex_internal_original_name = "ComposeFragment$9";

        public C136796b7() {
        }

        @Override // p000X.L0J
        public void Bt5() {
            this.A00.A0X = C0RG.A00;
        }

        @Override // p000X.L0J
        public void BxF(Object obj) {
            C136646ar c136646ar = this.A00;
            c136646ar.A0X = C0RG.A00;
            C136646ar.A0J(c136646ar);
        }
    };
    public final L0J A1U = new L0J() { // from class: X.6b8
        public static final String __redex_internal_original_name = "ComposeFragment$10";

        public C136806b8() {
        }

        @Override // p000X.L0J
        public void Bt5() {
            this.A00.A0X = C0RG.A00;
        }

        @Override // p000X.L0J
        public void BxF(Object obj) {
            C136646ar c136646ar = this.A00;
            c136646ar.A0X = C0RG.A00;
            c136646ar.A0B.D9W();
        }
    };
    public final L0J A1S = new L0J() { // from class: X.6b9
        public static final String __redex_internal_original_name = "ComposeFragment$11";

        public C136816b9() {
        }

        @Override // p000X.L0J
        public void Bt5() {
            this.A00.A0X = C0RG.A00;
        }

        @Override // p000X.L0J
        public void BxF(Object obj) {
            ThreadSummary threadSummary;
            ThreadCustomization threadCustomizationBIp;
            String str;
            C136646ar c136646ar = this.A00;
            c136646ar.A0X = C0RG.A00;
            String strA01 = C51X.A01(c136646ar);
            long jA02 = C136646ar.A02(c136646ar);
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = c136646ar.A0K;
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource2 = ComposerInitParamsSpec$ComposerLaunchSource.A05;
            if (composerInitParamsSpec$ComposerLaunchSource == composerInitParamsSpec$ComposerLaunchSource2) {
                AbstractC93734aB.A0f(c136646ar.A1E).A0d(AbstractC93754aD.A0W(c136646ar), strA01, "hotlike", C5QV.A0E.toString(), C136646ar.A01(c136646ar), jA02, C136646ar.A06(c136646ar).longValue(), AbstractC93744aC.A1S(c136646ar));
            }
            C57152hC c57152hC = InterfaceC77103i2.A00;
            String str2 = C57152hC.A01;
            C180208df c180208df = c136646ar.A0I;
            if (c180208df != null && (threadSummary = c180208df.A02) != null && (threadCustomizationBIp = threadSummary.BIp()) != null && (str = threadCustomizationBIp.A02) != null) {
                str2 = str;
            }
            A6P a6p = (A6P) c136646ar.A1L.get();
            FbUserSession fbUserSession = c136646ar.A00;
            Preconditions.checkNotNull(fbUserSession);
            C5QF c5qfA05 = A6P.A05(fbUserSession, AbstractC93754aD.A0W(c136646ar), a6p, strA01, jA02);
            C5QF.A00(c5qfA05, str2);
            Message messageA0g = AbstractC93734aB.A0g(c5qfA05);
            C5QV c5qv = C5QV.A0E;
            c136646ar.A1n(c5qv, messageA0g);
            if (c136646ar.A0K == composerInitParamsSpec$ComposerLaunchSource2) {
                AbstractC93734aB.A0f(c136646ar.A1E).A0b(AbstractC93754aD.A0W(c136646ar), strA01, "hotlike", c5qv.toString());
            }
            C136646ar.A0L(c136646ar);
        }
    };
    public L0J A07 = new L0J() { // from class: X.6bA
        public static final String __redex_internal_original_name = "ComposeFragment$12";

        public C136826bA() {
        }

        @Override // p000X.L0J
        public void Bt5() {
            this.A00.A0X = C0RG.A00;
        }

        @Override // p000X.L0J
        public void BxF(Object obj) {
            C136646ar c136646ar = this.A00;
            C0M4 c0m4 = c136646ar.A19;
            C40691qE c40691qEA0t = AbstractC93734aB.A0t(c0m4);
            Preconditions.checkNotNull(c136646ar.A00);
            c40691qEA0t.A01(C18M.A00(191));
            C40691qE c40691qEA0t2 = AbstractC93734aB.A0t(c0m4);
            Preconditions.checkNotNull(c136646ar.A00);
            c40691qEA0t2.A01(C18M.A00(35));
            c136646ar.A0X = C0RG.A00;
            Preconditions.checkNotNull(obj);
            Bundle bundle = (Bundle) obj;
            C136646ar.A0Q(c136646ar, (C6HV) bundle.get("param_key_entry_point"), (MontageComposerFragmentParams.Builder) bundle.getParcelable("param_key_camera_params_builder"));
        }
    };
    public final L0J A1Q = new L0J() { // from class: X.6bB
        public static final String __redex_internal_original_name = "ComposeFragment$13";

        public C136836bB() {
        }

        @Override // p000X.L0J
        public void Bt5() {
            C136646ar c136646ar = this.A00;
            C137006bS c137006bS = c136646ar.A0J;
            C24750yX.A0G(c136646ar.A0X, 0);
            C179938d4 c179938d4 = c137006bS.A00;
            if (c179938d4 != null) {
                for (String str : InterfaceC1518878t.A00(c179938d4)) {
                    C24750yX.A0F(str);
                    if (AbstractC180488eH.A00(c179938d4, str, c137006bS.A02)) {
                        c179938d4.A00.A00.Cf5();
                    }
                }
            }
            C136996bR c136996bR = c136646ar.A0E;
            C24750yX.A0G(c136646ar.A0X, 0);
            C179938d4 c179938d42 = c136996bR.A01;
            if (c179938d42 != null) {
                String[] strArrA00 = InterfaceC1518878t.A00(c179938d42);
                Iterator itA00 = C136996bR.A00(c136996bR, c179938d42, strArrA00.length == 0 ? C21100r6.A00 : new C268316s(strArrA00), 43);
                while (itA00.hasNext()) {
                    itA00.next();
                    c179938d42.A00.A00.Cf5();
                }
            }
            c136646ar.A0X = C0RG.A00;
        }

        @Override // p000X.L0J
        public void BxF(Object obj) {
            C136646ar c136646ar = this.A00;
            C137006bS c137006bS = c136646ar.A0J;
            Integer num = c136646ar.A0X;
            C24750yX.A0G(num, 0);
            C179938d4 c179938d4 = c137006bS.A00;
            if (c179938d4 != null) {
                for (String str : InterfaceC1518878t.A00(c179938d4)) {
                    C24750yX.A0F(str);
                    if (AbstractC180488eH.A00(c179938d4, str, c137006bS.A02) && c179938d4.A00.A00.Cf6(num, obj, str)) {
                        break;
                    }
                }
            }
            C136996bR c136996bR = c136646ar.A0E;
            Integer num2 = c136646ar.A0X;
            C24750yX.A0G(num2, 0);
            C179938d4 c179938d42 = c136996bR.A01;
            if (c179938d42 != null) {
                String[] strArrA00 = InterfaceC1518878t.A00(c179938d42);
                Iterator itA00 = C136996bR.A00(c136996bR, c179938d42, strArrA00.length == 0 ? C21100r6.A00 : new C268316s(strArrA00), 44);
                while (itA00.hasNext()) {
                    if (c179938d42.A00.A00.Cf6(num2, obj, (String) itA00.next())) {
                        break;
                    }
                }
            }
            c136646ar.A0X = C0RG.A00;
        }
    };
    public final View.OnKeyListener A0x = new View.OnKeyListener() { // from class: X.6bC
        public /* synthetic */ ViewOnKeyListenerC136846bC() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            C136646ar c136646ar = this.A00;
            C24750yX.A0G(keyEvent, 0);
            ComposerOnKeyDispatchedEvent composerOnKeyDispatchedEvent = new ComposerOnKeyDispatchedEvent();
            composerOnKeyDispatchedEvent.A00 = keyEvent;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C136646ar.A0R(c136646ar, composerOnKeyDispatchedEvent);
            boolean zA1N = AnonymousClass001.A1N(keyEvent.getFlags() & 2);
            if (i != 66 || keyEvent.isShiftPressed() || zA1N) {
                return false;
            }
            C136646ar.A0J(c136646ar);
            return true;
        }
    };

    public static int A01(C136646ar c136646ar) {
        ThreadSummary threadSummary;
        C180208df c180208df = c136646ar.A0I;
        if (c180208df == null || (threadSummary = c180208df.A02) == null) {
            return 0;
        }
        return threadSummary.A1B.size();
    }

    public static long A02(C136646ar c136646ar) {
        ThreadSummary threadSummary;
        C180208df c180208df = c136646ar.A0I;
        if (c180208df == null || (threadSummary = c180208df.A02) == null) {
            return 0L;
        }
        return threadSummary.A06;
    }

    public static User A03(C136646ar c136646ar) {
        ThreadSummary threadSummary;
        ThreadParticipant threadParticipantA02;
        C180208df c180208df = c136646ar.A0I;
        ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
        UserKey userKeyA0R = null;
        if (ThreadKey.A0W(threadKey)) {
            if (c180208df != null && (threadSummary = c180208df.A02) != null && (threadParticipantA02 = C2P5.A02(threadSummary)) != null) {
                userKeyA0R = threadParticipantA02.A05.A0G;
                C24750yX.A0B(userKeyA0R);
            }
        } else if (threadKey != null) {
            userKeyA0R = ThreadKey.A0R(threadKey);
        }
        FbUserSession fbUserSession = c136646ar.A00;
        if (fbUserSession == null) {
            return null;
        }
        return ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKeyA0R);
    }

    @NeverInline
    public static C137946dB A04(C136646ar c136646ar) {
        C0M4 c0m4 = c136646ar.A05;
        Preconditions.checkNotNull(c0m4);
        return (C137946dB) c0m4.get();
    }

    public static final Integer A05(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 97) {
                if (iHashCode != 112) {
                    if (iHashCode != 3107) {
                        if (iHashCode != 3112) {
                            if (iHashCode != 3166) {
                                if (iHashCode != 3186) {
                                    if (iHashCode != 3364) {
                                        if (iHashCode != 115) {
                                            if (iHashCode == 116 && str.equals("t")) {
                                                return C0RG.A0C;
                                            }
                                        } else if (str.equals(MDp.__redex_internal_original_name)) {
                                            return C0RG.A0Y;
                                        }
                                    } else if (str.equals("im")) {
                                        return C0RG.A0u;
                                    }
                                } else if (str.equals("cu")) {
                                    return C0RG.A1O;
                                }
                            } else if (str.equals("ca")) {
                                return C0RG.A02;
                            }
                        } else if (str.equals("ai")) {
                            return C0RG.A0j;
                        }
                    } else if (str.equals("ad")) {
                        return C0RG.A1G;
                    }
                } else if (str.equals(MDo.__redex_internal_original_name)) {
                    return C0RG.A01;
                }
            } else if (str.equals("a")) {
                return C0RG.A0N;
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long A06(C136646ar c136646ar) {
        long j;
        Long l;
        C180208df c180208df = c136646ar.A0I;
        if (c180208df == null) {
            j = 0;
        } else {
            ThreadSummary threadSummary = c180208df.A02;
            if (threadSummary != null && (l = threadSummary.A1Y) != null) {
                return l;
            }
            ThreadKey threadKey = c180208df.A01;
            if (threadKey != null) {
                j = threadKey.A04;
            }
        }
        return Long.valueOf(j);
    }

    public static String A07(C136646ar c136646ar) {
        String str = AbstractC93754aD.A0U(c136646ar).A01().A00;
        Preconditions.checkNotNull(str);
        return str.trim();
    }

    public static String A08(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "LIVE_LOCATION";
            case 2:
                return "LIVE_LOCATION_COMPOSER_BUTTON";
            case 3:
                return "SEND_MESSAGE";
            case 4:
                return "SEND_EMOJI";
            case 5:
                return "EXPRESSIONS";
            case 6:
                return "OPEN_CAMERA";
            case 7:
                return "PAYMENTS";
            case 8:
                return "ACTION_BAR_PAYMENTS";
            case 9:
                return "ADDRESS";
            default:
                return "NONE";
        }
    }

    private void A09() {
        if (this.A0O == null) {
            Context context = getContext();
            AbstractC90674Kz abstractC90674Kz = this.A0y;
            EBB ebb = this.A1a;
            C136686aw c136686aw = this.A1Y;
            InterfaceC161457h9 interfaceC161457h9 = this.A1Z;
            C134266Sa c134266Sa = this.A1y;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A0O = new C137096bd((C137076bb) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_textwatcher_ComposerTextWatcherInterfaceSpec", "TextWatchers", new Object[]{context, abstractC90674Kz, ebb, c136686aw, interfaceC161457h9, c134266Sa, fbUserSession, null}));
            } else {
                AnonymousClass066.A00(fbUserSession);
                throw C0RU.createAndThrow();
            }
        }
    }

    private void A0A() {
        if (this.A0I == null || this.A0w) {
            return;
        }
        User userA03 = A03(this);
        if (userA03 != null) {
            C182648ig c182648ig = (C182648ig) this.A1i.get();
            C180208df c180208df = this.A0I;
            if (c182648ig.A02(c180208df != null ? c180208df.A02 : null, userA03)) {
                return;
            }
        }
        C2PX c2px = this.A0l;
        if (c2px == null) {
            Preconditions.checkNotNull(c2px);
            throw C0RU.createAndThrow();
        }
        C180208df c180208df2 = this.A0I;
        MessageDraft messageDraftA00 = c2px.A00(c180208df2.A01, c180208df2.A02);
        Activity activityA1Q = A1Q();
        boolean zA00 = activityA1Q == null ? false : AbstractC137886d4.A00("disable_composer", activityA1Q.getIntent());
        C136916bJ c136916bJ = this.A0L;
        Preconditions.checkNotNull(c136916bJ);
        c136916bJ.A0B = zA00;
        if (zA00) {
            A0N(this, 12, false, false);
            return;
        }
        C180208df c180208df3 = this.A0I;
        ThreadKey threadKey = c180208df3 != null ? c180208df3.A01 : null;
        C136916bJ c136916bJ2 = this.A0L;
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        A03(this);
        if (c136916bJ2.A04(fbUserSession, threadKey)) {
            return;
        }
        this.A0b = messageDraftA00 == null;
        this.A0R = messageDraftA00;
        if (messageDraftA00 == null) {
            ((OneLineComposerView) this.A0B).A0Z.A0P.A02();
            return;
        }
        String str = messageDraftA00.A03;
        boolean zEquals = str.equals(AbstractC93754aD.A0U(this).A01().A00);
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (!zEquals) {
            ImmutableList immutableList = messageDraftA00.A01;
            C137606cY c137606cY = ((OneLineComposerView) interfaceC164957n2).A0l;
            if (c137606cY == null) {
                C18960nH.A0G(AbstractC76793hO.A00(326), "Unable to restore text");
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    ProfileRange profileRange = (ProfileRange) it.next();
                    int i = profileRange.offset;
                    String strSubstring = str.substring(i, profileRange.length + i);
                    c137606cY.A0c.get();
                    String str2 = profileRange.f3531id;
                    Integer numA05 = A05(profileRange.type);
                    int i2 = c137606cY.A01;
                    C24750yX.A0G(strSubstring, 0);
                    C18P.A1I(str2, numA05);
                    SpannableStringBuilder spannableStringBuilderA00 = AbstractC202609jH.A00(numA05, strSubstring, str2, i2);
                    int i3 = profileRange.offset;
                    spannableStringBuilder.replace(i3, profileRange.length + i3, (CharSequence) spannableStringBuilderA00);
                }
                c137606cY.A06.A05(spannableStringBuilder);
            }
            AbstractC93754aD.A0U(this).A03(messageDraftA00.A00);
            this.A0B.DJ6();
            List list = messageDraftA00.A04;
            if (!list.isEmpty()) {
                A1a();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it2);
                    this.A1D.get();
                    if (C183888l0.A00(mediaResourceA0q)) {
                        C136866bE c136866bE = this.A0C;
                        Preconditions.checkNotNull(c136866bE);
                        c136866bE.A00(threadKey, mediaResourceA0q);
                    } else {
                        C18960nH.A0F(__redex_internal_original_name, "cannot create attachment for draft");
                    }
                }
            }
        } else if (((OneLineComposerView) interfaceC164957n2).A0Z.A0P.A02.hasFocus()) {
            return;
        }
        if (AbstractC29281Ij.A0A(str) && messageDraftA00.A04.isEmpty()) {
            return;
        }
        A1h();
    }

    private void A0B() {
        AbstractC48312Ay abstractC48312Ay = (AbstractC48312Ay) (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A0a("montage_composer");
        if (abstractC48312Ay == null || !abstractC48312Ay.A1M()) {
            return;
        }
        abstractC48312Ay.A10();
    }

    private void A0C() {
        int i;
        String str;
        A0R(this, MessageDraftSavingEvent.A03);
        C180208df c180208df = this.A0I;
        if ((c180208df == null && (c180208df = this.A0m) == null) || this.A0w) {
            return;
        }
        if (this.A0b && A0a()) {
            return;
        }
        MessageDraft messageDraftA1Y = A1Y();
        this.A0b = A0a();
        ThreadSummary threadSummary = c180208df.A02;
        if (Objects.equal(threadSummary != null ? threadSummary.A0d : null, messageDraftA1Y)) {
            return;
        }
        C0M4 c0m4 = this.A04;
        if (c0m4 != null) {
            c0m4.get();
            int length = (messageDraftA1Y == null || (str = messageDraftA1Y.A03) == null) ? 0 : str.length();
            C180208df c180208df2 = this.A0I;
            ThreadKey threadKey = c180208df2 != null ? c180208df2.A01 : null;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
            if (c62112rgA0A.isSampled()) {
                if (length == 0) {
                    i = 18;
                } else {
                    i = Integer.MIN_VALUE;
                    if (length > 1) {
                        i = 17;
                    }
                }
                C152787Cp c152787Cp = null;
                if (threadKey != null) {
                    c152787Cp = new C152787Cp();
                    c152787Cp.A07("id", String.valueOf(threadKey.A0w()));
                    c152787Cp.A07("key", threadKey.A0z());
                    c152787Cp.A01(AbstractC202359ip.A00(threadKey, true), "type");
                }
                c62112rgA0A.A5q(C72M.A07, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
                c62112rgA0A.A7h(c152787Cp, "thread");
                if (i != Integer.MIN_VALUE) {
                    c62112rgA0A.A69("stage", Integer.valueOf(i));
                } else {
                    c62112rgA0A.A7f("stage", null);
                }
                c62112rgA0A.A7f("extra", "tap_in_thread");
                c62112rgA0A.Beo();
            }
        }
        C2PX c2px = this.A0l;
        Preconditions.checkNotNull(c2px);
        c2px.A01(messageDraftA1Y, c180208df.A01, threadSummary);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.8dy.<init>(com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView, java.lang.String):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x038c  */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0M4] */
    /* JADX WARN: Type inference failed for: r0v70, types: [X.41t] */
    /* JADX WARN: Type inference failed for: r0v86, types: [X.41t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0D() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C136646ar.A0D():void");
    }

    public static void A0E(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, FbUserSession fbUserSession) {
        abstractC09640Lv.A07("entrypoint", "composer");
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", C27704D0o.A00(fbUserSession));
        c62112rg.Beo();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C0M4 c0m44, C136646ar c136646ar, EBB ebb, C137416cF c137416cF, ThreadKey threadKey, ThreadSummary threadSummary, int i, int i2, int i3) throws Resources.NotFoundException {
        ThreadParticipant threadParticipantA02;
        boolean z;
        Bundle bundle;
        c137416cF.A02 = threadKey;
        C137416cF c137416cF2 = (C137416cF) c0m44.get();
        C24750yX.A0G(ebb, 0);
        c137416cF2.A01 = ebb;
        C137416cF.A00(c137416cF2).A09 = ebb;
        if (Objects.equal(c136646ar.A0R, c136646ar.A1Y())) {
            c136646ar.A0A();
        }
        C136886bG c136886bG = c136646ar.A0k;
        Preconditions.checkNotNull(c136886bG);
        c136886bG.A01 = threadKey;
        c136886bG.A05.A01(c136886bG.A04);
        C136886bG.A00(c136886bG);
        ComposerKeyboardManager composerKeyboardManager = c136646ar.A0A;
        C180208df c180208df = c136646ar.A0I;
        if (c180208df == null) {
            Preconditions.checkNotNull(c180208df);
            throw C0RU.createAndThrow();
        }
        composerKeyboardManager.A03 = c180208df;
        Iterator it = composerKeyboardManager.A0J.values().iterator();
        while (it.hasNext()) {
            ((C7Sm) it.next()).A03.DJT(c180208df);
        }
        Bundle bundle2 = c136646ar.A0g;
        if (bundle2 != null) {
            ComposerKeyboardManager composerKeyboardManager2 = c136646ar.A0A;
            String string = bundle2.getString("id");
            String string2 = bundle2.getString("zero_feature_key");
            if (string != null) {
                if (string2 != null) {
                    composerKeyboardManager2.A08(string, string2);
                } else {
                    ComposerKeyboardManager.A02(composerKeyboardManager2, null, string, null);
                }
            }
            if (composerKeyboardManager2.A02 != null && (bundle = bundle2.getBundle("bundle")) != null) {
                composerKeyboardManager2.A02.A03.CsU(bundle);
            }
            c136646ar.A0g = null;
        }
        c136646ar.A0D();
        if (i == 0 || c136646ar.A0t) {
            if (c136646ar.A0t && threadSummary != null && (threadParticipantA02 = C2P5.A02(threadSummary)) != null && threadParticipantA02.A01() != C2LD.A0L) {
                c136646ar.A0t = false;
            } else if (i3 != 0) {
                UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(threadKey.A02));
                FbUserSession fbUserSession = c136646ar.A00;
                User userA00 = fbUserSession == null ? null : ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKey);
                if (userA00 != null) {
                    boolean z2 = userA00.A2B;
                    boolean z3 = z2 != c136646ar.A0d;
                    c136646ar.A0d = z2;
                    if (z3) {
                        if (i == 0) {
                        }
                    }
                }
            }
            A0O(c136646ar, threadKey, false, false);
        } else {
            c136646ar.A0t = true;
            ((View) c136646ar.A0B).setVisibility(8);
        }
        InterfaceC164957n2 interfaceC164957n2 = c136646ar.A0B;
        if (!c136646ar.A0b()) {
            z = c136646ar.A0J.A03() ? false : true;
        }
        interfaceC164957n2.Czk(z);
        ((C137416cF) c0m44.get()).A04(c136646ar.A00, c136646ar.A0P, threadSummary, false);
        if (c136646ar.A0q != null) {
            ((Handler) c136646ar.A1k.get()).removeCallbacks(c136646ar.A0q);
        }
        c136646ar.A0q = new Runnable() { // from class: X.8eJ
            public static final String __redex_internal_original_name = "ComposeFragment$$ExternalSyntheticLambda3";

            public /* synthetic */ RunnableC180508eJ() {
            }

            /* JADX WARN: Removed duplicated region for block: B:170:0x00eb A[Catch: all -> 0x0176, TryCatch #1 {all -> 0x0176, blocks: (B:143:0x0089, B:145:0x008d, B:165:0x00d7, B:167:0x00df, B:162:0x00ca, B:199:0x0172, B:200:0x0175, B:168:0x00e5, B:170:0x00eb, B:172:0x00fb, B:173:0x0101, B:175:0x0107, B:190:0x0155, B:192:0x015d, B:196:0x0167, B:176:0x010f, B:178:0x0115, B:180:0x011f, B:182:0x0123, B:184:0x0132, B:185:0x0134, B:186:0x014a, B:188:0x0150, B:194:0x0165, B:146:0x0097, B:148:0x009f, B:156:0x00b9, B:157:0x00be, B:149:0x00a4, B:151:0x00aa, B:153:0x00ae, B:154:0x00b3, B:159:0x00c4, B:160:0x00c8), top: B:209:0x0089, inners: #0, #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:175:0x0107 A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #1 {all -> 0x0176, blocks: (B:143:0x0089, B:145:0x008d, B:165:0x00d7, B:167:0x00df, B:162:0x00ca, B:199:0x0172, B:200:0x0175, B:168:0x00e5, B:170:0x00eb, B:172:0x00fb, B:173:0x0101, B:175:0x0107, B:190:0x0155, B:192:0x015d, B:196:0x0167, B:176:0x010f, B:178:0x0115, B:180:0x011f, B:182:0x0123, B:184:0x0132, B:185:0x0134, B:186:0x014a, B:188:0x0150, B:194:0x0165, B:146:0x0097, B:148:0x009f, B:156:0x00b9, B:157:0x00be, B:149:0x00a4, B:151:0x00aa, B:153:0x00ae, B:154:0x00b3, B:159:0x00c4, B:160:0x00c8), top: B:209:0x0089, inners: #0, #2 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j;
                int i4;
                C180208df c180208df2;
                boolean zA00;
                Boolean bool;
                C136646ar c136646ar2 = this.A00;
                C137006bS c137006bS = c136646ar2.A0J;
                C179938d4 c179938d4 = c137006bS.A00;
                if (c179938d4 != null) {
                    C09U c09uA00 = C09T.A00(c179938d4.A00.A00.B1f());
                    while (c09uA00.hasNext()) {
                        String str = (String) c09uA00.next();
                        if (str == null) {
                            C24750yX.A0F(str);
                        }
                        if (AbstractC180488eH.A00(c179938d4, str, c137006bS.A02)) {
                            c179938d4.A00.A00.Ca0(str);
                        }
                    }
                }
                C136996bR c136996bR = c136646ar2.A0E;
                C179938d4 c179938d42 = c136996bR.A01;
                if (c179938d42 != null) {
                    C09U c09uA002 = C09T.A00(c179938d42.A00.A00.B1f());
                    int i5 = 0;
                    while (c09uA002.hasNext()) {
                        String str2 = (String) c09uA002.next();
                        if (i5 >= c136996bR.A00) {
                            break;
                        }
                        if (str2 == null) {
                            C24750yX.A0F(str2);
                        }
                        if (AbstractC180128dW.A00(c179938d42, str2, c136996bR.A06)) {
                            i5++;
                            c179938d42.A00.A00.Ca0(str2);
                        }
                    }
                }
                if (c136646ar2.A0I != null) {
                    C137126bg c137126bg = c136646ar2.A0N;
                    if (c137126bg == null) {
                        Preconditions.checkNotNull(c137126bg);
                        throw C0RU.createAndThrow();
                    }
                    C137116bf c137116bf = c137126bg.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c137116bf.A0r;
                    c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onAfterCoreUiUpdated");
                    try {
                        if (c137116bf.A0T != null) {
                            if (c137116bf.A0T != C1Y5.A03) {
                            }
                            if (C137116bf.A01(c137116bf)) {
                            }
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A02("zero.messenger.messenger.composertooltip.FreeMessengerComposerTooltip");
                        try {
                            try {
                                Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.zero.messenger.plugins.messenger.MessengerMessengerKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i6 = C1Y5.A00;
                                    zA00 = (AbstractC181178fl.A00 != i6 || (bool = AbstractC181178fl.A01) == null) ? AbstractC181178fl.A00(c1ye, atomicInteger, i6) : bool.booleanValue();
                                }
                                if (zA00) {
                                    c137116bf.A0T = C1Y5.A02;
                                } else {
                                    c137116bf.A0T = C1Y5.A03;
                                }
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, -1763805368);
                                }
                                if (c137116bf.A0T != C1Y5.A03) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("zero.messenger.messenger.composertooltip.FreeMessengerComposerTooltip", "onAfterCoreUiUpdated");
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                }
                                if (C137116bf.A01(c137116bf)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.audio.voiceclip.composerlifecycle.VoiceClipComposerLifecycleImplementation", "onAfterCoreUiUpdated");
                                    try {
                                        try {
                                            VoiceClipComposerLifecycleImplementation voiceClipComposerLifecycleImplementation = c137116bf.A00;
                                            if (voiceClipComposerLifecycleImplementation.A01 && (c180208df2 = ((C136696ax) voiceClipComposerLifecycleImplementation.A02).A00.A0I) != null && c180208df2.A01 != null) {
                                                voiceClipComposerLifecycleImplementation.A01 = false;
                                                EBB ebb2 = voiceClipComposerLifecycleImplementation.A03;
                                                String str3 = voiceClipComposerLifecycleImplementation.A00;
                                                Integer num = C24750yX.areEqual(str3, "rtc_audio") ? C0RG.A00 : C24750yX.areEqual(str3, "rtc_audio") ? C0RG.A01 : null;
                                                OneLineComposerView oneLineComposerView = (OneLineComposerView) ((C136726b0) ebb2).A00.A1X.A00.A0B;
                                                oneLineComposerView.A0z = false;
                                                oneLineComposerView.A0q = num;
                                                OneLineComposerView.A0A(oneLineComposerView.A1P, oneLineComposerView);
                                            }
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, 820237276);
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
                                        i4 = 820237276;
                                    }
                                }
                                return;
                            } catch (Exception e2) {
                                c137116bf.A0T = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i4 = -1763805368;
                        }
                        C0CT.A00(j, i4);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }
            }
        };
        ((Handler) c136646ar.A1k.get()).post(c136646ar.A0q);
        boolean z4 = threadSummary != null;
        C138636eT c138636eT = (C138636eT) c0m43.get();
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = c136646ar.A0K;
        C24750yX.A0G(composerInitParamsSpec$ComposerLaunchSource, 1);
        C273418w.A0C(c138636eT.A01).markerEnd(z4 ? 5505241 : 5505242, i2 + AbstractC93734aB.A03(composerInitParamsSpec$ComposerLaunchSource.name()), (short) 2);
        AbstractC93734aB.A0f(c0m42).A0S(i2, z4 ? "composer_update_thread_end" : "composer_update_thread_no_thread_summary_end");
        synchronized (c0m4.get()) {
        }
        C25W.A01(null, new ComposerOnCreateLayoutEnd(i2));
    }

    public static void A0G(C5QV c5qv, C136646ar c136646ar, String str, List list) {
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        c136646ar.A0H(c5qv, null, null, immutableMap, immutableMap, str, list);
    }

    private void A0H(C5QV c5qv, InterfaceC36273HLz interfaceC36273HLz, MessageRepliedTo messageRepliedTo, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, List list) {
        ThreadKey threadKey;
        String str2;
        int size;
        ImmutableList immutableList;
        Message message;
        C32703FYz c32703FYz = (C32703FYz) this.A1m.get();
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        Context context = getContext();
        C180208df c180208df = this.A0I;
        ThreadKey threadKey2 = c180208df != null ? c180208df.A01 : null;
        Capabilities capabilities = c180208df == null ? AbstractC137616cZ.A00 : c180208df.A04;
        C137276c1 c137276c1 = ((OneLineComposerView) this.A0B).A0e;
        String str3 = (c137276c1 == null || (message = c137276c1.A01) == null) ? null : message.A1f;
        ComposerAppAttribution composerAppAttribution = this.A0T;
        int i = this.A0e;
        EBB ebb = this.A1a;
        boolean zA1W = C18O.A1W(this.A0K, ComposerInitParamsSpec$ComposerLaunchSource.A05);
        ThreadSummary threadSummary = c180208df != null ? c180208df.A02 : null;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        C24750yX.A0G(list, 2);
        C18P.A1K(immutableMap, immutableMap2);
        C24750yX.A0G(capabilities, 7);
        C24750yX.A0G(ebb, 11);
        C1CO.A08();
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) C273418w.A0D(c32703FYz.A02)).markerStart(5512262);
        C03G c03g = new C03G();
        c03g.element = C51X.A00(c32703FYz.A03);
        if (zA1W) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                if (str == null) {
                    C24750yX.A0G(mediaResourceA0q, 0);
                    str2 = "composer_keyboard";
                    switch (mediaResourceA0q.A0R.ordinal()) {
                        case 0:
                        case 10:
                            str2 = "image";
                            break;
                        case 1:
                            str2 = "video";
                            break;
                        case 2:
                            str2 = "audio";
                            break;
                        case 3:
                            str2 = "file";
                            break;
                        case 13:
                            str2 = "gif";
                            break;
                    }
                } else {
                    str2 = str;
                }
                long jLongValue = 0;
                long j = threadSummary != null ? threadSummary.A06 : 0L;
                String str4 = (String) c03g.element;
                if (str4 != null) {
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(c32703FYz.A02);
                    String string = c5qv.toString();
                    boolean zA00 = AbstractC31971Xk.A00(context);
                    if (threadSummary == null || (immutableList = threadSummary.A1B) == null) {
                        size = 0;
                        if (threadSummary != null) {
                        }
                        messagingPerformanceLogger.A0c(threadKey2, str4, str2, string, size, list.size(), j, jLongValue, mediaResourceA0q.A07, zA00);
                    } else {
                        size = immutableList.size();
                    }
                    Long l = threadSummary.A1Y;
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                    messagingPerformanceLogger.A0c(threadKey2, str4, str2, string, size, list.size(), j, jLongValue, mediaResourceA0q.A07, zA00);
                }
            }
        }
        AbstractC42681u7.A02(null, C18O.A1Y((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : Boolean.valueOf(threadKey.A1F()), zA0Q) ? AbstractC43031uk.A05(false) : AbstractC43031uk.A01(), new MediaSender$sendMediaMessage$2(context, fbUserSession, c5qv, c5qv, interfaceC36273HLz, c32703FYz, ebb, messageRepliedTo, threadKey2, threadSummary, composerAppAttribution, capabilities, immutableMap, immutableMap2, str3, str, list, null, c03g, i, zA1W), AbstractC93754aD.A10(), 2);
    }

    public static void A0I(C136646ar c136646ar) {
        C7n9 c7n9 = c136646ar.A0G;
        if (c7n9 != null) {
            ComposerKeyboardManager composerKeyboardManager = c136646ar.A0A;
            if (composerKeyboardManager.A07 == null && composerKeyboardManager.A02 == null) {
                C84553wO c84553wO = c136646ar.A02;
                if (c84553wO == null) {
                    Preconditions.checkNotNull(c84553wO);
                    throw C0RU.createAndThrow();
                }
                if (c84553wO.A04) {
                    return;
                }
                c7n9.CB1();
                C137126bg c137126bg = c136646ar.A0N;
                if (c137126bg != null) {
                    C137116bf c137116bf = c137126bg.A00.A00;
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = c137116bf.A0r;
                    c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onComposerKeyboardClosed");
                    c1ye.A00();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00e5 A[PHI: r1
      0x00e5: PHI (r1v3 java.util.ArrayList) = (r1v2 java.util.ArrayList), (r1v7 java.util.ArrayList) binds: [B:135:0x00b5, B:146:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0J(C136646ar c136646ar) {
        boolean z;
        boolean z2;
        C02M.A05("ComposeFragment.onSendClicked", -15508565);
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            OneLineComposerView oneLineComposerView = (OneLineComposerView) c136646ar.A0B;
            boolean z3 = oneLineComposerView.A16;
            Iterator it = oneLineComposerView.A0w.iterator();
            while (it.hasNext()) {
                C5VS c5vsA01 = C5VS.A01(AbstractC93734aB.A0q(it));
                c5vsA01.A0Q = z3 ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
                arrayListA0t.add(AbstractC93734aB.A0p(c5vsA01));
            }
            if (arrayListA0t.isEmpty() || c136646ar.A20() || c136646ar.A00 == null) {
                z = false;
            } else {
                c136646ar.A1f.get();
                FbUserSession fbUserSession = c136646ar.A00;
                C180208df c180208df = c136646ar.A0I;
                ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
                C24750yX.A0G(fbUserSession, 0);
                if (threadKey != null && (threadKey.A16() || (threadKey.A1R() && C18N.A1X(C1CO.A08(), 36324226344441257L)))) {
                    ImmutableList immutableListAyw = c136646ar.A0B.Ayw();
                    Preconditions.checkNotNull(immutableListAyw);
                    Iterator<E> it2 = immutableListAyw.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = A05(((ProfileRange) it2.next()).type).intValue();
                        if (iIntValue == 5 || iIntValue == 6 || iIntValue == 7 || iIntValue == 10) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            if (z) {
                Iterator it3 = arrayListA0t.iterator();
                while (it3.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it3);
                    C24750yX.A0G(mediaResourceA0q, 0);
                    if (mediaResourceA0q.A0R != C5VO.A0G || mediaResourceA0q.A03()) {
                        arrayListA0t3.add(mediaResourceA0q);
                    } else {
                        arrayListA0t2.add(mediaResourceA0q);
                    }
                }
                arrayListA0t = arrayListA0t3;
                z2 = arrayListA0t2.isEmpty() ? false : true;
            }
            String strA0e = C18O.A0e();
            ImmutableMap.Builder builderA0O = C18O.A0O();
            builderA0O.put(C18M.A00(479), "true");
            builderA0O.put(ECE.A00(577), strA0e);
            ImmutableMap immutableMapBuild = builderA0O.build();
            if (z2) {
                c136646ar.A0H(C5QV.A09, new C35047Gje(c136646ar, c136646ar.A0B.Ayw(), immutableMapBuild, A07(c136646ar)), null, immutableMapBuild, RegularImmutableMap.A03, null, arrayListA0t2);
            }
            if (!arrayListA0t.isEmpty()) {
                C5QV c5qv = C5QV.A09;
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                c136646ar.A0H(c5qv, null, null, immutableMap, immutableMap, null, arrayListA0t);
            }
            if (z2) {
                c136646ar.A1b();
            } else if (!c136646ar.A20()) {
                A0X(c136646ar, null, RegularImmutableMap.A03, null, AnonymousClass001.A0t());
            }
            c136646ar.A0B.CxV(C0RG.A0C);
            C02M.A00(-990260876);
        } catch (Throwable th) {
            C02M.A00(-2013696347);
            throw th;
        }
    }

    public static void A0K(C136646ar c136646ar) {
        ((View) c136646ar.A0B).setVisibility(0);
        c136646ar.A0W.A03();
        C7n9 c7n9 = c136646ar.A0G;
        if (c7n9 != null) {
            c7n9.CIx();
        }
        c136646ar.A0B.DJ6();
    }

    public static void A0L(final C136646ar c136646ar) {
        c136646ar.A0c = true;
        AbstractC93734aB.A0I(c136646ar.A1k).postDelayed(new Runnable() { // from class: X.4XZ
            public static final String __redex_internal_original_name = "ComposeFragment$$ExternalSyntheticLambda6";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0c = false;
            }
        }, 1000L);
    }

    public static void A0M(C136646ar c136646ar) {
        String string;
        c136646ar.A1M.get();
        FbUserSession fbUserSession = c136646ar.A00;
        Preconditions.checkNotNull(fbUserSession);
        C180208df c180208df = c136646ar.A0I;
        ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1050)), 16);
        if (C0JZ.A00(c56332fO)) {
            if (threadKey == null || (string = Long.valueOf(threadKey.A02).toString()) == null) {
                string = "";
            }
            c56332fO.A0C("page_id", string);
            c56332fO.Beo();
        }
        A0N(c136646ar, 9, false, true);
    }

    public static void A0N(C136646ar c136646ar, int i, boolean z, boolean z2) {
        C84553wO c84553wO = c136646ar.A02;
        Preconditions.checkNotNull(c84553wO);
        if (c84553wO.A04 && c136646ar.mView != null) {
            AbstractC93764aE.A0p(c136646ar, c136646ar.A1C);
            c136646ar.A1f();
        } else if (c136646ar.A0A.A02 != null) {
            c136646ar.A1d();
        }
        if (!z2) {
            A0K(c136646ar);
            return;
        }
        ((View) c136646ar.A0B).setVisibility(8);
        c136646ar.A0W.A04();
        C136916bJ c136916bJ = c136646ar.A0L;
        Preconditions.checkNotNull(c136916bJ);
        FbUserSession fbUserSession = c136646ar.A00;
        Preconditions.checkNotNull(fbUserSession);
        C180208df c180208df = c136646ar.A0I;
        c136916bJ.A03(fbUserSession, c180208df != null ? c180208df.A01 : null, i, z);
        c136646ar.A0L.A05 = new C152547Bn(c136646ar);
        C7n9 c7n9 = c136646ar.A0G;
        if (c7n9 != null) {
            c7n9.CIx();
        }
    }

    public static void A0O(final C136646ar c136646ar, ThreadKey threadKey, final boolean z, final boolean z2) {
        C136916bJ c136916bJ = c136646ar.A0L;
        if (c136916bJ != null) {
            FbUserSession fbUserSession = c136646ar.A00;
            if (fbUserSession != null) {
                A03(c136646ar);
                if (!c136916bJ.A05(fbUserSession, threadKey)) {
                    A0K(c136646ar);
                    return;
                } else {
                    ((C866941r) C1C7.A02(c136646ar.getContext(), c136646ar.A00, 82269)).A01(String.valueOf(threadKey.A0w()), new Function1() { // from class: X.Aqc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            C136646ar c136646ar2 = this.A00;
                            boolean z3 = z2;
                            boolean z4 = z;
                            List list = (List) obj;
                            if (list == null || list.isEmpty()) {
                                C136646ar.A0N(c136646ar2, 12, z4, AnonymousClass001.A1N(z3 ? 1 : 0));
                                return null;
                            }
                            C136646ar.A0K(c136646ar2);
                            return null;
                        }
                    });
                    return;
                }
            }
            Preconditions.checkNotNull(fbUserSession);
        } else {
            Preconditions.checkNotNull(c136916bJ);
        }
        throw C0RU.createAndThrow();
    }

    public static void A0P(C136646ar c136646ar, C6HV c6hv, MontageComposerFragmentParams.Builder builder) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("param_key_entry_point", c6hv);
        bundleA0G.putParcelable("param_key_camera_params_builder", builder);
        C0M4 c0m4 = c136646ar.A19;
        C40691qE c40691qEA0t = AbstractC93734aB.A0t(c0m4);
        String strA00 = C18M.A00(23);
        boolean zA05 = c40691qEA0t.A05(strA00);
        String strA002 = C18M.A00(191);
        String strA003 = strA002;
        if (zA05) {
            strA003 = strA00;
        }
        AB7 ab7 = new AB7(c136646ar, strA003);
        if (AbstractC93734aB.A0t(c0m4).A05(C18M.A00(49))) {
            if ((AbstractC93734aB.A0t(c0m4).A05(strA00) && AbstractC93734aB.A0t(c0m4).A06(strA00)) || AbstractC93734aB.A0t(c0m4).A06(strA002)) {
                ((C41719JmP) c136646ar.A1s.get()).A00(c136646ar.getContext(), ab7, bundleA0G, strA003);
                return;
            } else {
                ab7.BxF(bundleA0G);
                return;
            }
        }
        C137946dB c137946dBA04 = A04(c136646ar);
        ThreadKey threadKeyA0W = AbstractC93754aD.A0W(c136646ar);
        if (!strA003.equals(strA00)) {
            strA003 = C18M.A00(35);
        }
        c137946dBA04.A02(c136646ar.mFragmentManager, ab7, threadKeyA0W, bundleA0G, strA003);
        c136646ar.A0X = C0RG.A0u;
        c136646ar.A07 = ab7;
    }

    public static void A0Q(C136646ar c136646ar, C6HV c6hv, MontageComposerFragmentParams.Builder builder) {
        C7n9 c7n9;
        if (A0e(c136646ar) || (c7n9 = c136646ar.A0G) == null) {
            return;
        }
        c7n9.Cfr(c6hv, builder);
        c136646ar.A0A.A05();
    }

    public static void A0R(C136646ar c136646ar, ComposerEvent composerEvent) {
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c136646ar.A1G.get())).Ac4(36321816867850413L)) {
            c136646ar.A1Z().ARf(composerEvent);
        }
    }

    public static void A0X(C136646ar c136646ar, ImmutableList immutableList, ImmutableMap immutableMap, String str, List list) {
        C152787Cp c152787Cp;
        ThreadKey threadKey;
        ImmutableList immutableListAyw = immutableList;
        String strA07 = str;
        C02M.A05("ComposeFragment.sendTextMessage", 193814919);
        try {
            A0R(c136646ar, new C74n(null, null, null, null, AnonymousClass001.A0x(), AwakeTimeSinceBootClock.INSTANCE.nowNanos()));
            String strA01 = C51X.A01(c136646ar);
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = c136646ar.A0K;
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource2 = ComposerInitParamsSpec$ComposerLaunchSource.A05;
            if (composerInitParamsSpec$ComposerLaunchSource == composerInitParamsSpec$ComposerLaunchSource2) {
                C180208df c180208df = c136646ar.A0I;
                if (c180208df != null) {
                    threadKey = c180208df.A01;
                    if (threadKey != null) {
                        UserKey userKeyA0P = AbstractC93744aC.A0P(threadKey.A02);
                        C0M4 c0m4 = c136646ar.A1p;
                        ((C46M) c0m4.get()).BcN(userKeyA0P);
                        ((C46M) c0m4.get()).AvK(userKeyA0P);
                    }
                } else {
                    threadKey = null;
                }
                ((MessagingPerformanceLogger) c136646ar.A1E.get()).A0d(threadKey, strA01, "text", C5QV.A0T.toString(), A01(c136646ar), A02(c136646ar), A06(c136646ar).longValue(), AbstractC93744aC.A1S(c136646ar));
            }
            if (str == null) {
                strA07 = A07(c136646ar);
            }
            if (immutableListAyw == null) {
                immutableListAyw = c136646ar.A0B.Ayw();
            }
            C136866bE c136866bE = c136646ar.A0C;
            Preconditions.checkNotNull(c136866bE);
            ImmutableList immutableListA0d = C18N.A0d(c136866bE.A01);
            C180208df c180208df2 = c136646ar.A0I;
            ThreadKey threadKey2 = c180208df2 != null ? c180208df2.A01 : null;
            long jA02 = A02(c136646ar);
            A6P a6p = (A6P) c136646ar.A1L.get();
            FbUserSession fbUserSession = c136646ar.A00;
            Preconditions.checkNotNull(fbUserSession);
            Message messageA0F = a6p.A0F(fbUserSession, null, threadKey2, c136646ar.A0T, immutableListAyw, strA01, strA07, list, immutableListA0d, immutableMap, jA02);
            C5QV c5qv = C5QV.A0T;
            c136646ar.A1n(c5qv, messageA0F);
            if (c136646ar.A0K == composerInitParamsSpec$ComposerLaunchSource2) {
                MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(c136646ar.A1E);
                String string = c5qv.toString();
                C180208df c180208df3 = c136646ar.A0I;
                messagingPerformanceLoggerA0f.A0b(c180208df3 != null ? c180208df3.A01 : null, strA01, "text", string);
                C0M4 c0m42 = c136646ar.A04;
                if (c0m42 != null) {
                    c0m42.get();
                    C180208df c180208df4 = c136646ar.A0I;
                    ThreadKey threadKey3 = c180208df4 != null ? c180208df4.A01 : null;
                    C1NF c1nf = (C1NF) AbstractC93754aD.A0K();
                    C1OD c1od = C1OD.A02;
                    C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "ls_1lc_feature_open");
                    if (c62112rgA00.isSampled()) {
                        if (threadKey3 != null) {
                            c152787Cp = new C152787Cp();
                            AbstractC93764aE.A0s(c152787Cp, threadKey3, C18O.A0g(threadKey3));
                            c152787Cp.A01(AbstractC202359ip.A00(threadKey3, true), "type");
                        } else {
                            c152787Cp = null;
                        }
                        AbstractC93754aD.A18(C72M.A0D, c152787Cp, c62112rgA00);
                        c62112rgA00.A7f("extra", "tap_in_thread");
                        AbstractC93734aB.A1M(c62112rgA00, null);
                        c62112rgA00.Beo();
                    }
                    C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, AbstractC93754aD.A0K(), "message_send_click");
                    if (c62112rgA0K.isSampled()) {
                        AnonymousClass817 anonymousClass817 = new AnonymousClass817();
                        anonymousClass817.A07("entry_point", "tap_in_thread");
                        c62112rgA0K.A7h(anonymousClass817, "message_send_source");
                        c62112rgA0K.Beo();
                    }
                }
            }
            A0L(c136646ar);
            C02M.A00(1237473398);
        } catch (Throwable th) {
            C02M.A00(405089921);
            throw th;
        }
    }

    public static void A0Y(C136646ar c136646ar, String str, boolean z) {
        if (!z) {
            C866241k c866241kA0U = AbstractC93754aD.A0U(c136646ar);
            Preconditions.checkNotNull(str);
            c866241kA0U.A05(str);
            AbstractC93754aD.A0U(c136646ar).A03(str.length());
            c136646ar.A0C();
            return;
        }
        String strA01 = C51X.A01(c136646ar);
        A6P a6p = (A6P) c136646ar.A1L.get();
        FbUserSession fbUserSession = c136646ar.A00;
        Preconditions.checkNotNull(fbUserSession);
        c136646ar.A1n(C5QV.A02, a6p.A0K(fbUserSession, AbstractC93754aD.A0W(c136646ar), strA01, str));
    }

    private void A0Z(Message message) {
        String str;
        Preconditions.checkNotNull(message);
        ImmutableList immutableListA01 = C4IA.A01(message);
        Preconditions.checkNotNull(immutableListA01);
        Preconditions.checkState(!immutableListA01.isEmpty());
        MediaResource mediaResource = (MediaResource) C18N.A0p(immutableListA01);
        C5QV c5qv = C5QV.A0L;
        ImmutableMap immutableMap = message.A1B;
        ImmutableMap immutableMap2 = message.A1C;
        MessageRepliedTo messageRepliedTo = message.A0G;
        switch (mediaResource.A0R.ordinal()) {
            case 0:
            case 8:
            case 10:
                str = "image";
                break;
            case 1:
            case 9:
                str = "video";
                break;
            case 13:
                str = "sticker";
                break;
            default:
                throw AnonymousClass001.A0P("Unknown media resource type being sent from Camera");
        }
        A0H(c5qv, null, messageRepliedTo, immutableMap, immutableMap2, str, ImmutableList.m411of((Object) mediaResource));
    }

    private boolean A0a() {
        if (!((OneLineComposerView) this.A0B).A0Z.A0P.A09()) {
            return false;
        }
        C136866bE c136866bE = this.A0C;
        Preconditions.checkNotNull(c136866bE);
        return c136866bE.A01.isEmpty();
    }

    private boolean A0b() {
        C180208df c180208df;
        ThreadKey threadKey;
        if (this.A0v) {
            return true;
        }
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() && ((c180208df = this.A0I) == null || (threadKey = c180208df.A01) == null || !threadKey.A1J())) {
            return true;
        }
        C34331dm c34331dm = (C34331dm) this.A1d.get();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return !c34331dm.A03(fbUserSession, 57);
        }
        Preconditions.checkNotNull(fbUserSession);
        throw C0RU.createAndThrow();
    }

    public static boolean A0c(Fragment fragment) {
        Fragment fragment2 = fragment.mParentFragment;
        boolean zIsHidden = fragment.isHidden();
        return fragment2 != null ? zIsHidden || A0c(fragment2) : zIsHidden;
    }

    public static boolean A0d(C136646ar c136646ar) {
        C7Sm c7Sm = c136646ar.A0A.A02;
        return (c7Sm == null || !Objects.equal("voice_clip", c7Sm.A07)) && !A0c(c136646ar);
    }

    public static boolean A0e(C136646ar c136646ar) {
        if (!c136646ar.isAdded()) {
            return true;
        }
        C180208df c180208df = c136646ar.A0I;
        ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
        C136906bI c136906bI = c136646ar.A0j;
        Preconditions.checkNotNull(c136906bI);
        Preconditions.checkNotNull(c136646ar.A00);
        User userA03 = A03(c136646ar);
        C180208df c180208df2 = c136646ar.A0I;
        ThreadSummary threadSummary = c180208df2 != null ? c180208df2.A02 : null;
        C0X0 childFragmentManager = c136646ar.getChildFragmentManager();
        if (ThreadKey.A0v(threadKey)) {
            return false;
        }
        return c136906bI.A01(childFragmentManager, threadKey, threadSummary, userA03);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C136866bE c136866bE = this.A0C;
        if (c136866bE != null) {
            c136866bE.A00 = new InterfaceC162347ia() { // from class: X.6c0
                public /* synthetic */ C6c0() {
                }

                @Override // p000X.InterfaceC162347ia
                public final void Bpq() {
                    this.A00.A0B.DJ6();
                }
            };
        } else {
            Preconditions.checkNotNull(c136866bE);
            throw C0RU.createAndThrow();
        }
    }

    public int A1X() {
        int i = ((OneLineComposerView) this.A0B).A05;
        C137416cF c137416cF = (C137416cF) this.A14.get();
        C43961wV c43961wV = c137416cF.A04;
        return i + ((c43961wV == null || !c43961wV.A06()) ? 0 : C137416cF.A00(c137416cF).A01);
    }

    public MessageDraft A1Y() {
        if (A0a()) {
            return null;
        }
        int selectionStart = AbstractC93754aD.A0U(this).A02.getSelectionStart();
        String str = AbstractC93754aD.A0U(this).A01().A00;
        ImmutableList immutableListAyw = this.A0B.Ayw();
        C136866bE c136866bE = this.A0C;
        Preconditions.checkNotNull(c136866bE);
        return new MessageDraft(immutableListAyw, str, C18N.A0d(c136866bE.A01), selectionStart, System.currentTimeMillis());
    }

    public C4H5 A1Z() {
        AbstractC90674Kz abstractC90674Kz = this.A0y;
        C24750yX.A0G(abstractC90674Kz, 1);
        return (C4H5) abstractC90674Kz.A00(67384);
    }

    public void A1a() {
        C02M.A05("ComposeFragment.clearAttachments", 1357073422);
        try {
            C136866bE c136866bE = this.A0C;
            if (c136866bE == null) {
                Preconditions.checkNotNull(c136866bE);
                throw C0RU.createAndThrow();
            }
            c136866bE.A01.clear();
            c136866bE.A00.Bpq();
            C02M.A00(-741184866);
        } catch (Throwable th) {
            C02M.A00(-802671);
            throw th;
        }
    }

    public void A1b() {
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 != null) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n2;
            oneLineComposerView.A0Z.A0P.A02();
            C137276c1 c137276c1 = oneLineComposerView.A0e;
            if (c137276c1 != null) {
                c137276c1.A01();
            }
            C137556cT c137556cT = oneLineComposerView.A0k;
            if (c137556cT != null) {
                c137556cT.A01();
            }
            this.A0B.DJ6();
        }
    }

    public void A1c() {
        int i;
        C02M.A05("CloseComposers", 1187612587);
        try {
            ComposerKeyboardManager composerKeyboardManager = this.A0A;
            if (composerKeyboardManager == null) {
                this.A0s = true;
                i = -503446820;
            } else {
                if (composerKeyboardManager.A02 != null) {
                    composerKeyboardManager.A05();
                }
                C84553wO c84553wO = this.A02;
                if (c84553wO == null) {
                    Preconditions.checkNotNull(c84553wO);
                    throw C0RU.createAndThrow();
                }
                if (c84553wO.A04 && this.mView != null) {
                    ((InputMethodManager) this.A1C.get()).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
                }
                this.A0s = false;
                i = -581762615;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1117707675);
            throw th;
        }
    }

    public void A1d() {
        this.A0A.A05();
        A1e();
    }

    public void A1e() {
        if (this.mView != null) {
            AbstractC93764aE.A0p(this, this.A1C);
            A1f();
        }
    }

    public void A1f() {
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 != null) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n2;
            oneLineComposerView.A1A = false;
            oneLineComposerView.A19 = false;
            C0M4 c0m4 = this.A06;
            if (c0m4 != null) {
                C137416cF c137416cFA0J = AbstractC93744aC.A0J(this);
                FbUserSession fbUserSession = this.A00;
                Preconditions.checkNotNull(fbUserSession);
                C96Q c96q = (C96Q) c0m4.get();
                InterfaceC187048r6 interfaceC187048r6 = this.A0P;
                C180208df c180208df = this.A0I;
                c137416cFA0J.A03(fbUserSession, interfaceC187048r6, c180208df != null ? c180208df.A02 : null, c96q);
            }
        }
    }

    public void A1g() {
        if (A0d(this)) {
            AbstractC93754aD.A0U(this).A02.performAccessibilityAction(64, null);
            C84553wO c84553wO = this.A02;
            Preconditions.checkNotNull(c84553wO);
            if (c84553wO.A04 || this.A0A.A02 != null) {
                return;
            }
            AbstractC93754aD.A0U(this).A02.performAccessibilityAction(16, null);
        }
    }

    @NeverInline
    public void A1h() {
        if (A0d(this)) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
            if (oneLineComposerView.A0r != C0RG.A0j) {
                OneLineComposerView.A0C(oneLineComposerView);
            }
        }
    }

    public void A1i() {
        if (this.A0q != null) {
            AbstractC93734aB.A0I(this.A1k).removeCallbacks(this.A0q);
            this.A0q = null;
        }
        A0C();
        C136886bG c136886bG = this.A0k;
        Preconditions.checkNotNull(c136886bG);
        if (c136886bG.A02) {
            c136886bG.A02 = false;
            c136886bG.A01 = null;
            C28291Dn c28291Dn = c136886bG.A05;
            c28291Dn.A01(c136886bG.A03);
            c28291Dn.A01(c136886bG.A04);
        }
        ((C136936bL) this.A1h.get()).A00();
        ((C136956bN) this.A1e.get()).A00();
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        oneLineComposerView.AOi();
        AnonymousClass423 anonymousClass423 = oneLineComposerView.A0j;
        FbFrameLayout fbFrameLayout = anonymousClass423.A04;
        fbFrameLayout.removeAllViews();
        fbFrameLayout.setVisibility(8);
        anonymousClass423.A00 = null;
        anonymousClass423.A02.removeCallbacksAndMessages(null);
        if (oneLineComposerView.A0Z.A0P.A09() && oneLineComposerView.A0r != C0RG.A1G) {
            oneLineComposerView.A0b.A02(C0RG.A00);
        }
        oneLineComposerView.A1A = false;
        C136916bJ c136916bJ = this.A0L;
        Preconditions.checkNotNull(c136916bJ);
        c136916bJ.A0A.clear();
        c136916bJ.A09 = null;
        this.A0A.A09(false);
        A0B();
        AbstractC93734aB.A0I(this.A1k).removeCallbacksAndMessages(null);
        this.A0c = false;
        this.A0d = false;
        this.A0t = false;
        ((C138636eT) this.A16.get()).A01();
    }

    public void A1j() {
        if (!A0c(this)) {
            C136886bG c136886bG = this.A0k;
            Preconditions.checkNotNull(c136886bG);
            if (!c136886bG.A02) {
                c136886bG.A02 = true;
                c136886bG.A05.A01.A01(c136886bG.A03, C136886bG.A06);
                C136886bG.A00(c136886bG);
            }
            ((C136936bL) this.A1h.get()).A00();
            C136956bN c136956bN = (C136956bN) this.A1e.get();
            Preconditions.checkNotNull(this.A00);
            c136956bN.A01();
            this.A0A.A09(true);
        }
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 != null) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n2;
            oneLineComposerView.DJ6();
            C137606cY c137606cY = oneLineComposerView.A0l;
            if (c137606cY != null) {
                C1C7.A04(c137606cY.A04, 67886);
            }
        }
        if (!Objects.equal(this.A0R, A1Y())) {
            A0A();
        }
        if (this.A0W.A06()) {
            return;
        }
        C180208df c180208df = this.A0I;
        ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
        A03(this);
        C136916bJ c136916bJ = this.A0L;
        Preconditions.checkNotNull(c136916bJ);
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        if (threadKey != null && c136916bJ.A05(fbUserSession, threadKey)) {
            c136916bJ.A03(fbUserSession, threadKey, 12, false);
        }
        C136916bJ c136916bJ2 = this.A0L;
        FbUserSession fbUserSession2 = this.A00;
        Preconditions.checkNotNull(fbUserSession2);
        if (c136916bJ2.A04(fbUserSession2, threadKey)) {
            A0O(this, threadKey, false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0066 A[Catch: all -> 0x0105, TRY_LEAVE, TryCatch #1 {all -> 0x0105, blocks: (B:63:0x0025, B:65:0x002b, B:73:0x0052, B:75:0x005a, B:70:0x0049, B:86:0x0088, B:87:0x008e, B:76:0x0060, B:78:0x0066, B:80:0x0079, B:84:0x0080, B:66:0x0034, B:68:0x0047, B:79:0x006f, B:82:0x007e), top: B:106:0x0025, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1k() throws Resources.NotFoundException {
        C137276c1 c137276c1;
        C137556cT c137556cT;
        boolean z;
        long j;
        boolean zA0F;
        if (this.A0B == null) {
            this.A0u = true;
            return;
        }
        A0C();
        C137126bg c137126bg = this.A0N;
        Preconditions.checkNotNull(c137126bg);
        C137116bf c137116bf = c137126bg.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c137116bf.A0r;
        c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onClearThread");
        try {
            if (!C137116bf.A0D(c137116bf)) {
                if (C137116bf.A0C(c137116bf)) {
                }
                c1ye.A00();
                this.A0I = null;
                this.A0R = null;
                C137006bS c137006bS = this.A0J;
                c137006bS.A01 = null;
                c137006bS.A02.clear();
                c137006bS.A00 = null;
                C136996bR c136996bR = this.A0E;
                FbUserSession fbUserSession = this.A00;
                AnonymousClass066.A00(fbUserSession);
                c136996bR.A01(fbUserSession, null, null, A0b());
                C137016bT c137016bT = this.A0D;
                c137016bT.A00 = null;
                c137016bT.A01.clear();
                this.A0B.BSG();
                A0D();
                OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
                oneLineComposerView.A0Z.A0P.A02();
                c137276c1 = oneLineComposerView.A0e;
                if (c137276c1 != null) {
                }
                c137556cT = oneLineComposerView.A0k;
                if (c137556cT != null) {
                }
                A1a();
                this.A0u = false;
                InterfaceC164957n2 interfaceC164957n2 = this.A0B;
                if (A0b()) {
                }
                interfaceC164957n2.Czk(z);
                ((C137416cF) this.A14.get()).A02();
                this.A1y.A02();
                return;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.presence.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation", "onClearThread");
            try {
                try {
                    TypingIndicatorComposerLifecycleImplementation typingIndicatorComposerLifecycleImplementation = c137116bf.A0I;
                    C180228di c180228di = (C180228di) typingIndicatorComposerLifecycleImplementation.A03.getValue();
                    C180228di.A00(typingIndicatorComposerLifecycleImplementation.A02, c180228di);
                    c180228di.A00 = null;
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                    if (C137116bf.A0C(c137116bf)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.spam.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher", "onClearThread");
                        try {
                            try {
                                c137116bf.A0H.A00.BSc("business_inbox_spam_instruction");
                                C18P.A18(c1ye);
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    c1ye.A00();
                    this.A0I = null;
                    this.A0R = null;
                    C137006bS c137006bS2 = this.A0J;
                    c137006bS2.A01 = null;
                    c137006bS2.A02.clear();
                    c137006bS2.A00 = null;
                    C136996bR c136996bR2 = this.A0E;
                    FbUserSession fbUserSession2 = this.A00;
                    AnonymousClass066.A00(fbUserSession2);
                    c136996bR2.A01(fbUserSession2, null, null, A0b());
                    C137016bT c137016bT2 = this.A0D;
                    c137016bT2.A00 = null;
                    c137016bT2.A01.clear();
                    this.A0B.BSG();
                    A0D();
                    OneLineComposerView oneLineComposerView2 = (OneLineComposerView) this.A0B;
                    oneLineComposerView2.A0Z.A0P.A02();
                    c137276c1 = oneLineComposerView2.A0e;
                    if (c137276c1 != null) {
                        c137276c1.A01();
                    }
                    c137556cT = oneLineComposerView2.A0k;
                    if (c137556cT != null) {
                        c137556cT.A01();
                    }
                    A1a();
                    this.A0u = false;
                    InterfaceC164957n2 interfaceC164957n22 = this.A0B;
                    if (A0b()) {
                        z = this.A0J.A03() ? false : true;
                    }
                    interfaceC164957n22.Czk(z);
                    ((C137416cF) this.A14.get()).A02();
                    this.A1y.A02();
                    return;
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
            C0CT.A00(j, 820237276);
            throw th;
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    public void A1l(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
        A0Z(message);
        ThreadKey threadKeyA0W = AbstractC93754aD.A0W(this);
        Preconditions.checkNotNull(threadKeyA0W);
        HashMap mapA03 = GR0.A03(bundle);
        mapA03.put("sent_to_montage", Boolean.toString(false));
        mapA03.put("recipient_ids", C18O.A0g(threadKeyA0W));
        ((C1079354x) this.A1H.get()).A03(message, navigationTrigger, mapA03);
    }

    public void A1m(C2ON c2on, List list) {
        if (!A0d(this) || ((C1YA) this.A1l.get()).A00()) {
            return;
        }
        OneLineComposerView.A09(c2on, (OneLineComposerView) this.A0B, list, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:1028:0x04eb A[Catch: all -> 0x0f3b, TryCatch #20 {all -> 0x0f3b, blocks: (B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc), top: B:1510:0x049c, outer: #31, inners: #3, #38, #40 }] */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x04ef A[Catch: all -> 0x0f3b, TRY_LEAVE, TryCatch #20 {all -> 0x0f3b, blocks: (B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc), top: B:1510:0x049c, outer: #31, inners: #3, #38, #40 }] */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x0512 A[Catch: all -> 0x0f3b, TRY_LEAVE, TryCatch #20 {all -> 0x0f3b, blocks: (B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc), top: B:1510:0x049c, outer: #31, inners: #3, #38, #40 }] */
    /* JADX WARN: Removed duplicated region for block: B:1049:0x055e A[Catch: Exception -> 0x0561, all -> 0x0565, TRY_LEAVE, TryCatch #22 {Exception -> 0x0561, blocks: (B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d), top: B:1488:0x0521, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x0579 A[Catch: all -> 0x0f3b, TRY_LEAVE, TryCatch #20 {all -> 0x0f3b, blocks: (B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc), top: B:1510:0x049c, outer: #31, inners: #3, #38, #40 }] */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x05cf A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x05d5 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x05e9 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1097:0x0682 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:1111:0x06fb A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1289:0x0b80 A[Catch: Exception -> 0x0b83, all -> 0x0b87, TRY_LEAVE, TryCatch #39 {Exception -> 0x0b83, blocks: (B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46), top: B:1518:0x0b2a, outer: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:1360:0x0cc9 A[Catch: all -> 0x0df3, TRY_LEAVE, TryCatch #13 {all -> 0x0df3, blocks: (B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3), top: B:1501:0x0c20, outer: #31, inners: #1, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:1374:0x0d25 A[Catch: all -> 0x0db9, TryCatch #19 {all -> 0x0db9, blocks: (B:1364:0x0d07, B:1366:0x0d0d, B:1368:0x0d13, B:1370:0x0d17, B:1372:0x0d1d, B:1374:0x0d25, B:1376:0x0d38, B:1377:0x0d3d, B:1379:0x0d43, B:1381:0x0d49, B:1401:0x0da8, B:1383:0x0d4f, B:1385:0x0d57, B:1387:0x0d5b, B:1389:0x0d69, B:1395:0x0d90, B:1397:0x0d96, B:1399:0x0d9c, B:1393:0x0d7c), top: B:1508:0x0d07, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x0d4f A[Catch: all -> 0x0db9, TryCatch #19 {all -> 0x0db9, blocks: (B:1364:0x0d07, B:1366:0x0d0d, B:1368:0x0d13, B:1370:0x0d17, B:1372:0x0d1d, B:1374:0x0d25, B:1376:0x0d38, B:1377:0x0d3d, B:1379:0x0d43, B:1381:0x0d49, B:1401:0x0da8, B:1383:0x0d4f, B:1385:0x0d57, B:1387:0x0d5b, B:1389:0x0d69, B:1395:0x0d90, B:1397:0x0d96, B:1399:0x0d9c, B:1393:0x0d7c), top: B:1508:0x0d07, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:1401:0x0da8 A[Catch: all -> 0x0db9, TRY_LEAVE, TryCatch #19 {all -> 0x0db9, blocks: (B:1364:0x0d07, B:1366:0x0d0d, B:1368:0x0d13, B:1370:0x0d17, B:1372:0x0d1d, B:1374:0x0d25, B:1376:0x0d38, B:1377:0x0d3d, B:1379:0x0d43, B:1381:0x0d49, B:1401:0x0da8, B:1383:0x0d4f, B:1385:0x0d57, B:1387:0x0d5b, B:1389:0x0d69, B:1395:0x0d90, B:1397:0x0d96, B:1399:0x0d9c, B:1393:0x0d7c), top: B:1508:0x0d07, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:1409:0x0dca A[Catch: all -> 0x0df3, TRY_LEAVE, TryCatch #13 {all -> 0x0df3, blocks: (B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3), top: B:1501:0x0c20, outer: #31, inners: #1, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:1428:0x0e0a A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x0e31 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1436:0x0e35 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1439:0x0e51  */
    /* JADX WARN: Removed duplicated region for block: B:1442:0x0e57 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1443:0x0e5c  */
    /* JADX WARN: Removed duplicated region for block: B:1445:0x0e5f A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1450:0x0e82  */
    /* JADX WARN: Removed duplicated region for block: B:1454:0x0e99 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1530:0x04a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:829:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:845:0x017f A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:847:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0197 A[Catch: all -> 0x0f4a, TryCatch #31 {all -> 0x0f4a, blocks: (B:780:0x0008, B:782:0x0012, B:784:0x0018, B:786:0x0020, B:787:0x0053, B:789:0x0061, B:791:0x0067, B:793:0x006d, B:814:0x00a6, B:816:0x00bb, B:818:0x00c6, B:820:0x00ca, B:822:0x00ce, B:824:0x00d7, B:826:0x00e0, B:830:0x00f0, B:832:0x00fe, B:834:0x0104, B:835:0x010c, B:837:0x0115, B:838:0x011a, B:840:0x012e, B:842:0x013e, B:843:0x0153, B:845:0x017f, B:846:0x0189, B:849:0x0197, B:850:0x0199, B:1001:0x0468, B:1003:0x046f, B:1005:0x0473, B:1006:0x0477, B:1071:0x05ab, B:1073:0x05cf, B:1074:0x05d1, B:1076:0x05d5, B:1080:0x05dd, B:1082:0x05e5, B:1084:0x05e9, B:1086:0x05ed, B:1088:0x05f3, B:1089:0x0641, B:1099:0x06a4, B:1090:0x0643, B:1092:0x064b, B:1094:0x0657, B:1095:0x067a, B:1097:0x0682, B:1098:0x068c, B:1103:0x06b0, B:1107:0x06d9, B:1108:0x06e0, B:1109:0x06e9, B:1111:0x06fb, B:1113:0x0706, B:1114:0x0736, B:1323:0x0c07, B:1422:0x0df9, B:1424:0x0e00, B:1426:0x0e04, B:1428:0x0e0a, B:1430:0x0e0e, B:1432:0x0e14, B:1442:0x0e57, B:1445:0x0e5f, B:1446:0x0e63, B:1452:0x0e87, B:1433:0x0e17, B:1421:0x0df4, B:1481:0x0f49, B:1480:0x0f46, B:1434:0x0e31, B:1436:0x0e35, B:1438:0x0e3f, B:1454:0x0e99, B:1456:0x0ea1, B:1459:0x0eb3, B:1461:0x0ece, B:1463:0x0ed8, B:1469:0x0f09, B:1470:0x0f28, B:1476:0x0f3c, B:1478:0x0f41, B:796:0x0076, B:798:0x007c, B:800:0x0080, B:802:0x0084, B:804:0x008d, B:807:0x0097, B:1324:0x0c20, B:1326:0x0c24, B:1357:0x0cc2, B:1354:0x0cb5, B:1418:0x0def, B:1419:0x0df2, B:1358:0x0cc5, B:1360:0x0cc9, B:1406:0x0dc1, B:1415:0x0de4, B:1407:0x0dc4, B:1409:0x0dca, B:1411:0x0ddd, B:1361:0x0cd2, B:1363:0x0cda, B:1402:0x0db2, B:1404:0x0dba, B:1405:0x0dc0, B:1413:0x0de2, B:1410:0x0dd3, B:1327:0x0c30, B:1329:0x0c38, B:1343:0x0c6e, B:1344:0x0ca6, B:1330:0x0c3d, B:1332:0x0c43, B:1334:0x0c47, B:1335:0x0c4c, B:1341:0x0c66, B:1338:0x0c52, B:1340:0x0c63, B:1348:0x0cac, B:1349:0x0caf, B:1351:0x0cb1, B:1352:0x0cb3, B:1007:0x049c, B:1009:0x04a0, B:1027:0x04e8, B:1024:0x04de, B:1069:0x05a7, B:1070:0x05aa, B:1028:0x04eb, B:1030:0x04ef, B:1032:0x050b, B:1066:0x059c, B:1033:0x050e, B:1035:0x0512, B:1057:0x0572, B:1054:0x0566, B:1058:0x0575, B:1060:0x0579, B:1062:0x0595, B:1036:0x0521, B:1038:0x0529, B:1046:0x0545, B:1048:0x0559, B:1049:0x055e, B:1039:0x052e, B:1041:0x0534, B:1043:0x0538, B:1044:0x053d, B:1051:0x0562, B:1052:0x0564, B:1031:0x04f8, B:1064:0x059a, B:1061:0x0582, B:1010:0x04af, B:1012:0x04b7, B:1018:0x04d1, B:1019:0x04d6, B:1013:0x04bc, B:1015:0x04c4, B:1016:0x04c9, B:1021:0x04da, B:1022:0x04dc, B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e, B:1115:0x0765, B:1117:0x076b, B:1127:0x07a2, B:1124:0x0798, B:1321:0x0c03, B:1322:0x0c06, B:1128:0x07a5, B:1130:0x07ab, B:1132:0x07c9, B:1318:0x0bf8, B:1133:0x07cc, B:1135:0x07d2, B:1136:0x07de, B:1138:0x07e2, B:1156:0x085e, B:1171:0x0880, B:1168:0x0876, B:1172:0x0883, B:1174:0x0887, B:1241:0x09fa, B:1242:0x09fd, B:1244:0x0a03, B:1249:0x0a81, B:1250:0x0a84, B:1252:0x0a8a, B:1270:0x0b17, B:1271:0x0b1a, B:1273:0x0b1e, B:1287:0x0b77, B:1297:0x0b94, B:1294:0x0b88, B:1298:0x0b97, B:1300:0x0b9b, B:1314:0x0bf1, B:1139:0x07ee, B:1141:0x07f6, B:1155:0x082c, B:1157:0x0860, B:1158:0x0867, B:1142:0x07fb, B:1144:0x0801, B:1146:0x0805, B:1147:0x080a, B:1153:0x0824, B:1150:0x0810, B:1152:0x0821, B:1162:0x086d, B:1163:0x0870, B:1165:0x0872, B:1166:0x0874, B:1131:0x07b4, B:1316:0x0bf6, B:1175:0x0890, B:1177:0x089a, B:1179:0x08b0, B:1180:0x08b3, B:1182:0x08c3, B:1185:0x08d9, B:1193:0x08e9, B:1194:0x08ea, B:1196:0x08fb, B:1198:0x08ff, B:1200:0x0903, B:1201:0x0907, B:1208:0x0919, B:1210:0x0941, B:1211:0x0947, B:1213:0x0951, B:1214:0x0957, B:1216:0x0961, B:1217:0x0967, B:1219:0x0971, B:1220:0x0977, B:1222:0x0981, B:1223:0x0985, B:1224:0x0994, B:1230:0x09a1, B:1232:0x09ad, B:1234:0x09b3, B:1235:0x09bb, B:1237:0x09d1, B:1239:0x09ed, B:1240:0x09f1, B:1245:0x0a0c, B:1248:0x0a1a, B:1253:0x0a93, B:1255:0x0a9b, B:1257:0x0ab4, B:1259:0x0abe, B:1261:0x0ac2, B:1263:0x0ac6, B:1265:0x0ad2, B:1266:0x0ad4, B:1268:0x0ada, B:1301:0x0ba4, B:1303:0x0bae, B:1305:0x0bb2, B:1307:0x0bb6, B:1309:0x0bba, B:1311:0x0bc2, B:1313:0x0beb, B:1274:0x0b2a, B:1276:0x0b32, B:1284:0x0b4e, B:1286:0x0b68, B:1288:0x0b79, B:1289:0x0b80, B:1277:0x0b37, B:1279:0x0b3d, B:1281:0x0b41, B:1282:0x0b46, B:1291:0x0b84, B:1292:0x0b86, B:1118:0x0774, B:1120:0x077a, B:1122:0x0796), top: B:1523:0x0008, inners: #13, #20, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:853:0x01b9 A[Catch: all -> 0x0f40, TRY_LEAVE, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:869:0x0235 A[Catch: Exception -> 0x023a, all -> 0x0240, TRY_LEAVE, TryCatch #34 {Exception -> 0x023a, blocks: (B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4), top: B:1512:0x01c8, outer: #23 }] */
    /* JADX WARN: Removed duplicated region for block: B:878:0x024e A[Catch: all -> 0x0f40, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:880:0x0254 A[Catch: all -> 0x0f40, TRY_LEAVE, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:920:0x0336 A[Catch: all -> 0x0f40, TRY_LEAVE, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:943:0x0390 A[Catch: all -> 0x0f40, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:945:0x0394 A[Catch: all -> 0x0f40, TRY_LEAVE, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:952:0x03b6 A[Catch: all -> 0x0f40, TRY_LEAVE, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /* JADX WARN: Removed duplicated region for block: B:988:0x0437 A[Catch: all -> 0x0f40, TRY_LEAVE, TryCatch #24 {all -> 0x0f40, blocks: (B:851:0x01b4, B:853:0x01b9, B:867:0x022c, B:877:0x024b, B:874:0x0241, B:999:0x0464, B:1000:0x0467, B:878:0x024e, B:880:0x0254, B:917:0x032f, B:996:0x0459, B:918:0x0332, B:920:0x0336, B:932:0x0372, B:942:0x038d, B:939:0x0383, B:943:0x0390, B:945:0x0394, B:949:0x03af, B:950:0x03b2, B:952:0x03b6, B:970:0x040c, B:985:0x0430, B:982:0x0424, B:986:0x0433, B:988:0x0437, B:992:0x0452, B:953:0x03c2, B:955:0x03ca, B:969:0x0400, B:971:0x040e, B:972:0x0415, B:956:0x03cf, B:958:0x03d5, B:960:0x03d9, B:961:0x03de, B:967:0x03f8, B:964:0x03e4, B:966:0x03f5, B:976:0x041b, B:977:0x041e, B:979:0x0420, B:980:0x0422, B:854:0x01c8, B:856:0x01d0, B:864:0x01ec, B:866:0x0206, B:868:0x022e, B:869:0x0235, B:857:0x01d5, B:859:0x01db, B:861:0x01df, B:862:0x01e4, B:871:0x023b, B:872:0x023f, B:921:0x0342, B:923:0x034a, B:931:0x0366, B:933:0x0374, B:934:0x037b, B:924:0x034f, B:926:0x0355, B:928:0x0359, B:929:0x035e, B:936:0x037f, B:937:0x0381, B:881:0x025d, B:883:0x0275, B:885:0x0279, B:887:0x027d, B:889:0x0294, B:890:0x0299, B:892:0x02ac, B:894:0x02c8, B:896:0x02cc, B:898:0x02d2, B:900:0x02de, B:901:0x02e2, B:903:0x02ea, B:915:0x030f, B:916:0x0328, B:906:0x02f1, B:907:0x02f5, B:909:0x02fb, B:911:0x0305, B:994:0x0457, B:946:0x039d, B:948:0x03ab, B:989:0x0440, B:991:0x044e), top: B:1513:0x01b4, outer: #31, inners: #2, #23, #25, #36 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1n(C5QV c5qv, Message message) {
        ImmutableMap immutableMap;
        String strA02;
        String str;
        C102184ps c102184psA03;
        C137146bi c137146bi;
        Object obj;
        Object obj2;
        C180208df c180208df;
        C137146bi c137146bi2;
        long j;
        boolean zBooleanValue;
        int i;
        Message message2;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        C0M4 c0m4;
        int i2;
        long j2;
        boolean zA0F;
        boolean zBooleanValue2;
        Boolean bool;
        int i3;
        long j3;
        int i4;
        boolean zBooleanValue3;
        Boolean bool2;
        C137246bx c137246bx;
        C141106is c141106is;
        ThreadKey threadKey2;
        C180208df c180208df2;
        ThreadKey threadKey3;
        String strOptString;
        String str2;
        ImmutableList immutableList;
        ThreadKey threadKey4;
        ThreadSummary threadSummary;
        Capabilities capabilities;
        boolean zA00;
        Boolean bool3;
        C136646ar c136646ar;
        C180208df c180208df3;
        ThreadSummary threadSummary2;
        ThreadKey threadKey5;
        String str3;
        Integer num;
        String strA0q;
        ImmutableList immutableList2;
        MessageRepliedTo messageRepliedToA00;
        boolean zA002;
        Boolean bool4;
        ThreadSummary threadSummary3;
        long j4;
        boolean zBooleanValue4;
        Boolean bool5;
        boolean zA003;
        Boolean bool6;
        boolean zA0F2;
        int i5;
        ThreadKey threadKey6;
        ThreadSummary threadSummary4;
        ImmutableList immutableList3;
        boolean zA004;
        Boolean bool7;
        int i6;
        ImmutableMap immutableMap2;
        C02M.A05("ComposeFragment.sendMessage", -70807768);
        try {
            String strA13 = AbstractC93734aB.A13(message);
            if (strA13 == null || AbstractC29281Ij.A0A(strA13) || strA13.length() <= 5000) {
                ThreadKey threadKey7 = message.A0V;
                Integer numA00 = C5QO.A00(threadKey7);
                if ((C2A7.A0G(message) || C2A7.A0F(message) || C2A7.A0c(message)) && !C2A7.A0E(message) && ((message.A1w == null || (immutableMap = message.A1C) == null || !immutableMap.containsKey("avatar_hot_like_emoji") || !immutableMap.containsKey("avatar_hot_like_size")) && !C2A7.A0b(message))) {
                    strA02 = null;
                    C0M4 c0m42 = this.A1E;
                    MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(c0m42);
                    str = message.A1q;
                    C24750yX.A0G(str, 0);
                    c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLoggerA0f);
                    int iHashCode = str.hashCode();
                    C102184ps.A00(c102184psA03).markerPoint(5505076, iHashCode, "SEND_START");
                    if (C102184ps.A04(c102184psA03, str)) {
                        C102184ps.A00(c102184psA03).markerPoint(231283540, iHashCode, "SEND_START");
                    }
                    MessagingPerformanceLogger.A0F(messagingPerformanceLoggerA0f);
                    C5QF c5qf = new C5QF(message);
                    if (strA02 != null) {
                        c5qf.A1r = strA02;
                    }
                    C137156bj c137156bj = this.A0M;
                    Preconditions.checkNotNull(c137156bj);
                    c137146bi = c137156bj.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c137146bi.A0E;
                    c1ye.A05("messaging.composer.appendmessagefield.ComposerAppendMessageFieldsOnSendInterfaceSpec", "appendMessageFields");
                    try {
                        if (c137146bi.A07 != null) {
                            atomicIntegerA15.getAndIncrement();
                            String strA00 = AbstractC165597oP.A00(20);
                            c1ye.A02("messaging.magicwords.production.composermessageappendfields.AppendMagicWordRangesOnSentMessages");
                            try {
                                try {
                                    Boolean boolBZU = c137146bi.A0A.BZU(strA00);
                                    if (boolBZU != null) {
                                        zA004 = boolBZU.booleanValue();
                                    } else {
                                        int i7 = C1Y5.A00;
                                        zA004 = (AbstractC47573Mkd.A00 != i7 || (bool7 = AbstractC47573Mkd.A01) == null) ? AbstractC47573Mkd.A00(c1ye, atomicIntegerA15, i7) : bool7.booleanValue();
                                    }
                                    if (zA004) {
                                        FbUserSession fbUserSession2 = c137146bi.A09;
                                        C24750yX.A0G(fbUserSession2, 0);
                                        C272118f.A01(67916);
                                        if (C18N.A1X(C1CO.A08(), 36315099540104636L)) {
                                            Context context = c137146bi.A08;
                                            C24750yX.A0G(context, 1);
                                            AppendMagicWordRangesOnSentMessages appendMagicWordRangesOnSentMessages = new AppendMagicWordRangesOnSentMessages();
                                            appendMagicWordRangesOnSentMessages.A00 = context;
                                            appendMagicWordRangesOnSentMessages.A01 = fbUserSession2;
                                            appendMagicWordRangesOnSentMessages.A02 = C273518x.A00(67916);
                                            appendMagicWordRangesOnSentMessages.A03 = C273318u.A00(69163);
                                            appendMagicWordRangesOnSentMessages.A04 = C273518x.A00(82126);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c137146bi.A02 = appendMagicWordRangesOnSentMessages;
                                            c137146bi.A07 = C1Y5.A02;
                                        } else {
                                            c137146bi.A07 = C1Y5.A03;
                                        }
                                        C18P.A17(c1ye);
                                        obj = c137146bi.A07;
                                        obj2 = C1Y5.A03;
                                        if (obj != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.magicwords.production.composermessageappendfields.AppendMagicWordRangesOnSentMessages", "appendMessageFields");
                                            try {
                                                try {
                                                    AppendMagicWordRangesOnSentMessages appendMagicWordRangesOnSentMessages2 = c137146bi.A02;
                                                    AbstractC90674Kz abstractC90674Kz = c137146bi.A0B;
                                                    InterfaceC161457h9 interfaceC161457h9 = c137146bi.A0D;
                                                    Context context2 = c137146bi.A08;
                                                    C24750yX.A0G(abstractC90674Kz, 0);
                                                    C24750yX.A0H(interfaceC161457h9, 1, context2);
                                                    C180208df c180208dfA00 = C136696ax.A00(interfaceC161457h9);
                                                    if (c180208dfA00 != null && (threadKey6 = c180208dfA00.A01) != null && (threadSummary4 = c180208dfA00.A02) != null) {
                                                        C27758D2t c27758D2t = (C27758D2t) C273418w.A0D(appendMagicWordRangesOnSentMessages2.A04);
                                                        FbUserSession fbUserSession3 = appendMagicWordRangesOnSentMessages2.A01;
                                                        C24750yX.A0G(fbUserSession3, 0);
                                                        ImmutableMap immutableMapA00 = C27758D2t.A00(c27758D2t);
                                                        ImmutableMap immutableMap3 = threadSummary4.A1I;
                                                        if (immutableMap3 == null) {
                                                            immutableMap3 = RegularImmutableMap.A03;
                                                            C24750yX.A0C(immutableMap3);
                                                        }
                                                        C24750yX.A0G(immutableMap3, 1);
                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                        mapA0w.putAll(immutableMap3);
                                                        mapA0w.putAll(immutableMapA00);
                                                        if (!mapA0w.isEmpty()) {
                                                            C7M3 c7m3 = (C7M3) abstractC90674Kz.A00(164082);
                                                            C273418w.A0G(appendMagicWordRangesOnSentMessages2.A02);
                                                            HashMap map = c7m3.A01;
                                                            C8ZN c8zn = (C8ZN) map.get(threadKey6);
                                                            if (c8zn != null && (immutableList3 = c8zn.A00) != null && !immutableList3.isEmpty()) {
                                                                HashMap map2 = c7m3.A02;
                                                                Object obj3 = map2.get(threadKey6);
                                                                int i8 = 0;
                                                                if (obj3 == null) {
                                                                    obj3 = 0;
                                                                }
                                                                int iA01 = AnonymousClass001.A01(obj3);
                                                                if (!(immutableList3 instanceof Collection) || !immutableList3.isEmpty()) {
                                                                    Iterator<E> it = immutableList3.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            break;
                                                                        }
                                                                        MagicWord magicWord = ((MagicWordRange) it.next()).A02;
                                                                        if (magicWord != null && magicWord.A00 == 3) {
                                                                            i8 = 3;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                                if (iA01 > 0) {
                                                                    C190488y4.A02(fbUserSession3, (C190488y4) C273418w.A0D(appendMagicWordRangesOnSentMessages2.A03), message, Integer.valueOf(i8), iA01);
                                                                    map2.remove(threadKey6);
                                                                }
                                                                c5qf.A13 = immutableList3;
                                                                map.remove(threadKey6);
                                                            }
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (!zA0F2) {
                                                        throw th;
                                                    }
                                                    i5 = 820237276;
                                                }
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        }
                                        if (c137146bi.A06 == null) {
                                            if (c137146bi.A06 != obj2) {
                                            }
                                            if (c137146bi.A05 == null) {
                                            }
                                            if (c137146bi.A05 != obj2) {
                                            }
                                            c1ye.A00();
                                            c180208df = this.A0I;
                                            if (c180208df != null) {
                                                c5qf.A0i = threadSummary3.A13;
                                            }
                                            HashMap map3 = new HashMap(message.A1B);
                                            HashMap map4 = new HashMap(message.A1C);
                                            C137156bj c137156bj2 = this.A0M;
                                            Preconditions.checkNotNull(c137156bj2);
                                            c137146bi2 = c137156bj2.A00.A00;
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye = c137146bi2.A0E;
                                            c1ye.A05("messaging.composer.appendmessagefield.ComposerAppendMessageFieldsOnSendInterfaceSpec", "appendClientTags");
                                            if (c137146bi2.A04 != null) {
                                            }
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A02("messaging.composer.writewithai.appendfieldsonsend.WriteWithAiAppendFieldsOnSend");
                                        try {
                                            try {
                                                Boolean boolBZU2 = c137146bi.A0A.BZU("com.facebook.messaging.composer.writewithai.plugins.ComposerWritewithaiKillSwitch");
                                                if (boolBZU2 != null) {
                                                    zA003 = boolBZU2.booleanValue();
                                                } else {
                                                    int i9 = C1Y5.A00;
                                                    zA003 = (AbstractC180048dI.A00 != i9 || (bool6 = AbstractC180048dI.A01) == null) ? AbstractC180048dI.A00(c1ye, atomicIntegerA15, i9) : bool6.booleanValue();
                                                }
                                                if (zA003) {
                                                    InterfaceC161447h8 interfaceC161447h8 = c137146bi.A0C;
                                                    C24750yX.A0G(interfaceC161447h8, 1);
                                                    WriteWithAiAppendFieldsOnSend writeWithAiAppendFieldsOnSend = new WriteWithAiAppendFieldsOnSend();
                                                    writeWithAiAppendFieldsOnSend.A00 = interfaceC161447h8;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c137146bi.A01 = writeWithAiAppendFieldsOnSend;
                                                    c137146bi.A06 = C1Y5.A02;
                                                } else {
                                                    c137146bi.A06 = obj2;
                                                }
                                                C18P.A17(c1ye);
                                                if (c137146bi.A06 != obj2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.composer.writewithai.appendfieldsonsend.WriteWithAiAppendFieldsOnSend", "appendMessageFields");
                                                    OneLineComposerView oneLineComposerView = (OneLineComposerView) ((C136686aw) c137146bi.A01.A00).A00;
                                                    if (oneLineComposerView.A1B) {
                                                        c5qf.A24 = true;
                                                        oneLineComposerView.A1B = false;
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                if (c137146bi.A05 == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A02("messaging.composer.imagine.appendfieldsonsend.ImagineAppendFieldsOnSend");
                                                    try {
                                                        try {
                                                            Boolean boolBZU3 = c137146bi.A0A.BZU("com.facebook.messaging.composer.imagine.plugins.ComposerImagineKillSwitch");
                                                            if (boolBZU3 != null) {
                                                                zBooleanValue4 = boolBZU3.booleanValue();
                                                            } else {
                                                                int i10 = C1Y5.A00;
                                                                int i11 = AbstractC155347Nh.A00;
                                                                if (i11 != i10 || (bool5 = AbstractC155347Nh.A01) == null) {
                                                                    if (AbstractC155347Nh.A01 == null || i11 != i10) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A03("messaging.composer.imagine.ComposerImagineKillSwitch");
                                                                        try {
                                                                            try {
                                                                                AbstractC155347Nh.A01 = true;
                                                                                AbstractC155347Nh.A00 = i10;
                                                                            } finally {
                                                                                c1ye.A01();
                                                                            }
                                                                        } catch (Exception e2) {
                                                                            throw e2;
                                                                        }
                                                                    }
                                                                    zBooleanValue4 = AbstractC155347Nh.A01.booleanValue();
                                                                } else {
                                                                    zBooleanValue4 = bool5.booleanValue();
                                                                }
                                                            }
                                                            if (zBooleanValue4) {
                                                                InterfaceC161447h8 interfaceC161447h82 = c137146bi.A0C;
                                                                C24750yX.A0G(interfaceC161447h82, 1);
                                                                ImagineAppendFieldsOnSend imagineAppendFieldsOnSend = new ImagineAppendFieldsOnSend();
                                                                imagineAppendFieldsOnSend.A00 = interfaceC161447h82;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c137146bi.A00 = imagineAppendFieldsOnSend;
                                                                c137146bi.A05 = C1Y5.A02;
                                                            } else {
                                                                c137146bi.A05 = obj2;
                                                            }
                                                            C18P.A17(c1ye);
                                                        } catch (Exception e3) {
                                                            c137146bi.A05 = obj2;
                                                            throw e3;
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j4 = c1ye.A00;
                                                        if (!Systrace.A0F(j4)) {
                                                        }
                                                        i5 = -1763805368;
                                                        C0CT.A00(j4, i5);
                                                        throw th;
                                                    }
                                                }
                                                if (c137146bi.A05 != obj2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.composer.imagine.appendfieldsonsend.ImagineAppendFieldsOnSend", "appendMessageFields");
                                                    OneLineComposerView oneLineComposerView2 = (OneLineComposerView) ((C136686aw) c137146bi.A00.A00).A00;
                                                    ImagineMetadata imagineMetadata = oneLineComposerView2.A0p;
                                                    if (imagineMetadata != null) {
                                                        c5qf.A0s = imagineMetadata;
                                                        oneLineComposerView2.A0p = null;
                                                    }
                                                    C18P.A18(c1ye);
                                                }
                                                c1ye.A00();
                                                c180208df = this.A0I;
                                                if (c180208df != null && (threadSummary3 = c180208df.A02) != null) {
                                                    c5qf.A0i = threadSummary3.A13;
                                                }
                                                HashMap map32 = new HashMap(message.A1B);
                                                HashMap map42 = new HashMap(message.A1C);
                                                C137156bj c137156bj22 = this.A0M;
                                                Preconditions.checkNotNull(c137156bj22);
                                                c137146bi2 = c137156bj22.A00.A00;
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye = c137146bi2.A0E;
                                                c1ye.A05("messaging.composer.appendmessagefield.ComposerAppendMessageFieldsOnSendInterfaceSpec", "appendClientTags");
                                                try {
                                                    if (c137146bi2.A04 != null) {
                                                        try {
                                                            atomicIntegerA15.getAndIncrement();
                                                            String strA002 = C18M.A00(165);
                                                            c1ye.A02("messaging.chatheads.core.composermessageappendfields.AppendIsInChatHeadsOnSentMessages");
                                                            try {
                                                                Boolean boolBZU4 = c137146bi2.A0A.BZU(strA002);
                                                                if (boolBZU4 != null) {
                                                                    zBooleanValue = boolBZU4.booleanValue();
                                                                } else {
                                                                    int i12 = C1Y5.A00;
                                                                    Boolean boolA00 = AbstractC48172Ag.A00(i12);
                                                                    zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC48172Ag.A01(c1ye, atomicIntegerA15, i12);
                                                                }
                                                                if (zBooleanValue) {
                                                                    c137146bi2.A04 = C1Y5.A02;
                                                                } else {
                                                                    c137146bi2.A04 = obj2;
                                                                }
                                                                C18P.A17(c1ye);
                                                                if (c137146bi2.A04 != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.chatheads.core.composermessageappendfields.AppendIsInChatHeadsOnSentMessages", "appendClientTags");
                                                                    try {
                                                                        try {
                                                                            Context context3 = c137146bi2.A08;
                                                                            C24750yX.A0G(context3, 0);
                                                                            map32.put("is_in_chatheads", String.valueOf(AbstractC31971Xk.A00(context3)));
                                                                            C18P.A18(c1ye);
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                                throw th;
                                                                            }
                                                                            i = 820237276;
                                                                        }
                                                                    } catch (Exception e4) {
                                                                        throw e4;
                                                                    }
                                                                }
                                                                if (c137146bi2.A03 == null) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    String strA003 = AbstractC165597oP.A00(79);
                                                                    c1ye.A02("messaging.bubbles.core.composermessageappendfields.AppendIsInBubblesOnSentMessages");
                                                                    try {
                                                                        try {
                                                                            Boolean boolBZU5 = c137146bi2.A0A.BZU(strA003);
                                                                            if (boolBZU5 != null) {
                                                                                zA002 = boolBZU5.booleanValue();
                                                                            } else {
                                                                                int i13 = C1Y5.A00;
                                                                                zA002 = (AbstractC33567Frl.A00 != i13 || (bool4 = AbstractC33567Frl.A01) == null) ? AbstractC33567Frl.A00(c1ye, atomicIntegerA15, i13) : bool4.booleanValue();
                                                                            }
                                                                            if (zA002) {
                                                                                Context context4 = c137146bi2.A08;
                                                                                C24750yX.A0G(context4, 1);
                                                                                if (((C48202Ak) AbstractC272018e.A07(context4, 67037)).A01()) {
                                                                                    c137146bi2.A03 = C1Y5.A02;
                                                                                } else {
                                                                                    c137146bi2.A03 = obj2;
                                                                                }
                                                                                C18P.A17(c1ye);
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            c137146bi2.A03 = obj2;
                                                                            throw e5;
                                                                        }
                                                                    } finally {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (c137146bi2.A03 != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.bubbles.core.composermessageappendfields.AppendIsInBubblesOnSentMessages", "appendClientTags");
                                                                    Context context5 = c137146bi2.A08;
                                                                    C24750yX.A0G(context5, 0);
                                                                    map32.put("is_in_bubbles", String.valueOf(AbstractC40721qH.A00(context5)));
                                                                    C18P.A18(c1ye);
                                                                }
                                                                c1ye.A00();
                                                                C137156bj c137156bj3 = this.A0M;
                                                                Preconditions.checkNotNull(c137156bj3);
                                                                C137146bi c137146bi3 = c137156bj3.A00.A00;
                                                                atomicIntegerA15.getAndIncrement();
                                                                C1YE c1ye2 = c137146bi3.A0E;
                                                                c1ye2.A05("messaging.composer.appendmessagefield.ComposerAppendMessageFieldsOnSendInterfaceSpec", "appendExtensibleMessageData");
                                                                c1ye2.A00();
                                                                C137276c1 c137276c1 = ((OneLineComposerView) this.A0B).A0e;
                                                                message2 = c137276c1 != null ? c137276c1.A01 : null;
                                                                C180208df c180208df4 = this.A0I;
                                                                threadKey = c180208df4 == null ? c180208df4.A01 : null;
                                                                if (message2 != null && threadKey != null && threadKey.equals(message2.A0V)) {
                                                                    if (message.A0G == null) {
                                                                        MessageRepliedTo messageRepliedTo = message2.A0G;
                                                                        if (messageRepliedTo == null || !C8ZZ.A00(message2)) {
                                                                            messageRepliedToA00 = MessageRepliedTo.A00(message2, EnumC182988jL.A03);
                                                                        } else {
                                                                            C8WK c8wk = new C8WK();
                                                                            c8wk.A09 = messageRepliedTo.A09;
                                                                            c8wk.A0B = messageRepliedTo.A0B;
                                                                            c8wk.A04 = messageRepliedTo.A04;
                                                                            c8wk.A0E = messageRepliedTo.A0E;
                                                                            c8wk.A03 = messageRepliedTo.A03;
                                                                            c8wk.A05 = messageRepliedTo.A05;
                                                                            c8wk.A02 = messageRepliedTo.A02;
                                                                            c8wk.A07 = messageRepliedTo.A07;
                                                                            c8wk.A08 = messageRepliedTo.A08;
                                                                            c8wk.A0D = messageRepliedTo.A0D;
                                                                            c8wk.A01 = messageRepliedTo.A01;
                                                                            c8wk.A0C = messageRepliedTo.A0C;
                                                                            c8wk.A0A = messageRepliedTo.A0A;
                                                                            c8wk.A00 = messageRepliedTo.A00;
                                                                            c8wk.A0F = messageRepliedTo.A0F;
                                                                            c8wk.A06 = messageRepliedTo.A06;
                                                                            c8wk.A05 = EnumC182988jL.A03;
                                                                            messageRepliedToA00 = new MessageRepliedTo(c8wk);
                                                                        }
                                                                        c5qf.A0G = messageRepliedToA00;
                                                                    }
                                                                    immutableList2 = message2.A18;
                                                                    if (immutableList2.size() == 1 && message2.A04().equals(C2A9.A08)) {
                                                                        c5qf.A0H(immutableList2);
                                                                        String strValueOf = String.valueOf(true);
                                                                        map42.put("is_xma_reply", strValueOf);
                                                                        ImmutableMap immutableMap4 = message2.A1C;
                                                                        map42.put("ad_id", immutableMap4.get("ad_id"));
                                                                        map32.put("is_xma_reply", strValueOf);
                                                                        map32.put("ad_id", immutableMap4.get("ad_id"));
                                                                    }
                                                                }
                                                                if (!AbstractC29281Ij.A0A(this.A0Z)) {
                                                                    map42.put("private_reply_comment_id", this.A0Z);
                                                                    this.A0Z = null;
                                                                }
                                                                fbUserSession = this.A00;
                                                                Preconditions.checkNotNull(fbUserSession);
                                                                requireContext();
                                                                long j5 = message.A05;
                                                                String strA0k = null;
                                                                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72339416907121944L) && threadKey != null) {
                                                                    User userA0Y = C18P.A0Y();
                                                                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                                                                    C28051Cd c28051Cd = C1DM.A4D;
                                                                    String str4 = userA0Y.A17;
                                                                    C24750yX.A0C(str4);
                                                                    C28061Ce c28061CeA0A = C5S3.A0A(threadKey, str4);
                                                                    C28061Ce c28061CeA0B = C5S3.A0B(threadKey, str4);
                                                                    long jA06 = C18O.A06(fbSharedPreferencesA0W, c28061CeA0B);
                                                                    strA0q = AbstractC93754aD.A0q(fbSharedPreferencesA0W, c28061CeA0A);
                                                                    if (strA0q.length() > 0) {
                                                                        if (jA06 < j5) {
                                                                            AbstractC93754aD.A1G(fbSharedPreferencesA0W, c28061CeA0A);
                                                                            AbstractC93754aD.A1G(fbSharedPreferencesA0W, c28061CeA0B);
                                                                        } else {
                                                                            strA0k = AbstractC10760Rg.A0k("{\"iout\":\"", strA0q, "\"}");
                                                                        }
                                                                    }
                                                                }
                                                                c5qf.A1s = strA0k;
                                                                c5qf.A0J(map32);
                                                                c5qf.A0K(map42);
                                                                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                                                                if (this.A0G == null) {
                                                                    C24750yX.A0B(this.mHost);
                                                                    if (A0e(this)) {
                                                                        C152497Bi c152497Bi = (C152497Bi) this.A13.get();
                                                                        Preconditions.checkNotNull(this.A00);
                                                                        UserFlowLogger userFlowLogger = c152497Bi.A02;
                                                                        userFlowLogger.flowEndFail(c152497Bi.A00, "send_blocked", null);
                                                                        userFlowLogger.flowEndFail(c152497Bi.A01, "send_blocked", null);
                                                                        c152497Bi.A00 = 0L;
                                                                        c152497Bi.A01 = 0L;
                                                                        AbstractC93734aB.A0f(c0m42).A0k(str);
                                                                        i2 = -808408746;
                                                                    } else {
                                                                        ((C100884nR) this.A1r.get()).A06(c5qv.toString(), null);
                                                                        this.A0G.CTS(c5qv, messageA0g);
                                                                        C137126bg c137126bg = this.A0N;
                                                                        Preconditions.checkNotNull(c137126bg);
                                                                        C137116bf c137116bf = c137126bg.A00.A00;
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        C1YE c1ye3 = c137116bf.A0r;
                                                                        c1ye3.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onSendMessage");
                                                                        try {
                                                                            if (C137116bf.A0A(c137116bf)) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye3.A04("messaging.magicwords.consumption.composerlifecycle.MagicWordsComposerLifecycle", "onSendMessage");
                                                                                try {
                                                                                    try {
                                                                                        MagicWordsComposerLifecycle magicWordsComposerLifecycle = c137116bf.A0C;
                                                                                        ThreadKey threadKey8 = messageA0g.A0V;
                                                                                        if (threadKey8 != null) {
                                                                                            C140356hT c140356hT = (C140356hT) AbstractC93744aC.A0e(magicWordsComposerLifecycle.A01, 164082);
                                                                                            c140356hT.A03.remove(threadKey8);
                                                                                            c140356hT.A00.remove(threadKey8);
                                                                                            c140356hT.A05.remove(threadKey8);
                                                                                        }
                                                                                        C18P.A18(c1ye3);
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        j2 = c1ye3.A00;
                                                                                        if (!Systrace.A0F(j2)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i3 = 820237276;
                                                                                        C0CT.A00(j2, i3);
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Exception e6) {
                                                                                    throw e6;
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (C137116bf.A06(c137116bf)) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A04("messaging.business.suggestedreply.composerlifecyclewatcher.SuggestedReplyComposerLifecycleWatcher", "onSendMessage");
                                                                                    try {
                                                                                        AbstractC90674Kz abstractC90674Kz2 = c137116bf.A0n;
                                                                                        C24750yX.A0G(abstractC90674Kz2, 2);
                                                                                        C41858Jqd c41858Jqd = (C41858Jqd) abstractC90674Kz2.A00(115341);
                                                                                        c41858Jqd.A00 = messageA0g.A04;
                                                                                        c41858Jqd.A03 = true;
                                                                                        C18P.A18(c1ye3);
                                                                                    } catch (Exception e7) {
                                                                                        throw e7;
                                                                                    }
                                                                                }
                                                                                if (C137116bf.A05(c137116bf)) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A04("messaging.business.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher", "onSendMessage");
                                                                                    C18P.A18(c1ye3);
                                                                                }
                                                                                if (c137116bf.A0Q == null) {
                                                                                    try {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye3.A02("messaging.mentions.composer.composerlifecycle.MentionsComposerLifecycleImplementation");
                                                                                        try {
                                                                                            Boolean boolBZU6 = c137116bf.A0m.BZU("com.facebook.messaging.mentions.plugins.composer.MentionsComposerKillSwitch");
                                                                                            if (boolBZU6 != null) {
                                                                                                zBooleanValue2 = boolBZU6.booleanValue();
                                                                                            } else {
                                                                                                int i14 = C1Y5.A00;
                                                                                                int i15 = C7O7.A00;
                                                                                                if (i15 != i14 || (bool = C7O7.A01) == null) {
                                                                                                    if (C7O7.A01 == null || i15 != i14) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye3.A03("messaging.mentions.composer.MentionsComposerKillSwitch");
                                                                                                        try {
                                                                                                            try {
                                                                                                                C7O7.A01 = true;
                                                                                                                C7O7.A00 = i14;
                                                                                                            } finally {
                                                                                                            }
                                                                                                        } catch (Exception e8) {
                                                                                                            throw e8;
                                                                                                        }
                                                                                                    }
                                                                                                    zBooleanValue2 = C7O7.A01.booleanValue();
                                                                                                } else {
                                                                                                    zBooleanValue2 = bool.booleanValue();
                                                                                                }
                                                                                            }
                                                                                            if (zBooleanValue2) {
                                                                                                FbUserSession fbUserSession4 = c137116bf.A0l;
                                                                                                C24750yX.A0G(fbUserSession4, 1);
                                                                                                MentionsComposerLifecycleImplementation mentionsComposerLifecycleImplementation = new MentionsComposerLifecycleImplementation();
                                                                                                mentionsComposerLifecycleImplementation.A00 = fbUserSession4;
                                                                                                mentionsComposerLifecycleImplementation.A02 = C273518x.A00(68000);
                                                                                                mentionsComposerLifecycleImplementation.A01 = C273318u.A00(67998);
                                                                                                mentionsComposerLifecycleImplementation.A04 = (C5TV) C1C7.A02(null, fbUserSession4, 49281);
                                                                                                mentionsComposerLifecycleImplementation.A03 = C273518x.A00(66086);
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                c137116bf.A0E = mentionsComposerLifecycleImplementation;
                                                                                                c137116bf.A0Q = C1Y5.A02;
                                                                                            } else {
                                                                                                c137116bf.A0Q = obj2;
                                                                                            }
                                                                                            C18P.A17(c1ye3);
                                                                                        } catch (Exception e9) {
                                                                                            c137116bf.A0Q = obj2;
                                                                                            throw e9;
                                                                                        }
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                        j2 = c1ye3.A00;
                                                                                        if (!Systrace.A0F(j2)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i3 = -1763805368;
                                                                                        C0CT.A00(j2, i3);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (c137116bf.A0Q != obj2) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A04("messaging.mentions.composer.composerlifecycle.MentionsComposerLifecycleImplementation", "onSendMessage");
                                                                                    MentionsComposerLifecycleImplementation mentionsComposerLifecycleImplementation2 = c137116bf.A0E;
                                                                                    C5TV c5tv = mentionsComposerLifecycleImplementation2.A04;
                                                                                    if (c5tv.A0P()) {
                                                                                        C273418w.A0G(mentionsComposerLifecycleImplementation2.A03);
                                                                                        if (C18N.A1X(C1CO.A05(mentionsComposerLifecycleImplementation2.A00), 72343308147763020L)) {
                                                                                            c5tv.A0N(null);
                                                                                        }
                                                                                    }
                                                                                    ThreadKey threadKey9 = messageA0g.A0V;
                                                                                    if (((C137626ca) C273418w.A0D(mentionsComposerLifecycleImplementation2.A02)).A00 != null) {
                                                                                        C137626ca c137626ca = (C137626ca) C273418w.A0D(mentionsComposerLifecycleImplementation2.A02);
                                                                                        C35291fi c35291fi = (C35291fi) C273418w.A0D(c137626ca.A01);
                                                                                        if (C7CU.A00 == null) {
                                                                                            synchronized (C7CU.class) {
                                                                                                if (C7CU.A00 == null) {
                                                                                                    C7CU.A00 = new C7CU(c35291fi);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        AbstractC62122ri abstractC62122riA3q = C7CU.A00.A00.A3q("messenger_mention");
                                                                                        if (abstractC62122riA3q.A0C()) {
                                                                                            C7RZ c7rz = c137626ca.A00;
                                                                                            if (c7rz != null && (num = c7rz.A04) != null) {
                                                                                                switch (num.intValue()) {
                                                                                                    case 1:
                                                                                                        str3 = "SLASH_SYMBOL";
                                                                                                        break;
                                                                                                    case 2:
                                                                                                        str3 = "LETTER_TYPEAHEAD";
                                                                                                        break;
                                                                                                    case 3:
                                                                                                        str3 = "REPLY";
                                                                                                        break;
                                                                                                    default:
                                                                                                        str3 = "AT_SYMBOL";
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                str3 = null;
                                                                                            }
                                                                                            if (threadKey9 != null) {
                                                                                                abstractC62122riA3q.A08("threadid", threadKey9.A0w());
                                                                                                abstractC62122riA3q.A09("offline_threadid", messageA0g.A1q);
                                                                                                abstractC62122riA3q.A09("thread_type", threadKey9.A06.name());
                                                                                                C7RZ c7rz2 = c137626ca.A00;
                                                                                                abstractC62122riA3q.A05(c7rz2 != null ? Integer.valueOf(c7rz2.A01) : null, "group_size");
                                                                                                C7RZ c7rz3 = c137626ca.A00;
                                                                                                abstractC62122riA3q.A05(c7rz3 != null ? Integer.valueOf(c7rz3.A03) : null, "num_triggers");
                                                                                                C7RZ c7rz4 = c137626ca.A00;
                                                                                                abstractC62122riA3q.A05(c7rz4 != null ? Integer.valueOf(c7rz4.A02) : null, "num_selects");
                                                                                                C7RZ c7rz5 = c137626ca.A00;
                                                                                                abstractC62122riA3q.A05(c7rz5 != null ? Integer.valueOf(c7rz5.A00) : null, "num_edits");
                                                                                                ImmutableList immutableList4 = messageA0g.A16;
                                                                                                abstractC62122riA3q.A07("num_delivered", immutableList4 != null ? immutableList4.size() : 0);
                                                                                                abstractC62122riA3q.A09(Property.SYMBOL_Z_ORDER_SOURCE, str3);
                                                                                                abstractC62122riA3q.A03();
                                                                                            }
                                                                                            c137626ca.A00 = null;
                                                                                        }
                                                                                    }
                                                                                    if (threadKey9 != null) {
                                                                                        C273418w.A0G(mentionsComposerLifecycleImplementation2.A01);
                                                                                        FbUserSession fbUserSession5 = mentionsComposerLifecycleImplementation2.A00;
                                                                                        ImmutableList immutableList5 = messageA0g.A16;
                                                                                        String strA0j = null;
                                                                                        if (immutableList5 != null && !immutableList5.isEmpty()) {
                                                                                            strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList5, C160617fn.A00);
                                                                                        }
                                                                                        String str5 = messageA0g.A1q;
                                                                                        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession5), C18M.A00(1602));
                                                                                        if (c62112rgA0A.isSampled()) {
                                                                                            C7D5 c7d5 = new C7D5();
                                                                                            AbstractC93764aE.A0r(c7d5, threadKey9);
                                                                                            AbstractC93734aB.A1M(c62112rgA0A, null);
                                                                                            c62112rgA0A.A7f("command", strA0j);
                                                                                            c62112rgA0A.A7h(c7d5, "thread");
                                                                                            c62112rgA0A.A6X("offline_threading_id", str5 != null ? AbstractC18180ln.A0g(str5) : null);
                                                                                            c62112rgA0A.Beo();
                                                                                        }
                                                                                    }
                                                                                    C18P.A18(c1ye3);
                                                                                }
                                                                                if (C137116bf.A02(c137116bf)) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A04("messaging.business.ads.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher", "onSendMessage");
                                                                                    WhatsAppSharingComposerLifecycleWatcher whatsAppSharingComposerLifecycleWatcher = c137116bf.A01;
                                                                                    C180348dv c180348dv = whatsAppSharingComposerLifecycleWatcher.A02;
                                                                                    FbUserSession fbUserSession6 = whatsAppSharingComposerLifecycleWatcher.A01;
                                                                                    ThreadKey threadKey10 = c180348dv.A01;
                                                                                    if (c180348dv.A06 && threadKey10 != null) {
                                                                                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, String.valueOf(threadKey10.A05), "sender_id");
                                                                                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, AbstractC93734aB.A15(threadKey10), "recipient_id");
                                                                                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "thread_info");
                                                                                        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C7HJ.class, "WASharingXMAThreadMutation", null, null, "fbandroid", 1458117175, 0, 3076845927L, 3076845927L, false, true));
                                                                                        C1OB c1obA02 = C1O9.A02(fbUserSession6);
                                                                                        AbstractC93734aB.A1N(c99824lLA00, 391254665174029L);
                                                                                        C1E6.A0E(new C190358xp(2), c1obA02.A06(c99824lLA00), (ExecutorService) C273418w.A0D(c180348dv.A08));
                                                                                    }
                                                                                    C18P.A18(c1ye3);
                                                                                }
                                                                                if (C137116bf.A0E(c137116bf)) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A04("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.composerlifecycle.TextOnlyComposerLifeCycleImplementation", "onSendMessage");
                                                                                    TextOnlyComposerLifeCycleImplementation textOnlyComposerLifeCycleImplementation = c137116bf.A0J;
                                                                                    if (C18P.A1O()) {
                                                                                        AbstractC272018e.A05(99214);
                                                                                        FbUserSession fbUserSession7 = textOnlyComposerLifeCycleImplementation.A00;
                                                                                        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36325123993196660L) && (c180208df3 = (c136646ar = ((C136696ax) textOnlyComposerLifeCycleImplementation.A04).A00).A0I) != null && (threadSummary2 = c180208df3.A02) != null && (threadKey5 = threadSummary2.A0i) != null) {
                                                                                            C141176j1 c141176j1 = (C141176j1) C273418w.A0D(textOnlyComposerLifeCycleImplementation.A02);
                                                                                            C180208df c180208df5 = c136646ar.A0I;
                                                                                            if (c141176j1.A04(c180208df5 != null ? c180208df5.A02 : null)) {
                                                                                                C1722382p.A00((C1722382p) C272118f.A01(68486)).markerStart(421082877);
                                                                                                C112785Qg c112785Qg = (C112785Qg) C272118f.A01(68564);
                                                                                                C56580SIu c56580SIu = (C56580SIu) AbstractC29061Hl.A06(fbUserSession7, 82769);
                                                                                                String strA01 = c112785Qg.A01(threadKey5);
                                                                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56580SIu, 0);
                                                                                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                                                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new S0Y(c56580SIu, mailboxFutureImplA04, strA01, 6), false);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C18P.A18(c1ye3);
                                                                                }
                                                                                if (c137116bf.A0N == null) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A02("messaging.creatormessaging.threadview.composerlifecycle.OptimisticMessageRequestAcceptComposerLifecycleImplementation");
                                                                                    try {
                                                                                        try {
                                                                                            Boolean boolBZU7 = c137116bf.A0m.BZU("com.facebook.messaging.creatormessaging.plugins.threadview.CreatormessagingThreadviewKillSwitch");
                                                                                            if (boolBZU7 != null) {
                                                                                                zA00 = boolBZU7.booleanValue();
                                                                                            } else {
                                                                                                int i16 = C1Y5.A00;
                                                                                                zA00 = (AbstractC182838j1.A00 != i16 || (bool3 = AbstractC182838j1.A01) == null) ? AbstractC182838j1.A00(c1ye3, atomicIntegerA15, i16) : bool3.booleanValue();
                                                                                            }
                                                                                            if (zA00) {
                                                                                                FbUserSession fbUserSession8 = c137116bf.A0l;
                                                                                                C24750yX.A0G(fbUserSession8, 0);
                                                                                                AbstractC272018e.A05(99215);
                                                                                                if (C18N.A1X(C1CO.A03(), 72342260175479322L)) {
                                                                                                    InterfaceC161457h9 interfaceC161457h92 = c137116bf.A0p;
                                                                                                    C24750yX.A0G(interfaceC161457h92, 2);
                                                                                                    OptimisticMessageRequestAcceptComposerLifecycleImplementation optimisticMessageRequestAcceptComposerLifecycleImplementation = new OptimisticMessageRequestAcceptComposerLifecycleImplementation();
                                                                                                    optimisticMessageRequestAcceptComposerLifecycleImplementation.A00 = fbUserSession8;
                                                                                                    optimisticMessageRequestAcceptComposerLifecycleImplementation.A01 = interfaceC161457h92;
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    c137116bf.A0A = optimisticMessageRequestAcceptComposerLifecycleImplementation;
                                                                                                    c137116bf.A0N = C1Y5.A02;
                                                                                                } else {
                                                                                                    c137116bf.A0N = obj2;
                                                                                                }
                                                                                                C18P.A17(c1ye3);
                                                                                            }
                                                                                        } catch (Exception e10) {
                                                                                            c137116bf.A0N = obj2;
                                                                                            throw e10;
                                                                                        }
                                                                                    } finally {
                                                                                        th = th;
                                                                                        j2 = c1ye3.A00;
                                                                                        if (!Systrace.A0F(j2)) {
                                                                                        }
                                                                                        i3 = -1763805368;
                                                                                        C0CT.A00(j2, i3);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (c137116bf.A0N != obj2) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye3.A04("messaging.creatormessaging.threadview.composerlifecycle.OptimisticMessageRequestAcceptComposerLifecycleImplementation", "onSendMessage");
                                                                                    OptimisticMessageRequestAcceptComposerLifecycleImplementation optimisticMessageRequestAcceptComposerLifecycleImplementation2 = c137116bf.A0A;
                                                                                    C180208df c180208dfA002 = C136696ax.A00(optimisticMessageRequestAcceptComposerLifecycleImplementation2.A01);
                                                                                    if (c180208dfA002 != null && (threadKey4 = c180208dfA002.A01) != null && (threadSummary = c180208dfA002.A02) != null && (capabilities = threadSummary.A13) != null && capabilities.A00(21)) {
                                                                                        C122585pq c122585pq = (C122585pq) AbstractC29061Hl.A06(optimisticMessageRequestAcceptComposerLifecycleImplementation2.A00, 82433);
                                                                                        long jA0w = threadKey4.A0w();
                                                                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c122585pq.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                                                        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                                                        if (!interfaceExecutorC879147rARm.CtE(new S1P(2, jA0w, c122585pq, mailboxFutureImplA043, mailboxFutureImplA042))) {
                                                                                            mailboxFutureImplA042.cancel(false);
                                                                                            mailboxFutureImplA043.cancel(false);
                                                                                        }
                                                                                    }
                                                                                    C18P.A18(c1ye3);
                                                                                }
                                                                                c1ye3.A00();
                                                                                C137126bg c137126bg2 = this.A0N;
                                                                                Preconditions.checkNotNull(c137126bg2);
                                                                                C137116bf c137116bf2 = c137126bg2.A00.A00;
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye3 = c137116bf2.A0r;
                                                                                c1ye3.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "resetComposerAfterMessageSent");
                                                                                try {
                                                                                    if (c137116bf2.A0K == null) {
                                                                                        try {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye3.A02("messaging.composer.core.composerlifecycle.ComposerCoreLifecycleImplementation");
                                                                                            try {
                                                                                                Boolean boolBZU8 = c137116bf2.A0m.BZU("com.facebook.messaging.composer.plugins.core.ComposerCoreKillSwitch");
                                                                                                if (boolBZU8 != null) {
                                                                                                    zBooleanValue3 = boolBZU8.booleanValue();
                                                                                                } else {
                                                                                                    int i17 = C1Y5.A00;
                                                                                                    int i18 = AbstractC155367Nj.A00;
                                                                                                    if (i18 != i17 || (bool2 = AbstractC155367Nj.A01) == null) {
                                                                                                        if (AbstractC155367Nj.A01 == null || i18 != i17) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye3.A03("messaging.composer.core.ComposerCoreKillSwitch");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    AbstractC155367Nj.A01 = true;
                                                                                                                    AbstractC155367Nj.A00 = i17;
                                                                                                                } finally {
                                                                                                                }
                                                                                                            } catch (Exception e11) {
                                                                                                                throw e11;
                                                                                                            }
                                                                                                        }
                                                                                                        zBooleanValue3 = AbstractC155367Nj.A01.booleanValue();
                                                                                                    } else {
                                                                                                        zBooleanValue3 = bool2.booleanValue();
                                                                                                    }
                                                                                                }
                                                                                                if (zBooleanValue3) {
                                                                                                    Context context6 = c137116bf2.A0j;
                                                                                                    EBB ebb = c137116bf2.A0q;
                                                                                                    FbUserSession fbUserSession9 = c137116bf2.A0l;
                                                                                                    AbstractC93764aE.A0j(1, context6, ebb, fbUserSession9);
                                                                                                    ComposerCoreLifecycleImplementation composerCoreLifecycleImplementation = new ComposerCoreLifecycleImplementation();
                                                                                                    composerCoreLifecycleImplementation.A00 = context6;
                                                                                                    composerCoreLifecycleImplementation.A05 = ebb;
                                                                                                    composerCoreLifecycleImplementation.A01 = fbUserSession9;
                                                                                                    composerCoreLifecycleImplementation.A04 = C273518x.A00(16759);
                                                                                                    composerCoreLifecycleImplementation.A03 = C273518x.A00(32873);
                                                                                                    composerCoreLifecycleImplementation.A02 = C273518x.A00(32879);
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    c137116bf2.A07 = composerCoreLifecycleImplementation;
                                                                                                    c137116bf2.A0K = C1Y5.A02;
                                                                                                } else {
                                                                                                    c137116bf2.A0K = obj2;
                                                                                                }
                                                                                                C18P.A17(c1ye3);
                                                                                                try {
                                                                                                    if (c137116bf2.A0K != obj2) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye3.A04("messaging.composer.core.composerlifecycle.ComposerCoreLifecycleImplementation", "resetComposerAfterMessageSent");
                                                                                                        try {
                                                                                                            ComposerCoreLifecycleImplementation composerCoreLifecycleImplementation2 = c137116bf2.A07;
                                                                                                            if (c5qv != C5QV.A10) {
                                                                                                                C8Z1 c8z1 = (C8Z1) AbstractC29061Hl.A06(composerCoreLifecycleImplementation2.A01, 68163);
                                                                                                                EBB ebb2 = composerCoreLifecycleImplementation2.A05;
                                                                                                                C2A7 c2a7 = (C2A7) C273418w.A0D(composerCoreLifecycleImplementation2.A04);
                                                                                                                C82883ss c82883ss = (C82883ss) C273418w.A0D(composerCoreLifecycleImplementation2.A03);
                                                                                                                C83343tv c83343tv = (C83343tv) C273418w.A0D(composerCoreLifecycleImplementation2.A02);
                                                                                                                C02M.A05("ComposerCoreLifecycleImplementation.maybeClearComposerComponents", 923355494);
                                                                                                                try {
                                                                                                                    String strA132 = AbstractC93734aB.A13(messageA0g);
                                                                                                                    if (strA132 != null) {
                                                                                                                        int length = strA132.length();
                                                                                                                        if (length == 0 || (immutableList = messageA0g.A11) == null || immutableList.isEmpty()) {
                                                                                                                            if (length == 0) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (C82883ss.A00(c82883ss, messageA0g) != C4DA.AUDIO_CLIP) {
                                                                                                                        }
                                                                                                                        C02M.A00(1313768891);
                                                                                                                    } else if (c8z1.A01(messageA0g, null, null) != C0RG.A15) {
                                                                                                                        ((C136726b0) ebb2).A00.A1b();
                                                                                                                        if (C82883ss.A00(c82883ss, messageA0g) != C4DA.AUDIO_CLIP) {
                                                                                                                            C136646ar c136646ar2 = ((C136726b0) ebb2).A00;
                                                                                                                            c136646ar2.A0B.D1G(AnonymousClass001.A0t());
                                                                                                                            C7Sm c7Sm = c136646ar2.A0A.A02;
                                                                                                                            if (c7Sm != null) {
                                                                                                                                c7Sm.A03.AFd();
                                                                                                                            }
                                                                                                                            if (c83343tv.A0H(messageA0g) || c83343tv.A0J(messageA0g)) {
                                                                                                                                c136646ar2.A1a();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        C02M.A00(1313768891);
                                                                                                                    } else {
                                                                                                                        ImmutableMap immutableMap5 = messageA0g.A1C;
                                                                                                                        if (immutableMap5 == null || (str2 = (String) immutableMap5.get(ECE.A00(182))) == null) {
                                                                                                                            strOptString = null;
                                                                                                                            if (!AbstractC29281Ij.A0A(strOptString) && C2A7.A06(messageA0g, c2a7) != null && C2A7.A06(messageA0g, c2a7).equals(C0RG.A01)) {
                                                                                                                            }
                                                                                                                            if (C82883ss.A00(c82883ss, messageA0g) != C4DA.AUDIO_CLIP) {
                                                                                                                            }
                                                                                                                            C02M.A00(1313768891);
                                                                                                                        } else {
                                                                                                                            try {
                                                                                                                                strOptString = C18N.A18(str2).optString("montage_status_id");
                                                                                                                                if (AbstractC29281Ij.A0A(str2)) {
                                                                                                                                    strOptString = null;
                                                                                                                                }
                                                                                                                            } catch (JSONException e12) {
                                                                                                                                C18N.A0I(c2a7.A02).softReport("MessageUtil", C18M.A00(280), e12);
                                                                                                                                strOptString = null;
                                                                                                                            }
                                                                                                                            if (!AbstractC29281Ij.A0A(strOptString)) {
                                                                                                                                ((C136726b0) ebb2).A00.A1b();
                                                                                                                            }
                                                                                                                            if (C82883ss.A00(c82883ss, messageA0g) != C4DA.AUDIO_CLIP) {
                                                                                                                            }
                                                                                                                            C02M.A00(1313768891);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (Throwable th5) {
                                                                                                                    C02M.A00(-1957877258);
                                                                                                                    throw th5;
                                                                                                                }
                                                                                                            }
                                                                                                            C18P.A18(c1ye3);
                                                                                                        } catch (Exception e13) {
                                                                                                            throw e13;
                                                                                                        }
                                                                                                    }
                                                                                                    if (C137116bf.A0C(c137116bf2)) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye3.A04("messaging.nativepagereply.spam.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher", "resetComposerAfterMessageSent");
                                                                                                        c137116bf2.A0H.A00.BSc("business_inbox_spam_instruction");
                                                                                                        C18P.A18(c1ye3);
                                                                                                    }
                                                                                                    c1ye3.A00();
                                                                                                    c137246bx = this.A09;
                                                                                                    if (c137246bx != null && (c141106is = c137246bx.A00) != null) {
                                                                                                        threadKey2 = messageA0g.A0V;
                                                                                                        c180208df2 = this.A0I;
                                                                                                        if (c180208df2 == null) {
                                                                                                            threadKey3 = c180208df2.A01;
                                                                                                            if (threadKey3 != null && threadKey3.equals(threadKey2)) {
                                                                                                                c141106is.A00(threadKey3);
                                                                                                            }
                                                                                                        } else {
                                                                                                            threadKey3 = null;
                                                                                                        }
                                                                                                        String strA0y = StrictModeDI.empty;
                                                                                                        String strA0y2 = threadKey3 == null ? threadKey3.A0y() : StrictModeDI.empty;
                                                                                                        if (threadKey2 != null) {
                                                                                                            strA0y = threadKey2.A0y();
                                                                                                        }
                                                                                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                                                        mapA0w2.put("composer_thread_key", strA0y2);
                                                                                                        mapA0w2.put("message_thread_key", strA0y);
                                                                                                        mapA0w2.put("message_debug", C4IA.A02(messageA0g));
                                                                                                        C18N.A0I(this.A18).DBI(__redex_internal_original_name, AbstractC93744aC.A0u((threadKey2 != null || threadKey3 == null) ? "Composer's thread key is null " : "There is a mismatch between composer and omnipicker thread keys ", mapA0w2));
                                                                                                    }
                                                                                                    C152497Bi c152497Bi2 = (C152497Bi) this.A13.get();
                                                                                                    UserFlowLogger userFlowLogger2 = c152497Bi2.A02;
                                                                                                    userFlowLogger2.flowEndSuccess(c152497Bi2.A00);
                                                                                                    userFlowLogger2.flowEndSuccess(c152497Bi2.A01);
                                                                                                    c152497Bi2.A00 = 0L;
                                                                                                    c152497Bi2.A01 = 0L;
                                                                                                    c0m4 = this.A06;
                                                                                                    if (c0m4 != null && ((C96Q) c0m4.get()).A01) {
                                                                                                        C137416cF c137416cFA0J = AbstractC93744aC.A0J(this);
                                                                                                        FbUserSession fbUserSession10 = this.A00;
                                                                                                        Preconditions.checkNotNull(fbUserSession10);
                                                                                                        AnonymousClass066.A00(fbUserSession10);
                                                                                                        C24750yX.A0H(c5qv, 1, fbUserSession10);
                                                                                                        if (threadKey7 != null) {
                                                                                                            C181748gx c181748gxA00 = C137416cF.A00(c137416cFA0J);
                                                                                                            if (c5qv == C5QV.A0T) {
                                                                                                                C208619vi c208619vi = (C208619vi) C273418w.A0D(c181748gxA00.A0O);
                                                                                                                String str6 = c181748gxA00.A0H;
                                                                                                                long j6 = c181748gxA00.A04;
                                                                                                                String str7 = c181748gxA00.A0I;
                                                                                                                if (str6 == null) {
                                                                                                                    str6 = "";
                                                                                                                }
                                                                                                                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c208619vi.A00), AbstractC165597oP.A00(638));
                                                                                                                if (c62112rgA0A2.isSampled()) {
                                                                                                                    c62112rgA0A2.A0I(TraceFieldType.AdhocEventName);
                                                                                                                    try {
                                                                                                                        c62112rgA0A2.A6X("raw_client_time", Long.valueOf(((InterfaceC17960lN) C272118f.A01(131160)).now()));
                                                                                                                        AbstractC93734aB.A1K(AbstractC203249kR.A00(threadKey7), c62112rgA0A2);
                                                                                                                        c62112rgA0A2.A7f(AbstractC165597oP.A00(731), str6);
                                                                                                                        c62112rgA0A2.A7f("model_id", "");
                                                                                                                        if (j6 > -1 && str7 != null) {
                                                                                                                            boolean z = !str7.equals(strA13);
                                                                                                                            c62112rgA0A2.A6X("index", Long.valueOf(j6));
                                                                                                                            c62112rgA0A2.A5N("modified", Boolean.valueOf(z));
                                                                                                                            c62112rgA0A2.Beo();
                                                                                                                        }
                                                                                                                    } catch (Throwable th6) {
                                                                                                                        throw th6;
                                                                                                                    }
                                                                                                                }
                                                                                                                c181748gxA00.A0H = null;
                                                                                                                c181748gxA00.A04 = -1L;
                                                                                                                c181748gxA00.A0I = null;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    i2 = -844653010;
                                                                                                } catch (Throwable th7) {
                                                                                                    th = th7;
                                                                                                    j3 = c1ye3.A00;
                                                                                                    if (!Systrace.A0F(j3)) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    i4 = 820237276;
                                                                                                    C0CT.A00(j3, i4);
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Exception e14) {
                                                                                                c137116bf2.A0K = obj2;
                                                                                                throw e14;
                                                                                            }
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            j3 = c1ye3.A00;
                                                                                            if (!Systrace.A0F(j3)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i4 = -1763805368;
                                                                                            C0CT.A00(j3, i4);
                                                                                            throw th;
                                                                                        }
                                                                                    } else {
                                                                                        if (c137116bf2.A0K != obj2) {
                                                                                        }
                                                                                        if (C137116bf.A0C(c137116bf2)) {
                                                                                        }
                                                                                        c1ye3.A00();
                                                                                        c137246bx = this.A09;
                                                                                        if (c137246bx != null) {
                                                                                            threadKey2 = messageA0g.A0V;
                                                                                            c180208df2 = this.A0I;
                                                                                            if (c180208df2 == null) {
                                                                                            }
                                                                                            String strA0y3 = StrictModeDI.empty;
                                                                                            if (threadKey3 == null) {
                                                                                            }
                                                                                            if (threadKey2 != null) {
                                                                                            }
                                                                                            HashMap mapA0w22 = AnonymousClass001.A0w();
                                                                                            mapA0w22.put("composer_thread_key", strA0y2);
                                                                                            mapA0w22.put("message_thread_key", strA0y3);
                                                                                            mapA0w22.put("message_debug", C4IA.A02(messageA0g));
                                                                                            if (threadKey2 != null) {
                                                                                                C18N.A0I(this.A18).DBI(__redex_internal_original_name, AbstractC93744aC.A0u((threadKey2 != null || threadKey3 == null) ? "Composer's thread key is null " : "There is a mismatch between composer and omnipicker thread keys ", mapA0w22));
                                                                                            }
                                                                                        }
                                                                                        C152497Bi c152497Bi22 = (C152497Bi) this.A13.get();
                                                                                        UserFlowLogger userFlowLogger22 = c152497Bi22.A02;
                                                                                        userFlowLogger22.flowEndSuccess(c152497Bi22.A00);
                                                                                        userFlowLogger22.flowEndSuccess(c152497Bi22.A01);
                                                                                        c152497Bi22.A00 = 0L;
                                                                                        c152497Bi22.A01 = 0L;
                                                                                        c0m4 = this.A06;
                                                                                        if (c0m4 != null) {
                                                                                            C137416cF c137416cFA0J2 = AbstractC93744aC.A0J(this);
                                                                                            FbUserSession fbUserSession102 = this.A00;
                                                                                            Preconditions.checkNotNull(fbUserSession102);
                                                                                            AnonymousClass066.A00(fbUserSession102);
                                                                                            C24750yX.A0H(c5qv, 1, fbUserSession102);
                                                                                            if (threadKey7 != null) {
                                                                                            }
                                                                                        }
                                                                                        i2 = -844653010;
                                                                                    }
                                                                                } catch (Throwable th9) {
                                                                                    c1ye3.A00();
                                                                                    throw th9;
                                                                                }
                                                                            } finally {
                                                                                th = th;
                                                                                if (!zA0F) {
                                                                                }
                                                                                i3 = 820237276;
                                                                                C0CT.A00(j2, i3);
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th10) {
                                                                            c1ye3.A00();
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                } else {
                                                                    c0m4 = this.A06;
                                                                    if (c0m4 != null) {
                                                                    }
                                                                    i2 = -844653010;
                                                                }
                                                            } catch (Exception e15) {
                                                                c137146bi2.A04 = obj2;
                                                                throw e15;
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                                throw th;
                                                            }
                                                            i = -1763805368;
                                                            C0CT.A00(j, i);
                                                            throw th;
                                                        }
                                                    } else {
                                                        if (c137146bi2.A04 != obj2) {
                                                        }
                                                        if (c137146bi2.A03 == null) {
                                                        }
                                                        if (c137146bi2.A03 != obj2) {
                                                        }
                                                        c1ye.A00();
                                                        C137156bj c137156bj32 = this.A0M;
                                                        Preconditions.checkNotNull(c137156bj32);
                                                        C137146bi c137146bi32 = c137156bj32.A00.A00;
                                                        atomicIntegerA15.getAndIncrement();
                                                        C1YE c1ye22 = c137146bi32.A0E;
                                                        c1ye22.A05("messaging.composer.appendmessagefield.ComposerAppendMessageFieldsOnSendInterfaceSpec", "appendExtensibleMessageData");
                                                        c1ye22.A00();
                                                        C137276c1 c137276c12 = ((OneLineComposerView) this.A0B).A0e;
                                                        if (c137276c12 != null) {
                                                        }
                                                        C180208df c180208df42 = this.A0I;
                                                        if (c180208df42 == null) {
                                                        }
                                                        if (message2 != null) {
                                                            if (message.A0G == null) {
                                                            }
                                                            immutableList2 = message2.A18;
                                                            if (immutableList2.size() == 1) {
                                                                c5qf.A0H(immutableList2);
                                                                String strValueOf2 = String.valueOf(true);
                                                                map42.put("is_xma_reply", strValueOf2);
                                                                ImmutableMap immutableMap42 = message2.A1C;
                                                                map42.put("ad_id", immutableMap42.get("ad_id"));
                                                                map32.put("is_xma_reply", strValueOf2);
                                                                map32.put("ad_id", immutableMap42.get("ad_id"));
                                                            }
                                                        }
                                                        if (!AbstractC29281Ij.A0A(this.A0Z)) {
                                                        }
                                                        fbUserSession = this.A00;
                                                        Preconditions.checkNotNull(fbUserSession);
                                                        requireContext();
                                                        long j52 = message.A05;
                                                        String strA0k2 = null;
                                                        if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72339416907121944L)) {
                                                            User userA0Y2 = C18P.A0Y();
                                                            FbSharedPreferences fbSharedPreferencesA0W2 = C18P.A0W();
                                                            C28051Cd c28051Cd2 = C1DM.A4D;
                                                            String str42 = userA0Y2.A17;
                                                            C24750yX.A0C(str42);
                                                            C28061Ce c28061CeA0A2 = C5S3.A0A(threadKey, str42);
                                                            C28061Ce c28061CeA0B2 = C5S3.A0B(threadKey, str42);
                                                            long jA062 = C18O.A06(fbSharedPreferencesA0W2, c28061CeA0B2);
                                                            strA0q = AbstractC93754aD.A0q(fbSharedPreferencesA0W2, c28061CeA0A2);
                                                            if (strA0q.length() > 0) {
                                                            }
                                                        }
                                                        c5qf.A1s = strA0k2;
                                                        c5qf.A0J(map32);
                                                        c5qf.A0K(map42);
                                                        Message messageA0g2 = AbstractC93734aB.A0g(c5qf);
                                                        if (this.A0G == null) {
                                                        }
                                                    }
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                } catch (Throwable th12) {
                                                    c1ye.A00();
                                                    throw th12;
                                                }
                                            } catch (Exception e16) {
                                                c137146bi.A06 = obj2;
                                                throw e16;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            j4 = c1ye.A00;
                                            if (!Systrace.A0F(j4)) {
                                                throw th;
                                            }
                                            i5 = -1763805368;
                                            C0CT.A00(j4, i5);
                                            throw th;
                                        }
                                    }
                                } catch (Exception e17) {
                                    c137146bi.A07 = C1Y5.A03;
                                    throw e17;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                j4 = c1ye.A00;
                                if (!Systrace.A0F(j4)) {
                                    throw th;
                                }
                                i5 = -1763805368;
                                C0CT.A00(j4, i5);
                                throw th;
                            }
                        } else {
                            obj = c137146bi.A07;
                            obj2 = C1Y5.A03;
                            if (obj != obj2) {
                            }
                            if (c137146bi.A06 == null) {
                            }
                        }
                        C0CT.A00(j4, i5);
                        throw th;
                    } catch (Throwable th15) {
                        c1ye.A00();
                        throw th15;
                    }
                }
                int iIntValue = numA00.intValue();
                if (iIntValue != 1007 && iIntValue != 1008 && iIntValue != 1023) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(Collections.singletonList(C18N.A0l(iIntValue)));
                    int i19 = 4;
                    if (C2A7.A0E(message)) {
                        C18N.A1R(arrayListA0v, 3L);
                        C18N.A1R(arrayListA0v, 1L);
                        i6 = 4;
                    } else {
                        i6 = 1;
                    }
                    if (message.A1w != null && (immutableMap2 = message.A1C) != null && immutableMap2.containsKey("avatar_hot_like_emoji") && immutableMap2.containsKey("avatar_hot_like_size")) {
                        arrayListA0v.add(1L);
                        arrayListA0v.add(1L);
                        i6 = 4;
                    }
                    if (strA13 != null) {
                        Matcher matcher = Patterns.WEB_URL.matcher(strA13);
                        if (!matcher.find() || matcher.group() == null) {
                            i19 = i6;
                        } else {
                            C18N.A1R(arrayListA0v, 7L);
                            C18N.A1R(arrayListA0v, 1L);
                        }
                        if (C18P.A1Q(98344)) {
                            C18N.A1R(arrayListA0v, 151L);
                        }
                        this.A1j.get();
                        C18N.A1R(arrayListA0v, 150L);
                        if (this.A1q.get() != C02P.A0X) {
                            C0M4 c0m43 = this.A1o;
                            strA02 = ((C105094wT) c0m43.get()).A02(message.A1q, arrayListA0v, i19);
                            if (strA02 != null) {
                                ((C105094wT) c0m43.get()).A06(strA02, C5QP.A01(getContext(), C0RG.A00), i19, 2222);
                            }
                        }
                        C0M4 c0m422 = this.A1E;
                        MessagingPerformanceLogger messagingPerformanceLoggerA0f2 = AbstractC93734aB.A0f(c0m422);
                        str = message.A1q;
                        C24750yX.A0G(str, 0);
                        c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLoggerA0f2);
                        int iHashCode2 = str.hashCode();
                        C102184ps.A00(c102184psA03).markerPoint(5505076, iHashCode2, "SEND_START");
                        if (C102184ps.A04(c102184psA03, str)) {
                        }
                        MessagingPerformanceLogger.A0F(messagingPerformanceLoggerA0f2);
                        C5QF c5qf2 = new C5QF(message);
                        if (strA02 != null) {
                        }
                        C137156bj c137156bj4 = this.A0M;
                        Preconditions.checkNotNull(c137156bj4);
                        c137146bi = c137156bj4.A00.A00;
                        AtomicInteger atomicIntegerA152 = C18N.A15();
                        C1YE c1ye4 = c137146bi.A0E;
                        c1ye4.A05("messaging.composer.appendmessagefield.ComposerAppendMessageFieldsOnSendInterfaceSpec", "appendMessageFields");
                        if (c137146bi.A07 != null) {
                        }
                        C0CT.A00(j4, i5);
                        throw th;
                    }
                }
            } else {
                MessagingPerformanceLogger messagingPerformanceLoggerA0f3 = AbstractC93734aB.A0f(this.A1E);
                String str8 = message.A1q;
                Preconditions.checkNotNull(str8);
                messagingPerformanceLoggerA0f3.A0k(str8);
                C152497Bi c152497Bi3 = (C152497Bi) this.A13.get();
                Preconditions.checkNotNull(this.A00);
                UserFlowLogger userFlowLogger3 = c152497Bi3.A02;
                userFlowLogger3.flowEndFail(c152497Bi3.A00, "message_too_long", null);
                userFlowLogger3.flowEndFail(c152497Bi3.A01, "message_too_long", null);
                c152497Bi3.A00 = 0L;
                c152497Bi3.A01 = 0L;
                i2 = -1727883593;
            }
            C02M.A00(i2);
        } catch (Throwable th16) {
            C02M.A00(1940994674);
            throw th16;
        }
    }

    public void A1o(EnumC84483wH enumC84483wH) {
        if (enumC84483wH != EnumC84483wH.A02 && A20()) {
            C136856bD c136856bD = this.A0p;
            Preconditions.checkNotNull(c136856bD);
            c136856bD.A00();
        }
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        oneLineComposerView.A0f = enumC84483wH;
        if (enumC84483wH == EnumC84483wH.A03) {
            oneLineComposerView.CxV(C0RG.A00);
        }
    }

    public void A1p(ComposerInitParams composerInitParams) {
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 == null) {
            this.A0n = composerInitParams;
            return;
        }
        this.A0n = null;
        if (composerInitParams != null) {
            this.A0w = composerInitParams.A0A;
            boolean z = composerInitParams.A09;
            this.A0v = z;
            interfaceC164957n2.Czk(z);
            if (composerInitParams.A06) {
                A0Y(this, composerInitParams.A03, true);
                return;
            }
            String str = composerInitParams.A03;
            if (str != null) {
                AbstractC93754aD.A0U(this).A05(str);
                AbstractC93754aD.A0U(this).A03(str.length());
                ((OneLineComposerView) this.A0B).A18 = composerInitParams.A0B;
                if (composerInitParams.A0C) {
                    A1o(EnumC84483wH.A03);
                }
                A0C();
            }
            this.A0B.DJ6();
            this.A0T = composerInitParams.A01;
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSourceA00 = composerInitParams.A00();
            this.A0K = composerInitParamsSpec$ComposerLaunchSourceA00;
            ComposerKeyboardManager composerKeyboardManager = this.A0A;
            if (composerKeyboardManager != null) {
                composerKeyboardManager.A04 = composerInitParamsSpec$ComposerLaunchSourceA00;
            }
            String str2 = composerInitParams.A02;
            if (str2 != null) {
                C865541d c865541d = ((OneLineComposerView) this.A0B).A0Z;
                c865541d.A0A = str2;
                C865541d.A02(c865541d);
            }
            if (composerInitParams.A08) {
                ((OneLineComposerView) this.A0B).A13 = true;
            }
            if (composerInitParams.A07) {
                ((OneLineComposerView) this.A0B).A0Z.A0B = true;
            }
            C137126bg c137126bg = this.A0N;
            if (c137126bg != null) {
                C137116bf c137116bf = c137126bg.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c137116bf.A0r;
                c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "handleInitParams");
                try {
                    if (C137116bf.A01(c137116bf)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.audio.voiceclip.composerlifecycle.VoiceClipComposerLifecycleImplementation", "handleInitParams");
                        try {
                            try {
                                VoiceClipComposerLifecycleImplementation voiceClipComposerLifecycleImplementation = c137116bf.A00;
                                voiceClipComposerLifecycleImplementation.A01 = composerInitParams.A0D;
                                voiceClipComposerLifecycleImplementation.A00 = composerInitParams.A04;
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
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1q(InterfaceC187048r6 interfaceC187048r6) {
        C136916bJ c136916bJ;
        ComposerKeyboardManager composerKeyboardManager;
        C137176bl c137176bl;
        C137126bg c137126bg;
        C0M4 c0m4;
        this.A0P = interfaceC187048r6;
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 == null) {
            c136916bJ = this.A0L;
            if (c136916bJ != null) {
                MigColorScheme migColorSchemeB0P = this.A0P.B0P();
                MigColorScheme migColorScheme = c136916bJ.A08;
                if (migColorScheme == null || !migColorScheme.equals(migColorSchemeB0P)) {
                    c136916bJ.A08 = migColorSchemeB0P;
                    if (c136916bJ.A06 != null && c136916bJ.A04 != null && !c136916bJ.A0A.isEmpty() && c136916bJ.A06.getVisibility() == 0) {
                        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(c136916bJ.A03, 65552));
                        PlatformMenuView platformMenuView = c136916bJ.A06;
                        ImmutableList immutableList = (ImmutableList) c136916bJ.A0A.peek();
                        platformMenuView.A0F(fbUserSessionA08, (C113595Um) c136916bJ.A0G.get(), c136916bJ.A04, c136916bJ.A0H, c136916bJ.A08, immutableList);
                    }
                }
            }
            composerKeyboardManager = this.A0A;
            if (composerKeyboardManager != null) {
                InterfaceC187048r6 interfaceC187048r62 = this.A0P;
                composerKeyboardManager.A05 = interfaceC187048r62;
                composerKeyboardManager.A06 = interfaceC187048r62.B0P();
                C7Sm c7Sm = composerKeyboardManager.A02;
                if (c7Sm != null) {
                    c7Sm.A03.D5T(composerKeyboardManager.A05);
                    composerKeyboardManager.A02.A03.CxQ(composerKeyboardManager.A06);
                }
            }
            c137176bl = this.A0F;
            if (c137176bl != null) {
                C24750yX.A0G(interfaceC187048r6, 0);
                String strA00 = C137176bl.A00(c137176bl);
                if (strA00 != null) {
                    C137206bo c137206bo = c137176bl.A00;
                    if (c137206bo == null) {
                        C24750yX.A0O("extension");
                    } else {
                        C137196bn c137196bn = c137206bo.A00.A00;
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = c137196bn.A06;
                        c1ye.A05("messaging.composer.hotlike.HotLikeExtensionInterfaceSpec", "onThreadThemeChange");
                        try {
                            try {
                                try {
                                    if (strA00.equals("avatar_hot_like") && C137196bn.A00(c137196bn)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.avatar.hotlike.impl.HotLikeAvatarExtensionImplementation", "onThreadThemeChange");
                                        HotLikeAvatarExtensionImplementation.A02(c137196bn.A01, interfaceC187048r6.Ars(), interfaceC187048r6.Aaj());
                                    } else if (strA00.equals("base_hot_like") && C137196bn.A01(c137196bn)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.composer.hotlike.base.impl.HotLikeBaseExtensionImplementation", "onThreadThemeChange");
                                        HotLikeBaseExtensionImplementation.A00(c137196bn.A02, interfaceC187048r6.Ars());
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
                        } finally {
                            c1ye.A00();
                        }
                    }
                }
            }
            c137126bg = this.A0N;
            if (c137126bg != null) {
                C137116bf c137116bf = c137126bg.A00.A00;
                C1Y5.A04.getAndIncrement();
                C1YE c1ye2 = c137116bf.A0r;
                c1ye2.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onThreadViewThemeUpdated");
                c1ye2.A00();
            }
            c0m4 = this.A14;
            if (AbstractC272018e.A0G(c0m4)) {
                return;
            }
            C137416cF c137416cF = (C137416cF) c0m4.get();
            FbUserSession fbUserSession = this.A00;
            Preconditions.checkNotNull(fbUserSession);
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(interfaceC187048r6, 1);
            C181748gx c181748gxA00 = C137416cF.A00(c137416cF);
            MigColorScheme migColorSchemeB0P2 = interfaceC187048r6.B0P();
            C24750yX.A0C(migColorSchemeB0P2);
            QuickReplyContainerView quickReplyContainerView = c181748gxA00.A0B;
            if (quickReplyContainerView != null) {
                quickReplyContainerView.setBackground(new ColorDrawable(migColorSchemeB0P2.BHB()));
            }
            QuickReplyContainerView quickReplyContainerView2 = c181748gxA00.A0B;
            if (quickReplyContainerView2 != null) {
                quickReplyContainerView2.A0U(migColorSchemeB0P2, ((C96H) c181748gxA00.A0S.A00.get()).A00(c181748gxA00.A0C));
                return;
            }
            return;
        }
        OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n2;
        C137306c4 c137306c4 = oneLineComposerView.A0c;
        if (c137306c4 != null) {
            c137306c4.A04.A01 = interfaceC187048r6;
        }
        ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r6.Af5();
        oneLineComposerView.setBackground(new ColorDrawable(interfaceC187048r6.AfR()));
        oneLineComposerView.A0Z.A08(interfaceC187048r6);
        C41V c41v = oneLineComposerView.A0i;
        FbUserSession fbUserSession2 = oneLineComposerView.A0B;
        Preconditions.checkNotNull(fbUserSession2);
        C24750yX.A0G(fbUserSession2, 0);
        C24750yX.A0G(threadViewColorSchemeAf5, 1);
        c41v.A05 = threadViewColorSchemeAf5;
        c41v.A0B.A00(threadViewColorSchemeAf5);
        C41V c41v2 = oneLineComposerView.A0h;
        if (c41v2 != null) {
            FbUserSession fbUserSession3 = oneLineComposerView.A0B;
            Preconditions.checkNotNull(fbUserSession3);
            C24750yX.A0G(fbUserSession3, 0);
            c41v2.A05 = threadViewColorSchemeAf5;
            c41v2.A0B.A00(threadViewColorSchemeAf5);
        }
        C137556cT c137556cT = oneLineComposerView.A0k;
        if (c137556cT != null && !C24750yX.areEqual(c137556cT.A00, threadViewColorSchemeAf5)) {
            c137556cT.A00 = threadViewColorSchemeAf5;
            Iterator it = c137556cT.A04.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) C18N.A0o(it);
                C137576cV c137576cV = c137556cT.A03.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye3 = c137576cV.A0J;
                c1ye3.A05("messaging.composer.topsheetcontainer.ComposerTopSheetContainerInterfaceSpec", "updateColorScheme");
                try {
                    if (str.equals("business_inbox_replies") && C137576cV.A05(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.nativepagereply.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation", "updateColorScheme");
                        try {
                            try {
                                c137576cV.A05.A03 = threadViewColorSchemeAf5;
                            } finally {
                                C18P.A18(c1ye3);
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } else if (str.equals("voice_clip") && C137576cV.A00(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.audio.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation", "updateColorScheme");
                        c137576cV.A00.A02 = threadViewColorSchemeAf5;
                    } else if (str.equals("suggested_reply") && C137576cV.A03(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.business.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation", "updateColorScheme");
                        SuggestedReplyTopSheetContainerImplementation suggestedReplyTopSheetContainerImplementation = c137576cV.A03;
                        suggestedReplyTopSheetContainerImplementation.A07 = threadViewColorSchemeAf5.A0E;
                        if (suggestedReplyTopSheetContainerImplementation.A00 != null && suggestedReplyTopSheetContainerImplementation.A05 != null) {
                            SuggestedReplyTopSheetContainerImplementation.A00(suggestedReplyTopSheetContainerImplementation.A02, suggestedReplyTopSheetContainerImplementation);
                        }
                    } else if (str.equals("biim_suggest_as_you_type") && C137576cV.A02(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.business.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation", "updateColorScheme");
                        SAYTTopSheetContainerImplementation sAYTTopSheetContainerImplementation = c137576cV.A02;
                        sAYTTopSheetContainerImplementation.A09 = threadViewColorSchemeAf5.A0E;
                        SAYTTopSheetContainerImplementation.A01(sAYTTopSheetContainerImplementation, sAYTTopSheetContainerImplementation.A07);
                    } else if (str.equals("whatsapp_number_sharing") && C137576cV.A01(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.business.ads.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation", "updateColorScheme");
                        WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation = c137576cV.A01;
                        whatsAppNumberSharingTopSheetContainerImplementation.A06 = threadViewColorSchemeAf5;
                        ComposerTopSheetOpenParams composerTopSheetOpenParams = whatsAppNumberSharingTopSheetContainerImplementation.A04;
                        if (composerTopSheetOpenParams != null) {
                            AbstractC93764aE.A0x(whatsAppNumberSharingTopSheetContainerImplementation, composerTopSheetOpenParams);
                        }
                    } else if (str.equals("orca_edit_message") && C137576cV.A04(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.editmessage.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation", "updateColorScheme");
                        c137576cV.A04.A04 = threadViewColorSchemeAf5.A0E;
                    } else if (str.equals("business_inbox_spam_instruction") && C137576cV.A06(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye3.A04("messaging.nativepagereply.spam.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet", "updateColorScheme");
                        c137576cV.A06.A01 = threadViewColorSchemeAf5;
                    }
                } finally {
                    c1ye3.A00();
                }
            }
        }
        C137276c1 c137276c1 = oneLineComposerView.A0e;
        if (c137276c1 != null && threadViewColorSchemeAf5 != c137276c1.A04) {
            c137276c1.A04 = threadViewColorSchemeAf5;
            C43961wV c43961wV = c137276c1.A0B;
            if (c43961wV.A05()) {
                ((MessageReplySummaryView) c43961wV.A01()).A0F(threadViewColorSchemeAf5);
            }
        }
        C137606cY c137606cY = oneLineComposerView.A0l;
        if (c137606cY != null) {
            c137606cY.A0C = interfaceC187048r6;
            c137606cY.A0I = interfaceC187048r6.Af5();
            C43961wV c43961wV2 = c137606cY.A0K;
            if (c43961wV2.A05()) {
                MentionsSearchResultsView mentionsSearchResultsView = (MentionsSearchResultsView) c43961wV2.A01();
                ThreadViewColorScheme threadViewColorScheme = c137606cY.A0I;
                C37509Hs4 c37509Hs4 = mentionsSearchResultsView.A00;
                if (c37509Hs4 != null) {
                    c37509Hs4.A07 = threadViewColorScheme;
                    c37509Hs4.A07();
                } else {
                    Preconditions.checkNotNull(c37509Hs4);
                }
            }
        }
        C137306c4 c137306c42 = oneLineComposerView.A0c;
        if (c137306c42 != null) {
            c137306c42.A04.A03 = threadViewColorSchemeAf5;
        }
        C0M4 c0m42 = oneLineComposerView.A0I;
        if (c0m42 != null) {
            C181738gw c181738gw = (C181738gw) c0m42.get();
            MigColorScheme migColorScheme2 = threadViewColorSchemeAf5.A0E;
            C24750yX.A0G(migColorScheme2, 0);
            c181738gw.A00 = migColorScheme2;
        }
        C867441w c867441w = oneLineComposerView.A0X;
        if (c867441w != null) {
            c867441w.A01 = threadViewColorSchemeAf5.A0E;
        }
        c136916bJ = this.A0L;
        if (c136916bJ != null) {
        }
        composerKeyboardManager = this.A0A;
        if (composerKeyboardManager != null) {
        }
        c137176bl = this.A0F;
        if (c137176bl != null) {
        }
        c137126bg = this.A0N;
        if (c137126bg != null) {
        }
        c0m4 = this.A14;
        if (AbstractC272018e.A0G(c0m4)) {
        }
        throw C0RU.createAndThrow();
    }

    public void A1r(Message message) {
        FbUserSession fbUserSession;
        C865541d c865541d;
        int iIntValue;
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        C137556cT c137556cT = oneLineComposerView.A0k;
        if (c137556cT != null) {
            c137556cT.A02("business_inbox_replies");
        }
        C137276c1 c137276c1 = oneLineComposerView.A0e;
        if (c137276c1 != null && (fbUserSession = oneLineComposerView.A0B) != null) {
            c137276c1.A02(fbUserSession, message);
            String str = oneLineComposerView.A0t;
            if ((str == null || !OneLineComposerView.A1Z.contains(str)) && (c865541d = oneLineComposerView.A0Z) != null && ((iIntValue = oneLineComposerView.A0r.intValue()) == 0 || iIntValue == 3 || iIntValue == 2 || iIntValue == 4 || iIntValue == 5)) {
                c865541d.A0Q.requestFocus();
                if (!c865541d.A0G.A04) {
                    C866241k c866241k = c865541d.A0P;
                    c866241k.A02.postDelayed(new RunnableC92944Xf(c866241k), 100L);
                }
            }
        }
        AbstractC93744aC.A0J(this).A02();
    }

    public void A1s(Message message, MediaResource mediaResource) {
        Preconditions.checkNotNull(message);
        ImmutableList immutableListA01 = C4IA.A01(message);
        Preconditions.checkNotNull(immutableListA01);
        Preconditions.checkState(!immutableListA01.isEmpty());
        MediaResource mediaResource2 = (MediaResource) C18N.A0p(immutableListA01);
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        List list = oneLineComposerView.A0w;
        oneLineComposerView.A16 = C18O.A1W(mediaResource2.A0Q, EnumC113715Vc.A04);
        if (mediaResource != null) {
            for (int i = 0; i < list.size(); i++) {
                if (AbstractC93734aB.A0r(list, i).A0G.equals(mediaResource.A0G)) {
                    list.set(i, mediaResource2);
                    break;
                }
            }
            list.add(mediaResource2);
        } else {
            list.add(mediaResource2);
        }
        this.A0B.D1G(list);
        this.A0B.CxV(C0RG.A0Y);
    }

    /* JADX WARN: Removed duplicated region for block: B:550:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0463 A[Catch: Exception -> 0x05bd, all -> 0x05bf, TryCatch #11 {all -> 0x05bf, blocks: (B:503:0x032f, B:505:0x0338, B:507:0x033e, B:509:0x0357, B:624:0x05be, B:516:0x0380, B:518:0x0396, B:519:0x03bd, B:523:0x03cb, B:525:0x03ce, B:527:0x03dc, B:606:0x0534, B:535:0x03fc, B:537:0x0411, B:539:0x0417, B:541:0x041b, B:543:0x0421, B:545:0x0443, B:551:0x0450, B:553:0x045b, B:559:0x0478, B:561:0x047c, B:565:0x048f, B:568:0x0499, B:569:0x049e, B:572:0x04a3, B:564:0x048b, B:577:0x04aa, B:579:0x04ba, B:581:0x04c0, B:583:0x04c8, B:585:0x04ce, B:587:0x04d4, B:595:0x050b, B:597:0x0511, B:598:0x0515, B:602:0x052a, B:603:0x052d, B:605:0x0531, B:599:0x0519, B:591:0x04f5, B:593:0x04fc, B:594:0x0500, B:600:0x051c, B:590:0x04de, B:556:0x0463, B:613:0x0552, B:615:0x056f, B:617:0x0583, B:619:0x0587, B:621:0x05a7, B:622:0x05ac), top: B:800:0x0324, outer: #3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0478 A[Catch: Exception -> 0x05bd, all -> 0x05bf, TryCatch #11 {all -> 0x05bf, blocks: (B:503:0x032f, B:505:0x0338, B:507:0x033e, B:509:0x0357, B:624:0x05be, B:516:0x0380, B:518:0x0396, B:519:0x03bd, B:523:0x03cb, B:525:0x03ce, B:527:0x03dc, B:606:0x0534, B:535:0x03fc, B:537:0x0411, B:539:0x0417, B:541:0x041b, B:543:0x0421, B:545:0x0443, B:551:0x0450, B:553:0x045b, B:559:0x0478, B:561:0x047c, B:565:0x048f, B:568:0x0499, B:569:0x049e, B:572:0x04a3, B:564:0x048b, B:577:0x04aa, B:579:0x04ba, B:581:0x04c0, B:583:0x04c8, B:585:0x04ce, B:587:0x04d4, B:595:0x050b, B:597:0x0511, B:598:0x0515, B:602:0x052a, B:603:0x052d, B:605:0x0531, B:599:0x0519, B:591:0x04f5, B:593:0x04fc, B:594:0x0500, B:600:0x051c, B:590:0x04de, B:556:0x0463, B:613:0x0552, B:615:0x056f, B:617:0x0583, B:619:0x0587, B:621:0x05a7, B:622:0x05ac), top: B:800:0x0324, outer: #3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x053d A[Catch: all -> 0x08d1, TryCatch #3 {all -> 0x08d1, blocks: (B:500:0x0320, B:502:0x0326, B:510:0x0363, B:512:0x036b, B:626:0x05c0, B:759:0x089c, B:760:0x089f, B:513:0x0371, B:515:0x0377, B:529:0x03df, B:531:0x03e7, B:532:0x03ed, B:534:0x03f3, B:607:0x0535, B:609:0x053d, B:610:0x0543, B:612:0x0549, B:629:0x05ca, B:631:0x05d2, B:632:0x05d8, B:634:0x05de, B:636:0x061c, B:756:0x0891, B:637:0x061f, B:639:0x0625, B:641:0x0631, B:642:0x0634, B:644:0x0638, B:674:0x06ae, B:676:0x06b6, B:671:0x06a1, B:677:0x06bc, B:679:0x06c2, B:682:0x06db, B:684:0x06e1, B:686:0x06f3, B:688:0x06fb, B:689:0x0701, B:691:0x0707, B:700:0x0754, B:702:0x075c, B:703:0x0762, B:705:0x0768, B:707:0x078a, B:709:0x0792, B:710:0x0798, B:712:0x079e, B:714:0x07af, B:715:0x07b5, B:717:0x07bb, B:739:0x0853, B:741:0x085b, B:742:0x0861, B:744:0x0867, B:752:0x088a, B:645:0x0644, B:647:0x064c, B:649:0x0652, B:652:0x065b, B:655:0x0661, B:661:0x068f, B:665:0x0696, B:666:0x0699, B:651:0x0656, B:668:0x069b, B:669:0x069f, B:635:0x05e7, B:754:0x088f, B:640:0x062e, B:680:0x06cb, B:681:0x06da, B:685:0x06ea, B:692:0x0710, B:694:0x0719, B:696:0x071f, B:698:0x0738, B:699:0x0745, B:706:0x0771, B:718:0x07c4, B:720:0x07dd, B:721:0x07e1, B:722:0x07eb, B:724:0x07f7, B:726:0x0817, B:728:0x081b, B:729:0x0821, B:731:0x0825, B:732:0x0829, B:736:0x0833, B:738:0x0841, B:745:0x0870, B:747:0x0879, B:748:0x087b, B:750:0x087f, B:503:0x032f, B:505:0x0338, B:507:0x033e, B:509:0x0357, B:624:0x05be, B:516:0x0380, B:518:0x0396, B:519:0x03bd, B:523:0x03cb, B:525:0x03ce, B:527:0x03dc, B:606:0x0534, B:535:0x03fc, B:537:0x0411, B:539:0x0417, B:541:0x041b, B:543:0x0421, B:545:0x0443, B:551:0x0450, B:553:0x045b, B:559:0x0478, B:561:0x047c, B:565:0x048f, B:568:0x0499, B:569:0x049e, B:572:0x04a3, B:564:0x048b, B:577:0x04aa, B:579:0x04ba, B:581:0x04c0, B:583:0x04c8, B:585:0x04ce, B:587:0x04d4, B:595:0x050b, B:597:0x0511, B:598:0x0515, B:602:0x052a, B:603:0x052d, B:605:0x0531, B:599:0x0519, B:591:0x04f5, B:593:0x04fc, B:594:0x0500, B:600:0x051c, B:590:0x04de, B:556:0x0463, B:613:0x0552, B:615:0x056f, B:617:0x0583, B:619:0x0587, B:621:0x05a7, B:622:0x05ac), top: B:791:0x0320, inners: #0, #1, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:741:0x085b A[Catch: all -> 0x08d1, TryCatch #3 {all -> 0x08d1, blocks: (B:500:0x0320, B:502:0x0326, B:510:0x0363, B:512:0x036b, B:626:0x05c0, B:759:0x089c, B:760:0x089f, B:513:0x0371, B:515:0x0377, B:529:0x03df, B:531:0x03e7, B:532:0x03ed, B:534:0x03f3, B:607:0x0535, B:609:0x053d, B:610:0x0543, B:612:0x0549, B:629:0x05ca, B:631:0x05d2, B:632:0x05d8, B:634:0x05de, B:636:0x061c, B:756:0x0891, B:637:0x061f, B:639:0x0625, B:641:0x0631, B:642:0x0634, B:644:0x0638, B:674:0x06ae, B:676:0x06b6, B:671:0x06a1, B:677:0x06bc, B:679:0x06c2, B:682:0x06db, B:684:0x06e1, B:686:0x06f3, B:688:0x06fb, B:689:0x0701, B:691:0x0707, B:700:0x0754, B:702:0x075c, B:703:0x0762, B:705:0x0768, B:707:0x078a, B:709:0x0792, B:710:0x0798, B:712:0x079e, B:714:0x07af, B:715:0x07b5, B:717:0x07bb, B:739:0x0853, B:741:0x085b, B:742:0x0861, B:744:0x0867, B:752:0x088a, B:645:0x0644, B:647:0x064c, B:649:0x0652, B:652:0x065b, B:655:0x0661, B:661:0x068f, B:665:0x0696, B:666:0x0699, B:651:0x0656, B:668:0x069b, B:669:0x069f, B:635:0x05e7, B:754:0x088f, B:640:0x062e, B:680:0x06cb, B:681:0x06da, B:685:0x06ea, B:692:0x0710, B:694:0x0719, B:696:0x071f, B:698:0x0738, B:699:0x0745, B:706:0x0771, B:718:0x07c4, B:720:0x07dd, B:721:0x07e1, B:722:0x07eb, B:724:0x07f7, B:726:0x0817, B:728:0x081b, B:729:0x0821, B:731:0x0825, B:732:0x0829, B:736:0x0833, B:738:0x0841, B:745:0x0870, B:747:0x0879, B:748:0x087b, B:750:0x087f, B:503:0x032f, B:505:0x0338, B:507:0x033e, B:509:0x0357, B:624:0x05be, B:516:0x0380, B:518:0x0396, B:519:0x03bd, B:523:0x03cb, B:525:0x03ce, B:527:0x03dc, B:606:0x0534, B:535:0x03fc, B:537:0x0411, B:539:0x0417, B:541:0x041b, B:543:0x0421, B:545:0x0443, B:551:0x0450, B:553:0x045b, B:559:0x0478, B:561:0x047c, B:565:0x048f, B:568:0x0499, B:569:0x049e, B:572:0x04a3, B:564:0x048b, B:577:0x04aa, B:579:0x04ba, B:581:0x04c0, B:583:0x04c8, B:585:0x04ce, B:587:0x04d4, B:595:0x050b, B:597:0x0511, B:598:0x0515, B:602:0x052a, B:603:0x052d, B:605:0x0531, B:599:0x0519, B:591:0x04f5, B:593:0x04fc, B:594:0x0500, B:600:0x051c, B:590:0x04de, B:556:0x0463, B:613:0x0552, B:615:0x056f, B:617:0x0583, B:619:0x0587, B:621:0x05a7, B:622:0x05ac), top: B:791:0x0320, inners: #0, #1, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:783:0x091b A[PHI: r2
      0x091b: PHI (r2v7 java.lang.String) = (r2v1 java.lang.String), (r2v23 java.lang.String) binds: [B:775:0x08eb, B:472:0x0263] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1t(MessagesCollection messagesCollection, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities, C60X c60x, String str, boolean z) throws Resources.NotFoundException {
        String str2;
        C180208df c180208df;
        boolean z2;
        String str3;
        long j;
        int i;
        EBB ebb;
        Integer num;
        Long lValueOf;
        ThreadKey threadKey2;
        long j2;
        int i2;
        int i3;
        ThreadSummary threadSummary2;
        boolean z3;
        C180248dk c180248dk;
        long j3;
        ThreadKey threadKey3;
        UserKey userKeyA00;
        UserKey userKeyA002;
        Integer num2;
        boolean zA0F;
        C180058dK c180058dKAfS;
        C180058dK c180058dKA00;
        if (!this.A0r || this.mView == null || !isAdded()) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            if (threadKey == null) {
                c180208df = null;
            } else {
                HashSet hashSet = new HashSet();
                ImmutableList.m410of();
                str2 = "threadCapabilities";
                if (capabilities == null) {
                    C2N6.A07(capabilities, str2);
                } else if (c60x != null) {
                    if (!hashSet.contains("xappThreadSummary")) {
                        HashSet hashSet2 = new HashSet(hashSet);
                        hashSet = hashSet2;
                        hashSet2.add("xappThreadSummary");
                    }
                    c180208df = new C180208df(null, messagesCollection, threadKey, threadSummary, user, capabilities, c60x, immutableListM410of, hashSet, z);
                } else {
                    C2N6.A07(c60x, "xappThreadSummary");
                }
            }
            this.A0m = c180208df;
            return;
        }
        Preconditions.checkNotNull(threadKey);
        int iHashCode = threadKey.A0z().hashCode();
        if (threadSummary != null) {
            z2 = true;
            str3 = "composer_update_thread_start";
        } else {
            z2 = false;
            str3 = "composer_update_thread_no_thread_summary_start";
        }
        C0M4 c0m4 = this.A1E;
        AbstractC93734aB.A0f(c0m4).A0S(iHashCode, str3);
        C0M4 c0m42 = this.A16;
        C138636eT c138636eT = (C138636eT) c0m42.get();
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = this.A0K;
        C24750yX.A0G(composerInitParamsSpec$ComposerLaunchSource, 1);
        String strName = composerInitParamsSpec$ComposerLaunchSource.name();
        int iA03 = iHashCode + AbstractC93734aB.A03(strName);
        int i4 = z2 ? 5505241 : 5505242;
        C0M4 c0m43 = c138636eT.A01.A00;
        C18N.A0W(c0m43).markerStart(i4, iA03);
        C18N.A0W(c0m43).markerAnnotate(i4, iA03, "composer_source", strName);
        C0M4 c0m44 = this.A1F;
        synchronized (c0m44.get()) {
        }
        C25W.A01(null, new ComposerOnCreateLayoutStart(iHashCode));
        ThreadKey threadKeyA0W = AbstractC93754aD.A0W(this);
        boolean zEquals = threadKey.equals(threadKeyA0W);
        C180208df c180208df2 = this.A0I;
        ThreadSummary threadSummary3 = c180208df2 != null ? c180208df2.A02 : null;
        A09();
        if (!zEquals) {
            if (threadKeyA0W != null) {
                this.A1y.A02();
            }
            this.A1y.A03(threadKey);
            A0B();
            this.A0R = null;
        }
        C0M4 c0m45 = this.A0i;
        Preconditions.checkNotNull(c0m45);
        C179828co c179828co = (C179828co) c0m45.get();
        int iHashCode2 = hashCode();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("event", "composeFragment.setThread");
        jsonObject.addProperty("reason", str);
        jsonObject.addProperty("id", Integer.valueOf(iHashCode2));
        jsonObject.addProperty("old_thread_key", threadKeyA0W != null ? threadKeyA0W.toString() : null);
        jsonObject.addProperty("thread_key", threadKey.toString());
        jsonObject.addProperty("timestampMS", Long.valueOf(((InterfaceC17960lN) c179828co.A00.A00.get()).now()));
        String string = jsonObject.toString();
        C24750yX.A0C(string);
        C179828co.A00(c179828co, string);
        C131646Hq c131646Hq = (C131646Hq) this.A1n.get();
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        c131646Hq.A00(fbUserSession, threadKey).D5P(capabilities);
        Context context = getContext();
        FbUserSession fbUserSession2 = this.A00;
        AnonymousClass066.A00(fbUserSession2);
        AbstractC90674Kz abstractC90674Kz = this.A0y;
        EBB ebb2 = this.A1a;
        EnumC179928d3 enumC179928d3 = EnumC179928d3.A04;
        C136746b2 c136746b2 = this.A1x;
        C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        C136756b3 c136756b3 = this.A1X;
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource2 = this.A0K;
        InterfaceC165107nL interfaceC165107nL = this.A0S;
        InterfaceC187048r6 interfaceC187048r6 = this.A0P;
        Preconditions.checkNotNull(interfaceC187048r6);
        C179938d4 c179938d4A00 = C179938d4.A00(context, childFragmentManager, fbUserSession2, abstractC90674Kz, c136746b2, c136756b3, composerInitParamsSpec$ComposerLaunchSource2, ebb2, enumC179928d3, threadKey, threadSummary, interfaceC187048r6.B0P(), interfaceC165107nL, capabilities, "MoreDrawer");
        Context context2 = getContext();
        FbUserSession fbUserSession3 = this.A00;
        AnonymousClass066.A00(fbUserSession3);
        EnumC179928d3 enumC179928d32 = EnumC179928d3.A02;
        C0X0 childFragmentManager2 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource3 = this.A0K;
        InterfaceC165107nL interfaceC165107nL2 = this.A0S;
        InterfaceC187048r6 interfaceC187048r62 = this.A0P;
        Preconditions.checkNotNull(interfaceC187048r62);
        C179938d4 c179938d4A002 = C179938d4.A00(context2, childFragmentManager2, fbUserSession3, abstractC90674Kz, c136746b2, c136756b3, composerInitParamsSpec$ComposerLaunchSource3, ebb2, enumC179928d32, threadKey, threadSummary, interfaceC187048r62.B0P(), interfaceC165107nL2, capabilities, "ActionBar");
        Context context3 = getContext();
        FbUserSession fbUserSession4 = this.A00;
        AnonymousClass066.A00(fbUserSession4);
        EnumC179928d3 enumC179928d33 = EnumC179928d3.A03;
        C0X0 childFragmentManager3 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource4 = this.A0K;
        InterfaceC165107nL interfaceC165107nL3 = this.A0S;
        InterfaceC187048r6 interfaceC187048r63 = this.A0P;
        Preconditions.checkNotNull(interfaceC187048r63);
        C179938d4 c179938d4A003 = C179938d4.A00(context3, childFragmentManager3, fbUserSession4, abstractC90674Kz, c136746b2, c136756b3, composerInitParamsSpec$ComposerLaunchSource4, ebb2, enumC179928d33, threadKey, threadSummary, interfaceC187048r63.B0P(), interfaceC165107nL3, capabilities, "EditorAction");
        C137006bS c137006bS = this.A0J;
        c137006bS.A01 = null;
        c137006bS.A02.clear();
        c137006bS.A00 = c179938d4A00;
        C136996bR c136996bR = this.A0E;
        FbUserSession fbUserSession5 = this.A00;
        AnonymousClass066.A00(fbUserSession5);
        c136996bR.A01(fbUserSession5, c179938d4A002, threadSummary, A0b());
        C137016bT c137016bT = this.A0D;
        c137016bT.A00 = c179938d4A003;
        c137016bT.A01.clear();
        if (threadKeyA0W == null) {
            C137016bT c137016bT2 = this.A0D;
            C179938d4 c179938d4 = c137016bT2.A00;
            if (c179938d4 != null) {
                String[] strArrB1f = c179938d4.A00.A00.B1f();
                int length = strArrB1f.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    String str4 = strArrB1f[i5];
                    C179938d4 c179938d42 = c137016bT2.A00;
                    if (c179938d42 == null || !c179938d42.A00.A00.BaS(str4)) {
                        i5++;
                    } else if (str4 == null || (c180058dKA00 = c137016bT2.A00(str4)) == null) {
                        break;
                    } else {
                        this.A0B.D9j(c180058dKA00);
                    }
                }
            } else {
                ((OneLineComposerView) this.A0B).A0U.setEnabled(false);
            }
        }
        if (threadSummary != null && (threadSummary3 == null || !threadSummary.A0i.equals(threadSummary3.A0i))) {
            ((Handler) this.A1k.get()).postDelayed(new Runnable() { // from class: X.8hy
                public static final String __redex_internal_original_name = "ComposeFragment$$ExternalSyntheticLambda2";
                public final /* synthetic */ ThreadSummary A01;

                public /* synthetic */ RunnableC182288hy(ThreadSummary threadSummary4) {
                    threadSummary = threadSummary4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C136646ar c136646ar = this.A00;
                    ThreadSummary threadSummary4 = threadSummary;
                    if (C2P5.A0G(threadSummary4) || !threadSummary4.A29 || C2P5.A0H(threadSummary4)) {
                        return;
                    }
                    C0M4 c0m46 = c136646ar.A1B;
                    C141896kN c141896kN = (C141896kN) c0m46.get();
                    FbUserSession fbUserSession6 = c136646ar.A00;
                    Preconditions.checkNotNull(fbUserSession6);
                    ThreadKey threadKey4 = threadSummary4.A0i;
                    if (c141896kN.A04(fbUserSession6, threadKey4)) {
                        c136646ar.A1h();
                        ((C141896kN) c0m46.get()).A03(c136646ar.A00, threadKey4);
                    }
                }
            }, 100L);
        }
        C136996bR c136996bR2 = this.A0E;
        ImmutableList immutableListBuild = c136996bR2.A02;
        if (immutableListBuild == null) {
            C179938d4 c179938d43 = c136996bR2.A01;
            if (c179938d43 == null) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                InterfaceC1518878t interfaceC1518878t = c179938d43.A00.A00;
                C09U c09uA00 = C09T.A00(interfaceC1518878t.B1f());
                int i6 = 0;
                while (c09uA00.hasNext()) {
                    String str5 = (String) c09uA00.next();
                    if (i6 >= c136996bR2.A00) {
                        break;
                    }
                    if (str5 == null) {
                        C24750yX.A0F(str5);
                    }
                    if (AbstractC180128dW.A00(c179938d43, str5, c136996bR2.A06) && (c180058dKAfS = interfaceC1518878t.AfS(str5)) != null) {
                        builder.add((Object) c180058dKAfS);
                        i6++;
                    }
                }
                immutableListBuild = builder.build();
            }
            C24750yX.A0C(immutableListBuild);
            c136996bR2.A02 = immutableListBuild;
        }
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource5 = this.A0K;
        HashSet hashSet3 = new HashSet();
        ImmutableList.m410of();
        str2 = "threadCapabilities";
        if (capabilities != null) {
            if (c60x != null) {
                if (!hashSet3.contains("xappThreadSummary")) {
                    HashSet hashSet4 = new HashSet(hashSet3);
                    hashSet3 = hashSet4;
                    hashSet4.add("xappThreadSummary");
                }
                this.A0I = new C180208df(composerInitParamsSpec$ComposerLaunchSource5, messagesCollection, threadKey, threadSummary4, user, capabilities, c60x, immutableListBuild, hashSet3, false);
                C137126bg c137126bg = this.A0N;
                Preconditions.checkNotNull(c137126bg);
                C180208df c180208df3 = this.A0I;
                C137116bf c137116bf = c137126bg.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c137116bf.A0r;
                c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onThreadUpdated");
                try {
                    try {
                        if (C137116bf.A04(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.bmop.bmopcomposerlifecycle.BmopComposerLifeCycleImplementation", "onThreadUpdated");
                            try {
                                BmopComposerLifeCycleImplementation bmopComposerLifeCycleImplementation = c137116bf.A03;
                                C24750yX.A0G(c180208df3, 0);
                                User user2 = c180208df3.A03;
                                if (user2 != null && user2.A0D()) {
                                    C187738sR c187738sR = new C187738sR(c180208df3, bmopComposerLifeCycleImplementation, 3);
                                    C183378k1 c183378k1 = new C183378k1((C4GJ) AbstractC29061Hl.A06(bmopComposerLifeCycleImplementation.A01, 16585));
                                    String str6 = user2.A17;
                                    if (str6 != null) {
                                        c183378k1.A01(new C8t1(c183378k1, c187738sR, str6, 1), Long.parseLong(str6));
                                    }
                                }
                                long j4 = c1ye.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (C137116bf.A09(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.stax.core.lifecycle.StaxComposerLifecycleImplementation", "onThreadUpdated");
                            StaxComposerLifecycleImplementation staxComposerLifecycleImplementation = c137116bf.A08;
                            C24750yX.A0G(c180208df3, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316765986565651L)) {
                                C137226br c137226br = staxComposerLifecycleImplementation.A06;
                                c137226br.ARf(new DataSourceComposerEvent(c180208df3.A00(), false, false));
                                Capabilities capabilities2 = c180208df3.A04;
                                C24750yX.A0C(capabilities2);
                                C146846tF c146846tF = (C146846tF) ((InterfaceC146816tC) c137226br.composerController$delegate.getValue());
                                AbstractC93754aD.A14(c146846tF.A07.A00);
                                boolean z4 = false;
                                synchronized (c146846tF.A0A) {
                                    try {
                                        if (!C24750yX.areEqual(c146846tF.A0I, capabilities2)) {
                                            c146846tF.A0I = capabilities2;
                                            z4 = true;
                                            c146846tF.A0J = true;
                                        }
                                    } finally {
                                    }
                                }
                                if (z4) {
                                    c146846tF.ARd(new DataSourceComposerEvent(capabilities2, false, false));
                                }
                            }
                            if (zA0F) {
                                C0CT.A00(c1ye.A00, 820237276);
                            }
                        }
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
                    if (C137116bf.A0D(c137116bf)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.presence.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation", "onThreadUpdated");
                        TypingIndicatorComposerLifecycleImplementation typingIndicatorComposerLifecycleImplementation = c137116bf.A0I;
                        C24750yX.A0G(c180208df3, 0);
                        C180228di c180228di = (C180228di) typingIndicatorComposerLifecycleImplementation.A03.getValue();
                        FbUserSession fbUserSession6 = typingIndicatorComposerLifecycleImplementation.A00;
                        ThreadSummary threadSummary4 = c180208df3.A02;
                        if (threadSummary4 == null) {
                            z3 = true;
                            threadKey3 = c180208df3.A01;
                            C24750yX.A0C(threadKey3);
                            if (!threadKey3.A1L() || threadKey3.A1P()) {
                                if (!z3) {
                                    if (C18N.A1V(C1DO.A0A, C273418w.A09(c180228di.A02), 36310482449858940L)) {
                                        C180248dk c180248dk2 = c180228di.A00;
                                        if (c180248dk2 != null) {
                                            Object objA05 = C273318u.A05(c180248dk2.A03, 66271);
                                            UserKey userKey = c180248dk2.A0A;
                                            boolean zEquals2 = userKey == null ? false : userKey.equals(objA05);
                                            boolean zEquals3 = c180248dk2.A07.equals(threadKey3);
                                            if (zEquals2 && zEquals3) {
                                                C180248dk c180248dk3 = c180228di.A00;
                                                C24750yX.A0F(c180248dk3);
                                                synchronized (c180248dk3) {
                                                    try {
                                                        c180248dk3.A00 = 0L;
                                                    } finally {
                                                    }
                                                }
                                            }
                                        }
                                        C180238dj c180238dj = (C180238dj) c180228di.A01.A00.get();
                                        if (ThreadKey.A0q(threadKey3) || ThreadKey.A0k(threadKey3)) {
                                            userKeyA00 = UserKey.A00(Long.valueOf(threadKey3.A05));
                                            userKeyA002 = UserKey.A00(Long.valueOf(threadKey3.A02));
                                            num2 = C0RG.A00;
                                        } else {
                                            userKeyA002 = null;
                                            if (ThreadKey.A0m(threadKey3) || threadKey3.A1P() || ThreadKey.A0a(threadKey3) || ThreadKey.A0j(threadKey3)) {
                                                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                C24750yX.A0C(contextA00);
                                                userKeyA00 = (UserKey) AbstractC272018e.A07(contextA00, 66271);
                                                num2 = C0RG.A01;
                                            } else {
                                                userKeyA00 = null;
                                                num2 = null;
                                            }
                                        }
                                        C186188pa c186188pa = c180238dj.A00;
                                        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                        AbstractC272018e.A0F(c186188pa);
                                        try {
                                            c180248dk = new C180248dk(contextA002, fbUserSession6, threadKey3, userKeyA00, userKeyA002, num2);
                                            AbstractC272018e.A0D();
                                            c180228di.A00 = c180248dk;
                                        } catch (Throwable th2) {
                                            AbstractC272018e.A0D();
                                            throw th2;
                                        }
                                    }
                                }
                                j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            }
                        } else if (AbstractC77633j9.A00(threadSummary4) || !threadSummary4.A29 || C2P5.A0G(threadSummary4)) {
                            c180248dk = null;
                            c180228di.A00 = c180248dk;
                            j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                            }
                        } else {
                            int size = threadSummary4.A1B.size();
                            c180228di.A02.A00.get();
                            long jAxU = ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36591957426700593L);
                            int i7 = (int) jAxU;
                            z3 = false;
                            if (size > (((long) i7) == jAxU ? i7 : 75)) {
                            }
                            threadKey3 = c180208df3.A01;
                            C24750yX.A0C(threadKey3);
                            if (!threadKey3.A1L()) {
                                if (!z3) {
                                }
                                j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                }
                            }
                        }
                        C0CT.A00(j, i);
                        throw th;
                    }
                    if (C137116bf.A0A(c137116bf)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.magicwords.consumption.composerlifecycle.MagicWordsComposerLifecycle", "onThreadUpdated");
                        MagicWordsComposerLifecycle magicWordsComposerLifecycle = c137116bf.A0C;
                        C24750yX.A0G(c180208df3, 0);
                        C0M4 c0m46 = magicWordsComposerLifecycle.A02.A00;
                        c0m46.get();
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099540891071L)) {
                            c0m46.get();
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099541153216L) && (threadSummary2 = c180208df3.A02) != null) {
                                ThreadKey threadKey4 = c180208df3.A01;
                                C24750yX.A0C(threadKey4);
                                C140356hT c140356hT = (C140356hT) AbstractC93744aC.A0e(magicWordsComposerLifecycle.A01, 164082);
                                ImmutableMap immutableMapA00 = C27758D2t.A00((C27758D2t) C273418w.A0D(magicWordsComposerLifecycle.A03));
                                ImmutableMap immutableMap = threadSummary2.A1I;
                                if (immutableMap == null) {
                                    immutableMap = RegularImmutableMap.A03;
                                    C24750yX.A0C(immutableMap);
                                }
                                C24750yX.A0G(immutableMap, 1);
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.putAll(immutableMap);
                                mapA0w.putAll(immutableMapA00);
                                c140356hT.A00(threadKey4, mapA0w);
                            }
                        }
                        long j5 = c1ye.A00;
                        if (Systrace.A0F(j5)) {
                            C0CT.A00(j5, 820237276);
                        }
                    }
                    try {
                        if (C137116bf.A06(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.suggestedreply.composerlifecyclewatcher.SuggestedReplyComposerLifecycleWatcher", "onThreadUpdated");
                            try {
                                Context context4 = c137116bf.A0j;
                                AbstractC90674Kz abstractC90674Kz2 = c137116bf.A0n;
                                FbUserSession fbUserSession7 = c137116bf.A0l;
                                EBB ebb3 = c137116bf.A0q;
                                InterfaceC161447h8 interfaceC161447h8 = c137116bf.A0o;
                                C24750yX.A0G(c180208df3, 0);
                                C18Q.A0J(1, context4, abstractC90674Kz2, fbUserSession7, ebb3);
                                C24750yX.A0G(interfaceC161447h8, 5);
                                C41858Jqd c41858Jqd = (C41858Jqd) abstractC90674Kz2.A00(115341);
                                ThreadSummary threadSummary5 = c180208df3.A02;
                                AbstractC29281Ij.A0A(((OneLineComposerView) ((C136686aw) interfaceC161447h8).A00).A0Z.A0P.A01().A00);
                                C41858Jqd.A01(fbUserSession7, c41858Jqd, ebb3, threadSummary5);
                                C18P.A18(c1ye);
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }
                        if (C137116bf.A05(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher", "onThreadUpdated");
                            C24750yX.A0G(c180208df3, 0);
                            C18P.A18(c1ye);
                        }
                        if (c137116bf.A0L == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.composer.liveupdatedmentions.LiveUpdatedMentionsComposerLifecycle");
                            try {
                                try {
                                    if (c137116bf.A0m.BZU("com.facebook.messaging.composer.plugins.liveupdatedmentions.LiveUpdatedMentionsKillSwitch") == null && (((i3 = AbstractC180328ds.A00) != (i2 = C1Y5.A00) || AbstractC180328ds.A01 == null) && (AbstractC180328ds.A01 == null || i3 != i2))) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A03("messaging.composer.liveupdatedmentions.LiveUpdatedMentionsKillSwitch");
                                        try {
                                            try {
                                                Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                C24750yX.A0C(contextA003);
                                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA003, 65552);
                                                FbUserSession fbUserSession8 = C19p.A07;
                                                C1BN.A06(interfaceC90234Iy);
                                                AbstractC180328ds.A01 = false;
                                                AbstractC180328ds.A00 = i2;
                                                c1ye.A01();
                                            } catch (Exception e3) {
                                                throw e3;
                                            }
                                        } catch (Throwable th3) {
                                            c1ye.A01();
                                            throw th3;
                                        }
                                    }
                                    c137116bf.A0L = C1Y5.A03;
                                    long j6 = c1ye.A00;
                                    if (Systrace.A0F(j6)) {
                                        C0CT.A00(j6, -1763805368);
                                    }
                                } catch (Exception e4) {
                                    c137116bf.A0L = C1Y5.A03;
                                    throw e4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                            }
                        }
                        if (c137116bf.A0L != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.liveupdatedmentions.LiveUpdatedMentionsComposerLifecycle", "onThreadUpdated");
                            C24750yX.A0G(c180208df3, 0);
                            C24750yX.A0C(c180208df3.A01);
                            throw AnonymousClass001.A0R("observedThreadKey");
                        }
                        if (C137116bf.A07(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.events.composerlifecycle.CommunityMessagingEventComposerLifecycleImplementation", "onThreadUpdated");
                            CommunityMessagingEventComposerLifecycleImplementation communityMessagingEventComposerLifecycleImplementation = c137116bf.A05;
                            C24750yX.A0G(c180208df3, 0);
                            communityMessagingEventComposerLifecycleImplementation.A00 = c180208df3.A02;
                            long j7 = c1ye.A00;
                            if (Systrace.A0F(j7)) {
                                C0CT.A00(j7, 820237276);
                            }
                        }
                        if (C137116bf.A03(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation", "onThreadUpdated");
                            PersistentNavigationComposerLifecycleImplementation persistentNavigationComposerLifecycleImplementation = c137116bf.A02;
                            C24750yX.A0G(c180208df3, 0);
                            User user3 = c180208df3.A03;
                            if (user3 == null || !user3.A0D()) {
                                ((C137826cw) persistentNavigationComposerLifecycleImplementation.A02.A00.get()).A01(persistentNavigationComposerLifecycleImplementation.A00);
                            } else {
                                C22406Al6 c22406Al6 = new C22406Al6(persistentNavigationComposerLifecycleImplementation, 7);
                                C183378k1 c183378k12 = new C183378k1((C4GJ) AbstractC29061Hl.A06(persistentNavigationComposerLifecycleImplementation.A00, 16585));
                                String str7 = user3.A17;
                                if (str7 != null) {
                                    c183378k12.A01(new C8t1(c183378k12, c22406Al6, str7, 0), Long.parseLong(str7));
                                }
                            }
                            long j8 = c1ye.A00;
                            if (Systrace.A0F(j8)) {
                                C0CT.A00(j8, 820237276);
                            }
                        }
                        if (C137116bf.A08(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.composer.avatar.stickersuggestions.composerlifecycle.StickerSuggestionsComposerLifecycleImplementation", "onThreadUpdated");
                            StickerSuggestionsComposerLifecycleImplementation stickerSuggestionsComposerLifecycleImplementation = c137116bf.A06;
                            C24750yX.A0G(c180208df3, 0);
                            StickerSuggestionsController stickerSuggestionsController = (StickerSuggestionsController) stickerSuggestionsComposerLifecycleImplementation.A02.A00.get();
                            ThreadKey threadKey5 = c180208df3.A01;
                            C24750yX.A0C(threadKey5);
                            stickerSuggestionsController.A06(stickerSuggestionsComposerLifecycleImplementation.A00, threadKey5);
                            long j9 = c1ye.A00;
                            if (Systrace.A0F(j9)) {
                                C0CT.A00(j9, 820237276);
                            }
                        }
                        if (C137116bf.A02(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.business.ads.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher", "onThreadUpdated");
                            long j10 = c1ye.A00;
                            if (Systrace.A0F(j10)) {
                                C0CT.A00(j10, 820237276);
                            }
                        }
                        if (C137116bf.A0E(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.composerlifecycle.TextOnlyComposerLifeCycleImplementation", "onThreadUpdated");
                            TextOnlyComposerLifeCycleImplementation textOnlyComposerLifeCycleImplementation = c137116bf.A0J;
                            C24750yX.A0G(c180208df3, 0);
                            C0M4 c0m47 = textOnlyComposerLifeCycleImplementation.A02.A00;
                            C141176j1 c141176j1 = (C141176j1) c0m47.get();
                            FbUserSession fbUserSession9 = textOnlyComposerLifeCycleImplementation.A00;
                            ThreadSummary threadSummary6 = c180208df3.A02;
                            if (c141176j1.A04(threadSummary6)) {
                                ebb = textOnlyComposerLifeCycleImplementation.A05;
                                num = C0RG.A1G;
                            } else {
                                if (((C141176j1) c0m47.get()).A02(fbUserSession9, threadSummary6)) {
                                    EBB ebb4 = textOnlyComposerLifeCycleImplementation.A05;
                                    ebb4.CxZ("");
                                    C136646ar c136646ar = ((C136726b0) ebb4).A00;
                                    c136646ar.A1d();
                                    c136646ar.A0B.CxV(C0RG.A0C);
                                    C21049A0a c21049A0a = (C21049A0a) C273418w.A0D(textOnlyComposerLifeCycleImplementation.A01);
                                    String string2 = null;
                                    if (threadSummary6 == null || (threadKey2 = threadSummary6.A0i) == null) {
                                        lValueOf = null;
                                        if (threadSummary6 != null) {
                                        }
                                        C21049A0a.A00(EnumC198489Zf.A0A, c21049A0a, lValueOf, string2);
                                    } else {
                                        lValueOf = Long.valueOf(threadKey2.A02);
                                    }
                                    ThreadKey threadKey6 = threadSummary6.A0i;
                                    if (threadKey6 != null) {
                                        string2 = threadKey6.toString();
                                    }
                                    C21049A0a.A00(EnumC198489Zf.A0A, c21049A0a, lValueOf, string2);
                                } else if (((OneLineComposerView) ((C136686aw) textOnlyComposerLifeCycleImplementation.A03).A00).A0r == C0RG.A1G) {
                                    ebb = textOnlyComposerLifeCycleImplementation.A05;
                                    ((OneLineComposerView) ((C136726b0) ebb).A00.A0B).A0Z.A0B = false;
                                    num = C0RG.A0C;
                                }
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                            ((C136726b0) ebb).A00.A0B.CxV(num);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        }
                        if (C137116bf.A0C(c137116bf)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.spam.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher", "onThreadUpdated");
                            BusinessInboxSpamComposerLifecycleWatcher businessInboxSpamComposerLifecycleWatcher = c137116bf.A0H;
                            C24750yX.A0G(c180208df3, 0);
                            ThreadSummary threadSummary7 = c180208df3.A02;
                            if ((threadSummary7 != null ? threadSummary7.A0c : null) == EnumC28011By.A0T) {
                                businessInboxSpamComposerLifecycleWatcher.A00.CgE(null, "business_inbox_spam_instruction");
                            }
                            C18P.A18(c1ye);
                        }
                        c1ye.A00();
                        C0M4 c0m48 = this.A14;
                        C137416cF c137416cF = (C137416cF) c0m48.get();
                        if (!C24750yX.areEqual(c137416cF.A02, threadKey)) {
                            c137416cF.A05 = false;
                            c137416cF.A06 = false;
                        }
                        A0F(c0m44, c0m4, c0m42, c0m48, this, ebb2, c137416cF, threadKey, threadSummary4, z ? 1 : 0, iHashCode, zEquals ? 1 : 0);
                        return;
                    } finally {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                        }
                        i = 820237276;
                    }
                } catch (Throwable th5) {
                    c1ye.A00();
                    throw th5;
                }
            } else {
                C2N6.A07(c60x, "xappThreadSummary");
            }
        }
        throw C0RU.createAndThrow();
    }

    public void A1u(C7RM c7rm) {
        String str;
        long j;
        C180208df c180208df = this.A0I;
        if (c180208df == null || (str = c7rm.A03) == null) {
            return;
        }
        ThreadKey threadKey = c180208df.A01;
        long jA02 = A02(this);
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A1E.get();
        C5QV c5qv = C5QV.A0E;
        messagingPerformanceLogger.A0d(threadKey, str, "hotlike", c5qv.toString(), A01(this), jA02, A06(this).longValue(), AbstractC93744aC.A1S(this));
        C137176bl c137176bl = this.A0F;
        String strA00 = C137176bl.A00(c137176bl);
        Message messageA0g = null;
        messageA0g = null;
        messageA0g = null;
        if (strA00 != null) {
            C137206bo c137206bo = c137176bl.A00;
            if (c137206bo == null) {
                C24750yX.A0O("extension");
                throw C0RU.createAndThrow();
            }
            C137196bn c137196bn = c137206bo.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137196bn.A06;
            c1ye.A05("messaging.composer.hotlike.HotLikeExtensionInterfaceSpec", "getHotLikeMessage");
            try {
                try {
                    try {
                        if (strA00.equals("avatar_hot_like") && C137196bn.A00(c137196bn)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.avatar.hotlike.impl.HotLikeAvatarExtensionImplementation", "getHotLikeMessage");
                            HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation = c137196bn.A01;
                            C146096ru c146096ru = (C146096ru) C273418w.A0D(hotLikeAvatarExtensionImplementation.A03);
                            String str2 = c7rm.A01;
                            BWS bwsA01 = c146096ru.A01(str2);
                            C180208df c180208dfA00 = C136696ax.A00(hotLikeAvatarExtensionImplementation.A08);
                            ThreadKey threadKey2 = c180208dfA00 != null ? c180208dfA00.A01 : null;
                            String strAaj = hotLikeAvatarExtensionImplementation.A07.A00.A0P.Aaj();
                            if (bwsA01 != null && bwsA01.f1127id != null && strAaj != null && !AbstractC18130li.A0Q(strAaj)) {
                                A6P a6p = (A6P) C273418w.A0D(hotLikeAvatarExtensionImplementation.A06);
                                FbUserSession fbUserSession = hotLikeAvatarExtensionImplementation.A02;
                                String str3 = bwsA01.f1127id;
                                String str4 = bwsA01.templateName;
                                String str5 = bwsA01.instructionKeyName;
                                String str6 = c7rm.A03;
                                String str7 = c7rm.A01;
                                if (str7 == null) {
                                    str7 = "\u1f44d";
                                }
                                C03R c03rA17 = C18N.A17("avatar_hot_like_emoji", str7);
                                String str8 = c7rm.A00;
                                if (str8 == null) {
                                    str8 = "small";
                                }
                                LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA17, C18N.A17("avatar_hot_like_size", str8));
                                String str9 = (String) linkedHashMapA07.get("avatar_hot_like_emoji");
                                String strA17 = AbstractC93734aB.A17("avatar_hot_like_size", linkedHashMapA07);
                                ((C208559vc) a6p.A02.get()).A00(C0RG.A0Y, str9, str5, str4, strA17 == null ? "" : strA17);
                                C5QF c5qfA05 = A6P.A05(fbUserSession, threadKey2, a6p, str6, 0L);
                                c5qfA05.A1w = str3;
                                c5qfA05.A1y = strA17;
                                c5qfA05.A09(new SecretString(AbstractC93734aB.A17("avatar_hot_like_emoji", linkedHashMapA07)));
                                c5qfA05.A0K(ImmutableMap.copyOf((Map) linkedHashMapA07));
                                messageA0g = AbstractC93734aB.A0g(c5qfA05);
                            } else if (str2 == null || str2.length() == 0) {
                                C5QF c5qfA052 = A6P.A05(hotLikeAvatarExtensionImplementation.A02, threadKey2, (A6P) C273418w.A0D(hotLikeAvatarExtensionImplementation.A06), c7rm.A03, 0L);
                                c5qfA052.A1w = c7rm.A02;
                                messageA0g = AbstractC93734aB.A0g(c5qfA052);
                            } else {
                                messageA0g = A6P.A07(hotLikeAvatarExtensionImplementation.A02, threadKey2, (A6P) C273418w.A0D(hotLikeAvatarExtensionImplementation.A06), c7rm);
                            }
                            C24750yX.A0F(messageA0g);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (strA00.equals("base_hot_like") && C137196bn.A01(c137196bn)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.composer.hotlike.base.impl.HotLikeBaseExtensionImplementation", "getHotLikeMessage");
                            HotLikeBaseExtensionImplementation hotLikeBaseExtensionImplementation = c137196bn.A02;
                            C180208df c180208dfA002 = C136696ax.A00(hotLikeBaseExtensionImplementation.A08);
                            ThreadKey threadKey3 = c180208dfA002 != null ? c180208dfA002.A01 : null;
                            String str10 = c7rm.A01;
                            if (str10 == null || str10.length() == 0) {
                                C5QF c5qfA053 = A6P.A05(hotLikeBaseExtensionImplementation.A02, threadKey3, (A6P) C273418w.A0D(hotLikeBaseExtensionImplementation.A06), c7rm.A03, 0L);
                                c5qfA053.A1w = c7rm.A02;
                                messageA0g = AbstractC93734aB.A0g(c5qfA053);
                            } else {
                                messageA0g = A6P.A07(hotLikeBaseExtensionImplementation.A02, threadKey3, (A6P) C273418w.A0D(hotLikeBaseExtensionImplementation.A06), c7rm);
                            }
                            C24750yX.A0F(messageA0g);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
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
        if (messageA0g == null) {
            C18960nH.A0E(__redex_internal_original_name, "No outgoing message provided to send hot like message");
            return;
        }
        if (jA02 > 0) {
            C5QF c5qf = new C5QF(messageA0g);
            c5qf.A02 = jA02;
            messageA0g = AbstractC93734aB.A0g(c5qf);
        }
        A1n(c5qv, messageA0g);
        A0L(this);
    }

    public void A1v(C181768gz c181768gz) {
        int iBCP;
        int i;
        Drawable drawable;
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 != null) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n2;
            oneLineComposerView.A0n = c181768gz;
            C84583wT c84583wT = c181768gz.A00;
            ThreadThemeInfo threadThemeInfo = c181768gz.A02;
            MigColorScheme migColorScheme = c181768gz.A01.A0E;
            C24750yX.A0C(migColorScheme);
            int iA03 = c84583wT.A03(migColorScheme, threadThemeInfo);
            C181768gz c181768gz2 = oneLineComposerView.A0n;
            ThreadThemeInfo threadThemeInfo2 = c181768gz2.A02;
            MigColorScheme migColorScheme2 = c181768gz2.A01.A0E;
            C24750yX.A0C(migColorScheme2);
            if (threadThemeInfo2 == null || (iBCP = threadThemeInfo2.A06) == 0) {
                iBCP = migColorScheme2.BCP();
            }
            C181768gz c181768gz3 = oneLineComposerView.A0n;
            ThreadThemeInfo threadThemeInfo3 = c181768gz3.A02;
            ThreadViewColorScheme threadViewColorScheme = c181768gz3.A01;
            if (threadThemeInfo3 == null || (i = threadThemeInfo3.A01) == 0) {
                i = threadViewColorScheme.A00;
            }
            int iA01 = C0DG.A01(i, threadViewColorScheme.A0E.BHB());
            ThreadThemeInfo threadThemeInfo4 = oneLineComposerView.A0n.A02;
            if (threadThemeInfo4 == null) {
                C56762gV c56762gV = InterfaceC56752gU.A00;
                threadThemeInfo4 = C56762gV.A00;
            }
            int iBHB = threadThemeInfo4.A00;
            if (oneLineComposerView.A00 == iA03 && oneLineComposerView.A01 == iBCP && oneLineComposerView.A02 == iA01) {
                return;
            }
            oneLineComposerView.A00 = iA03;
            oneLineComposerView.A01 = iBCP;
            oneLineComposerView.A02 = iA01;
            if (oneLineComposerView.A06 == null) {
                oneLineComposerView.A0V.A00(iA03, iA03);
            } else {
                OneLineComposerView.A0D(oneLineComposerView);
            }
            OneLineComposerView.A0F(oneLineComposerView, iA03, iBCP);
            oneLineComposerView.A0T.A00(iA03, iA03);
            ComposerActionButton composerActionButton = oneLineComposerView.A0U;
            if (composerActionButton.A00 != 0) {
                composerActionButton.A00(iBCP, iA03);
            }
            C867341v c867341v = oneLineComposerView.A0b;
            c867341v.A00 = iBCP;
            c867341v.A01 = iA03;
            c867341v.A03(c867341v.A03);
            ComposerActionBar composerActionBar = oneLineComposerView.A0Y.A08;
            composerActionBar.A02 = iBCP;
            composerActionBar.A01 = iA03;
            ComposerActionBar.A01(composerActionBar);
            C865541d c865541d = oneLineComposerView.A0Z;
            c865541d.A03 = iA03;
            c865541d.A02 = iA01;
            C865541d.A01(c865541d);
            c865541d.A0M.A00(iA03, c865541d.A0F.getColor(C01872._name_removed__res_0x7f180377));
            C137276c1 c137276c1 = oneLineComposerView.A0e;
            if (c137276c1 != null) {
                c137276c1.A00 = iA03;
            }
            C137606cY c137606cY = oneLineComposerView.A0l;
            if (c137606cY != null && c137606cY.A0I != null) {
                c137606cY.A0a.get();
                c137606cY.A01 = iA03;
            }
            OneLineComposerView.A0G(oneLineComposerView, oneLineComposerView.A0u);
            C867441w c867441w = oneLineComposerView.A0X;
            FbUserSession fbUserSession = oneLineComposerView.A0B;
            Preconditions.checkNotNull(fbUserSession);
            Context context = oneLineComposerView.getContext();
            c867441w.A01(context, fbUserSession, oneLineComposerView.A00, true);
            C867441w c867441w2 = oneLineComposerView.A0X;
            FbUserSession fbUserSession2 = oneLineComposerView.A0B;
            Preconditions.checkNotNull(fbUserSession2);
            C0M4 c0m4 = oneLineComposerView.A0L;
            Preconditions.checkNotNull(c0m4);
            C45761zk c45761zk = (C45761zk) c0m4.get();
            c867441w2.A04.get();
            if (!C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSession2), 36321645069092597L) || (drawable = context.getDrawable(c45761zk.A04(EnumC34131dQ.A5n))) == null) {
                return;
            }
            drawable.setColorFilter(C7AU.A00(C0RG.A0j, iA03));
            OvalShape ovalShape = new OvalShape();
            FbImageView fbImageView = c867441w2.A07;
            ovalShape.resize(fbImageView.getWidth(), fbImageView.getHeight());
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            MigColorScheme migColorScheme3 = c867441w2.A01;
            if (migColorScheme3 != null) {
                iBHB = migColorScheme3.BHB();
            }
            shapeDrawable.setColorFilter(C7AU.A00(C0RG.A0N, iBHB));
            fbImageView.setBackground(shapeDrawable);
            fbImageView.setImageDrawable(drawable);
        }
    }

    public void A1w(Sticker sticker, C5VY c5vy) {
        C5QV c5qv;
        C40371pX c40371pX = (C40371pX) this.A10.get();
        String str = sticker.A0D;
        c40371pX.A00(AbstractC10760Rg.A0Z("Click on sticker: ", str), C0RG.A05);
        String strA01 = C51X.A01(this);
        switch (c5vy.ordinal()) {
            case 2:
                c5qv = C5QV.A0B;
                break;
            case 4:
                c5qv = C5QV.A0C;
                break;
            case 5:
                c5qv = C5QV.A0N;
                break;
            case 6:
                c5qv = C5QV.A0O;
                break;
            case 7:
                c5qv = C5QV.A0P;
                break;
            case 8:
                c5qv = C5QV.A0D;
                break;
            case 9:
                c5qv = C5QV.A0Q;
                break;
            case 10:
                c5qv = C5QV.A0R;
                break;
            case 11:
                c5qv = C5QV.A0S;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c5qv = C5QV.A19;
                break;
            case 44:
                c5qv = C5QV.A0a;
                break;
            case 45:
                c5qv = C5QV.A1A;
                break;
            default:
                c5qv = C5QV.A1R;
                break;
        }
        ThreadKey threadKeyA0W = AbstractC93754aD.A0W(this);
        if (threadKeyA0W != null) {
            UserKey userKeyA0P = AbstractC93744aC.A0P(threadKeyA0W.A02);
            C0M4 c0m4 = this.A1p;
            ((C46M) c0m4.get()).BcN(userKeyA0P);
            ((C46M) c0m4.get()).AvK(userKeyA0P);
        }
        long jA02 = A02(this);
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = this.A0K;
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource2 = ComposerInitParamsSpec$ComposerLaunchSource.A05;
        if (composerInitParamsSpec$ComposerLaunchSource == composerInitParamsSpec$ComposerLaunchSource2) {
            AbstractC93734aB.A0f(this.A1E).A0d(threadKeyA0W, strA01, "sticker", c5qv.toString(), A01(this), jA02, A06(this).longValue(), AbstractC93744aC.A1S(this));
        }
        C0M4 c0m42 = this.A03;
        Preconditions.checkNotNull(c0m42);
        ((A25) c0m42.get()).A00(this.A1Y, C18M.A00(303));
        A6P a6p = (A6P) this.A1L.get();
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        C5QF c5qfA05 = A6P.A05(fbUserSession, threadKeyA0W, a6p, strA01, jA02);
        c5qfA05.A1w = str;
        Message messageA0g = AbstractC93734aB.A0g(c5qfA05);
        int iIntValue = C5QO.A00(threadKeyA0W).intValue();
        if (iIntValue != 1007 && iIntValue != 1008 && iIntValue != 1023) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(C18N.A0l(iIntValue), 1L, 1L));
            if (C18P.A1Q(98344)) {
                C18N.A1R(arrayListA0v, 151L);
            }
            this.A1j.get();
            C18N.A1R(arrayListA0v, 150L);
            C0M4 c0m43 = this.A1o;
            String strA02 = ((C105094wT) c0m43.get()).A02(strA01, arrayListA0v, 4);
            if (strA02 != null) {
                ((C105094wT) c0m43.get()).A06(strA02, C5QP.A01(getContext(), C0RG.A00), 4, 2222);
                C5QF c5qf = new C5QF(messageA0g);
                c5qf.A1r = strA02;
                messageA0g = AbstractC93734aB.A0g(c5qf);
            }
        }
        A1n(c5qv, messageA0g);
        if (this.A0K == composerInitParamsSpec$ComposerLaunchSource2) {
            AbstractC93734aB.A0f(this.A1E).A0b(threadKeyA0W, strA01, "sticker", c5qv.toString());
        }
        if (c5vy == C5VY.A0G) {
            AbstractC93754aD.A0U(this).A02();
        }
    }

    public void A1x(CharSequence charSequence) {
        InterfaceC164957n2 interfaceC164957n2;
        if (AbstractC29281Ij.A0A(charSequence) || (interfaceC164957n2 = this.A0B) == null) {
            return;
        }
        ((OneLineComposerView) interfaceC164957n2).A0Z.A0P.A04(charSequence);
        C866241k c866241kA0U = AbstractC93754aD.A0U(this);
        c866241kA0U.A03(c866241kA0U.A02.length());
    }

    public boolean A1y() {
        boolean z;
        if (isAdded()) {
            C0M4 c0m4 = this.A1I;
            C1SJ c1sj = (C1SJ) c0m4.get();
            FbUserSession fbUserSession = this.A00;
            Preconditions.checkNotNull(fbUserSession);
            c1sj.A0C(fbUserSession, C18M.A00(593));
            A1Z().ARf(BackPressEvent.A03);
            C137606cY c137606cY = ((OneLineComposerView) this.A0B).A0l;
            if (c137606cY == null || c137606cY.A0J.A01 == 0.0d) {
                z = false;
            } else {
                c137606cY.A0V = false;
                C137606cY.A08(c137606cY);
                z = true;
            }
            if (!z) {
                ComposerKeyboardManager composerKeyboardManager = this.A0A;
                if (composerKeyboardManager.A02 != null) {
                    ((C209329xN) composerKeyboardManager.A0C.get()).A00();
                    if (!composerKeyboardManager.A02.A03.Bqr()) {
                        composerKeyboardManager.A07(composerKeyboardManager.A02.A07);
                    }
                } else {
                    C1SJ c1sj2 = (C1SJ) c0m4.get();
                    FbUserSession fbUserSession2 = this.A00;
                    Preconditions.checkNotNull(fbUserSession2);
                    c1sj2.A0C(fbUserSession2, null);
                }
            }
            return true;
        }
        return false;
    }

    public boolean A1z() {
        C84553wO c84553wO = this.A02;
        Preconditions.checkNotNull(c84553wO);
        if (c84553wO.A04 || this.A0A.A02 != null) {
            return true;
        }
        C137606cY c137606cY = ((OneLineComposerView) this.A0B).A0l;
        return ((c137606cY == null || c137606cY.A0J.A01 == 0.0d) && getChildFragmentManager().A0a("VIDEO_EDIT") == null && getChildFragmentManager().A0a("PHOTO_EDIT") == null) ? false : true;
    }

    public boolean A20() {
        if (!((OneLineComposerView) this.A0B).A0Z.A0P.A08()) {
            return false;
        }
        C136866bE c136866bE = this.A0C;
        Preconditions.checkNotNull(c136866bE);
        return c136866bE.A01.isEmpty();
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        Context context = this.A0f;
        return context == null ? super.getContext() : context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        ArrayList<String> stringArrayList;
        ComposerTopSheetOpenParams composerTopSheetOpenParams;
        Bundle bundle2;
        int iA02 = C0DX.A02(-2079568549);
        super.onActivityCreated(bundle);
        this.A0r = true;
        if (AnonymousClass039.A00(getContext(), Activity.class) != null) {
            C136856bD c136856bD = this.A0p;
            Preconditions.checkNotNull(c136856bD);
            c136856bD.A08 = true;
            this.A0e = requireContext().getResources().getConfiguration().orientation;
        }
        if (bundle != null) {
            this.A0g = (Bundle) bundle.getParcelable("openPopup");
            C136866bE c136866bE = this.A0C;
            Preconditions.checkNotNull(c136866bE);
            if (c136866bE.A01.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("attachmentResources");
                Preconditions.checkNotNull(parcelableArrayList);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                    this.A1D.get();
                    if (C183888l0.A00(mediaResourceA0q)) {
                        this.A0C.A00(AbstractC93754aD.A0W(this), mediaResourceA0q);
                    }
                }
            }
            Integer num = C0RG.A00;
            String string = bundle.getString("activeZeroDialog", A08(num));
            if (!string.equals("NONE")) {
                if (string.equals("LIVE_LOCATION")) {
                    num = C0RG.A01;
                } else if (string.equals("LIVE_LOCATION_COMPOSER_BUTTON")) {
                    num = C0RG.A0C;
                } else if (string.equals("SEND_MESSAGE")) {
                    num = C0RG.A0N;
                } else if (string.equals("SEND_EMOJI")) {
                    num = C0RG.A0Y;
                } else if (string.equals("EXPRESSIONS")) {
                    num = C0RG.A0j;
                } else if (string.equals("OPEN_CAMERA")) {
                    num = C0RG.A0u;
                } else if (string.equals("PAYMENTS")) {
                    num = C0RG.A15;
                } else if (string.equals("ACTION_BAR_PAYMENTS")) {
                    num = C0RG.A1G;
                } else {
                    if (!string.equals("ADDRESS")) {
                        throw AnonymousClass001.A0L(string);
                    }
                    num = C0RG.A1O;
                }
            }
            this.A0X = num;
        }
        C136146Zv c136146Zv = this.A08;
        Preconditions.checkNotNull(c136146Zv);
        c136146Zv.A00 = new InterfaceC36276HMc() { // from class: X.6d1
            public /* synthetic */ C137876d1() {
            }

            @Override // p000X.InterfaceC36276HMc
            public final void CEy(ContentAppAttribution contentAppAttribution, ThreadKey threadKey, List list) {
                C136646ar c136646ar = this.A00;
                A6P a6p = (A6P) c136646ar.A1L.get();
                FbUserSession fbUserSession = c136646ar.A00;
                Preconditions.checkNotNull(fbUserSession);
                c136646ar.A1n(C5QV.A16, a6p.A0D(fbUserSession, contentAppAttribution, threadKey, "", list));
            }
        };
        ComposerInitParams composerInitParams = this.A0n;
        if (composerInitParams != null) {
            A1p(composerInitParams);
        }
        C180208df c180208df = this.A0m;
        if (c180208df != null) {
            ThreadKey threadKey = c180208df.A01;
            ThreadSummary threadSummary = c180208df.A02;
            C60X c60xA00 = c180208df.A00();
            A1t(c180208df.A00, threadKey, threadSummary, c180208df.A03, c180208df.A04, c60xA00, "initial_setup", c180208df.A06);
            this.A0m = null;
        }
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        if (bundle != null) {
            String string2 = bundle.getString("preserved_selected_shortcut_id");
            if (!AbstractC29281Ij.A0A(string2)) {
                oneLineComposerView.A0v = string2;
            }
        }
        C137276c1 c137276c1 = oneLineComposerView.A0e;
        if (c137276c1 != null && bundle != null) {
            c137276c1.A02 = (Message) bundle.getParcelable("message_reply_source_key");
        }
        C137556cT c137556cT = oneLineComposerView.A0k;
        if (c137556cT != null && bundle != null && (stringArrayList = bundle.getStringArrayList("BUNDLE_VISIBLE_TOP_SHEETS_LIST")) != null) {
            Bundle bundle3 = bundle.getBundle("BUNDLE_TOP_SHEETS_SAVED_STATES");
            Iterator itA0z = C18N.A0z(stringArrayList);
            while (itA0z.hasNext()) {
                String str = (String) C18N.A0o(itA0z);
                if (bundle3 == null || (bundle2 = bundle3.getBundle(str)) == null) {
                    composerTopSheetOpenParams = null;
                } else {
                    composerTopSheetOpenParams = (ComposerTopSheetOpenParams) bundle2.getParcelable("BUNDLE_TOP_SHEET_OPEN_PARAMS");
                    bundle2.getBundle(str);
                }
                C7T8 c7t8A00 = C137556cT.A00(c137556cT.A01, composerTopSheetOpenParams, c137556cT, str);
                c137556cT.A03.A00(composerTopSheetOpenParams, str);
                if (c7t8A00 != null) {
                    c7t8A00.A00();
                }
            }
        }
        C0DX.A08(-735678966, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:317:0x0175 A[Catch: all -> 0x04f6, TRY_LEAVE, TryCatch #9 {all -> 0x04f6, blocks: (B:293:0x00dc, B:295:0x00e1, B:314:0x016c, B:450:0x04d6, B:461:0x04f2, B:462:0x04f5, B:315:0x016f, B:317:0x0175, B:329:0x01be, B:458:0x04e7, B:330:0x01c1, B:332:0x01c7, B:395:0x03b6, B:318:0x017e, B:324:0x018c, B:326:0x0192, B:328:0x01b5, B:454:0x04e3, B:456:0x04e5, B:333:0x01d0, B:335:0x01d6, B:337:0x01e0, B:339:0x01f1, B:340:0x0201, B:342:0x021a, B:344:0x022a, B:346:0x0230, B:348:0x024c, B:352:0x0261, B:353:0x0264, B:354:0x02a2, B:358:0x02a9, B:359:0x02ac, B:360:0x02ad, B:363:0x02bb, B:364:0x02ce, B:366:0x02ef, B:368:0x02f5, B:370:0x02f9, B:372:0x02ff, B:374:0x0307, B:379:0x0331, B:386:0x033d, B:387:0x0340, B:388:0x0341, B:389:0x0344, B:391:0x0368, B:393:0x0393, B:394:0x03a1, B:296:0x00ed, B:298:0x00f5, B:312:0x0134, B:313:0x0168, B:299:0x00fa, B:301:0x0100, B:303:0x0104, B:304:0x0109, B:310:0x012c, B:307:0x010f, B:309:0x0129, B:444:0x04cb, B:445:0x04ce, B:447:0x04d0, B:448:0x04d4), top: B:479:0x00dc, inners: #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x01c7 A[Catch: all -> 0x04f6, TRY_LEAVE, TryCatch #9 {all -> 0x04f6, blocks: (B:293:0x00dc, B:295:0x00e1, B:314:0x016c, B:450:0x04d6, B:461:0x04f2, B:462:0x04f5, B:315:0x016f, B:317:0x0175, B:329:0x01be, B:458:0x04e7, B:330:0x01c1, B:332:0x01c7, B:395:0x03b6, B:318:0x017e, B:324:0x018c, B:326:0x0192, B:328:0x01b5, B:454:0x04e3, B:456:0x04e5, B:333:0x01d0, B:335:0x01d6, B:337:0x01e0, B:339:0x01f1, B:340:0x0201, B:342:0x021a, B:344:0x022a, B:346:0x0230, B:348:0x024c, B:352:0x0261, B:353:0x0264, B:354:0x02a2, B:358:0x02a9, B:359:0x02ac, B:360:0x02ad, B:363:0x02bb, B:364:0x02ce, B:366:0x02ef, B:368:0x02f5, B:370:0x02f9, B:372:0x02ff, B:374:0x0307, B:379:0x0331, B:386:0x033d, B:387:0x0340, B:388:0x0341, B:389:0x0344, B:391:0x0368, B:393:0x0393, B:394:0x03a1, B:296:0x00ed, B:298:0x00f5, B:312:0x0134, B:313:0x0168, B:299:0x00fa, B:301:0x0100, B:303:0x0104, B:304:0x0109, B:310:0x012c, B:307:0x010f, B:309:0x0129, B:444:0x04cb, B:445:0x04ce, B:447:0x04d0, B:448:0x04d4), top: B:479:0x00dc, inners: #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x02ad A[Catch: Exception -> 0x04e4, all -> 0x04e6, TRY_ENTER, TryCatch #14 {Exception -> 0x04e4, blocks: (B:318:0x017e, B:324:0x018c, B:326:0x0192, B:328:0x01b5, B:454:0x04e3, B:333:0x01d0, B:335:0x01d6, B:337:0x01e0, B:339:0x01f1, B:340:0x0201, B:342:0x021a, B:344:0x022a, B:346:0x0230, B:348:0x024c, B:352:0x0261, B:353:0x0264, B:354:0x02a2, B:358:0x02a9, B:359:0x02ac, B:360:0x02ad, B:363:0x02bb, B:364:0x02ce, B:366:0x02ef, B:368:0x02f5, B:370:0x02f9, B:372:0x02ff, B:374:0x0307, B:379:0x0331, B:386:0x033d, B:387:0x0340, B:388:0x0341, B:389:0x0344, B:391:0x0368, B:393:0x0393, B:394:0x03a1), top: B:482:0x017e, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0368 A[Catch: Exception -> 0x04e4, all -> 0x04e6, TRY_ENTER, TryCatch #14 {Exception -> 0x04e4, blocks: (B:318:0x017e, B:324:0x018c, B:326:0x0192, B:328:0x01b5, B:454:0x04e3, B:333:0x01d0, B:335:0x01d6, B:337:0x01e0, B:339:0x01f1, B:340:0x0201, B:342:0x021a, B:344:0x022a, B:346:0x0230, B:348:0x024c, B:352:0x0261, B:353:0x0264, B:354:0x02a2, B:358:0x02a9, B:359:0x02ac, B:360:0x02ad, B:363:0x02bb, B:364:0x02ce, B:366:0x02ef, B:368:0x02f5, B:370:0x02f9, B:372:0x02ff, B:374:0x0307, B:379:0x0331, B:386:0x033d, B:387:0x0340, B:388:0x0341, B:389:0x0344, B:391:0x0368, B:393:0x0393, B:394:0x03a1), top: B:482:0x017e, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:499:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        long j;
        int i3;
        boolean zBooleanValue;
        Boolean bool;
        C179938d4 c179938d4;
        C179938d4 c179938d42;
        Uri data;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        String type;
        C09370Kj c09370KjA0A;
        List list;
        MediaResource mediaResourceA0r;
        Uri uri;
        String path;
        Cursor cursorA01;
        ArrayList parcelableArrayListExtra;
        C0NH c0nhA0I;
        String str;
        String str2;
        super.onActivityResult(i, i2, intent);
        if (i == 1003) {
            C136146Zv c136146Zv = this.A08;
            Preconditions.checkNotNull(c136146Zv);
            FbUserSession fbUserSession = this.A00;
            Preconditions.checkNotNull(fbUserSession);
            c136146Zv.A02(intent, this, fbUserSession, AbstractC93754aD.A0W(this));
            return;
        }
        if (i == 7376) {
            if (i2 != -1) {
                return;
            }
            if (intent != null) {
                Parcelable parcelableExtra = intent.getParcelableExtra("extra_message");
                Preconditions.checkNotNull(parcelableExtra);
                A1n(C5QV.A16, (Message) parcelableExtra);
                return;
            } else {
                c0nhA0I = C18N.A0I(this.A18);
                str = "ComposeFragment:messageActivityResultNullData";
                str2 = "Received message activity result with null data.";
            }
        } else {
            if (i != 7377) {
                C137126bg c137126bg = this.A0N;
                Preconditions.checkNotNull(c137126bg);
                C137116bf c137116bf = c137126bg.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c137116bf.A0r;
                c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onActivityResult");
                try {
                    if (c137116bf.A0P == null) {
                        try {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A02("messaging.media.swipeablemediatray.composerlifecycle.SwipeableMediaTrayComposerLifecycleImplementation");
                            try {
                                Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.media.plugins.swipeablemediatray.MediaSwipeablemediatrayKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i4 = C1Y5.A00;
                                    int i5 = C7O4.A00;
                                    if (i5 != i4 || (bool = C7O4.A01) == null) {
                                        if (C7O4.A01 == null || i5 != i4) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A03("messaging.media.swipeablemediatray.MediaSwipeablemediatrayKillSwitch");
                                            try {
                                                try {
                                                    C7O4.A01 = C18P.A0b(C1CO.A08(), 36315056590169505L);
                                                    C7O4.A00 = i4;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = C7O4.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    Context context = c137116bf.A0j;
                                    InterfaceC161457h9 interfaceC161457h9 = c137116bf.A0p;
                                    C0X0 c0x0 = c137116bf.A0k;
                                    EBB ebb = c137116bf.A0q;
                                    FbUserSession fbUserSession2 = c137116bf.A0l;
                                    C18Q.A0J(1, context, interfaceC161457h9, c0x0, ebb);
                                    C24750yX.A0G(fbUserSession2, 5);
                                    SwipeableMediaTrayComposerLifecycleImplementation swipeableMediaTrayComposerLifecycleImplementation = new SwipeableMediaTrayComposerLifecycleImplementation();
                                    swipeableMediaTrayComposerLifecycleImplementation.A00 = context;
                                    swipeableMediaTrayComposerLifecycleImplementation.A03 = interfaceC161457h9;
                                    swipeableMediaTrayComposerLifecycleImplementation.A01 = c0x0;
                                    swipeableMediaTrayComposerLifecycleImplementation.A04 = ebb;
                                    swipeableMediaTrayComposerLifecycleImplementation.A02 = fbUserSession2;
                                    swipeableMediaTrayComposerLifecycleImplementation.A05 = AnonymousClass016.A00(C0RG.A0C, C160407fS.A00);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c137116bf.A0D = swipeableMediaTrayComposerLifecycleImplementation;
                                    c137116bf.A0P = C1Y5.A02;
                                } else {
                                    c137116bf.A0P = C1Y5.A03;
                                }
                                C18P.A17(c1ye);
                                try {
                                    if (c137116bf.A0P != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.media.swipeablemediatray.composerlifecycle.SwipeableMediaTrayComposerLifecycleImplementation", "onActivityResult");
                                        try {
                                            SwipeableMediaTrayComposerLifecycleImplementation swipeableMediaTrayComposerLifecycleImplementation2 = c137116bf.A0D;
                                            if (i == 1112 && i2 == -1) {
                                                if (intent == null || intent.getData() == null) {
                                                    ((C0NH) C272118f.A01(65727)).DBI("ComposeFragment:externalMediaGalleryActivityResultNullData", "Received message activity result with null data.");
                                                } else {
                                                    ((ExecutorService) C18N.A0q(swipeableMediaTrayComposerLifecycleImplementation2.A05)).execute(new RunnableC28733Dfu(intent, swipeableMediaTrayComposerLifecycleImplementation2));
                                                    ((C136726b0) swipeableMediaTrayComposerLifecycleImplementation2.A04).A00.A0A.A07("gallery");
                                                }
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    }
                                    if (C137116bf.A0B(c137116bf)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.richmedia.composerlifecycle.BusinessInboxSendFileComposerLifecycleImplementation", "onActivityResult");
                                        BusinessInboxSendFileComposerLifecycleImplementation businessInboxSendFileComposerLifecycleImplementation = c137116bf.A0G;
                                        if (i == 18575) {
                                            C273418w.A0G(businessInboxSendFileComposerLifecycleImplementation.A02);
                                            FbUserSession fbUserSession3 = businessInboxSendFileComposerLifecycleImplementation.A01;
                                            if (i2 != -1) {
                                                C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession3), "messenger_business_biim_file_sharing_document_picker_cancel");
                                                if (c62112rgA0A.isSampled()) {
                                                    C62112rg.A06(c62112rgA0A, "biim_file_sharing");
                                                    A0E(new C7D9(), c62112rgA0A, fbUserSession3);
                                                }
                                            } else {
                                                C24750yX.A0G(fbUserSession3, 0);
                                                C1NF c1nf = (C1NF) AbstractC93754aD.A0K();
                                                C1OD c1od = C1OD.A02;
                                                C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "messenger_business_biim_file_sharing_document_picker_click");
                                                if (c62112rgA00.isSampled()) {
                                                    C62112rg.A06(c62112rgA00, "biim_file_sharing");
                                                    A0E(new C7DA(), c62112rgA00, fbUserSession3);
                                                }
                                                if (intent != null && (data = intent.getData()) != null) {
                                                    C7YD c7yd = businessInboxSendFileComposerLifecycleImplementation.A04;
                                                    Context context2 = businessInboxSendFileComposerLifecycleImplementation.A00;
                                                    long jA0B = C18N.A0B(C1CO.A0B(context2, 1), 36604683413953808L) * 1048576;
                                                    if (jA0B > 0) {
                                                        try {
                                                            assetFileDescriptorOpenAssetFileDescriptor = context2.getContentResolver().openAssetFileDescriptor(data, "r");
                                                        } catch (FileNotFoundException unused) {
                                                        }
                                                        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                                            try {
                                                                if (assetFileDescriptorOpenAssetFileDescriptor.getLength() > jA0B) {
                                                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                                                    C93784aG c93784aG = (C93784aG) AbstractC272018e.A05(68401);
                                                                    Context context3 = businessInboxSendFileComposerLifecycleImplementation.A00;
                                                                    C23061AwO c23061AwOA04 = c93784aG.A04(context3);
                                                                    c23061AwOA04.A0M(2132022773);
                                                                    c23061AwOA04.A0J(context3.getString(2132022772, Long.valueOf(C18N.A0B(C1CO.A0B(businessInboxSendFileComposerLifecycleImplementation.A01, 0), 36604683413953808L))));
                                                                    c23061AwOA04.A09(null);
                                                                    c23061AwOA04.A0K(false);
                                                                    c23061AwOA04.A03();
                                                                } else {
                                                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                                                    type = c7yd.A00.getContentResolver().getType(data);
                                                                    if (type == null) {
                                                                        type = "";
                                                                    }
                                                                    C5VS c5vsA00 = C5VS.A00();
                                                                    c5vsA00.A0G = data;
                                                                    C5VO c5vo = C5VO.A0A;
                                                                    c5vsA00.A07(c5vo);
                                                                    c5vsA00.A0x = type;
                                                                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                                                                    c09370KjA0A = null;
                                                                    try {
                                                                        C32994Fgt c32994Fgt = (C32994Fgt) C273418w.A0D(c7yd.A01);
                                                                        ImmutableList.Builder builder = ImmutableList.builder();
                                                                        builder.add((Object) mediaResourceA0p);
                                                                        list = (List) c32994Fgt.A01(fbUserSession3, null, C1C4.A01(builder)).get();
                                                                    } catch (Exception unused2) {
                                                                    }
                                                                    if (list != null && (mediaResourceA0r = AbstractC93734aB.A0r(list, 0)) != null && (uri = mediaResourceA0r.A0G) != null && (path = uri.getPath()) != null) {
                                                                        if (GGQ.A01(uri) != C0RG.A01 && GGQ.A01(uri) == C0RG.A00) {
                                                                            try {
                                                                                cursorA01 = C09J.A01(c7yd.A00.getApplicationContext().getContentResolver(), uri, null, null, null, null, 87442387);
                                                                                if (cursorA01 != null) {
                                                                                    try {
                                                                                        cursorA01.moveToFirst();
                                                                                        String string = cursorA01.getString(0);
                                                                                        cursorA01.close();
                                                                                        if (string != null) {
                                                                                            path = string;
                                                                                        }
                                                                                    } catch (SecurityException unused3) {
                                                                                        cursorA01.close();
                                                                                    } catch (Throwable th) {
                                                                                        cursorA01.close();
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } catch (SecurityException unused4) {
                                                                            } catch (Throwable th2) {
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                        C0MD c0md = new C0MD();
                                                                        File fileA0G = AnonymousClass001.A0G(path);
                                                                        C0P9 c0p9 = C0P9.A02;
                                                                        Context applicationContext = c7yd.A00.getApplicationContext();
                                                                        C24750yX.A0C(applicationContext);
                                                                        C0PK c0pkA00 = c0p9.A00(applicationContext);
                                                                        c0md.A05 = fileA0G;
                                                                        c0md.A01 = c0pkA00;
                                                                        c0md.A06 = true;
                                                                        c09370KjA0A = c0md.A0A();
                                                                        if (c09370KjA0A != null) {
                                                                            C5VS c5vs = new C5VS();
                                                                            c5vs.A03(Uri.fromFile(c09370KjA0A));
                                                                            c5vs.A07(c5vo);
                                                                            c5vs.A0x = type;
                                                                            MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vs);
                                                                            C273418w.A0G(businessInboxSendFileComposerLifecycleImplementation.A02);
                                                                            C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, AbstractC93754aD.A0K(), "messenger_business_biim_file_sharing_entrypoint_send");
                                                                            if (c62112rgA0K.isSampled()) {
                                                                                C62112rg.A06(c62112rgA0K, "biim_file_sharing");
                                                                                A0E(new C7DB(), c62112rgA0K, fbUserSession3);
                                                                            }
                                                                            EBB ebb2 = businessInboxSendFileComposerLifecycleImplementation.A03;
                                                                            ImmutableList.Builder builder2 = ImmutableList.builder();
                                                                            builder2.add((Object) mediaResourceA0p2);
                                                                            ebb2.Cv7(C5QV.A0X, builder2.build(), "file");
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                try {
                                                                    throw th3;
                                                                } catch (Throwable th4) {
                                                                    C0GM.A00(assetFileDescriptorOpenAssetFileDescriptor, th3);
                                                                    throw th4;
                                                                }
                                                            }
                                                        } else {
                                                            type = c7yd.A00.getContentResolver().getType(data);
                                                            if (type == null) {
                                                            }
                                                            C5VS c5vsA002 = C5VS.A00();
                                                            c5vsA002.A0G = data;
                                                            C5VO c5vo2 = C5VO.A0A;
                                                            c5vsA002.A07(c5vo2);
                                                            c5vsA002.A0x = type;
                                                            MediaResource mediaResourceA0p3 = AbstractC93734aB.A0p(c5vsA002);
                                                            c09370KjA0A = null;
                                                            C32994Fgt c32994Fgt2 = (C32994Fgt) C273418w.A0D(c7yd.A01);
                                                            ImmutableList.Builder builder3 = ImmutableList.builder();
                                                            builder3.add((Object) mediaResourceA0p3);
                                                            list = (List) c32994Fgt2.A01(fbUserSession3, null, C1C4.A01(builder3)).get();
                                                            if (list != null) {
                                                                if (GGQ.A01(uri) != C0RG.A01) {
                                                                    cursorA01 = C09J.A01(c7yd.A00.getApplicationContext().getContentResolver(), uri, null, null, null, null, 87442387);
                                                                    if (cursorA01 != null) {
                                                                    }
                                                                }
                                                                C0MD c0md2 = new C0MD();
                                                                File fileA0G2 = AnonymousClass001.A0G(path);
                                                                C0P9 c0p92 = C0P9.A02;
                                                                Context applicationContext2 = c7yd.A00.getApplicationContext();
                                                                C24750yX.A0C(applicationContext2);
                                                                C0PK c0pkA002 = c0p92.A00(applicationContext2);
                                                                c0md2.A05 = fileA0G2;
                                                                c0md2.A01 = c0pkA002;
                                                                c0md2.A06 = true;
                                                                c09370KjA0A = c0md2.A0A();
                                                                if (c09370KjA0A != null) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C18P.A18(c1ye);
                                    }
                                    c1ye.A00();
                                    C137006bS c137006bS = this.A0J;
                                    c179938d4 = c137006bS.A00;
                                    if (c179938d4 != null) {
                                        for (String str3 : InterfaceC1518878t.A00(c179938d4)) {
                                            C24750yX.A0F(str3);
                                            if (AbstractC180488eH.A00(c179938d4, str3, c137006bS.A02) && c179938d4.A00.A00.Bo4(intent, str3, i, i2)) {
                                                break;
                                            }
                                        }
                                    }
                                    C136996bR c136996bR = this.A0E;
                                    c179938d42 = c136996bR.A01;
                                    if (c179938d42 == null) {
                                        String[] strArrA00 = InterfaceC1518878t.A00(c179938d42);
                                        Iterator itA00 = C136996bR.A00(c136996bR, c179938d42, strArrA00.length == 0 ? C21100r6.A00 : new C268316s(strArrA00), 41);
                                        while (itA00.hasNext()) {
                                            if (c179938d42.A00.A00.Bo4(intent, (String) itA00.next(), i, i2)) {
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = 820237276;
                                }
                            } catch (Exception e3) {
                                c137116bf.A0P = C1Y5.A03;
                                throw e3;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i3 = -1763805368;
                        }
                    } else {
                        if (c137116bf.A0P != C1Y5.A03) {
                        }
                        if (C137116bf.A0B(c137116bf)) {
                        }
                        c1ye.A00();
                        C137006bS c137006bS2 = this.A0J;
                        c179938d4 = c137006bS2.A00;
                        if (c179938d4 != null) {
                        }
                        C136996bR c136996bR2 = this.A0E;
                        c179938d42 = c136996bR2.A01;
                        if (c179938d42 == null) {
                        }
                    }
                    C0CT.A00(j, i3);
                    throw th;
                } catch (Throwable th7) {
                    c1ye.A00();
                    throw th7;
                }
            }
            if (i2 != -1) {
                return;
            }
            if (intent != null) {
                String stringExtra = intent.getStringExtra(ECE.A00(180));
                boolean zHasExtra = intent.hasExtra("message");
                String strA00 = ECE.A00(45);
                if (!zHasExtra) {
                    if (!intent.hasExtra("extra_media_items") || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_media_items")) == null) {
                        return;
                    }
                    if (stringExtra == null || !stringExtra.equalsIgnoreCase(strA00)) {
                        A0G(C5QV.A0f, this, null, parcelableArrayListExtra);
                        return;
                    }
                    List list2 = ((OneLineComposerView) this.A0B).A0w;
                    if (!list2.isEmpty()) {
                        ((OneLineComposerView) this.A0B).A16 = C18O.A1W(((MediaResource) C18N.A0p(list2)).A0Q, EnumC113715Vc.A04);
                    }
                    list2.addAll(parcelableArrayListExtra);
                    this.A0B.D1G(list2);
                    this.A0B.CxV(C0RG.A0Y);
                    return;
                }
                Parcelable parcelableExtra2 = intent.getParcelableExtra("message");
                Preconditions.checkNotNull(parcelableExtra2);
                Message message = (Message) parcelableExtra2;
                if (stringExtra != null && stringExtra.equalsIgnoreCase(strA00)) {
                    A1s(message, null);
                    return;
                }
                A0Z(message);
                Message message2 = (Message) intent.getParcelableExtra("message");
                ThreadKey threadKeyA0W = AbstractC93754aD.A0W(this);
                Preconditions.checkNotNull(threadKeyA0W);
                NavigationTrigger navigationTrigger = (NavigationTrigger) intent.getParcelableExtra("trigger2");
                HashMap mapA0w = AnonymousClass001.A0w();
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("art_overlay");
                if (parcelableArrayListExtra2 != null) {
                    mapA0w.put(ECE.A00(59), GR0.A02(parcelableArrayListExtra2));
                }
                String stringExtra2 = intent.getStringExtra(ECE.A00(607));
                if (stringExtra2 != null && stringExtra2.length() != 0) {
                    mapA0w.put("background_color", stringExtra2);
                }
                String stringExtra3 = intent.getStringExtra(ECE.A00(608));
                if (stringExtra3 != null && stringExtra3.length() != 0) {
                    mapA0w.put("entry_point", stringExtra3);
                }
                String strA002 = ECE.A00(27);
                String stringExtra4 = intent.getStringExtra(strA002);
                if (stringExtra4 != null && stringExtra4.length() != 0) {
                    mapA0w.put(strA002, stringExtra4);
                }
                mapA0w.put("sent_to_montage", Boolean.toString(false));
                mapA0w.put("recipient_ids", C18O.A0g(threadKeyA0W));
                ((C1079354x) this.A1H.get()).A03(message2, navigationTrigger, mapA0w);
                return;
            }
            c0nhA0I = C18N.A0I(this.A18);
            str = "ComposeFragment:montageMessageActivityResultNullData";
            str2 = "Received montage message activity result with null data.";
        }
        c0nhA0I.DBI(str, str2);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) throws Resources.NotFoundException {
        super.onAttach(context);
        Bundle bundle = this.mArguments;
        this.A0f = (bundle == null || !bundle.getBoolean("transparent_theme_enabled")) ? C84263vs.A00.DM0(getContext()) : new ContextThemeWrapper(getContext(), C01942._name_removed__res_0x7f1f0363);
        C02M.A05("ComposeFragment.injectMe", 1855362412);
        try {
            this.A00 = ((C19p) C272118f.A01(66011)).A05(this);
            this.A0a = (ExecutorService) C272118f.A01(16421);
            this.A0p = (C136856bD) AbstractC272018e.A07(context, 67081);
            this.A0C = (C136866bE) AbstractC272018e.A05(67869);
            this.A0k = (C136886bG) AbstractC272018e.A05(49364);
            this.A0j = (C136906bI) AbstractC272018e.A07(context, 49365);
            C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(153);
            this.A08 = (C136146Zv) AbstractC272018e.A07(context, 131867);
            this.A0L = (C136916bJ) AbstractC272018e.A07(context, 66236);
            this.A0P = (InterfaceC187048r6) AbstractC272018e.A07(context, 65720);
            this.A02 = (C84553wO) C28231Dh.A01(context, 67679);
            FbUserSession fbUserSession = this.A00;
            Integer num = C1C7.A00;
            this.A05 = new C29931Lm(this, fbUserSession, 49369);
            this.A0l = (C2PX) C1C7.A02(context, this.A00, 67375);
            this.A04 = new C29931Lm(this, this.A00, 115344);
            this.A03 = new C29931Lm(this, this.A00, 69442);
            this.A06 = new C29931Lm(this, this.A00, 67616);
            FbUserSession fbUserSession2 = this.A00;
            this.A0i = new C29931Lm(context, fbUserSession2, 68611);
            this.A0o = (C118425hg) C1C7.A02(context, fbUserSession2, 68009);
            this.A0h = new C29931Lm(this.A00, 66238);
            C02M.A00(-2130159365);
            this.A0L.A01 = this.mFragmentManager;
            this.A0k.A00 = this.A1t;
            C118425hg c118425hg = this.A0o;
            C136666au c136666au = this.A1b;
            C24750yX.A0G(c136666au, 0);
            c118425hg.A00.add(c136666au);
            ((C136936bL) this.A1h.get()).A00 = this.A1v;
            C136956bN c136956bN = (C136956bN) this.A1e.get();
            C136776b5 c136776b5 = this.A1w;
            C24750yX.A0G(c136776b5, 0);
            if (((C34781ei) c136956bN.A02.A00.get()).A0w()) {
                c136956bN.A00 = c136776b5;
            }
            this.A0S = ((C51p) AbstractC272018e.A05(49243)).A01(this);
            AbstractC272018e.A05(67204);
            FbUserSession fbUserSession3 = this.A00;
            AbstractC90674Kz abstractC90674Kz = this.A0y;
            this.A0E = new C136996bR(fbUserSession3, abstractC90674Kz);
            requireContext();
            C24750yX.A0G(abstractC90674Kz, 1);
            this.A0J = (C137006bS) abstractC90674Kz.A00(67875);
            requireContext();
            this.A0D = (C137016bT) abstractC90674Kz.A00(67203);
            C134266Sa c134266Sa = this.A1y;
            InterfaceC165107nL interfaceC165107nL = this.A0S;
            EBB ebb = this.A1a;
            C136686aw c136686aw = this.A1Y;
            InterfaceC161457h9 interfaceC161457h9 = this.A1Z;
            C136706ay c136706ay = this.A1V;
            C136736b1 c136736b1 = this.A1W;
            AbstractC272018e.A0F(c186188pa);
            try {
                ComposerKeyboardManager composerKeyboardManager = new ComposerKeyboardManager(context, c134266Sa, this, abstractC90674Kz, c136706ay, c136736b1, c136686aw, interfaceC161457h9, ebb, interfaceC165107nL);
                AbstractC272018e.A0D();
                this.A0A = composerKeyboardManager;
                composerKeyboardManager.A04 = this.A0K;
                A09();
                this.A0N = new C137126bg((C137106be) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_lifecycle_ComposerLifecycleInterfaceSpec", "All", new Object[]{getContext(), abstractC90674Kz, ebb, c136686aw, interfaceC161457h9, c136706ay, this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager(), this.A0S, c134266Sa, this.A00}));
                this.A0M = new C137156bj((C137136bh) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_appendmessagefield_ComposerAppendMessageFieldsOnSendInterfaceSpec", "All", new Object[]{getContext(), abstractC90674Kz, interfaceC161457h9, c136686aw, this.A00}));
                C0M4 c0m4 = this.A0h;
                AnonymousClass066.A00(c0m4);
                ((C51482Pr) c0m4.get()).A00 = new C137166bk(this);
                requireContext();
                C137176bl c137176bl = (C137176bl) abstractC90674Kz.A00(67872);
                this.A0F = c137176bl;
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession4 = this.A00;
                AnonymousClass066.A00(fbUserSession4);
                C136716az c136716az = this.A1u;
                synchronized (c137176bl) {
                    C24750yX.A0G(fbUserSession4, 1);
                    C24750yX.A0G(interfaceC161457h9, 2);
                    C24750yX.A0G(c136706ay, 3);
                    C24750yX.A0G(c136716az, 4);
                    C24750yX.A0G(ebb, 5);
                    if (!c137176bl.A01) {
                        c137176bl.A00 = new C137206bo((C137186bm) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_hotlike_HotLikeExtensionInterfaceSpec", "All", new Object[]{contextRequireContext, interfaceC161457h9, c136706ay, c136716az, ebb, fbUserSession4}));
                        c137176bl.A01 = true;
                    }
                }
                if (this.A0s) {
                    A1c();
                }
                if (this.A0u) {
                    A1k();
                }
                C137116bf c137116bf = this.A0N.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c137116bf.A0r;
                c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onAfterAttach");
                try {
                    if (C137116bf.A09(c137116bf)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.composer.stax.core.lifecycle.StaxComposerLifecycleImplementation", "onAfterAttach");
                        try {
                            try {
                                StaxComposerLifecycleImplementation staxComposerLifecycleImplementation = c137116bf.A08;
                                C137226br c137226br = staxComposerLifecycleImplementation.A06;
                                C137236bs c137236bs = new C137236bs(staxComposerLifecycleImplementation.A00);
                                AbstractC90674Kz abstractC90674Kz2 = staxComposerLifecycleImplementation.A02;
                                FbUserSession fbUserSession5 = staxComposerLifecycleImplementation.A01;
                                EBB ebb2 = staxComposerLifecycleImplementation.A05;
                                InterfaceC161447h8 interfaceC161447h8 = staxComposerLifecycleImplementation.A03;
                                InterfaceC161457h9 interfaceC161457h92 = staxComposerLifecycleImplementation.A04;
                                c137226br.composerContext = c137236bs;
                                c137226br.composerSurface = abstractC90674Kz2;
                                c137226br.fbUserSession = fbUserSession5;
                                c137226br.composerHooks = ebb2;
                                c137226br.hasComposerState = interfaceC161447h8;
                                c137226br.hasCurrentThread = interfaceC161457h92;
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
                } finally {
                    c1ye.A00();
                }
            } catch (Throwable th2) {
                AbstractC272018e.A0D();
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(422379639);
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0095 A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #1 {all -> 0x0171, blocks: (B:103:0x001b, B:105:0x0020, B:136:0x008c, B:133:0x0082, B:182:0x0169, B:183:0x016c, B:137:0x008f, B:139:0x0095, B:143:0x00b5, B:179:0x015e, B:144:0x00b8, B:146:0x00bc, B:158:0x0116, B:168:0x0134, B:165:0x0128, B:169:0x0137, B:171:0x013b, B:175:0x0157, B:106:0x002c, B:108:0x0034, B:122:0x006a, B:123:0x006f, B:109:0x0039, B:111:0x003f, B:113:0x0043, B:114:0x0048, B:120:0x0062, B:117:0x004e, B:119:0x005f, B:127:0x0077, B:128:0x007a, B:130:0x007c, B:131:0x0080, B:147:0x00c8, B:149:0x00d0, B:157:0x00ea, B:159:0x0119, B:160:0x0120, B:150:0x00d5, B:152:0x00db, B:154:0x00df, B:155:0x00e4, B:162:0x0124, B:163:0x0126, B:140:0x009e, B:142:0x00ab, B:177:0x015c, B:172:0x0144, B:174:0x014e), top: B:190:0x001b, inners: #0, #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00bc A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #1 {all -> 0x0171, blocks: (B:103:0x001b, B:105:0x0020, B:136:0x008c, B:133:0x0082, B:182:0x0169, B:183:0x016c, B:137:0x008f, B:139:0x0095, B:143:0x00b5, B:179:0x015e, B:144:0x00b8, B:146:0x00bc, B:158:0x0116, B:168:0x0134, B:165:0x0128, B:169:0x0137, B:171:0x013b, B:175:0x0157, B:106:0x002c, B:108:0x0034, B:122:0x006a, B:123:0x006f, B:109:0x0039, B:111:0x003f, B:113:0x0043, B:114:0x0048, B:120:0x0062, B:117:0x004e, B:119:0x005f, B:127:0x0077, B:128:0x007a, B:130:0x007c, B:131:0x0080, B:147:0x00c8, B:149:0x00d0, B:157:0x00ea, B:159:0x0119, B:160:0x0120, B:150:0x00d5, B:152:0x00db, B:154:0x00df, B:155:0x00e4, B:162:0x0124, B:163:0x0126, B:140:0x009e, B:142:0x00ab, B:177:0x015c, B:172:0x0144, B:174:0x014e), top: B:190:0x001b, inners: #0, #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x013b A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #1 {all -> 0x0171, blocks: (B:103:0x001b, B:105:0x0020, B:136:0x008c, B:133:0x0082, B:182:0x0169, B:183:0x016c, B:137:0x008f, B:139:0x0095, B:143:0x00b5, B:179:0x015e, B:144:0x00b8, B:146:0x00bc, B:158:0x0116, B:168:0x0134, B:165:0x0128, B:169:0x0137, B:171:0x013b, B:175:0x0157, B:106:0x002c, B:108:0x0034, B:122:0x006a, B:123:0x006f, B:109:0x0039, B:111:0x003f, B:113:0x0043, B:114:0x0048, B:120:0x0062, B:117:0x004e, B:119:0x005f, B:127:0x0077, B:128:0x007a, B:130:0x007c, B:131:0x0080, B:147:0x00c8, B:149:0x00d0, B:157:0x00ea, B:159:0x0119, B:160:0x0120, B:150:0x00d5, B:152:0x00db, B:154:0x00df, B:155:0x00e4, B:162:0x0124, B:163:0x0126, B:140:0x009e, B:142:0x00ab, B:177:0x015c, B:172:0x0144, B:174:0x014e), top: B:190:0x001b, inners: #0, #5, #8 }] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachFragment(Fragment fragment) {
        Object obj;
        Object obj2;
        long j;
        boolean zA00;
        Boolean bool;
        boolean zA0F;
        int i;
        boolean zBooleanValue;
        Boolean bool2;
        super.onAttachFragment(fragment);
        C137126bg c137126bg = this.A0N;
        Preconditions.checkNotNull(c137126bg);
        C137116bf c137116bf = c137126bg.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c137116bf.A0r;
        c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onAttachFragment");
        try {
            if (c137116bf.A0R != null) {
                obj = c137116bf.A0R;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                if (c137116bf.A0M == null) {
                }
                if (c137116bf.A0M != obj2) {
                }
                return;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A02("messaging.montage.composer.montagethreadcomposerintegration.composerlifecycle.MontageComposeFragmentComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.montage.composer.plugins.montagethreadcomposerintegration.MontageComposerMontagethreadcomposerintegrationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = C7O9.A00;
                        if (i3 != i2 || (bool2 = C7O9.A01) == null) {
                            if (C7O9.A01 == null || i3 != i2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.montage.composer.montagethreadcomposerintegration.MontageComposerMontagethreadcomposerintegrationKillSwitch");
                                try {
                                    try {
                                        C7O9.A01 = true;
                                        C7O9.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C7O9.A01.booleanValue();
                        } else {
                            zBooleanValue = bool2.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c137116bf.A0R = C1Y5.A02;
                    } else {
                        c137116bf.A0R = C1Y5.A03;
                    }
                    C18P.A17(c1ye);
                    obj = c137116bf.A0R;
                    obj2 = C1Y5.A03;
                    if (obj != obj2) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.montage.composer.montagethreadcomposerintegration.composerlifecycle.MontageComposeFragmentComposerLifecycleImplementation", "onAttachFragment");
                        try {
                            try {
                                EBB ebb = c137116bf.A0q;
                                C24750yX.A0G(fragment, 0);
                                C24750yX.A0G(ebb, 1);
                                if (fragment instanceof MontageComposerFragment) {
                                    MontageComposerFragment montageComposerFragment = (MontageComposerFragment) fragment;
                                    montageComposerFragment.A07 = new ACK(ebb, montageComposerFragment, 0);
                                }
                                C18P.A18(c1ye);
                            } catch (Throwable th) {
                                th = th;
                                if (!zA0F) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                    if (c137116bf.A0M == null) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A02("messaging.composer.writewithai.composerlifecycle.WriteWithAiComposerLifecycleImplementation");
                        try {
                            try {
                                Boolean boolBZU2 = c137116bf.A0m.BZU("com.facebook.messaging.composer.writewithai.plugins.ComposerWritewithaiKillSwitch");
                                if (boolBZU2 != null) {
                                    zA00 = boolBZU2.booleanValue();
                                } else {
                                    int i4 = C1Y5.A00;
                                    zA00 = (AbstractC180048dI.A00 != i4 || (bool = AbstractC180048dI.A01) == null) ? AbstractC180048dI.A00(c1ye, atomicIntegerA15, i4) : bool.booleanValue();
                                }
                                if (zA00) {
                                    EBB ebb2 = c137116bf.A0q;
                                    InterfaceC161447h8 interfaceC161447h8 = c137116bf.A0o;
                                    C24750yX.A0H(ebb2, 1, interfaceC161447h8);
                                    WriteWithAiComposerLifecycleImplementation writeWithAiComposerLifecycleImplementation = new WriteWithAiComposerLifecycleImplementation();
                                    writeWithAiComposerLifecycleImplementation.A01 = ebb2;
                                    writeWithAiComposerLifecycleImplementation.A00 = interfaceC161447h8;
                                    DZX dzx = new DZX();
                                    dzx.A01 = ebb2;
                                    dzx.A00 = interfaceC161447h8;
                                    dzx.A02 = true;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C207889tm c207889tm = new C207889tm(dzx);
                                    c207889tm.A00 = new C187988su(writeWithAiComposerLifecycleImplementation, 1);
                                    writeWithAiComposerLifecycleImplementation.A02 = c207889tm;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c137116bf.A09 = writeWithAiComposerLifecycleImplementation;
                                    c137116bf.A0M = C1Y5.A02;
                                } else {
                                    c137116bf.A0M = obj2;
                                }
                                C18P.A17(c1ye);
                            } catch (Exception e3) {
                                c137116bf.A0M = obj2;
                                throw e3;
                            }
                        } finally {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                            }
                            i = -1763805368;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    }
                    if (c137116bf.A0M != obj2) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.composer.writewithai.composerlifecycle.WriteWithAiComposerLifecycleImplementation", "onAttachFragment");
                        WriteWithAiComposerLifecycleImplementation writeWithAiComposerLifecycleImplementation2 = c137116bf.A09;
                        C24750yX.A0G(fragment, 0);
                        if (fragment instanceof WriteWithAiDialogFragment) {
                            C207889tm c207889tm2 = writeWithAiComposerLifecycleImplementation2.A02;
                            C24750yX.A0G(c207889tm2, 0);
                            ((WriteWithAiDialogFragment) fragment).A04 = c207889tm2;
                        }
                        C18P.A18(c1ye);
                    }
                    return;
                } catch (Exception e4) {
                    c137116bf.A0R = C1Y5.A03;
                    throw e4;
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
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A0e != configuration.orientation) {
            this.A0g = this.A0A.A04();
            A1d();
        }
        this.A0e = configuration.orientation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ad  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        C137306c4 c137306c4;
        FbUserSession fbUserSession;
        int iA02 = C0DX.A02(1317303663);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.A0f);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            z = bundle2.getBoolean("transparent_theme_enabled");
        }
        View viewA00 = !z ? ((C35251fe) C1C7.A02(requireContext(), this.A00, 68122)).A00(layoutInflaterCloneInContext, viewGroup, (C41001qk) C272118f.A01(65931)) : layoutInflaterCloneInContext.inflate(C01932._name_removed__res_0x7f1e0574, viewGroup, false);
        AnonymousClass066.A00(viewA00);
        InterfaceC164957n2 interfaceC164957n2 = (InterfaceC164957n2) viewA00.requireViewById(R.id._name_removed__res_0x7f0b0530);
        this.A0B = interfaceC164957n2;
        ((View) interfaceC164957n2).setLayoutDirection(0);
        InterfaceC164957n2 interfaceC164957n22 = this.A0B;
        FbUserSession fbUserSession2 = this.A00;
        AnonymousClass066.A00(fbUserSession2);
        OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n22;
        oneLineComposerView.A0B = fbUserSession2;
        if (fbUserSession2 != null) {
            Object objA05 = AbstractC272018e.A05(160);
            Object obj = objA05;
            if (objA05 != null) {
                Context context = oneLineComposerView.getContext();
                FbUserSession fbUserSession3 = oneLineComposerView.A0B;
                C867341v c867341v = oneLineComposerView.A0b;
                C867441w c867441w = oneLineComposerView.A0X;
                AbstractC272018e.A0F((C4MP) objA05);
                try {
                    C137306c4 c137306c42 = new C137306c4(context, fbUserSession3, c867441w, c867341v);
                    AbstractC272018e.A0D();
                    oneLineComposerView.A0c = c137306c42;
                    oneLineComposerView.A0Z.A05 = fbUserSession2;
                    OneLineComposerView oneLineComposerView2 = (OneLineComposerView) this.A0B;
                    oneLineComposerView2.A0A = this.mFragmentManager;
                    InterfaceC165107nL interfaceC165107nL = this.A0S;
                    EBB ebb = this.A1a;
                    c137306c4 = oneLineComposerView2.A0c;
                    if (c137306c4 != null) {
                        c137306c4.A02 = interfaceC165107nL;
                    }
                    C865541d c865541d = oneLineComposerView2.A0Z;
                    fbUserSession = oneLineComposerView2.A0B;
                    if (fbUserSession == null) {
                        C137346c8 c137346c8 = new C137346c8(oneLineComposerView2, ebb);
                        C137356c9 c137356c9 = (C137356c9) AbstractC272018e.A07(c865541d.A0F, 65762);
                        BetterEditTextView betterEditTextView = c865541d.A0Q;
                        C24750yX.A0G(betterEditTextView, 1);
                        C24750yX.A0G(interfaceC165107nL, 2);
                        betterEditTextView.A0A = new String[]{"image/png", "image/gif", "image/jpeg", "image/webp"};
                        betterEditTextView.A03 = new C137386cC(fbUserSession, c137346c8, c137356c9, interfaceC165107nL);
                        C866241k c866241k = ((OneLineComposerView) this.A0B).A0Z.A0P;
                        View.OnKeyListener onKeyListener = this.A0x;
                        C24750yX.A0G(onKeyListener, 0);
                        c866241k.A02.setOnKeyListener(onKeyListener);
                        C866241k c866241k2 = ((OneLineComposerView) this.A0B).A0Z.A0P;
                        C137396cD c137396cD = new InterfaceC44350KvD() { // from class: X.6cD
                            public /* synthetic */ C137396cD() {
                            }

                            @Override // p000X.InterfaceC44350KvD
                            public final void CT9() {
                                C136646ar c136646ar = this.A00;
                                C136646ar.A0R(c136646ar, new SelectTextEvent(AbstractC93754aD.A0U(c136646ar).A02.getSelectionStart(), AbstractC93754aD.A0U(c136646ar).A02.getSelectionEnd()));
                            }
                        };
                        BetterEditTextView betterEditTextView2 = c866241k2.A02;
                        List arrayList = betterEditTextView2.A06;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            betterEditTextView2.A06 = arrayList;
                        }
                        arrayList.add(c137396cD);
                        C136686aw c136686aw = this.A1Y;
                        c136686aw.A00 = this.A0B;
                        this.A0W = C43961wV.A00((ViewStub) viewA00.findViewById(R.id._name_removed__res_0x7f0b11b1));
                        this.A0W.A02 = new InterfaceC76003eL() { // from class: X.6cE
                            public final /* synthetic */ Parcelable A00;
                            public final /* synthetic */ C136646ar A01;

                            public /* synthetic */ C137406cE(Parcelable parcelable, C136646ar this) {
                                c136646ar = this;
                                parcelable = parcelable;
                            }

                            @Override // p000X.InterfaceC76003eL
                            public final void C98(View view) {
                                C136646ar c136646ar = c136646ar;
                                Parcelable parcelable = parcelable;
                                C136916bJ c136916bJ = c136646ar.A0L;
                                if (c136916bJ != null) {
                                    FbUserSession fbUserSession4 = c136646ar.A00;
                                    if (fbUserSession4 != null) {
                                        PlatformMenuView platformMenuView = (PlatformMenuView) view;
                                        Preconditions.checkNotNull(platformMenuView);
                                        PlatformMenuSavedState platformMenuSavedState = (PlatformMenuSavedState) parcelable;
                                        c136916bJ.A06 = platformMenuView;
                                        platformMenuView.A03 = new C22814As8(fbUserSession4, c136916bJ);
                                        if (platformMenuSavedState != null) {
                                            c136916bJ.A0A = platformMenuSavedState.A01;
                                            c136916bJ.A07 = platformMenuSavedState.A00;
                                            c136916bJ.A09 = platformMenuSavedState.A02 ? C0RG.A00 : C0RG.A01;
                                        }
                                        C1Dq c1Dq = new C1Dq((C4DX) c136916bJ.A0C);
                                        c1Dq.A05(new C187698sN(fbUserSession4, c136916bJ, 5), "platform_postback_finished");
                                        C28301Dr c28301DrA02 = c1Dq.A02();
                                        c136916bJ.A02 = c28301DrA02;
                                        c28301DrA02.Cm1();
                                        return;
                                    }
                                    Preconditions.checkNotNull(fbUserSession4);
                                } else {
                                    Preconditions.checkNotNull(c136916bJ);
                                }
                                throw C0RU.createAndThrow();
                            }
                        };
                        C137416cF c137416cF = (C137416cF) this.A14.get();
                        FbUserSession fbUserSession4 = this.A00;
                        if (fbUserSession4 != null) {
                            C43961wV c43961wVA00 = C43961wV.A00((ViewStub) viewA00.findViewById(R.id._name_removed__res_0x7f0b1277));
                            boolean z2 = this.mFragmentId == R.id._name_removed__res_0x7f0b0e20;
                            C0X0 c0x0 = this.mFragmentManager;
                            C137426cG c137426cG = new C137426cG(this);
                            C180208df c180208df = this.A0I;
                            ThreadSummary threadSummary = c180208df != null ? c180208df.A02 : null;
                            C24750yX.A0G(c0x0, 3);
                            c137416cF.A04 = c43961wVA00;
                            c137416cF.A08 = z2;
                            c137416cF.A00 = c137426cG;
                            c137416cF.A03 = threadSummary;
                            c43961wVA00.A02 = new InterfaceC76003eL() { // from class: X.6cI
                                public final /* synthetic */ FbUserSession A00;
                                public final /* synthetic */ C137436cH A01;
                                public final /* synthetic */ C137416cF A02;
                                public final /* synthetic */ ThreadSummary A03;

                                public C137446cI(FbUserSession fbUserSession42, C137436cH c137436cH, C137416cF c137416cF2, ThreadSummary threadSummary2) {
                                    c137416cF = c137416cF2;
                                    c137436cH = c137436cH;
                                    fbUserSession = fbUserSession42;
                                    threadSummary = threadSummary2;
                                }

                                @Override // p000X.InterfaceC76003eL
                                public final void C98(View view) {
                                    C24750yX.A0G(view, 0);
                                    QuickReplyContainerView quickReplyContainerView = (QuickReplyContainerView) view;
                                    C181748gx c181748gxA00 = C137416cF.A00(c137416cF);
                                    C137436cH c137436cH = c137436cH;
                                    FbUserSession fbUserSession5 = fbUserSession;
                                    ThreadSummary threadSummary2 = threadSummary;
                                    C24750yX.A0G(quickReplyContainerView, 0);
                                    C24750yX.A0G(c137436cH, 1);
                                    c181748gxA00.A0B = quickReplyContainerView;
                                    c181748gxA00.A07 = fbUserSession5;
                                    c181748gxA00.A06 = quickReplyContainerView.A00;
                                    c181748gxA00.A0A = c137436cH;
                                    c181748gxA00.A0F = threadSummary2;
                                    C95K c95k = new C95K(c181748gxA00);
                                    C0M4 c0m4 = c181748gxA00.A0Q.A00;
                                    ((C95L) c0m4.get()).A01 = c95k;
                                    RecyclerView recyclerView = c181748gxA00.A06;
                                    if (recyclerView != null) {
                                        recyclerView.A19((C4K7) c0m4.get());
                                    }
                                    QuickReplyContainerView quickReplyContainerView2 = c181748gxA00.A0B;
                                    c181748gxA00.A08 = quickReplyContainerView2 != null ? quickReplyContainerView2.A01 : null;
                                    quickReplyContainerView.requestLayout();
                                }
                            };
                            if (z2) {
                                ((C137456cJ) C1C7.A02(null, fbUserSession42, 69131)).A0C.put(Integer.valueOf(c137416cF2.hashCode()), new C137516cP(fbUserSession42, c137416cF2));
                            }
                            InterfaceC164957n2 interfaceC164957n23 = this.A0B;
                            C137526cQ c137526cQ = new C137526cQ(this);
                            OneLineComposerView oneLineComposerView3 = (OneLineComposerView) interfaceC164957n23;
                            oneLineComposerView3.A0S = c137526cQ;
                            C137306c4 c137306c43 = oneLineComposerView3.A0c;
                            if (c137306c43 != null) {
                                c137306c43.A00 = c137526cQ;
                                c137306c43.A04.A00 = c137526cQ;
                                ((AbstractC187838sf) c137306c43.A05).A00 = c137526cQ;
                                ((AbstractC187838sf) c137306c43.A03).A00 = c137526cQ;
                            }
                            C866241k.A00(oneLineComposerView3.A0Z.A0P).A03.add(new C4ZP() { // from class: X.6cR
                                public C137536cR() {
                                }

                                /* JADX WARN: Removed duplicated region for block: B:418:0x011c A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:452:0x019d A[Catch: all -> 0x06a8, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:454:0x01a1 A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:475:0x0244 A[Catch: Exception -> 0x0696, all -> 0x0698, TRY_LEAVE, TryCatch #12 {all -> 0x0698, blocks: (B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a), top: B:699:0x01aa, outer: #5, inners: #6 }] */
                                /* JADX WARN: Removed duplicated region for block: B:479:0x0253 A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:488:0x0285 A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:509:0x02f4 A[Catch: Exception -> 0x0696, all -> 0x0698, PHI: r5
                                  0x02f4: PHI (r5v134 X.6ch) = (r5v133 X.6ch), (r5v139 X.6ch) binds: [B:506:0x02e4, B:508:0x02f2] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #12 {all -> 0x0698, blocks: (B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a), top: B:699:0x01aa, outer: #5, inners: #6 }] */
                                /* JADX WARN: Removed duplicated region for block: B:513:0x0302 A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:534:0x0397 A[Catch: Exception -> 0x039a, all -> 0x039e, TRY_LEAVE, TryCatch #15 {all -> 0x039e, blocks: (B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:709:0x0326, outer: #5, inners: #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:543:0x03ac A[Catch: all -> 0x06a8, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:545:0x03b0 A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:575:0x043f A[Catch: Exception -> 0x0696, all -> 0x0698, TryCatch #12 {all -> 0x0698, blocks: (B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a), top: B:699:0x01aa, outer: #5, inners: #6 }] */
                                /* JADX WARN: Removed duplicated region for block: B:577:0x0449  */
                                /* JADX WARN: Removed duplicated region for block: B:578:0x044d  */
                                /* JADX WARN: Removed duplicated region for block: B:583:0x045a A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:636:0x057b A[Catch: all -> 0x06a8, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:638:0x057f A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:656:0x0609 A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:671:0x065c A[Catch: all -> 0x06a8, TRY_LEAVE, TryCatch #5 {all -> 0x06a8, blocks: (B:375:0x0047, B:377:0x004d, B:379:0x005d, B:423:0x0133, B:685:0x06a4, B:686:0x06a7, B:380:0x0060, B:382:0x0065, B:400:0x00ed, B:415:0x0113, B:412:0x0109, B:416:0x0116, B:418:0x011c, B:426:0x013d, B:427:0x0140, B:429:0x0144, B:441:0x017e, B:451:0x019a, B:448:0x0190, B:452:0x019d, B:454:0x01a1, B:476:0x024a, B:682:0x0699, B:477:0x024d, B:479:0x0253, B:485:0x027c, B:486:0x027f, B:488:0x0285, B:510:0x02f9, B:511:0x02fc, B:513:0x0302, B:515:0x031f, B:516:0x0322, B:518:0x0326, B:532:0x038d, B:542:0x03a9, B:539:0x039f, B:543:0x03ac, B:545:0x03b0, B:580:0x0451, B:581:0x0454, B:583:0x045a, B:610:0x04f4, B:611:0x04f7, B:613:0x04fb, B:625:0x055c, B:635:0x0578, B:632:0x056e, B:636:0x057b, B:638:0x057f, B:653:0x0602, B:654:0x0605, B:656:0x0609, B:668:0x0655, B:665:0x0649, B:669:0x0658, B:671:0x065c, B:678:0x0692, B:657:0x0612, B:659:0x061a, B:660:0x0641, B:662:0x0645, B:663:0x0647, B:383:0x0071, B:385:0x0079, B:399:0x00b8, B:401:0x00ef, B:402:0x00f6, B:386:0x007e, B:388:0x0084, B:390:0x0088, B:391:0x008d, B:397:0x00b0, B:394:0x0093, B:396:0x00ad, B:406:0x00fe, B:407:0x0101, B:409:0x0103, B:410:0x0107, B:614:0x0507, B:616:0x050f, B:624:0x0529, B:626:0x055f, B:627:0x0566, B:617:0x0514, B:619:0x051a, B:621:0x051e, B:622:0x0523, B:629:0x056a, B:630:0x056c, B:430:0x0150, B:432:0x0158, B:440:0x0172, B:442:0x0181, B:443:0x0188, B:433:0x015d, B:435:0x0163, B:437:0x0167, B:438:0x016c, B:445:0x018c, B:446:0x018e, B:378:0x0056, B:421:0x0131, B:419:0x0125, B:455:0x01aa, B:457:0x01c5, B:459:0x01ca, B:460:0x01cd, B:462:0x01d5, B:464:0x01d9, B:466:0x0200, B:467:0x0204, B:474:0x0224, B:475:0x0244, B:680:0x0697, B:480:0x025c, B:482:0x0266, B:484:0x026a, B:489:0x028e, B:491:0x0294, B:494:0x029f, B:496:0x02a7, B:497:0x02bc, B:500:0x02c2, B:504:0x02d7, B:503:0x02d2, B:505:0x02e2, B:507:0x02e6, B:509:0x02f4, B:514:0x030b, B:546:0x03b9, B:548:0x03d3, B:550:0x03db, B:552:0x03df, B:555:0x03e6, B:557:0x03f8, B:558:0x03fa, B:560:0x040a, B:562:0x0418, B:563:0x041a, B:565:0x0420, B:567:0x0428, B:569:0x042c, B:571:0x0435, B:573:0x043b, B:575:0x043f, B:576:0x0445, B:584:0x0463, B:586:0x0475, B:588:0x047b, B:589:0x0482, B:601:0x04ac, B:603:0x04b0, B:604:0x04c6, B:606:0x04e6, B:608:0x04ea, B:609:0x04ee, B:592:0x0494, B:594:0x0498, B:596:0x049e, B:639:0x0588, B:641:0x0599, B:642:0x059b, B:644:0x05ac, B:645:0x05b0, B:647:0x05be, B:649:0x05ce, B:651:0x05f0, B:652:0x05f2, B:672:0x0665, B:674:0x0676, B:675:0x0678, B:677:0x068a, B:519:0x0332, B:521:0x033a, B:529:0x0354, B:531:0x0365, B:533:0x0390, B:534:0x0397, B:522:0x033f, B:524:0x0345, B:526:0x0349, B:527:0x034e, B:536:0x039b, B:537:0x039d), top: B:698:0x0047, inners: #3, #4, #7, #8, #9, #12, #15 }] */
                                /* JADX WARN: Removed duplicated region for block: B:701:0x04fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:702:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:709:0x0326 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                @Override // p000X.C4ZP
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void A85(Editable editable, boolean z3) {
                                    Object obj2;
                                    Object obj3;
                                    long j;
                                    boolean zA00;
                                    Boolean bool;
                                    boolean zA002;
                                    Boolean bool2;
                                    boolean zA003;
                                    Boolean bool3;
                                    ThreadViewParams threadViewParams;
                                    int i;
                                    C152787Cp c152787Cp;
                                    EnumC28021Bz enumC28021Bz;
                                    ThreadKey threadKey;
                                    InterfaceC161457h9 interfaceC161457h9;
                                    C180208df c180208dfA00;
                                    boolean z4;
                                    Capabilities capabilities;
                                    ThreadKey threadKey2;
                                    int length;
                                    ThreadKey threadKey3;
                                    boolean zA0F;
                                    int i2;
                                    boolean zBooleanValue;
                                    Boolean bool4;
                                    boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(editable.toString());
                                    C136646ar c136646ar = this.A00;
                                    if (zStringIsNullOrEmpty) {
                                        C7n9 c7n9 = c136646ar.A0G;
                                        if (c7n9 != null) {
                                            c7n9.Bwr();
                                        }
                                    } else {
                                        C152497Bi c152497Bi = (C152497Bi) c136646ar.A13.get();
                                        C180208df c180208df2 = c136646ar.A0I;
                                        c152497Bi.A00(c180208df2 != null ? c180208df2.A01 : null, C0RG.A00);
                                    }
                                    C137096bd c137096bd = c136646ar.A0O;
                                    if (c137096bd != null) {
                                        C137086bc c137086bc = c137096bd.A00.A00;
                                        AtomicInteger atomicIntegerA15 = C18N.A15();
                                        C1YE c1ye = c137086bc.A0X;
                                        c1ye.A05("messaging.composer.textwatcher.ComposerTextWatcherInterfaceSpec", "afterTextChanged");
                                        try {
                                            if (C137086bc.A03(c137086bc)) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.emoji.emojiemoticonreplacement.composertextwatcher.EmojiEmoticonReplacementComposerTextWatcherImplementation", "afterTextChanged");
                                                try {
                                                    try {
                                                        C273418w.A0G(c137086bc.A0A.A01);
                                                        C18P.A18(c1ye);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i2 = 820237276;
                                                        C0CT.A00(j, i2);
                                                        throw th;
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            if (c137086bc.A0I == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A02("messaging.composer.richtext.implementations.composertextwatcher.RichTextComposerPreviewTextWatcherImplementation");
                                                try {
                                                    try {
                                                        Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.composer.richtext.plugins.implementations.ComposerRichtextImplementationsKillSwitch");
                                                        if (boolBZU != null) {
                                                            zBooleanValue = boolBZU.booleanValue();
                                                        } else {
                                                            int i3 = C1Y5.A00;
                                                            int i4 = AbstractC155387Nl.A00;
                                                            if (i4 != i3 || (bool4 = AbstractC155387Nl.A01) == null) {
                                                                if (AbstractC155387Nl.A01 == null || i4 != i3) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A03("messaging.composer.richtext.implementations.ComposerRichtextImplementationsKillSwitch");
                                                                    try {
                                                                        try {
                                                                            AbstractC155387Nl.A01 = C18P.A0b(C1CO.A08(), 36322589961899148L);
                                                                            AbstractC155387Nl.A00 = i3;
                                                                        } finally {
                                                                            c1ye.A01();
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        throw e2;
                                                                    }
                                                                }
                                                                zBooleanValue = AbstractC155387Nl.A01.booleanValue();
                                                            } else {
                                                                zBooleanValue = bool4.booleanValue();
                                                            }
                                                        }
                                                        if (zBooleanValue) {
                                                            Context context2 = c137086bc.A0Q;
                                                            C24750yX.A0G(context2, 1);
                                                            RichTextComposerPreviewTextWatcherImplementation richTextComposerPreviewTextWatcherImplementation = new RichTextComposerPreviewTextWatcherImplementation();
                                                            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context2);
                                                            richTextComposerPreviewTextWatcherImplementation.A00 = migColorSchemeA0Y;
                                                            richTextComposerPreviewTextWatcherImplementation.A01 = new C54212bL(context2, null, null, -1, -1, migColorSchemeA0Y.BCT(), -1, 1, -1, false, false, false, false, false, false, true);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            c137086bc.A07 = richTextComposerPreviewTextWatcherImplementation;
                                                            c137086bc.A0I = C1Y5.A02;
                                                        } else {
                                                            c137086bc.A0I = C1Y5.A03;
                                                        }
                                                        C18P.A17(c1ye);
                                                        obj2 = c137086bc.A0I;
                                                        obj3 = C1Y5.A03;
                                                        if (obj2 != obj3) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.composer.richtext.implementations.composertextwatcher.RichTextComposerPreviewTextWatcherImplementation", "afterTextChanged");
                                                            C54212bL c54212bL = c137086bc.A07.A01;
                                                            c54212bL.A03(editable);
                                                            c54212bL.A02(editable);
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (c137086bc.A0F != null) {
                                                            try {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A02("messaging.business.suggestasyoutype.composertextwatcher.SAYTComposerTextWatcher");
                                                                try {
                                                                    Boolean boolBZU2 = c137086bc.A0S.BZU("com.facebook.messaging.business.plugins.suggestasyoutype.SAYTKillSwitch");
                                                                    if (boolBZU2 != null) {
                                                                        zA00 = boolBZU2.booleanValue();
                                                                    } else {
                                                                        int i5 = C1Y5.A00;
                                                                        zA00 = (AbstractC180318dr.A00 != i5 || (bool = AbstractC180318dr.A01) == null) ? AbstractC180318dr.A00(c1ye, atomicIntegerA15, i5) : bool.booleanValue();
                                                                    }
                                                                    if (zA00) {
                                                                        FbUserSession fbUserSession5 = c137086bc.A0R;
                                                                        C24750yX.A0G(fbUserSession5, 1);
                                                                        SAYTComposerTextWatcher sAYTComposerTextWatcher = new SAYTComposerTextWatcher();
                                                                        sAYTComposerTextWatcher.A00 = fbUserSession5;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c137086bc.A02 = sAYTComposerTextWatcher;
                                                                        c137086bc.A0F = C1Y5.A02;
                                                                    } else {
                                                                        c137086bc.A0F = obj3;
                                                                    }
                                                                    C18P.A17(c1ye);
                                                                    if (c137086bc.A0F != obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.business.suggestasyoutype.composertextwatcher.SAYTComposerTextWatcher", "afterTextChanged");
                                                                        try {
                                                                            try {
                                                                                AbstractC90674Kz abstractC90674Kz = c137086bc.A0T;
                                                                                EBB ebb2 = c137086bc.A0W;
                                                                                InterfaceC161447h8 interfaceC161447h8 = c137086bc.A0U;
                                                                                AbstractC93764aE.A0k(2, abstractC90674Kz, ebb2, interfaceC161447h8);
                                                                                Object objA00 = abstractC90674Kz.A00(115342);
                                                                                C24750yX.A0K(objA00, "null cannot be cast to non-null type com.facebook.messaging.business.plugins.suggestasyoutype.statetracker.SAYTStateTracker");
                                                                                C41863Jqj c41863Jqj = (C41863Jqj) objA00;
                                                                                if (z3) {
                                                                                    ScheduledFuture scheduledFuture = c41863Jqj.A06;
                                                                                    if (scheduledFuture != null) {
                                                                                        scheduledFuture.cancel(true);
                                                                                    }
                                                                                    if (c41863Jqj.A05.isEmpty() || c41863Jqj.A04 == null) {
                                                                                        ebb2.BSc("biim_suggest_as_you_type");
                                                                                    } else {
                                                                                        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(c41863Jqj.A00, 65552));
                                                                                        String lowerCase = editable.toString().trim().toLowerCase(((C1D3) c41863Jqj.A07.get()).A04());
                                                                                        int length2 = lowerCase != null ? lowerCase.length() : 0;
                                                                                        c41863Jqj.A08.get();
                                                                                        if (length2 >= (C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSessionA08), 36315919878072773L) ? 1 : 5) && length2 <= 50) {
                                                                                            c41863Jqj.A06 = ((ScheduledExecutorService) c41863Jqj.A0A.get()).schedule(new RunnableC43112KYi(fbUserSessionA08, c41863Jqj, interfaceC161447h8, ebb2, lowerCase), 100L, TimeUnit.MILLISECONDS);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                C18P.A18(c1ye);
                                                                            } finally {
                                                                                th = th;
                                                                                if (!zA0F) {
                                                                                }
                                                                                i2 = 820237276;
                                                                                C0CT.A00(j, i2);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e3) {
                                                                            throw e3;
                                                                        }
                                                                    }
                                                                    if (C137086bc.A04(c137086bc)) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.magicwords.consumption.composertextwatcher3.MagicWordsTextWatcher3", "afterTextChanged");
                                                                        MagicWordsTextWatcher3 magicWordsTextWatcher3 = c137086bc.A0B;
                                                                        C180208df c180208dfA002 = C136696ax.A00(magicWordsTextWatcher3.A04);
                                                                        if (c180208dfA002 != null && (threadKey3 = c180208dfA002.A01) != null) {
                                                                            magicWordsTextWatcher3.A06.A03(editable, magicWordsTextWatcher3.A01, threadKey3, (C7M3) AbstractC93744aC.A0e(magicWordsTextWatcher3.A02, 164082));
                                                                        }
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                    if (C137086bc.A02(c137086bc)) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.composer.triggers.mentions.core.composertextwatcher.MentionsTextWatcherImplementation", "afterTextChanged");
                                                                        MentionsTextWatcherImplementation mentionsTextWatcherImplementation = c137086bc.A08;
                                                                        C7C2[] c7c2Arr = mentionsTextWatcherImplementation.A05;
                                                                        if (c7c2Arr != null && (length = c7c2Arr.length) != 0) {
                                                                            int iMax = -1;
                                                                            int iMin = Integer.MAX_VALUE;
                                                                            int i6 = 0;
                                                                            boolean z5 = false;
                                                                            do {
                                                                                C7C2 c7c2 = c7c2Arr[i6];
                                                                                if (editable.getSpanStart(c7c2) >= 0) {
                                                                                    iMin = Math.min(editable.getSpanStart(c7c2), iMin);
                                                                                    iMax = Math.max(editable.getSpanEnd(c7c2), iMax);
                                                                                    editable.removeSpan(c7c2);
                                                                                    z5 = true;
                                                                                }
                                                                                i6++;
                                                                            } while (i6 < length);
                                                                            if (z5) {
                                                                                int i7 = iMin - 1;
                                                                                if (editable.charAt(Math.max(i7, 0)) == ' ') {
                                                                                    iMin = i7;
                                                                                }
                                                                                editable.delete(iMin, Math.min(iMax, editable.length()));
                                                                            } else {
                                                                                mentionsTextWatcherImplementation.A05 = null;
                                                                            }
                                                                        }
                                                                        C137696ch c137696ch = mentionsTextWatcherImplementation.A03;
                                                                        if (c137696ch == null) {
                                                                            c137696ch = ((C137606cY) mentionsTextWatcherImplementation.A04.getValue()).A0A;
                                                                            mentionsTextWatcherImplementation.A03 = c137696ch;
                                                                            if (c137696ch != null) {
                                                                                C137606cY.A09(c137696ch.A01, editable);
                                                                            }
                                                                            C18P.A18(c1ye);
                                                                        }
                                                                    }
                                                                    if (C137086bc.A00(c137086bc)) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.composer.avatar.stickersuggestions.composertextwatcher.StickerSuggestionsTextWatcherImplementation", "afterTextChanged");
                                                                        ((StickerSuggestionsController) AbstractC29061Hl.A06(c137086bc.A04.A02, 66725)).A07(editable.toString());
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                    if (c137086bc.A0H != null) {
                                                                        try {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A02("messaging.composer.combinedexpression.buttons.textwatcher.ExpressionButtonTextWatcher");
                                                                            try {
                                                                                Boolean boolBZU3 = c137086bc.A0S.BZU("com.facebook.messaging.composer.combinedexpression.plugins.buttons.ComposerCombinedexpressionButtonsKillSwitch");
                                                                                if (boolBZU3 != null) {
                                                                                    zA002 = boolBZU3.booleanValue();
                                                                                } else {
                                                                                    int i8 = C1Y5.A00;
                                                                                    zA002 = (AbstractC865341a.A00 != i8 || (bool2 = AbstractC865341a.A01) == null) ? AbstractC865341a.A00(c1ye, atomicIntegerA15, i8) : bool2.booleanValue();
                                                                                }
                                                                                if (zA002) {
                                                                                    FbUserSession fbUserSession6 = c137086bc.A0R;
                                                                                    if (C18N.A1X(C1CO.A0A(fbUserSession6), 2342159139544771136L)) {
                                                                                        InterfaceC161457h9 interfaceC161457h92 = c137086bc.A0V;
                                                                                        EBB ebb3 = c137086bc.A0W;
                                                                                        Context context3 = c137086bc.A0Q;
                                                                                        AbstractC93764aE.A0j(1, interfaceC161457h92, ebb3, context3);
                                                                                        ExpressionButtonTextWatcher expressionButtonTextWatcher = new ExpressionButtonTextWatcher();
                                                                                        expressionButtonTextWatcher.A04 = interfaceC161457h92;
                                                                                        expressionButtonTextWatcher.A05 = ebb3;
                                                                                        expressionButtonTextWatcher.A00 = context3;
                                                                                        expressionButtonTextWatcher.A01 = fbUserSession6;
                                                                                        expressionButtonTextWatcher.A03 = C273318u.A00(68072);
                                                                                        expressionButtonTextWatcher.A02 = C273318u.A00(67768);
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        c137086bc.A05 = expressionButtonTextWatcher;
                                                                                        c137086bc.A0H = C1Y5.A02;
                                                                                    } else {
                                                                                        c137086bc.A0H = obj3;
                                                                                    }
                                                                                    C18P.A17(c1ye);
                                                                                    if (c137086bc.A0H != obj3) {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye.A04("messaging.composer.combinedexpression.buttons.textwatcher.ExpressionButtonTextWatcher", "afterTextChanged");
                                                                                        ExpressionButtonTextWatcher expressionButtonTextWatcher2 = c137086bc.A05;
                                                                                        FbUserSession fbUserSession7 = expressionButtonTextWatcher2.A01;
                                                                                        if (((List) ((StickerSuggestionsController) AbstractC29061Hl.A06(fbUserSession7, 66725)).A01.A01).isEmpty() && ((c180208dfA00 = C136696ax.A00((interfaceC161457h9 = expressionButtonTextWatcher2.A04))) == null || (threadKey2 = c180208dfA00.A01) == null || !threadKey2.A16())) {
                                                                                            String string = editable.toString();
                                                                                            C200209db[] c200209dbArr = (C200209db[]) editable.getSpans(0, editable.length(), C200209db.class);
                                                                                            if (c200209dbArr == null) {
                                                                                                c200209dbArr = new C200209db[0];
                                                                                            }
                                                                                            if (!((C80N) C273418w.A0D(expressionButtonTextWatcher2.A02)).A00(expressionButtonTextWatcher2.A00, fbUserSession7, c200209dbArr)) {
                                                                                                C167597sn c167597sn = (C167597sn) C273418w.A0D(expressionButtonTextWatcher2.A03);
                                                                                                C180208df c180208dfA003 = C136696ax.A00(interfaceC161457h9);
                                                                                                if (!c167597sn.A04(fbUserSession7, c180208dfA003 != null ? c180208dfA003.A01 : null, string, c200209dbArr)) {
                                                                                                    C180208df c180208dfA004 = C136696ax.A00(expressionButtonTextWatcher2.A04);
                                                                                                    if (c180208dfA004 == null || (capabilities = c180208dfA004.A04) == null) {
                                                                                                        z4 = false;
                                                                                                        expressionButtonTextWatcher2.A05.D9Y(!z4 ? AbstractC76793hO.A00(68) : "expression");
                                                                                                    } else {
                                                                                                        z4 = true;
                                                                                                        if (!capabilities.A00(59) || AbstractC18130li.A0Q(string)) {
                                                                                                        }
                                                                                                        expressionButtonTextWatcher2.A05.D9Y(!z4 ? AbstractC76793hO.A00(68) : "expression");
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        C18P.A18(c1ye);
                                                                                    }
                                                                                    if (C137086bc.A01(c137086bc)) {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye.A04("messaging.composer.analytics.analyticstextwatcher.AnalyticsTextWatcherImplementation", "afterTextChanged");
                                                                                        AnalyticsTextWatcherImplementation analyticsTextWatcherImplementation = c137086bc.A06;
                                                                                        FbUserSession fbUserSession8 = analyticsTextWatcherImplementation.A00;
                                                                                        C24750yX.A0G(fbUserSession8, 1);
                                                                                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession8, 115344);
                                                                                        if (!analyticsTextWatcherImplementation.A03 || editable.length() <= 0) {
                                                                                            if (!analyticsTextWatcherImplementation.A03 && editable.length() == 0) {
                                                                                                c29931LmA0L.get();
                                                                                                threadViewParams = analyticsTextWatcherImplementation.A02;
                                                                                                i = 20;
                                                                                            }
                                                                                            C18P.A18(c1ye);
                                                                                        } else {
                                                                                            c29931LmA0L.get();
                                                                                            threadViewParams = analyticsTextWatcherImplementation.A02;
                                                                                            i = 19;
                                                                                        }
                                                                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                                                                        if (c62112rgA0A.isSampled()) {
                                                                                            String strName = null;
                                                                                            if (threadViewParams == null || (threadKey = threadViewParams.A08) == null) {
                                                                                                c152787Cp = null;
                                                                                            } else {
                                                                                                c152787Cp = new C152787Cp();
                                                                                                AbstractC93764aE.A0s(c152787Cp, threadKey, C18O.A0g(threadKey));
                                                                                                c152787Cp.A01(AbstractC202359ip.A00(threadKey, true), "type");
                                                                                            }
                                                                                            AbstractC93754aD.A18(C72M.A07, c152787Cp, c62112rgA0A);
                                                                                            c62112rgA0A.A7f("feature_sessionid", C18O.A0e());
                                                                                            C62112rg.A07(c62112rgA0A, "stage", i);
                                                                                            c62112rgA0A.A7f("extra", "tap_in_thread");
                                                                                            if (threadViewParams != null && (enumC28021Bz = threadViewParams.A0E) != null) {
                                                                                                strName = enumC28021Bz.name();
                                                                                            }
                                                                                            AbstractC93734aB.A1M(c62112rgA0A, strName);
                                                                                            c62112rgA0A.Beo();
                                                                                        }
                                                                                        C18P.A18(c1ye);
                                                                                    }
                                                                                    if (c137086bc.A0J == null) {
                                                                                        if (c137086bc.A0J != obj3) {
                                                                                        }
                                                                                        if (c137086bc.A0D == null) {
                                                                                        }
                                                                                        if (c137086bc.A0D != obj3) {
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    try {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye.A02("messaging.composer.writewithai.textwatcher.WriteWithAiTextWatcher");
                                                                                        try {
                                                                                            Boolean boolBZU4 = c137086bc.A0S.BZU("com.facebook.messaging.composer.writewithai.plugins.ComposerWritewithaiKillSwitch");
                                                                                            if (boolBZU4 != null) {
                                                                                                zA003 = boolBZU4.booleanValue();
                                                                                            } else {
                                                                                                int i9 = C1Y5.A00;
                                                                                                zA003 = (AbstractC180048dI.A00 != i9 || (bool3 = AbstractC180048dI.A01) == null) ? AbstractC180048dI.A00(c1ye, atomicIntegerA15, i9) : bool3.booleanValue();
                                                                                            }
                                                                                            if (zA003) {
                                                                                                Context context4 = c137086bc.A0Q;
                                                                                                InterfaceC161457h9 interfaceC161457h93 = c137086bc.A0V;
                                                                                                EBB ebb4 = c137086bc.A0W;
                                                                                                FbUserSession fbUserSession9 = c137086bc.A0R;
                                                                                                C18Q.A0J(1, context4, interfaceC161457h93, ebb4, fbUserSession9);
                                                                                                WriteWithAiTextWatcher writeWithAiTextWatcher = new WriteWithAiTextWatcher();
                                                                                                writeWithAiTextWatcher.A00 = context4;
                                                                                                writeWithAiTextWatcher.A05 = interfaceC161457h93;
                                                                                                writeWithAiTextWatcher.A06 = ebb4;
                                                                                                writeWithAiTextWatcher.A01 = fbUserSession9;
                                                                                                writeWithAiTextWatcher.A04 = C273318u.A00(68072);
                                                                                                writeWithAiTextWatcher.A02 = C273318u.A00(67768);
                                                                                                writeWithAiTextWatcher.A03 = C273318u.A00(83266);
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                c137086bc.A09 = writeWithAiTextWatcher;
                                                                                                c137086bc.A0J = C1Y5.A02;
                                                                                            } else {
                                                                                                c137086bc.A0J = obj3;
                                                                                            }
                                                                                            C18P.A17(c1ye);
                                                                                            if (c137086bc.A0J != obj3) {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A04("messaging.composer.writewithai.textwatcher.WriteWithAiTextWatcher", "afterTextChanged");
                                                                                                WriteWithAiTextWatcher writeWithAiTextWatcher2 = c137086bc.A09;
                                                                                                C200209db[] c200209dbArr2 = (C200209db[]) editable.getSpans(0, editable.length(), C200209db.class);
                                                                                                if (c200209dbArr2 == null) {
                                                                                                    c200209dbArr2 = new C200209db[0];
                                                                                                }
                                                                                                C167597sn c167597sn2 = (C167597sn) C273418w.A0D(writeWithAiTextWatcher2.A04);
                                                                                                InterfaceC161457h9 interfaceC161457h94 = writeWithAiTextWatcher2.A05;
                                                                                                C180208df c180208dfA005 = C136696ax.A00(interfaceC161457h94);
                                                                                                ThreadKey threadKey4 = c180208dfA005 != null ? c180208dfA005.A01 : null;
                                                                                                String string2 = editable.toString();
                                                                                                FbUserSession fbUserSession10 = writeWithAiTextWatcher2.A01;
                                                                                                if (c167597sn2.A04(fbUserSession10, threadKey4, string2, c200209dbArr2)) {
                                                                                                    C80N c80n = (C80N) C273418w.A0D(writeWithAiTextWatcher2.A02);
                                                                                                    Context context5 = writeWithAiTextWatcher2.A00;
                                                                                                    if (!c80n.A00(context5, fbUserSession10, c200209dbArr2)) {
                                                                                                        writeWithAiTextWatcher2.A06.D9Y(AbstractC165597oP.A00(768));
                                                                                                        C6SQ c6sq = (C6SQ) C272118f.A01(68533);
                                                                                                        AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(writeWithAiTextWatcher2.A03);
                                                                                                        C180208df c180208dfA006 = C136696ax.A00(interfaceC161457h94);
                                                                                                        anonymousClass804.A06(context5, fbUserSession10, c180208dfA006 != null ? c180208dfA006.A01 : null, C70z.A02, c6sq.A00.toString(), false);
                                                                                                    }
                                                                                                }
                                                                                                C18P.A18(c1ye);
                                                                                            }
                                                                                            if (c137086bc.A0D == null) {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A02("messaging.aibot.core.imagine.textwatcher.ImagineTextWatcher");
                                                                                                try {
                                                                                                    try {
                                                                                                        if (AbstractC93764aE.A1I(c137086bc.A0S, c1ye, atomicIntegerA15)) {
                                                                                                            Context context6 = c137086bc.A0Q;
                                                                                                            EBB ebb5 = c137086bc.A0W;
                                                                                                            FbUserSession fbUserSession11 = c137086bc.A0R;
                                                                                                            AbstractC93764aE.A0j(1, context6, ebb5, fbUserSession11);
                                                                                                            ImagineTextWatcher imagineTextWatcher = new ImagineTextWatcher();
                                                                                                            imagineTextWatcher.A00 = context6;
                                                                                                            imagineTextWatcher.A03 = ebb5;
                                                                                                            imagineTextWatcher.A01 = fbUserSession11;
                                                                                                            imagineTextWatcher.A02 = C273318u.A00(67768);
                                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                            c137086bc.A00 = imagineTextWatcher;
                                                                                                            c137086bc.A0D = C1Y5.A02;
                                                                                                        } else {
                                                                                                            c137086bc.A0D = obj3;
                                                                                                        }
                                                                                                        C18P.A17(c1ye);
                                                                                                    } catch (Exception e4) {
                                                                                                        c137086bc.A0D = obj3;
                                                                                                        throw e4;
                                                                                                    }
                                                                                                } finally {
                                                                                                    th = th;
                                                                                                    j = c1ye.A00;
                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                    }
                                                                                                    i2 = -1763805368;
                                                                                                    C0CT.A00(j, i2);
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                            if (c137086bc.A0D != obj3) {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A04("messaging.aibot.core.imagine.textwatcher.ImagineTextWatcher", "afterTextChanged");
                                                                                                ImagineTextWatcher imagineTextWatcher2 = c137086bc.A00;
                                                                                                C200209db[] c200209dbArr3 = (C200209db[]) editable.getSpans(0, editable.length(), C200209db.class);
                                                                                                if (c200209dbArr3 == null) {
                                                                                                    c200209dbArr3 = new C200209db[0];
                                                                                                }
                                                                                                if (((C80N) C273418w.A0D(imagineTextWatcher2.A02)).A00(imagineTextWatcher2.A00, imagineTextWatcher2.A01, c200209dbArr3)) {
                                                                                                    imagineTextWatcher2.A03.D9Y("imagine");
                                                                                                }
                                                                                                C18P.A18(c1ye);
                                                                                            }
                                                                                            return;
                                                                                        } catch (Exception e5) {
                                                                                            c137086bc.A0J = obj3;
                                                                                            throw e5;
                                                                                        }
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                        j = c1ye.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i2 = -1763805368;
                                                                                        C0CT.A00(j, i2);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } catch (Exception e6) {
                                                                                c137086bc.A0H = obj3;
                                                                                throw e6;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                                throw th;
                                                                            }
                                                                            i2 = -1763805368;
                                                                            C0CT.A00(j, i2);
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        if (c137086bc.A0H != obj3) {
                                                                        }
                                                                        if (C137086bc.A01(c137086bc)) {
                                                                        }
                                                                        if (c137086bc.A0J == null) {
                                                                        }
                                                                    }
                                                                } catch (Exception e7) {
                                                                    c137086bc.A0F = obj3;
                                                                    throw e7;
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                    throw th;
                                                                }
                                                                i2 = -1763805368;
                                                                C0CT.A00(j, i2);
                                                                throw th;
                                                            }
                                                        } else {
                                                            if (c137086bc.A0F != obj3) {
                                                            }
                                                            if (C137086bc.A04(c137086bc)) {
                                                            }
                                                            if (C137086bc.A02(c137086bc)) {
                                                            }
                                                            if (C137086bc.A00(c137086bc)) {
                                                            }
                                                            if (c137086bc.A0H != null) {
                                                            }
                                                        }
                                                    } catch (Exception e8) {
                                                        c137086bc.A0I = C1Y5.A03;
                                                        throw e8;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i2 = -1763805368;
                                                    C0CT.A00(j, i2);
                                                    throw th;
                                                }
                                            } else {
                                                obj2 = c137086bc.A0I;
                                                obj3 = C1Y5.A03;
                                                if (obj2 != obj3) {
                                                }
                                                if (c137086bc.A0F != null) {
                                                }
                                            }
                                            C0CT.A00(j, i2);
                                            throw th;
                                        } finally {
                                            c1ye.A00();
                                        }
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:132:0x004f A[Catch: all -> 0x01bc, TRY_LEAVE, TryCatch #2 {all -> 0x01bc, blocks: (B:121:0x001c, B:123:0x002a, B:129:0x0046, B:210:0x01ad, B:212:0x01b5, B:213:0x01bb, B:130:0x0049, B:132:0x004f, B:153:0x009b, B:207:0x01a4, B:154:0x009e, B:156:0x00a4, B:189:0x0157, B:190:0x015a, B:192:0x0160, B:193:0x016c, B:195:0x0172, B:203:0x019d, B:133:0x0058, B:135:0x0062, B:137:0x0066, B:139:0x0075, B:141:0x007b, B:143:0x007f, B:145:0x0087, B:147:0x008b, B:149:0x008f, B:152:0x0096, B:205:0x01a2, B:157:0x00ad, B:159:0x00b3, B:160:0x00b7, B:162:0x00bb, B:165:0x00cb, B:181:0x0131, B:182:0x0133, B:184:0x013f, B:186:0x014b, B:187:0x0152, B:188:0x0156, B:169:0x00e6, B:171:0x00e9, B:173:0x0102, B:175:0x0113, B:176:0x0119, B:178:0x011f, B:179:0x0129, B:180:0x012e, B:196:0x017b, B:199:0x0185, B:200:0x0193, B:202:0x019b, B:124:0x0033, B:126:0x0042), top: B:221:0x001c, inners: #0, #1 }] */
                                /* JADX WARN: Removed duplicated region for block: B:156:0x00a4 A[Catch: all -> 0x01bc, TRY_LEAVE, TryCatch #2 {all -> 0x01bc, blocks: (B:121:0x001c, B:123:0x002a, B:129:0x0046, B:210:0x01ad, B:212:0x01b5, B:213:0x01bb, B:130:0x0049, B:132:0x004f, B:153:0x009b, B:207:0x01a4, B:154:0x009e, B:156:0x00a4, B:189:0x0157, B:190:0x015a, B:192:0x0160, B:193:0x016c, B:195:0x0172, B:203:0x019d, B:133:0x0058, B:135:0x0062, B:137:0x0066, B:139:0x0075, B:141:0x007b, B:143:0x007f, B:145:0x0087, B:147:0x008b, B:149:0x008f, B:152:0x0096, B:205:0x01a2, B:157:0x00ad, B:159:0x00b3, B:160:0x00b7, B:162:0x00bb, B:165:0x00cb, B:181:0x0131, B:182:0x0133, B:184:0x013f, B:186:0x014b, B:187:0x0152, B:188:0x0156, B:169:0x00e6, B:171:0x00e9, B:173:0x0102, B:175:0x0113, B:176:0x0119, B:178:0x011f, B:179:0x0129, B:180:0x012e, B:196:0x017b, B:199:0x0185, B:200:0x0193, B:202:0x019b, B:124:0x0033, B:126:0x0042), top: B:221:0x001c, inners: #0, #1 }] */
                                /* JADX WARN: Removed duplicated region for block: B:165:0x00cb A[Catch: Exception -> 0x01a1, all -> 0x01a3, PHI: r12
                                  0x00cb: PHI (r12v1 X.6ch) = (r12v0 X.6ch), (r12v2 X.6ch) binds: [B:161:0x00b9, B:163:0x00c7] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x01a1, blocks: (B:133:0x0058, B:135:0x0062, B:137:0x0066, B:139:0x0075, B:141:0x007b, B:143:0x007f, B:145:0x0087, B:147:0x008b, B:149:0x008f, B:152:0x0096, B:157:0x00ad, B:159:0x00b3, B:160:0x00b7, B:162:0x00bb, B:165:0x00cb, B:181:0x0131, B:182:0x0133, B:184:0x013f, B:186:0x014b, B:187:0x0152, B:188:0x0156, B:169:0x00e6, B:171:0x00e9, B:173:0x0102, B:175:0x0113, B:176:0x0119, B:178:0x011f, B:179:0x0129, B:180:0x012e, B:196:0x017b, B:199:0x0185, B:200:0x0193, B:202:0x019b), top: B:222:0x0058, outer: #0 }] */
                                /* JADX WARN: Removed duplicated region for block: B:192:0x0160 A[Catch: all -> 0x01bc, TryCatch #2 {all -> 0x01bc, blocks: (B:121:0x001c, B:123:0x002a, B:129:0x0046, B:210:0x01ad, B:212:0x01b5, B:213:0x01bb, B:130:0x0049, B:132:0x004f, B:153:0x009b, B:207:0x01a4, B:154:0x009e, B:156:0x00a4, B:189:0x0157, B:190:0x015a, B:192:0x0160, B:193:0x016c, B:195:0x0172, B:203:0x019d, B:133:0x0058, B:135:0x0062, B:137:0x0066, B:139:0x0075, B:141:0x007b, B:143:0x007f, B:145:0x0087, B:147:0x008b, B:149:0x008f, B:152:0x0096, B:205:0x01a2, B:157:0x00ad, B:159:0x00b3, B:160:0x00b7, B:162:0x00bb, B:165:0x00cb, B:181:0x0131, B:182:0x0133, B:184:0x013f, B:186:0x014b, B:187:0x0152, B:188:0x0156, B:169:0x00e6, B:171:0x00e9, B:173:0x0102, B:175:0x0113, B:176:0x0119, B:178:0x011f, B:179:0x0129, B:180:0x012e, B:196:0x017b, B:199:0x0185, B:200:0x0193, B:202:0x019b, B:124:0x0033, B:126:0x0042), top: B:221:0x001c, inners: #0, #1 }] */
                                /* JADX WARN: Removed duplicated region for block: B:195:0x0172 A[Catch: all -> 0x01bc, TRY_LEAVE, TryCatch #2 {all -> 0x01bc, blocks: (B:121:0x001c, B:123:0x002a, B:129:0x0046, B:210:0x01ad, B:212:0x01b5, B:213:0x01bb, B:130:0x0049, B:132:0x004f, B:153:0x009b, B:207:0x01a4, B:154:0x009e, B:156:0x00a4, B:189:0x0157, B:190:0x015a, B:192:0x0160, B:193:0x016c, B:195:0x0172, B:203:0x019d, B:133:0x0058, B:135:0x0062, B:137:0x0066, B:139:0x0075, B:141:0x007b, B:143:0x007f, B:145:0x0087, B:147:0x008b, B:149:0x008f, B:152:0x0096, B:205:0x01a2, B:157:0x00ad, B:159:0x00b3, B:160:0x00b7, B:162:0x00bb, B:165:0x00cb, B:181:0x0131, B:182:0x0133, B:184:0x013f, B:186:0x014b, B:187:0x0152, B:188:0x0156, B:169:0x00e6, B:171:0x00e9, B:173:0x0102, B:175:0x0113, B:176:0x0119, B:178:0x011f, B:179:0x0129, B:180:0x012e, B:196:0x017b, B:199:0x0185, B:200:0x0193, B:202:0x019b, B:124:0x0033, B:126:0x0042), top: B:221:0x001c, inners: #0, #1 }] */
                                @Override // p000X.C4ZP
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void ABG(CharSequence charSequence, int i, int i2, int i3) {
                                    long j;
                                    ThreadKey threadKey;
                                    ImmutableMap immutableMap;
                                    C180208df c180208dfA00;
                                    Capabilities capabilities;
                                    ThreadSummary threadSummary2;
                                    boolean zA0F;
                                    C137096bd c137096bd = this.A00.A0O;
                                    if (c137096bd != null) {
                                        C137086bc c137086bc = c137096bd.A00.A00;
                                        AtomicInteger atomicIntegerA15 = C18N.A15();
                                        C1YE c1ye = c137086bc.A0X;
                                        c1ye.A05("messaging.composer.textwatcher.ComposerTextWatcherInterfaceSpec", "beforeTextChanged");
                                        try {
                                            if (!C137086bc.A03(c137086bc)) {
                                                if (C137086bc.A04(c137086bc)) {
                                                }
                                                if (C137086bc.A02(c137086bc)) {
                                                }
                                                if (C137086bc.A00(c137086bc)) {
                                                }
                                                if (C137086bc.A01(c137086bc)) {
                                                }
                                                return;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.emoji.emojiemoticonreplacement.composertextwatcher.EmojiEmoticonReplacementComposerTextWatcherImplementation", "beforeTextChanged");
                                            try {
                                                try {
                                                    ((C1511271k) C273418w.A0D(c137086bc.A0A.A01)).beforeTextChanged(charSequence, i, i2, i3);
                                                    C18P.A18(c1ye);
                                                    try {
                                                        if (C137086bc.A04(c137086bc)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.magicwords.consumption.composertextwatcher3.MagicWordsTextWatcher3", "beforeTextChanged");
                                                            try {
                                                                MagicWordsTextWatcher3 magicWordsTextWatcher3 = c137086bc.A0B;
                                                                C180208df c180208dfA002 = C136696ax.A00(magicWordsTextWatcher3.A04);
                                                                if (c180208dfA002 != null && (threadKey = c180208dfA002.A01) != null) {
                                                                    C7M3 c7m3 = (C7M3) AbstractC93744aC.A0e(magicWordsTextWatcher3.A02, 164082);
                                                                    InterfaceC161457h9 interfaceC161457h9 = magicWordsTextWatcher3.A04;
                                                                    if (interfaceC161457h9 == null || (c180208dfA00 = C136696ax.A00(interfaceC161457h9)) == null || (capabilities = c180208dfA00.A04) == null || !capabilities.A00(80) || (threadSummary2 = c180208dfA00.A02) == null || (immutableMap = threadSummary2.A1I) == null || immutableMap.isEmpty()) {
                                                                        immutableMap = null;
                                                                    }
                                                                    magicWordsTextWatcher3.A06.A05(threadKey, c7m3, charSequence, immutableMap);
                                                                }
                                                                C18P.A18(c1ye);
                                                            } catch (Exception e) {
                                                                throw e;
                                                            }
                                                        }
                                                        if (C137086bc.A02(c137086bc)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.composer.triggers.mentions.core.composertextwatcher.MentionsTextWatcherImplementation", "beforeTextChanged");
                                                            MentionsTextWatcherImplementation mentionsTextWatcherImplementation = c137086bc.A08;
                                                            if (mentionsTextWatcherImplementation.A05 != null) {
                                                                mentionsTextWatcherImplementation.A05 = null;
                                                            } else {
                                                                C137696ch c137696ch = mentionsTextWatcherImplementation.A03;
                                                                if (c137696ch == null) {
                                                                    c137696ch = ((C137606cY) mentionsTextWatcherImplementation.A04.getValue()).A0A;
                                                                    mentionsTextWatcherImplementation.A03 = c137696ch;
                                                                    if (c137696ch != null) {
                                                                        int i4 = i + i2;
                                                                        C866241k c866241k3 = c137696ch.A00;
                                                                        C200209db[] c200209dbArr = (C200209db[]) c866241k3.A0A(i, i4, C200209db.class);
                                                                        C7C2[] c7c2Arr = (C7C2[]) c866241k3.A0A(i, i4, C7C2.class);
                                                                        if (c7c2Arr.length != 0) {
                                                                            if (i2 > 0) {
                                                                                mentionsTextWatcherImplementation.A05 = c7c2Arr;
                                                                            } else {
                                                                                for (C200209db c200209db : c200209dbArr) {
                                                                                    C137606cY c137606cY = c137696ch.A01;
                                                                                    C866241k c866241k4 = c137606cY.A06;
                                                                                    C24750yX.A0G(c200209db, 0);
                                                                                    Editable text = c866241k4.A02.getText();
                                                                                    C24750yX.A0C(text);
                                                                                    if (i != text.getSpanStart(c200209db)) {
                                                                                        Editable text2 = c137606cY.A06.A02.getText();
                                                                                        C24750yX.A0C(text2);
                                                                                        if (i != text2.getSpanEnd(c200209db)) {
                                                                                            Iterator itA0z = C18N.A0z(c200209db.A02);
                                                                                            while (itA0z.hasNext()) {
                                                                                                c137606cY.A06.A07(C18N.A0o(itA0z));
                                                                                            }
                                                                                            c137606cY.A06.A07(c200209db);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (((C137626ca) C273418w.A0D(mentionsTextWatcherImplementation.A02)).A00 != null) {
                                                                                C7RZ c7rz = ((C137626ca) C273418w.A0D(mentionsTextWatcherImplementation.A02)).A00;
                                                                                if (c7rz == null) {
                                                                                    throw AnonymousClass001.A0O();
                                                                                }
                                                                                c7rz.A00++;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (C137086bc.A00(c137086bc)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.composer.avatar.stickersuggestions.composertextwatcher.StickerSuggestionsTextWatcherImplementation", "beforeTextChanged");
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (C137086bc.A01(c137086bc)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.composer.analytics.analyticstextwatcher.AnalyticsTextWatcherImplementation", "beforeTextChanged");
                                                            AnalyticsTextWatcherImplementation analyticsTextWatcherImplementation = c137086bc.A06;
                                                            if (charSequence.length() == 0 && i3 > 0) {
                                                                ((C1719780x) C273418w.A0D(analyticsTextWatcherImplementation.A01)).A00 = C18O.A0e();
                                                            }
                                                            analyticsTextWatcherImplementation.A03 = AnonymousClass001.A1O(charSequence.length());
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
                                                } catch (Exception e2) {
                                                    throw e2;
                                                }
                                            } finally {
                                                th = th;
                                                if (!zA0F) {
                                                }
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        } finally {
                                            c1ye.A00();
                                        }
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:288:0x00c1 A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:357:0x01dd A[Catch: all -> 0x044a, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:359:0x01e1 A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:371:0x022c A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:376:0x0253 A[Catch: all -> 0x044a, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:404:0x02d1 A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:455:0x0418 A[Catch: Exception -> 0x0422, all -> 0x0424, TryCatch #12 {Exception -> 0x0422, blocks: (B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c), top: B:489:0x01ea, outer: #0 }] */
                                /* JADX WARN: Removed duplicated region for block: B:469:0x043d A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #6 {all -> 0x044a, blocks: (B:256:0x001d, B:258:0x002b, B:260:0x0045, B:326:0x016b, B:464:0x0430, B:465:0x0433, B:261:0x0048, B:263:0x004d, B:275:0x0098, B:285:0x00b8, B:282:0x00ae, B:286:0x00bb, B:288:0x00c1, B:329:0x0175, B:330:0x0178, B:332:0x017c, B:346:0x01be, B:356:0x01da, B:353:0x01d0, B:357:0x01dd, B:359:0x01e1, B:368:0x0223, B:461:0x0425, B:369:0x0226, B:371:0x022c, B:373:0x024a, B:374:0x024d, B:376:0x0253, B:377:0x025f, B:379:0x0263, B:391:0x02ab, B:401:0x02ca, B:398:0x02bd, B:402:0x02cd, B:404:0x02d1, B:466:0x0434, B:467:0x0437, B:469:0x043d, B:360:0x01ea, B:362:0x0201, B:363:0x0203, B:365:0x0217, B:367:0x021d, B:459:0x0423, B:372:0x0235, B:405:0x02da, B:407:0x02f9, B:409:0x02fd, B:411:0x0301, B:413:0x0305, B:415:0x0309, B:417:0x030e, B:418:0x035e, B:422:0x036c, B:425:0x0371, B:428:0x037c, B:430:0x0380, B:432:0x0384, B:434:0x038f, B:436:0x039b, B:437:0x039e, B:438:0x03a1, B:440:0x03ac, B:442:0x03b6, B:443:0x03b9, B:444:0x03bc, B:446:0x03c6, B:448:0x03cc, B:450:0x03e3, B:451:0x03ea, B:453:0x03fa, B:454:0x0401, B:455:0x0418, B:457:0x041c, B:259:0x0034, B:324:0x0169, B:289:0x00ca, B:294:0x00e1, B:296:0x00e5, B:298:0x00ed, B:299:0x00f5, B:300:0x00f8, B:318:0x0163, B:322:0x0167, B:264:0x0059, B:266:0x0061, B:274:0x007d, B:276:0x009b, B:277:0x00a2, B:267:0x0066, B:269:0x006c, B:271:0x0070, B:272:0x0075, B:279:0x00a8, B:280:0x00ac, B:333:0x0188, B:335:0x0190, B:343:0x01ac, B:345:0x01b2, B:347:0x01c1, B:348:0x01c8, B:336:0x0195, B:338:0x019b, B:340:0x019f, B:341:0x01a4, B:350:0x01cc, B:351:0x01ce, B:380:0x026f, B:382:0x0277, B:390:0x0293, B:392:0x02ae, B:393:0x02b5, B:383:0x027c, B:385:0x0282, B:387:0x0286, B:388:0x028b, B:395:0x02b9, B:396:0x02bb), top: B:484:0x001d, inners: #0, #5, #7, #8, #11 }] */
                                /* JADX WARN: Removed duplicated region for block: B:486:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:488:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                @Override // p000X.C4ZP
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void CZI(CharSequence charSequence, int i, int i2, int i3) {
                                    long j;
                                    int i4;
                                    Object obj2;
                                    Object obj3;
                                    boolean zA00;
                                    Boolean bool;
                                    boolean zA0F;
                                    boolean zA002;
                                    Boolean bool2;
                                    String str;
                                    String str2;
                                    String str3;
                                    boolean zA003;
                                    Boolean bool3;
                                    C137096bd c137096bd = this.A00.A0O;
                                    if (c137096bd != null) {
                                        C137086bc c137086bc = c137096bd.A00.A00;
                                        AtomicInteger atomicIntegerA15 = C18N.A15();
                                        C1YE c1ye = c137086bc.A0X;
                                        c1ye.A05("messaging.composer.textwatcher.ComposerTextWatcherInterfaceSpec", "onTextChanged");
                                        Uri uri = null;
                                        try {
                                            try {
                                                if (C137086bc.A03(c137086bc)) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.emoji.emojiemoticonreplacement.composertextwatcher.EmojiEmoticonReplacementComposerTextWatcherImplementation", "onTextChanged");
                                                    try {
                                                        ((C1511271k) C273418w.A0D(c137086bc.A0A.A01)).onTextChanged(charSequence, i, i2, i3);
                                                        C18P.A18(c1ye);
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                if (c137086bc.A0K == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A02("messaging.presence.typingindicator.composertextwatcher.TypingIndicatorComposerTextWatcherImplementation");
                                                    try {
                                                        try {
                                                            Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.presence.plugins.typingindicator.PresenceTypingindicatorKillSwitch");
                                                            if (boolBZU != null) {
                                                                zA003 = boolBZU.booleanValue();
                                                            } else {
                                                                int i5 = C1Y5.A00;
                                                                zA003 = (AbstractC180218dg.A00 != i5 || (bool3 = AbstractC180218dg.A01) == null) ? AbstractC180218dg.A00(c1ye, atomicIntegerA15, i5) : bool3.booleanValue();
                                                            }
                                                            if (zA003) {
                                                                AbstractC90674Kz abstractC90674Kz = c137086bc.A0T;
                                                                Context context2 = c137086bc.A0Q;
                                                                C24750yX.A0H(abstractC90674Kz, 1, context2);
                                                                TypingIndicatorComposerTextWatcherImplementation typingIndicatorComposerTextWatcherImplementation = new TypingIndicatorComposerTextWatcherImplementation();
                                                                typingIndicatorComposerTextWatcherImplementation.A00 = abstractC90674Kz;
                                                                typingIndicatorComposerTextWatcherImplementation.A01 = AnonymousClass016.A01(new C22490AmU(28, typingIndicatorComposerTextWatcherImplementation, context2));
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c137086bc.A0C = typingIndicatorComposerTextWatcherImplementation;
                                                                c137086bc.A0K = C1Y5.A02;
                                                            } else {
                                                                c137086bc.A0K = C1Y5.A03;
                                                            }
                                                            C18P.A17(c1ye);
                                                            obj2 = c137086bc.A0K;
                                                            obj3 = C1Y5.A03;
                                                            if (obj2 != obj3) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.presence.typingindicator.composertextwatcher.TypingIndicatorComposerTextWatcherImplementation", "onTextChanged");
                                                                C180228di c180228di = (C180228di) c137086bc.A0C.A01.getValue();
                                                                if ((charSequence.length() != 0 || i != 0 || i2 != 0 || i3 != 0) && c180228di.A00 != null) {
                                                                    int length = charSequence.length();
                                                                    C180248dk c180248dk = c180228di.A00;
                                                                    if (length == 0) {
                                                                        C24750yX.A0F(c180248dk);
                                                                        c180248dk.A01();
                                                                    } else {
                                                                        C24750yX.A0F(c180248dk);
                                                                        synchronized (c180248dk) {
                                                                            if (C180248dk.A00(c180248dk)) {
                                                                                if (c180248dk.A00 == 0) {
                                                                                    ScheduledFuture scheduledFuture = c180248dk.A01;
                                                                                    if (scheduledFuture != null) {
                                                                                        scheduledFuture.cancel(false);
                                                                                    }
                                                                                    c180248dk.A01 = AbstractC93754aD.A0z(c180248dk.A06).schedule(c180248dk.A0D, 0L, TimeUnit.MILLISECONDS);
                                                                                } else {
                                                                                    ScheduledFuture scheduledFuture2 = c180248dk.A01;
                                                                                    if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
                                                                                        c180248dk.A01 = AbstractC93754aD.A0z(c180248dk.A06).schedule(c180248dk.A0D, Math.max(0L, 10000 - (C273418w.A00(c180248dk.A05) - c180248dk.A00)), TimeUnit.MILLISECONDS);
                                                                                    }
                                                                                }
                                                                                ScheduledFuture scheduledFuture3 = c180248dk.A02;
                                                                                if (scheduledFuture3 != null) {
                                                                                    scheduledFuture3.cancel(false);
                                                                                }
                                                                                c180248dk.A02 = AbstractC93754aD.A0z(c180248dk.A06).schedule(c180248dk.A0C, 10000L, TimeUnit.MILLISECONDS);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                C18P.A18(c1ye);
                                                            }
                                                            if (c137086bc.A0G == null) {
                                                                if (c137086bc.A0G != obj3) {
                                                                }
                                                                if (C137086bc.A04(c137086bc)) {
                                                                }
                                                                if (C137086bc.A00(c137086bc)) {
                                                                }
                                                                if (c137086bc.A0E == null) {
                                                                }
                                                                if (c137086bc.A0E != obj3) {
                                                                }
                                                                if (C137086bc.A01(c137086bc)) {
                                                                }
                                                                return;
                                                            }
                                                            try {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A02("messaging.business.suggestedreply.composertextwatcher.SuggestedReplyComposerTextWatcher");
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                    throw th;
                                                                }
                                                                i4 = -1763805368;
                                                                C0CT.A00(j, i4);
                                                                throw th;
                                                            }
                                                            try {
                                                                Boolean boolBZU2 = c137086bc.A0S.BZU("com.facebook.messaging.business.plugins.suggestedreply.SuggestedReplyKillSwitch");
                                                                if (boolBZU2 != null) {
                                                                    zA00 = boolBZU2.booleanValue();
                                                                } else {
                                                                    int i6 = C1Y5.A00;
                                                                    zA00 = (AbstractC180308dq.A00 != i6 || (bool = AbstractC180308dq.A01) == null) ? AbstractC180308dq.A00(c1ye, atomicIntegerA15, i6) : bool.booleanValue();
                                                                }
                                                                if (zA00 && C18P.A1O()) {
                                                                    FbUserSession fbUserSession5 = c137086bc.A0R;
                                                                    C24750yX.A0G(fbUserSession5, 1);
                                                                    SuggestedReplyComposerTextWatcher suggestedReplyComposerTextWatcher = new SuggestedReplyComposerTextWatcher();
                                                                    suggestedReplyComposerTextWatcher.A00 = fbUserSession5;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    c137086bc.A03 = suggestedReplyComposerTextWatcher;
                                                                    c137086bc.A0G = C1Y5.A02;
                                                                } else {
                                                                    c137086bc.A0G = obj3;
                                                                }
                                                                C18P.A17(c1ye);
                                                                try {
                                                                    if (c137086bc.A0G != obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.business.suggestedreply.composertextwatcher.SuggestedReplyComposerTextWatcher", "onTextChanged");
                                                                        try {
                                                                            SuggestedReplyComposerTextWatcher suggestedReplyComposerTextWatcher2 = c137086bc.A03;
                                                                            Context context3 = c137086bc.A0Q;
                                                                            AbstractC90674Kz abstractC90674Kz2 = c137086bc.A0T;
                                                                            EBB ebb2 = c137086bc.A0W;
                                                                            InterfaceC161457h9 interfaceC161457h9 = c137086bc.A0V;
                                                                            C24750yX.A0G(context3, 0);
                                                                            AbstractC93764aE.A0j(1, abstractC90674Kz2, ebb2, interfaceC161457h9);
                                                                            C180208df c180208dfA00 = C136696ax.A00(interfaceC161457h9);
                                                                            ThreadSummary threadSummary2 = c180208dfA00 != null ? c180208dfA00.A02 : null;
                                                                            C41858Jqd c41858Jqd = (C41858Jqd) abstractC90674Kz2.A00(115341);
                                                                            FbUserSession fbUserSession6 = suggestedReplyComposerTextWatcher2.A00;
                                                                            C24750yX.A0G(fbUserSession6, 1);
                                                                            if (charSequence.length() == 0) {
                                                                                C41858Jqd.A01(fbUserSession6, c41858Jqd, ebb2, threadSummary2);
                                                                            } else {
                                                                                ebb2.BSc("suggested_reply");
                                                                            }
                                                                            C18P.A18(c1ye);
                                                                        } catch (Exception e2) {
                                                                            throw e2;
                                                                        }
                                                                    }
                                                                    if (C137086bc.A04(c137086bc)) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.magicwords.consumption.composertextwatcher3.MagicWordsTextWatcher3", "onTextChanged");
                                                                        MagicWordsTextWatcher3 magicWordsTextWatcher3 = c137086bc.A0B;
                                                                        magicWordsTextWatcher3.A06.A04(magicWordsTextWatcher3.A01, charSequence, i, i2, i3);
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                    if (C137086bc.A00(c137086bc)) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.composer.avatar.stickersuggestions.composertextwatcher.StickerSuggestionsTextWatcherImplementation", "onTextChanged");
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                    if (c137086bc.A0E == null) {
                                                                        try {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A02("messaging.business.ads.whatsappnumbersharing.composertextwatcher.WhatsAppNumberSharingComposerTextWatcherImplementation");
                                                                            try {
                                                                                Boolean boolBZU3 = c137086bc.A0S.BZU("com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.BusinessAdsWhatsappnumbersharingKillSwitch");
                                                                                if (boolBZU3 != null) {
                                                                                    zA002 = boolBZU3.booleanValue();
                                                                                } else {
                                                                                    int i7 = C1Y5.A00;
                                                                                    zA002 = (AbstractC180338dt.A00 != i7 || (bool2 = AbstractC180338dt.A01) == null) ? AbstractC180338dt.A00(c1ye, atomicIntegerA15, i7) : bool2.booleanValue();
                                                                                }
                                                                                if (zA002) {
                                                                                    AbstractC90674Kz abstractC90674Kz3 = c137086bc.A0T;
                                                                                    EBB ebb3 = c137086bc.A0W;
                                                                                    Context context4 = c137086bc.A0Q;
                                                                                    FbUserSession fbUserSession7 = c137086bc.A0R;
                                                                                    C18Q.A0J(1, abstractC90674Kz3, ebb3, context4, fbUserSession7);
                                                                                    WhatsAppNumberSharingComposerTextWatcherImplementation whatsAppNumberSharingComposerTextWatcherImplementation = new WhatsAppNumberSharingComposerTextWatcherImplementation();
                                                                                    whatsAppNumberSharingComposerTextWatcherImplementation.A02 = abstractC90674Kz3;
                                                                                    whatsAppNumberSharingComposerTextWatcherImplementation.A03 = ebb3;
                                                                                    whatsAppNumberSharingComposerTextWatcherImplementation.A00 = context4;
                                                                                    whatsAppNumberSharingComposerTextWatcherImplementation.A01 = fbUserSession7;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    c137086bc.A01 = whatsAppNumberSharingComposerTextWatcherImplementation;
                                                                                    c137086bc.A0E = C1Y5.A02;
                                                                                } else {
                                                                                    c137086bc.A0E = obj3;
                                                                                }
                                                                                C18P.A17(c1ye);
                                                                            } catch (Exception e3) {
                                                                                c137086bc.A0E = obj3;
                                                                                throw e3;
                                                                            }
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            i4 = -1763805368;
                                                                            C0CT.A00(j, i4);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    if (c137086bc.A0E != obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.business.ads.whatsappnumbersharing.composertextwatcher.WhatsAppNumberSharingComposerTextWatcherImplementation", "onTextChanged");
                                                                        WhatsAppNumberSharingComposerTextWatcherImplementation whatsAppNumberSharingComposerTextWatcherImplementation2 = c137086bc.A01;
                                                                        AbstractC90674Kz abstractC90674Kz4 = whatsAppNumberSharingComposerTextWatcherImplementation2.A02;
                                                                        Context context5 = whatsAppNumberSharingComposerTextWatcherImplementation2.A00;
                                                                        C180348dv c180348dv = (C180348dv) AbstractC93744aC.A0e(abstractC90674Kz4, 67829);
                                                                        FbUserSession fbUserSession8 = whatsAppNumberSharingComposerTextWatcherImplementation2.A01;
                                                                        EBB ebb4 = whatsAppNumberSharingComposerTextWatcherImplementation2.A03;
                                                                        C24750yX.A0G(fbUserSession8, 0);
                                                                        int iA04 = AbstractC93754aD.A04(context5, ebb4, 1);
                                                                        if (c180348dv.A07) {
                                                                            ThreadKey threadKey = c180348dv.A01;
                                                                            if (threadKey != null && c180348dv.A05 == null && c180348dv.A04 == null && c180348dv.A02 == null && c180348dv.A00 < 3) {
                                                                                C1OB c1obA02 = C1O9.A02(fbUserSession8);
                                                                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                                                graphQlQueryParamSetA0U.A06("page_id", String.valueOf(threadKey.A05));
                                                                                C1E6.A0E(new C8sM(c180348dv, iA04), c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7HI.class, null, AbstractC36434HSp.A00(82), null, "fbandroid", null, -1840072134, 0, 321276018L, 321276018L, false, true))), (ExecutorService) C273418w.A0D(c180348dv.A08));
                                                                            }
                                                                            String str4 = c180348dv.A05;
                                                                            String str5 = c180348dv.A04;
                                                                            String str6 = c180348dv.A02;
                                                                            if (str4 != null && str5 != null && str6 != null && (str = c180348dv.A03) != null) {
                                                                                Uri uriA04 = null;
                                                                                try {
                                                                                    uriA04 = C0C4.A04(str);
                                                                                    uri = uriA04;
                                                                                } catch (SecurityException | UnsupportedOperationException unused) {
                                                                                }
                                                                                if (uriA04 != null && (str2 = c180348dv.A05) != null && (str3 = c180348dv.A04) != null) {
                                                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                                    int length2 = charSequence.length();
                                                                                    for (int i8 = 0; i8 < length2; i8++) {
                                                                                        char cCharAt = charSequence.charAt(i8);
                                                                                        if (Character.isLetterOrDigit(cCharAt)) {
                                                                                            sbA0k.append(cCharAt);
                                                                                        }
                                                                                    }
                                                                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                                                    int length3 = str3.length();
                                                                                    for (int i9 = 0; i9 < length3; i9++) {
                                                                                        char cCharAt2 = str3.charAt(i9);
                                                                                        if (Character.isDigit(cCharAt2)) {
                                                                                            sbA0k2.append(cCharAt2);
                                                                                        }
                                                                                    }
                                                                                    String string = sbA0k2.toString();
                                                                                    if (AbstractC18130li.A0V(sbA0k, str2, false) || AbstractC18130li.A0V(sbA0k, string, false)) {
                                                                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                                                                        HashSet hashSetA0e = AbstractC93764aE.A0e(AbstractC36434HSp.A00(430), hashSetA0x, hashSetA0x);
                                                                                        if (!hashSetA0e.contains("pageName")) {
                                                                                            hashSetA0e = C18N.A0y(hashSetA0e);
                                                                                            hashSetA0e.add("pageName");
                                                                                        }
                                                                                        ThreadKey threadKey2 = c180348dv.A01;
                                                                                        String str7 = c180348dv.A09;
                                                                                        C2N6.A07(str7, "sessionId");
                                                                                        if (!hashSetA0e.contains("sessionId")) {
                                                                                            hashSetA0e = C18N.A0y(hashSetA0e);
                                                                                            hashSetA0e.add("sessionId");
                                                                                        }
                                                                                        ebb4.CgE(new WhatsAppNumberSharingTopSheetOpenParams(uri, threadKey2, str6, str7, str5, hashSetA0e), "whatsapp_number_sharing");
                                                                                        c180348dv.A06 = true;
                                                                                    }
                                                                                } else if (c180348dv.A06) {
                                                                                    ebb4.BSc("whatsapp_number_sharing");
                                                                                    c180348dv.A06 = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                    if (C137086bc.A01(c137086bc)) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.composer.analytics.analyticstextwatcher.AnalyticsTextWatcherImplementation", "onTextChanged");
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                    return;
                                                                } finally {
                                                                    th = th;
                                                                    if (!zA0F) {
                                                                    }
                                                                    i4 = 820237276;
                                                                    C0CT.A00(j, i4);
                                                                    throw th;
                                                                }
                                                            } catch (Exception e4) {
                                                                c137086bc.A0G = obj3;
                                                                throw e4;
                                                            }
                                                        } catch (Exception e5) {
                                                            c137086bc.A0K = C1Y5.A03;
                                                            throw e5;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i4 = -1763805368;
                                                        C0CT.A00(j, i4);
                                                        throw th;
                                                    }
                                                }
                                                obj2 = c137086bc.A0K;
                                                obj3 = C1Y5.A03;
                                                if (obj2 != obj3) {
                                                }
                                                if (c137086bc.A0G == null) {
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                            }
                                            C0CT.A00(j, i4);
                                            throw th;
                                        } finally {
                                            c1ye.A00();
                                        }
                                    }
                                }
                            });
                            InterfaceC164957n2 interfaceC164957n24 = this.A0B;
                            InterfaceC161457h9 interfaceC161457h9 = this.A1Z;
                            C136706ay c136706ay = this.A1V;
                            AbstractC90674Kz abstractC90674Kz = this.A0y;
                            AbstractC90674Kz abstractC90674Kz2 = this.A01;
                            OneLineComposerView oneLineComposerView4 = (OneLineComposerView) interfaceC164957n24;
                            AbstractC272018e.A05(67885);
                            if (oneLineComposerView4.A0B != null) {
                                oneLineComposerView4.A0k = new C137556cT((ViewGroup) oneLineComposerView4.requireViewById(R.id._name_removed__res_0x7f0b054a), oneLineComposerView4.A0A, oneLineComposerView4.A0B, abstractC90674Kz, c136706ay, c136686aw, interfaceC161457h9, ebb);
                            }
                            oneLineComposerView4.A0C = abstractC90674Kz;
                            oneLineComposerView4.A0D = abstractC90674Kz2;
                            C41V c41v = oneLineComposerView4.A0i;
                            C24750yX.A0G(ebb, 0);
                            C24750yX.A0G(interfaceC161457h9, 2);
                            C24750yX.A0G(abstractC90674Kz, 3);
                            c41v.A03 = ebb;
                            c41v.A01 = c136686aw;
                            c41v.A02 = interfaceC161457h9;
                            c41v.A00 = abstractC90674Kz;
                            C41V c41v2 = oneLineComposerView4.A0h;
                            if (c41v2 != null) {
                                c41v2.A03 = ebb;
                                c41v2.A01 = c136686aw;
                                c41v2.A02 = interfaceC161457h9;
                                c41v2.A00 = abstractC90674Kz;
                            }
                            oneLineComposerView4.A0d = new C137596cX(ebb);
                            C866241k.A00(oneLineComposerView4.A0Z.A0P).A00 = interfaceC161457h9;
                            ViewStub viewStub = (ViewStub) oneLineComposerView4.requireViewById(R.id._name_removed__res_0x7f0b0dd9);
                            C137606cY c137606cY = (C137606cY) abstractC90674Kz.A00(49368);
                            oneLineComposerView4.A0l = c137606cY;
                            FbUserSession fbUserSession5 = oneLineComposerView4.A0B;
                            if (fbUserSession5 != null) {
                                C0X0 c0x02 = oneLineComposerView4.A0A;
                                C866241k c866241k3 = oneLineComposerView4.A0Z.A0P;
                                Context context2 = viewStub.getContext();
                                c137606cY.A02 = context2;
                                C137666ce c137666ce = new C137666ce(context2, new C137656cd(c137606cY));
                                c137606cY.A04 = fbUserSession5;
                                c137606cY.A03 = c0x02;
                                C43961wV c43961wVA002 = C43961wV.A00(viewStub);
                                c137606cY.A0K = c43961wVA002;
                                c43961wVA002.A02 = new C137676cf(c137606cY);
                                C113475Ty c113475Ty = new C113475Ty(c137606cY.A0f);
                                c113475Ty.A09(C137606cY.A0l);
                                c113475Ty.A05 = true;
                                c113475Ty.A02();
                                c113475Ty.A0A(new HU3() { // from class: X.6Hw
                                    public C131696Hw() {
                                    }

                                    @Override // p000X.HU3, p000X.InterfaceC164477mF
                                    public void CVU(C113475Ty c113475Ty2) {
                                        if (c113475Ty2.A01 != 0.0d) {
                                            c137606cY.A0K.A04();
                                        }
                                    }

                                    @Override // p000X.HU3, p000X.InterfaceC164477mF
                                    public void CVW(C113475Ty c113475Ty2) {
                                        double d = c113475Ty2.A01;
                                        C137606cY c137606cY2 = c137606cY;
                                        if (d == 0.0d) {
                                            c137606cY2.A0K.A03();
                                            c137606cY2.A0G(null);
                                        } else {
                                            c137606cY2.A0K.A01().getLayoutParams().height = -2;
                                            c137606cY2.A0K.A01().requestLayout();
                                        }
                                    }

                                    @Override // p000X.HU3, p000X.InterfaceC164477mF
                                    public void CVa(C113475Ty c113475Ty2) {
                                        int iRound = Math.round((float) c113475Ty2.A09.A00);
                                        if (iRound == 0) {
                                            C137606cY c137606cY2 = c137606cY;
                                            if (c137606cY2.A0K.A06()) {
                                                c137606cY2.A0K.A03();
                                                return;
                                            }
                                        } else if (iRound > 0) {
                                            C137606cY c137606cY3 = c137606cY;
                                            if (!c137606cY3.A0K.A06()) {
                                                c137606cY3.A0K.A04();
                                            }
                                        }
                                        C137606cY c137606cY4 = c137606cY;
                                        c137606cY4.A0K.A01().getLayoutParams().height = iRound;
                                        c137606cY4.A0K.A01().requestLayout();
                                    }
                                });
                                c137606cY.A0J = c113475Ty;
                                c137606cY.A06 = c866241k3;
                                C137686cg c137686cg = new InterfaceC44350KvD() { // from class: X.6cg
                                    public C137686cg() {
                                    }

                                    @Override // p000X.InterfaceC44350KvD
                                    public void CT9() {
                                        C137606cY c137606cY2 = c137606cY;
                                        C137606cY.A09(c137606cY2, AbstractC93754aD.A0p(c137606cY2));
                                    }
                                };
                                BetterEditTextView betterEditTextView3 = c866241k3.A02;
                                List arrayList2 = betterEditTextView3.A06;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    betterEditTextView3.A06 = arrayList2;
                                }
                                arrayList2.add(c137686cg);
                                c137606cY.A0A = new C137696ch(c866241k3, c137606cY);
                                C1D3 c1d3 = c137606cY.A0W;
                                BreakIterator characterInstance = BreakIterator.getCharacterInstance(c1d3.A04());
                                obj = characterInstance;
                                if (characterInstance != null) {
                                    c137606cY.A0R = characterInstance;
                                    c137606cY.A08 = ebb;
                                    C137606cY.A07(c137606cY);
                                    c137606cY.A0B = new C137756cn(c866241k3, c137606cY);
                                    c137606cY.A09 = c137666ce;
                                    C1C7.A04(fbUserSession5, 67886);
                                    c1d3.A04();
                                }
                            }
                            C137606cY c137606cY2 = oneLineComposerView4.A0l;
                            c137606cY2.A05 = new C137776cp(oneLineComposerView4, ebb);
                            ((C1CI) c137606cY2.A0X.get()).A01();
                            c137606cY2.A0T = true;
                            C137606cY.A08(c137606cY2);
                            A1o(EnumC84483wH.A04);
                            this.A0B.DJ6();
                            C0DX.A08(-891723544, iA02);
                            return viewA00;
                        }
                        Preconditions.checkNotNull(fbUserSession42);
                    } else {
                        Preconditions.checkNotNull(fbUserSession);
                    }
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
            Preconditions.checkNotNull(obj);
        } else {
            oneLineComposerView.A0Z.A05 = fbUserSession2;
            OneLineComposerView oneLineComposerView22 = (OneLineComposerView) this.A0B;
            oneLineComposerView22.A0A = this.mFragmentManager;
            InterfaceC165107nL interfaceC165107nL2 = this.A0S;
            EBB ebb2 = this.A1a;
            c137306c4 = oneLineComposerView22.A0c;
            if (c137306c4 != null) {
            }
            C865541d c865541d2 = oneLineComposerView22.A0Z;
            fbUserSession = oneLineComposerView22.A0B;
            if (fbUserSession == null) {
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        OneLineComposerView oneLineComposerView;
        FbUserSession fbUserSession;
        int iA02 = C0DX.A02(406753474);
        super.onDestroy();
        C137126bg c137126bg = this.A0N;
        Preconditions.checkNotNull(c137126bg);
        C137116bf c137116bf = c137126bg.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c137116bf.A0r;
        c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onDestroy");
        c1ye.A00();
        InterfaceC164957n2 interfaceC164957n2 = this.A0B;
        if (interfaceC164957n2 != null) {
            interfaceC164957n2.clearFocus();
        }
        ComposerKeyboardManager composerKeyboardManager = this.A0A;
        Iterator<E> it = ImmutableSet.A08(composerKeyboardManager.A0J.keySet()).iterator();
        while (it.hasNext()) {
            ComposerKeyboardManager.A03(composerKeyboardManager, AnonymousClass001.A0h(it));
        }
        C137946dB c137946dB = (C137946dB) C1C7.A04(composerKeyboardManager.A0A, 49369);
        if (c137946dB != null) {
            c137946dB.A03(composerKeyboardManager.A01, "");
        }
        Object obj = this.A14.get();
        FbUserSession fbUserSession2 = this.A00;
        Preconditions.checkNotNull(fbUserSession2);
        C24750yX.A0G(fbUserSession2, 0);
        ((C137456cJ) C1C7.A02(null, fbUserSession2, 69131)).A0C.remove(Integer.valueOf(obj.hashCode()));
        C137916d8 c137916d8 = this.A0H;
        if (c137916d8 != null) {
            c137916d8.A03 = null;
            A62 a62 = c137916d8.A05;
            if (a62 != null) {
                a62.A04();
            }
            A1G a1g = C137916d8.A00(C1BN.A02(), c137916d8).A00.A00;
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = a1g.A09;
            c1ye2.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onDestroy");
            try {
                if (A1G.A01(a1g)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye2.A04("messaging.audio.voiceclip.orientation.LockOrientationVoiceClipListener", "onDestroy");
                    try {
                        try {
                            a1g.A05.A01.A05(-1);
                            C18P.A18(c1ye2);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye2);
                        throw th;
                    }
                }
            } finally {
                c1ye2.A00();
            }
        }
        C0M4 c0m4 = this.A05;
        if (c0m4 != null && c0m4.get() != null) {
            ((C137946dB) this.A05.get()).A03(this.A1T, "");
            ((C137946dB) this.A05.get()).A03(this.A1S, "");
            ((C137946dB) this.A05.get()).A03(this.A07, "");
            ((C137946dB) this.A05.get()).A03(this.A1Q, "");
            ((C137946dB) this.A05.get()).A03(this.A1U, "");
            InterfaceC164957n2 interfaceC164957n22 = this.A0B;
            if (interfaceC164957n22 != null && (fbUserSession = (oneLineComposerView = (OneLineComposerView) interfaceC164957n22).A0B) != null) {
                C137946dB c137946dB2 = (C137946dB) C1C7.A04(fbUserSession, 49369);
                c137946dB2.A03(oneLineComposerView.A0Q, "");
                c137946dB2.A03(oneLineComposerView.A1P, "upload_audio_interstitial");
            }
        }
        C136916bJ c136916bJ = this.A0L;
        Preconditions.checkNotNull(c136916bJ);
        C4EB c4eb = c136916bJ.A02;
        if (c4eb != null) {
            c4eb.DGl();
        }
        InterfaceC164957n2 interfaceC164957n23 = this.A0B;
        if (interfaceC164957n23 != null) {
            OneLineComposerView oneLineComposerView2 = (OneLineComposerView) interfaceC164957n23;
            C137306c4 c137306c4 = oneLineComposerView2.A0c;
            if (c137306c4 != null) {
                c137306c4.A02 = null;
            }
            C84503wJ c84503wJ = oneLineComposerView2.A1R;
            ((C476427v) C273418w.A0D(c84503wJ.A00)).A02(c84503wJ);
        }
        if (this.A0G != null) {
            this.A0G = null;
        }
        if (this.A0Q != null) {
            this.A0Q = null;
        }
        C118425hg c118425hg = this.A0o;
        C136666au c136666au = this.A1b;
        C24750yX.A0G(c136666au, 0);
        c118425hg.A00.remove(c136666au);
        C0DX.A08(1140158616, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1790991839);
        super.onDestroyView();
        if (Build.VERSION.SDK_INT >= 34 && AbstractC93744aC.A1S(this)) {
            C24K c24k = (C24K) this.A11.get();
            FbUserSession fbUserSession = this.A00;
            Preconditions.checkNotNull(fbUserSession);
            C24750yX.A0G(fbUserSession, 0);
            C24K.A00(AnonymousClass001.A08("com.facebook.orca.chatheads.FGS_WITHOUT_WHILE_IN_USE_PERMISSIONS"), c24k);
        }
        C0DX.A08(-1002939138, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-256169965);
        super.onDetach();
        C0M4 c0m4 = this.A0h;
        AnonymousClass066.A00(c0m4);
        ((C51482Pr) c0m4.get()).A00 = null;
        C136956bN c136956bN = (C136956bN) this.A1e.get();
        if (((C34781ei) C273418w.A0D(c136956bN.A02)).A0w()) {
            c136956bN.A00 = null;
        }
        C0DX.A08(1786704644, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000e  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onHiddenChanged(boolean z) {
        boolean z2;
        super.onHiddenChanged(z);
        ComposerKeyboardManager composerKeyboardManager = this.A0A;
        if (!z) {
            z2 = A0c(this) ? false : true;
        }
        composerKeyboardManager.A09(z2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-140768659);
        super.onPause();
        A0R(this, PauseActivityEvent.A03);
        A0C();
        this.A0A.A09(false);
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        oneLineComposerView.AOi();
        oneLineComposerView.A17 = true;
        oneLineComposerView.A15 = true;
        C136856bD c136856bD = this.A0p;
        Preconditions.checkNotNull(c136856bD);
        c136856bD.A00();
        this.A1c.get();
        Context context = getContext();
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        if (!C40701qF.A00(context, fbUserSession)) {
            ((C82503sC) this.A1g.get()).A05();
        }
        ((C138636eT) this.A16.get()).A01();
        C0DX.A08(1078606414, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Intent intent;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        C137946dB c137946dBA04;
        ThreadKey threadKeyA0W;
        L0J l0j;
        C137916d8 c137916d8A00;
        ComposerKeyboardManager composerKeyboardManager;
        CustomKeyboardLayout customKeyboardLayout;
        int iA02 = C0DX.A02(679355178);
        C02M.A05("ComposeFragment.onResume", 1313558022);
        try {
            super.onResume();
            A0R(this, ResumeActivityEvent.A03);
            A0A();
            if (!A0c(this)) {
                C136886bG c136886bG = this.A0k;
                Preconditions.checkNotNull(c136886bG);
                if (!c136886bG.A02) {
                    c136886bG.A02 = true;
                    c136886bG.A05.A01.A01(c136886bG.A03, C136886bG.A06);
                    C136886bG.A00(c136886bG);
                }
                ((C136936bL) this.A1h.get()).A00();
                C136956bN c136956bN = (C136956bN) this.A1e.get();
                Preconditions.checkNotNull(this.A00);
                c136956bN.A01();
                this.A0A.A09(true);
            }
            this.A0B.DJ6();
            C02M.A00(691929873);
            C137126bg c137126bg = this.A0N;
            Preconditions.checkNotNull(c137126bg);
            C137116bf c137116bf = c137126bg.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onResume");
            try {
                if (C137116bf.A07(c137116bf)) {
                    try {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.events.composerlifecycle.CommunityMessagingEventComposerLifecycleImplementation", "onResume");
                        try {
                            CommunityMessagingEventComposerLifecycleImplementation communityMessagingEventComposerLifecycleImplementation = c137116bf.A05;
                            EBB ebb = communityMessagingEventComposerLifecycleImplementation.A02;
                            Activity activityA1Q = ((C136726b0) ebb).A00.A1Q();
                            if (activityA1Q != null && (intent = activityA1Q.getIntent()) != null && (threadSummary = communityMessagingEventComposerLifecycleImplementation.A00) != null && threadSummary.A0g != null && AbstractC137886d4.A00(AbstractC76793hO.A00(460), intent)) {
                                ThreadSummary threadSummary2 = communityMessagingEventComposerLifecycleImplementation.A00;
                                if (threadSummary2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ThreadKey threadKey2 = threadSummary2.A0i;
                                C24750yX.A0C(threadKey2);
                                ThreadSummary threadSummary3 = communityMessagingEventComposerLifecycleImplementation.A00;
                                if (threadSummary3 == null || (threadKey = threadSummary3.A0g) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ebb.BjT(AbstractC26319CbS.A00(Pi7.A01, threadKey2, AbstractC93734aB.A0m(communityMessagingEventComposerLifecycleImplementation.A01.A00.A0P), threadKey.A0w()));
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
                c1ye.A00();
                Activity activityA1Q2 = A1Q();
                if (activityA1Q2 != null) {
                    Intent intent2 = activityA1Q2.getIntent();
                    boolean zA00 = AbstractC137886d4.A00("focus_compose", intent2);
                    boolean zA002 = AbstractC137886d4.A00("open_reshare_hub", intent2);
                    if (zA00) {
                        A1h();
                    }
                    if (zA002) {
                        C180208df c180208df = this.A0I;
                        ThreadKey threadKey3 = c180208df != null ? c180208df.A01 : null;
                        String strA0e = C18O.A0e();
                        Integer num = C0RG.A01;
                        C2N6.A07(num, "entry");
                        C2N6.A07(strA0e, "sessionId");
                        ReshareHubExtensionParams reshareHubExtensionParams = new ReshareHubExtensionParams(threadKey3, num, strA0e);
                        EnumC34141dR enumC34141dR = EnumC34141dR.A2k;
                        InterfaceC187048r6 interfaceC187048r6 = this.A0P;
                        Preconditions.checkNotNull(interfaceC187048r6);
                        ExtensionIconModel extensionIconModel = new ExtensionIconModel(enumC34141dR, interfaceC187048r6.B0P().B1d());
                        C27796D4r c27796D4r = (C27796D4r) AbstractC272018e.A05(82140);
                        EnumC32538FOo enumC32538FOo = EnumC32538FOo.A0O;
                        FbUserSession fbUserSession = this.A00;
                        Preconditions.checkNotNull(fbUserSession);
                        ReshareHubTabModel reshareHubTabModelA01 = c27796D4r.A01(requireContext(), fbUserSession, threadKey3, strA0e);
                        Preconditions.checkNotNull(reshareHubTabModelA01);
                        this.A1a.BjT(EDJ.A03(reshareHubExtensionParams, extensionIconModel, enumC32538FOo, reshareHubTabModelA01.A01));
                    }
                }
                C136146Zv c136146Zv = this.A08;
                if (c136146Zv == null) {
                    Preconditions.checkNotNull(c136146Zv);
                    throw C0RU.createAndThrow();
                }
                c136146Zv.A03(this);
                OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
                oneLineComposerView.A15 = false;
                String str = oneLineComposerView.A0v;
                if (str != null) {
                    OneLineComposerView.A0G(oneLineComposerView, str);
                    oneLineComposerView.A0v = null;
                }
                if ("camera".equals(oneLineComposerView.A0u) && ((customKeyboardLayout = (composerKeyboardManager = oneLineComposerView.A0S.A00.A0A).A00) == null || !customKeyboardLayout.isShown() || composerKeyboardManager.A00.getMeasuredHeight() <= 0)) {
                    OneLineComposerView.A0G(oneLineComposerView, "text");
                }
                oneLineComposerView.DJ6();
                C0M4 c0m4 = oneLineComposerView.A0H;
                Preconditions.checkNotNull(c0m4);
                c0m4.get();
                if (C137896d5.A00()) {
                    OneLineComposerView.A0B(oneLineComposerView);
                }
                C137526cQ c137526cQ = oneLineComposerView.A0S;
                if (c137526cQ != null && (c137916d8A00 = c137526cQ.A00()) != null) {
                    c137916d8A00.A0F = false;
                    A5f a5f = c137916d8A00.A04;
                    if (a5f != null) {
                        a5f.A06(false);
                    }
                }
                C180208df c180208df2 = this.A0I;
                ThreadKey threadKey4 = c180208df2 != null ? c180208df2.A01 : null;
                C136916bJ c136916bJ = this.A0L;
                Preconditions.checkNotNull(c136916bJ);
                FbUserSession fbUserSession2 = this.A00;
                Preconditions.checkNotNull(fbUserSession2);
                A03(this);
                if (c136916bJ.A04(fbUserSession2, threadKey4)) {
                    A0O(this, threadKey4, false, false);
                }
                C0M4 c0m42 = this.A05;
                if (c0m42 == null || c0m42.get() != null) {
                    switch (this.A0X.intValue()) {
                        case 0:
                            break;
                        case 1:
                            c137946dBA04 = A04(this);
                            threadKeyA0W = AbstractC93754aD.A0W(this);
                            l0j = this.A1R;
                            break;
                        case 2:
                        default:
                            c137946dBA04 = A04(this);
                            threadKeyA0W = AbstractC93754aD.A0W(this);
                            l0j = this.A1Q;
                            break;
                        case 3:
                            c137946dBA04 = A04(this);
                            threadKeyA0W = AbstractC93754aD.A0W(this);
                            l0j = this.A1T;
                            break;
                        case 4:
                            c137946dBA04 = A04(this);
                            threadKeyA0W = AbstractC93754aD.A0W(this);
                            l0j = this.A1S;
                            break;
                        case 5:
                            c137946dBA04 = A04(this);
                            threadKeyA0W = AbstractC93754aD.A0W(this);
                            l0j = this.A1U;
                            break;
                        case 6:
                            c137946dBA04 = A04(this);
                            threadKeyA0W = AbstractC93754aD.A0W(this);
                            l0j = this.A07;
                            break;
                    }
                    if (ThreadKey.A0u(threadKeyA0W)) {
                        ((C79Y) c137946dBA04.A04.get()).A06(l0j, "sms_thread_interstitial", c137946dBA04.A00.getString(2132035706));
                    } else {
                        String strA02 = ((C79Y) c137946dBA04.A05.get()).A02();
                        if (strA02 != null && !"".equals(strA02)) {
                            C137946dB.A01(l0j, c137946dBA04, strA02);
                        }
                    }
                }
                C0DX.A08(-453154849, iA02);
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(664087140);
            C0DX.A08(-2127397315, iA02);
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0057  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSaveInstanceState(Bundle bundle) {
        PlatformMenuSavedState platformMenuSavedState;
        super.onSaveInstanceState(bundle);
        Bundle bundleA04 = this.A0A.A04();
        if (bundleA04 == null) {
            bundleA04 = this.A0g;
        }
        bundle.putParcelable("openPopup", bundleA04);
        C136866bE c136866bE = this.A0C;
        Preconditions.checkNotNull(c136866bE);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c136866bE.A01);
        C24750yX.A0C(immutableListCopyOf);
        bundle.putParcelableArrayList("attachmentResources", AbstractC29301Ir.A02(immutableListCopyOf));
        C136916bJ c136916bJ = this.A0L;
        Preconditions.checkNotNull(c136916bJ);
        if (c136916bJ.A07 == null || c136916bJ.A0A.isEmpty()) {
            platformMenuSavedState = null;
        } else {
            Stack stack = (Stack) c136916bJ.A0A.clone();
            ThreadKey threadKey = c136916bJ.A07;
            PlatformMenuView platformMenuView = c136916bJ.A06;
            if (platformMenuView != null) {
                boolean z = platformMenuView.getLayoutParams().height == PlatformMenuView.A01(platformMenuView);
                platformMenuSavedState = new PlatformMenuSavedState(threadKey, stack, z);
            }
        }
        bundle.putParcelable("PLATFORM_MENU_STATE", platformMenuSavedState);
        bundle.putString("activeZeroDialog", A08(this.A0X));
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A0B;
        bundle.putString("preserved_selected_shortcut_id", oneLineComposerView.A0u);
        C137276c1 c137276c1 = oneLineComposerView.A0e;
        if (c137276c1 != null) {
            bundle.putParcelable("message_reply_source_key", c137276c1.A01);
        }
        C137556cT c137556cT = oneLineComposerView.A0k;
        if (c137556cT != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            Bundle bundle2 = new Bundle();
            Iterator it = c137556cT.A04.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String strA0j = AnonymousClass001.A0j(entryA13);
                C7T8 c7t8 = (C7T8) entryA13.getValue();
                if (c7t8.A04) {
                    arrayList.add(strA0j);
                    Bundle bundleA0G = C18N.A0G();
                    C137576cV c137576cV = c137556cT.A03.A00.A00;
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = c137576cV.A0J;
                    c1ye.A05("messaging.composer.topsheetcontainer.ComposerTopSheetContainerInterfaceSpec", "saveState");
                    c1ye.A00();
                    ComposerTopSheetOpenParams composerTopSheetOpenParams = c7t8.A02;
                    if (composerTopSheetOpenParams != null) {
                        bundleA0G.putParcelable("BUNDLE_TOP_SHEET_OPEN_PARAMS", composerTopSheetOpenParams);
                    }
                    if (!bundleA0G.isEmpty()) {
                        bundle2.putBundle(strA0j, bundleA0G);
                    }
                }
            }
            if (!bundle2.isEmpty()) {
                bundle.putBundle("BUNDLE_TOP_SHEETS_SAVED_STATES", bundle2);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            bundle.putStringArrayList("BUNDLE_VISIBLE_TOP_SHEETS_LIST", arrayList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(972797520);
        super.onStop();
        C136886bG c136886bG = this.A0k;
        Preconditions.checkNotNull(c136886bG);
        if (c136886bG.A02) {
            c136886bG.A02 = false;
            c136886bG.A01 = null;
            C28291Dn c28291Dn = c136886bG.A05;
            c28291Dn.A01(c136886bG.A03);
            c28291Dn.A01(c136886bG.A04);
        }
        C136936bL c136936bL = (C136936bL) this.A1h.get();
        if (c136936bL.A01) {
            c136936bL.A01 = false;
            ((C28291Dn) c136936bL.A03.A00.get()).A01(c136936bL.A02);
        }
        ((C136956bN) this.A1e.get()).A00();
        C0DX.A08(-581923329, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LithoView lithoView;
        C137126bg c137126bg = this.A0N;
        if (c137126bg == null) {
            Preconditions.checkNotNull(c137126bg);
            throw C0RU.createAndThrow();
        }
        C137116bf c137116bf = c137126bg.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c137116bf.A0r;
        c1ye.A05("messaging.composer.lifecycle.ComposerLifecycleInterfaceSpec", "onViewCreated");
        try {
            try {
                if (C137116bf.A04(c137116bf)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.bmop.bmopcomposerlifecycle.BmopComposerLifeCycleImplementation", "onViewCreated");
                    try {
                        BmopComposerLifeCycleImplementation bmopComposerLifeCycleImplementation = c137116bf.A03;
                        C24750yX.A0G(view, 0);
                        Context context = view.getContext();
                        while (true) {
                            if (!(context instanceof ContextWrapper)) {
                                break;
                            }
                            if (context instanceof Activity) {
                                Activity activity = (Activity) context;
                                lithoView = activity != null ? (LithoView) activity.findViewById(R.id._name_removed__res_0x7f0b0c9e) : null;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                            }
                        }
                        bmopComposerLifeCycleImplementation.A00 = lithoView;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C137116bf.A03(c137116bf)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation", "onViewCreated");
                    PersistentNavigationComposerLifecycleImplementation persistentNavigationComposerLifecycleImplementation = c137116bf.A02;
                    C24750yX.A0G(view, 0);
                    C137826cw c137826cw = (C137826cw) persistentNavigationComposerLifecycleImplementation.A02.A00.get();
                    FbUserSession fbUserSession = persistentNavigationComposerLifecycleImplementation.A00;
                    C43961wV c43961wVA00 = C43961wV.A00((ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0364));
                    InterfaceC161457h9 interfaceC161457h9 = persistentNavigationComposerLifecycleImplementation.A03;
                    View viewA01 = c43961wVA00.A01();
                    C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.litho.LithoView");
                    c137826cw.A01 = (LithoView) viewA01;
                    c137826cw.A04 = c43961wVA00;
                    c43961wVA00.A03();
                    c137826cw.A03 = interfaceC161457h9;
                    Context context2 = c137826cw.A07;
                    C180208df c180208df = ((C136696ax) interfaceC161457h9).A00.A0I;
                    c137826cw.A02 = new C137866d0((C137846cy) C1Y5.A00("com_facebook_messaging_business_bmcconsiderationgrowth_buyerpersistentnavigation_plugins_interfaces_buyerpersistentnavigationinterface_BuyerPersistentNavigationInterfaceSpec", "All", new Object[]{context2, fbUserSession, c180208df != null ? c180208df.A01 : null, interfaceC161457h9}));
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324969373784099L)) {
                        C137416cF c137416cF = (C137416cF) c137826cw.A08.A00.get();
                        C137836cx c137836cx = c137826cw.A09;
                        C24750yX.A0G(c137836cx, 0);
                        c137416cF.A0F.add(c137836cx);
                    }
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
}
