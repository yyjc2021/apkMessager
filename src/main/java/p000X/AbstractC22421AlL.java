package p000X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.filesharing.composer.FileShareCreation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.promptsheet.event.MetaAiAutoSendPromptSheetEvent;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.languagedetector.event.ComposerLanguageUpdatedEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAppliedEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLaunchFlowEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLoggingEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiOpenDrawerEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiPillSelectedEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoEditEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoLoggingEvent;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaginginblue.mtv.threadview.initparams.MibThreadInitParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stickers.model.Sticker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.activation.initparams.MessagePostAuthorItemInitMetadata;
import com.facebook.xapp.messaging.composer.aibot.event.ActivateMetaAIPromptSheetEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiFeedbackLaunchBottomSheetEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoicePlaySoundEvent;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineUpsellComposerEvent;
import com.facebook.xapp.messaging.composer.aibot.event.MetaAIPromptSheetComposerMenuImpressionEvent;
import com.facebook.xapp.messaging.composer.audio.event.RecordingTimeOut;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.avatar.composertab.event.ActivateAvatarSticker;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;
import com.facebook.xapp.messaging.composer.gif.event.ActivateGif;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeCancelComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeTimeout;
import com.facebook.xapp.messaging.composer.profile.initparams.ProfileDirectorySummaryInitMetadata;
import com.facebook.xapp.messaging.composer.replacement.event.ResetComposerReplacementEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.ActivateSuggested;
import com.facebook.xapp.messaging.composer.suggested.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.AfterTextChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldCollapseEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldExpandEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldStateChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import com.facebook.xapp.messaging.composer.text.event.TextTabSelectedEvent;
import com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerActivateGifEvent;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.powerups.composer.event.SendPowerUpEvent;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerFocusOnLoad;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerShouldFocusOnLoadMetadata;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlL */
/* loaded from: classes6.dex */
public abstract class AbstractC22421AlL implements InterfaceC164487mG {
    public static final ImmutableSet A1Z;
    public final Context A00;
    public final Bundle A01;
    public final FrameLayout A02;
    public final Fragment A03;
    public final FbUserSession A04;
    public final AbstractC90674Kz A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C41681s6 A0Z;
    public final ThreadKey A0a;
    public final C146376sT A0b;
    public final C6BA A0c;
    public final InterfaceC22258Aie A0d;
    public final InterfaceC164877mu A0e;
    public final EB6 A0f;
    public final EBH A0g;
    public final InterfaceC30156EAq A0h;
    public final C146366sS A0i;
    public final C146326sO A0j;
    public final C22423AlN A0k;
    public final C22423AlN A0l;
    public final EAP A0m;
    public final InterfaceC163937lJ A0n;
    public final C146356sR A0o;
    public final EB8 A0p;
    public final EB8 A0q;
    public final C142506lZ A0r;
    public final HeterogeneousMap A0s;
    public final MailboxThreadSourceKey A0t;
    public final InterfaceC90084Ig A0u;
    public final String A0v;
    public final C0K4 A0w;
    public final C0K4 A0x;
    public final C0K4 A0y;
    public final C0K4 A0z;
    public final C0K4 A10;
    public final C0K4 A11;
    public final C0K4 A12;
    public final C0K4 A13;
    public final C0K4 A14;
    public final C0K4 A15;
    public final boolean A16;
    public final boolean A17;
    public final boolean A18;
    public final boolean A19;
    public final boolean A1A;
    public final boolean A1B;
    public final boolean A1C;
    public final boolean A1D;
    public final boolean A1E;
    public final int A1F;
    public final C273418w A1G;
    public final C273418w A1H;
    public final C273418w A1I;
    public final C273418w A1J;
    public final C273418w A1K;
    public final LithoView A1L;
    public final InterfaceC22212Ahp A1M;
    public final C146426sY A1N;
    public final C141616ju A1O;
    public final C22423AlN A1P;
    public final InterfaceC163967lM A1Q;
    public final InterfaceC146526si A1R;
    public final InterfaceC22242AiM A1S;
    public final C0K4 A1T;
    public final C0K4 A1U;
    public final C0K4 A1V;
    public final C0K4 A1W;
    public final boolean A1X;
    public final boolean A1Y;

