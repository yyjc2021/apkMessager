package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.text.SpannedString;
import android.text.TextWatcher;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.analytics.perf.events.events.IsCutOverThread;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.stickers.cutouts.nux.CutoutStickerNuxFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.stickers.model.Sticker;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.audio.voicetranscription.event.VoiceTranscriptionMessageActionLoggingEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.DestroyActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.EditAttachmentEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent;
import com.facebook.xapp.messaging.composer.avatar.composertab.event.ActivateAvatarSticker;
import com.facebook.xapp.messaging.composer.avatar.composertab.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.bump.event.SendBumpEvent;
import com.facebook.xapp.messaging.composer.composermenu.event.ShowComposerMenuEvent;
import com.facebook.xapp.messaging.composer.cutouts.event.LaunchCutoutStickerFlowEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.draft.event.MessageDraftLoggingEvent;
import com.facebook.xapp.messaging.composer.drawer.event.ActivateDrawerEvent;
import com.facebook.xapp.messaging.composer.edit.event.ExitMessageEditEvent;
import com.facebook.xapp.messaging.composer.edit.event.SetMessageEditEvent;
import com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiLoggingEvent;
import com.facebook.xapp.messaging.composer.event.AfterThreadViewInitialRenderEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.event.logging.ComposerButtonLoggingEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.externalshare.event.ClearExternalSharePreviewEvent;
import com.facebook.xapp.messaging.composer.externalshare.event.SetExternalSharePreviewEvent;
import com.facebook.xapp.messaging.composer.externalshare.event.UseDataFetchExternalSharePreviewEvent;
import com.facebook.xapp.messaging.composer.gif.event.ActivateGif;
import com.facebook.xapp.messaging.composer.gif.event.GifLoggingEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import com.facebook.xapp.messaging.composer.lifetime.event.UpdateLifetimeExpirationEvent;
import com.facebook.xapp.messaging.composer.logger.event.ComposerLoggingEvent;
import com.facebook.xapp.messaging.composer.mention.event.SelectCompletionEvent;
import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.sticker.event.RemoveRecentStickerLoggingEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerImpressionEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.composer.sticker.maker.event.StickerMakerMaybeConvertAndSendEvent;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.ActivateStickerSuggestionsEvent;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.StickerSuggestionsHintClickEvent;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.StickerSuggestionsHintImpressionEvent;
import com.facebook.xapp.messaging.composer.suggested.event.ActivateSuggested;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedStickerClickEvent;
import com.facebook.xapp.messaging.composer.text.event.AfterTextChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.OnTextPastedEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import com.facebook.xapp.messaging.composer.text.event.TextInputTypingEvent;
import com.facebook.xapp.messaging.composer.textchangelistener.event.SetTextChangedListenerEvent;
import com.facebook.xapp.messaging.composer.typingindicator.event.UserCancelTypingEvent;
import com.facebook.xapp.messaging.composer.zero.event.IsDialtoneEnabledChangeEvent;
import com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerActivateGifEvent;
import com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerEvent;
import com.facebook.xapp.messaging.contextmenu.event.ContextMenuItemImpressionEvent;
import com.facebook.xapp.messaging.contextmenu.event.ContextMenuItemTapEvent;
import com.facebook.xapp.messaging.magicwords.composer.events.MagicWordsTextChangedEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.powerups.events.PowerUpLoggingEvent;
import com.facebook.xapp.messaging.sticker.favorite.events.FavoriteLoggingEvent;
import com.facebook.xapp.messaging.sticker.favorite.events.RemoveFavoriteStickerLoggingEvent;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29973E3o extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1565$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29973E3o(Object obj, int i) {
        super(1);
        this.f1565$t = i;
        this.A00 = obj;
    }

    public static C29973E3o A00(Object obj, int i) {
        return new C29973E3o(obj, i);
    }

    private final void A01(Uri uri) {
        C24750yX.A0G(uri, 0);
        C137236bs c137236bs = (C137236bs) this.A00;
        EditAttachmentEvent editAttachmentEvent = new EditAttachmentEvent();
        editAttachmentEvent.A00 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, editAttachmentEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0223  */
    /* JADX WARN: Type inference failed for: r0v123, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v126, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.HRk] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.6sO] */
    /* JADX WARN: Type inference failed for: r0v60, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r0v71, types: [X.6vU, X.E8w] */
    /* JADX WARN: Type inference failed for: r0v74, types: [X.6vX] */
    /* JADX WARN: Type inference failed for: r1v21, types: [X.C4r] */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r2v20, types: [X.1ei] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.KzD] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.4Ig] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Long, java.lang.Number] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C147046tZ c147046tZ;
        InterfaceC30152EAm interfaceC30152EAm;
        C4s c4s;
        C146356sR c146356sR;
        Object obj2;
        Boolean bool;
        C146766t7 c146766t7;
        C146776t8 c146776t8;
        Object obj3;
        Object obj4;
        Function0 function0;
        switch (this.f1565$t) {
            case 0:
                function0 = ((C24620Bij) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 1:
                function0 = ((C24620Bij) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 2:
                C24951Bo4 c24951Bo4 = (C24951Bo4) this.A00;
                c24951Bo4.A01.BQb(c24951Bo4.A02, c24951Bo4.A00);
                return C0Es.A00;
            case 3:
                C24951Bo4 c24951Bo42 = (C24951Bo4) this.A00;
                c24951Bo42.A01.BQa(c24951Bo42.A02, c24951Bo42.A00);
                return C0Es.A00;
            case 4:
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) obj;
                C144346og c144346og = (C144346og) this.A00;
                c144346og.A04 = threadThemeInfo;
                E8I e8i = c144346og.A02;
                if (e8i != null) {
                    e8i.Czz(threadThemeInfo);
                }
                return C0Es.A00;
            case 5:
                A01((Uri) obj);
                return C0Es.A00;
            case 6:
                Uri uri = (Uri) obj;
                C24750yX.A0G(uri, 0);
                AbstractC167517se.A02((C137236bs) this.A00, new RemoveAttachmentEvent(uri));
                return C0Es.A00;
            case 7:
                Iterator it = AbstractC22355AkG.A0x(obj).iterator();
                while (it.hasNext()) {
                    AbstractC167517se.A02((C137236bs) this.A00, (ComposerEvent) it.next());
                }
                return C0Es.A00;
            case 8:
                AbstractC22352AkD.A1V(this.A00, AbstractC22360AkL.A0j(obj));
                return C0Es.A00;
            case 9:
                ComposerEvent composerEvent = (ComposerEvent) obj;
                C24750yX.A0G(composerEvent, 0);
                AbstractC167517se.A02((C137236bs) this.A00, composerEvent);
                return C0Es.A00;
            case 10:
                c147046tZ = (C147046tZ) obj;
                C4s c4s2 = (C4s) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                interfaceC30152EAm = c4s2.A0H;
                c4s = c4s2;
                c147046tZ.A00 = interfaceC30152EAm;
                c146356sR = c4s.A0o;
                obj4 = c146356sR;
                if (c146356sR != null) {
                    c147046tZ.A01 = c146356sR;
                    return new C147056ta(c147046tZ);
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 11:
            case 13:
                C149706y9 c149706y9 = (C149706y9) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                ?? r0 = abstractC22421AlL.A0a;
                obj2 = r0;
                if (r0 != 0) {
                    c149706y9.A00 = r0;
                    return new C149716yA(c149706y9);
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            case 12:
                C149636y2 c149636y2 = (C149636y2) obj;
                C6i1 c6i1 = (C6i1) this.A00;
                InterfaceC12750aj interfaceC12750aj = c6i1.A0Q;
                obj2 = interfaceC12750aj;
                if (interfaceC12750aj != null) {
                    c149636y2.A0B = interfaceC12750aj;
                    c149636y2.A03((C149666y5) c6i1.A12.getValue());
                    c149636y2.A02(c6i1.A0E);
                    c149636y2.A01(c6i1.A04);
                    c149636y2.A04 = c6i1.A0k;
                    c149636y2.A02 = c6i1.A0K();
                    c149636y2.A09 = c6i1.A0r;
                    c149636y2.A08 = c6i1.A0X();
                    return new C149696y8(c149636y2);
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            case 14:
                C27200CqV c27200CqV = (C27200CqV) obj;
                C4r c4r = (C4r) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession = c4r.A05;
                Preconditions.checkNotNull(fbUserSession);
                c27200CqV.A00 = fbUserSession;
                C146356sR c146356sR2 = c4r.A0o;
                Preconditions.checkNotNull(c146356sR2);
                c27200CqV.A01 = c146356sR2;
                return new DZC(c27200CqV);
            case 15:
                C26959CmN c26959CmN = (C26959CmN) obj;
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                c26959CmN.A00 = abstractC22421AlL2.A0i;
                return new DZK(c26959CmN);
            case 16:
                C26958CmM c26958CmM = (C26958CmM) obj;
                AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                c26958CmM.A00 = abstractC22421AlL3.A0i;
                return new DZ6(c26958CmM);
            case 17:
                C146876tI c146876tI = (C146876tI) obj;
                C4r c4r2 = (C4r) this.A00;
                ?? A0X = c4r2.A0X();
                obj2 = A0X;
                if (A0X != 0) {
                    c146876tI.A02 = A0X;
                    c146876tI.A04 = c4r2.A0a.A06.toString();
                    c146876tI.A00 = (C141056il) C273418w.A0D(c4r2.A09);
                    c146876tI.A01 = (C146886tJ) AbstractC29061Hl.A06(c4r2.A05, 83240);
                    boolean zA1X = C18N.A1X(c4r2.A0Q(), 36318196210808371L);
                    Boolean boolValueOf = Boolean.valueOf(zA1X);
                    bool = boolValueOf;
                    if (boolValueOf != null) {
                        c146876tI.A07 = zA1X;
                        return new C146896tK(c146876tI);
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            case 18:
                C146916tM c146916tM = (C146916tM) obj;
                ?? r02 = ((AbstractC22421AlL) this.A00).A0j;
                obj2 = r02;
                if (r02 != 0) {
                    c146916tM.A00 = r02;
                    return new C146926tN(c146916tM);
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            case 19:
                C147026tX c147026tX = (C147026tX) obj;
                AbstractC22421AlL abstractC22421AlL4 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                c147026tX.A01 = abstractC22421AlL4.A0a;
                return new C147036tY(c147026tX);
            case 20:
                C26951CmF c26951CmF = (C26951CmF) obj;
                C4r c4r3 = (C4r) this.A00;
                ImmutableSet immutableSet7 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession2 = c4r3.A05;
                Preconditions.checkNotNull(fbUserSession2);
                c26951CmF.A00 = fbUserSession2;
                return new C150466zO(c26951CmF);
            case 21:
                C85W c85w = (C85W) obj;
                C4r c4r4 = (C4r) this.A00;
                ImmutableSet immutableSet8 = AbstractC22421AlL.A1Z;
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) C273418w.A0D(c4r4.A0A);
                Preconditions.checkNotNull(messagingConnectionBlackoutLogger);
                c85w.A00 = messagingConnectionBlackoutLogger;
                return new C85X(c85w);
            case 22:
                c147046tZ = (C147046tZ) obj;
                ?? r1 = (C4r) this.A00;
                ImmutableSet immutableSet9 = AbstractC22421AlL.A1Z;
                interfaceC30152EAm = r1.A0K;
                c4s = r1;
                c147046tZ.A00 = interfaceC30152EAm;
                c146356sR = c4s.A0o;
                obj4 = c146356sR;
                if (c146356sR != null) {
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 23:
                C147066tb c147066tb = (C147066tb) obj;
                C4r c4r5 = (C4r) this.A00;
                ImmutableSet immutableSet10 = AbstractC22421AlL.A1Z;
                ?? A0a = c4r5.A0a();
                obj4 = A0a;
                if (A0a != 0) {
                    c147066tb.A05 = A0a;
                    ?? r03 = c4r5.A05;
                    obj2 = r03;
                    if (r03 != 0) {
                        c147066tb.A01 = r03;
                        ?? r3 = c4r5.A0u;
                        bool = r3;
                        if (r3 != 0) {
                            c147066tb.A06 = r3;
                            C146766t7 c146766t72 = (C146766t7) C273418w.A0D(c4r5.A07);
                            c146766t7 = c146766t72;
                            if (c146766t72 != null) {
                                c147066tb.A03 = c146766t72;
                                C146776t8 c146776t82 = c4r5.A0E;
                                c146776t8 = c146776t82;
                                if (c146776t82 != null) {
                                    c147066tb.A02 = c146776t82;
                                    LithoView lithoView = c4r5.A0D;
                                    obj3 = lithoView;
                                    if (lithoView != null) {
                                        c147066tb.A00 = lithoView;
                                        ThreadKey threadKey = c4r5.A0a;
                                        if (threadKey != null) {
                                            c147066tb.A04 = threadKey;
                                            return new C147096te(c147066tb);
                                        }
                                        Preconditions.checkNotNull(threadKey);
                                    } else {
                                        Preconditions.checkNotNull(obj3);
                                    }
                                } else {
                                    Preconditions.checkNotNull(c146776t8);
                                }
                            } else {
                                Preconditions.checkNotNull(c146766t7);
                            }
                        } else {
                            Preconditions.checkNotNull(bool);
                        }
                    } else {
                        Preconditions.checkNotNull(obj2);
                    }
                } else {
                    Preconditions.checkNotNull(obj4);
                }
                throw C0RU.createAndThrow();
            case 24:
                C148106vL c148106vL = (C148106vL) obj;
                ?? M416of = ImmutableList.m416of((Object) ActivateSuggested.class, (Object) ActivateStickers.class, (Object) ActivateAvatarSticker.class, (Object) ActivateGif.class, (Object) ActivateEmoji.class, (Object) ZeroAwareComposerActivateGifEvent.class);
                obj4 = M416of;
                if (M416of != 0) {
                    c148106vL.A01 = M416of;
                    C0K4 c0k4 = (C0K4) this.A00;
                    ImmutableSet immutableSet11 = AbstractC22421AlL.A1Z;
                    ?? r04 = (C148136vU) c0k4.getValue();
                    obj2 = r04;
                    if (r04 != 0) {
                        c148106vL.A00 = r04;
                        return new C148146vV(c148106vL);
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 25:
                final C148156vW c148156vW = (C148156vW) obj;
                AbstractC22421AlL abstractC22421AlL5 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet12 = AbstractC22421AlL.A1Z;
                final FbUserSession fbUserSession3 = abstractC22421AlL5.A04;
                c148156vW.A01 = new Object(fbUserSession3) { // from class: X.6vX
                    public final FbUserSession A00;

                    {
                        this.A00 = fbUserSession3;
                    }
                };
                ?? r2 = abstractC22421AlL5.A0a;
                obj4 = r2;
                if (r2 != 0) {
                    c148156vW.A00 = r2;
                    return new InterfaceC164527mK(c148156vW) { // from class: X.6vY
                        public HashSet A00;
                        public boolean A01;
                        public final ThreadKey A02;
                        public final C148166vX A03;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            C148166vX c148166vX = c148156vW.A01;
                            C148166vX c148166vX2 = c148166vX;
                            if (c148166vX != null) {
                                this.A03 = c148166vX;
                                ThreadKey threadKey2 = c148156vW.A00;
                                c148166vX2 = threadKey2;
                                if (threadKey2 != 0) {
                                    this.A02 = threadKey2;
                                    this.A00 = null;
                                    return;
                                }
                            }
                            Preconditions.checkNotNull(c148166vX2);
                            throw C0RU.createAndThrow();
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, UpdateLifetimeExpirationEvent.class, ActivateEvent.class, BackPressEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "ThreadMessageLifetimePlugin";
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
                        @Override // p000X.InterfaceC164527mK
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            C70L c70l;
                            if (composerEvent2 instanceof DataSourceComposerEvent) {
                                Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                if (obj5 instanceof C60X) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C60X c60x = (C60X) obj5;
                                    C70L c70l2 = (C70L) interfaceC1518978u.AW9(C70L.class);
                                    C24750yX.A0G(c60x, 0);
                                    C24750yX.A0G(c70l2, 1);
                                    C24750yX.A0G(capabilities, 3);
                                    if (c60x.equals(C60V.A00)) {
                                        return;
                                    }
                                    int i = (int) (((C73N) c60x.A00().A01(C73N.A02, C73N.A01)).A00 / 1000);
                                    capabilities.A00(76);
                                    c70l = new C70L(c70l2.A02, c70l2.A00, i);
                                } else {
                                    if (!(composerEvent2 instanceof ActivateEvent)) {
                                        if (composerEvent2 instanceof BackPressEvent) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            C70L c70l3 = (C70L) interfaceC1518978u.AW9(C70L.class);
                                            C24750yX.A0G(c137236bs, 0);
                                            C24750yX.A0G(c70l3, 1);
                                            if (c70l3.A02) {
                                                interfaceC1518978u.Cvj(new C70L(false, c70l3.A00, c70l3.A01));
                                                AbstractC167517se.A00(c137236bs);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C70L c70l4 = (C70L) interfaceC1518978u.AW9(C70L.class);
                                    C24750yX.A0G(c70l4, 0);
                                    if (!c70l4.A02) {
                                        return;
                                    } else {
                                        c70l = new C70L(false, c70l4.A00, c70l4.A01);
                                    }
                                }
                            }
                            interfaceC1518978u.Cvj(c70l);
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 26:
                final C148786wb c148786wb = (C148786wb) obj;
                ?? r22 = ((AbstractC22421AlL) this.A00).A0a;
                obj4 = r22;
                if (r22 != 0) {
                    c148786wb.A00 = r22;
                    return new InterfaceC164527mK(c148786wb) { // from class: X.6wc
                        public HashSet A00;
                        public boolean A01;
                        public final ThreadKey A02;

                        {
                            ThreadKey threadKey2 = c148786wb.A00;
                            if (threadKey2 == null) {
                                Preconditions.checkNotNull(threadKey2);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = threadKey2;
                            this.A00 = null;
                        }

                        public static void A00(C62112rg c62112rg, ThreadKey threadKey2, String str, String str2) {
                            c62112rg.A7f(str, str2);
                            c62112rg.A7f("thread_type", threadKey2.A12() ? "armadillo_one_to_one" : threadKey2.A11() ? "armadillo_group" : ThreadKey.A0q(threadKey2) ? "1v1" : threadKey2.A1L() ? "group" : threadKey2.A13() ? "ai_bot" : threadKey2.A14() ? AbstractC165597oP.A00(143) : threadKey2.A06.toString());
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, VoiceTranscriptionMessageActionLoggingEvent.class, SendBumpEvent.class, ContextMenuItemTapEvent.class, ContextMenuItemImpressionEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "ContextualActionLoggerPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            C62112rg c62112rgA0A;
                            String str;
                            Map map;
                            C9ZW c9zw;
                            String strA00;
                            if (composerEvent2 instanceof ContextMenuItemTapEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                ContextMenuItemTapEvent contextMenuItemTapEvent = (ContextMenuItemTapEvent) composerEvent2;
                                ThreadKey threadKey2 = this.A02;
                                C24750yX.A0I(c137236bs, contextMenuItemTapEvent);
                                C24750yX.A0G(threadKey2, 2);
                                C1NF c1nf = (C1NF) ((InterfaceC12540aG) C272118f.A01(16518));
                                C1OD c1od = C1OD.A02;
                                C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "message_action");
                                C2J9 c2j9 = C2J8.A02;
                                InterfaceC164647mX interfaceC164647mX = contextMenuItemTapEvent.A01;
                                HashMap mapA02 = c2j9.A02(threadKey2, interfaceC164647mX);
                                if (c62112rgA00.isSampled()) {
                                    C9ZB c9zb = contextMenuItemTapEvent.A00;
                                    C24750yX.A0G(c9zb, 0);
                                    switch (c9zb.ordinal()) {
                                        case 0:
                                            strA00 = "paid_partnership";
                                            break;
                                        case 1:
                                            strA00 = AnonymousClass000.A00(211);
                                            break;
                                        case 2:
                                            strA00 = "copy";
                                            break;
                                        case 3:
                                            strA00 = "delete";
                                            break;
                                        case 4:
                                            strA00 = "details";
                                            break;
                                        case 5:
                                            strA00 = "forward";
                                            break;
                                        case 6:
                                            strA00 = "more";
                                            break;
                                        case 7:
                                            strA00 = "reply";
                                            break;
                                        case 8:
                                            strA00 = "report";
                                            break;
                                        case 9:
                                            strA00 = "retry";
                                            break;
                                        case 10:
                                            strA00 = "pin";
                                            break;
                                        case 11:
                                            strA00 = "unpin";
                                            break;
                                        case 12:
                                            strA00 = "add_to_album";
                                            break;
                                        case 13:
                                            strA00 = AbstractC22351AkC.A00(49);
                                            break;
                                        case 14:
                                            strA00 = "view_artist";
                                            break;
                                        case 15:
                                            strA00 = "save_image";
                                            break;
                                        case 16:
                                            strA00 = "save_images";
                                            break;
                                        case 17:
                                            strA00 = "save_video";
                                            break;
                                        case 18:
                                            strA00 = "favorite_sticker";
                                            break;
                                        case 19:
                                            strA00 = "remove_favorite_sticker";
                                            break;
                                        case 20:
                                            strA00 = "generate_ai_sticker";
                                            break;
                                        case 21:
                                            strA00 = "generated_sticker_thumb_up";
                                            break;
                                        case 22:
                                            strA00 = "generated_sticker_thumb_down";
                                            break;
                                        case 23:
                                            strA00 = "bump";
                                            break;
                                        case 24:
                                            strA00 = "verify_keys";
                                            break;
                                        case 25:
                                            strA00 = "edit_message_tap";
                                            break;
                                        case 26:
                                            strA00 = AbstractC165597oP.A00(142);
                                            break;
                                        case 27:
                                            strA00 = AbstractC165597oP.A00(141);
                                            break;
                                        case 28:
                                            strA00 = "ai_bot_reimagine";
                                            break;
                                        case 29:
                                            strA00 = AbstractC22351AkC.A00(145);
                                            break;
                                        case 30:
                                            strA00 = "imagine_yourself";
                                            break;
                                        case 31:
                                            strA00 = "imagine_restyle_profile_picture";
                                            break;
                                        case 32:
                                            strA00 = "make_profile_picture";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                            strA00 = "message_debug";
                                            break;
                                        case 34:
                                            strA00 = "avatar";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                            strA00 = "translate";
                                            break;
                                        case 36:
                                            strA00 = "manage_subscription";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            strA00 = "ai_try_memu";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                            strA00 = "ai_share_comment";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                            strA00 = "ai_try_imagine";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                            strA00 = "ai_retake_photos";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                            strA00 = "ai_animate_this";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                            strA00 = "try_meta_ai";
                                            break;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                            strA00 = "ai_request_access";
                                            break;
                                        case 44:
                                            strA00 = "ai_share_back";
                                            break;
                                        case 45:
                                            strA00 = "transcribe_button_tap";
                                            break;
                                        case 46:
                                            strA00 = "ai_imagine_this";
                                            break;
                                        case 47:
                                            strA00 = "create_sticker";
                                            break;
                                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                            strA00 = "meta_ai_task";
                                            break;
                                        case 49:
                                            strA00 = "ai_imagine_canvas_create";
                                            break;
                                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                            strA00 = "meta_ai_l2_menu";
                                            break;
                                        case 51:
                                            strA00 = "send_to_meta_ai";
                                            break;
                                        case 52:
                                            strA00 = "ai_imagine_text_create";
                                            break;
                                        case 53:
                                            strA00 = "page_saved_reply";
                                            break;
                                        case 54:
                                            strA00 = "page_faq";
                                            break;
                                        default:
                                            throw new C0zg();
                                    }
                                    c62112rgA00.A7f("action", strA00);
                                    AbstractC93734aB.A1M(c62112rgA00, "long_tap");
                                    A00(c62112rgA00, threadKey2, "message_type", AbstractC167437sV.A00(interfaceC164647mX));
                                    c62112rgA00.A7f("mid", "NULL");
                                    AbstractC93764aE.A0v(c62112rgA00, threadKey2);
                                    c62112rgA00.A7f("recipient_id", null);
                                    c62112rgA00.A6Z("extra", mapA02);
                                    c62112rgA00.A6X("groupsize", Long.valueOf(AbstractC167437sV.A00));
                                    c62112rgA00.Beo();
                                }
                                InterfaceC164647mX interfaceC164647mX2 = contextMenuItemTapEvent.A01;
                                if (!(interfaceC164647mX2 instanceof C5WZ) && !(interfaceC164647mX2 instanceof C113945We)) {
                                    return;
                                }
                                if (!C6EI.A09(interfaceC164647mX2) && !C6EI.A0D(interfaceC164647mX2)) {
                                    return;
                                }
                                int iOrdinal = contextMenuItemTapEvent.A00.ordinal();
                                if (iOrdinal == 2) {
                                    c9zw = C9ZW.COPY_CONTENT;
                                } else if (iOrdinal == 3) {
                                    c9zw = C9ZW.DELETE;
                                } else if (iOrdinal == 5) {
                                    c9zw = C9ZW.FORWARED_MESSAGE;
                                } else if (iOrdinal != 15 && iOrdinal != 17) {
                                    return;
                                } else {
                                    c9zw = C9ZW.DOWNLOAD_TAP;
                                }
                                c62112rgA0A = AbstractC93734aB.A0K(c1od, (InterfaceC12540aG) C272118f.A01(16518), "meta_ai_client_interaction_events");
                                if (!c62112rgA0A.isSampled()) {
                                    return;
                                }
                                c62112rgA0A.A5q(c9zw, "event_type");
                                A00(c62112rgA0A, threadKey2, "thread_session_id", null);
                                c62112rgA0A.A7f("message_id", ((AbstractC187088rA) interfaceC164647mX2).A08);
                                c62112rgA0A.A7u("content_types", null);
                                Long lA04 = C6EI.A04(interfaceC164647mX2);
                                c62112rgA0A.A7f("media_id", lA04 != null ? lA04.toString() : null);
                                c62112rgA0A.A7f(AbstractC44809L6o.A00(29), null);
                                c62112rgA0A.A7u("action_type", C24750yX.A07(CNN.LONG_PRESS_MENU));
                                c62112rgA0A.A7f("response_id", C6EI.A05(interfaceC164647mX2));
                            } else {
                                if (composerEvent2 instanceof ContextMenuItemImpressionEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    ContextMenuItemImpressionEvent contextMenuItemImpressionEvent = (ContextMenuItemImpressionEvent) composerEvent2;
                                    ThreadKey threadKey3 = this.A02;
                                    C18P.A1I(contextMenuItemImpressionEvent, threadKey3);
                                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "message_action");
                                    if (!c62112rgA0A.isSampled()) {
                                        return;
                                    }
                                    C9ZB c9zb2 = contextMenuItemImpressionEvent.A00;
                                    C24750yX.A0G(c9zb2, 0);
                                    c62112rgA0A.A7f("action", c9zb2.ordinal() == 45 ? "transcribe_button_impression" : "");
                                    AbstractC93734aB.A1M(c62112rgA0A, "long_tap");
                                    A00(c62112rgA0A, threadKey3, "message_type", AbstractC167437sV.A00(contextMenuItemImpressionEvent.A01));
                                    c62112rgA0A.A7f("mid", "NULL");
                                    AbstractC93764aE.A0v(c62112rgA0A, threadKey3);
                                    map = null;
                                    c62112rgA0A.A7f("recipient_id", null);
                                } else if (composerEvent2 instanceof VoiceTranscriptionMessageActionLoggingEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    VoiceTranscriptionMessageActionLoggingEvent voiceTranscriptionMessageActionLoggingEvent = (VoiceTranscriptionMessageActionLoggingEvent) composerEvent2;
                                    ThreadKey threadKey4 = this.A02;
                                    C18P.A1I(voiceTranscriptionMessageActionLoggingEvent, threadKey4);
                                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "message_action");
                                    if (!c62112rgA0A.isSampled()) {
                                        return;
                                    }
                                    switch (voiceTranscriptionMessageActionLoggingEvent.A00.intValue()) {
                                        case 1:
                                            str = "transcribe_nux_continue";
                                            break;
                                        case 2:
                                            str = "transcription_received";
                                            break;
                                        default:
                                            str = "transcribe_nux_impression";
                                            break;
                                    }
                                    c62112rgA0A.A7f("action", str);
                                    AbstractC93734aB.A1M(c62112rgA0A, "long_tap");
                                    A00(c62112rgA0A, threadKey4, "message_type", "audio");
                                    c62112rgA0A.A7f("mid", "NULL");
                                    c62112rgA0A.A7f("error_text", voiceTranscriptionMessageActionLoggingEvent.A01);
                                    AbstractC93764aE.A0v(c62112rgA0A, threadKey4);
                                    c62112rgA0A.A7f("recipient_id", null);
                                    map = voiceTranscriptionMessageActionLoggingEvent.A02;
                                } else {
                                    if (!(composerEvent2 instanceof SendBumpEvent)) {
                                        if (composerEvent2 instanceof DataSourceComposerEvent) {
                                            Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                            if (obj5 instanceof C60X) {
                                                if (!this.A01) {
                                                    this.A01 = true;
                                                }
                                                C24750yX.A0G((C60X) obj5, 0);
                                                AbstractC167437sV.A00 = r1.A04.size() + 1;
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    ThreadKey threadKey5 = this.A02;
                                    if (!C18N.A1X(C1CO.A0B(threadKey5, 2), 36315739499538645L)) {
                                        return;
                                    }
                                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "message_action");
                                    if (!c62112rgA0A.isSampled()) {
                                        return;
                                    }
                                    c62112rgA0A.A7f("action", "bump");
                                    AbstractC93734aB.A1M(c62112rgA0A, "long_tap");
                                    A00(c62112rgA0A, threadKey5, "message_type", "NULL");
                                    c62112rgA0A.A7f("mid", "NULL");
                                    AbstractC93764aE.A0v(c62112rgA0A, threadKey5);
                                    c62112rgA0A.A7f("recipient_id", null);
                                    c62112rgA0A.A6X("groupsize", Long.valueOf(AbstractC167437sV.A00));
                                }
                                c62112rgA0A.A6Z("extra", map);
                                c62112rgA0A.A6X("groupsize", Long.valueOf(AbstractC167437sV.A00));
                            }
                            c62112rgA0A.Beo();
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 27:
                final C148806wd c148806wd = (C148806wd) obj;
                AbstractC22421AlL abstractC22421AlL6 = (AbstractC22421AlL) this.A00;
                ?? r23 = abstractC22421AlL6.A0a;
                obj4 = r23;
                if (r23 != 0) {
                    c148806wd.A00 = r23;
                    c148806wd.A01 = abstractC22421AlL6.A0v;
                    return new InterfaceC164527mK(c148806wd) { // from class: X.6we
                        public HashSet A00;
                        public boolean A01;
                        public final ThreadKey A02;
                        public final String A03;

                        {
                            ThreadKey threadKey2 = c148806wd.A00;
                            if (threadKey2 == null) {
                                Preconditions.checkNotNull(threadKey2);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = threadKey2;
                            this.A03 = c148806wd.A01;
                            this.A00 = null;
                        }

                        public static C62112rg A00(JLX jlx) {
                            InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) jlx.A00.A00.get();
                            return C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(1846));
                        }

                        @NeverInline
                        private void A01() {
                            if (this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }

                        public static void A02(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str) {
                            c62112rg.A5q(CO5.A02, "send_source");
                            c62112rg.A6X("thread_id", null);
                            c62112rg.A7f("creation_session_id", str);
                            c62112rg.A5q(anonymousClass088, "thread_type");
                            c62112rg.A0G("major_entry_point");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:30:0x012e  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static void A03(C148816we c148816we, Object obj5) {
                            long j;
                            int iOrdinal;
                            long j2;
                            c148816we.A01();
                            RemoveFavoriteStickerLoggingEvent removeFavoriteStickerLoggingEvent = (RemoveFavoriteStickerLoggingEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            C24750yX.A0G(removeFavoriteStickerLoggingEvent, 1);
                            C24750yX.A0G(threadKey2, 2);
                            C41710JmF c41710JmF = (C41710JmF) AbstractC272018e.A05(115552);
                            CKJ ckj = removeFavoriteStickerLoggingEvent.A01;
                            String str2 = ckj == CKJ.A06 ? C80E.A04 : C80E.A03;
                            Sticker sticker = removeFavoriteStickerLoggingEvent.A00;
                            C24750yX.A0G(str2, 0);
                            C24750yX.A0G(sticker, 1);
                            C24750yX.A0G(ckj, 2);
                            PrivacyContext privacyContext = c41710JmF.A01;
                            C0M4 c0m4 = c41710JmF.A00.A00;
                            long jA00 = ((C208819w8) c0m4.get()).A00(sticker);
                            String str3 = sticker.A0F;
                            if (!AbstractC184588mE.A01(str3)) {
                                str3 = "";
                            }
                            String str4 = sticker.A0D;
                            long jA002 = C41710JmF.A00(ckj);
                            c0m4.get();
                            EnumC143496nE enumC143496nE = sticker.A0A;
                            if (enumC143496nE == null) {
                                j = 5;
                            } else {
                                int iOrdinal2 = enumC143496nE.ordinal();
                                if (iOrdinal2 == 4) {
                                    j = 3;
                                } else if (iOrdinal2 == 6) {
                                    j = 4;
                                }
                            }
                            c0m4.get();
                            C2M9 c2m9 = threadKey2.A06;
                            if (c2m9 != null) {
                                iOrdinal = c2m9.ordinal();
                                if (iOrdinal == 13) {
                                    j2 = -2;
                                }
                                Object[] objArr = new Object[48];
                                System.arraycopy(new Object[]{22, 0L, (byte) 0, null, 3, 0L, (byte) 1, str2, 0, 0L, (byte) 0, Long.valueOf(jA00), 24, 0L, (byte) 0, null, 3, 0L, (byte) 0, str3, 3, 0L, (byte) 1, str4, 3, 0L, (byte) 0}, 0, objArr, 0, 27);
                                System.arraycopy(new Object[]{null, 3, 0L, (byte) 0, null, 0, 0L, (byte) 1, Long.valueOf(jA002), 0, 0L, (byte) 0, Long.valueOf(j), 22, 0L, (byte) 0, null, 0, 0L, (byte) 0, Long.valueOf(j2)}, 0, objArr, 27, 21);
                                TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 12, objArr, C7WH.A00);
                            }
                            iOrdinal = -1;
                            j2 = -1;
                            if (iOrdinal != 12) {
                                if (iOrdinal == 0) {
                                    j2 = 1;
                                } else if (iOrdinal == 1) {
                                    j2 = 2;
                                }
                            }
                            Object[] objArr2 = new Object[48];
                            System.arraycopy(new Object[]{22, 0L, (byte) 0, null, 3, 0L, (byte) 1, str2, 0, 0L, (byte) 0, Long.valueOf(jA00), 24, 0L, (byte) 0, null, 3, 0L, (byte) 0, str3, 3, 0L, (byte) 1, str4, 3, 0L, (byte) 0}, 0, objArr2, 0, 27);
                            System.arraycopy(new Object[]{null, 3, 0L, (byte) 0, null, 0, 0L, (byte) 1, Long.valueOf(jA002), 0, 0L, (byte) 0, Long.valueOf(j), 22, 0L, (byte) 0, null, 0, 0L, (byte) 0, Long.valueOf(j2)}, 0, objArr2, 27, 21);
                            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 12, objArr2, C7WH.A00);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:30:0x012e  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static void A04(C148816we c148816we, Object obj5) {
                            long j;
                            int iOrdinal;
                            long j2;
                            c148816we.A01();
                            FavoriteLoggingEvent favoriteLoggingEvent = (FavoriteLoggingEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            C24750yX.A0G(favoriteLoggingEvent, 1);
                            C24750yX.A0G(threadKey2, 2);
                            C41710JmF c41710JmF = (C41710JmF) AbstractC272018e.A05(115552);
                            CKJ ckj = favoriteLoggingEvent.A01;
                            String str2 = ckj == CKJ.A06 ? C80E.A04 : C80E.A03;
                            Sticker sticker = favoriteLoggingEvent.A00;
                            C24750yX.A0G(str2, 0);
                            C24750yX.A0G(sticker, 1);
                            C24750yX.A0G(ckj, 2);
                            PrivacyContext privacyContext = c41710JmF.A01;
                            C0M4 c0m4 = c41710JmF.A00.A00;
                            long jA00 = ((C208819w8) c0m4.get()).A00(sticker);
                            String str3 = sticker.A0F;
                            if (!AbstractC184588mE.A01(str3)) {
                                str3 = "";
                            }
                            String str4 = sticker.A0D;
                            long jA002 = C41710JmF.A00(ckj);
                            c0m4.get();
                            EnumC143496nE enumC143496nE = sticker.A0A;
                            if (enumC143496nE == null) {
                                j = 5;
                            } else {
                                int iOrdinal2 = enumC143496nE.ordinal();
                                if (iOrdinal2 == 4) {
                                    j = 3;
                                } else if (iOrdinal2 == 6) {
                                    j = 4;
                                }
                            }
                            c0m4.get();
                            C2M9 c2m9 = threadKey2.A06;
                            if (c2m9 != null) {
                                iOrdinal = c2m9.ordinal();
                                if (iOrdinal == 13) {
                                    j2 = -2;
                                }
                                Object[] objArr = new Object[48];
                                System.arraycopy(new Object[]{22, 0L, (byte) 0, null, 3, 0L, (byte) 1, str2, 0, 0L, (byte) 0, Long.valueOf(jA00), 24, 0L, (byte) 0, null, 3, 0L, (byte) 0, str3, 3, 0L, (byte) 1, str4, 3, 0L, (byte) 0}, 0, objArr, 0, 27);
                                System.arraycopy(new Object[]{null, 3, 0L, (byte) 0, null, 0, 0L, (byte) 1, Long.valueOf(jA002), 0, 0L, (byte) 0, Long.valueOf(j), 22, 0L, (byte) 0, null, 0, 0L, (byte) 0, Long.valueOf(j2)}, 0, objArr, 27, 21);
                                TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 12, objArr, C7WG.A00);
                            }
                            iOrdinal = -1;
                            j2 = -1;
                            if (iOrdinal != 12) {
                                if (iOrdinal == 0) {
                                    j2 = 1;
                                } else if (iOrdinal == 1) {
                                    j2 = 2;
                                }
                            }
                            Object[] objArr2 = new Object[48];
                            System.arraycopy(new Object[]{22, 0L, (byte) 0, null, 3, 0L, (byte) 1, str2, 0, 0L, (byte) 0, Long.valueOf(jA00), 24, 0L, (byte) 0, null, 3, 0L, (byte) 0, str3, 3, 0L, (byte) 1, str4, 3, 0L, (byte) 0}, 0, objArr2, 0, 27);
                            System.arraycopy(new Object[]{null, 3, 0L, (byte) 0, null, 0, 0L, (byte) 1, Long.valueOf(jA002), 0, 0L, (byte) 0, Long.valueOf(j), 22, 0L, (byte) 0, null, 0, 0L, (byte) 0, Long.valueOf(j2)}, 0, objArr2, 27, 21);
                            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 12, objArr2, C7WG.A00);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static void A05(C148816we c148816we, Object obj5) {
                            String str;
                            EnumC198459Zb enumC198459ZbA00;
                            c148816we.A01();
                            StickerImpressionEvent stickerImpressionEvent = (StickerImpressionEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str2 = C80E.A00;
                            C18P.A1I(stickerImpressionEvent, threadKey2);
                            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey2);
                            String str3 = C80E.A04;
                            COR cor = stickerImpressionEvent.A02;
                            switch (cor.ordinal()) {
                                case 2:
                                    if (C80E.A04(threadKey2)) {
                                        Set set = C80E.A06;
                                        Sticker sticker = stickerImpressionEvent.A01;
                                        if (set.add(sticker.A0D)) {
                                            C87D c87d = (C87D) C272118f.A01(67787);
                                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c87d.A03), C18M.A00(994));
                                            if (c62112rgA0A.isSampled()) {
                                                C152677Cd c152677Cd = new C152677Cd();
                                                c152677Cd.A03("is_avatar_sticker", Boolean.valueOf(A0D(c152677Cd, c87d, sticker)));
                                                c62112rgA0A.A7h(c152677Cd, "event_data");
                                                c62112rgA0A.Beo();
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 10:
                                    str3 = C80E.A03;
                                    break;
                                case 7:
                                case 8:
                                case 9:
                                    break;
                                default:
                                    return;
                            }
                            Sticker sticker2 = stickerImpressionEvent.A01;
                            int i = stickerImpressionEvent.A00;
                            if (C24750yX.areEqual(str3, "")) {
                                return;
                            }
                            Set set2 = C80E.A05;
                            String str4 = sticker2.A0D;
                            if (set2.contains(str4)) {
                                return;
                            }
                            EnumC143496nE enumC143496nE = sticker2.A0A;
                            if (enumC143496nE != null) {
                                str = sticker2.A0F;
                                if (AbstractC202349io.A00(enumC143496nE, str) != null) {
                                    enumC198459ZbA00 = AbstractC202349io.A00(enumC143496nE, str);
                                } else {
                                    str = sticker2.A0F;
                                    enumC198459ZbA00 = AbstractC188278uD.A00(str) ? EnumC198459Zb.PAIR_AI_GENERATED : EnumC198459Zb.REGULAR;
                                }
                            }
                            if (enumC198459ZbA00 == EnumC198459Zb.REGULAR || enumC198459ZbA00 == EnumC198459Zb.PAIR_AI_GENERATED || enumC198459ZbA00 == EnumC198459Zb.CUSTOM) {
                                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                                C271918d c271918dA00 = C271918d.A00(69267);
                                C62112rg c62112rgA0A2 = C18O.A0A(interfaceC12540aGA0K, AbstractC36434HSp.A00(22));
                                if (c62112rgA0A2.isSampled()) {
                                    c62112rgA0A2.A7f("creation_session_id", str3);
                                    c62112rgA0A2.A5q(cor.ordinal() == 10 ? CO5.A0E : C80E.A01(cor), "send_source");
                                    c62112rgA0A2.A6X("absolute_position", C18N.A0l(i));
                                    c62112rgA0A2.A0D("is_download");
                                    c62112rgA0A2.A7f("item_id", (threadKey2.A15() && enumC198459ZbA00 == EnumC198459Zb.PAIR_AI_GENERATED) ? ConstantsKt.CAMERA_ID_FRONT : str4);
                                    c62112rgA0A2.A5q(enumC198459ZbA00, "sticker_type");
                                    c62112rgA0A2.A7f("item_collection_id", str);
                                    AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A2);
                                    c62112rgA0A2.A7f("format", C80E.A02(((C208809w7) c271918dA00.get()).A00(sticker2)));
                                    c62112rgA0A2.Beo();
                                }
                                set2.add(str4);
                            }
                        }

                        public static void A06(C148816we c148816we, Object obj5) {
                            C62112rg c62112rgA00;
                            EnumC26016CNq enumC26016CNq;
                            c148816we.A01();
                            EmojiLoggingEvent emojiLoggingEvent = (EmojiLoggingEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            C18P.A1I(emojiLoggingEvent, threadKey2);
                            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey2);
                            C80E.A01 = C18O.A0e();
                            switch (emojiLoggingEvent.A00.ordinal()) {
                                case 0:
                                    JLX jlx = (JLX) AbstractC272018e.A05(115345);
                                    String str2 = C80E.A01;
                                    c62112rgA00 = A00(jlx);
                                    if (c62112rgA00.isSampled()) {
                                        A02(enumC77263iLA00, c62112rgA00, str2);
                                        enumC26016CNq = EnumC26016CNq.TAB_TAP;
                                        break;
                                    } else {
                                        return;
                                    }
                                case 1:
                                    JLX jlx2 = (JLX) AbstractC272018e.A05(115345);
                                    String str3 = C80E.A04;
                                    c62112rgA00 = A00(jlx2);
                                    if (c62112rgA00.isSampled()) {
                                        A02(enumC77263iLA00, c62112rgA00, str3);
                                        enumC26016CNq = EnumC26016CNq.EXPANSION;
                                        break;
                                    } else {
                                        return;
                                    }
                                case 2:
                                    JLX jlx3 = (JLX) AbstractC272018e.A05(115345);
                                    String str4 = C80E.A04;
                                    c62112rgA00 = A00(jlx3);
                                    if (c62112rgA00.isSampled()) {
                                        A02(enumC77263iLA00, c62112rgA00, str4);
                                        enumC26016CNq = EnumC26016CNq.ITEM_LONG_PRESS;
                                        break;
                                    } else {
                                        return;
                                    }
                                case 3:
                                    JLX jlx4 = (JLX) AbstractC272018e.A05(115345);
                                    String str5 = C80E.A04;
                                    c62112rgA00 = A00(jlx4);
                                    if (c62112rgA00.isSampled()) {
                                        A02(enumC77263iLA00, c62112rgA00, str5);
                                        enumC26016CNq = EnumC26016CNq.NAVIGATION_TAP;
                                        break;
                                    } else {
                                        return;
                                    }
                                case 4:
                                    JLX jlx5 = (JLX) AbstractC272018e.A05(115345);
                                    String str6 = C80E.A01;
                                    c62112rgA00 = A00(jlx5);
                                    if (c62112rgA00.isSampled()) {
                                        A02(enumC77263iLA00, c62112rgA00, str6);
                                        enumC26016CNq = EnumC26016CNq.SCROLL;
                                        break;
                                    } else {
                                        return;
                                    }
                                case 5:
                                    JLX jlx6 = (JLX) AbstractC272018e.A05(115345);
                                    String str7 = C80E.A04;
                                    c62112rgA00 = A00(jlx6);
                                    if (c62112rgA00.isSampled()) {
                                        A02(enumC77263iLA00, c62112rgA00, str7);
                                        enumC26016CNq = EnumC26016CNq.TAP;
                                        break;
                                    } else {
                                        return;
                                    }
                                default:
                                    return;
                            }
                            c62112rgA00.A5q(enumC26016CNq, "action");
                            c62112rgA00.Beo();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static void A07(C148816we c148816we, Object obj5) {
                            C62112rg c62112rgA0A;
                            String str;
                            COS cos;
                            String str2;
                            InterfaceC12540aG interfaceC12540aG;
                            int i;
                            c148816we.A01();
                            GifLoggingEvent gifLoggingEvent = (GifLoggingEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str3 = C80E.A00;
                            C18P.A1I(gifLoggingEvent, threadKey2);
                            if (C18N.A1X(C1CO.A08(), 36315739502749945L)) {
                                EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey2);
                                switch (gifLoggingEvent.A01.ordinal()) {
                                    case 0:
                                        C80E.A02 = C18O.A0e();
                                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(497));
                                        if (c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A7f("creation_session_id", C80E.A02);
                                            c62112rgA0A.A0G("major_entry_point");
                                            c62112rgA0A.A0F("minor_entry_point");
                                            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
                                            c62112rgA0A.Beo();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(496));
                                        if (c62112rgA0A2.isSampled()) {
                                            c62112rgA0A2.A7f("creation_session_id", C80E.A02);
                                            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A2);
                                            c62112rgA0A2.Beo();
                                        }
                                        C80E.A02 = "";
                                        break;
                                    case 3:
                                        COS cos2 = gifLoggingEvent.A02;
                                        String str4 = gifLoggingEvent.A04;
                                        String str5 = gifLoggingEvent.A05;
                                        String str6 = C80E.A02;
                                        switch (cos2.ordinal()) {
                                            case 5:
                                            case 6:
                                            case 7:
                                                str6 = C80E.A04;
                                            case 0:
                                            case 1:
                                            case 2:
                                            case 3:
                                            case 4:
                                            case 8:
                                            case 9:
                                            case 10:
                                            case 11:
                                            case 12:
                                            case 13:
                                            case 14:
                                                if (!C24750yX.areEqual(str6, "")) {
                                                    InterfaceC12540aG interfaceC12540aG2 = (InterfaceC12540aG) C272118f.A01(16518);
                                                    c62112rgA0A = C1NF.A00((C1NF) interfaceC12540aG2, C1OD.A02, C18M.A00(217));
                                                    if (c62112rgA0A.isSampled()) {
                                                        c62112rgA0A.A7f("creation_session_id", str6);
                                                        c62112rgA0A.A5q(C80E.A00(cos2), "send_source");
                                                        c62112rgA0A.A7f("item_id", "");
                                                        c62112rgA0A.A7f("item_collection_id", str4);
                                                        c62112rgA0A.A5q(enumC77263iLA00, "thread_type");
                                                        c62112rgA0A.A7f("provider_source", str5);
                                                        c62112rgA0A.Beo();
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                        break;
                                    case 7:
                                        cos = gifLoggingEvent.A02;
                                        str2 = C80E.A02;
                                        interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
                                        i = 498;
                                        c62112rgA0A = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(i));
                                        if (!c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A7f("creation_session_id", str2);
                                            c62112rgA0A.A5q(C80E.A00(cos), "send_source");
                                            str = "";
                                            c62112rgA0A.A7f("item_id", "");
                                            c62112rgA0A.A7f("item_collection_id", str);
                                            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
                                            c62112rgA0A.Beo();
                                            break;
                                        }
                                        break;
                                    case 8:
                                        cos = gifLoggingEvent.A02;
                                        str2 = C80E.A02;
                                        interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
                                        i = 500;
                                        c62112rgA0A = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(i));
                                        if (!c62112rgA0A.isSampled()) {
                                        }
                                        break;
                                    case 9:
                                        COS cos3 = gifLoggingEvent.A02;
                                        str = gifLoggingEvent.A04;
                                        int i2 = gifLoggingEvent.A00;
                                        String str7 = C80E.A02;
                                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(499));
                                        if (c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A7f("creation_session_id", str7);
                                            c62112rgA0A.A5q(C80E.A00(cos3), "send_source");
                                            c62112rgA0A.A6X("absolute_position", C18N.A0l(i2));
                                            c62112rgA0A.A0E("is_download");
                                            c62112rgA0A.A7f("item_id", "");
                                            c62112rgA0A.A7f("item_collection_id", str);
                                            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
                                            c62112rgA0A.Beo();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }

                        public static void A08(C148816we c148816we, Object obj5) {
                            Set set;
                            C62112rg c62112rgA00;
                            c148816we.A01();
                            StickerLoggingEvent stickerLoggingEvent = (StickerLoggingEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            C18P.A1I(stickerLoggingEvent, threadKey2);
                            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey2);
                            switch (stickerLoggingEvent.A00.ordinal()) {
                                case 6:
                                    C80E.A03 = C18O.A0e();
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(503));
                                    if (c62112rgA0A.isSampled()) {
                                        c62112rgA0A.A7f("creation_session_id", C80E.A03);
                                        c62112rgA0A.A0G("major_entry_point");
                                        c62112rgA0A.A0F("minor_entry_point");
                                        AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
                                        c62112rgA0A.Beo();
                                    }
                                    set = C80E.A05;
                                    set.clear();
                                    break;
                                case 8:
                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(502));
                                    if (c62112rgA0A2.isSampled()) {
                                        c62112rgA0A2.A7f("creation_session_id", C80E.A03);
                                        AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A2);
                                        c62112rgA0A2.Beo();
                                    }
                                    C80E.A03 = "";
                                    break;
                                case 9:
                                    InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
                                    c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(1860));
                                    if (c62112rgA00.isSampled()) {
                                        c62112rgA00.A7f("creation_session_id", C80E.A03);
                                        c62112rgA00.A5q(enumC77263iLA00, "thread_type");
                                        c62112rgA00.Beo();
                                        break;
                                    }
                                    break;
                                case 12:
                                    C80E.A04 = C18O.A0e();
                                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(505));
                                    if (c62112rgA0A3.isSampled()) {
                                        c62112rgA0A3.A7f("creation_session_id", C80E.A04);
                                        c62112rgA0A3.A0G("major_entry_point");
                                        c62112rgA0A3.A0F("minor_entry_point");
                                        AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A3);
                                        c62112rgA0A3.Beo();
                                    }
                                    C80E.A05.clear();
                                    set = C80E.A06;
                                    set.clear();
                                    break;
                                case 13:
                                    C62112rg c62112rgA0A4 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(504));
                                    if (c62112rgA0A4.isSampled()) {
                                        c62112rgA0A4.A7f("creation_session_id", C80E.A04);
                                        AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A4);
                                        c62112rgA0A4.Beo();
                                    }
                                    ((C87D) C272118f.A01(67787)).A00 = C18O.A0e();
                                    C80E.A04 = "";
                                    break;
                                case 14:
                                    C80E.A00 = AbstractC066106z.A00().toString();
                                    InterfaceC12540aG interfaceC12540aG2 = (InterfaceC12540aG) C272118f.A01(16518);
                                    c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG2, C1OD.A02, C18M.A00(1848));
                                    if (c62112rgA00.isSampled()) {
                                        c62112rgA00.A6X("thread_id", Long.valueOf(threadKey2.A0x()));
                                        c62112rgA00.A7f("creation_session_id", C80E.A00);
                                        c62112rgA00.A5q(enumC77263iLA00, "thread_type");
                                        c62112rgA00.A5q(EnumC26025CNz.AVATAR_TAB, "selected_item");
                                        c62112rgA00.A69("major_entry_point", 5);
                                        c62112rgA00.A5q(EnumC26016CNq.TAB_TAP, "action");
                                        c62112rgA00.Beo();
                                        break;
                                    }
                                    break;
                            }
                        }

                        public static void A09(C148816we c148816we, Object obj5) {
                            c148816we.A01();
                            PowerUpLoggingEvent powerUpLoggingEvent = (PowerUpLoggingEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            C24750yX.A0G(powerUpLoggingEvent, 1);
                            C24750yX.A0G(threadKey2, 2);
                            if (C24750yX.areEqual(C80E.A04, "")) {
                                return;
                            }
                            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey2);
                            if (powerUpLoggingEvent.A01 == COM.A02) {
                                String strName = powerUpLoggingEvent.A00.name();
                                String str2 = C80E.A04;
                                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
                                C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(495));
                                if (c62112rgA00.isSampled()) {
                                    c62112rgA00.A7f("creation_session_id", str2);
                                    c62112rgA00.A5q(CO5.A0O, "send_source");
                                    c62112rgA00.A7f("item_id", strName);
                                    c62112rgA00.A7f("item_collection_id", "");
                                    c62112rgA00.A5q(enumC77263iLA00, "thread_type");
                                    c62112rgA00.Beo();
                                }
                            }
                        }

                        public static void A0A(C148816we c148816we, Object obj5, Object obj6) {
                            if (obj5 instanceof FavoriteLoggingEvent) {
                                A04(c148816we, obj5);
                                return;
                            }
                            if (obj5 instanceof RemoveFavoriteStickerLoggingEvent) {
                                A03(c148816we, obj5);
                                return;
                            }
                            if (!(obj5 instanceof SuggestedStickerClickEvent)) {
                                if (obj5 instanceof StickerClickEvent) {
                                    A0C(c148816we, obj5, obj6);
                                    return;
                                } else if (obj5 instanceof StickerImpressionEvent) {
                                    A05(c148816we, obj5);
                                    return;
                                } else {
                                    A0B(c148816we, obj5, obj6);
                                    return;
                                }
                            }
                            c148816we.A01();
                            SuggestedStickerClickEvent suggestedStickerClickEvent = (SuggestedStickerClickEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            AbstractC93764aE.A13(obj6, suggestedStickerClickEvent, threadKey2);
                            if (C24750yX.areEqual(C80E.A04, "")) {
                                return;
                            }
                            C80E.A03(AbstractC77253iK.A00(threadKey2), threadKey2, suggestedStickerClickEvent.A00, suggestedStickerClickEvent.A01, C80E.A04);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:103:0x0403  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x0413  */
                        /* JADX WARN: Removed duplicated region for block: B:107:0x0416  */
                        /* JADX WARN: Removed duplicated region for block: B:108:0x0419  */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x02a6  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static void A0B(C148816we c148816we, Object obj5, Object obj6) {
                            ThreadKey threadKey2;
                            C72M c72m;
                            String string;
                            Integer num;
                            String str;
                            String str2;
                            C62112rg c62112rgA0A;
                            C87D c87d;
                            Sticker sticker;
                            AbstractC09640Lv c7Cg;
                            boolean zA0D;
                            String str3;
                            long j;
                            String str4;
                            int i;
                            int i2;
                            if (!(obj5 instanceof MessageDraftLoggingEvent)) {
                                if (!(obj5 instanceof TextInputTypingEvent)) {
                                    if (obj5 instanceof C74n) {
                                        c148816we.A01();
                                        ThreadKey threadKey3 = c148816we.A02;
                                        String str5 = c148816we.A03;
                                        String str6 = C80E.A00;
                                        C24750yX.A0G(threadKey3, 0);
                                        C1NF c1nf = (C1NF) ((InterfaceC12540aG) C272118f.A01(16518));
                                        C1OD c1od = C1OD.A02;
                                        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "ls_1lc_feature_open");
                                        if (c62112rgA00.isSampled()) {
                                            C152787Cp c152787Cp = new C152787Cp();
                                            AbstractC93764aE.A0r(c152787Cp, threadKey3);
                                            AbstractC93754aD.A18(C72M.A0D, c152787Cp, c62112rgA00);
                                            c62112rgA00.A0G("stage");
                                            c62112rgA00.A7f("extra", "tap_in_thread");
                                            AbstractC93734aB.A1M(c62112rgA00, str5);
                                            c62112rgA00.Beo();
                                        }
                                        c62112rgA0A = C1NF.A00(c1nf, c1od, "message_send_click");
                                        if (!c62112rgA0A.isSampled()) {
                                            return;
                                        }
                                        c7Cg = new AnonymousClass817();
                                        c7Cg.A07("entry_point", "tap_in_thread");
                                        str3 = "message_send_source";
                                    } else if (obj5 instanceof UpdateSoftInput) {
                                        c148816we.A01();
                                        UpdateSoftInput updateSoftInput = (UpdateSoftInput) obj5;
                                        ThreadKey threadKey4 = c148816we.A02;
                                        string = c148816we.A03;
                                        String str7 = C80E.A00;
                                        C24750yX.A0G(updateSoftInput, 1);
                                        C24750yX.A0G(threadKey4, 2);
                                        if (!updateSoftInput.A01) {
                                            return;
                                        }
                                        c62112rgA0A = C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "ls_1lc_feature_open");
                                        if (!c62112rgA0A.isSampled()) {
                                            return;
                                        }
                                        C152787Cp c152787Cp2 = new C152787Cp();
                                        AbstractC93764aE.A0r(c152787Cp2, threadKey4);
                                        AbstractC93754aD.A18(C72M.A07, c152787Cp2, c62112rgA0A);
                                        c62112rgA0A.A0I("stage");
                                    } else {
                                        if (obj5 instanceof RemoveRecentStickerLoggingEvent) {
                                            c148816we.A01();
                                            RemoveRecentStickerLoggingEvent removeRecentStickerLoggingEvent = (RemoveRecentStickerLoggingEvent) obj5;
                                            ThreadKey threadKey5 = c148816we.A02;
                                            String str8 = C80E.A00;
                                            C24750yX.A0G(obj6, 0);
                                            C24750yX.A0G(removeRecentStickerLoggingEvent, 1);
                                            C24750yX.A0G(threadKey5, 2);
                                            if (C24750yX.areEqual(C80E.A03, "")) {
                                                return;
                                            }
                                            C208819w8 c208819w8 = (C208819w8) AbstractC272018e.A05(69530);
                                            PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
                                            C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                                            Sticker sticker2 = removeRecentStickerLoggingEvent.A00;
                                            String str9 = C80E.A03;
                                            long jA00 = c208819w8.A00(sticker2);
                                            String str10 = sticker2.A0F;
                                            String str11 = AbstractC184588mE.A01(str10) ? str10 : "";
                                            String str12 = sticker2.A0D;
                                            long j2 = CO5.A0G.mValue;
                                            EnumC143496nE enumC143496nE = sticker2.A0A;
                                            if (enumC143496nE == null) {
                                                j = 5;
                                            } else {
                                                int iOrdinal = enumC143496nE.ordinal();
                                                if (iOrdinal == 4) {
                                                    j = 3;
                                                } else if (iOrdinal == 6) {
                                                    j = 4;
                                                }
                                            }
                                            long j3 = AbstractC77253iK.A00(threadKey5).mValue;
                                            Object[] objArr = new Object[52];
                                            System.arraycopy(new Object[]{22, 0L, (byte) 0, null, 3, 0L, (byte) 1, str9, 0, 0L, (byte) 0, Long.valueOf(jA00), 24, 0L, (byte) 0, null, 24, 0L, (byte) 0, null, 3, 0L, (byte) 0, str11, 3, 0L, (byte) 1}, 0, objArr, 0, 27);
                                            System.arraycopy(new Object[]{str12, 3, 0L, (byte) 0, null, 3, 0L, (byte) 0, null, 0, 0L, (byte) 1, Long.valueOf(j2), 0, 0L, (byte) 0, Long.valueOf(j), 22, 0L, (byte) 0, null, 0, 0L, (byte) 0, Long.valueOf(j3)}, 0, objArr, 27, 25);
                                            TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextWithTransportKeyNative, 0, false, 13, objArr, C7WI.A00);
                                            return;
                                        }
                                        if (obj5 instanceof ActivateStickerSuggestionsEvent) {
                                            c148816we.A01();
                                            ActivateStickerSuggestionsEvent activateStickerSuggestionsEvent = (ActivateStickerSuggestionsEvent) obj5;
                                            ThreadKey threadKey6 = c148816we.A02;
                                            String str13 = C80E.A00;
                                            C18P.A1I(activateStickerSuggestionsEvent, threadKey6);
                                            if (!C80E.A04(threadKey6)) {
                                                return;
                                            }
                                            C87D c87d2 = (C87D) C272118f.A01(67787);
                                            String str14 = activateStickerSuggestionsEvent.A00;
                                            zA0D = activateStickerSuggestionsEvent.A01;
                                            C24750yX.A0G(str14, 0);
                                            c87d2.A02 = str14;
                                            c62112rgA0A = C18O.A0A(C273418w.A03(c87d2.A03), C18M.A00(998));
                                            if (!c62112rgA0A.isSampled()) {
                                                return;
                                            }
                                            c7Cg = new C152707Ch();
                                            c7Cg.A07("composer_session_id", c87d2.A00);
                                            c7Cg.A07(AbstractC36434HSp.A00(3), c87d2.A01);
                                            c7Cg.A07("recommendation_session_id", str14);
                                        } else {
                                            if (obj5 instanceof StickerSuggestionsHintClickEvent) {
                                                c148816we.A01();
                                                StickerSuggestionsHintClickEvent stickerSuggestionsHintClickEvent = (StickerSuggestionsHintClickEvent) obj5;
                                                ThreadKey threadKey7 = c148816we.A02;
                                                String str15 = C80E.A00;
                                                C18P.A1I(stickerSuggestionsHintClickEvent, threadKey7);
                                                if (!C80E.A04(threadKey7)) {
                                                    return;
                                                }
                                                c87d = (C87D) C272118f.A01(67787);
                                                sticker = stickerSuggestionsHintClickEvent.A00;
                                                c62112rgA0A = C18O.A0A(C273418w.A03(c87d.A03), C18M.A00(996));
                                                if (!c62112rgA0A.isSampled()) {
                                                    return;
                                                } else {
                                                    c7Cg = new C152697Cf();
                                                }
                                            } else if (obj5 instanceof StickerSuggestionsHintImpressionEvent) {
                                                c148816we.A01();
                                                StickerSuggestionsHintImpressionEvent stickerSuggestionsHintImpressionEvent = (StickerSuggestionsHintImpressionEvent) obj5;
                                                ThreadKey threadKey8 = c148816we.A02;
                                                String str16 = C80E.A00;
                                                C18P.A1I(stickerSuggestionsHintImpressionEvent, threadKey8);
                                                if (!C80E.A04(threadKey8)) {
                                                    return;
                                                }
                                                c87d = (C87D) C272118f.A01(67787);
                                                sticker = stickerSuggestionsHintImpressionEvent.A00;
                                                c62112rgA0A = C18O.A0A(C273418w.A03(c87d.A03), C18M.A00(997));
                                                if (!c62112rgA0A.isSampled()) {
                                                    return;
                                                } else {
                                                    c7Cg = new C7Cg();
                                                }
                                            } else {
                                                if (obj5 instanceof ComposerButtonLoggingEvent) {
                                                    c148816we.A01();
                                                    ComposerButtonLoggingEvent composerButtonLoggingEvent = (ComposerButtonLoggingEvent) obj5;
                                                    threadKey2 = c148816we.A02;
                                                    String str17 = C80E.A00;
                                                    C18P.A1I(composerButtonLoggingEvent, threadKey2);
                                                    c72m = composerButtonLoggingEvent.A00.ls1LCFeatureType;
                                                    string = null;
                                                } else {
                                                    if (!(obj5 instanceof HotLikeSendEvent)) {
                                                        return;
                                                    }
                                                    c148816we.A01();
                                                    HotLikeSendEvent hotLikeSendEvent = (HotLikeSendEvent) obj5;
                                                    threadKey2 = c148816we.A02;
                                                    String str18 = C80E.A00;
                                                    C18P.A1I(hotLikeSendEvent, threadKey2);
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    if (hotLikeSendEvent.A02 == null) {
                                                        String str19 = hotLikeSendEvent.A03;
                                                        str2 = (str19 != null && str19.equals("369239263222822")) ? "like" : "emoji";
                                                        if (sbA0k.length() > 0 && (num = hotLikeSendEvent.A01) != null) {
                                                            sbA0k.append("_");
                                                            switch (num.intValue()) {
                                                                case 1:
                                                                    str = "SMALL";
                                                                    break;
                                                                case 2:
                                                                    str = "MEDIUM";
                                                                    break;
                                                                case 3:
                                                                    str = "LARGE";
                                                                    break;
                                                                default:
                                                                    str = "NONE";
                                                                    break;
                                                            }
                                                            sbA0k.append(C24750yX.A04(str));
                                                        }
                                                        c72m = C72M.A06;
                                                        string = sbA0k.toString();
                                                    }
                                                    sbA0k.append(str2);
                                                    if (sbA0k.length() > 0) {
                                                        sbA0k.append("_");
                                                        switch (num.intValue()) {
                                                        }
                                                        sbA0k.append(C24750yX.A04(str));
                                                    }
                                                    c72m = C72M.A06;
                                                    string = sbA0k.toString();
                                                }
                                                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                                if (!c62112rgA0A.isSampled()) {
                                                    return;
                                                }
                                                C152787Cp c152787Cp3 = new C152787Cp();
                                                AbstractC93764aE.A0r(c152787Cp3, threadKey2);
                                                AbstractC93754aD.A18(c72m, c152787Cp3, c62112rgA0A);
                                                C62112rg.A07(c62112rgA0A, "stage", 14);
                                            }
                                            zA0D = A0D(c7Cg, c87d, sticker);
                                        }
                                        c7Cg.A03("is_avatar_sticker", Boolean.valueOf(zA0D));
                                        str3 = "event_data";
                                    }
                                    c62112rgA0A.A7h(c7Cg, str3);
                                    c62112rgA0A.Beo();
                                }
                                c148816we.A01();
                                TextInputTypingEvent textInputTypingEvent = (TextInputTypingEvent) obj5;
                                ThreadKey threadKey9 = c148816we.A02;
                                string = c148816we.A03;
                                String str20 = C80E.A00;
                                C24750yX.A0G(textInputTypingEvent, 0);
                                C24750yX.A0G(threadKey9, 1);
                                if (textInputTypingEvent.A00.intValue() != 0) {
                                    ((C87D) C272118f.A01(67787)).A01 = C18O.A0e();
                                    i = 20;
                                } else {
                                    i = 19;
                                }
                                c62112rgA0A = C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "ls_1lc_feature_open");
                                if (!c62112rgA0A.isSampled()) {
                                    return;
                                }
                                C152787Cp c152787Cp4 = new C152787Cp();
                                AbstractC93764aE.A0r(c152787Cp4, threadKey9);
                                AbstractC93754aD.A18(C72M.A07, c152787Cp4, c62112rgA0A);
                                C62112rg.A07(c62112rgA0A, "stage", i);
                                c62112rgA0A.A7f("extra", "tap_in_thread");
                                str4 = "entry_point";
                                c62112rgA0A.A7f(str4, string);
                                c62112rgA0A.Beo();
                            }
                            c148816we.A01();
                            MessageDraftLoggingEvent messageDraftLoggingEvent = (MessageDraftLoggingEvent) obj5;
                            ThreadKey threadKey10 = c148816we.A02;
                            String str21 = C80E.A00;
                            boolean zA0Q = C24750yX.A0Q(0, messageDraftLoggingEvent, threadKey10);
                            int iIntValue = messageDraftLoggingEvent.A00.intValue();
                            if (iIntValue == 0) {
                                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                if (!c62112rgA0A.isSampled()) {
                                    return;
                                }
                                C152787Cp c152787Cp5 = new C152787Cp();
                                AbstractC93764aE.A0r(c152787Cp5, threadKey10);
                                AbstractC93754aD.A18(C72M.A07, c152787Cp5, c62112rgA0A);
                                i2 = 18;
                            } else {
                                if (iIntValue != zA0Q) {
                                    throw new C0zg();
                                }
                                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                if (!c62112rgA0A.isSampled()) {
                                    return;
                                }
                                C152787Cp c152787Cp6 = new C152787Cp();
                                AbstractC93764aE.A0r(c152787Cp6, threadKey10);
                                AbstractC93754aD.A18(C72M.A07, c152787Cp6, c62112rgA0A);
                                i2 = 17;
                            }
                            C62112rg.A07(c62112rgA0A, "stage", i2);
                            string = "tap_in_thread";
                            str4 = "extra";
                            c62112rgA0A.A7f(str4, string);
                            c62112rgA0A.Beo();
                        }

                        public static void A0C(C148816we c148816we, Object obj5, Object obj6) {
                            c148816we.A01();
                            StickerClickEvent stickerClickEvent = (StickerClickEvent) obj5;
                            ThreadKey threadKey2 = c148816we.A02;
                            String str = C80E.A00;
                            AbstractC93764aE.A13(obj6, stickerClickEvent, threadKey2);
                            COR cor = stickerClickEvent.A01;
                            if (cor == COR.A0C && C80E.A04(threadKey2)) {
                                C87D c87d = (C87D) C272118f.A01(67787);
                                Sticker sticker = stickerClickEvent.A00;
                                C24750yX.A0G(sticker, 0);
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c87d.A03), C18M.A00(995));
                                if (c62112rgA0A.isSampled()) {
                                    C152687Ce c152687Ce = new C152687Ce();
                                    c152687Ce.A03("is_avatar_sticker", Boolean.valueOf(A0D(c152687Ce, c87d, sticker)));
                                    c62112rgA0A.A7h(c152687Ce, "event_data");
                                    c62112rgA0A.Beo();
                                }
                            }
                            if (C24750yX.areEqual(C80E.A03, "")) {
                                return;
                            }
                            C80E.A03(AbstractC77253iK.A00(threadKey2), threadKey2, stickerClickEvent.A00, cor, C80E.A03);
                        }

                        public static boolean A0D(AbstractC09640Lv abstractC09640Lv, C87D c87d, Sticker sticker) {
                            abstractC09640Lv.A07("composer_session_id", c87d.A00);
                            abstractC09640Lv.A07(AbstractC36434HSp.A00(3), c87d.A01);
                            abstractC09640Lv.A07("recommendation_session_id", c87d.A02);
                            return sticker.A01();
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(ComposerButtonLoggingEvent.class, HotLikeSendEvent.class, StickerClickEvent.class, ActivateStickerSuggestionsEvent.class, FavoriteLoggingEvent.class, GifLoggingEvent.class, UpdateSoftInput.class, StickerSuggestionsHintClickEvent.class, PowerUpLoggingEvent.class, EmojiLoggingEvent.class, TextInputTypingEvent.class, MessageDraftLoggingEvent.class, RemoveFavoriteStickerLoggingEvent.class, C74n.class, RemoveRecentStickerLoggingEvent.class, StickerLoggingEvent.class, StickerSuggestionsHintImpressionEvent.class, SuggestedStickerClickEvent.class, StickerImpressionEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "MsgrComposerLoggerPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            if (composerEvent2 instanceof EmojiLoggingEvent) {
                                A06(this, composerEvent2);
                                return;
                            }
                            if (composerEvent2 instanceof StickerLoggingEvent) {
                                A08(this, composerEvent2);
                                return;
                            }
                            if (composerEvent2 instanceof GifLoggingEvent) {
                                A07(this, composerEvent2);
                            } else if (composerEvent2 instanceof PowerUpLoggingEvent) {
                                A09(this, composerEvent2);
                            } else {
                                A0A(this, composerEvent2, c137236bs);
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z) {
                                return;
                            }
                            A01();
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 28:
                C148826wf c148826wf = (C148826wf) obj;
                ?? r24 = ((AbstractC22421AlL) this.A00).A0a;
                obj4 = r24;
                if (r24 != 0) {
                    c148826wf.A00 = r24;
                    return new C148836wg(c148826wf);
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 29:
                final C148846wh c148846wh = (C148846wh) obj;
                ?? r25 = ((AbstractC22421AlL) this.A00).A0a;
                obj4 = r25;
                if (r25 != 0) {
                    c148846wh.A00 = r25;
                    return new InterfaceC164527mK(c148846wh) { // from class: X.6wi
                        public HashSet A00;
                        public boolean A01;
                        public final ThreadKey A02;
                        public final C146906tL A03;

                        {
                            HashSet hashSet = new HashSet();
                            C146906tL c146906tL = new C146906tL();
                            c146906tL.A00 = hashSet;
                            this.A03 = c146906tL;
                            ThreadKey threadKey2 = c148846wh.A00;
                            if (threadKey2 == null) {
                                Preconditions.checkNotNull(threadKey2);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = threadKey2;
                            this.A00 = null;
                        }

                        private void A00() {
                            if (this.A01) {
                                return;
                            }
                            C146906tL c146906tL = this.A03;
                            C24750yX.A0G(c146906tL, 0);
                            c146906tL.A00 = Collections.newSetFromMap(new WeakHashMap());
                            this.A01 = true;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(TextChangedEventInternal.class, SetTextChangedListenerEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "TextChangeListenerPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            if (composerEvent2 instanceof SetTextChangedListenerEvent) {
                                A00();
                                SetTextChangedListenerEvent setTextChangedListenerEvent = (SetTextChangedListenerEvent) composerEvent2;
                                C146906tL c146906tL = this.A03;
                                C24750yX.A0G(setTextChangedListenerEvent, 0);
                                C24750yX.A0G(c146906tL, 1);
                                Set set = (Set) c146906tL.A00;
                                if (set != null) {
                                    set.add(setTextChangedListenerEvent.A00);
                                    return;
                                }
                                return;
                            }
                            if (composerEvent2 instanceof TextChangedEventInternal) {
                                A00();
                                ThreadKey threadKey2 = this.A02;
                                Set set2 = (Set) this.A03.A00;
                                C24750yX.A0G(threadKey2, 0);
                                C24750yX.A0G(set2, 1);
                                Iterator it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    ((C77b) it2.next()).A00.A00.A01.A1Z();
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z) {
                                return;
                            }
                            A00();
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 30:
                final C148896wm c148896wm = (C148896wm) obj;
                AbstractC22421AlL abstractC22421AlL7 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet13 = AbstractC22421AlL.A1Z;
                c148896wm.A00 = abstractC22421AlL7.A04;
                return new InterfaceC164527mK(c148896wm) { // from class: X.6wn
                    public HashSet A00;
                    public boolean A01;
                    public final FbUserSession A02;
                    public final C146906tL A03;

                    {
                        ArrayList arrayList = new ArrayList();
                        C146906tL c146906tL = new C146906tL();
                        c146906tL.A00 = arrayList;
                        this.A03 = c146906tL;
                        FbUserSession fbUserSession4 = c148896wm.A00;
                        if (fbUserSession4 == null) {
                            Preconditions.checkNotNull(fbUserSession4);
                            throw C0RU.createAndThrow();
                        }
                        this.A02 = fbUserSession4;
                        this.A00 = null;
                    }

                    @NeverInline
                    public static final ImmutableList A00(FbUserSession fbUserSession4, Capabilities capabilities, List list) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        for (Object obj5 : list) {
                            if (((C70T) obj5).A00().BaR(fbUserSession4, capabilities)) {
                                builder.add(obj5);
                            }
                        }
                        return C1C4.A01(builder);
                    }

                    public static final ImmutableList A01(Capabilities capabilities, List list) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        for (Object obj5 : list) {
                            if (capabilities.A00(((C70T) obj5).A03)) {
                                builder.add(obj5);
                            }
                        }
                        ImmutableList immutableListBuild = builder.build();
                        C24750yX.A0C(immutableListBuild);
                        return immutableListBuild;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static final void A02(FbUserSession fbUserSession4, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ActivateDrawerEvent activateDrawerEvent, C1508870h c1508870h) {
                        ComposerLoggingEvent composerLoggingEventA00;
                        C24750yX.A0I(c137236bs, fbUserSession4);
                        C24750yX.A0G(capabilities, 3);
                        C18P.A1K(activateDrawerEvent, c1508870h);
                        if (c1508870h.A01) {
                            C70P c70p = new C70P(c1508870h);
                            c70p.A01 = false;
                            interfaceC1518978u.Cvj(new C1508870h(c70p));
                            return;
                        }
                        ImmutableList immutableList = c1508870h.A00;
                        C24750yX.A0C(immutableList);
                        ImmutableList immutableListA00 = A00(fbUserSession4, capabilities, immutableList);
                        C41681s6 c41681s6 = activateDrawerEvent.A00;
                        String str = activateDrawerEvent.A01;
                        if (c41681s6 == null || str == null) {
                            boolean zIsEmpty = immutableListA00.isEmpty();
                            C70P c70p2 = new C70P(c1508870h);
                            c70p2.A01 = !zIsEmpty;
                            c70p2.A00 = immutableListA00;
                            interfaceC1518978u.Cvj(new C1508870h(c70p2));
                            if (zIsEmpty) {
                                return;
                            } else {
                                composerLoggingEventA00 = AbstractC26589CgE.A00(COK.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                            }
                        } else {
                            if (!immutableList.equals(immutableListA00)) {
                                C70P c70p3 = new C70P(c1508870h);
                                c70p3.A00(immutableListA00);
                                interfaceC1518978u.Cvj(new C1508870h(c70p3));
                            }
                            ShowComposerMenuEvent showComposerMenuEvent = new ShowComposerMenuEvent();
                            showComposerMenuEvent.A00 = c41681s6;
                            showComposerMenuEvent.A01 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            composerLoggingEventA00 = showComposerMenuEvent;
                        }
                        AbstractC167517se.A02(c137236bs, composerLoggingEventA00);
                    }

                    private void A03(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
                        if (this.A01) {
                            return;
                        }
                        C1508870h c1508870h = (C1508870h) interfaceC1518978u.AW9(C1508870h.class);
                        C146906tL c146906tL = this.A03;
                        C24750yX.A0G(c1508870h, 0);
                        C24750yX.A0G(capabilities, 2);
                        C24750yX.A0G(c146906tL, 3);
                        ImmutableList immutableList = c1508870h.A00;
                        C24750yX.A0C(immutableList);
                        c146906tL.A00 = immutableList;
                        ImmutableList immutableListA01 = A01(capabilities, immutableList);
                        if (!immutableList.equals(immutableListA01)) {
                            C70P c70p = new C70P(c1508870h);
                            c70p.A00(immutableListA01);
                            interfaceC1518978u.Cvj(new C1508870h(c70p));
                        }
                        this.A01 = true;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public /* bridge */ /* synthetic */ Set Aqu() {
                        HashSet hashSet = this.A00;
                        if (hashSet != null) {
                            return hashSet;
                        }
                        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, ActivateDrawerEvent.class, ActivateEvent.class, BackPressEvent.class));
                        this.A00 = hashSet2;
                        return hashSet2;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public String BKa() {
                        return "DrawerPlugin";
                    }

                    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
                    @Override // p000X.InterfaceC164527mK
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                        C70P c70p;
                        boolean z;
                        if (composerEvent2 instanceof DataSourceComposerEvent) {
                            Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                            if (obj5 instanceof Capabilities) {
                                A03(capabilities, interfaceC1518978u);
                                Capabilities capabilities2 = (Capabilities) obj5;
                                FbUserSession fbUserSession4 = this.A02;
                                C1508870h c1508870h = (C1508870h) interfaceC1518978u.AW9(C1508870h.class);
                                List list = (List) this.A03.A00;
                                C24750yX.A0G(capabilities2, 0);
                                C24750yX.A0G(fbUserSession4, 1);
                                C24750yX.A0G(c1508870h, 2);
                                C24750yX.A0G(list, 4);
                                boolean z2 = c1508870h.A01;
                                ImmutableList immutableListA01 = A01(capabilities2, list);
                                ImmutableList immutableListA00 = z2 ? A00(fbUserSession4, capabilities2, immutableListA01) : immutableListA01;
                                if (C24750yX.areEqual(immutableListA00, c1508870h.A00)) {
                                    return;
                                }
                                c70p = new C70P(c1508870h);
                                c70p.A00(immutableListA00);
                                if (z2) {
                                    z = true;
                                    if (immutableListA01.isEmpty()) {
                                    }
                                }
                            } else {
                                if (composerEvent2 instanceof ActivateDrawerEvent) {
                                    A03(capabilities, interfaceC1518978u);
                                    A02(this.A02, capabilities, interfaceC1518978u, c137236bs, (ActivateDrawerEvent) composerEvent2, (C1508870h) InterfaceC1518978u.A00(interfaceC1518978u, C1508870h.class));
                                    return;
                                }
                                if (!(composerEvent2 instanceof ActivateEvent)) {
                                    if (composerEvent2 instanceof BackPressEvent) {
                                        A03(capabilities, interfaceC1518978u);
                                        C1508870h c1508870h2 = (C1508870h) interfaceC1518978u.AW9(C1508870h.class);
                                        C24750yX.A0G(c137236bs, 0);
                                        C24750yX.A0G(c1508870h2, 2);
                                        if (c1508870h2.A01) {
                                            C70P c70p2 = new C70P(c1508870h2);
                                            c70p2.A01 = false;
                                            interfaceC1518978u.Cvj(new C1508870h(c70p2));
                                            AbstractC167517se.A00(c137236bs);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                A03(capabilities, interfaceC1518978u);
                                C1508870h c1508870h3 = (C1508870h) interfaceC1518978u.AW9(C1508870h.class);
                                C24750yX.A0G(c1508870h3, 1);
                                c70p = new C70P(c1508870h3);
                            }
                            z = false;
                        }
                        c70p.A01 = z;
                        interfaceC1518978u.Cvj(new C1508870h(c70p));
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                        if (z) {
                            return;
                        }
                        A03(capabilities, interfaceC1518978u);
                    }
                };
            case 31:
                final C148946wr c148946wr = (C148946wr) obj;
                AbstractC22421AlL abstractC22421AlL8 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet14 = AbstractC22421AlL.A1Z;
                c148946wr.A00 = abstractC22421AlL8.A04;
                c148946wr.A02 = abstractC22421AlL8.A0u;
                C273418w.A0G(abstractC22421AlL8.A0B);
                AbstractC165637oT.A12(C18P.A0H());
                boolean zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36321894178245034L);
                Object objValueOf = Boolean.valueOf(zA1V);
                obj4 = objValueOf;
                if (objValueOf != null) {
                    c148946wr.A03 = zA1V;
                    boolean z = abstractC22421AlL8.A18;
                    Object objValueOf2 = Boolean.valueOf(z);
                    obj2 = objValueOf2;
                    if (objValueOf2 != null) {
                        c148946wr.A04 = z;
                        ?? r32 = abstractC22421AlL8.A0a;
                        bool = r32;
                        if (r32 != 0) {
                            c148946wr.A01 = r32;
                            return new InterfaceC164527mK(c148946wr) { // from class: X.6ws
                                public HashSet A00;
                                public boolean A01;
                                public final FbUserSession A02;
                                public final ThreadKey A03;
                                public final InterfaceC90084Ig A04;
                                public final boolean A05;
                                public final boolean A06;

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    boolean z2 = c148946wr.A04;
                                    Boolean boolValueOf2 = Boolean.valueOf(z2);
                                    Boolean bool2 = boolValueOf2;
                                    if (boolValueOf2 != null) {
                                        this.A06 = z2;
                                        boolean z3 = c148946wr.A03;
                                        Boolean boolValueOf3 = Boolean.valueOf(z3);
                                        bool2 = boolValueOf3;
                                        if (boolValueOf3 != null) {
                                            this.A05 = z3;
                                            ThreadKey threadKey2 = c148946wr.A01;
                                            bool2 = threadKey2;
                                            if (threadKey2 != 0) {
                                                this.A03 = threadKey2;
                                                this.A04 = c148946wr.A02;
                                                FbUserSession fbUserSession4 = c148946wr.A00;
                                                bool2 = fbUserSession4;
                                                if (fbUserSession4 != 0) {
                                                    this.A02 = fbUserSession4;
                                                    this.A00 = null;
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(bool2);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(StickerMakerMaybeConvertAndSendEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "StickerMakerPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) throws FileNotFoundException {
                                    String path;
                                    InputStream fileInputStream;
                                    if (composerEvent2 instanceof StickerMakerMaybeConvertAndSendEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent = (StickerMakerMaybeConvertAndSendEvent) composerEvent2;
                                        FbUserSession fbUserSession4 = this.A02;
                                        InterfaceC90084Ig interfaceC90084Ig = this.A04;
                                        ThreadKey threadKey2 = this.A03;
                                        boolean z2 = this.A06;
                                        boolean z3 = this.A05;
                                        AbstractC93764aE.A13(c137236bs, stickerMakerMaybeConvertAndSendEvent, fbUserSession4);
                                        C24750yX.A0G(threadKey2, 4);
                                        if (z2) {
                                            InputContentInfoCompat inputContentInfoCompat = stickerMakerMaybeConvertAndSendEvent.A01;
                                            if ((stickerMakerMaybeConvertAndSendEvent.A00 & 1) != 0) {
                                                try {
                                                    inputContentInfoCompat.requestPermission();
                                                } catch (Exception e) {
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append("Error with requestPermission, commit content uri ");
                                                    C18960nH.A0Q("StickerMakerPluginSpec", e, AnonymousClass001.A0b(inputContentInfoCompat.getContentUri(), sbA0k));
                                                }
                                            }
                                            AbstractC272018e.A05(69417);
                                            Context context = c137236bs.A00;
                                            Uri contentUri = stickerMakerMaybeConvertAndSendEvent.A01.getContentUri();
                                            C24750yX.A0C(contentUri);
                                            String strA00 = NKH.A00(context, contentUri);
                                            if (strA00 != null) {
                                                Sticker stickerA02 = ((C139266fc) C1C7.A05(fbUserSession4, 66663)).A02(strA00);
                                                if (stickerA02 != null) {
                                                    A2h.A01(fbUserSession4, threadKey2, stickerA02, c137236bs, interfaceC90084Ig, z3);
                                                    return;
                                                }
                                                AbstractC272018e.A05(69417);
                                                Uri contentUri2 = stickerMakerMaybeConvertAndSendEvent.A01.getContentUri();
                                                C24750yX.A0C(contentUri2);
                                                SettableFuture settableFutureA0f = C18N.A0f();
                                                String scheme = contentUri2.getScheme();
                                                C2Da c2DaA01 = C2Da.A02;
                                                if (scheme != null) {
                                                    try {
                                                        if (scheme.equalsIgnoreCase("content")) {
                                                            fileInputStream = context.getContentResolver().openInputStream(contentUri2);
                                                            if (fileInputStream != null) {
                                                                c2DaA01 = ((C2E4) C2E4.A04.getValue()).A01(fileInputStream);
                                                            }
                                                        } else if (scheme.equalsIgnoreCase("file") && (path = contentUri2.getPath()) != null) {
                                                            fileInputStream = new FileInputStream(path);
                                                            c2DaA01 = ((C2E4) C2E4.A04.getValue()).A01(fileInputStream);
                                                        }
                                                    } catch (IOException e2) {
                                                        C18960nH.A0H("StickerMakerUtil", "Error parsing uri", e2);
                                                    }
                                                }
                                                if (c2DaA01 == C2E0.A08 || c2DaA01 == C2E0.A0B) {
                                                    C2DT c2dt = (C2DT) C272118f.A01(32785);
                                                    Executor executorA1F = AbstractC93734aB.A1F(16436);
                                                    C2C8 c2c8 = new C2C8(new C2CA());
                                                    C2F8 c2f8A01 = C2F8.A01(contentUri2);
                                                    c2f8A01.A04 = c2c8;
                                                    c2dt.A09(c2f8A01.A04(), CallerContext.A0B("StickerMakerUtil")).DDv(new IE8(settableFutureA0f, fbUserSession4, 3), executorA1F);
                                                } else {
                                                    settableFutureA0f.set(false);
                                                }
                                                C1E6.A0E(new AOW(fbUserSession4, fbUserSession4, threadKey2, c137236bs, c137236bs, stickerMakerMaybeConvertAndSendEvent, stickerMakerMaybeConvertAndSendEvent, interfaceC90084Ig, strA00, z3), settableFutureA0f, AbstractC93734aB.A1F(16440));
                                                return;
                                            }
                                            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                                        }
                                        A2h.A02(c137236bs, stickerMakerMaybeConvertAndSendEvent);
                                    }
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z2) {
                                    if (z2 || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(bool);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 32:
                final C149016wy c149016wy = (C149016wy) obj;
                AbstractC22421AlL abstractC22421AlL9 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet15 = AbstractC22421AlL.A1Z;
                C877146l c877146l = (C877146l) C273418w.A0D(abstractC22421AlL9.A0M);
                obj4 = c877146l;
                if (c877146l != null) {
                    c149016wy.A02 = c877146l;
                    c149016wy.A03 = true;
                    ThreadKey threadKey2 = abstractC22421AlL9.A0a;
                    obj2 = threadKey2;
                    if (threadKey2 != null) {
                        c149016wy.A01 = threadKey2;
                        long jA0B = C18N.A0B(((C79553mp) AbstractC29061Hl.A06(abstractC22421AlL9.A04, 68591)).A00, 72624714405512909L);
                        ?? ValueOf = Long.valueOf(jA0B > 0 ? jA0B : 3000L);
                        bool = ValueOf;
                        if (ValueOf != 0) {
                            c149016wy.A00 = ValueOf.longValue();
                            return new InterfaceC164527mK(c149016wy) { // from class: X.6wz
                                public HashSet A00;
                                public boolean A01;
                                public final long A02;
                                public final ThreadKey A03;
                                public final C877146l A04;
                                public final C146906tL A05;
                                public final C146906tL A06;
                                public final C146906tL A07;
                                public final boolean A08;

                                {
                                    C146906tL c146906tL = new C146906tL();
                                    c146906tL.A00 = false;
                                    this.A05 = c146906tL;
                                    this.A06 = new C146906tL();
                                    C146906tL c146906tL2 = new C146906tL();
                                    c146906tL2.A00 = "";
                                    this.A07 = c146906tL2;
                                    ThreadKey threadKey3 = c149016wy.A01;
                                    Object obj5 = threadKey3;
                                    if (threadKey3 != null) {
                                        this.A03 = threadKey3;
                                        long j = c149016wy.A00;
                                        Object objValueOf3 = Long.valueOf(j);
                                        obj5 = objValueOf3;
                                        if (objValueOf3 != null) {
                                            this.A02 = j;
                                            C877146l c877146l2 = c149016wy.A02;
                                            obj5 = c877146l2;
                                            if (c877146l2 != null) {
                                                this.A04 = c877146l2;
                                                boolean z2 = c149016wy.A03;
                                                Object objValueOf4 = Boolean.valueOf(z2);
                                                obj5 = objValueOf4;
                                                if (objValueOf4 != null) {
                                                    this.A08 = z2;
                                                    this.A00 = null;
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(obj5);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, PauseActivityEvent.class, C74n.class, UserCancelTypingEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "SdkTypingIndicatorChatStatePlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                                    C877146l c877146l2;
                                    boolean z2;
                                    ScheduledExecutorService scheduledExecutorService;
                                    String str;
                                    Object objA02;
                                    if (composerEvent2 instanceof DataSourceComposerEvent) {
                                        Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                        if (obj5 instanceof C60X) {
                                            C60X c60x = (C60X) obj5;
                                            C146906tL c146906tL = this.A05;
                                            C24750yX.A0G(c60x, 0);
                                            C24750yX.A0G(c146906tL, 1);
                                            if (c60x.equals(C60V.A00)) {
                                                return;
                                            }
                                            c146906tL.A00 = Boolean.valueOf(((C73V) c60x.A00().A01(C73V.A02, C73V.A01)).A00);
                                            return;
                                        }
                                    }
                                    if (composerEvent2 instanceof PauseActivityEvent) {
                                        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                                        c877146l2 = this.A04;
                                        z2 = this.A08;
                                        C146906tL c146906tL2 = this.A05;
                                        C146906tL c146906tL3 = this.A07;
                                        C146906tL c146906tL4 = this.A06;
                                        C24750yX.A0G(anonymousClass705, 0);
                                        C24750yX.A0G(c877146l2, 1);
                                        C24750yX.A0G(c146906tL2, 3);
                                        C24750yX.A0G(c146906tL3, 4);
                                        C24750yX.A0G(c146906tL4, 5);
                                        if (C24750yX.areEqual(c146906tL2.A00, true) || !anonymousClass705.A03) {
                                            return;
                                        }
                                        scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
                                        str = (String) c146906tL3.A02();
                                        objA02 = c146906tL4.A02();
                                    } else {
                                        if (!(composerEvent2 instanceof C74n) && !(composerEvent2 instanceof UserCancelTypingEvent)) {
                                            return;
                                        }
                                        c877146l2 = this.A04;
                                        z2 = this.A08;
                                        C146906tL c146906tL5 = this.A05;
                                        C146906tL c146906tL6 = this.A07;
                                        C146906tL c146906tL7 = this.A06;
                                        C24750yX.A0G(c877146l2, 0);
                                        C24750yX.A0G(c146906tL5, 2);
                                        C24750yX.A0G(c146906tL6, 3);
                                        C24750yX.A0G(c146906tL7, 4);
                                        if (C24750yX.areEqual(c146906tL5.A00, true)) {
                                            return;
                                        }
                                        scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
                                        Object objA022 = c146906tL6.A00;
                                        if (objA022 == null) {
                                            objA022 = c146906tL6.A02();
                                        }
                                        str = (String) objA022;
                                        objA02 = c146906tL7.A00;
                                        if (objA02 == null) {
                                            objA02 = c146906tL7.A02();
                                        }
                                    }
                                    C1511571n c1511571n = (C1511571n) objA02;
                                    if (z2) {
                                        scheduledExecutorService.schedule(new RunnableC1511671o(c877146l2, str, false), 0L, TimeUnit.MILLISECONDS);
                                    } else {
                                        c877146l2.A0J(str, false);
                                    }
                                    ScheduledFuture scheduledFuture = c1511571n.A00;
                                    if (scheduledFuture != null) {
                                        scheduledFuture.cancel(false);
                                    }
                                    c1511571n.A00 = null;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z2) {
                                    if (this.A01) {
                                        return;
                                    }
                                    AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                                    ThreadKey threadKey3 = this.A03;
                                    boolean z3 = this.A08;
                                    long j = this.A02;
                                    C877146l c877146l2 = this.A04;
                                    C146906tL c146906tL = this.A05;
                                    C146906tL c146906tL2 = this.A07;
                                    C146906tL c146906tL3 = this.A06;
                                    C24750yX.A0G(anonymousClass705, 0);
                                    C24750yX.A0G(threadKey3, 1);
                                    C24750yX.A0G(c877146l2, 5);
                                    C24750yX.A0G(c146906tL, 6);
                                    C24750yX.A0G(c146906tL2, 7);
                                    C24750yX.A0G(c146906tL3, 8);
                                    c146906tL.A00 = false;
                                    C1510771f c1510771f = anonymousClass705.A00;
                                    if (c1510771f == null) {
                                        C18960nH.A0E("SdkTypingIndicatorChatStatePluginSpec", "compositeTextWatcher is null");
                                    } else {
                                        C273418w c273418wA00 = C273518x.A00(65750);
                                        C112785Qg c112785Qg = (C112785Qg) C272118f.A01(68564);
                                        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
                                        c146906tL2.A00 = c112785Qg.A01(threadKey3);
                                        Object objA02 = c146906tL2.A00;
                                        if (objA02 == null) {
                                            objA02 = c146906tL2.A02();
                                        }
                                        C1511571n c1511571n = new C1511571n(c273418wA00, c877146l2, c146906tL, (String) objA02, scheduledExecutorService, j, z3);
                                        c146906tL3.A00 = c1511571n;
                                        c1510771f.A00(c1511571n);
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(bool);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                final C6x0 c6x0 = (C6x0) obj;
                AbstractC22421AlL abstractC22421AlL10 = (AbstractC22421AlL) this.A00;
                int iCsH = abstractC22421AlL10.A0Z().A03.CsH(C0RG.A0a);
                Object objValueOf3 = Integer.valueOf(iCsH);
                obj4 = objValueOf3;
                if (objValueOf3 != null) {
                    c6x0.A00 = iCsH;
                    C146356sR c146356sR3 = abstractC22421AlL10.A0o;
                    obj2 = c146356sR3;
                    if (c146356sR3 != null) {
                        c6x0.A04 = c146356sR3;
                        final ?? r33 = abstractC22421AlL10.A0a;
                        bool = r33;
                        if (r33 != 0) {
                            c6x0.A01 = r33;
                            boolean z2 = true;
                            if (!r33.A1S()) {
                                boolean z3 = r33.A13() ? false : true;
                                ?? ValueOf2 = Boolean.valueOf(z3);
                                c146766t7 = ValueOf2;
                                if (ValueOf2 != 0) {
                                    c6x0.A07 = ValueOf2.booleanValue();
                                    if (!r33.A13() && !C18N.A1X(abstractC22421AlL10.A0Q(), 2342163760929981213L)) {
                                        z2 = false;
                                    }
                                    ?? ValueOf3 = Boolean.valueOf(z2);
                                    c146776t8 = ValueOf3;
                                    if (ValueOf3 != 0) {
                                        c6x0.A06 = ValueOf3.booleanValue();
                                        boolean zA1O = abstractC22421AlL10.A0D().A1O(r33, abstractC22421AlL10.Ae2(), AbstractC93754aD.A1Y(abstractC22421AlL10.A0P), false);
                                        Object objValueOf4 = Boolean.valueOf(zA1O);
                                        obj3 = objValueOf4;
                                        if (objValueOf4 != null) {
                                            c6x0.A05 = zA1O;
                                            final C34781ei c34781eiA0D = abstractC22421AlL10.A0D();
                                            final FbUserSession fbUserSession4 = abstractC22421AlL10.A04;
                                            c6x0.A02 = new InterfaceC164517mJ(fbUserSession4, c34781eiA0D, r33) { // from class: X.6x3
                                                public final FbUserSession A00;
                                                public final C34781ei A01;
                                                public final ThreadKey A02;

                                                {
                                                    C24750yX.A0G(c34781eiA0D, 1);
                                                    this.A01 = c34781eiA0D;
                                                    this.A00 = fbUserSession4;
                                                    this.A02 = r33;
                                                }

                                                @Override // p000X.InterfaceC164517mJ
                                                public boolean Alo() {
                                                    FbUserSession fbUserSession5 = this.A00;
                                                    ThreadKey threadKey3 = this.A02;
                                                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                    if (C34781ei.A0d(fbUserSession5)) {
                                                        return false;
                                                    }
                                                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(threadKey3.A13() ? 36324067430716574L : 36324067430782111L);
                                                }

                                                @Override // p000X.InterfaceC164517mJ
                                                public boolean Als() {
                                                    return !C34781ei.A0d(this.A00) && C18N.A1X(C1CO.A03(), 72341096239274486L);
                                                }

                                                @Override // p000X.InterfaceC164517mJ
                                                public boolean Alt() {
                                                    if (C34781ei.A0d(this.A00)) {
                                                        return false;
                                                    }
                                                    return ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72341096239340023L);
                                                }

                                                @Override // p000X.InterfaceC164517mJ
                                                public boolean Alu() {
                                                    return !C34781ei.A0d(this.A00) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341096239208949L);
                                                }
                                            };
                                            c6x0.A03 = abstractC22421AlL10.A0n;
                                            return new InterfaceC164527mK(c6x0) { // from class: X.6x4
                                                public C0M4 A00;
                                                public HashSet A01;
                                                public boolean A02;
                                                public final InterfaceC164517mJ A03;
                                                public final int A05;
                                                public final ThreadKey A06;
                                                public final InterfaceC163937lJ A07;
                                                public final EBO A0A;
                                                public final boolean A0B;
                                                public final boolean A0C;
                                                public final boolean A0D;
                                                public final C146906tL A09 = new C146906tL();
                                                public final C146906tL A08 = new C146906tL();
                                                public final C146906tL A04 = new C146906tL();

                                                {
                                                    boolean z4 = c6x0.A07;
                                                    Object objValueOf5 = Boolean.valueOf(z4);
                                                    Object obj5 = objValueOf5;
                                                    if (objValueOf5 != null) {
                                                        this.A0D = z4;
                                                        boolean z5 = c6x0.A06;
                                                        Object objValueOf6 = Boolean.valueOf(z5);
                                                        obj5 = objValueOf6;
                                                        if (objValueOf6 != null) {
                                                            this.A0C = z5;
                                                            this.A07 = c6x0.A03;
                                                            EBO ebo = c6x0.A04;
                                                            obj5 = ebo;
                                                            if (ebo != null) {
                                                                this.A0A = ebo;
                                                                int i = c6x0.A00;
                                                                Object objValueOf7 = Integer.valueOf(i);
                                                                obj5 = objValueOf7;
                                                                if (objValueOf7 != null) {
                                                                    this.A05 = i;
                                                                    ThreadKey threadKey3 = c6x0.A01;
                                                                    obj5 = threadKey3;
                                                                    if (threadKey3 != null) {
                                                                        this.A06 = threadKey3;
                                                                        boolean z6 = c6x0.A05;
                                                                        Object objValueOf8 = Boolean.valueOf(z6);
                                                                        obj5 = objValueOf8;
                                                                        if (objValueOf8 != null) {
                                                                            this.A0B = z6;
                                                                            this.A03 = c6x0.A02;
                                                                            this.A01 = null;
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Preconditions.checkNotNull(obj5);
                                                    throw C0RU.createAndThrow();
                                                }

                                                @Override // p000X.InterfaceC164527mK
                                                public /* bridge */ /* synthetic */ Set Aqu() {
                                                    HashSet hashSet = this.A01;
                                                    if (hashSet != null) {
                                                        return hashSet;
                                                    }
                                                    HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, OnTextPastedEvent.class, SelectCompletionEvent.class, AfterTextChangedEvent.class, TextChangedEventInternal.class, BackPressEvent.class));
                                                    this.A01 = hashSet2;
                                                    return hashSet2;
                                                }

                                                @Override // p000X.InterfaceC164527mK
                                                public String BKa() {
                                                    return "MentionsPlugin";
                                                }

                                                /* JADX WARN: Removed duplicated region for block: B:114:0x0321  */
                                                /* JADX WARN: Removed duplicated region for block: B:116:0x0327  */
                                                /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
                                                /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
                                                @Override // p000X.InterfaceC164527mK
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                                                    ComposerEvent composerEventA00;
                                                    CharSequence charSequenceA0A;
                                                    if (composerEvent2 instanceof BackPressEvent) {
                                                        C70M c70m = (C70M) interfaceC1518978u.AW9(C70M.class);
                                                        C146906tL c146906tL = this.A08;
                                                        C24750yX.A0G(c137236bs, 0);
                                                        C24750yX.A0G(c70m, 2);
                                                        C24750yX.A0G(c146906tL, 3);
                                                        if (c70m.A02) {
                                                            Function0 function02 = (Function0) c146906tL.A00;
                                                            if (function02 != null) {
                                                                function02.invoke();
                                                            }
                                                            c146906tL.A00 = null;
                                                            C70M.A00(interfaceC1518978u);
                                                            AbstractC167517se.A00(c137236bs);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (composerEvent2 instanceof SelectCompletionEvent) {
                                                        AbstractC149036x1.A01(this.A06, interfaceC1518978u, c137236bs, (SelectCompletionEvent) composerEvent2, (C1511871q) this.A04.A00, this.A08, this.A0A, this.A05, this.A0C);
                                                        return;
                                                    }
                                                    if (!(composerEvent2 instanceof AfterTextChangedEvent)) {
                                                        if (composerEvent2 instanceof TextChangedEventInternal) {
                                                            EBO ebo = this.A0A;
                                                            AbstractC149036x1.A00(this.A06, capabilities, c137236bs, this.A07, (C1511871q) this.A04.A00, this.A08, ebo, (C60X) this.A09.A00, this.A0D, this.A0C);
                                                            return;
                                                        }
                                                        boolean z4 = composerEvent2 instanceof DataSourceComposerEvent;
                                                        if (z4) {
                                                            Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                                            if (obj5 instanceof C60X) {
                                                                EBO ebo2 = this.A0A;
                                                                ThreadKey threadKey3 = this.A06;
                                                                boolean z5 = this.A0D;
                                                                InterfaceC163937lJ interfaceC163937lJ = this.A07;
                                                                C1511871q c1511871q = (C1511871q) this.A04.A00;
                                                                C146906tL c146906tL2 = this.A08;
                                                                C146906tL c146906tL3 = this.A09;
                                                                C60X c60x = (C60X) obj5;
                                                                C24750yX.A0G(c137236bs, 0);
                                                                C24750yX.A0G(ebo2, 1);
                                                                C24750yX.A0G(threadKey3, 2);
                                                                C24750yX.A0G(capabilities, 6);
                                                                C24750yX.A0G(c1511871q, 7);
                                                                C24750yX.A0G(c146906tL2, 8);
                                                                C24750yX.A0G(c146906tL3, 9);
                                                                C24750yX.A0G(c60x, 10);
                                                                C60X c60x2 = (C60X) c146906tL3.A00;
                                                                c146906tL3.A00 = c60x;
                                                                if (c60x2 == null || interfaceC163937lJ.D8W(c60x2, c60x)) {
                                                                    AbstractC149036x1.A00(threadKey3, capabilities, c137236bs, interfaceC163937lJ, c1511871q, c146906tL2, ebo2, c60x, z5, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                        }
                                                        if (z4) {
                                                            Object obj6 = ((DataSourceComposerEvent) composerEvent2).A00;
                                                            if (C186318pn.A00(5, obj6)) {
                                                                C70M c70m2 = (C70M) interfaceC1518978u.AW9(C70M.class);
                                                                C186318pn c186318pn = (C186318pn) obj6;
                                                                C24750yX.A0G(c137236bs, 0);
                                                                C24750yX.A0G(c70m2, 2);
                                                                C24750yX.A0G(c186318pn, 3);
                                                                ImmutableList immutableList = (ImmutableList) c186318pn.A01;
                                                                ImmutableList immutableList2 = (ImmutableList) c186318pn.A00;
                                                                if (immutableList.isEmpty() && immutableList2.isEmpty()) {
                                                                    if (c70m2.A02) {
                                                                        C70M.A00(interfaceC1518978u);
                                                                        return;
                                                                    }
                                                                    return;
                                                                } else {
                                                                    if (immutableList.equals(c70m2.A01) && C24750yX.areEqual(immutableList2, c70m2.A00)) {
                                                                        return;
                                                                    }
                                                                    ImmutableList.m410of();
                                                                    ImmutableList.m410of();
                                                                    C2N6.A07(immutableList2, "commands");
                                                                    interfaceC1518978u.Cvj(new C70M(immutableList2, immutableList, true));
                                                                    composerEventA00 = AbstractC26589CgE.A00(CON.A03, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                                                                }
                                                            }
                                                        }
                                                        if (composerEvent2 instanceof OnTextPastedEvent) {
                                                            AbstractC149036x1.A02(c137236bs, (OnTextPastedEvent) composerEvent2, this.A05);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    EBO ebo3 = this.A0A;
                                                    ThreadKey threadKey4 = this.A06;
                                                    boolean zAls = this.A0B;
                                                    boolean z6 = this.A0C;
                                                    InterfaceC164517mJ interfaceC164517mJ = this.A03;
                                                    C1511871q c1511871q2 = (C1511871q) this.A04.A00;
                                                    C70L c70l = (C70L) interfaceC1518978u.AW9(C70L.class);
                                                    C24750yX.A0G(c137236bs, 0);
                                                    C24750yX.A0G(ebo3, 1);
                                                    C24750yX.A0G(threadKey4, 2);
                                                    C24750yX.A0G(interfaceC164517mJ, 5);
                                                    C24750yX.A0G(capabilities, 6);
                                                    C24750yX.A0G(c1511871q2, 7);
                                                    C24750yX.A0G(c70l, 8);
                                                    C24750yX.A0G(C0RG.A01, 1);
                                                    if (c70l.A01 > 0) {
                                                        return;
                                                    }
                                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
                                                    FbUserSession fbUserSession5 = C19p.A07;
                                                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                                    if (!interfaceC164517mJ.Alo() && !interfaceC164517mJ.Alt()) {
                                                        return;
                                                    }
                                                    CharSequence text = ebo3.getText();
                                                    C7sY c7sYBCr = ebo3.BCr();
                                                    C24750yX.A0G(fbUserSessionA06, 0);
                                                    boolean z7 = false;
                                                    C5WC[] c5wcArr = (C5WC[]) SpannedString.valueOf(text).getSpans(0, text.length(), C5WC.class);
                                                    if (c5wcArr == null) {
                                                        C24750yX.A0F(c5wcArr);
                                                    }
                                                    EnumC134246Ry enumC134246Ry = null;
                                                    if (c5wcArr.length != 0) {
                                                        return;
                                                    }
                                                    if (AbstractC18130li.A0T(text, "/")) {
                                                        charSequenceA0A = AbstractC93744aC.A0r(text.subSequence(1, text.length()).toString());
                                                    } else if (threadKey4.A16()) {
                                                        charSequenceA0A = AbstractC18130li.A0A(text);
                                                    } else {
                                                        String strA01 = C1511871q.A01(fbUserSessionA06, c1511871q2, text, c7sYBCr.A01, z6, false);
                                                        if (strA01 != null) {
                                                            Locale locale = Locale.ROOT;
                                                            String lowerCase = strA01.toLowerCase(locale);
                                                            C24750yX.A0C(lowerCase);
                                                            String string = AbstractC18130li.A0A(lowerCase).toString();
                                                            Context context = c1511871q2.A00;
                                                            String string2 = context.getString(2132026015);
                                                            C24750yX.A0C(string2);
                                                            String lowerCase2 = string2.toLowerCase(locale);
                                                            C24750yX.A0C(lowerCase2);
                                                            boolean zEquals = string.equals(AbstractC10760Rg.A0N(lowerCase2, '@'));
                                                            String string3 = context.getString(2132026017);
                                                            C24750yX.A0C(string3);
                                                            String lowerCase3 = string3.toLowerCase(locale);
                                                            C24750yX.A0C(lowerCase3);
                                                            if (string.equals(AbstractC10760Rg.A0N(lowerCase3, '@')) && c1511871q2.A04) {
                                                                z7 = true;
                                                            }
                                                            if (zEquals || z7) {
                                                                enumC134246Ry = EnumC134246Ry.A03;
                                                                if (enumC134246Ry != EnumC134246Ry.A04 && enumC134246Ry != EnumC134246Ry.A05) {
                                                                }
                                                                C7VM c7vm = C7VM.$redex_init_class;
                                                                if (enumC134246Ry.ordinal() == 5) {
                                                                    zAls = interfaceC164517mJ.Als();
                                                                }
                                                                if (zAls) {
                                                                    return;
                                                                } else {
                                                                    composerEventA00 = new SelectCompletionEvent(new C154407Jd(enumC134246Ry, 0), true);
                                                                }
                                                            }
                                                        }
                                                        if (enumC134246Ry != EnumC134246Ry.A03) {
                                                            return;
                                                        }
                                                        C7VM c7vm2 = C7VM.$redex_init_class;
                                                        if (enumC134246Ry.ordinal() == 5) {
                                                        }
                                                        if (zAls) {
                                                        }
                                                    }
                                                    boolean zA12 = threadKey4.A12();
                                                    C24750yX.A0G(charSequenceA0A, 0);
                                                    String strA04 = c1511871q2.A04(charSequenceA0A.toString());
                                                    boolean zA0T = AbstractC18130li.A0T(charSequenceA0A, "/");
                                                    EnumC134246Ry[] enumC134246RyArrValues = EnumC134246Ry.values();
                                                    ArrayList<EnumC134246Ry> arrayListA0t = AnonymousClass001.A0t();
                                                    for (EnumC134246Ry enumC134246Ry2 : enumC134246RyArrValues) {
                                                        Integer num = enumC134246Ry2.threadCapability;
                                                        if (num == null || capabilities.A00(num.intValue())) {
                                                            arrayListA0t.add(enumC134246Ry2);
                                                        }
                                                    }
                                                    ImmutableList.Builder builder = ImmutableList.builder();
                                                    for (EnumC134246Ry enumC134246Ry3 : arrayListA0t) {
                                                        List list = enumC134246Ry3.searchStrings;
                                                        if (!(list instanceof Collection) || !list.isEmpty()) {
                                                            Iterator it2 = list.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    int iA08 = C18P.A08(it2);
                                                                    Context context2 = c1511871q2.A00;
                                                                    if (C18N.A0t(context2, iA08).length() > 0 && (!zA0T || enumC134246Ry3.allowSlashTrigger)) {
                                                                        if (!zA12 || enumC134246Ry3.allowOneToOneThread) {
                                                                            if (AbstractC93734aB.A1B(c1511871q2.A01.A04(), C18N.A0t(context2, iA08)).equals(strA04)) {
                                                                                builder.add((Object) enumC134246Ry3);
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    enumC134246Ry = (EnumC134246Ry) AbstractC12100Xa.A0V(C1C4.A01(builder));
                                                    if (enumC134246Ry != null) {
                                                        if (enumC134246Ry != EnumC134246Ry.A04) {
                                                            if (enumC134246Ry != EnumC134246Ry.A03) {
                                                            }
                                                        }
                                                        C7VM c7vm22 = C7VM.$redex_init_class;
                                                        if (enumC134246Ry.ordinal() == 5) {
                                                        }
                                                        if (zAls) {
                                                        }
                                                    } else {
                                                        if (enumC134246Ry != EnumC134246Ry.A03) {
                                                        }
                                                        C7VM c7vm222 = C7VM.$redex_init_class;
                                                        if (enumC134246Ry.ordinal() == 5) {
                                                        }
                                                        if (zAls) {
                                                        }
                                                    }
                                                    AbstractC167517se.A02(c137236bs, composerEventA00);
                                                }

                                                @Override // p000X.InterfaceC164527mK
                                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                                    if (this.A02) {
                                                        return;
                                                    }
                                                    Context context = c137236bs.A00;
                                                    this.A00 = new C271918d(context, 68985);
                                                    AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                                                    C1511771p c1511771p = (C1511771p) this.A00.get();
                                                    InterfaceC164517mJ interfaceC164517mJ = this.A03;
                                                    C146906tL c146906tL = this.A04;
                                                    C24750yX.A0G(anonymousClass705, 1);
                                                    C24750yX.A0G(c1511771p, 2);
                                                    C24750yX.A0G(interfaceC164517mJ, 3);
                                                    C24750yX.A0G(c146906tL, 4);
                                                    c146906tL.A00 = new C1511871q(context, (C1D3) C272118f.A01(16469), interfaceC164517mJ.Alu());
                                                    C1510771f c1510771f = anonymousClass705.A00;
                                                    if (c1510771f != null) {
                                                        c1510771f.A00(c1511771p);
                                                    }
                                                    this.A02 = true;
                                                }
                                            };
                                        }
                                        Preconditions.checkNotNull(obj3);
                                    }
                                    Preconditions.checkNotNull(c146776t8);
                                }
                                Preconditions.checkNotNull(c146766t7);
                            }
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(bool);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 34:
                C147306u1 c147306u1 = (C147306u1) obj;
                AbstractC22421AlL abstractC22421AlL11 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet16 = AbstractC22421AlL.A1Z;
                c147306u1.A00 = abstractC22421AlL11.A03;
                c147306u1.A01 = abstractC22421AlL11.A0f;
                return new C147326u3(c147306u1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                final C1724183j c1724183j = (C1724183j) obj;
                c1724183j.A01 = ((AbstractC22421AlL) this.A00).A0a;
                c1724183j.A00 = 60492597;
                return new InterfaceC164527mK(c1724183j) { // from class: X.83k
                    public HashSet A00;
                    public boolean A01;
                    public final int A02;
                    public final ThreadKey A03;

                    {
                        Integer numValueOf = Integer.valueOf(c1724183j.A00);
                        if (numValueOf == null) {
                            Preconditions.checkNotNull(numValueOf);
                            throw C0RU.createAndThrow();
                        }
                        this.A02 = numValueOf.intValue();
                        this.A03 = c1724183j.A01;
                        this.A00 = null;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public /* bridge */ /* synthetic */ Set Aqu() {
                        HashSet hashSet = this.A00;
                        if (hashSet != null) {
                            return hashSet;
                        }
                        HashSet hashSet2 = new HashSet(Arrays.asList(C1513672j.class, C1513872m.class));
                        this.A00 = hashSet2;
                        return hashSet2;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public String BKa() {
                        return "MessageSendEnqueueUserFlowLoggerPlugin";
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                        String strA00;
                        if (!(composerEvent2 instanceof C1513872m)) {
                            if (composerEvent2 instanceof C1513672j) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                C1513672j c1513672j = (C1513672j) composerEvent2;
                                int i = this.A02;
                                C24750yX.A0G(c1513672j, 0);
                                UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                                Iterator it2 = c1513672j.A00.iterator();
                                while (it2.hasNext()) {
                                    int iIntValue = ((Number) it2.next()).intValue();
                                    long jGenerateFlowId = userFlowLogger.generateFlowId(60502903, iIntValue);
                                    long jGenerateFlowId2 = userFlowLogger.generateFlowId(i, iIntValue);
                                    if (userFlowLogger.isOngoingFlow(jGenerateFlowId)) {
                                        userFlowLogger.flowEndSuccess(jGenerateFlowId);
                                    }
                                    if (userFlowLogger.isOngoingFlow(jGenerateFlowId2)) {
                                        userFlowLogger.flowEndSuccess(jGenerateFlowId2);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        C1513872m c1513872m = (C1513872m) composerEvent2;
                        ThreadKey threadKey3 = this.A03;
                        int i2 = this.A02;
                        C24750yX.A0G(c1513872m, 0);
                        UserFlowLogger userFlowLogger2 = (UserFlowLogger) C272118f.A01(65687);
                        if (threadKey3 != null) {
                            strA00 = ThreadKey.A0U(threadKey3);
                            if (strA00 == null) {
                                C24750yX.A0F(strA00);
                            }
                        } else {
                            strA00 = AbstractC93724aA.A00(211);
                        }
                        String str = c1513872m.A06;
                        int i3 = ((PerformanceLoggingEvent) c1513872m).A00;
                        String str2 = c1513872m.A07;
                        long jGenerateFlowId3 = userFlowLogger2.generateFlowId(60502903, i3);
                        if (userFlowLogger2.flowStartIfNotOngoing(jGenerateFlowId3, new UserFlowConfig(str2, true))) {
                            userFlowLogger2.flowAnnotateWithCrucialData(jGenerateFlowId3, "thread_type", strA00);
                            userFlowLogger2.flowAnnotateWithCrucialData(jGenerateFlowId3, "message_type", str);
                        }
                        long jGenerateFlowId4 = userFlowLogger2.generateFlowId(i2, i3);
                        if (userFlowLogger2.flowStartIfNotOngoing(jGenerateFlowId4, new UserFlowConfig(str2, true))) {
                            userFlowLogger2.flowAnnotateWithCrucialData(jGenerateFlowId4, "thread_type", strA00);
                            userFlowLogger2.flowAnnotateWithCrucialData(jGenerateFlowId4, "message_type", str);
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
            case 36:
                final C149096xA c149096xA = (C149096xA) obj;
                AbstractC22421AlL abstractC22421AlL12 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet17 = AbstractC22421AlL.A1Z;
                c149096xA.A00 = abstractC22421AlL12.A04;
                boolean zA02 = abstractC22421AlL12.A0b.A02();
                Object objValueOf5 = Boolean.valueOf(zA02);
                obj4 = objValueOf5;
                if (objValueOf5 != null) {
                    c149096xA.A01 = zA02;
                    return new InterfaceC164527mK(c149096xA) { // from class: X.6xB
                        public HashSet A00;
                        public boolean A01;
                        public final FbUserSession A02;
                        public final C146906tL A03;
                        public final C146906tL A04;
                        public final C146906tL A05;
                        public final C146906tL A06;
                        public final C146906tL A07;
                        public final C146906tL A08;
                        public final C146906tL A09;
                        public final C146906tL A0A;
                        public final boolean A0B;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            C146906tL c146906tL = new C146906tL();
                            c146906tL.A00 = false;
                            this.A0A = c146906tL;
                            this.A04 = new C146906tL();
                            C146906tL c146906tL2 = new C146906tL();
                            c146906tL2.A00 = false;
                            this.A05 = c146906tL2;
                            C146906tL c146906tL3 = new C146906tL();
                            c146906tL3.A00 = false;
                            this.A08 = c146906tL3;
                            C146906tL c146906tL4 = new C146906tL();
                            c146906tL4.A00 = false;
                            this.A09 = c146906tL4;
                            C146906tL c146906tL5 = new C146906tL();
                            c146906tL5.A00 = false;
                            this.A03 = c146906tL5;
                            C146906tL c146906tL6 = new C146906tL();
                            c146906tL6.A00 = false;
                            this.A06 = c146906tL6;
                            C146906tL c146906tL7 = new C146906tL();
                            c146906tL7.A00 = false;
                            this.A07 = c146906tL7;
                            boolean z4 = c149096xA.A01;
                            Boolean boolValueOf2 = Boolean.valueOf(z4);
                            Boolean bool2 = boolValueOf2;
                            if (boolValueOf2 != null) {
                                this.A0B = z4;
                                FbUserSession fbUserSession5 = c149096xA.A00;
                                bool2 = fbUserSession5;
                                if (fbUserSession5 != 0) {
                                    this.A02 = fbUserSession5;
                                    this.A00 = null;
                                    return;
                                }
                            }
                            Preconditions.checkNotNull(bool2);
                            throw C0RU.createAndThrow();
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(IsDialtoneEnabledChangeEvent.class, MessageSentEvent.class, ClearExternalSharePreviewEvent.class, C74n.class, UseDataFetchExternalSharePreviewEvent.class, SetExternalSharePreviewEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "ExternalSharePreviewPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            C146906tL c146906tL;
                            boolean z4;
                            boolean zValueOf;
                            C80P c80p;
                            if (composerEvent2 instanceof SetExternalSharePreviewEvent) {
                                SetExternalSharePreviewEvent setExternalSharePreviewEvent = (SetExternalSharePreviewEvent) composerEvent2;
                                C146906tL c146906tL2 = this.A08;
                                C24750yX.A0G(setExternalSharePreviewEvent, 0);
                                C24750yX.A0H(interfaceC1518978u, 1, c146906tL2);
                                if (!C18O.A1Y(c146906tL2.A00, true)) {
                                    return;
                                }
                                c80p = new C80P();
                                c80p.A01 = true;
                                c80p.A00 = setExternalSharePreviewEvent.A00;
                            } else {
                                if (!(composerEvent2 instanceof ClearExternalSharePreviewEvent)) {
                                    if (composerEvent2 instanceof UseDataFetchExternalSharePreviewEvent) {
                                        C1512071s c1512071s = (C1512071s) this.A04.A00;
                                        C146906tL c146906tL3 = this.A06;
                                        C146906tL.A01(c146906tL3, C24750yX.A0U(c1512071s, c146906tL3));
                                        Editable editable = c1512071s.A00;
                                        if (editable != null) {
                                            c1512071s.afterTextChanged(editable);
                                            return;
                                        }
                                        return;
                                    }
                                    if (composerEvent2 instanceof MessageSentEvent) {
                                        C146906tL c146906tL4 = this.A08;
                                        c146906tL = this.A05;
                                        C146906tL c146906tL5 = this.A09;
                                        C24750yX.A0G(interfaceC1518978u, 0);
                                        C24750yX.A0G(c146906tL4, 2);
                                        C24750yX.A0G(c146906tL, 3);
                                        C24750yX.A0G(c146906tL5, 4);
                                        if (!C24750yX.areEqual(c146906tL.A00, true)) {
                                            return;
                                        }
                                        zValueOf = false;
                                        c146906tL4.A00 = false;
                                        interfaceC1518978u.Cvj(new C1509470n());
                                    } else {
                                        if (composerEvent2 instanceof C74n) {
                                            c146906tL = this.A05;
                                            C24750yX.A0G(c146906tL, 0);
                                            z4 = true;
                                        } else {
                                            if (!(composerEvent2 instanceof IsDialtoneEnabledChangeEvent)) {
                                                return;
                                            }
                                            FbUserSession fbUserSession5 = this.A02;
                                            IsDialtoneEnabledChangeEvent isDialtoneEnabledChangeEvent = (IsDialtoneEnabledChangeEvent) composerEvent2;
                                            C146906tL c146906tL6 = this.A09;
                                            C146906tL c146906tL7 = this.A07;
                                            C146906tL c146906tL8 = this.A03;
                                            c146906tL = this.A06;
                                            C24750yX.A0G(fbUserSession5, 0);
                                            C18Q.A0J(1, isDialtoneEnabledChangeEvent, c146906tL6, c146906tL7, c146906tL8);
                                            InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(c146906tL, 5);
                                            boolean z5 = isDialtoneEnabledChangeEvent.A00;
                                            Boolean boolValueOf2 = Boolean.valueOf(z5);
                                            c146906tL6.A00 = boolValueOf2;
                                            z4 = true;
                                            C146906tL.A01(c146906tL7, !z5);
                                            c146906tL8.A00 = boolValueOf2;
                                            if (!z5 || !C18N.A1X(interfaceC90164IoA0B, 36322641501637873L)) {
                                                z4 = false;
                                            }
                                        }
                                        zValueOf = Boolean.valueOf(z4);
                                    }
                                    c146906tL.A00 = zValueOf;
                                    return;
                                }
                                C24750yX.A0G(interfaceC1518978u, 0);
                                c80p = new C80P();
                                c80p.A01 = false;
                            }
                            interfaceC1518978u.Cvj(new C1509470n(c80p));
                        }

                        /* JADX WARN: Removed duplicated region for block: B:8:0x0087  */
                        @Override // p000X.InterfaceC164527mK
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, final C137236bs c137236bs, boolean z4) {
                            boolean z5;
                            if (this.A01) {
                                return;
                            }
                            AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                            FbUserSession fbUserSession5 = this.A02;
                            boolean z6 = this.A0B;
                            C146906tL c146906tL = this.A04;
                            C146906tL c146906tL2 = this.A03;
                            C146906tL c146906tL3 = this.A08;
                            C146906tL c146906tL4 = this.A05;
                            C146906tL c146906tL5 = this.A09;
                            C146906tL c146906tL6 = this.A07;
                            final C146906tL c146906tL7 = this.A0A;
                            C146906tL c146906tL8 = this.A06;
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(anonymousClass705, 1);
                            C24750yX.A0G(fbUserSession5, 2);
                            C24750yX.A0G(c146906tL, 5);
                            C24750yX.A0G(c146906tL2, 6);
                            C24750yX.A0G(c146906tL3, 7);
                            C24750yX.A0G(c146906tL4, 8);
                            C24750yX.A0G(c146906tL5, 9);
                            C24750yX.A0G(c146906tL6, 10);
                            C24750yX.A0G(c146906tL7, 11);
                            C24750yX.A0G(c146906tL8, 12);
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            c146906tL4.A00 = false;
                            c146906tL3.A00 = true;
                            c146906tL7.A00 = false;
                            Boolean boolValueOf2 = Boolean.valueOf(z6);
                            c146906tL5.A00 = boolValueOf2;
                            c146906tL6.A00 = Boolean.valueOf(!z6);
                            if (z6) {
                                z5 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36322641501637873L);
                            }
                            c146906tL8.A00 = Boolean.valueOf(z5);
                            c146906tL2.A00 = boolValueOf2;
                            C1510771f c1510771f = anonymousClass705.A00;
                            C52C c52c = C52B.A06;
                            C52B c52b = new C52B(c137236bs.A00, new InterfaceC162037i5(c137236bs, c146906tL7) { // from class: X.71r
                                public final C146906tL A00;
                                public final WeakReference A01;

                                {
                                    this.A00 = c146906tL7;
                                    this.A01 = new WeakReference(c137236bs);
                                }

                                @Override // p000X.InterfaceC162037i5
                                public void ADN(C7JN c7jn) {
                                    C137236bs c137236bs2 = (C137236bs) this.A01.get();
                                    if (c137236bs2 != null) {
                                        if (c7jn == null) {
                                            AbstractC167517se.A02(c137236bs2, ClearExternalSharePreviewEvent.A03);
                                            return;
                                        }
                                        SetExternalSharePreviewEvent setExternalSharePreviewEvent = new SetExternalSharePreviewEvent();
                                        setExternalSharePreviewEvent.A00 = c7jn;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        AbstractC167517se.A02(c137236bs2, setExternalSharePreviewEvent);
                                        this.A00.A00 = AnonymousClass001.A0K();
                                    }
                                }
                            }, (FBCask) C272118f.A01(131131), (C1HD) AbstractC272018e.A05(131135), fbUserSession5);
                            if (c1510771f == null) {
                                C18960nH.A0E("ExternalSharePreviewPluginSpec", "compositeTextWatcher is null");
                            } else {
                                C273418w c273418wA00 = C273518x.A00(16494);
                                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16427);
                                CharSequence charSequenceA00 = anonymousClass705.A00();
                                C24750yX.A0C(charSequenceA00);
                                boolean z7 = charSequenceA00.length() > 0;
                                C1512071s c1512071s = new C1512071s(fbUserSession5, c52b, c273418wA00, c137236bs, c146906tL2, c146906tL3, c146906tL5, c146906tL6, c146906tL7, c146906tL8, scheduledExecutorService, AbstractC066106z.A00().hashCode());
                                c1510771f.A00(c1512071s);
                                c146906tL.A00 = c1512071s;
                                if (z7) {
                                    c1512071s.afterTextChanged(Editable.Factory.getInstance().newEditable(charSequenceA00));
                                }
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                final C149286xT c149286xT = (C149286xT) obj;
                AbstractC22421AlL abstractC22421AlL13 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet18 = AbstractC22421AlL.A1Z;
                C146376sT c146376sT = abstractC22421AlL13.A0b;
                Preconditions.checkNotNull(c146376sT);
                c149286xT.A01 = c146376sT;
                c149286xT.A00 = new C149296xU(abstractC22421AlL13.A00, abstractC22421AlL13.A0u);
                return new InterfaceC164527mK(c149286xT) { // from class: X.6xV
                    public HashSet A00;
                    public boolean A01;
                    public final C149296xU A02;
                    public final C146376sT A03;
                    public final C146906tL A04 = new C146906tL();

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        C149296xU c149296xU = c149286xT.A00;
                        C149296xU c149296xU2 = c149296xU;
                        if (c149296xU != null) {
                            this.A02 = c149296xU;
                            C146376sT c146376sT2 = c149286xT.A01;
                            c149296xU2 = c146376sT2;
                            if (c146376sT2 != 0) {
                                this.A03 = c146376sT2;
                                this.A00 = null;
                                return;
                            }
                        }
                        Preconditions.checkNotNull(c149296xU2);
                        throw C0RU.createAndThrow();
                    }

                    public static final void A00(C149296xU c149296xU, C137236bs c137236bs, ZeroAwareComposerActivateGifEvent zeroAwareComposerActivateGifEvent) {
                        C24750yX.A0I(c137236bs, zeroAwareComposerActivateGifEvent);
                        C24750yX.A0G(c149296xU, 2);
                        String strA00 = C18M.A00(54);
                        ActivateGif activateGif = zeroAwareComposerActivateGifEvent.A00;
                        C24750yX.A0G(activateGif, 2);
                        C159827eR c159827eR = new C159827eR();
                        c159827eR.A00 = activateGif;
                        c159827eR.A01 = AbstractC93734aB.A1C(c137236bs);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c149296xU.A00(c159827eR, strA00, 2132035708);
                    }

                    @NeverInline
                    public static final void A01(C149296xU c149296xU, C137236bs c137236bs, ZeroAwareComposerEvent zeroAwareComposerEvent) {
                        AbstractC93764aE.A13(c137236bs, zeroAwareComposerEvent, c149296xU);
                        String str = zeroAwareComposerEvent.A02;
                        int i = zeroAwareComposerEvent.A00;
                        ComposerEvent composerEvent2 = zeroAwareComposerEvent.A01;
                        C159827eR c159827eR = new C159827eR();
                        c159827eR.A00 = composerEvent2;
                        c159827eR.A01 = AbstractC93734aB.A1C(c137236bs);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c149296xU.A00(c159827eR, str, i);
                    }

                    @Override // p000X.InterfaceC164527mK
                    public /* bridge */ /* synthetic */ Set Aqu() {
                        HashSet hashSet = this.A00;
                        if (hashSet != null) {
                            return hashSet;
                        }
                        HashSet hashSet2 = new HashSet(Arrays.asList(DestroyActivityEvent.class, AfterThreadViewInitialRenderEvent.class, ZeroAwareComposerEvent.class, ZeroAwareComposerActivateGifEvent.class));
                        this.A00 = hashSet2;
                        return hashSet2;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public String BKa() {
                        return "ZeroPlugin";
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, final C137236bs c137236bs, ComposerEvent composerEvent2) {
                        if (composerEvent2 instanceof AfterThreadViewInitialRenderEvent) {
                            if (!this.A01) {
                                this.A01 = true;
                            }
                            C146376sT c146376sT2 = this.A03;
                            C146906tL c146906tL = this.A04;
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(c146376sT2, 1);
                            C24750yX.A0G(c146906tL, 2);
                            InterfaceC163257k9 interfaceC163257k9 = new InterfaceC163257k9(c137236bs) { // from class: X.7yW
                                public final WeakReference A00;

                                {
                                    this.A00 = new WeakReference(c137236bs);
                                }

                                @Override // p000X.InterfaceC163257k9
                                public void C0e(boolean z4) {
                                    C137236bs c137236bs2 = (C137236bs) this.A00.get();
                                    if (c137236bs2 != null) {
                                        IsDialtoneEnabledChangeEvent isDialtoneEnabledChangeEvent = new IsDialtoneEnabledChangeEvent();
                                        isDialtoneEnabledChangeEvent.A00 = z4;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        AbstractC167517se.A02(c137236bs2, isDialtoneEnabledChangeEvent);
                                    }
                                }
                            };
                            c146906tL.A00 = interfaceC163257k9;
                            c146376sT2.A01(interfaceC163257k9);
                            return;
                        }
                        if (composerEvent2 instanceof DestroyActivityEvent) {
                            if (!this.A01) {
                                this.A01 = true;
                            }
                            C146376sT c146376sT3 = this.A03;
                            C146906tL c146906tL2 = this.A04;
                            C24750yX.A0G(c146376sT3, 0);
                            C24750yX.A0G(c146906tL2, 1);
                            Object obj5 = c146906tL2.A00;
                            if (obj5 != null) {
                                c146376sT3.A06.remove(obj5);
                                c146376sT3.A02.DGl();
                                return;
                            }
                            return;
                        }
                        if (composerEvent2 instanceof ZeroAwareComposerActivateGifEvent) {
                            if (!this.A01) {
                                this.A01 = true;
                            }
                            A00(this.A02, c137236bs, (ZeroAwareComposerActivateGifEvent) composerEvent2);
                            return;
                        }
                        if (composerEvent2 instanceof ZeroAwareComposerEvent) {
                            if (!this.A01) {
                                this.A01 = true;
                            }
                            A01(this.A02, c137236bs, (ZeroAwareComposerEvent) composerEvent2);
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
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                final C149346xZ c149346xZ = (C149346xZ) obj;
                ThreadKey threadKey3 = ((AbstractC22421AlL) this.A00).A0a;
                obj4 = threadKey3;
                if (threadKey3 != null) {
                    c149346xZ.A00 = threadKey3;
                    return new InterfaceC164527mK(c149346xZ) { // from class: X.6xa
                        public HashSet A00;
                        public boolean A01;
                        public final C146906tL A02 = new C146906tL();
                        public final ThreadKey A03;

                        {
                            ThreadKey threadKey4 = c149346xZ.A00;
                            if (threadKey4 == null) {
                                Preconditions.checkNotNull(threadKey4);
                                throw C0RU.createAndThrow();
                            }
                            this.A03 = threadKey4;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "CutoverThreadLoggingPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            if (composerEvent2 instanceof DataSourceComposerEvent) {
                                Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                if (obj5 instanceof C60X) {
                                    if (!this.A01) {
                                        C146906tL c146906tL = this.A02;
                                        C24750yX.A0G(c146906tL, 0);
                                        c146906tL.A00 = new AtomicBoolean(false);
                                        this.A01 = true;
                                    }
                                    ThreadKey threadKey4 = this.A03;
                                    C60X c60x = (C60X) obj5;
                                    AtomicBoolean atomicBoolean = (AtomicBoolean) this.A02.A00;
                                    C24750yX.A0G(threadKey4, 0);
                                    C24750yX.A0G(c60x, 1);
                                    C24750yX.A0G(atomicBoolean, 2);
                                    if (c60x.equals(C60V.A00) || atomicBoolean.getAndSet(true)) {
                                        return;
                                    }
                                    C73P c73p = (C73P) c60x.A00().A00(C73P.A02);
                                    C25W.A01(null, new IsCutOverThread(threadKey4.A0z().hashCode(), c73p != null ? c73p.A00 : false));
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                            if (z4 || this.A01) {
                                return;
                            }
                            C146906tL c146906tL = this.A02;
                            C24750yX.A0G(c146906tL, 0);
                            c146906tL.A00 = new AtomicBoolean(false);
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                final C149396xe c149396xe = (C149396xe) obj;
                AbstractC22421AlL abstractC22421AlL14 = (AbstractC22421AlL) this.A00;
                c149396xe.A01 = abstractC22421AlL14.A0N();
                c149396xe.A03 = abstractC22421AlL14.A0P();
                c149396xe.A02 = abstractC22421AlL14.A0O();
                c149396xe.A00 = abstractC22421AlL14.A03;
                return new InterfaceC164527mK(c149396xe) { // from class: X.6xf
                    public HashSet A00;
                    public boolean A01;
                    public final Fragment A02;
                    public final C146676sx A03;
                    public final C146696sz A04;
                    public final C146646su A05;

                    {
                        Fragment fragment = c149396xe.A00;
                        if (fragment == null) {
                            Preconditions.checkNotNull(fragment);
                            throw C0RU.createAndThrow();
                        }
                        this.A02 = fragment;
                        this.A03 = c149396xe.A01;
                        this.A05 = c149396xe.A03;
                        this.A04 = c149396xe.A02;
                        this.A00 = null;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public /* bridge */ /* synthetic */ Set Aqu() {
                        HashSet hashSet = this.A00;
                        if (hashSet != null) {
                            return hashSet;
                        }
                        HashSet hashSet2 = new HashSet(Arrays.asList(LaunchCutoutStickerFlowEvent.class, ActivateSuggested.class));
                        this.A00 = hashSet2;
                        return hashSet2;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public String BKa() {
                        return "CutoutStickerNuxPlugin";
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                        if (!(composerEvent2 instanceof ActivateSuggested)) {
                            if (composerEvent2 instanceof LaunchCutoutStickerFlowEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                C146646su c146646su = this.A05;
                                C146676sx c146676sx = this.A03;
                                LaunchCutoutStickerFlowEvent launchCutoutStickerFlowEvent = (LaunchCutoutStickerFlowEvent) composerEvent2;
                                C24750yX.A0J(capabilities, launchCutoutStickerFlowEvent);
                                ThreadKey threadKey4 = launchCutoutStickerFlowEvent.A00;
                                if (threadKey4 == null || c146646su == null || !c146646su.A02(threadKey4, capabilities) || c146676sx == null) {
                                    return;
                                }
                                c146676sx.A00(threadKey4, C0RG.A0Y);
                                return;
                            }
                            return;
                        }
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        Fragment fragment = this.A02;
                        C146646su c146646su2 = this.A05;
                        C146676sx c146676sx2 = this.A03;
                        C146696sz c146696sz = this.A04;
                        C1509770r c1509770r = (C1509770r) InterfaceC1518978u.A00(interfaceC1518978u, C1509770r.class);
                        C24750yX.A0G(fragment, 0);
                        C18P.A1K(capabilities, c1509770r);
                        ThreadKey threadKey5 = c1509770r.A00;
                        if (threadKey5 == null || c146676sx2 == null || c146696sz == null || c1509770r.A03 || c146646su2 == null || !c146646su2.A02(threadKey5, capabilities) || !capabilities.A00(282) || !fragment.isAdded() || fragment.mView == null) {
                            return;
                        }
                        C0X0 childFragmentManager = fragment.getChildFragmentManager();
                        C187438rn c187438rn = new C187438rn(3, c146676sx2, threadKey5);
                        if (childFragmentManager == null || !C146696sz.A01(c146696sz, "cutout_sticker_nux_impression_count", 1)) {
                            return;
                        }
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        C27170Cq1 c27170Cq1 = new C27170Cq1(c146696sz, c187438rn);
                        CutoutStickerNuxFragment cutoutStickerNuxFragment = new CutoutStickerNuxFragment();
                        cutoutStickerNuxFragment.A00 = c27170Cq1;
                        cutoutStickerNuxFragment.A0x(childFragmentManager, "CutoutStickerNuxFragment");
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                        if (z4 || this.A01) {
                            return;
                        }
                        this.A01 = true;
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                final C149486xn c149486xn = (C149486xn) obj;
                AbstractC22421AlL abstractC22421AlL15 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet19 = AbstractC22421AlL.A1Z;
                c149486xn.A00 = abstractC22421AlL15.A04;
                ThreadKey threadKey4 = abstractC22421AlL15.A0a;
                obj4 = threadKey4;
                if (threadKey4 != null) {
                    c149486xn.A01 = threadKey4;
                    return new InterfaceC164527mK(c149486xn) { // from class: X.6xp
                        public HashSet A00;
                        public boolean A01;
                        public final C146906tL A02 = new C146906tL();
                        public final FbUserSession A03;
                        public final ThreadKey A04;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            ThreadKey threadKey5 = c149486xn.A01;
                            ThreadKey threadKey6 = threadKey5;
                            if (threadKey5 != null) {
                                this.A04 = threadKey5;
                                FbUserSession fbUserSession5 = c149486xn.A00;
                                threadKey6 = fbUserSession5;
                                if (fbUserSession5 != 0) {
                                    this.A03 = fbUserSession5;
                                    this.A00 = null;
                                    return;
                                }
                            }
                            Preconditions.checkNotNull(threadKey6);
                            throw C0RU.createAndThrow();
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "MediaRenderingLoggingPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            Long l;
                            if (composerEvent2 instanceof DataSourceComposerEvent) {
                                Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                if (obj5 instanceof C60X) {
                                    if (!this.A01) {
                                        C146906tL c146906tL = this.A02;
                                        C24750yX.A0G(c146906tL, 0);
                                        c146906tL.A00 = new AtomicBoolean(false);
                                        this.A01 = true;
                                    }
                                    ThreadKey threadKey5 = this.A04;
                                    FbUserSession fbUserSession5 = this.A03;
                                    C60X c60x = (C60X) obj5;
                                    AtomicBoolean atomicBoolean = (AtomicBoolean) this.A02.A00;
                                    C24750yX.A0G(threadKey5, 1);
                                    C24750yX.A0G(fbUserSession5, 2);
                                    C24750yX.A0G(c60x, 3);
                                    C24750yX.A0G(atomicBoolean, 4);
                                    if (c60x.equals(C60V.A00) || atomicBoolean.get()) {
                                        return;
                                    }
                                    HeterogeneousMap heterogeneousMapA00 = c60x.A00();
                                    C73P c73p = (C73P) heterogeneousMapA00.A00(C73P.A02);
                                    boolean z4 = c73p != null ? c73p.A00 : false;
                                    C1515073b c1515073b = (C1515073b) heterogeneousMapA00.A00(C1515073b.A01);
                                    if (c1515073b == null || (l = c1515073b.A00) == null) {
                                        return;
                                    }
                                    ((C147916v2) C1C7.A02(null, fbUserSession5, 65996)).A00(threadKey5).D5R(z4, l.longValue());
                                    atomicBoolean.set(true);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                            if (z4 || this.A01) {
                                return;
                            }
                            C146906tL c146906tL = this.A02;
                            C24750yX.A0G(c146906tL, 0);
                            c146906tL.A00 = new AtomicBoolean(false);
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C27308CsO c27308CsO = (C27308CsO) obj;
                AbstractC22421AlL abstractC22421AlL16 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet20 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession5 = abstractC22421AlL16.A04;
                Preconditions.checkNotNull(fbUserSession5);
                c27308CsO.A01 = fbUserSession5;
                Fragment fragment = abstractC22421AlL16.A03;
                Preconditions.checkNotNull(fragment);
                c27308CsO.A00 = fragment;
                HeterogeneousMap heterogeneousMap = abstractC22421AlL16.A0s;
                Preconditions.checkNotNull(heterogeneousMap);
                c27308CsO.A03 = heterogeneousMap;
                ThreadKey threadKey5 = abstractC22421AlL16.A0a;
                Preconditions.checkNotNull(threadKey5);
                c27308CsO.A02 = threadKey5;
                String str = abstractC22421AlL16.A0v;
                Preconditions.checkNotNull(str);
                c27308CsO.A04 = str;
                return new AJr(c27308CsO);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C26975Cmd c26975Cmd = (C26975Cmd) obj;
                ThreadKey threadKey6 = ((AbstractC22421AlL) this.A00).A0a;
                Preconditions.checkNotNull(threadKey6);
                c26975Cmd.A00 = threadKey6;
                return new DZ7(c26975Cmd);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C26801Cjm c26801Cjm = (C26801Cjm) obj;
                ThreadKey threadKey7 = ((AbstractC22421AlL) this.A00).A0a;
                Preconditions.checkNotNull(threadKey7);
                c26801Cjm.A00 = threadKey7;
                return new DZ4(c26801Cjm);
            case 44:
                final C147766um c147766um = (C147766um) obj;
                AbstractC22421AlL abstractC22421AlL17 = (AbstractC22421AlL) this.A00;
                c147766um.A00 = abstractC22421AlL17.A0i;
                boolean z4 = abstractC22421AlL17.A1E;
                Object objValueOf6 = Boolean.valueOf(z4);
                obj4 = objValueOf6;
                if (objValueOf6 != null) {
                    c147766um.A01 = z4;
                    return new InterfaceC164527mK(c147766um) { // from class: X.6un
                        public HashSet A00;
                        public boolean A01;
                        public final InterfaceC30135E9v A02;
                        public final boolean A03;

                        {
                            this.A02 = c147766um.A00;
                            boolean z5 = c147766um.A01;
                            Boolean boolValueOf2 = Boolean.valueOf(z5);
                            if (boolValueOf2 == null) {
                                Preconditions.checkNotNull(boolValueOf2);
                                throw C0RU.createAndThrow();
                            }
                            this.A03 = z5;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DrawerExpandStatusChangedEvent.class, ActivateEvent.class, AfterSoftInputClosedEvent.class, ActivateAvatarSticker.class, BackPressEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "AvatarStickerPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            InterfaceC21900AcK c70b;
                            if (composerEvent2 instanceof ActivateAvatarSticker) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                C70I c70i = (C70I) InterfaceC1518978u.A00(interfaceC1518978u, C70I.class);
                                AbstractC93754aD.A1K(c137236bs, c70i);
                                if (c70i.A00) {
                                    return;
                                }
                                interfaceC1518978u.Cvj(new C70I(true, false));
                                COQ coq = COQ.A07;
                                ImmutableMap immutableMap = RegularImmutableMap.A03;
                                C24750yX.A0C(immutableMap);
                                AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq, immutableMap));
                                return;
                            }
                            if (composerEvent2 instanceof ActivateEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                boolean z5 = this.A03;
                                C70I c70i2 = (C70I) interfaceC1518978u.AW9(C70I.class);
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(c70i2, 3);
                                if (c70i2.A00) {
                                    interfaceC1518978u.Cvj(new C70I(false, false));
                                    if (c70i2.A01) {
                                        AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                                        AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                                        if (z5) {
                                            return;
                                        }
                                        AbstractC93744aC.A1K(c137236bs, 16);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (composerEvent2 instanceof DrawerExpandStatusChangedEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                boolean z6 = this.A03;
                                DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent2;
                                C70I c70i3 = (C70I) InterfaceC1518978u.A00(interfaceC1518978u, C70I.class);
                                C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                                AbstractC93764aE.A0k(0, c137236bs, drawerExpandStatusChangedEvent, c70i3);
                                boolean z7 = c70i3.A00;
                                if (!z7) {
                                    return;
                                }
                                boolean z8 = c70i3.A01;
                                boolean z9 = drawerExpandStatusChangedEvent.isExpanded;
                                if (z8 == z9) {
                                    return;
                                }
                                if (!z9) {
                                    AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                                    AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                                } else if (c70b2 != null) {
                                    C70B.A00(interfaceC1518978u, c70b2);
                                }
                                if (!z6) {
                                    AbstractC93744aC.A1K(c137236bs, drawerExpandStatusChangedEvent.isExpanded ? 48 : 16);
                                }
                                c70b = new C70I(z7, drawerExpandStatusChangedEvent.isExpanded);
                            } else {
                                if (!(composerEvent2 instanceof AfterSoftInputClosedEvent)) {
                                    if (composerEvent2 instanceof BackPressEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        InterfaceC30135E9v interfaceC30135E9v = this.A02;
                                        boolean z10 = this.A03;
                                        C70I c70i4 = (C70I) interfaceC1518978u.AW9(C70I.class);
                                        C24750yX.A0G(c137236bs, 0);
                                        C24750yX.A0G(c70i4, 4);
                                        boolean z11 = c70i4.A00;
                                        if (!z11 || !c70i4.A01 || interfaceC30135E9v == null || !interfaceC30135E9v.AGj()) {
                                            if (!z11) {
                                                return;
                                            }
                                            interfaceC1518978u.Cvj(new C70I(false, false));
                                            if (c70i4.A01) {
                                                AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                                                AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                                                if (!z10) {
                                                    AbstractC93744aC.A1K(c137236bs, 16);
                                                }
                                            }
                                        }
                                        AbstractC167517se.A00(c137236bs);
                                        return;
                                    }
                                    return;
                                }
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                C24750yX.A0G(interfaceC1518978u, 1);
                                C70B c70b3 = (C70B) interfaceC1518978u.AWb(C70B.class);
                                if (c70b3 == null) {
                                    return;
                                } else {
                                    c70b = new C70B(c70b3.A00, c70b3.A01, false, c70b3.A03);
                                }
                            }
                            interfaceC1518978u.Cvj(c70b);
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z5) {
                            if (z5 || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 45:
                final C149116xC c149116xC = (C149116xC) obj;
                ThreadKey threadKey8 = ((AbstractC22421AlL) this.A00).A0a;
                obj4 = threadKey8;
                if (threadKey8 != null) {
                    c149116xC.A00 = threadKey8;
                    return new InterfaceC164527mK(c149116xC) { // from class: X.6xD
                        public HashSet A00;
                        public boolean A01;
                        public final ThreadKey A02;
                        public final C146906tL A03 = new C146906tL();
                        public final C146906tL A04;

                        {
                            ArrayList arrayList = new ArrayList();
                            C146906tL c146906tL = new C146906tL();
                            c146906tL.A00 = arrayList;
                            this.A04 = c146906tL;
                            ThreadKey threadKey9 = c149116xC.A00;
                            if (threadKey9 == null) {
                                Preconditions.checkNotNull(threadKey9);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = threadKey9;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, MagicWordsTextChangedEvent.class, ExitMessageEditEvent.class, SetMessageEditEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "MagicWordsTriePlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent2) {
                            C1510771f c1510771f;
                            C1510771f c1510771f2;
                            LinkedHashMap linkedHashMap;
                            boolean zIsEmpty;
                            int i;
                            if (composerEvent2 instanceof DataSourceComposerEvent) {
                                Object obj5 = ((DataSourceComposerEvent) composerEvent2).A00;
                                if (obj5 instanceof C60X) {
                                    C60X c60x = (C60X) obj5;
                                    C146906tL c146906tL = this.A03;
                                    C146906tL c146906tL2 = this.A04;
                                    C24750yX.A0G(c60x, 0);
                                    C24750yX.A0G(c146906tL, 1);
                                    C24750yX.A0G(c146906tL2, 2);
                                    C02M.A05("onThreadSummaryChanged", 1250211836);
                                    try {
                                        List list = (List) c146906tL2.A00;
                                        C73R c73r = (C73R) c60x.A00().A00(C73R.A01);
                                        List list2 = c73r != null ? c73r.A00 : null;
                                        if (C24750yX.areEqual(list, list2)) {
                                            i = 1690711206;
                                        } else {
                                            c146906tL2.A00 = list;
                                            C1512171t c1512171t = (C1512171t) c146906tL.A02();
                                            if (list2 != null) {
                                                int iA00 = C03S.A00(AnonymousClass177.A1Q(list2, 10));
                                                if (iA00 < 16) {
                                                    iA00 = 16;
                                                }
                                                linkedHashMap = new LinkedHashMap(iA00);
                                                for (Object obj6 : list2) {
                                                    String lowerCase = ((C186438pz) obj6).A01.toLowerCase(Locale.ROOT);
                                                    C24750yX.A0C(lowerCase);
                                                    linkedHashMap.put(lowerCase, obj6);
                                                }
                                            } else {
                                                linkedHashMap = null;
                                            }
                                            Map map = c1512171t.A00;
                                            if (map == null || map.isEmpty()) {
                                                if (linkedHashMap != null) {
                                                    zIsEmpty = linkedHashMap.isEmpty();
                                                }
                                                i = 695059081;
                                            } else {
                                                zIsEmpty = map.equals(linkedHashMap);
                                            }
                                            if (!zIsEmpty) {
                                                c1512171t.A00 = linkedHashMap;
                                                C1512571x c1512571x = c1512171t.A05;
                                                c1512571x.A06(c1512171t.A03, c1512171t.A04, linkedHashMap);
                                                Editable editable = c1512571x.A01;
                                                if (editable != null) {
                                                    c1512171t.afterTextChanged(editable);
                                                }
                                            }
                                            i = 695059081;
                                        }
                                        C02M.A00(i);
                                        return;
                                    } catch (Throwable th) {
                                        C02M.A00(-1446402922);
                                        throw th;
                                    }
                                }
                            }
                            if (composerEvent2 instanceof SetMessageEditEvent) {
                                AnonymousClass705 anonymousClass705 = (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class);
                                ThreadKey threadKey9 = this.A02;
                                C146906tL c146906tL3 = this.A03;
                                AbstractC93764aE.A13(anonymousClass705, threadKey9, c146906tL3);
                                if (!threadKey9.A19() || (c1510771f2 = anonymousClass705.A00) == null) {
                                    return;
                                }
                                c1510771f2.A01.remove(c146906tL3.A02());
                                return;
                            }
                            if (!(composerEvent2 instanceof ExitMessageEditEvent)) {
                                if (composerEvent2 instanceof MagicWordsTextChangedEvent) {
                                    MagicWordsTextChangedEvent magicWordsTextChangedEvent = (MagicWordsTextChangedEvent) composerEvent2;
                                    C24750yX.A0I(magicWordsTextChangedEvent, interfaceC1518978u);
                                    interfaceC1518978u.Cvj(new C70u(magicWordsTextChangedEvent.A00));
                                    return;
                                }
                                return;
                            }
                            AnonymousClass705 anonymousClass7052 = (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class);
                            ThreadKey threadKey10 = this.A02;
                            C146906tL c146906tL4 = this.A03;
                            AbstractC93764aE.A13(anonymousClass7052, threadKey10, c146906tL4);
                            if (!threadKey10.A19() || (c1510771f = anonymousClass7052.A00) == null) {
                                return;
                            }
                            c1510771f.A00((TextWatcher) c146906tL4.A02());
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z5) {
                            if (this.A01) {
                                return;
                            }
                            ThreadKey threadKey9 = this.A02;
                            AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                            C146906tL c146906tL = this.A03;
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(threadKey9, 1);
                            C24750yX.A0G(anonymousClass705, 2);
                            C24750yX.A0G(c146906tL, 3);
                            C1510771f c1510771f = anonymousClass705.A00;
                            if (c1510771f != null) {
                                C1512171t c1512171t = new C1512171t(threadKey9, c137236bs);
                                c1510771f.A00(c1512171t);
                                c146906tL.A00 = c1512171t;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj4);
                throw C0RU.createAndThrow();
            case 46:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                ((InterfaceC30105E8r) this.A00).C1D();
                return C0Es.A00;
            case 47:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 49:
                InterfaceC76203ef interfaceC76203ef = (InterfaceC76203ef) obj;
                C24750yX.A0G(interfaceC76203ef, 0);
                interfaceC76203ef.CZd(C34251de.A01((C34251de) this.A00));
                return C0Es.A00;
        }
    }
}