    static {
        ImmutableSet immutableSetA06 = ImmutableSet.A06(EnumC84593wU.A0T, EnumC84593wU.A0U, EnumC84593wU.A0V, EnumC84593wU.A0W, EnumC84593wU.A0X);
        C24750yX.A0C(immutableSetA06);
        A1Z = immutableSetA06;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x032e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC22421AlL(Context context, Bundle bundle, FrameLayout frameLayout, Fragment fragment, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C41681s6 c41681s6, LithoView lithoView, InterfaceC22212Ahp interfaceC22212Ahp, C6BA c6ba, C141616ju c141616ju, EB6 eb6, EBH ebh, EAP eap, InterfaceC163937lJ interfaceC163937lJ, InterfaceC163967lM interfaceC163967lM, HeterogeneousMap heterogeneousMap, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC22242AiM interfaceC22242AiM, String str, C0K4 c0k4, C0K4 c0k42) {
        Function1[] function1Arr;
        Function1 function1;
        C24750yX.A0G(interfaceC163937lJ, 19);
        this.A00 = context;
        this.A0Z = c41681s6;
        this.A0c = c6ba;
        this.A1L = lithoView;
        this.A0t = mailboxThreadSourceKey;
        this.A04 = fbUserSession;
        this.A03 = fragment;
        this.A02 = frameLayout;
        this.A0g = ebh;
        this.A0s = heterogeneousMap;
        this.A05 = abstractC90674Kz;
        this.A0v = str;
        this.A1M = interfaceC22212Ahp;
        this.A1O = c141616ju;
        this.A1Q = interfaceC163967lM;
        this.A01 = bundle;
        this.A0f = eb6;
        this.A0m = eap;
        this.A0n = interfaceC163937lJ;
        this.A1U = c0k4;
        this.A1V = c0k42;
        this.A1S = interfaceC22242AiM;
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        this.A0a = threadKey;
        this.A1J = AbstractC93734aB.A0b();
        this.A06 = C273518x.A00(131089);
        this.A09 = C273318u.A01(context, 81960);
        this.A0Q = C273518x.A00(100097);
        this.A1G = AbstractC22354AkF.A0G();
        this.A07 = C273518x.A00(67782);
        this.A1I = AbstractC165607oQ.A0M();
        this.A0W = C273518x.A00(69337);
        this.A08 = C273518x.A00(69541);
        this.A0Y = C273518x.A00(68070);
        this.A0T = C273318u.A00(82908);
        this.A0R = C273518x.A00(69011);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 68022);
        this.A0S = C273518x.A00(16397);
        ContentResolver contentResolver = context.getContentResolver();
        C24750yX.A0C(contentResolver);
        this.A0r = new C142506lZ(contentResolver, (AnonymousClass469) C273418w.A0D(this.A0S), !A10());
        this.A0E = AbstractC22354AkF.A0D();
        Integer num = C0RG.A0C;
        this.A0z = C22382Aki.A07(num, this, 26);
        this.A1W = C22382Aki.A07(num, this, 33);
        this.A0j = (C146326sO) AbstractC272018e.A05(68517);
        this.A12 = AnonymousClass016.A00(num, C146336sP.A00);
        this.A0U = C273318u.A00(67523);
        this.A0D = C273318u.A00(68511);
        this.A0G = C273318u.A00(83238);
        this.A0H = C273518x.A00(68452);
        this.A0F = C273318u.A00(68588);
        this.A0I = C273318u.A00(83234);
        this.A0A = C273318u.A00(83239);
        this.A0V = C273318u.A00(68981);
        this.A0J = C273318u.A00(83154);
        this.A0X = C273318u.A00(66089);
        this.A0u = new InterfaceC90084Ig() { // from class: X.6sQ
            @Override // p000X.InterfaceC90084Ig
            public C0X0 BjJ() {
                AbstractC22421AlL abstractC22421AlL = this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                Fragment fragment2 = abstractC22421AlL.A03;
                if (fragment2.isAdded()) {
                    return fragment2.getChildFragmentManager();
                }
                return null;
            }
        };
        this.A0L = C273318u.A00(69505);
        this.A0K = C273518x.A00(69506);
        this.A0o = new C146356sR(c41681s6);
        this.A0M = AbstractC29061Hl.A02(fbUserSession, 65701);
        this.A0i = new C146366sS();
        this.A0N = C273318u.A00(101085);
        this.A0b = new C146376sT(context);
        this.A0B = C273318u.A00(68971);
        this.A1K = C273318u.A00(69467);
        boolean zA15 = threadKey.A15();
        if (!zA15) {
            C273418w.A0G(this.A0F);
        }
        this.A1B = true;
        this.A17 = C18N.A1X(AbstractC165617oR.A0Q(this.A0I), 72342801341228183L);
        C273418w.A0G(this.A0B);
        this.A1X = zA15;
        this.A18 = zA15 ? true : C18N.A1X(C273418w.A09(this.A0B), 36321894178310571L);
        this.A0O = AbstractC29061Hl.A02(fbUserSession, 115624);
        this.A1H = C273318u.A00(65905);
        this.A0e = new InterfaceC164877mu(c41681s6) { // from class: X.6sW
            public final C52052Sj A00;
            public final C52052Sj A01;
            public final C52052Sj A02;
            public final C52052Sj A03;
            public final C52052Sj A04;

            public C146406sW(C41681s6 c41681s62) {
                C52052Sj c52052SjNewEventTrigger = C1GB.newEventTrigger(c41681s62, "AudioComposer", 2081625866);
                C52052Sj c52052SjNewEventTrigger2 = C1GB.newEventTrigger(c41681s62, "AudioComposer", 635550667);
                C52052Sj c52052SjNewEventTrigger3 = C1GB.newEventTrigger(c41681s62, "AudioComposer", 928851057);
                C52052Sj c52052SjNewEventTrigger4 = C1GB.newEventTrigger(c41681s62, "AudioComposer", -338849146);
                C52052Sj c52052SjNewEventTrigger5 = C1GB.newEventTrigger(c41681s62, "AudioComposer", -1299219168);
                this.A00 = c52052SjNewEventTrigger;
                this.A04 = c52052SjNewEventTrigger2;
                this.A02 = c52052SjNewEventTrigger3;
                this.A03 = c52052SjNewEventTrigger4;
                this.A01 = c52052SjNewEventTrigger5;
            }

            @Override // p000X.InterfaceC164877mu
            public void AAb(Integer num2) {
                C24750yX.A0G(num2, 0);
                C52052Sj c52052Sj = this.A00;
                C206469qm c206469qm = new C206469qm();
                c206469qm.A00 = num2;
                c52052Sj.A00(c206469qm, new Object[0]);
            }

            @Override // p000X.InterfaceC164877mu
            public C52052Sj Aa0() {
                return this.A00;
            }

            @Override // p000X.InterfaceC164877mu
            public C52052Sj BM4() {
                return this.A01;
            }

            @Override // p000X.InterfaceC164877mu
            public C52052Sj BM5() {
                return this.A02;
            }

            @Override // p000X.InterfaceC164877mu
            public C52052Sj BM6() {
                return this.A03;
            }

            @Override // p000X.InterfaceC164877mu
            public C52052Sj BM7() {
                return this.A04;
            }

            @Override // p000X.InterfaceC164877mu
            public void DJW(long j) {
                C52052Sj c52052Sj = this.A03;
                C206489qo c206489qo = new C206489qo();
                c206489qo.A00 = j;
                c52052Sj.A00(c206489qo, new Object[0]);
                C52052Sj c52052Sj2 = this.A01;
                C206489qo c206489qo2 = new C206489qo();
                c206489qo2.A00 = j;
                c52052Sj2.A00(c206489qo2, new Object[0]);
            }

            @Override // p000X.InterfaceC164877mu
            public void DJf(double d) {
                C52052Sj c52052Sj = this.A04;
                C206499qp c206499qp = new C206499qp();
                c206499qp.A00 = d;
                c52052Sj.A00(c206499qp, new Object[0]);
                C52052Sj c52052Sj2 = this.A02;
                C206499qp c206499qp2 = new C206499qp();
                c206499qp2.A00 = d;
                c52052Sj2.A00(c206499qp2, new Object[0]);
            }
        };
        this.A0d = (InterfaceC22258Aie) AbstractC272018e.A05(69252);
        this.A13 = C22382Aki.A07(num, this, 30);
        this.A0x = C22382Aki.A07(num, this, 24);
        this.A10 = C22382Aki.A07(num, this, 27);
        this.A15 = C22382Aki.A07(num, this, 32);
        this.A1T = C22382Aki.A07(num, this, 29);
        this.A0w = C22382Aki.A07(num, this, 18);
        this.A0y = C22382Aki.A07(num, this, 25);
        C273418w.A0G(this.A0Q);
        boolean zA1S = threadKey.A1S();
        this.A1C = zA1S || (zA15 && C18N.A1X(A0Q(), 36315739497507013L));
        C273418w.A0G(this.A0D);
        boolean zA1X = true;
        if (!zA15) {
            zA1X = false;
        } else if (threadKey.A11()) {
            zA1X = C18N.A1X(C1CO.A08(), 36319493291457895L);
        }
        this.A19 = zA1X;
        this.A1A = ((C1280561j) C273418w.A0D(this.A0D)).A02(threadKey);
        this.A14 = C22382Aki.A07(num, this, 31);
        C142546ld c142546ld = C142546ld.A00;
        this.A0q = c142546ld;
        this.A0p = c142546ld;
        boolean zA01 = ((C145176q9) C273418w.A0D(this.A0T)).A01(context, heterogeneousMap);
        this.A1E = zA01;
        this.A16 = zA01;
        this.A0h = new C146416sX();
        this.A11 = C22382Aki.A07(num, this, 28);
        this.A1N = ((HTL) C271918d.A00(151).get()).A1M(context, fbUserSession, ebh, interfaceC163967lM, zA15);
        this.A1Y = zA1S;
        this.A1F = R.attr._name_removed__res_0x7f040bc9;
        this.A1D = true;
        this.A0P = C273518x.A00(67656);
        if (A10() && !C18N.A1X(C273418w.A09(this.A08), 36323440366080211L)) {
            function1Arr = new Function1[1];
            function1 = C5va.A00;
        } else {
            if (A11()) {
                function1Arr = new Function1[0];
                this.A0k = new C125535vX(function1Arr);
                Function1 function12 = C5va.A00;
                this.A1P = new C125575vc(function12);
                Function1[] function1Arr2 = !A10() ? new Function1[]{function12} : new Function1[0];
                this.A0l = new C125585vd((Function1[]) Arrays.copyOf(function1Arr2, function1Arr2.length));
                InterfaceC146526si interfaceC146526si = InterfaceC146526si.A01;
                C24750yX.A0K(interfaceC146526si, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<kotlin.collections.List<com.facebook.stickers.model.Sticker>>");
                this.A1R = interfaceC146526si;
            }
            function1Arr = new Function1[1];
            function1 = AbstractC22698Apy.A00;
        }
        function1Arr[0] = function1;
        this.A0k = new C125535vX(function1Arr);
        Function1 function122 = C5va.A00;
        this.A1P = new C125575vc(function122);
        if (!A10()) {
        }
        this.A0l = new C125585vd((Function1[]) Arrays.copyOf(function1Arr2, function1Arr2.length));
        InterfaceC146526si interfaceC146526si2 = InterfaceC146526si.A01;
        C24750yX.A0K(interfaceC146526si2, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<kotlin.collections.List<com.facebook.stickers.model.Sticker>>");
        this.A1R = interfaceC146526si2;
    }

    public static final LinkedHashMap A04(AbstractC22421AlL abstractC22421AlL) {
        AiComposerPreviewMetadata aiComposerPreviewMetadata;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) abstractC22421AlL.A0s.A00(OnThreadOpenLoadPreviewParamsMetadata.A01);
        if (onThreadOpenLoadPreviewParamsMetadata != null && (aiComposerPreviewMetadata = onThreadOpenLoadPreviewParamsMetadata.A00) != null) {
            linkedHashMapA10.put(C28486Dbc.A00, new GenAIPromptContextMetadata(null, aiComposerPreviewMetadata.A01, aiComposerPreviewMetadata.A04, null, null, null, null, null, null, null, null, null));
            linkedHashMapA10.put(C5W9.A00, new C186368ps(C24750yX.A03(PiB.A0B), 0));
        }
        return linkedHashMapA10;
    }

    public static void A05(ActivateEvent activateEvent, C1C4 c1c4, int i, int i2, int i3) {
        c1c4.add(new AnonymousClass700(activateEvent, i, i2, i3));
    }

    public static final boolean A06(AbstractC22421AlL abstractC22421AlL) {
        C273418w.A0G(abstractC22421AlL.A0Q);
        ThreadKey threadKey = abstractC22421AlL.A0a;
        C24750yX.A0G(threadKey, 0);
        return threadKey.A1S() || (threadKey.A15() && C18N.A1X(abstractC22421AlL.A0Q(), 36315739497507013L) && C18N.A1X(abstractC22421AlL.A0Q(), 36320322220605674L));
    }

    public static final boolean A07(AbstractC22421AlL abstractC22421AlL) {
        return !abstractC22421AlL.A0a.A1D() && C18N.A1X(abstractC22421AlL.A0Q(), 36317483246236238L);
    }

    public static final boolean A08(AbstractC22421AlL abstractC22421AlL) {
        if (!abstractC22421AlL.A1C || C18N.A1X(AbstractC165617oR.A0Q(abstractC22421AlL.A0V), 72342633837896674L)) {
            return false;
        }
        ThreadKey threadKey = abstractC22421AlL.A0a;
        if (threadKey.A15() && C18N.A1X(abstractC22421AlL.A0Q(), 36321168328705382L)) {
            return true;
        }
        return threadKey.A1S() && C18N.A1X(abstractC22421AlL.A0Q(), 36321168328770919L);
    }

    public static final boolean A09(AbstractC22421AlL abstractC22421AlL) {
        ThreadKey threadKey = abstractC22421AlL.A0a;
        if (threadKey.A1S()) {
            return true;
        }
        return threadKey.A15() && C18N.A1X(abstractC22421AlL.A0Q(), 36315739500652770L);
    }

    private final C148556wC A0R() {
        C147226ts c147226tsA0L = A0L();
        FbUserSession fbUserSession = this.A04;
        HeterogeneousMap heterogeneousMap = this.A0s;
        C113775Vj c113775VjA00 = C147226ts.A00(c147226tsA0L);
        Context context = this.A00;
        C148536wA c148536wA = new C148536wA(context, c113775VjA00);
        AbstractC272018e.A05(68983);
        return new C148556wC(context, fbUserSession, this.A1O, c148536wA, A0X(), heterogeneousMap);
    }

    public final C45761zk A0C() {
        return (C45761zk) this.A1I.A00.get();
    }

    public final C34781ei A0D() {
        return (C34781ei) this.A1G.A00.get();
    }

    public C147436uE A0E() {
        return null;
    }

    public InterfaceC164227ln A0F() {
        return null;
    }

    public C146726t2 A0G() {
        return null;
    }

    public C146716t1 A0H() {
        return null;
    }

    public C146796tA A0I() {
        return null;
    }

    public C142436lS A0J() {
        return null;
    }

    public final C113775Vj A0K() {
        return (C113775Vj) this.A1H.A00.get();
    }

    public final C147226ts A0L() {
        return (C147226ts) C273418w.A0D(this.A1K);
    }

    public C146686sy A0M() {
        return null;
    }

    public C146676sx A0N() {
        return null;
    }

    public C146696sz A0O() {
        return null;
    }

    public C146646su A0P() {
        return null;
    }

    public final InterfaceC90164Io A0Q() {
        return (InterfaceC90164Io) this.A1J.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C148566wF A0S(ThreadKey threadKey) {
        Object objA05;
        InterfaceC164347m0 c148396vw;
        InterfaceC164347m0 c148456w2;
        if (this instanceof C4s) {
            C4s c4s = (C4s) this;
            C24750yX.A0G(threadKey, 0);
            HTL htlA0H = AbstractC22355AkG.A0H(212);
            C147226ts c147226ts = (C147226ts) AbstractC272018e.A05(69467);
            FbUserSession fbUserSession = c4s.A04;
            HeterogeneousMap heterogeneousMap = c4s.A0N;
            C113775Vj c113775VjA00 = C147226ts.A00(c147226ts);
            C148386vv c148386vv = (C148386vv) AbstractC272018e.A05(101085);
            C141616ju c141616ju = (C141616ju) C272118f.A01(69237);
            C148346vr c148346vr = new C148346vr(c4s.A0J);
            AbstractC272018e.A05(68969);
            Context context = c4s.A00;
            InterfaceC36410HRk interfaceC36410HRkA0X = c4s.A0X();
            C17700kr c17700kr = C17700kr.A00;
            C148526w9 c148526w9 = new C148526w9(context, fbUserSession, threadKey, c113775VjA00, c141616ju, c148346vr, interfaceC36410HRkA0X, heterogeneousMap, c17700kr);
            AbstractC272018e.A05(68973);
            C148506w7 c148506w7 = new C148506w7(context, fbUserSession, c113775VjA00, heterogeneousMap, AbstractC148466w3.A00, c17700kr, false, false);
            AbstractC272018e.A05(68977);
            return htlA0H.A1X(context, fbUserSession, AbstractC29061Hl.A02(fbUserSession, 16585), threadKey, ImmutableList.m414of((Object) c148526w9, (Object) c148506w7, (Object) c4s.A0R(), (Object) new C148396vw(context, fbUserSession, c113775VjA00, c141616ju, c148386vv, c148346vr, c4s.A0X(), heterogeneousMap, c17700kr)));
        }
        C24750yX.A0G(threadKey, 0);
        HTL htlA0H2 = AbstractC22355AkG.A0H(212);
        final Context context2 = this.A00;
        final FbUserSession fbUserSession2 = this.A04;
        InterfaceC162967jg interfaceC162967jg = new InterfaceC162967jg(fbUserSession2, context2) { // from class: X.6vp
            public final Context A00;
            public final FbUserSession A01;

            {
                this.A00 = context2;
                this.A01 = fbUserSession2;
            }

            @Override // p000X.InterfaceC162967jg
            public List AoV(InterfaceC164647mX interfaceC164647mX) {
                FNB fnb;
                C24750yX.A0G(interfaceC164647mX, 0);
                C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00);
                if (c131036Em == null || !c131036Em.A01.isAvatarType) {
                    return C17700kr.A00;
                }
                ArrayList arrayListA1E = AbstractC16250gj.A1E(FNB.A03, FNB.A0Y);
                Integer numA00 = C7VH.A00(this.A01);
                if (numA00 != null) {
                    int iIntValue = numA00.intValue();
                    if (iIntValue == 0) {
                        fnb = FNB.A04;
                    } else if (iIntValue == 1) {
                        fnb = FNB.A05;
                    }
                    arrayListA1E.add(fnb);
                }
                return arrayListA1E;
            }
        };
        if (!C18N.A1X(A0Q(), 36317483247809111L)) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0H);
            boolean zA19 = threadKey.A19();
            if (zA19 || !C18N.A1X(C1CO.A03(), 72339988137643852L)) {
                c0m4A0I.get();
                objA05 = (zA19 && C18N.A1X(C1CO.A03(), 72339988137906000L)) ? AbstractC272018e.A05(68972) : null;
            }
        }
        List listA1E = AbstractC93734aB.A1E(new InterfaceC162967jg[]{interfaceC162967jg, (InterfaceC162967jg) objA05, new C118375hb(), new C5W5(), C118385hc.A00});
        C147226ts c147226tsA0L = A0L();
        HeterogeneousMap heterogeneousMap2 = this.A0s;
        C113775Vj c113775VjA002 = C147226ts.A00(c147226tsA0L);
        C148346vr c148346vr2 = new C148346vr(this.A0g);
        AbstractC272018e.A05(68979);
        C148366vt c148366vt = new C148366vt(context2, fbUserSession2, c113775VjA002, A0X());
        C0M4 c0m4 = this.A0U.A00;
        c0m4.get();
        AbstractC165637oT.A12(C18P.A0H());
        boolean zA1S = threadKey.A1S();
        if (zA1S || C18N.A1X(C1CO.A08(), 36318707311917116L)) {
            AbstractC272018e.A05(68977);
            c148396vw = new C148396vw(context2, fbUserSession2, c113775VjA002, this.A1O, (C148386vv) C273418w.A0D(this.A0N), c148346vr2, A0X(), heterogeneousMap2, listA1E);
        } else {
            AbstractC272018e.A05(148132);
            c148396vw = new AJ4(context2, fbUserSession2, c113775VjA002, A0X());
        }
        AbstractC272018e.A05(68978);
        C148426vz c148426vz = new C148426vz(context2, fbUserSession2, c113775VjA002, A0X(), listA1E);
        c0m4.get();
        C1BN.A06((InterfaceC90234Iy) AbstractC165607oQ.A13(C18P.A0H(), 65552));
        if (zA1S || C18N.A1X(C1CO.A08(), 36318707312048189L)) {
            AbstractC272018e.A05(68988);
            c148456w2 = new C148456w2(context2, fbUserSession2, c113775VjA002, (C148386vv) C273418w.A0D(this.A0N), A0X(), heterogeneousMap2);
        } else {
            AbstractC272018e.A05(148134);
            c148456w2 = new AJ3(context2, fbUserSession2, c113775VjA002, A0X());
        }
        InterfaceC22046Aei interfaceC22046AeiA00 = AbstractC148466w3.A00(fbUserSession2, true);
        c0m4.get();
        AbstractC272018e.A05(68973);
        C148506w7 c148506w72 = new C148506w7(context2, fbUserSession2, c113775VjA002, heterogeneousMap2, interfaceC22046AeiA00, listA1E, true, A0w());
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 16585);
        AbstractC272018e.A05(100920);
        C142156ku c142156ku = new C142156ku(context2, fbUserSession2, threadKey);
        AbstractC272018e.A05(68969);
        C148526w9 c148526w92 = new C148526w9(context2, fbUserSession2, threadKey, c113775VjA002, this.A1O, c148346vr2, A0X(), heterogeneousMap2, listA1E);
        if (threadKey.A19() || !C18N.A1X(A0Q(), 2342162906233126690L)) {
            c148426vz = null;
        }
        List listA1E2 = AbstractC93734aB.A1E(new InterfaceC164347m0[]{c148526w92, c148426vz, c148396vw, c148456w2, A0R(), c148506w72, c142156ku, c148366vt});
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (threadKey.A15() && C18N.A1X(A0Q(), 36319261364272264L)) {
            builderA0x.add((Object) new C28374DWz(context2, fbUserSession2, listA1E2));
        }
        ProfileDirectorySummaryInitMetadata profileDirectorySummaryInitMetadata = (ProfileDirectorySummaryInitMetadata) heterogeneousMap2.A00(ProfileDirectorySummaryInitMetadata.A01);
        if (profileDirectorySummaryInitMetadata != null && profileDirectorySummaryInitMetadata.A00 != null) {
            C273418w.A0G(this.A0R);
            if ((!ThreadKey.A0q(threadKey) || C18N.A1X(C1CO.A03(), 72342711147045930L)) && C18N.A1X(C1CO.A03(), 72342711146980393L)) {
                builderA0x.add((Object) new DX0(fbUserSession2, context2));
            }
        }
        MessagePostAuthorItemInitMetadata messagePostAuthorItemInitMetadata = (MessagePostAuthorItemInitMetadata) heterogeneousMap2.A00(MessagePostAuthorItemInitMetadata.A01);
        if (messagePostAuthorItemInitMetadata != null && messagePostAuthorItemInitMetadata.A00 != null && C18N.A1X(C1CO.A03(), 72343016089855410L)) {
            builderA0x.add((Object) new C28373DWy(fbUserSession2, context2));
        }
        return htlA0H2.A1X(context2, fbUserSession2, c273418wA02, threadKey, C1C4.A02(builderA0x, listA1E2));
    }

    public InterfaceC162977jh A0T() {
        if (!(this instanceof C4r)) {
            return this instanceof C4s ? new DX2((C4s) this) : new AnonymousClass717(false, false, false);
        }
        boolean zA06 = ((C2AO) C273418w.A0D(((C4r) this).A0B)).A06();
        DX1 dx1 = new DX1();
        dx1.A01 = zA06;
        dx1.A00 = AnonymousClass016.A00(C0RG.A0C, C29374Drb.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dx1;
    }

    public C1508870h A0U() {
        C70P c70p;
        ImmutableList immutableListBuild;
        if (this instanceof C4s) {
            c70p = new C70P();
        } else {
            if (this instanceof C4r) {
                c70p = new C70P();
                immutableListBuild = C1C4.A01(ImmutableList.builder());
            } else {
                C25695C4q c25695C4q = (C25695C4q) this;
                c70p = new C70P();
                ImmutableList.Builder builder = ImmutableList.builder();
                if (!AbstractC31971Xk.A00(c25695C4q.A01)) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    FileShareCreation fileShareCreation = new FileShareCreation(new C70J(new C157877am()).getClass());
                    builder.add((Object) new C70T(new C70R(c25695C4q.A0Z().A03.CsH(C0RG.A09)), new C70V(c25695C4q.A0a), fileShareCreation, null, AbstractC93764aE.A0e(AbstractC93724aA.A00(1229), hashSetA0x, hashSetA0x), 2132032983, 2132032983, c25695C4q.A0C().A04(EnumC34131dQ.A5R), 56));
                }
                immutableListBuild = builder.build();
            }
            c70p.A00(immutableListBuild);
        }
        return new C1508870h(c70p);
    }

    public C22423AlN A0V() {
        return this.A1P;
    }

    public InterfaceC30106E8s A0W() {
        return null;
    }

    public final InterfaceC36410HRk A0X() {
        Object value = this.A1W.getValue();
        C24750yX.A0C(value);
        return (InterfaceC36410HRk) value;
    }

    public InterfaceC146526si A0Y() {
        return this.A1R;
    }

    public C147186tn A0Z() {
        return (C147186tn) this.A1T.getValue();
    }

    public final InterfaceC44593KzD A0a() {
        InterfaceC44593KzD c59271TlF;
        C273418w.A0G(this.A0U);
        if (C30341Nf.A0D(this.A0a)) {
            AbstractC272018e.A05(69002);
            c59271TlF = new C147086td(this.A04, this.A00);
        } else {
            c59271TlF = new C59271TlF(this.A04);
        }
        return c59271TlF;
    }

    public C146636st A0b() {
        return null;
    }

    public final ImmutableList A0c() {
        C02M.A05("BaseXappComposerConfigurationFactory.<get-forwardMessageAdapters>", -563516063);
        try {
            AbstractC272018e.A05(68991);
            final Context context = this.A00;
            final FbUserSession fbUserSession = this.A04;
            C149926yW c149926yW = new C149926yW(fbUserSession, context);
            AbstractC272018e.A05(69437);
            C149946yY c149946yY = new C149946yY(fbUserSession, context);
            AbstractC272018e.A05(68993);
            C149976yb c149976yb = new C149976yb(fbUserSession, context);
            AbstractC272018e.A05(69436);
            C24750yX.A0I(context, fbUserSession);
            C149996yd c149996yd = new C149996yd(fbUserSession, context);
            AbstractC272018e.A05(68990);
            C150036yh c150036yh = new C150036yh(fbUserSession, context);
            AbstractC272018e.A05(68968);
            C150066yk c150066yk = new C150066yk(fbUserSession, context);
            AbstractC272018e.A05(68994);
            C150086ym c150086ym = new C150086ym(fbUserSession, context);
            AbstractC272018e.A05(68987);
            InterfaceC30102E8o interfaceC30102E8o = new InterfaceC30102E8o(fbUserSession, context) { // from class: X.6yo
                public final FbUserSession A00;
                public final C273418w A01;

                {
                    this.A00 = fbUserSession;
                    this.A01 = C27791Ba.A00(context, 69572);
                }

                public static final C139186fT A00(C113955Wf c113955Wf) {
                    List list;
                    C186318pn c186318pn;
                    InterfaceC21909AcT interfaceC21909AcT;
                    C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
                    if (c186288pk == null || (list = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) C18N.A0p(list)) == null || (interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01) == null || !(interfaceC21909AcT instanceof C139186fT)) {
                        return null;
                    }
                    return (C139186fT) interfaceC21909AcT;
                }

                @Override // p000X.InterfaceC30102E8o
                public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
                    Tree result;
                    String strValueOf;
                    String str;
                    C5QF c5qfA04;
                    InterfaceC22304AjR interfaceC22304AjR;
                    C118265hN c118265hNBG0;
                    C118275hO c118275hOA0y;
                    boolean zA0U = C24750yX.A0U(interfaceC164647mX, threadKey);
                    if (interfaceC164647mX instanceof C113955Wf) {
                        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                        C24750yX.A0G(c113955Wf, zA0U ? 1 : 0);
                        C64Z c64zA00 = C118265hN.A00();
                        AbstractC93754aD.A1C(c64zA00, C6GL.A0e);
                        String str2 = c113955Wf.A0E;
                        if (str2.length() <= 0) {
                            C139186fT c139186fTA00 = A00(c113955Wf);
                            str2 = c139186fTA00 != null ? c139186fTA00.A07 : null;
                        }
                        c64zA00.setString("title", str2);
                        String str3 = c113955Wf.A0D;
                        if (str3.length() <= 0) {
                            C139186fT c139186fTA002 = A00(c113955Wf);
                            str3 = c139186fTA002 != null ? c139186fTA002.A06 : null;
                        }
                        c64zA00.setString("subtitle", str3);
                        InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
                        Photo photo = null;
                        if (interfaceC22064Af0 == null) {
                            C139186fT c139186fTA003 = A00(c113955Wf);
                            interfaceC22064Af0 = c139186fTA003 != null ? c139186fTA003.A05 : null;
                        }
                        if (interfaceC22064Af0 instanceof C139886ge) {
                            photo = ((C139886ge) interfaceC22064Af0).A00;
                        } else if (interfaceC22064Af0 instanceof C139006fA) {
                            photo = ((C139006fA) interfaceC22064Af0).A01;
                        }
                        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Media", C64Z.class, 1449442550);
                        C24750yX.A0C(treeBuilderJNI);
                        if (photo != null) {
                            int i = photo.A03;
                            int i2 = photo.A04;
                            C64Z c64zA002 = C119085j7.A00();
                            c64zA002.A07(Property.ICON_TEXT_FIT_HEIGHT, i);
                            c64zA002.A07(Property.ICON_TEXT_FIT_WIDTH, i2);
                            c64zA002.setString(TraceFieldType.Uri, photo.A0G);
                            Tree result2 = c64zA002.getResult(C119085j7.class, 537206042);
                            treeBuilderJNI.setTree("imageLarge", result2);
                            treeBuilderJNI.setTree("image", result2);
                            treeBuilderJNI.setString("id", photo.A0D);
                            result = treeBuilderJNI.getResult(C138736ef.class, 1449442550);
                        } else {
                            result = null;
                        }
                        c64zA00.setTree("media", result);
                        C9IU c9iu = (C9IU) c113955Wf.B09(C133986Qx.A00);
                        int intValue = (c9iu == null || (interfaceC22304AjR = (InterfaceC22304AjR) c9iu.A00) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) ? 0 : c118275hOA0y.getIntValue(1208616083);
                        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                        if (interfaceC1519178w instanceof C130906Du) {
                            C130906Du c130906Du = (C130906Du) interfaceC1519178w;
                            strValueOf = String.valueOf(c130906Du.A00);
                            str = c130906Du.A06;
                        } else {
                            strValueOf = null;
                            str = null;
                        }
                        C64Z c64zA003 = C118285hP.A00();
                        c64zA003.setString("action_url", strValueOf);
                        c64zA003.setString("type", str);
                        C118285hP c118285hPA02 = c64zA003.A02();
                        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("MessengerGenericXMATemplateExtraFields", C64Z.class, -1368874338);
                        Uri uri = c113955Wf.A01;
                        c64z.setString("favicon_url", uri != null ? uri.toString() : null);
                        c64z.A07("xma_content_type", intValue);
                        c64z.setTree("default_cta", (Tree) c118285hPA02);
                        c64zA00.setTree("messenger_generic_xma_template_extra_info", c64z.getResult(C118275hO.class, -1368874338));
                        C118265hN c118265hNA03 = c64zA00.A03();
                        if (c118265hNA03 != null) {
                            String strA00 = C83s.A00(c113955Wf);
                            if (strA00 != null) {
                                C9IU c9iu2 = (C9IU) interfaceC164647mX.B09(AMB.A00);
                                SentShareAttachment sentShareAttachmentA00 = null;
                                if (c9iu2 == null) {
                                    return null;
                                }
                                C64Z c64zA004 = C6GM.A00();
                                c64zA004.setString("id", "XMAV2");
                                c64zA004.setTree("story_attachment", (Tree) c118265hNA03);
                                C6GM c6gmA04 = c64zA004.A04();
                                C24750yX.A0C(c6gmA04);
                                InterfaceC21910AcU interfaceC21910AcU = (InterfaceC21910AcU) c9iu2.A00;
                                AME ame = AME.A00;
                                if (!C24750yX.areEqual(interfaceC21910AcU, ame)) {
                                    strA00 = "";
                                }
                                if (interfaceC21910AcU instanceof AMD) {
                                    AMD amd = (AMD) interfaceC21910AcU;
                                    sentShareAttachmentA00 = GF5.A00(AbstractC071909t.A00(C18N.A17("sdk_signed_xma_dataclass", amd.A01), C18N.A17(C18M.A00(568), amd.A00)), null, null);
                                } else if (!C24750yX.areEqual(interfaceC21910AcU, ame)) {
                                    throw C18N.A16();
                                }
                                c5qfA04 = A6P.A04(this.A00, threadKey, (A6P) C273418w.A0D(this.A01));
                                C5QF.A00(c5qfA04, strA00);
                                c5qfA04.A02(c6gmA04);
                                c5qfA04.A0S = sentShareAttachmentA00;
                            } else {
                                C64Z c64zA005 = C6GM.A00();
                                c64zA005.setTree("story_attachment", (Tree) c118265hNA03);
                                C6GM c6gmA042 = c64zA005.A04();
                                if (c6gmA042 != null) {
                                    c5qfA04 = A6P.A04(this.A00, threadKey, (A6P) C273418w.A0D(this.A01));
                                    C5QF.A00(c5qfA04, "");
                                    c5qfA04.A02(c6gmA042);
                                    c5qfA04.A0S = null;
                                }
                            }
                            return AbstractC93734aB.A0g(c5qfA04);
                        }
                    }
                    return null;
                }
            };
            AbstractC272018e.A05(68967);
            ImmutableList immutableListM419of = ImmutableList.m419of((Object) c149926yW, (Object) c150086ym, (Object) c149976yb, (Object) c149996yd, (Object) c149946yY, (Object) c150036yh, (Object) c150066yk, (Object) interfaceC30102E8o, (Object) new InterfaceC30102E8o(fbUserSession, context) { // from class: X.6yq
                public final C273418w A00 = C273518x.A00(68224);
                public final C273418w A01;
                public final FbUserSession A02;

                {
                    this.A02 = fbUserSession;
                    this.A01 = C273318u.A01(context, 67170);
                }

                @Override // p000X.InterfaceC30102E8o
                public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
                    C24750yX.A0I(interfaceC164647mX, threadKey);
                    if (!(interfaceC164647mX instanceof C6BV)) {
                        return null;
                    }
                    C6BV c6bv = (C6BV) interfaceC164647mX;
                    Doc doc = (Doc) AbstractC12100Xa.A0V(c6bv.A00);
                    if (doc == null) {
                        return null;
                    }
                    String strA00 = c6bv.A0A;
                    if (strA00 == null) {
                        strA00 = C51X.A00(this.A00);
                    }
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A07(C5VO.A0A);
                    Uri uri = doc.A02;
                    C24750yX.A0C(uri);
                    c5vsA00.A0G = uri;
                    c5vsA00.A0r = doc.A03;
                    c5vsA00.A0x = doc.A05;
                    c5vsA00.A0z = strA00;
                    c5vsA00.A07 = doc.A01;
                    return ((C150006ye) C273418w.A0D(this.A01)).A00(this.A02, threadKey, AbstractC93734aB.A0p(c5vsA00), AbstractC156447Ve.A00(interfaceC164647mX), strA00);
                }
            });
            C24750yX.A0C(immutableListM419of);
            C02M.A00(-1350983073);
            return immutableListM419of;
        } catch (Throwable th) {
            C02M.A00(2081514502);
            throw th;
        }
    }

    public Integer A0d() {
        return null;
    }

    public Integer A0e() {
        return null;
    }

    public List A0f() {
        return AbstractC16250gj.A1H(new C125595ve(), new C71C(this.A0u));
    }

    public InterfaceC12750aj A0g() {
        if (this instanceof C4r) {
            return ((C4r) this).A0R;
        }
        return null;
    }

    public Function1 A0h() {
        return null;
    }

    public boolean A0i() {
        return false;
    }

    public boolean A0j() {
        return false;
    }

    public boolean A0k() {
        return false;
    }

    public boolean A0l() {
        return false;
    }

    public boolean A0m() {
        return false;
    }

    public boolean A0n() {
        return this instanceof C25695C4q;
    }

    public boolean A0o() {
        return false;
    }

    public boolean A0p() {
        return false;
    }

    public boolean A0q() {
        return false;
    }

    public boolean A0r() {
        return false;
    }

    public boolean A0s() {
        return false;
    }

    public boolean A0t() {
        return false;
    }

    public boolean A0u() {
        return false;
    }

    public boolean A0v() {
        return false;
    }

    public boolean A0w() {
        return false;
    }

    public boolean A0x() {
        return false;
    }

    public boolean A0y() {
        return false;
    }

    public boolean A0z() {
        return this.A1Y;
    }

    public final boolean A10() {
        return ((C146316sN) C273418w.A0D(this.A08)).A00(this.A04, this.A0a);
    }

    public final boolean A11() {
        return C18N.A1V(C1DO.A0A, A0Q(), 36315739490429071L);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d4  */
    @Override // p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        ProfileDirectorySummary profileDirectorySummary;
        String str;
        Integer numValueOf;
        C24750yX.A0G(interfaceC1518978u, 0);
        C02M.A05("BaseXappComposerConfigurationFactory.addLayoutConfigs", -1960130505);
        try {
            HeterogeneousMap heterogeneousMap = this.A0s;
            ComposerInitialTextMetadata composerInitialTextMetadata = (ComposerInitialTextMetadata) heterogeneousMap.A00(ComposerInitialTextMetadata.A01);
            ProfileDirectorySummaryInitMetadata profileDirectorySummaryInitMetadata = (ProfileDirectorySummaryInitMetadata) heterogeneousMap.A00(ProfileDirectorySummaryInitMetadata.A01);
            if (profileDirectorySummaryInitMetadata == null || (profileDirectorySummary = profileDirectorySummaryInitMetadata.A00) == null) {
                profileDirectorySummary = null;
            } else {
                C0M4 c0m4 = this.A0R.A00;
                if (C18N.A1X(C1CO.A04(c0m4), 72342711146914856L)) {
                    c0m4.get();
                    ThreadKey threadKey = this.A0a;
                    C24750yX.A0G(threadKey, 1);
                    if (ThreadKey.A0q(threadKey) && !C18N.A1X(C1CO.A03(), 72342711147045930L)) {
                        AbstractC272018e.A05(69160);
                        C272118f.A01(69011);
                        if (C18N.A1X(C1CO.A03(), 72342711147570222L)) {
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC165597oP.A00(216));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A5q(EnumC26002CNc.SUPPRESSION, "event_type");
                                c62112rgA0A.A5q(CND.THREAD_VIEW, "major_surface");
                                c62112rgA0A.A5q(CNU.BANNER, AbstractC93724aA.A00(51));
                                c62112rgA0A.A5q(CNT.COMPOSER_BANNER, "minor_surface");
                                AbstractC93734aB.A1M(c62112rgA0A, C210169zR.A00(profileDirectorySummary.A00));
                                c62112rgA0A.A6X("target_user_id", AbstractC18180ln.A0g(profileDirectorySummary.A05));
                                c62112rgA0A.A5N("is_e2ee_thread", Boolean.valueOf(threadKey.A15()));
                                c62112rgA0A.A7f("reason", "OpenThread");
                                c62112rgA0A.Beo();
                            }
                        }
                        profileDirectorySummary = null;
                    }
                }
            }
            if (composerInitialTextMetadata == null || (str = composerInitialTextMetadata.A00) == null) {
                str = "";
            }
            boolean zA1O = AnonymousClass001.A1O(str.length());
            InterfaceC21900AcK[] interfaceC21900AcKArr = new InterfaceC21900AcK[35];
            ImmutableList.m410of();
            ImmutableList.Builder builder = ImmutableList.builder();
            if (this.A1C) {
                A05(new ActivateSuggested(), builder, A0C().A04(EnumC34131dQ.A73), 2132033676, -1);
            }
            if (A08(this)) {
                A05(ActivateEmoji.A03, builder, A0C().A04(EnumC34131dQ.A34), 2132022048, -1);
            }
            if (A07(this)) {
                A05(ActivateAvatarSticker.A03, builder, A0C().A04(AnonymousClass701.A00().migIconName), 2132019007, 286);
            }
            ActivateStickers activateStickers = new ActivateStickers(null, A0z());
            C45761zk c45761zkA0C = A0C();
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7E;
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            A05(activateStickers, builder, c45761zkA0C.A05(enumC34131dQ, enumC45771zl), 2132033471, 3);
            if (A0E() == null || !C18N.A1X(C1CO.A08(), 36326279338810388L)) {
                C24750yX.A0G(C0RG.A00, 0);
                A05(new ZeroAwareComposerActivateGifEvent(new ActivateGif(true)), builder, A0C().A05(EnumC34131dQ.A43, enumC45771zl), 2132023242, 4);
            }
            if (!A08(this)) {
                A05(ActivateEmoji.A03, builder, A0C().A05(EnumC34131dQ.A34, enumC45771zl), 2132022048, -1);
            }
            AnonymousClass704 anonymousClass704 = new AnonymousClass704(C1C4.A01(builder), 0, false);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            HashSet hashSetA0e = AbstractC93764aE.A0e("initialText", hashSetA0x, hashSetA0x);
            boolean z = !zA1O;
            AnonymousClass705 anonymousClass705 = new AnonymousClass705(str, hashSetA0e, z, z);
            C70B c70b = new C70B(AnonymousClass707.A00(this.A00), false, false, false);
            C70C c70c = new C70C(A0C().A0B(EnumC34131dQ.A4h, enumC45771zl, C18P.A0A(this.A0w)), (Emoji) this.A0z.getValue());
            C70D c70d = new C70D(ImmutableList.m410of(), ImmutableList.m410of(), 1, false, A0v(), z, false);
            C70E c70e = new C70E();
            C70F c70f = new C70F(ImmutableList.m410of(), ImmutableList.m410of(), AnonymousClass001.A0x(), false);
            C70G c70g = new C70G();
            c70g.A06 = A0z();
            C70H c70h = new C70H(c70g);
            C70I c70i = new C70I(false, false);
            C70J c70j = new C70J(new C157877am());
            C70K c70k = new C70K(ImmutableList.m410of(), AnonymousClass001.A0x());
            C70L c70l = new C70L(false, 0, 0);
            C70M c70m = new C70M(ImmutableList.m410of(), ImmutableList.m410of(), false);
            C70N c70n = new C70N(null, 0);
            C70O c70o = new C70O(null);
            C147186tn c147186tnA0Z = A0Z();
            C1508870h c1508870hA0U = A0U();
            C1509070j c1509070j = new C1509070j(-1L);
            C1509170k c1509170k = new C1509170k(null, null, null, null, false, false);
            C1509270l c1509270l = new C1509270l(null, null, false, false);
            C1509470n c1509470n = new C1509470n();
            C1509570o c1509570o = new C1509570o(profileDirectorySummary, AnonymousClass001.A1S(profileDirectorySummary));
            C1509670p c1509670p = new C1509670p();
            C70q c70q = new C70q(null);
            ThreadKey threadKey2 = this.A0a;
            C1509770r c1509770r = new C1509770r(threadKey2);
            C1509870t c1509870t = new C1509870t(null, null, null);
            C17700kr c17700kr = C17700kr.A00;
            System.arraycopy(new InterfaceC21900AcK[]{anonymousClass704, anonymousClass705, c70b, c70c, c70d, c70e, c70f, c70h, c70i, c70j, c70k, c70l, c70m, c70n, c70o, c147186tnA0Z, c1508870hA0U, c1509070j, c1509170k, c1509270l, c1509470n, c1509570o, c1509670p, c70q, c1509770r, c1509870t, new C70u(c17700kr)}, 0, interfaceC21900AcKArr, 0, 27);
            C1509970v c1509970v = new C1509970v(null, null);
            C1510070w c1510070w = new C1510070w();
            if (this instanceof C4s) {
                A0D();
                C1BN.A0A();
                int iA08 = C18N.A08(C1CO.A08(), 36602527349283104L);
                numValueOf = Integer.valueOf(iA08);
                if (iA08 <= 0) {
                    numValueOf = null;
                }
            }
            C70x c70x = new C70x(numValueOf, C18N.A10());
            AnonymousClass710 anonymousClass710 = new AnonymousClass710(C70z.A02, "", null, false, false, false, false, false, false, false, false, false);
            AnonymousClass711 anonymousClass711 = new AnonymousClass711(null);
            AnonymousClass712 anonymousClass712 = new AnonymousClass712();
            AnonymousClass714 anonymousClass714 = new AnonymousClass714(null, false);
            AnonymousClass715 anonymousClass715 = new AnonymousClass715();
            anonymousClass715.A00 = false;
            System.arraycopy(new InterfaceC21900AcK[]{c1509970v, c1510070w, c70x, anonymousClass710, anonymousClass711, anonymousClass712, anonymousClass714, anonymousClass715}, 0, interfaceC21900AcKArr, 27, 8);
            interfaceC1518978u.Cw5(interfaceC21900AcKArr);
            boolean zA1J = threadKey2.A1J();
            if (zA1J || threadKey2.A16() || threadKey2.A1B() || ThreadKey.A0q(threadKey2) || threadKey2.A1G() || threadKey2.A1P()) {
                interfaceC1518978u.Cvj(new AnonymousClass716(null, null, null, false));
            }
            if (threadKey2.A1P()) {
                interfaceC1518978u.Cvj(new C72W(null, null, null, null, null, null, null, c17700kr, 0, false, false, false, false, false, false, false, false, false, false, false));
            }
            if (zA1J) {
                interfaceC1518978u.Cvj(new C72B(true));
            }
            C02M.A00(1805012569);
        } catch (Throwable th) {
            C02M.A00(988385733);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x093b A[PHI: r1
      0x093b: PHI (r1v50 java.lang.Integer) = 
      (r1v269 java.lang.Integer)
      (r1v270 java.lang.Integer)
      (r1v271 java.lang.Integer)
      (r1v272 java.lang.Integer)
      (r1v273 java.lang.Integer)
      (r1v274 java.lang.Integer)
      (r1v275 java.lang.Integer)
     binds: [B:320:0x0592, B:367:0x0778, B:374:0x0787, B:356:0x073d, B:351:0x06cd, B:341:0x0675, B:253:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v212, types: [X.6sR, X.EBO] */
    /* JADX WARN: Type inference failed for: r1v216, types: [X.6sR, X.EBO] */
    /* JADX WARN: Type inference failed for: r1v261, types: [java.lang.Boolean] */
    @Override // p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7H(C146856tG c146856tG) {
        List listA07;
        int i;
        ComposerShouldFocusOnLoadMetadata composerShouldFocusOnLoadMetadata;
        ComposerFocusOnLoad composerFocusOnLoad;
        boolean z;
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata;
        boolean z2;
        C22578Anx c22578Anx;
        Integer num;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        C148296vm c148296vm;
        final C146356sR c146356sR;
        InterfaceC164527mK interfaceC164527mK;
        DYl dYl;
        AJs aJs;
        InterfaceC164527mK interfaceC164527mK2;
        DZM dzm;
        C149446xj c149446xj;
        InterfaceC164527mK interfaceC164527mK3;
        InterfaceC164527mK interfaceC164527mK4;
        AJe aJe;
        long j;
        C24750yX.A0G(c146856tG, 0);
        C273418w c273418wA00 = C273318u.A00(65947);
        Integer num2 = C0RG.A0C;
        C0K4 c0k4A07 = C22382Aki.A07(num2, this, 21);
        C273418w c273418wA002 = C273318u.A00(49243);
        final Context context = this.A00;
        C273418w c273418wA01 = C273318u.A01(context, 82801);
        C0K4 c0k4A00 = AnonymousClass016.A00(num2, C22398Aky.A04(C273318u.A00(68667), this, 17));
        C273418w c273418wA003 = C273318u.A00(82948);
        C273418w c273418wA012 = C273318u.A01(context, 98415);
        final FbUserSession fbUserSession = this.A04;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 115598);
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 68019);
        C273418w c273418wA023 = AbstractC29061Hl.A02(fbUserSession, 67751);
        C273418w c273418wA024 = AbstractC29061Hl.A02(fbUserSession, 67754);
        C273418w c273418wA025 = AbstractC29061Hl.A02(fbUserSession, 82947);
        C0K4 c0k4A072 = C22382Aki.A07(num2, this, 20);
        AbstractC272018e.A05(68672);
        C0K4 c0k4A073 = C22382Aki.A07(num2, this, 22);
        C147136ti c147136ti = new C147136ti();
        C0K4 c0k4A002 = AnonymousClass016.A00(num2, C22398Aky.A04(c273418wA002, this, 18));
        C273418w c273418wA004 = C273518x.A00(65777);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("stickerContext", EnumC147146tj.A07);
        C0K4 c0k4A003 = AnonymousClass016.A00(num2, C22398Aky.A04(c273418wA00, this, 16));
        Object c147156tk = this.A1B ? new C147156tk(context, this.A0a, true) : new DZV();
        DZW dzw = A0y() ? new DZW((J3A) C273418w.A0D(this.A0O)) : null;
        final ThreadKey threadKey = this.A0a;
        boolean zA15 = threadKey.A15();
        C0K4 c0k4A074 = C22382Aki.A07(num2, this, 23);
        AbstractC272018e.A05(68980);
        C145006pl c145006pl = (C145006pl) c0k4A074.getValue();
        final InterfaceC90084Ig interfaceC90084Ig = this.A0u;
        C0K4 c0k4A004 = AnonymousClass016.A00(num2, C22398Aky.A04(new C147196to(context, fbUserSession, A0Z().A03, c145006pl, interfaceC90084Ig), this, 15));
        C273418w c273418wA005 = C273318u.A00(68523);
        C0K4 c0k4A075 = C22382Aki.A07(num2, this, 19);
        C273418w c273418wA006 = C273318u.A00(83241);
        boolean zA19 = threadKey.A19();
        if (zA19) {
            i = 5510978;
        } else {
            if (!threadKey.A1S()) {
                listA07 = C17700kr.A00;
                C273418w c273418wA007 = C273318u.A00(82002);
                HeterogeneousMap heterogeneousMap = this.A0s;
                composerShouldFocusOnLoadMetadata = (ComposerShouldFocusOnLoadMetadata) heterogeneousMap.A00(ComposerShouldFocusOnLoadMetadata.A01);
                if (composerShouldFocusOnLoadMetadata == null) {
                    composerFocusOnLoad = composerShouldFocusOnLoadMetadata.A00;
                    z = true;
                    if (composerFocusOnLoad == null) {
                    }
                    C146606sq c146606sq = (C146606sq) C273418w.A0D(this.A0H);
                    EnumC147206tq enumC147206tq = zA15 ? c146606sq.A04(threadKey) ? EnumC147206tq.A04 : EnumC147206tq.A02 : c146606sq.A03() ? EnumC147206tq.A04 : EnumC147206tq.A05;
                    C147216tr c147216tr = new C147216tr(fbUserSession, context);
                    C113775Vj c113775VjA00 = C147226ts.A00(A0L());
                    onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) heterogeneousMap.A00(OnThreadOpenLoadPreviewParamsMetadata.A01);
                    if (onThreadOpenLoadPreviewParamsMetadata != null) {
                        z2 = onThreadOpenLoadPreviewParamsMetadata.A00 != null;
                    }
                    boolean zA13 = threadKey.A13();
                    InterfaceC164527mK[] interfaceC164527mKArr = new InterfaceC164527mK[62];
                    if (z) {
                        ?? ValueOf = Boolean.valueOf(AnonymousClass001.A1P(composerFocusOnLoad.shouldExpandTextOnLoad ? 1 : 0, 1));
                        num = ValueOf;
                        if (ValueOf != 0) {
                            c22578Anx = new C22578Anx(ValueOf.booleanValue());
                        }
                        Preconditions.checkNotNull(num);
                        throw C0RU.createAndThrow();
                    }
                    c22578Anx = null;
                    InterfaceC164527mK interfaceC164527mK5 = (InterfaceC164527mK) new DxQ(1, this, c113775VjA00, c0k4A07, zA13, z).invoke(new C147236tu());
                    InterfaceC164527mK interfaceC164527mK6 = (InterfaceC164527mK) C29973E3o.A00(this, 34).invoke(new C147306u1());
                    C147336u4 c147336u4 = new C147336u4();
                    c147336u4.A00 = null;
                    InterfaceC164527mK interfaceC164527mK7 = (InterfaceC164527mK) C22660ApM.A00(c113775VjA00, this, 37).invoke(new C147346u5());
                    C147426uD c147426uD = new C147426uD();
                    c147426uD.A00 = null;
                    InterfaceC164527mK interfaceC164527mK8 = (InterfaceC164527mK) ((A0E() == null || !C18N.A1X(C1CO.A08(), 36326279338810388L)) ? C29979E3u.A00(c147136ti, dzw, this, c113775VjA00, 43).invoke(new C147446uF()) : null);
                    InterfaceC164527mK interfaceC164527mK9 = (InterfaceC164527mK) new C29747Dxg(0, c273418wA00, c273418wA006, this, c273418wA012, c147156tk, c0k4A003, c0k4A073, bundleA0G, c113775VjA00, c273418wA02).invoke(new C147476uI());
                    InterfaceC164527mK interfaceC164527mK10 = (InterfaceC164527mK) (!A07(this) ? C29973E3o.A00(this, 44).invoke(new C147766um()) : null);
                    InterfaceC164527mK interfaceC164527mK11 = (InterfaceC164527mK) new C22549AnT(c273418wA003, c273418wA00, this, 40).invoke(new C147786uo());
                    C147996vA c147996vAA00 = ((C147856uv) this.A0y.getValue()).A00();
                    InterfaceC164527mK interfaceC164527mK12 = (InterfaceC164527mK) C22660ApM.A00(c0k4A002, c273418wA004, 38).invoke(new C148006vB());
                    InterfaceC164527mK interfaceC164527mK13 = (InterfaceC164527mK) C29973E3o.A00(c0k4A00, 24).invoke(new C148106vL());
                    InterfaceC164527mK interfaceC164527mK14 = (InterfaceC164527mK) (!zA15 ? C29973E3o.A00(this, 25).invoke(new C148156vW()) : null);
                    final Set setA07 = AbstractC23750vr.A07(ActivateStickers.class, ActivateGalleryEvent.class, ActivateCameraEvent.class, ZeroAwareComposerActivateGifEvent.class, ActivateEmoji.class);
                    InterfaceC164527mK interfaceC164527mK15 = new InterfaceC164527mK(setA07) { // from class: X.6vb
                        public C0M4 A00;
                        public boolean A02;
                        public final Set A04;
                        public final C146906tL A03 = new C146906tL();
                        public HashSet A01 = null;

                        {
                            this.A04 = setA07;
                        }

                        @NeverInline
                        public static AnonymousClass806 A00(C137236bs c137236bs, C148186vb c148186vb) {
                            c148186vb.A01(c137236bs);
                            AnonymousClass806 anonymousClass806 = (AnonymousClass806) c148186vb.A00.get();
                            C24750yX.A0G(anonymousClass806, 0);
                            return anonymousClass806;
                        }

                        private void A01(C137236bs c137236bs) {
                            if (this.A02) {
                                return;
                            }
                            this.A00 = new C271918d(c137236bs.A00, 67096);
                            this.A02 = true;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A01;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(HotLikeSendEvent.class, StickerClickEvent.class, HotLikeStartComposerEvent.class, TextTabSelectedEvent.class, RequestCancelRecording.class, HotLikeTimeout.class, RecordingTimeOut.class, HotLikeSendComposerEvent.class, AiVoicePlaySoundEvent.class, SendMessageEvent.class, ActivateEvent.class, com.facebook.xapp.messaging.composer.stickersearch.event.StickerClickEvent.class, C74n.class, HotLikeCancelComposerEvent.class));
                            this.A01 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "SoundPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            AnonymousClass806 anonymousClass806A00;
                            AnonymousClass807 anonymousClass807;
                            AnonymousClass807 anonymousClass8072;
                            if ((composerEvent instanceof com.facebook.xapp.messaging.composer.stickersearch.event.StickerClickEvent) || (composerEvent instanceof StickerClickEvent)) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A0G;
                            } else if (composerEvent instanceof RequestCancelRecording) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A04;
                            } else if (composerEvent instanceof RecordingTimeOut) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A0J;
                            } else if (composerEvent instanceof C74n) {
                                A01(c137236bs);
                                anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                C24750yX.A0G(anonymousClass806A00, 0);
                                anonymousClass807 = AnonymousClass807.A0H;
                            } else if (composerEvent instanceof HotLikeTimeout) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A0D;
                            } else if (composerEvent instanceof SendMessageEvent) {
                                A01(c137236bs);
                                SendMessageEvent sendMessageEvent = (SendMessageEvent) composerEvent;
                                anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                C24750yX.A0G(sendMessageEvent, 0);
                                C24750yX.A0G(anonymousClass806A00, 1);
                                AbstractC187598s8 abstractC187598s8 = sendMessageEvent.A00;
                                if ((abstractC187598s8 instanceof C6FP) || (abstractC187598s8 instanceof C113905Vz)) {
                                    return;
                                } else {
                                    anonymousClass807 = abstractC187598s8 instanceof C130846Do ? AnonymousClass807.A0I : abstractC187598s8 instanceof C130836Dn ? AnonymousClass807.A02 : AnonymousClass807.A0H;
                                }
                            } else if (composerEvent instanceof HotLikeSendEvent) {
                                A01(c137236bs);
                                HotLikeSendEvent hotLikeSendEvent = (HotLikeSendEvent) composerEvent;
                                anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                boolean zA0V = C24750yX.A0V(hotLikeSendEvent, anonymousClass806A00);
                                Integer num3 = hotLikeSendEvent.A01;
                                if (num3 == null) {
                                    return;
                                }
                                int iIntValue = num3.intValue();
                                if (iIntValue == zA0V) {
                                    anonymousClass807 = AnonymousClass807.A0C;
                                } else if (iIntValue == 2) {
                                    anonymousClass807 = AnonymousClass807.A0B;
                                } else if (iIntValue != 3) {
                                    return;
                                } else {
                                    anonymousClass807 = AnonymousClass807.A0A;
                                }
                            } else {
                                if (composerEvent instanceof HotLikeStartComposerEvent) {
                                    A01(c137236bs);
                                    C146906tL c146906tL = this.A03;
                                    AnonymousClass806 anonymousClass806 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0I(c146906tL, anonymousClass806);
                                    AnonymousClass807 anonymousClass8073 = AnonymousClass807.A09;
                                    c146906tL.A00 = !((AnonymousClass809) C273418w.A0D(anonymousClass806.A00)).A00() ? null : anonymousClass806.A07(anonymousClass8073.BEn(), anonymousClass8073.BOO());
                                    return;
                                }
                                if (composerEvent instanceof HotLikeSendComposerEvent) {
                                    A01(c137236bs);
                                    C146906tL c146906tL2 = this.A03;
                                    C24750yX.A0G(c146906tL2, 0);
                                    C1288265b c1288265b = (C1288265b) c146906tL2.A00;
                                    if (c1288265b != null) {
                                        c1288265b.A06();
                                        return;
                                    }
                                    return;
                                }
                                if (composerEvent instanceof HotLikeCancelComposerEvent) {
                                    A01(c137236bs);
                                    C146906tL c146906tL3 = this.A03;
                                    anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0I(c146906tL3, anonymousClass806A00);
                                    C1288265b c1288265b2 = (C1288265b) c146906tL3.A00;
                                    if (c1288265b2 != null) {
                                        c1288265b2.A06();
                                    }
                                    anonymousClass807 = AnonymousClass807.A08;
                                } else if (composerEvent instanceof ActivateEvent) {
                                    A01(c137236bs);
                                    Set set = this.A04;
                                    anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0G(set, 0);
                                    C24750yX.A0G(composerEvent, 1);
                                    C24750yX.A0G(anonymousClass806A00, 2);
                                    if (!set.contains(composerEvent.getClass())) {
                                        return;
                                    } else {
                                        anonymousClass807 = AnonymousClass807.A05;
                                    }
                                } else {
                                    if (!(composerEvent instanceof TextTabSelectedEvent)) {
                                        if (composerEvent instanceof AiVoicePlaySoundEvent) {
                                            A01(c137236bs);
                                            AnonymousClass806 anonymousClass8062 = (AnonymousClass806) this.A00.get();
                                            AiVoicePlaySoundEvent aiVoicePlaySoundEvent = (AiVoicePlaySoundEvent) composerEvent;
                                            boolean zA0Q = C24750yX.A0Q(0, anonymousClass8062, aiVoicePlaySoundEvent);
                                            int iIntValue2 = aiVoicePlaySoundEvent.A00.intValue();
                                            if (iIntValue2 == 0) {
                                                anonymousClass8072 = AnonymousClass807.A0E;
                                            } else {
                                                if (iIntValue2 != zA0Q) {
                                                    throw new C0zg();
                                                }
                                                anonymousClass8072 = AnonymousClass807.A0F;
                                            }
                                            C273418w.A0E(anonymousClass8062.A01).execute(new ATJ(anonymousClass8072, anonymousClass8062));
                                            return;
                                        }
                                        return;
                                    }
                                    A01(c137236bs);
                                    anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0G(anonymousClass806A00, 0);
                                    anonymousClass807 = AnonymousClass807.A05;
                                }
                            }
                            anonymousClass806A00.A0B(anonymousClass807);
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z3) {
                            if (z3) {
                                return;
                            }
                            A01(c137236bs);
                        }
                    };
                    InterfaceC164527mK interfaceC164527mK16 = (InterfaceC164527mK) new C22549AnT(36, c0k4A072, c113775VjA00, this).invoke(new C148196vc());
                    threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
                    if (threadViewAiBotParamsMetadata == null && threadViewAiBotParamsMetadata.A0P) {
                        c148296vm = null;
                    } else {
                        c148296vm = new C148296vm();
                        c148296vm.A00 = null;
                    }
                    InterfaceC164527mK interfaceC164527mK17 = (InterfaceC164527mK) C29979E3u.A00(c0k4A075, c273418wA01, this, c273418wA007, 41).invoke(new C148306vn());
                    C148756wY c148756wY = new C148756wY();
                    c148756wY.A00 = null;
                    System.arraycopy(new InterfaceC164527mK[]{c22578Anx, interfaceC164527mK5, interfaceC164527mK6, c147336u4, interfaceC164527mK7, c147426uD, interfaceC164527mK8, interfaceC164527mK9, interfaceC164527mK10, interfaceC164527mK11, c147996vAA00, interfaceC164527mK12, interfaceC164527mK13, interfaceC164527mK14, interfaceC164527mK15, interfaceC164527mK16, c148296vm, interfaceC164527mK17, c148756wY, (InterfaceC164527mK) new C22549AnT(37, c0k4A075, c273418wA01, this).invoke(new C148766wZ()), (InterfaceC164527mK) C29973E3o.A00(this, 26).invoke(new C148786wb()), (InterfaceC164527mK) C29973E3o.A00(this, 27).invoke(new C148806wd()), (InterfaceC164527mK) C29973E3o.A00(this, 28).invoke(new C148826wf()), (InterfaceC164527mK) (!C18N.A1X(A0Q(), 36315739494230189L) ? C29973E3o.A00(this, 29).invoke(new C148846wh()) : null), new C148886wl(), (InterfaceC164527mK) C29973E3o.A00(this, 30).invoke(new C148896wm()), (InterfaceC164527mK) C22660ApM.A00(c0k4A002, this, 32).invoke(new C148916wo())}, 0, interfaceC164527mKArr, 0, 27);
                    InterfaceC164527mK interfaceC164527mK18 = (InterfaceC164527mK) C29973E3o.A00(this, 31).invoke(new C148946wr());
                    InterfaceC164527mK interfaceC164527mK19 = (InterfaceC164527mK) (listA07.isEmpty() ? C22660ApM.A00(listA07, this, 33).invoke(new C148966wt()) : null);
                    InterfaceC164527mK interfaceC164527mK20 = (InterfaceC164527mK) C29973E3o.A00(this, 32).invoke(new C149016wy());
                    boolean zA1S = threadKey.A1S();
                    InterfaceC164527mK interfaceC164527mK21 = (InterfaceC164527mK) ((!zA1S || zA13 || threadKey.A14() || threadKey.A11() || zA15) ? C29973E3o.A00(this, 33).invoke(new C6x0()) : null);
                    InterfaceC164527mK interfaceC164527mK22 = (InterfaceC164527mK) (!C18N.A1X(A0Q(), 36314850430821265L) ? C22660ApM.A00(c273418wA0B, this, 34).invoke(new C1724083h()) : null);
                    InterfaceC164527mK interfaceC164527mK23 = (InterfaceC164527mK) (!C18N.A1X(A0Q(), 36314850430821265L) ? C29973E3o.A00(this, 35).invoke(new C1724183j()) : null);
                    InterfaceC164527mK interfaceC164527mK24 = new InterfaceC164527mK() { // from class: X.6x5
                        public boolean A01;
                        public final C146906tL A02 = new C146906tL();
                        public HashSet A00 = null;

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, ResetComposerReplacementEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "ComposerReplacementPlugin";
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
                        @Override // p000X.InterfaceC164527mK
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            C7YS c7ys;
                            C142566lf c142566lf;
                            if (composerEvent instanceof DataSourceComposerEvent) {
                                Object obj = ((DataSourceComposerEvent) composerEvent).A00;
                                if (obj instanceof C60X) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C60X c60x = (C60X) obj;
                                    C70N c70n = (C70N) interfaceC1518978u.AW9(C70N.class);
                                    C146906tL c146906tL = this.A02;
                                    C24750yX.A0G(c137236bs, 0);
                                    C24750yX.A0G(c60x, 2);
                                    C24750yX.A0G(c70n, 3);
                                    C24750yX.A0G(c146906tL, 4);
                                    c146906tL.A00 = c60x;
                                    int i2 = c60x.A00;
                                    c142566lf = c60x.A01;
                                    int i3 = c70n.A00;
                                    if ((i2 == i3 && C24750yX.areEqual(c142566lf, c70n.A01)) || i3 == 19) {
                                        return;
                                    }
                                    if (i3 == 0 && i2 != 0) {
                                        AbstractC167517se.A02(c137236bs, DeactivateAllEvent.A03);
                                    }
                                    c7ys = new C7YS();
                                    c7ys.A00 = i2;
                                } else {
                                    if (!(composerEvent instanceof ResetComposerReplacementEvent)) {
                                        return;
                                    }
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C60X c60x2 = (C60X) this.A02.A00;
                                    C24750yX.A0I(interfaceC1518978u, c60x2);
                                    c7ys = new C7YS();
                                    c7ys.A00 = c60x2.A00;
                                    c142566lf = c60x2.A01;
                                }
                            }
                            c7ys.A01 = c142566lf;
                            interfaceC1518978u.Cvj(new C70N(c7ys));
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z3) {
                            if (z3 || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                    C6x8 c6x8 = new C6x8();
                    c6x8.A00 = null;
                    C6x9 c6x9 = new C6x9();
                    c6x9.A00 = null;
                    InterfaceC164527mK interfaceC164527mK25 = (InterfaceC164527mK) (!zA15 ? C29973E3o.A00(this, 36).invoke(new C149096xA()) : null);
                    DZF dzf = !z2 ? new DZF(threadKey, heterogeneousMap, A04(this)) : null;
                    InterfaceC164527mK interfaceC164527mK26 = (InterfaceC164527mK) this.A14.getValue();
                    if (!A0r() || A06(this)) {
                        c146356sR = this.A0o;
                        if (c146356sR != null) {
                            Preconditions.checkNotNull(c146356sR);
                            throw C0RU.createAndThrow();
                        }
                        interfaceC164527mK = new InterfaceC164527mK(c146356sR) { // from class: X.6xE
                            public HashSet A00 = null;
                            public boolean A01;
                            public final EBO A02;

                            {
                                this.A02 = c146356sR;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class, SendPowerUpEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "PowerUpsPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof SendPowerUpEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    D2F.A00(interfaceC1518978u, c137236bs, (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class), this.A02, (SendPowerUpEvent) composerEvent);
                                    return;
                                }
                                if (composerEvent instanceof MessageSentEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C24750yX.A0G(interfaceC1518978u, 0);
                                    interfaceC1518978u.Cvj(new C1509970v(null, null));
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z3) {
                                if (z3 || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    } else {
                        interfaceC164527mK = null;
                    }
                    InterfaceC164527mK interfaceC164527mK27 = (InterfaceC164527mK) C22660ApM.A00(c273418wA022, this, 35).invoke(new C149146xF());
                    InterfaceC164527mK interfaceC164527mK28 = (InterfaceC164527mK) ((zA1S || C18N.A1X(C273418w.A09(c273418wA024), 36317113879310373L)) ? new C22549AnT(c273418wA023, c273418wA025, this, 38).invoke(new C149166xH()) : null);
                    if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36326468317502581L)) {
                        dYl = new DYl();
                        dYl.A00 = null;
                    } else {
                        dYl = null;
                    }
                    InterfaceC164527mK interfaceC164527mK29 = (InterfaceC164527mK) ((this.A19 || this.A1A) ? new C22549AnT(39, c0k4A004, c273418wA005, this).invoke(new C149196xK()) : null);
                    InterfaceC164527mK interfaceC164527mK30 = (InterfaceC164527mK) (this.A1C ? C29979E3u.A00(dzw, c0k4A003, this, c113775VjA00, 42).invoke(new C149246xP()) : null);
                    InterfaceC164527mK interfaceC164527mK31 = (InterfaceC164527mK) C29973E3o.A00(this, 37).invoke(new C149286xT());
                    final int iA00 = c113775VjA00.A00(threadKey, false);
                    Integer numValueOf = Integer.valueOf(iA00);
                    num = numValueOf;
                    if (numValueOf != null) {
                        InterfaceC164527mK interfaceC164527mK32 = new InterfaceC164527mK(iA00) { // from class: X.6xX
                            public HashSet A00;
                            public boolean A01;

                            {
                                Integer numValueOf2 = Integer.valueOf(iA00);
                                if (numValueOf2 != null) {
                                    this.A00 = null;
                                } else {
                                    Preconditions.checkNotNull(numValueOf2);
                                    throw C0RU.createAndThrow();
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(GeneratedStickerSendEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "NewEntryPointStickerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof GeneratedStickerSendEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    GeneratedStickerSendEvent generatedStickerSendEvent = (GeneratedStickerSendEvent) composerEvent;
                                    C24750yX.A0I(c137236bs, generatedStickerSendEvent);
                                    String strA0j = AbstractC93744aC.A0j();
                                    C24750yX.A0G(strA0j, 2);
                                    AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                                    anonymousClass813.A03("sticker");
                                    anonymousClass813.A04(AbstractC147366u7.A00(C0RG.A15));
                                    AbstractC93764aE.A0z(c137236bs, anonymousClass813, strA0j);
                                    C6FP c6fp = new C6FP();
                                    Sticker sticker = generatedStickerSendEvent.A00;
                                    c6fp.A05(sticker.A0D);
                                    c6fp.A00 = sticker;
                                    c6fp.A0A = strA0j;
                                    c6fp.A09 = null;
                                    AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c6fp, AbstractC147366u7.A00(C0RG.A00), null));
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z3) {
                                if (z3 || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                        InterfaceC164527mK interfaceC164527mK33 = (InterfaceC164527mK) (zA15 ? C29973E3o.A00(this, 38).invoke(new C149346xZ()) : null);
                        InterfaceC164527mK interfaceC164527mK34 = (InterfaceC164527mK) C22660ApM.A00(enumC147206tq, this, 36).invoke(new C149376xc());
                        InterfaceC164527mK interfaceC164527mK35 = (InterfaceC164527mK) C29973E3o.A00(this, 39).invoke(new C149396xe());
                        if (A10()) {
                            C273418w.A0G(this.A0K);
                            boolean zA1X = false;
                            if (((C146316sN) C272118f.A01(69541)).A00(fbUserSession, threadKey)) {
                                C4A5 c4a5A03 = C1CO.A03();
                                if (!zA19) {
                                    j = zA1S ? 72341250858162867L : 72341250858097330L;
                                }
                                zA1X = C18N.A1X(c4a5A03, j);
                            }
                            boolean zA1b = AbstractC165627oS.A1b(zA1X);
                            boolean zA0k = A0k();
                            Preconditions.checkNotNull(Boolean.valueOf(zA0k));
                            C273418w.A0G(this.A08);
                            boolean zA1X2 = false;
                            C24750yX.A0G(fbUserSession, 0);
                            if (threadKey.A16()) {
                                zA1X2 = true;
                            } else if (threadKey.A1R()) {
                                zA1X2 = C18N.A1X(C1CO.A08(), 36324226344441257L);
                            }
                            boolean zA1b2 = AbstractC165627oS.A1b(zA1X2);
                            Function1 function1A0h = A0h();
                            C113775Vj c113775VjA0K = A0K();
                            InterfaceC12750aj interfaceC12750ajA0g = A0g();
                            C142436lS c142436lSA0J = A0J();
                            InterfaceC36410HRk interfaceC36410HRkA0X = A0X();
                            C146356sR c146356sR2 = this.A0o;
                            Preconditions.checkNotNull(c146356sR2);
                            int iA002 = c113775VjA00.A00(threadKey, false);
                            Preconditions.checkNotNull(Integer.valueOf(iA002));
                            aJs = new AJs(fbUserSession, threadKey, c142436lSA0J, c113775VjA0K, interfaceC36410HRkA0X, c146356sR2, interfaceC12750ajA0g, function1A0h, iA002, zA1b, zA0k, zA1b2);
                        } else {
                            aJs = null;
                        }
                        C0M4 c0m4 = this.A0Y.A00;
                        if (((C146706t0) c0m4.get()).A03(threadKey, true)) {
                            final InterfaceC22242AiM interfaceC22242AiM = this.A1S;
                            Preconditions.checkNotNull(interfaceC22242AiM);
                            if (interfaceC90084Ig != null) {
                                final Fragment fragment = this.A03;
                                final C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 44);
                                final ?? r1 = this.A0o;
                                num = r1;
                                if (r1 != 0) {
                                    final C146366sS c146366sS = this.A0i;
                                    final boolean z3 = this.A1E;
                                    Boolean boolValueOf = Boolean.valueOf(z3);
                                    if (boolValueOf != null) {
                                        interfaceC164527mK2 = new InterfaceC164527mK(fragment, fbUserSession, threadKey, c146366sS, r1, interfaceC90084Ig, interfaceC22242AiM, c22433AlXA0v, z3) { // from class: X.6xh
                                            public C0M4 A00;
                                            public C0M4 A01;
                                            public HashSet A02;
                                            public boolean A03;
                                            public final LifecycleOwner A04;
                                            public final FbUserSession A05;
                                            public final ThreadKey A06;
                                            public final InterfaceC30135E9v A07;
                                            public final C146906tL A08 = new C146906tL();
                                            public final C146906tL A09 = new C146906tL();
                                            public final EBO A0A;
                                            public final InterfaceC90084Ig A0B;
                                            public final InterfaceC22242AiM A0C;
                                            public final Function1 A0D;
                                            public final boolean A0E;

                                            {
                                                Preconditions.checkNotNull(interfaceC22242AiM);
                                                this.A0C = interfaceC22242AiM;
                                                this.A07 = c146366sS;
                                                this.A0D = c22433AlXA0v;
                                                this.A0A = r1;
                                                Boolean boolValueOf2 = Boolean.valueOf(z3);
                                                Preconditions.checkNotNull(boolValueOf2);
                                                this.A0E = boolValueOf2.booleanValue();
                                                this.A06 = threadKey;
                                                this.A0B = interfaceC90084Ig;
                                                Preconditions.checkNotNull(fragment);
                                                this.A04 = fragment;
                                                Preconditions.checkNotNull(fbUserSession);
                                                this.A05 = fbUserSession;
                                                this.A02 = null;
                                            }

                                            public static void A00(Context context2, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession2, ThreadKey threadKey2, AnonymousClass710 anonymousClass710, C70z c70z, EAW eaw, InterfaceC1518978u interfaceC1518978u, EBO ebo, InterfaceC90084Ig interfaceC90084Ig2, Object obj) {
                                                if (eaw != COD.A04) {
                                                    C207889tm c207889tm = new C207889tm(ebo);
                                                    interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, ebo.getText().toString(), 3999, false, false, false, false, true, false, false));
                                                    ((C167637sr) C273418w.A0D(AbstractC167617sp.A00)).A01(context2, lifecycleOwner, fbUserSession2, threadKey2, c70z, eaw, null, ebo.getText().toString(), new C22476AmG(49, c207889tm, obj), C161027gS.A00, false);
                                                } else {
                                                    interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass710, ebo.getText().toString(), 4031, false, false, false, false, false, false, false));
                                                    C0X0 c0x0BjJ = interfaceC90084Ig2.BjJ();
                                                    if (c0x0BjJ != null) {
                                                        AbstractC202709jS.A00(c0x0BjJ, threadKey2, c70z, ebo.getText().toString());
                                                    }
                                                }
                                            }

                                            private void A01(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs) {
                                                if (this.A03) {
                                                    return;
                                                }
                                                Context context2 = c137236bs.A00;
                                                C271918d c271918d = new C271918d(context2, 68072);
                                                this.A01 = c271918d;
                                                this.A00 = new C271918d(context2, 83266);
                                                EBO ebo = this.A0A;
                                                ThreadKey threadKey2 = this.A06;
                                                C167597sn c167597sn = (C167597sn) c271918d.get();
                                                InterfaceC21900AcK interfaceC21900AcKAW9 = interfaceC1518978u.AW9(AnonymousClass710.class);
                                                Preconditions.checkNotNull(interfaceC21900AcKAW9);
                                                AnonymousClass710 anonymousClass710 = (AnonymousClass710) interfaceC21900AcKAW9;
                                                InterfaceC21900AcK interfaceC21900AcKAW92 = interfaceC1518978u.AW9(AnonymousClass711.class);
                                                Preconditions.checkNotNull(interfaceC21900AcKAW92);
                                                AnonymousClass711 anonymousClass711 = (AnonymousClass711) interfaceC21900AcKAW92;
                                                C60X c60x = (C60X) this.A08.A00;
                                                FbUserSession fbUserSession2 = this.A05;
                                                InterfaceC22242AiM interfaceC22242AiM2 = this.A0C;
                                                C146906tL c146906tL = this.A09;
                                                C24750yX.A0G(c167597sn, 2);
                                                C24750yX.A0G(anonymousClass710, 3);
                                                C24750yX.A0G(anonymousClass711, 4);
                                                C24750yX.A0G(fbUserSession2, 7);
                                                C24750yX.A0G(c146906tL, 10);
                                                AbstractC167617sp.A01(fbUserSession2, threadKey2, anonymousClass711, anonymousClass710, c167597sn, interfaceC1518978u, c137236bs, c146906tL, ebo, c60x, interfaceC22242AiM2);
                                                this.A03 = true;
                                            }

                                            @Override // p000X.InterfaceC164527mK
                                            public /* bridge */ /* synthetic */ Set Aqu() {
                                                HashSet hashSet = this.A02;
                                                if (hashSet != null) {
                                                    return hashSet;
                                                }
                                                HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, AfterTextChangedEvent.class, WriteWithAiOpenDrawerEvent.class, OnAttachFragmentEvent.class, AfterSoftInputClosedEvent.class, WriteWithAiLaunchFlowEvent.class, WriteWithAiPillSelectedEvent.class, TextFieldCollapseEvent.class, WriteWithAiEntryPointEvent.class, ComposerLanguageUpdatedEvent.class, WriteWithAiLoggingEvent.class, UpdateSoftInput.class, BackPressEvent.class, WriteWithAiAppliedEvent.class, WriteWithAiUndoLoggingEvent.class, DrawerExpandStatusChangedEvent.class, ActivateEvent.class, TextInputTouchedEvent.class, C74n.class, WriteWithAiUndoEditEvent.class, TextFieldStateChangedEvent.class});
                                                this.A02 = hashSetA0y;
                                                return hashSetA0y;
                                            }

                                            @Override // p000X.InterfaceC164527mK
                                            public String BKa() {
                                                return "WriteWithAiPlugin";
                                            }

                                            @Override // p000X.InterfaceC164527mK
                                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                                InterfaceC21900AcK interfaceC21900AcKA01;
                                                ComposerEvent updateSoftInputMode;
                                                String str;
                                                AnonymousClass710 anonymousClass710A01;
                                                FbUserSession fbUserSession2;
                                                ThreadKey threadKey2;
                                                Context context2;
                                                Function1 c36887Hew;
                                                if (!(composerEvent instanceof WriteWithAiEntryPointEvent)) {
                                                    if (!(composerEvent instanceof ComposerLanguageUpdatedEvent)) {
                                                        if (composerEvent instanceof WriteWithAiLaunchFlowEvent) {
                                                            A01(interfaceC1518978u, c137236bs);
                                                            InterfaceC90084Ig interfaceC90084Ig2 = this.A0B;
                                                            AnonymousClass804 anonymousClass804 = (AnonymousClass804) this.A00.get();
                                                            AbstractC167617sp.A00(this.A04, this.A05, this.A06, (WriteWithAiLaunchFlowEvent) composerEvent, (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class), anonymousClass804, interfaceC1518978u, c137236bs, this.A0A, interfaceC90084Ig2);
                                                            return;
                                                        }
                                                        if (composerEvent instanceof WriteWithAiOpenDrawerEvent) {
                                                            A01(interfaceC1518978u, c137236bs);
                                                            WriteWithAiOpenDrawerEvent writeWithAiOpenDrawerEvent = (WriteWithAiOpenDrawerEvent) composerEvent;
                                                            AnonymousClass710 anonymousClass710 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                            Object obj = this.A00.get();
                                                            fbUserSession2 = this.A05;
                                                            threadKey2 = this.A06;
                                                            interfaceC1518978u.AWb(C70B.class);
                                                            C146906tL c146906tL = this.A09;
                                                            C24750yX.A0G(writeWithAiOpenDrawerEvent, 0);
                                                            C24750yX.A0G(anonymousClass710, 2);
                                                            C24750yX.A0G(obj, 3);
                                                            C24750yX.A0G(fbUserSession2, 4);
                                                            C24750yX.A0G(c137236bs, 6);
                                                            C24750yX.A0G(c146906tL, 8);
                                                            context2 = c137236bs.A00;
                                                            C23947BRy c23947BRyA0G = ((C143036mS) C273318u.A05(context2, 82658)).A0G(context2, fbUserSession2);
                                                            C6SQ c6sq = (C6SQ) C272118f.A01(68533);
                                                            WriteWithAiEntryPointEvent writeWithAiEntryPointEvent = writeWithAiOpenDrawerEvent.A00;
                                                            C70z c70z = writeWithAiEntryPointEvent.A02;
                                                            C03R c03rA0y = c70z == C70z.A0B ? C18O.A0y(Integer.valueOf(writeWithAiEntryPointEvent.A01), writeWithAiEntryPointEvent.A00) : null;
                                                            c146906tL.A00 = null;
                                                            interfaceC1518978u.Cvj(new AnonymousClass710(c70z, writeWithAiEntryPointEvent.A04, c03rA0y, true, anonymousClass710.A03, anonymousClass710.A09, anonymousClass710.A07, anonymousClass710.A0A, anonymousClass710.A06, anonymousClass710.A05, c23947BRyA0G.A03, false));
                                                            c36887Hew = new HK9(c70z, obj, threadKey2, c6sq.A00.toString(), 8);
                                                        } else {
                                                            if (composerEvent instanceof WriteWithAiLoggingEvent) {
                                                                A01(interfaceC1518978u, c137236bs);
                                                                WriteWithAiLoggingEvent writeWithAiLoggingEvent = (WriteWithAiLoggingEvent) composerEvent;
                                                                AnonymousClass804 anonymousClass8042 = (AnonymousClass804) this.A00.get();
                                                                FbUserSession fbUserSession3 = this.A05;
                                                                ThreadKey threadKey3 = this.A06;
                                                                interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                C24750yX.A0G(c137236bs, 0);
                                                                C24750yX.A0G(writeWithAiLoggingEvent, 1);
                                                                C24750yX.A0G(anonymousClass8042, 2);
                                                                C24750yX.A0G(fbUserSession3, 3);
                                                                anonymousClass8042.A06(c137236bs.A00, fbUserSession3, threadKey3, writeWithAiLoggingEvent.A00, ((C6SQ) C272118f.A01(68533)).A00.toString(), false);
                                                                return;
                                                            }
                                                            if (!(composerEvent instanceof WriteWithAiUndoLoggingEvent)) {
                                                                if (composerEvent instanceof ActivateEvent) {
                                                                    A01(interfaceC1518978u, c137236bs);
                                                                    AbstractC167617sp.A03(this.A05, this.A06, (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class), (AnonymousClass804) this.A00.get(), (ActivateEvent) composerEvent, interfaceC1518978u, c137236bs, this.A07);
                                                                    return;
                                                                }
                                                                if (composerEvent instanceof AfterSoftInputClosedEvent) {
                                                                    A01(interfaceC1518978u, c137236bs);
                                                                    AnonymousClass710 anonymousClass7102 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                    C70B c70b = (C70B) interfaceC1518978u.AWb(C70B.class);
                                                                    C24750yX.A0G(anonymousClass7102, 1);
                                                                    if (!anonymousClass7102.A04 || c70b == null) {
                                                                        return;
                                                                    } else {
                                                                        interfaceC21900AcKA01 = new C70B(c70b.A00, c70b.A01, false, c70b.A03);
                                                                    }
                                                                } else {
                                                                    if (composerEvent instanceof BackPressEvent) {
                                                                        A01(interfaceC1518978u, c137236bs);
                                                                        InterfaceC30135E9v interfaceC30135E9v = this.A07;
                                                                        AnonymousClass710 anonymousClass7103 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                        AnonymousClass804 anonymousClass8043 = (AnonymousClass804) this.A00.get();
                                                                        ThreadKey threadKey4 = this.A06;
                                                                        FbUserSession fbUserSession4 = this.A05;
                                                                        C24750yX.A0G(c137236bs, 0);
                                                                        C24750yX.A0G(anonymousClass7103, 3);
                                                                        C24750yX.A0G(anonymousClass8043, 4);
                                                                        C24750yX.A0G(fbUserSession4, 6);
                                                                        if (anonymousClass7103.A04) {
                                                                            if (anonymousClass7103.A05) {
                                                                                interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass7103, null, 3839, false, false, false, false, false, false, false));
                                                                                if (interfaceC30135E9v != null) {
                                                                                    interfaceC30135E9v.AGj();
                                                                                }
                                                                            } else {
                                                                                AbstractC167617sp.A03(fbUserSession4, threadKey4, anonymousClass7103, anonymousClass8043, null, interfaceC1518978u, c137236bs, interfaceC30135E9v);
                                                                            }
                                                                            AbstractC167517se.A00(c137236bs);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    if (composerEvent instanceof TextInputTouchedEvent) {
                                                                        A01(interfaceC1518978u, c137236bs);
                                                                        AnonymousClass710 anonymousClass7104 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                        InterfaceC30135E9v interfaceC30135E9v2 = this.A07;
                                                                        AnonymousClass804 anonymousClass8044 = (AnonymousClass804) this.A00.get();
                                                                        ThreadKey threadKey5 = this.A06;
                                                                        FbUserSession fbUserSession5 = this.A05;
                                                                        C24750yX.A0G(c137236bs, 0);
                                                                        C24750yX.A0G(anonymousClass7104, 2);
                                                                        C24750yX.A0G(anonymousClass8044, 4);
                                                                        C24750yX.A0G(fbUserSession5, 6);
                                                                        AbstractC167617sp.A03(fbUserSession5, threadKey5, anonymousClass7104, anonymousClass8044, null, interfaceC1518978u, c137236bs, interfaceC30135E9v2);
                                                                        return;
                                                                    }
                                                                    if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                                                                        A01(interfaceC1518978u, c137236bs);
                                                                        AnonymousClass710 anonymousClass7105 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                        DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                                                                        boolean z4 = this.A0E;
                                                                        C24750yX.A0G(c137236bs, 0);
                                                                        C24750yX.A0G(anonymousClass7105, 2);
                                                                        C24750yX.A0G(drawerExpandStatusChangedEvent, 3);
                                                                        if (!anonymousClass7105.A04) {
                                                                            return;
                                                                        }
                                                                        boolean z5 = anonymousClass7105.A05;
                                                                        boolean z6 = drawerExpandStatusChangedEvent.isExpanded;
                                                                        if (z5 == z6) {
                                                                            return;
                                                                        }
                                                                        if (z6) {
                                                                            C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                                                                            if (c70b2 != null) {
                                                                                interfaceC1518978u.Cvj(new C70B(c70b2.A00, c70b2.A01, true, c70b2.A03));
                                                                            }
                                                                            anonymousClass710A01 = AnonymousClass710.A01(anonymousClass7105, null, 3839, false, false, false, false, false, true, false);
                                                                        } else {
                                                                            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                                                                            anonymousClass710A01 = AnonymousClass710.A01(anonymousClass7105, null, 3839, false, false, false, false, false, false, false);
                                                                        }
                                                                        interfaceC1518978u.Cvj(anonymousClass710A01);
                                                                        if (z4) {
                                                                            return;
                                                                        } else {
                                                                            updateSoftInputMode = new UpdateSoftInputMode(drawerExpandStatusChangedEvent.isExpanded ? 48 : 16);
                                                                        }
                                                                    } else {
                                                                        if (composerEvent instanceof OnAttachFragmentEvent) {
                                                                            A01(interfaceC1518978u, c137236bs);
                                                                            EBO ebo = this.A0A;
                                                                            OnAttachFragmentEvent onAttachFragmentEvent = (OnAttachFragmentEvent) composerEvent;
                                                                            C24750yX.A0G(c137236bs, 0);
                                                                            C24750yX.A0G(onAttachFragmentEvent, 4);
                                                                            Fragment fragment2 = onAttachFragmentEvent.A00;
                                                                            if (fragment2 instanceof WriteWithAiDialogFragment) {
                                                                                C207889tm c207889tm = new C207889tm(ebo);
                                                                                ((WriteWithAiDialogFragment) fragment2).A04 = c207889tm;
                                                                                c207889tm.A00 = new C187108rC(c137236bs, 29);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                        if (composerEvent instanceof C74n) {
                                                                            A01(interfaceC1518978u, c137236bs);
                                                                            AbstractC167617sp.A06((AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class), interfaceC1518978u, c137236bs);
                                                                            return;
                                                                        }
                                                                        if (composerEvent instanceof DataSourceComposerEvent) {
                                                                            Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                                                            if (obj2 instanceof C60X) {
                                                                                A01(interfaceC1518978u, c137236bs);
                                                                                C60X c60x = (C60X) obj2;
                                                                                C146906tL c146906tL2 = this.A08;
                                                                                AnonymousClass710 anonymousClass7106 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                                EBO ebo2 = this.A0A;
                                                                                ThreadKey threadKey6 = this.A06;
                                                                                C167597sn c167597sn = (C167597sn) this.A01.get();
                                                                                FbUserSession fbUserSession6 = this.A05;
                                                                                InterfaceC22242AiM interfaceC22242AiM2 = this.A0C;
                                                                                C146906tL c146906tL3 = this.A09;
                                                                                C24750yX.A0G(c60x, 0);
                                                                                C24750yX.A0G(c146906tL2, 1);
                                                                                C24750yX.A0G(anonymousClass7106, 2);
                                                                                C24750yX.A0G(c167597sn, 6);
                                                                                C24750yX.A0G(fbUserSession6, 7);
                                                                                C24750yX.A0G(c137236bs, 8);
                                                                                C24750yX.A0G(c146906tL3, 10);
                                                                                c146906tL2.A00 = c60x;
                                                                                AbstractC167617sp.A02(fbUserSession6, threadKey6, (AnonymousClass711) interfaceC1518978u.AW9(AnonymousClass711.class), anonymousClass7106, c167597sn, interfaceC1518978u, c137236bs, c146906tL3, ebo2, c60x, interfaceC22242AiM2);
                                                                                return;
                                                                            }
                                                                        }
                                                                        if (!(composerEvent instanceof AfterTextChangedEvent)) {
                                                                            if (composerEvent instanceof WriteWithAiUndoEditEvent) {
                                                                                A01(interfaceC1518978u, c137236bs);
                                                                                EBO ebo3 = this.A0A;
                                                                                AnonymousClass710 anonymousClass7107 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                                C146906tL c146906tL4 = this.A09;
                                                                                C24750yX.A0G(anonymousClass7107, 1);
                                                                                C24750yX.A0G(c146906tL4, 3);
                                                                                C7YB c7yb = (C7YB) c146906tL4.A00;
                                                                                if (c7yb == null || (str = c7yb.A01) == null) {
                                                                                    str = "";
                                                                                }
                                                                                ebo3.D5M(str);
                                                                                c146906tL4.A00 = null;
                                                                                interfaceC21900AcKA01 = AnonymousClass710.A01(anonymousClass7107, null, 2039, false, false, false, false, false, false, false);
                                                                            } else {
                                                                                if (composerEvent instanceof WriteWithAiAppliedEvent) {
                                                                                    A01(interfaceC1518978u, c137236bs);
                                                                                    WriteWithAiAppliedEvent writeWithAiAppliedEvent = (WriteWithAiAppliedEvent) composerEvent;
                                                                                    FbUserSession fbUserSession7 = this.A05;
                                                                                    ThreadKey threadKey7 = this.A06;
                                                                                    InterfaceC22242AiM interfaceC22242AiM3 = this.A0C;
                                                                                    EBO ebo4 = this.A0A;
                                                                                    Object obj3 = this.A01.get();
                                                                                    C1509270l c1509270l = (C1509270l) interfaceC1518978u.AW9(C1509270l.class);
                                                                                    AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                                                                                    AnonymousClass710 anonymousClass7108 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                                    C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
                                                                                    C146906tL c146906tL5 = this.A09;
                                                                                    C24750yX.A0G(writeWithAiAppliedEvent, 0);
                                                                                    C24750yX.A0G(c137236bs, 1);
                                                                                    C24750yX.A0G(fbUserSession7, 2);
                                                                                    C24750yX.A0G(obj3, 6);
                                                                                    C24750yX.A0G(c1509270l, 7);
                                                                                    C24750yX.A0G(anonymousClass705, 8);
                                                                                    C24750yX.A0G(anonymousClass7108, 9);
                                                                                    C24750yX.A0G(c147186tn, 10);
                                                                                    C24750yX.A0G(c146906tL5, 12);
                                                                                    String str2 = writeWithAiAppliedEvent.A01;
                                                                                    if (str2 == null) {
                                                                                        str2 = "";
                                                                                    }
                                                                                    C70z c70z2 = writeWithAiAppliedEvent.A00;
                                                                                    C7YB c7yb2 = new C7YB();
                                                                                    c7yb2.A01 = str2;
                                                                                    c7yb2.A00 = c70z2;
                                                                                    c146906tL5.A00 = c7yb2;
                                                                                    interfaceC1518978u.Cvj(AnonymousClass710.A01(anonymousClass7108, null, 2007, false, false, true, false, false, false, writeWithAiAppliedEvent.A02));
                                                                                    AbstractC167617sp.A05(fbUserSession7, threadKey7, (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class), c137236bs, c1509270l, ebo4, c147186tn, interfaceC22242AiM3, anonymousClass705.A05);
                                                                                    return;
                                                                                }
                                                                                if (composerEvent instanceof TextFieldCollapseEvent) {
                                                                                    A01(interfaceC1518978u, c137236bs);
                                                                                    AnonymousClass710 anonymousClass7109 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                                    C24750yX.A0G(anonymousClass7109, 0);
                                                                                    ((C167637sr) AbstractC167617sp.A00.A00.get()).A00();
                                                                                    interfaceC21900AcKA01 = AnonymousClass710.A01(anonymousClass7109, null, 4047, false, false, false, false, false, false, false);
                                                                                } else if (composerEvent instanceof UpdateSoftInput) {
                                                                                    A01(interfaceC1518978u, c137236bs);
                                                                                    AnonymousClass710 anonymousClass71010 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                                    UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
                                                                                    C24750yX.A0G(c137236bs, 0);
                                                                                    C24750yX.A0G(anonymousClass71010, 1);
                                                                                    C24750yX.A0G(updateSoftInput, 3);
                                                                                    if (!updateSoftInput.A01) {
                                                                                        C167637sr c167637sr = (C167637sr) AbstractC167617sp.A00.A00.get();
                                                                                        if (c167637sr.A00 != null) {
                                                                                            c167637sr.A00();
                                                                                        }
                                                                                        interfaceC21900AcKA01 = AnonymousClass710.A01(anonymousClass71010, null, 4063, false, false, false, false, false, false, false);
                                                                                    } else if (!anonymousClass71010.A0A) {
                                                                                        return;
                                                                                    } else {
                                                                                        updateSoftInputMode = TextFieldExpandEvent.A00;
                                                                                    }
                                                                                } else {
                                                                                    if (!(composerEvent instanceof WriteWithAiPillSelectedEvent)) {
                                                                                        if (composerEvent instanceof TextFieldStateChangedEvent) {
                                                                                            A01(interfaceC1518978u, c137236bs);
                                                                                            FbUserSession fbUserSession8 = this.A05;
                                                                                            ThreadKey threadKey8 = this.A06;
                                                                                            InterfaceC22242AiM interfaceC22242AiM4 = this.A0C;
                                                                                            AbstractC167617sp.A04(fbUserSession8, threadKey8, (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class), (C167597sn) this.A01.get(), c137236bs, (C1509270l) interfaceC1518978u.AW9(C1509270l.class), (TextFieldStateChangedEvent) composerEvent, this.A0A, (C147186tn) interfaceC1518978u.AW9(C147186tn.class), interfaceC22242AiM4);
                                                                                            return;
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    A01(interfaceC1518978u, c137236bs);
                                                                                    LifecycleOwner lifecycleOwner = this.A04;
                                                                                    ThreadKey threadKey9 = this.A06;
                                                                                    InterfaceC90084Ig interfaceC90084Ig3 = this.A0B;
                                                                                    FbUserSession fbUserSession9 = this.A05;
                                                                                    AnonymousClass804 anonymousClass8045 = (AnonymousClass804) this.A00.get();
                                                                                    EBO ebo5 = this.A0A;
                                                                                    AnonymousClass710 anonymousClass71011 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                                                    WriteWithAiPillSelectedEvent writeWithAiPillSelectedEvent = (WriteWithAiPillSelectedEvent) composerEvent;
                                                                                    C24750yX.A0G(c137236bs, 0);
                                                                                    C24750yX.A0G(lifecycleOwner, 1);
                                                                                    C24750yX.A0G(fbUserSession9, 4);
                                                                                    C24750yX.A0G(anonymousClass8045, 5);
                                                                                    C24750yX.A0G(anonymousClass71011, 7);
                                                                                    C24750yX.A0G(writeWithAiPillSelectedEvent, 9);
                                                                                    C6SQ c6sq2 = (C6SQ) C272118f.A01(68533);
                                                                                    C70z c70z3 = C70z.A07;
                                                                                    EAW eaw = writeWithAiPillSelectedEvent.A00;
                                                                                    String strB7y = eaw.B7y();
                                                                                    String string = c6sq2.A00.toString();
                                                                                    Context context3 = c137236bs.A00;
                                                                                    anonymousClass8045.A05(context3, fbUserSession9, threadKey9, c70z3, strB7y, string, 24);
                                                                                    if (eaw != COD.A09) {
                                                                                        A00(context3, lifecycleOwner, fbUserSession9, threadKey9, anonymousClass71011, c70z3, eaw, interfaceC1518978u, ebo5, interfaceC90084Ig3, c137236bs);
                                                                                        return;
                                                                                    } else {
                                                                                        ebo5.D5M(anonymousClass71011.A01);
                                                                                        interfaceC21900AcKA01 = AnonymousClass710.A01(anonymousClass71011, null, 4087, false, false, false, false, false, false, false);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                interfaceC1518978u.Cvj(interfaceC21900AcKA01);
                                                                return;
                                                            }
                                                            A01(interfaceC1518978u, c137236bs);
                                                            WriteWithAiUndoLoggingEvent writeWithAiUndoLoggingEvent = (WriteWithAiUndoLoggingEvent) composerEvent;
                                                            Object obj4 = this.A00.get();
                                                            fbUserSession2 = this.A05;
                                                            threadKey2 = this.A06;
                                                            C146906tL c146906tL6 = this.A09;
                                                            C24750yX.A0G(c137236bs, 0);
                                                            C24750yX.A0G(writeWithAiUndoLoggingEvent, 1);
                                                            C24750yX.A0G(obj4, 2);
                                                            C24750yX.A0G(fbUserSession2, 3);
                                                            C24750yX.A0G(c146906tL6, 5);
                                                            C6SQ c6sq3 = (C6SQ) C272118f.A01(68533);
                                                            C7YB c7yb3 = (C7YB) c146906tL6.A00;
                                                            C70z c70z4 = c7yb3 != null ? c7yb3.A00 : null;
                                                            boolean z7 = writeWithAiUndoLoggingEvent.A00;
                                                            context2 = c137236bs.A00;
                                                            c36887Hew = new C36887Hew(obj4, fbUserSession2, c70z4 != null ? AnonymousClass804.A00(c70z4) : null, threadKey2, c6sq3.A00.toString(), 0, z7);
                                                        }
                                                        AnonymousClass804.A03(context2, fbUserSession2, threadKey2, c36887Hew);
                                                        return;
                                                    }
                                                    A01(interfaceC1518978u, c137236bs);
                                                    EBO ebo6 = this.A0A;
                                                    ThreadKey threadKey10 = this.A06;
                                                    C167597sn c167597sn2 = (C167597sn) this.A01.get();
                                                    AnonymousClass710 anonymousClass71012 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
                                                    AnonymousClass711 anonymousClass711 = (AnonymousClass711) interfaceC1518978u.AW9(AnonymousClass711.class);
                                                    C60X c60x2 = (C60X) this.A08.A00;
                                                    FbUserSession fbUserSession10 = this.A05;
                                                    InterfaceC22242AiM interfaceC22242AiM5 = this.A0C;
                                                    C146906tL c146906tL7 = this.A09;
                                                    C24750yX.A0G(c167597sn2, 2);
                                                    C24750yX.A0G(anonymousClass71012, 3);
                                                    C24750yX.A0G(anonymousClass711, 4);
                                                    C24750yX.A0G(fbUserSession10, 7);
                                                    C24750yX.A0G(c137236bs, 8);
                                                    C24750yX.A0G(c146906tL7, 10);
                                                    AbstractC167617sp.A01(fbUserSession10, threadKey10, anonymousClass711, anonymousClass71012, c167597sn2, interfaceC1518978u, c137236bs, c146906tL7, ebo6, c60x2, interfaceC22242AiM5);
                                                    return;
                                                }
                                                A01(interfaceC1518978u, c137236bs);
                                                InterfaceC90084Ig interfaceC90084Ig4 = this.A0B;
                                                WriteWithAiEntryPointEvent writeWithAiEntryPointEvent2 = (WriteWithAiEntryPointEvent) composerEvent;
                                                AnonymousClass804 anonymousClass8046 = (AnonymousClass804) this.A00.get();
                                                FbUserSession fbUserSession11 = this.A05;
                                                ThreadKey threadKey11 = this.A06;
                                                interfaceC1518978u.AW9(AnonymousClass710.class);
                                                LifecycleOwner lifecycleOwner2 = this.A04;
                                                C24750yX.A0G(c137236bs, 0);
                                                C24750yX.A0G(writeWithAiEntryPointEvent2, 2);
                                                C24750yX.A0G(anonymousClass8046, 3);
                                                C24750yX.A0G(fbUserSession11, 4);
                                                C24750yX.A0G(lifecycleOwner2, 10);
                                                Context context4 = c137236bs.A00;
                                                C273418w c273418wA013 = C273318u.A01(context4, 82658);
                                                C6SQ c6sq4 = (C6SQ) C272118f.A01(68533);
                                                boolean z8 = writeWithAiEntryPointEvent2.A05;
                                                C70z c70z5 = writeWithAiEntryPointEvent2.A02;
                                                anonymousClass8046.A06(context4, fbUserSession11, threadKey11, c70z5, c6sq4.A00.toString(), z8);
                                                if (c70z5 != C70z.A0A) {
                                                    C0X0 c0x0BjJ = interfaceC90084Ig4.BjJ();
                                                    if (c0x0BjJ != null) {
                                                        ((C143036mS) C273418w.A0D(c273418wA013)).A0K(context4, c0x0BjJ, AnonymousClass804.A00(c70z5), fbUserSession11, EnumC25928CKa.A0P, threadKey11, new C22398Aky(35, c137236bs, writeWithAiEntryPointEvent2), new C29974E3p(8, writeWithAiEntryPointEvent2, c137236bs));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                updateSoftInputMode = new WriteWithAiLaunchFlowEvent(writeWithAiEntryPointEvent2, true, false);
                                                AbstractC167517se.A02(c137236bs, updateSoftInputMode);
                                            }

                                            @Override // p000X.InterfaceC164527mK
                                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                                if (z4) {
                                                    return;
                                                }
                                                A01(interfaceC1518978u, c137236bs);
                                            }
                                        };
                                    } else {
                                        Preconditions.checkNotNull(boolValueOf);
                                    }
                                } else {
                                    Preconditions.checkNotNull(num);
                                }
                            } else {
                                Preconditions.checkNotNull(interfaceC90084Ig);
                            }
                        } else {
                            interfaceC164527mK2 = null;
                        }
                        if (C18N.A1X(C1CO.A09(c0m4), 36322976513740404L)) {
                            Preconditions.checkNotNull(fbUserSession);
                            C146356sR c146356sR3 = this.A0o;
                            Preconditions.checkNotNull(c146356sR3);
                            dzm = new DZM(fbUserSession, c146356sR3);
                        } else {
                            dzm = null;
                        }
                        if (A0D().A0y(context, threadKey)) {
                            InterfaceC164227ln interfaceC164227lnA0F = A0F();
                            Fragment fragment2 = this.A03;
                            C149436xi c149436xi = new C149436xi(this);
                            ?? r12 = this.A0o;
                            num = r12;
                            if (r12 != 0) {
                                c149446xj = new C149446xj(fragment2, fbUserSession, threadKey, interfaceC164227lnA0F, r12, c149436xi);
                            }
                            Preconditions.checkNotNull(num);
                        } else {
                            c149446xj = null;
                        }
                        System.arraycopy(new InterfaceC164527mK[]{interfaceC164527mK18, interfaceC164527mK19, interfaceC164527mK20, interfaceC164527mK21, interfaceC164527mK22, interfaceC164527mK23, interfaceC164527mK24, c6x8, c6x9, interfaceC164527mK25, dzf, interfaceC164527mK26, interfaceC164527mK, interfaceC164527mK27, interfaceC164527mK28, dYl, interfaceC164527mK29, interfaceC164527mK30, interfaceC164527mK31, interfaceC164527mK32, interfaceC164527mK33, interfaceC164527mK34, interfaceC164527mK35, aJs, interfaceC164527mK2, dzm, c149446xj}, 0, interfaceC164527mKArr, 27, 27);
                        A0D();
                        if (C18N.A1X(C1CO.A08(), 36321052382872764L)) {
                            final int iAwF = ((MigComposerColorTheme) this.A15.getValue()).A03.AwF();
                            Integer numValueOf2 = Integer.valueOf(iAwF);
                            num = numValueOf2;
                            if (numValueOf2 != null) {
                                interfaceC164527mK3 = new InterfaceC164527mK(context, iAwF) { // from class: X.6xk
                                    public HashSet A00;
                                    public boolean A01;
                                    public final int A02;
                                    public final Context A03;

                                    {
                                        Integer numValueOf3 = Integer.valueOf(iAwF);
                                        if (numValueOf3 == null) {
                                            Preconditions.checkNotNull(numValueOf3);
                                            throw C0RU.createAndThrow();
                                        }
                                        this.A02 = numValueOf3.intValue();
                                        this.A03 = context;
                                        this.A00 = null;
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public /* bridge */ /* synthetic */ Set Aqu() {
                                        HashSet hashSet = this.A00;
                                        if (hashSet != null) {
                                            return hashSet;
                                        }
                                        HashSet hashSet2 = new HashSet(Arrays.asList(ImagineUpsellComposerEvent.class));
                                        this.A00 = hashSet2;
                                        return hashSet2;
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public String BKa() {
                                        return "ImagineUpsellComposerPlugin";
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                        if (composerEvent instanceof ImagineUpsellComposerEvent) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            Context context2 = this.A03;
                                            int i2 = this.A02;
                                            boolean zA0U = C24750yX.A0U(c137236bs, context2);
                                            EnumC134246Ry enumC134246Ry = EnumC134246Ry.A04;
                                            String strA0t = C18N.A0t(context2, AnonymousClass001.A01(AbstractC12100Xa.A0U(enumC134246Ry.searchStrings)));
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                            String strA0Z = AbstractC10760Rg.A0Z("@Meta AI ", strA0t);
                                            C5WC c5wc = new C5WC(enumC134246Ry, Integer.valueOf(zA0U ? 1 : 0), i2);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strA0Z);
                                            spannableStringBuilder2.setSpan(c5wc, zA0U ? 1 : 0, strA0Z.length(), 33);
                                            spannableStringBuilder.append((CharSequence) spannableStringBuilder2).append(" ");
                                            AbstractC167517se.A02(c137236bs, C7VS.A00(spannableStringBuilder));
                                            AbstractC167517se.A02(c137236bs, ActivateText.A04);
                                            AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                                        }
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                        if (z4 || this.A01) {
                                            return;
                                        }
                                        this.A01 = true;
                                    }
                                };
                            }
                            Preconditions.checkNotNull(num);
                        } else {
                            interfaceC164527mK3 = null;
                        }
                        C34781ei c34781eiA0D = A0D();
                        Fragment fragment3 = this.A03;
                        if (c34781eiA0D.A0z(fragment3.getContext(), threadKey)) {
                            C0X0 childFragmentManager = fragment3.mHost != null ? fragment3.mChildFragmentManager : fragment3.getChildFragmentManager();
                            if (childFragmentManager != null) {
                                final C113775Vj c113775VjA0K2 = A0K();
                                if (c113775VjA0K2 != null) {
                                    final C146796tA c146796tAA0I = A0I();
                                    final int iCsH = A0Z().A03.CsH(C0RG.A0a);
                                    Integer numValueOf3 = Integer.valueOf(iCsH);
                                    num = numValueOf3;
                                    if (numValueOf3 != null) {
                                        final C146356sR c146356sR4 = this.A0o;
                                        if (c146356sR4 != null) {
                                            Integer numValueOf4 = Integer.valueOf(zA19 ? 13 : 1);
                                            num = numValueOf4;
                                            if (numValueOf4 != null) {
                                                final int iIntValue = numValueOf4.intValue();
                                                final C0X0 c0x0 = childFragmentManager;
                                                interfaceC164527mK4 = new InterfaceC164527mK(c0x0, fbUserSession, threadKey, c146796tAA0I, c113775VjA0K2, c146356sR4, iCsH, iIntValue) { // from class: X.84x
                                                    public HashSet A00;
                                                    public boolean A01;
                                                    public final int A02;
                                                    public final int A03;
                                                    public final C0X0 A04;
                                                    public final FbUserSession A05;
                                                    public final ThreadKey A06;
                                                    public final C146796tA A07;
                                                    public final C113775Vj A08;
                                                    public final EBO A09;

                                                    {
                                                        this.A06 = threadKey;
                                                        Integer numValueOf5 = Integer.valueOf(iIntValue);
                                                        if (numValueOf5 != null) {
                                                            this.A03 = numValueOf5.intValue();
                                                            this.A04 = c0x0;
                                                            this.A07 = c146796tAA0I;
                                                            this.A08 = c113775VjA0K2;
                                                            this.A09 = c146356sR4;
                                                            this.A05 = fbUserSession;
                                                            numValueOf5 = Integer.valueOf(iCsH);
                                                            if (numValueOf5 != null) {
                                                                this.A02 = numValueOf5.intValue();
                                                                this.A00 = null;
                                                                return;
                                                            }
                                                        }
                                                        Preconditions.checkNotNull(numValueOf5);
                                                        throw C0RU.createAndThrow();
                                                    }

                                                    @Override // p000X.InterfaceC164527mK
                                                    public /* bridge */ /* synthetic */ Set Aqu() {
                                                        HashSet hashSet = this.A00;
                                                        if (hashSet != null) {
                                                            return hashSet;
                                                        }
                                                        HashSet hashSet2 = new HashSet(Arrays.asList(MetaAIPromptSheetComposerMenuImpressionEvent.class, ActivateMetaAIPromptSheetEvent.class, MetaAiAutoSendPromptSheetEvent.class));
                                                        this.A00 = hashSet2;
                                                        return hashSet2;
                                                    }

                                                    @Override // p000X.InterfaceC164527mK
                                                    public String BKa() {
                                                        return "MetaAIPromptSheetPlugin";
                                                    }

                                                    @Override // p000X.InterfaceC164527mK
                                                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                                        if (!(composerEvent instanceof ActivateMetaAIPromptSheetEvent)) {
                                                            if (composerEvent instanceof MetaAIPromptSheetComposerMenuImpressionEvent) {
                                                                if (!this.A01) {
                                                                    this.A01 = true;
                                                                }
                                                                ThreadKey threadKey2 = this.A06;
                                                                C24750yX.A0I(threadKey2, this.A05);
                                                                ((C2J8) C273418w.A0D(AbstractC204509nC.A00)).A0o(threadKey2);
                                                                return;
                                                            }
                                                            if (composerEvent instanceof MetaAiAutoSendPromptSheetEvent) {
                                                                if (!this.A01) {
                                                                    this.A01 = true;
                                                                }
                                                                MetaAiAutoSendPromptSheetEvent metaAiAutoSendPromptSheetEvent = (MetaAiAutoSendPromptSheetEvent) composerEvent;
                                                                int i2 = this.A02;
                                                                C113775Vj c113775Vj = this.A08;
                                                                int i3 = this.A03;
                                                                C24750yX.A0G(c137236bs, 0);
                                                                C18O.A1M(metaAiAutoSendPromptSheetEvent, 1, c113775Vj);
                                                                String strA0j = AbstractC93744aC.A0j();
                                                                String strA01 = AbstractC182408iA.A01(c137236bs.A00);
                                                                if (strA01 != null) {
                                                                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC10760Rg.A0b(strA01, metaAiAutoSendPromptSheetEvent.A00, ' '));
                                                                    spannableStringBuilderA0A.setSpan(new C5WC(EnumC134246Ry.A03, Integer.valueOf(Integer.parseInt(ConstantsKt.CAMERA_ID_FRONT)), i2), 0, strA01.length(), 33);
                                                                    C113905Vz c113905Vz = new C113905Vz();
                                                                    c113905Vz.A0A = strA0j;
                                                                    c113905Vz.A09 = c113775Vj.A01(i3);
                                                                    c113905Vz.A02 = spannableStringBuilderA0A;
                                                                    AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c113905Vz, C5QV.A0q.toString(), "meta_ai_prompt_sheet"));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (!this.A01) {
                                                            this.A01 = true;
                                                        }
                                                        C0X0 c0x02 = this.A04;
                                                        FbUserSession fbUserSession2 = this.A05;
                                                        ThreadKey threadKey3 = this.A06;
                                                        int i4 = this.A02;
                                                        C146796tA c146796tA = this.A07;
                                                        EBO ebo = this.A09;
                                                        InterfaceC21900AcK interfaceC21900AcKA00 = InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass715.class);
                                                        C24750yX.A0G(c137236bs, 0);
                                                        AbstractC93764aE.A0j(1, c0x02, fbUserSession2, threadKey3);
                                                        C18O.A1P(ebo, 6, interfaceC21900AcKA00);
                                                        Context context2 = c137236bs.A00;
                                                        C273418w c273418wA013 = C273318u.A01(context2, 82658);
                                                        C273418w c273418wA008 = C273318u.A00(67858);
                                                        if (c0x02.A0B) {
                                                            return;
                                                        }
                                                        Activity activity = c0x02.A05.A00;
                                                        if (activity == null || !activity.isFinishing()) {
                                                            Activity activity2 = c0x02.A05.A00;
                                                            if (activity2 == null || !activity2.isDestroyed()) {
                                                                ((C2J8) C273418w.A0D(AbstractC204509nC.A00)).A0n(threadKey3);
                                                                C273418w.A0G(c273418wA008);
                                                                C209739yU.A00(threadKey3, "tap_composer_overflow_meta_ai");
                                                                ((C143036mS) C273418w.A0D(c273418wA013)).A0M(context2, c0x02, C2ON.A0K, threadKey3, new C29126DnZ(c137236bs, fbUserSession2, threadKey3, c146796tA, ebo, interfaceC21900AcKA00, i4, 0), new C29126DnZ(c137236bs, fbUserSession2, threadKey3, c146796tA, ebo, interfaceC21900AcKA00, i4, 1));
                                                            }
                                                        }
                                                    }

                                                    @Override // p000X.InterfaceC164527mK
                                                    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                                        if (z4 || this.A01) {
                                                            return;
                                                        }
                                                        this.A01 = true;
                                                    }
                                                };
                                            }
                                            Preconditions.checkNotNull(num);
                                        } else {
                                            Preconditions.checkNotNull(c146356sR4);
                                        }
                                    }
                                } else {
                                    Preconditions.checkNotNull(c113775VjA0K2);
                                }
                            } else {
                                Preconditions.checkNotNull(childFragmentManager);
                            }
                        } else {
                            interfaceC164527mK4 = null;
                        }
                        final C149466xl c149466xl = new C149466xl(c147216tr);
                        InterfaceC164527mK interfaceC164527mK36 = new InterfaceC164527mK(c149466xl) { // from class: X.6xm
                            public HashSet A00 = null;
                            public boolean A01;
                            public final C149466xl A02;

                            {
                                this.A02 = c149466xl;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(AiFeedbackLaunchBottomSheetEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "AiBotFeedbackPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof AiFeedbackLaunchBottomSheetEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    AiFeedbackLaunchBottomSheetEvent aiFeedbackLaunchBottomSheetEvent = (AiFeedbackLaunchBottomSheetEvent) composerEvent;
                                    C149466xl c149466xl2 = this.A02;
                                    C24750yX.A0I(aiFeedbackLaunchBottomSheetEvent, c149466xl2);
                                    C147216tr c147216tr2 = c149466xl2.A00;
                                    C155847Qw c155847Qw = aiFeedbackLaunchBottomSheetEvent.A00;
                                    c147216tr2.A00(c155847Qw.A00, c155847Qw.A01, c155847Qw.A02);
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                if (z4 || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                        InterfaceC164527mK interfaceC164527mK37 = (InterfaceC164527mK) C29973E3o.A00(this, 40).invoke(new C149486xn());
                        boolean zA1J = threadKey.A1J();
                        InterfaceC164527mK interfaceC164527mK38 = (InterfaceC164527mK) (zA1J ? C29973E3o.A00(this, 41).invoke(new C27308CsO()) : null);
                        InterfaceC164527mK interfaceC164527mK39 = (InterfaceC164527mK) (zA1J ? C29973E3o.A00(this, 42).invoke(new C26975Cmd()) : null);
                        if (zA1J) {
                            aJe = new AJe();
                            aJe.A00 = null;
                        } else {
                            aJe = null;
                        }
                        System.arraycopy(new InterfaceC164527mK[]{interfaceC164527mK3, interfaceC164527mK4, interfaceC164527mK36, interfaceC164527mK37, interfaceC164527mK38, interfaceC164527mK39, aJe, (InterfaceC164527mK) (threadKey.A17() ? C29973E3o.A00(this, 43).invoke(new C26801Cjm()) : null)}, 0, interfaceC164527mKArr, 54, 8);
                        c146856tG.A00(interfaceC164527mKArr);
                        return;
                    }
                    throw C0RU.createAndThrow();
                }
                composerFocusOnLoad = null;
                z = false;
                C146606sq c146606sq2 = (C146606sq) C273418w.A0D(this.A0H);
                if (zA15) {
                }
                C147216tr c147216tr2 = new C147216tr(fbUserSession, context);
                C113775Vj c113775VjA002 = C147226ts.A00(A0L());
                onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) heterogeneousMap.A00(OnThreadOpenLoadPreviewParamsMetadata.A01);
                if (onThreadOpenLoadPreviewParamsMetadata != null) {
                }
                boolean zA132 = threadKey.A13();
                InterfaceC164527mK[] interfaceC164527mKArr2 = new InterfaceC164527mK[62];
                if (z) {
                }
                InterfaceC164527mK interfaceC164527mK52 = (InterfaceC164527mK) new DxQ(1, this, c113775VjA002, c0k4A07, zA132, z).invoke(new C147236tu());
                InterfaceC164527mK interfaceC164527mK62 = (InterfaceC164527mK) C29973E3o.A00(this, 34).invoke(new C147306u1());
                C147336u4 c147336u42 = new C147336u4();
                c147336u42.A00 = null;
                InterfaceC164527mK interfaceC164527mK72 = (InterfaceC164527mK) C22660ApM.A00(c113775VjA002, this, 37).invoke(new C147346u5());
                C147426uD c147426uD2 = new C147426uD();
                c147426uD2.A00 = null;
                if (A0E() == null) {
                    InterfaceC164527mK interfaceC164527mK82 = (InterfaceC164527mK) ((A0E() == null || !C18N.A1X(C1CO.A08(), 36326279338810388L)) ? C29979E3u.A00(c147136ti, dzw, this, c113775VjA002, 43).invoke(new C147446uF()) : null);
                    InterfaceC164527mK interfaceC164527mK92 = (InterfaceC164527mK) new C29747Dxg(0, c273418wA00, c273418wA006, this, c273418wA012, c147156tk, c0k4A003, c0k4A073, bundleA0G, c113775VjA002, c273418wA02).invoke(new C147476uI());
                    InterfaceC164527mK interfaceC164527mK102 = (InterfaceC164527mK) (!A07(this) ? C29973E3o.A00(this, 44).invoke(new C147766um()) : null);
                    InterfaceC164527mK interfaceC164527mK112 = (InterfaceC164527mK) new C22549AnT(c273418wA003, c273418wA00, this, 40).invoke(new C147786uo());
                    C147996vA c147996vAA002 = ((C147856uv) this.A0y.getValue()).A00();
                    InterfaceC164527mK interfaceC164527mK122 = (InterfaceC164527mK) C22660ApM.A00(c0k4A002, c273418wA004, 38).invoke(new C148006vB());
                    InterfaceC164527mK interfaceC164527mK132 = (InterfaceC164527mK) C29973E3o.A00(c0k4A00, 24).invoke(new C148106vL());
                    InterfaceC164527mK interfaceC164527mK142 = (InterfaceC164527mK) (!zA15 ? C29973E3o.A00(this, 25).invoke(new C148156vW()) : null);
                    final Set setA072 = AbstractC23750vr.A07(ActivateStickers.class, ActivateGalleryEvent.class, ActivateCameraEvent.class, ZeroAwareComposerActivateGifEvent.class, ActivateEmoji.class);
                    InterfaceC164527mK interfaceC164527mK152 = new InterfaceC164527mK(setA072) { // from class: X.6vb
                        public C0M4 A00;
                        public boolean A02;
                        public final Set A04;
                        public final C146906tL A03 = new C146906tL();
                        public HashSet A01 = null;

                        {
                            this.A04 = setA072;
                        }

                        @NeverInline
                        public static AnonymousClass806 A00(C137236bs c137236bs, C148186vb c148186vb) {
                            c148186vb.A01(c137236bs);
                            AnonymousClass806 anonymousClass806 = (AnonymousClass806) c148186vb.A00.get();
                            C24750yX.A0G(anonymousClass806, 0);
                            return anonymousClass806;
                        }

                        private void A01(C137236bs c137236bs) {
                            if (this.A02) {
                                return;
                            }
                            this.A00 = new C271918d(c137236bs.A00, 67096);
                            this.A02 = true;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A01;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(HotLikeSendEvent.class, StickerClickEvent.class, HotLikeStartComposerEvent.class, TextTabSelectedEvent.class, RequestCancelRecording.class, HotLikeTimeout.class, RecordingTimeOut.class, HotLikeSendComposerEvent.class, AiVoicePlaySoundEvent.class, SendMessageEvent.class, ActivateEvent.class, com.facebook.xapp.messaging.composer.stickersearch.event.StickerClickEvent.class, C74n.class, HotLikeCancelComposerEvent.class));
                            this.A01 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "SoundPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            AnonymousClass806 anonymousClass806A00;
                            AnonymousClass807 anonymousClass807;
                            AnonymousClass807 anonymousClass8072;
                            if ((composerEvent instanceof com.facebook.xapp.messaging.composer.stickersearch.event.StickerClickEvent) || (composerEvent instanceof StickerClickEvent)) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A0G;
                            } else if (composerEvent instanceof RequestCancelRecording) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A04;
                            } else if (composerEvent instanceof RecordingTimeOut) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A0J;
                            } else if (composerEvent instanceof C74n) {
                                A01(c137236bs);
                                anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                C24750yX.A0G(anonymousClass806A00, 0);
                                anonymousClass807 = AnonymousClass807.A0H;
                            } else if (composerEvent instanceof HotLikeTimeout) {
                                anonymousClass806A00 = A00(c137236bs, this);
                                anonymousClass807 = AnonymousClass807.A0D;
                            } else if (composerEvent instanceof SendMessageEvent) {
                                A01(c137236bs);
                                SendMessageEvent sendMessageEvent = (SendMessageEvent) composerEvent;
                                anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                C24750yX.A0G(sendMessageEvent, 0);
                                C24750yX.A0G(anonymousClass806A00, 1);
                                AbstractC187598s8 abstractC187598s8 = sendMessageEvent.A00;
                                if ((abstractC187598s8 instanceof C6FP) || (abstractC187598s8 instanceof C113905Vz)) {
                                    return;
                                } else {
                                    anonymousClass807 = abstractC187598s8 instanceof C130846Do ? AnonymousClass807.A0I : abstractC187598s8 instanceof C130836Dn ? AnonymousClass807.A02 : AnonymousClass807.A0H;
                                }
                            } else if (composerEvent instanceof HotLikeSendEvent) {
                                A01(c137236bs);
                                HotLikeSendEvent hotLikeSendEvent = (HotLikeSendEvent) composerEvent;
                                anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                boolean zA0V = C24750yX.A0V(hotLikeSendEvent, anonymousClass806A00);
                                Integer num3 = hotLikeSendEvent.A01;
                                if (num3 == null) {
                                    return;
                                }
                                int iIntValue2 = num3.intValue();
                                if (iIntValue2 == zA0V) {
                                    anonymousClass807 = AnonymousClass807.A0C;
                                } else if (iIntValue2 == 2) {
                                    anonymousClass807 = AnonymousClass807.A0B;
                                } else if (iIntValue2 != 3) {
                                    return;
                                } else {
                                    anonymousClass807 = AnonymousClass807.A0A;
                                }
                            } else {
                                if (composerEvent instanceof HotLikeStartComposerEvent) {
                                    A01(c137236bs);
                                    C146906tL c146906tL = this.A03;
                                    AnonymousClass806 anonymousClass806 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0I(c146906tL, anonymousClass806);
                                    AnonymousClass807 anonymousClass8073 = AnonymousClass807.A09;
                                    c146906tL.A00 = !((AnonymousClass809) C273418w.A0D(anonymousClass806.A00)).A00() ? null : anonymousClass806.A07(anonymousClass8073.BEn(), anonymousClass8073.BOO());
                                    return;
                                }
                                if (composerEvent instanceof HotLikeSendComposerEvent) {
                                    A01(c137236bs);
                                    C146906tL c146906tL2 = this.A03;
                                    C24750yX.A0G(c146906tL2, 0);
                                    C1288265b c1288265b = (C1288265b) c146906tL2.A00;
                                    if (c1288265b != null) {
                                        c1288265b.A06();
                                        return;
                                    }
                                    return;
                                }
                                if (composerEvent instanceof HotLikeCancelComposerEvent) {
                                    A01(c137236bs);
                                    C146906tL c146906tL3 = this.A03;
                                    anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0I(c146906tL3, anonymousClass806A00);
                                    C1288265b c1288265b2 = (C1288265b) c146906tL3.A00;
                                    if (c1288265b2 != null) {
                                        c1288265b2.A06();
                                    }
                                    anonymousClass807 = AnonymousClass807.A08;
                                } else if (composerEvent instanceof ActivateEvent) {
                                    A01(c137236bs);
                                    Set set = this.A04;
                                    anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0G(set, 0);
                                    C24750yX.A0G(composerEvent, 1);
                                    C24750yX.A0G(anonymousClass806A00, 2);
                                    if (!set.contains(composerEvent.getClass())) {
                                        return;
                                    } else {
                                        anonymousClass807 = AnonymousClass807.A05;
                                    }
                                } else {
                                    if (!(composerEvent instanceof TextTabSelectedEvent)) {
                                        if (composerEvent instanceof AiVoicePlaySoundEvent) {
                                            A01(c137236bs);
                                            AnonymousClass806 anonymousClass8062 = (AnonymousClass806) this.A00.get();
                                            AiVoicePlaySoundEvent aiVoicePlaySoundEvent = (AiVoicePlaySoundEvent) composerEvent;
                                            boolean zA0Q = C24750yX.A0Q(0, anonymousClass8062, aiVoicePlaySoundEvent);
                                            int iIntValue22 = aiVoicePlaySoundEvent.A00.intValue();
                                            if (iIntValue22 == 0) {
                                                anonymousClass8072 = AnonymousClass807.A0E;
                                            } else {
                                                if (iIntValue22 != zA0Q) {
                                                    throw new C0zg();
                                                }
                                                anonymousClass8072 = AnonymousClass807.A0F;
                                            }
                                            C273418w.A0E(anonymousClass8062.A01).execute(new ATJ(anonymousClass8072, anonymousClass8062));
                                            return;
                                        }
                                        return;
                                    }
                                    A01(c137236bs);
                                    anonymousClass806A00 = (AnonymousClass806) this.A00.get();
                                    C24750yX.A0G(anonymousClass806A00, 0);
                                    anonymousClass807 = AnonymousClass807.A05;
                                }
                            }
                            anonymousClass806A00.A0B(anonymousClass807);
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z32) {
                            if (z32) {
                                return;
                            }
                            A01(c137236bs);
                        }
                    };
                    InterfaceC164527mK interfaceC164527mK162 = (InterfaceC164527mK) new C22549AnT(36, c0k4A072, c113775VjA002, this).invoke(new C148196vc());
                    threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
                    if (threadViewAiBotParamsMetadata == null) {
                        c148296vm = new C148296vm();
                        c148296vm.A00 = null;
                        InterfaceC164527mK interfaceC164527mK172 = (InterfaceC164527mK) C29979E3u.A00(c0k4A075, c273418wA01, this, c273418wA007, 41).invoke(new C148306vn());
                        C148756wY c148756wY2 = new C148756wY();
                        c148756wY2.A00 = null;
                        System.arraycopy(new InterfaceC164527mK[]{c22578Anx, interfaceC164527mK52, interfaceC164527mK62, c147336u42, interfaceC164527mK72, c147426uD2, interfaceC164527mK82, interfaceC164527mK92, interfaceC164527mK102, interfaceC164527mK112, c147996vAA002, interfaceC164527mK122, interfaceC164527mK132, interfaceC164527mK142, interfaceC164527mK152, interfaceC164527mK162, c148296vm, interfaceC164527mK172, c148756wY2, (InterfaceC164527mK) new C22549AnT(37, c0k4A075, c273418wA01, this).invoke(new C148766wZ()), (InterfaceC164527mK) C29973E3o.A00(this, 26).invoke(new C148786wb()), (InterfaceC164527mK) C29973E3o.A00(this, 27).invoke(new C148806wd()), (InterfaceC164527mK) C29973E3o.A00(this, 28).invoke(new C148826wf()), (InterfaceC164527mK) (!C18N.A1X(A0Q(), 36315739494230189L) ? C29973E3o.A00(this, 29).invoke(new C148846wh()) : null), new C148886wl(), (InterfaceC164527mK) C29973E3o.A00(this, 30).invoke(new C148896wm()), (InterfaceC164527mK) C22660ApM.A00(c0k4A002, this, 32).invoke(new C148916wo())}, 0, interfaceC164527mKArr2, 0, 27);
                        InterfaceC164527mK interfaceC164527mK182 = (InterfaceC164527mK) C29973E3o.A00(this, 31).invoke(new C148946wr());
                        InterfaceC164527mK interfaceC164527mK192 = (InterfaceC164527mK) (listA07.isEmpty() ? C22660ApM.A00(listA07, this, 33).invoke(new C148966wt()) : null);
                        InterfaceC164527mK interfaceC164527mK202 = (InterfaceC164527mK) C29973E3o.A00(this, 32).invoke(new C149016wy());
                        boolean zA1S2 = threadKey.A1S();
                        if (zA1S2) {
                            InterfaceC164527mK interfaceC164527mK212 = (InterfaceC164527mK) ((!zA1S2 || zA132 || threadKey.A14() || threadKey.A11() || zA15) ? C29973E3o.A00(this, 33).invoke(new C6x0()) : null);
                            InterfaceC164527mK interfaceC164527mK222 = (InterfaceC164527mK) (!C18N.A1X(A0Q(), 36314850430821265L) ? C22660ApM.A00(c273418wA0B, this, 34).invoke(new C1724083h()) : null);
                            InterfaceC164527mK interfaceC164527mK232 = (InterfaceC164527mK) (!C18N.A1X(A0Q(), 36314850430821265L) ? C29973E3o.A00(this, 35).invoke(new C1724183j()) : null);
                            InterfaceC164527mK interfaceC164527mK242 = new InterfaceC164527mK() { // from class: X.6x5
                                public boolean A01;
                                public final C146906tL A02 = new C146906tL();
                                public HashSet A00 = null;

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, ResetComposerReplacementEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "ComposerReplacementPlugin";
                                }

                                /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
                                @Override // p000X.InterfaceC164527mK
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    C7YS c7ys;
                                    C142566lf c142566lf;
                                    if (composerEvent instanceof DataSourceComposerEvent) {
                                        Object obj = ((DataSourceComposerEvent) composerEvent).A00;
                                        if (obj instanceof C60X) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            C60X c60x = (C60X) obj;
                                            C70N c70n = (C70N) interfaceC1518978u.AW9(C70N.class);
                                            C146906tL c146906tL = this.A02;
                                            C24750yX.A0G(c137236bs, 0);
                                            C24750yX.A0G(c60x, 2);
                                            C24750yX.A0G(c70n, 3);
                                            C24750yX.A0G(c146906tL, 4);
                                            c146906tL.A00 = c60x;
                                            int i2 = c60x.A00;
                                            c142566lf = c60x.A01;
                                            int i3 = c70n.A00;
                                            if ((i2 == i3 && C24750yX.areEqual(c142566lf, c70n.A01)) || i3 == 19) {
                                                return;
                                            }
                                            if (i3 == 0 && i2 != 0) {
                                                AbstractC167517se.A02(c137236bs, DeactivateAllEvent.A03);
                                            }
                                            c7ys = new C7YS();
                                            c7ys.A00 = i2;
                                        } else {
                                            if (!(composerEvent instanceof ResetComposerReplacementEvent)) {
                                                return;
                                            }
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            C60X c60x2 = (C60X) this.A02.A00;
                                            C24750yX.A0I(interfaceC1518978u, c60x2);
                                            c7ys = new C7YS();
                                            c7ys.A00 = c60x2.A00;
                                            c142566lf = c60x2.A01;
                                        }
                                    }
                                    c7ys.A01 = c142566lf;
                                    interfaceC1518978u.Cvj(new C70N(c7ys));
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z32) {
                                    if (z32 || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                            C6x8 c6x82 = new C6x8();
                            c6x82.A00 = null;
                            C6x9 c6x92 = new C6x9();
                            c6x92.A00 = null;
                            InterfaceC164527mK interfaceC164527mK252 = (InterfaceC164527mK) (!zA15 ? C29973E3o.A00(this, 36).invoke(new C149096xA()) : null);
                            if (!z2) {
                            }
                            InterfaceC164527mK interfaceC164527mK262 = (InterfaceC164527mK) this.A14.getValue();
                            if (A0r()) {
                                c146356sR = this.A0o;
                                if (c146356sR != null) {
                                }
                            }
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            i = 5505060;
        }
        listA07 = C24750yX.A07(Integer.valueOf(i));
        C273418w c273418wA0072 = C273318u.A00(82002);
        HeterogeneousMap heterogeneousMap2 = this.A0s;
        composerShouldFocusOnLoadMetadata = (ComposerShouldFocusOnLoadMetadata) heterogeneousMap2.A00(ComposerShouldFocusOnLoadMetadata.A01);
        if (composerShouldFocusOnLoadMetadata == null) {
        }
        z = false;
        C146606sq c146606sq22 = (C146606sq) C273418w.A0D(this.A0H);
        if (zA15) {
        }
        C147216tr c147216tr22 = new C147216tr(fbUserSession, context);
        C113775Vj c113775VjA0022 = C147226ts.A00(A0L());
        onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) heterogeneousMap2.A00(OnThreadOpenLoadPreviewParamsMetadata.A01);
        if (onThreadOpenLoadPreviewParamsMetadata != null) {
        }
        boolean zA1322 = threadKey.A13();
        InterfaceC164527mK[] interfaceC164527mKArr22 = new InterfaceC164527mK[62];
        if (z) {
        }
        InterfaceC164527mK interfaceC164527mK522 = (InterfaceC164527mK) new DxQ(1, this, c113775VjA0022, c0k4A07, zA1322, z).invoke(new C147236tu());
        InterfaceC164527mK interfaceC164527mK622 = (InterfaceC164527mK) C29973E3o.A00(this, 34).invoke(new C147306u1());
        C147336u4 c147336u422 = new C147336u4();
        c147336u422.A00 = null;
        InterfaceC164527mK interfaceC164527mK722 = (InterfaceC164527mK) C22660ApM.A00(c113775VjA0022, this, 37).invoke(new C147346u5());
        C147426uD c147426uD22 = new C147426uD();
        c147426uD22.A00 = null;
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this instanceof C4s ? ((C4s) this).A0E : this instanceof C4r ? AbstractC84663wf.A07 : ((C25695C4q) this).A0E;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x050e  */
    @Override // p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163917lH B9i() {
        boolean z;
        C71M c71m;
        InterfaceC164367m2 interfaceC164367m2;
        InterfaceC164367m2 interfaceC164367m22;
        C71X c71x;
        C146636st c146636stA0b;
        if (this instanceof C4s) {
            C4s c4s = (C4s) this;
            HeterogeneousMap heterogeneousMap = c4s.A0N;
            AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
            boolean zA01 = ((C145176q9) C273418w.A0D(c4s.A07)).A01(c4s.A00, c4s.A0N);
            boolean z2 = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0H : false;
            boolean zA1X = C18N.A1X(c4s.A0Q(), 36324673021237047L);
            AnonymousClass289 anonymousClass2892 = MibThreadInitParamsMetadata.A0Q;
            MibThreadInitParamsMetadata mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
            boolean z3 = mibThreadInitParamsMetadata != null ? mibThreadInitParamsMetadata.A0J : false;
            C71I c71i = (C71I) c4s.A11.getValue();
            C41681s6 c41681s6 = c4s.A08;
            C6BA c6ba = c4s.A0C;
            ThreadKey threadKey = c4s.A0a;
            LithoView lithoView = c4s.A09;
            final DX2 dx2 = new DX2(c4s);
            InterfaceC162977jh interfaceC162977jh = new InterfaceC162977jh(dx2) { // from class: X.719
                public final InterfaceC162977jh A00;

                {
                    this.A00 = dx2;
                }

                @Override // p000X.InterfaceC162977jh
                public List CjW(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
                    List listCjW = this.A00.CjW(capabilities, interfaceC1518978u);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listCjW) {
                        if (capabilities.A00(((C72O) obj).A01)) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList;
                }
            };
            C146356sR c146356sR = c4s.A0o;
            InterfaceC164877mu interfaceC164877mu = c4s.A0e;
            boolean zA0r = c4s.A0r();
            MigColorScheme migColorScheme = ((MigComposerColorTheme) c4s.A15.getValue()).A03;
            C24750yX.A0C(migColorScheme);
            C34781ei c34781eiA0D = c4s.A0D();
            InterfaceC22212Ahp interfaceC22212Ahp = c4s.A0A;
            FbUserSession fbUserSession = c4s.A04;
            InterfaceC30163EAx interfaceC30163EAx = c4s.A0D;
            C146716t1 c146716t1A0H = c4s.A0H();
            C146726t2 c146726t2A0G = c4s.A0G();
            HeterogeneousMap heterogeneousMap2 = c4s.A0N;
            MibThreadInitParamsMetadata mibThreadInitParamsMetadata2 = (MibThreadInitParamsMetadata) heterogeneousMap2.A00(anonymousClass2892);
            boolean z4 = false;
            boolean z5 = mibThreadInitParamsMetadata2 != null ? mibThreadInitParamsMetadata2.A0J : false;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap2.A00(anonymousClass289);
            if (threadViewAiBotParamsMetadata2 == null || !threadViewAiBotParamsMetadata2.A0P) {
                C24750yX.A0G(threadKey, 0);
                if (!threadKey.A1G() || !z5) {
                    if (c4s.A0D().A1T(C18O.A0g(threadKey))) {
                        C273418w.A0G(((AbstractC22421AlL) c4s).A07);
                        FbUserSession fbUserSession2 = c4s.A04;
                        C24750yX.A0G(fbUserSession2, 0);
                        if (C40501pk.A04(fbUserSession2) && !C18N.A1X(C1CO.A0B(fbUserSession2, 0), 36323964355236919L) && !C18N.A1X(C1CO.A03(), 72341950942421011L)) {
                            z4 = true;
                        }
                    }
                }
            }
            boolean z6 = false;
            C24750yX.A0G(threadKey, 0);
            if (threadKey.A1G() && z3) {
                z6 = true;
            }
            C18Q.A0J(1, c41681s6, c6ba, threadKey, lithoView);
            AbstractC22360AkL.A1P(c146356sR, interfaceC164877mu);
            AbstractC93764aE.A15(c34781eiA0D, interfaceC22212Ahp, fbUserSession);
            AnonymousClass721 anonymousClass721 = new AnonymousClass721(null, fbUserSession, c41681s6, lithoView, threadKey, interfaceC22212Ahp, c146726t2A0G, c146716t1A0H, null, c6ba, null, interfaceC164877mu, new C146196s9(), interfaceC162977jh, c146356sR, null, null, null, zA0r, false, zA01, z2, false, zA1X, false, false, false);
            anonymousClass721.A02 = c41681s6;
            anonymousClass721.A09 = c6ba;
            anonymousClass721.A05 = threadKey;
            anonymousClass721.A03 = lithoView;
            anonymousClass721.A0D = interfaceC162977jh;
            anonymousClass721.A0E = c146356sR;
            anonymousClass721.A0C = interfaceC164877mu;
            anonymousClass721.A0A = migColorScheme;
            anonymousClass721.A04 = c34781eiA0D;
            anonymousClass721.A06 = interfaceC22212Ahp;
            anonymousClass721.A00 = fbUserSession;
            anonymousClass721.A0B = interfaceC30163EAx;
            anonymousClass721.A0G = zA01;
            anonymousClass721.A0H = z2;
            anonymousClass721.A0I = zA1X;
            anonymousClass721.A08 = c146716t1A0H;
            anonymousClass721.A07 = c146726t2A0G;
            anonymousClass721.A0N = z4;
            anonymousClass721.A0J = z6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1510371b.A00(c71i, anonymousClass721);
        }
        C02M.A05("BaseXappComposerConfigurationFactory.<get-renderer>", -1933748434);
        try {
            BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
            Context context = this.A00;
            C125375vG c125375vG = (C125375vG) C273318u.A05(context, 98415);
            final ColorStateList colorStateListA00 = InterfaceC22548AnS.A00(new C1282762f(), A0Z().A03, C0RG.A0e);
            final ColorStateList colorStateListA002 = InterfaceC22548AnS.A00(new C1282762f(), A0Z().A03, C0RG.A0c);
            AbstractC22355AkG.A12(67870);
            final FbUserSession fbUserSession3 = this.A04;
            StickerSuggestionsController stickerSuggestionsController = C18N.A1X(C1CO.A05(fbUserSession3), 72343522895865854L) ? (StickerSuggestionsController) AbstractC29061Hl.A06(fbUserSession3, 66725) : null;
            C22862Asu c22862Asu = new C22862Asu(this, 10);
            AbstractC90674Kz abstractC90674Kz = this.A05;
            C24750yX.A0G(abstractC90674Kz, 1);
            C6XG c6xg = (C6XG) abstractC90674Kz.A00(68549);
            C41681s6 c41681s62 = this.A0Z;
            C6BA c6ba2 = this.A0c;
            final ThreadKey threadKey2 = this.A0a;
            LithoView lithoView2 = this.A1L;
            final InterfaceC162977jh interfaceC162977jhA0T = A0T();
            InterfaceC162977jh interfaceC162977jh2 = new InterfaceC162977jh(interfaceC162977jhA0T) { // from class: X.719
                public final InterfaceC162977jh A00;

                {
                    this.A00 = interfaceC162977jhA0T;
                }

                @Override // p000X.InterfaceC162977jh
                public List CjW(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
                    List listCjW = this.A00.CjW(capabilities, interfaceC1518978u);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listCjW) {
                        if (capabilities.A00(((C72O) obj).A01)) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList;
                }
            };
            C146356sR c146356sR2 = this.A0o;
            InterfaceC164877mu interfaceC164877mu2 = this.A0e;
            boolean zA0r2 = A0r();
            InterfaceC22212Ahp interfaceC22212Ahp2 = this.A1M;
            if (!threadKey2.A1D()) {
                z = threadKey2.A18();
            }
            C146716t1 c146716t1A0H2 = A0H();
            C146726t2 c146726t2A0G2 = A0G();
            boolean z7 = this.A16;
            EB6 eb6 = this.A0f;
            Integer numA0d = A0d();
            boolean zA0q = A0q();
            boolean zA0o = A0o();
            final Fragment fragment = this.A03;
            C0M4 c0m4 = this.A0C.A00;
            C71A c71a = new C71A(fragment, fbUserSession3, c41681s62, lithoView2, threadKey2, interfaceC22212Ahp2, c146726t2A0G2, c146716t1A0H2, (C141166iz) c0m4.get(), c6ba2, (Emoji) this.A0z.getValue(), interfaceC164877mu2, eb6, interfaceC162977jh2, c146356sR2, numA0d, this.A1U, this.A1V, zA0r2, z, z7, false, zA0q, false, zA0o, A0n(), A0m());
            C71I c71i2 = (C71I) this.A11.getValue();
            InterfaceC163917lH interfaceC163917lH = this instanceof C4r ? (InterfaceC163917lH) ((C4r) this).A0T.getValue() : null;
            InterfaceC30156EAq interfaceC30156EAq = this.A0h;
            InterfaceC22548AnS interfaceC22548AnS = A0Z().A03;
            C24750yX.A0C(interfaceC22548AnS);
            final FrameLayout frameLayout = this.A02;
            int iA04 = A0C().A04(EnumC34131dQ.A4s);
            C141166iz c141166iz = (C141166iz) c0m4.get();
            InterfaceC164367m2[] interfaceC164367m2Arr = new InterfaceC164367m2[6];
            if (A0z()) {
                c71m = new C71M(colorStateListA00, colorStateListA002, frameLayout, fragment, c22862Asu, fbUserSession3, threadKey2, (C141166iz) c0m4.get(), A0N(), (this.A1B || this.A1X) ? this.A1N : null, this.A0i, (C146616sr) C273418w.A0D(this.A0A), this.A1Q, A09(this) ? new C71L(C41681s6.A00(c41681s62), fbUserSession3, c6xg, null, null, null, null, 1, 74L, false, threadKey2.A15(), false) : null, new C71L(C41681s6.A00(c41681s62), fbUserSession3, c6xg, "image/png", "msgr_expression_ai_stickers", null, null, 4, 16L, true, threadKey2.A15(), false), A0Z().A03.CsH(C0RG.A0C), A0C().A04(EnumC34131dQ.A4v), A0C().A04(EnumC34131dQ.A34), threadKey2.A1S() || (threadKey2.A15() && C18N.A1X(A0Q(), 36315739499800791L)), A0l(), A0s());
            } else {
                c71m = null;
            }
            interfaceC164367m2Arr[0] = c71m;
            if (A0v()) {
                final C146366sS c146366sS = this.A0i;
                final C146636st c146636stA0b2 = A0b();
                final C141166iz c141166iz2 = (C141166iz) c0m4.get();
                final int i = this.A1F;
                final boolean zA0q2 = A0q();
                interfaceC164367m2 = new InterfaceC164367m2(colorStateListA00, colorStateListA002, fbUserSession3, c141166iz2, c146366sS, c146636stA0b2, i, zA0q2) { // from class: X.71N
                    public final int A00;
                    public final ColorStateList A01;
                    public final ColorStateList A02;
                    public final FbUserSession A03;
                    public final C141166iz A04;
                    public final InterfaceC30135E9v A05;
                    public final C146636st A06;
                    public final boolean A07;

                    {
                        C24750yX.A0G(c146366sS, 2);
                        this.A03 = fbUserSession3;
                        this.A05 = c146366sS;
                        this.A06 = c146636stA0b2;
                        this.A01 = colorStateListA00;
                        this.A02 = colorStateListA002;
                        this.A00 = i;
                        this.A07 = zA0q2;
                        this.A04 = c141166iz2;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
                    @Override // p000X.InterfaceC164367m2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s63, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
                        boolean z8;
                        C24750yX.A0G(c41681s63, 0);
                        C18Q.A0J(1, interfaceC1518978u, capabilities, abstractC89334Eq, c4h5);
                        C141166iz c141166iz3 = this.A04;
                        if (c141166iz3 != null) {
                            z8 = c141166iz3.A00() ^ true;
                        }
                        InterfaceC22548AnS interfaceC22548AnS2 = InterfaceC1518978u.A01(interfaceC1518978u).A03;
                        C24750yX.A0C(interfaceC22548AnS2);
                        FbUserSession fbUserSession4 = this.A03;
                        C70D c70d = (C70D) interfaceC1518978u.AW9(C70D.class);
                        InterfaceC30135E9v interfaceC30135E9v = this.A05;
                        C146636st c146636st = this.A06;
                        ColorStateList colorStateList = this.A01;
                        ColorStateList colorStateList2 = this.A02;
                        int i2 = this.A00;
                        boolean z9 = this.A07;
                        boolean z10 = ((C70D) interfaceC1518978u.AW9(C70D.class)).A05;
                        boolean zA00 = capabilities.A00(293);
                        C18O.A1P(c70d, 2, colorStateList);
                        C24750yX.A0G(colorStateList2, 8);
                        Bs8 bs8 = new Bs8();
                        bs8.A04 = fbUserSession4;
                        bs8.A06 = c70d;
                        bs8.A05 = interfaceC22548AnS2;
                        bs8.A07 = c4h5;
                        bs8.A08 = interfaceC30135E9v;
                        bs8.A09 = c146636st;
                        bs8.A01 = colorStateList;
                        bs8.A02 = colorStateList2;
                        bs8.A0D = z8;
                        bs8.A00 = i2;
                        bs8.A0C = z9;
                        bs8.A0A = z10;
                        bs8.A03 = abstractC89334Eq;
                        bs8.A0B = zA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return bs8;
                    }

                    @Override // p000X.InterfaceC164367m2
                    public /* synthetic */ C1GB AKY(C41681s6 c41681s63, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
                        return null;
                    }

                    @Override // p000X.InterfaceC164367m2
                    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
                        C24750yX.A0G(interfaceC1518978u, 0);
                        return ((C70D) interfaceC1518978u.AW9(C70D.class)).A03;
                    }
                };
            } else {
                interfaceC164367m2 = null;
            }
            interfaceC164367m2Arr[1] = interfaceC164367m2;
            if (A07(this)) {
                C0X0 childFragmentManager = fragment.mHost != null ? fragment.mChildFragmentManager : fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                final C146366sS c146366sS2 = this.A0i;
                final C141166iz c141166iz3 = (C141166iz) c0m4.get();
                final C146426sY c146426sY = this.A1N;
                final C22862Asu c22862Asu2 = threadKey2.A15() ? c22862Asu : null;
                final C0X0 c0x0 = childFragmentManager;
                interfaceC164367m22 = new InterfaceC164367m2(colorStateListA00, colorStateListA002, frameLayout, fragment, c0x0, c22862Asu2, threadKey2, c141166iz3, c146426sY, c146366sS2) { // from class: X.71O
                    public final ColorStateList A00;
                    public final ColorStateList A01;
                    public final View A02;
                    public final Fragment A03;
                    public final C0X0 A04;
                    public final AbstractC89334Eq A05;
                    public final ThreadKey A06;
                    public final C141166iz A07;
                    public final C146426sY A08;
                    public final InterfaceC30135E9v A09;

                    {
                        C24750yX.A0G(c146366sS2, 2);
                        C24750yX.A0G(c146426sY, 4);
                        this.A04 = c0x0;
                        this.A09 = c146366sS2;
                        this.A06 = threadKey2;
                        this.A08 = c146426sY;
                        this.A02 = frameLayout;
                        this.A07 = c141166iz3;
                        this.A03 = fragment;
                        this.A00 = colorStateListA00;
                        this.A01 = colorStateListA002;
                        this.A05 = c22862Asu2;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
                    @Override // p000X.InterfaceC164367m2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s63, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
                        boolean z8;
                        boolean zA0V = C24750yX.A0V(c41681s63, interfaceC1518978u);
                        AbstractC93764aE.A0k(2, capabilities, abstractC89334Eq, c4h5);
                        C70I c70i = (C70I) interfaceC1518978u.AW9(C70I.class);
                        InterfaceC22548AnS interfaceC22548AnS2 = InterfaceC1518978u.A01(interfaceC1518978u).A03;
                        C24750yX.A0C(interfaceC22548AnS2);
                        C141166iz c141166iz4 = this.A07;
                        if (c141166iz4 != null) {
                            z8 = (c141166iz4.A00() ^ true) == zA0V;
                        }
                        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s63);
                        C0X0 c0x02 = this.A04;
                        Fragment fragment2 = this.A03;
                        C29Y c29y = C29X.A02;
                        C29X c29x = new C29X(null, new C61692qy(C0RG.A00, new C480229l(interfaceC22548AnS2.CsH(C0RG.A0u)), 2));
                        ThreadKey threadKey3 = this.A06;
                        ColorStateList colorStateList = this.A00;
                        ColorStateList colorStateList2 = this.A01;
                        InterfaceC30135E9v interfaceC30135E9v = this.A09;
                        List listA1E = AbstractC93734aB.A1E(new AbstractC89334Eq[]{abstractC89334Eq, this.A05});
                        View view = this.A02;
                        C146426sY c146426sY2 = this.A08;
                        C18O.A1L(fbUserSessionA09, zA0V ? 1 : 0, c70i);
                        C24854BmV c24854BmV = new C24854BmV();
                        c24854BmV.A05 = fbUserSessionA09;
                        c24854BmV.A04 = c0x02;
                        c24854BmV.A0A = c70i;
                        c24854BmV.A09 = interfaceC22548AnS2;
                        c24854BmV.A06 = c29x;
                        c24854BmV.A07 = threadKey3;
                        c24854BmV.A02 = view;
                        c24854BmV.A08 = c146426sY2;
                        c24854BmV.A0E = z8;
                        c24854BmV.A03 = fragment2;
                        c24854BmV.A00 = colorStateList;
                        c24854BmV.A01 = colorStateList2;
                        c24854BmV.A0B = c4h5;
                        c24854BmV.A0C = interfaceC30135E9v;
                        c24854BmV.A0D = listA1E;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c24854BmV;
                    }

                    @Override // p000X.InterfaceC164367m2
                    public /* synthetic */ C1GB AKY(C41681s6 c41681s63, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
                        return null;
                    }

                    @Override // p000X.InterfaceC164367m2
                    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
                        C24750yX.A0G(interfaceC1518978u, 0);
                        return ((C70I) interfaceC1518978u.AW9(C70I.class)).A00;
                    }
                };
            } else {
                interfaceC164367m22 = null;
            }
            interfaceC164367m2Arr[2] = interfaceC164367m22;
            C146366sS c146366sS3 = this.A0i;
            C0K4 c0k4 = this.A13;
            Object obj = ((C03R) c0k4.getValue()).first;
            C24750yX.A0C(obj);
            InterfaceC30112E8y interfaceC30112E8y = (InterfaceC30112E8y) obj;
            int iA042 = AbstractC22356AkH.A04((C03R) c0k4.getValue());
            C141166iz c141166iz4 = (C141166iz) c0m4.get();
            boolean zA1X2 = C18N.A1X(A0Q(), 36322937854250532L);
            EAP eap = this.A0m;
            interfaceC164367m2Arr[3] = new C71R(colorStateListA002, colorStateListA00, frameLayout, fragment.mHost != null ? fragment.mChildFragmentManager : fragment.getChildFragmentManager(), c22862Asu, fbUserSession3, c141166iz4, c146366sS3, eap, interfaceC30112E8y, iA042, zA1X2);
            if (this.A1C) {
                C141166iz c141166iz5 = (C141166iz) c0m4.get();
                Context contextA00 = C41681s6.A00(c41681s62);
                boolean zA15 = threadKey2.A15();
                C71L c71l = new C71L(contextA00, fbUserSession3, c6xg, null, null, null, null, 1, 74L, false, zA15, false);
                Object obj2 = ((C03R) c0k4.getValue()).first;
                C24750yX.A0C(obj2);
                InterfaceC30112E8y interfaceC30112E8y2 = (InterfaceC30112E8y) obj2;
                boolean zA0x = A0x();
                DZZ dzz = (zA0x && A0u() && (c146636stA0b = A0b()) != null) ? new DZZ(fbUserSession3, c146636stA0b) : null;
                if (!threadKey2.A1S()) {
                    boolean z8 = zA15;
                    boolean z9 = this.A1B;
                    boolean zA06 = A06(this);
                    EnumC147146tj enumC147146tj = EnumC147146tj.A07;
                    final C147566uS c147566uS = new C147566uS(contextA00, fbUserSession3, blueServiceOperationFactory, enumC147146tj);
                    final C71T c71t = (C71T) C273418w.A0D(this.A0G);
                    final AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16433);
                    InterfaceC30112E8y interfaceC30112E8y3 = new InterfaceC30112E8y(fbUserSession3, c71t, c147566uS, anonymousClass469) { // from class: X.71U
                        public final FbUserSession A00;
                        public final C71T A01;
                        public final EC8 A02;
                        public final ExecutorService A03;

                        {
                            C24750yX.A0G(c71t, 3);
                            C24750yX.A0G(anonymousClass469, 4);
                            this.A00 = fbUserSession3;
                            this.A02 = c147566uS;
                            this.A01 = c71t;
                            this.A03 = anonymousClass469;
                        }

                        @Override // p000X.InterfaceC30112E8y
                        public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj3) {
                            SettableFuture settableFutureA0f = C18N.A0f();
                            C2AH c2ahA03 = this.A01.A03(this.A00, 86400L);
                            ExecutorService executorService = this.A03;
                            C2AH c2ahA02 = C2AA.A02(new C187318rZ((Function1) new ECX(7), 16), c2ahA03, executorService);
                            EC8 ec8 = this.A02;
                            Bundle bundle = Bundle.EMPTY;
                            C24750yX.A0D(bundle);
                            C2AA.A02(new C187318rZ((Function1) new C187128rE(15, this, settableFutureA0f), 16), C1E6.A03(ec8.AWD(bundle), c2ahA02), executorService);
                            return settableFutureA0f;
                        }
                    };
                    EC8 c147566uS2 = z9 ? new C147566uS(contextA00, fbUserSession3, blueServiceOperationFactory, enumC147146tj) : new AJu(fbUserSession3, blueServiceOperationFactory, enumC147146tj);
                    C147576uT c147576uT = new C147576uT(fbUserSession3, blueServiceOperationFactory, enumC147146tj);
                    C147626uY c147626uY = new C147626uY(fbUserSession3, c125375vG);
                    AnonymousClass469 anonymousClass4692 = (AnonymousClass469) C272118f.A01(16433);
                    C146646su c146646suA0P = A0P();
                    C71V c71v = new C71V(threadKey2, c146646suA0P, c147576uT, c147626uY, c147566uS2, anonymousClass4692);
                    C71W c71w = new C71W(context, threadKey2);
                    C71L c71l2 = new C71L(contextA00, fbUserSession3, c6xg, "image/png", "msgr_expression_ai_stickers", null, null, 4, 16L, true, zA15, false);
                    boolean zA08 = A08(this);
                    boolean zA0q3 = A0q();
                    int i2 = this.A1F;
                    Integer numValueOf = null;
                    if (zA15) {
                        long jA0B = C18N.A0B(A0Q(), 36602643305535871L);
                        Long lValueOf = Long.valueOf(jA0B);
                        if (jA0B > 0 && lValueOf != null) {
                            numValueOf = Integer.valueOf((int) jA0B);
                        }
                    }
                    c71x = new C71X(colorStateListA002, colorStateListA00, frameLayout, fragment, c22862Asu, fbUserSession3, stickerSuggestionsController, A0E(), c141166iz5, A0M(), A0N(), A0O(), c146646suA0P, this.A1N, c146366sS3, eap, this.A1Q, c146356sR2, c71l, interfaceC30112E8y2, dzz, interfaceC30112E8y3, c71v, c71l2, c71w, c6xg, 0, numValueOf, C17700kr.A00, i2, z8, zA0r2, zA06, z9, zA08, zA0x, zA0q3, zA15, A0t());
                }
            } else {
                c71x = null;
            }
            interfaceC164367m2Arr[4] = c71x;
            C273418w.A0G(this.A0Y);
            interfaceC164367m2Arr[5] = C146706t0.A01(fbUserSession3, false) ? new C22499Amd(fragment, fbUserSession3, threadKey2, c146366sS3, c146356sR2, this.A0u) : null;
            C1510471c c1510471cA00 = AbstractC1510371b.A00(c71a, c71i2, interfaceC163917lH, new C71Y(frameLayout, fragment, c41681s62, c141166iz, interfaceC22548AnS, eb6, interfaceC30156EAq, c146366sS3, Integer.valueOf(iA04), A0d(), AbstractC93734aB.A1E(interfaceC164367m2Arr), z7));
            C02M.A00(1589568809);
            return c1510471cA00;
        } catch (Throwable th) {
            C02M.A00(1557437787);
            throw th;
        }
    }
}
