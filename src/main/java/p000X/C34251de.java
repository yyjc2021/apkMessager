package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.draggableview.DraggableViewContainer;
import com.facebook.common.util.Either;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchStart;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsStart;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableComposerParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableTitleParamsMetadata;
import com.facebook.messaging.threadview.coordinator.CoordinatorLayoutBehaviorDelegator;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;
import com.facebook.messaging.threadview.surfaceoptions.model.CustomUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.messaginginblue.mtv.threadview.initparams.MibThreadInitParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.orca.R;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.xapp.messaging.aibot.initparams.SkipInlineNuxMetadata;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.activity.event.DestroyActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.OnCreateViewEvent;
import com.facebook.xapp.messaging.composer.activity.event.OnSaveInstanceStateEvent;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.StopActivityEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadClosedEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadOpenedEvent;
import com.facebook.xapp.messaging.events.common.lifecycle.OnBeforePause;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateSurface;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView;
import com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy;
import com.facebook.xapp.messaging.events.common.lifecycle.OnDestroyView;
import com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible;
import com.facebook.xapp.messaging.events.common.lifecycle.OnPause;
import com.facebook.xapp.messaging.events.common.lifecycle.OnResume;
import com.facebook.xapp.messaging.events.common.lifecycle.OnStart;
import com.facebook.xapp.messaging.events.common.lifecycle.OnStop;
import com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated;
import com.facebook.xapp.messaging.events.common.lifecycle.OnVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadBackgrounded;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadDestroyed;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadForegrounded;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParams;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParamsSpec;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.jumppill.events.JumpToMessageEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewStart;
import com.facebook.xapp.messaging.threadview.initparams.metadataprovider.metaaithreadsummary.model.MetaAiThreadSummaryMetadata;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.1de */
/* loaded from: classes2.dex */
public final class C34251de extends C62082rd implements C4H5, InterfaceC90084Ig, InterfaceC89624Gb, InterfaceC83873v4, AnonymousClass472, C4AH, C47E, C4CL {
    public static C17340kF A00 = null;
    public static C17340kF A01 = null;
    public static C17340kF A02 = null;
    public static final C143516nI A03 = new C143516nI();
    public static final String __redex_internal_original_name = "MsysThreadViewFragment";
    public AbstractC10740Re activityResultLauncher;
    public Either anchoredMessageIdOrPk;
    public Long anchoredMessageSortOrder;
    public InterfaceC30161EAv bottomSheetHostDelegate;
    public C35301fk colorSchemeUpdateAnnouncer;
    public C4KZ colorSchemeUpdateObserver;
    public C137236bs composerContext;
    public C143526nJ composerEventQueue;
    public Configuration configuration;
    public InterfaceC875145m contentViewManager;
    public final C0K4 dataKey$delegate;
    public final C0K4 dialogWatcherFragmentLifecycleCallbacks$delegate;
    public InterfaceC76203ef dismissibleFragmentDelegate;
    public final C0K4 eventPublisher$delegate;
    public FbUserSession fbUserSession;
    public AbstractC12040Wu fragmentOnAttachListener;
    public final Handler handler;
    public C1279560z hotLikeFetchConfig;
    public final boolean isAnchoredToMessage;
    public boolean isFragmentNewlyCreated;
    public boolean isHostedInBottomSheet;
    public boolean isThreadOpen;
    public C143636nW mailboxBroadcastSeenStateHandler;
    public List matchedRanges;
    public G3G optimisticSyncMonitor;
    public HNH optimisticSyncResponder;
    public final C143536nK recyclerLayoutFreezer;
    public int rootViewId;
    public HM4 screenshotDetectionListener;
    public AbstractC1727184t screenshotNotifier;
    public String searchSessionId;
    public C5TV searchSessionManager;
    public boolean shouldShowSearchSurvey;
    public SurfaceKey surfaceKey;
    public Runnable surveyTimerRunnable;
    public HeterogeneousMap threadInitParamsMetadata;
    public ThreadKey threadKey;
    public InterfaceC164637mW threadSettingsLauncherStrategy;
    public ViewGroup threadViewContainerView;
    public C144316oc threadViewCreator;
    public InterfaceC76213eg threadViewFragmentListener;
    public EnumC28021Bz threadViewSource;
    public final C34921ew threadViewSurface;
    public final LifecycleOwner visibilityLifecycle;
    public final C273418w messagingPerformanceLogger$delegate = C273518x.A00(66918);
    public final C273418w migSystemBarUiHelper$delegate = C273318u.A00(49152);
    public final C273418w threadViewCreatorProvider$delegate = C273318u.A00(68723);
    public final C273418w threadSettingsResultHandler$delegate = C273318u.A00(69320);
    public final C273418w threadSettingsActivityResultAdapter$delegate = C273318u.A00(147515);
    public final C273418w mobileConfig$delegate = C273518x.A00(131091);
    public final C273418w jumpToSearchedMessageHandler$delegate = C273318u.A00(68026);
    public final C273418w debugEventLogger$delegate = C273518x.A00(32951);
    public final C273418w analyticsDataProvider$delegate = C273318u.A00(98366);
    public final C273418w aiBotGating$delegate = C273518x.A00(67762);
    public final C273418w aiBotPrefs$delegate = C273518x.A00(67779);
    public final C273418w aiBotEmbodimentPerfLogger$delegate = C273318u.A00(82937);
    public final C273418w fbUserSessionManager$delegate = C273518x.A00(66011);
    public final C273418w threadKeyboardGating$delegate = C273318u.A00(82908);
    public final C273418w audioMessageGating$delegate = C273518x.A00(68502);
    public final C273418w surfaceTTRCFragmentLifecycleListener$delegate = C273318u.A00(67747);
    public final C273418w searchRapidFeedbackController$delegate = C273318u.A00(98603);
    public final C273418w searchConfig$delegate = C273518x.A00(66086);

    public C34251de() {
        Integer num = C0RG.A01;
        this.dataKey$delegate = AnonymousClass016.A00(num, new C61812rB(this, 6));
        this.eventPublisher$delegate = AnonymousClass016.A00(num, new C61812rB(this, 8));
        this.threadViewSurface = new C34921ew(this, __redex_internal_original_name);
        this.threadInitParamsMetadata = HeterogeneousMap.A02;
        this.composerEventQueue = new C143526nJ();
        this.recyclerLayoutFreezer = new C143536nK();
        this.dialogWatcherFragmentLifecycleCallbacks$delegate = AnonymousClass016.A00(num, new C61812rB(this, 7));
        this.handler = new Handler(Looper.getMainLooper());
        this.isAnchoredToMessage = this.anchoredMessageIdOrPk != null;
        this.visibilityLifecycle = AbstractC35081fI.A00(this, new InterfaceC878747m() { // from class: X.6nM
            /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
            @Override // p000X.InterfaceC878747m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void C6m() {
                FbUserSession fbUserSession;
                String str;
                C34251de c34251de = this.A00;
                c34251de.A1Y(OnBeforePause.A00);
                ((C4H1) c34251de.debugEventLogger$delegate.A00.get()).A01(C34251de.A01(c34251de), "MsysThreadViewFragment onPause");
                c34251de.ARf(PauseActivityEvent.A03);
                C1279560z c1279560z = c34251de.hotLikeFetchConfig;
                if (c1279560z != null) {
                    C61O c61oAid = c1279560z.Aid(C34251de.A01(c34251de));
                    C61P c61p = c61oAid.A05;
                    C61R c61r = c61oAid.A04;
                    synchronized (c61p) {
                        C24750yX.A0G(c61r, 0);
                        if (c61p.A01 == c61r) {
                            c61p.A01 = null;
                        }
                    }
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c34251de.messagingPerformanceLogger$delegate.A00.get();
                    FbUserSession fbUserSession2 = c34251de.fbUserSession;
                    String str2 = "fbUserSession";
                    if (fbUserSession2 != null) {
                        String strA0z = C34251de.A01(c34251de).A0z();
                        C24750yX.A0C(strA0z);
                        messagingPerformanceLogger.A0X(fbUserSession2, strA0z);
                        C25W.A01(null, new ThreadViewOnPause(C34251de.A01(c34251de).A0z().hashCode()));
                        c34251de.A1Y(OnPause.A00);
                        C82503sC c82503sC = (C82503sC) C272118f.A01(148438);
                        if (c82503sC.A07()) {
                            C273418w.A0G(c34251de.audioMessageGating$delegate);
                            if (c34251de.fbUserSession != null) {
                                ((MobileConfigUnsafeContext) C1CO.A03()).Bfl(72342139916263752L);
                                c34251de.audioMessageGating$delegate.A00.get();
                                Context context = c34251de.getContext();
                                fbUserSession = c34251de.fbUserSession;
                                if (fbUserSession != null) {
                                    if (C40701qF.A00(context, fbUserSession)) {
                                        ThreadKey threadKeyA01 = C34251de.A01(c34251de);
                                        if (c82503sC.A07()) {
                                            c82503sC.A08.D60(threadKeyA01);
                                        }
                                    } else {
                                        c82503sC.A06();
                                    }
                                    C144316oc c144316oc = c34251de.threadViewCreator;
                                    if (c144316oc == null) {
                                        str = "threadViewCreator";
                                    } else {
                                        Iterator it = c144316oc.A0y.iterator();
                                        while (it.hasNext()) {
                                            ((BaseMountingView) it.next()).A0t(false, false);
                                        }
                                        c34251de.A1Y(new OnThreadNoLongerVisible(C34251de.A01(c34251de)));
                                        c34251de.A1Y(OnInvisible.A00);
                                        C35441fy c35441fy = (C35441fy) c34251de.surfaceTTRCFragmentLifecycleListener$delegate.A00.get();
                                        ((InterfaceC875945w) c35441fy.A01.getValue()).Cjl(new FragmentInvisible(c35441fy.A00));
                                        c34251de.ARf(StopActivityEvent.A03);
                                        c34251de.A1Y(OnStop.A00);
                                        C144316oc c144316oc2 = c34251de.threadViewCreator;
                                        if (c144316oc2 != null) {
                                            InterfaceC76503fR interfaceC76503fR = c144316oc2.A0a;
                                            if (interfaceC76503fR != null) {
                                                interfaceC76503fR.CZg();
                                            }
                                            C0X0 parentFragmentManager = c34251de.mFragmentManager;
                                            if (parentFragmentManager == null) {
                                                parentFragmentManager = c34251de.getParentFragmentManager();
                                            }
                                            parentFragmentManager.A1H((AbstractC12040Wu) c34251de.dialogWatcherFragmentLifecycleCallbacks$delegate.getValue());
                                            Runnable runnable = c34251de.surveyTimerRunnable;
                                            if (runnable != null) {
                                                c34251de.handler.removeCallbacks(runnable);
                                                c34251de.surveyTimerRunnable = null;
                                                return;
                                            }
                                            return;
                                        }
                                        str2 = "threadViewCreator";
                                    }
                                }
                            }
                        } else {
                            c34251de.audioMessageGating$delegate.A00.get();
                            Context context2 = c34251de.getContext();
                            fbUserSession = c34251de.fbUserSession;
                            if (fbUserSession != null) {
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str = "hotLikeFetchConfig";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x012a  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x01c6  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x01e7  */
            @Override // p000X.InterfaceC878747m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void C6q() {
                C1279560z c1279560z;
                String str;
                C144316oc c144316oc;
                View view;
                C34251de c34251de = this.A00;
                if (!c34251de.isThreadOpen) {
                    C34251de.A04(c34251de);
                }
                C0X0 parentFragmentManager = c34251de.mFragmentManager;
                if (parentFragmentManager == null) {
                    parentFragmentManager = c34251de.getParentFragmentManager();
                }
                parentFragmentManager.A1I((AbstractC12040Wu) c34251de.dialogWatcherFragmentLifecycleCallbacks$delegate.getValue(), true);
                c34251de.A1Y(OnVisible.A00);
                ((C4H1) c34251de.debugEventLogger$delegate.A00.get()).A01(C34251de.A01(c34251de), "MsysThreadViewFragment onFragmentVisible");
                C35441fy c35441fy = (C35441fy) c34251de.surfaceTTRCFragmentLifecycleListener$delegate.A00.get();
                ((InterfaceC875945w) c35441fy.A01.getValue()).Cjl(new FragmentVisible(c35441fy.A00));
                C25W.A01(null, new ThreadViewLifecycleListenerOnFragmentVisibleStart(C34251de.A01(c34251de).A0z().hashCode()));
                C25W.A01(null, new ThreadViewLifecycleListenerOnFragmentVisibleEnd(C34251de.A01(c34251de).A0z().hashCode()));
                c34251de.A1Y(new OnThreadVisible(C34251de.A01(c34251de)));
                String str2 = "fbUserSession";
                if (C34251de.A01(c34251de).A13() && ((C34781ei) C273418w.A0D(c34251de.aiBotGating$delegate)).A0o()) {
                    C53672QWe c53672QWe = (C53672QWe) C273418w.A0D(c34251de.aiBotEmbodimentPerfLogger$delegate);
                    if (c34251de.fbUserSession != null) {
                        if (C53672QWe.A00(c53672QWe).isMarkerOn(814286340)) {
                            C53672QWe.A00(c53672QWe).markerEnd(814286340, (short) 4);
                        }
                        c53672QWe.A00 = C18O.A0e();
                        C53672QWe.A00(c53672QWe).markerStart(814286340);
                        C53672QWe.A00(c53672QWe).markerPoint(814286340, c53672QWe.A00, "thread_visible");
                        c53672QWe.A01 = false;
                        c34251de.A1Y(OnStart.A00);
                        ((C4H1) c34251de.debugEventLogger$delegate.A00.get()).A01(C34251de.A01(c34251de), "MsysThreadViewFragment onResume");
                        c34251de.ARf(ResumeActivityEvent.A03);
                        c34251de.configuration = new Configuration(c34251de.requireContext().getResources().getConfiguration());
                        C25W.A01(null, new ThreadViewOnResumeStart(C34251de.A01(c34251de), C34251de.A01(c34251de).A0z().hashCode()));
                        c1279560z = c34251de.hotLikeFetchConfig;
                        if (c1279560z != null) {
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A0O(str2);
                } else {
                    c34251de.A1Y(OnStart.A00);
                    ((C4H1) c34251de.debugEventLogger$delegate.A00.get()).A01(C34251de.A01(c34251de), "MsysThreadViewFragment onResume");
                    c34251de.ARf(ResumeActivityEvent.A03);
                    c34251de.configuration = new Configuration(c34251de.requireContext().getResources().getConfiguration());
                    C25W.A01(null, new ThreadViewOnResumeStart(C34251de.A01(c34251de), C34251de.A01(c34251de).A0z().hashCode()));
                    c1279560z = c34251de.hotLikeFetchConfig;
                    if (c1279560z != null) {
                        str = "hotLikeFetchConfig";
                    } else {
                        C61O c61oAid = c1279560z.Aid(C34251de.A01(c34251de));
                        C61P c61p = c61oAid.A05;
                        C61R c61r = c61oAid.A04;
                        synchronized (c61p) {
                            c61p.A01 = c61r;
                        }
                        if (C34251de.A01(c34251de).A13() && ((C34781ei) C273418w.A0D(c34251de.aiBotGating$delegate)).A0o()) {
                            C45401z8 c45401z8 = (C45401z8) C273418w.A0D(c34251de.aiBotPrefs$delegate);
                            if (c34251de.fbUserSession == null) {
                                str = "fbUserSession";
                            } else {
                                boolean zA0R = c45401z8.A0R(AbstractC93744aC.A0n(C34251de.A01(c34251de)));
                                C34921ew c34921ew = c34251de.threadViewSurface;
                                c34251de.requireContext();
                                ((C53898QiE) AbstractC93744aC.A0e(c34921ew, 148469)).A02(zA0R);
                                str = "threadViewCreator";
                                if (c34251de.isHostedInBottomSheet) {
                                    c34251de.A1Y(OnResume.A00);
                                    C25W.A01(null, new ThreadViewOnResumeEnd(C34251de.A01(c34251de), C34251de.A01(c34251de).A0z().hashCode()));
                                    c144316oc = c34251de.threadViewCreator;
                                    if (c144316oc != null) {
                                    }
                                }
                            }
                        } else {
                            str = "threadViewCreator";
                            if (c34251de.isHostedInBottomSheet || c34251de.BYe()) {
                                c34251de.A1Y(OnResume.A00);
                                C25W.A01(null, new ThreadViewOnResumeEnd(C34251de.A01(c34251de), C34251de.A01(c34251de).A0z().hashCode()));
                                c144316oc = c34251de.threadViewCreator;
                                if (c144316oc != null) {
                                    Iterator it = c144316oc.A0y.iterator();
                                    while (it.hasNext()) {
                                        ((BaseMountingView) it.next()).A0t(true, false);
                                    }
                                    C144316oc c144316oc2 = c34251de.threadViewCreator;
                                    if (c144316oc2 == null) {
                                        str2 = "threadViewCreator";
                                    } else if (c34251de.fbUserSession != null) {
                                        InterfaceC76503fR interfaceC76503fR = c144316oc2.A0a;
                                        if (interfaceC76503fR != null) {
                                            interfaceC76503fR.Ca6();
                                            return;
                                        }
                                        return;
                                    }
                                    C24750yX.A0O(str2);
                                }
                            } else {
                                C144316oc c144316oc3 = c34251de.threadViewCreator;
                                if (c144316oc3 != null) {
                                    EB6 eb6 = c144316oc3.A0G;
                                    if (eb6 != null && eb6.D8U() && (view = c144316oc3.A02) != null) {
                                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        marginLayoutParams.bottomMargin = 0;
                                        view.setLayoutParams(marginLayoutParams);
                                        AbstractC142366lK abstractC142366lK = (AbstractC142366lK) c144316oc3.A12.getValue();
                                        if (abstractC142366lK != null) {
                                            abstractC142366lK.A04();
                                        }
                                    }
                                    c34251de.A1Y(OnResume.A00);
                                    C25W.A01(null, new ThreadViewOnResumeEnd(C34251de.A01(c34251de), C34251de.A01(c34251de).A0z().hashCode()));
                                    c144316oc = c34251de.threadViewCreator;
                                    if (c144316oc != null) {
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
                throw C0RU.createAndThrow();
            }
        });
    }

    public static final ThreadKey A01(C34251de c34251de) {
        ThreadKey threadKey = c34251de.threadKey;
        if (threadKey != null) {
            return threadKey;
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A02(C34251de c34251de) {
        final List list;
        Either either = c34251de.anchoredMessageIdOrPk;
        if (either == null || (list = c34251de.matchedRanges) == null) {
            return;
        }
        final C8AW c8aw = (C8AW) C273418w.A0D(c34251de.jumpToSearchedMessageHandler$delegate);
        c34251de.requireContext();
        final MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) c34251de.dataKey$delegate.getValue();
        final FbUserSession fbUserSession = c34251de.fbUserSession;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        final String string = either.get().toString();
        Long l = c34251de.anchoredMessageSortOrder;
        C18O.A1L(mailboxThreadSourceKey, 1, string);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        final C1279761b c1279761b = (C1279761b) C1C7.A05(fbUserSession, 68552);
        if (threadKey.A15()) {
            if (l != null) {
                C0M4 c0m4 = c8aw.A00.A00;
                if (C18N.A1X(C1CO.A04(c0m4), 72342685377242136L)) {
                    C144996pk.A00(new MessagePkFetchStart(string.hashCode()));
                    if (C18N.A1X(C1CO.A04(c0m4), 72342685377373210L)) {
                        c1279761b.A01(threadKey, C6CW.A04);
                    }
                    ((C41331rM) AbstractC272018e.A05(68036)).A0B(fbUserSession, threadKey, new HND() { // from class: X.3Rq
                        @Override // p000X.HND
                        public final void Bwk(Long l2) {
                            if (l2 == null || c8aw.A01.get()) {
                                C8AW c8aw2 = c8aw;
                                C144996pk.A00(new MessagePkFetchEnd(string, null));
                                c8aw2.A01(fbUserSession, mailboxThreadSourceKey);
                                return;
                            }
                            C144996pk.A00(new MessagePkFetchEnd(string, l2));
                            MailboxThreadSourceKey mailboxThreadSourceKey2 = mailboxThreadSourceKey;
                            C8AW.A00(fbUserSession, c1279761b, mailboxThreadSourceKey2, l2.toString(), list);
                        }
                    }, string, l.longValue());
                    return;
                }
            }
            C8AW.A00(fbUserSession, c1279761b, mailboxThreadSourceKey, string, list);
            return;
        }
        if (C18N.A1X(C1CO.A08(), 36319261364862093L)) {
            C8AW.A00(fbUserSession, c1279761b, mailboxThreadSourceKey, string, list);
        }
        C0M4 c0m42 = c8aw.A00.A00;
        if (!C18N.A1X(C1CO.A04(c0m42), 72342685377111062L)) {
            C24750yX.A0F(((C2S9) C1C7.A05(fbUserSession, 65705)).A02(new MailboxCallback() { // from class: X.3Sj
                @Override // com.facebook.msys.mca.MailboxCallback
                public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                    if (!AnonymousClass001.A1U(obj) || c8aw.A01.get()) {
                        return;
                    }
                    MailboxThreadSourceKey mailboxThreadSourceKey2 = mailboxThreadSourceKey;
                    C8AW.A00(fbUserSession, c1279761b, mailboxThreadSourceKey2, string, list);
                }
            }, Integer.valueOf(ThreadKey.A00(threadKey.A06)), string, threadKey.A0x()));
            return;
        }
        if (C18N.A1X(C1CO.A04(c0m42), 72342685377373210L)) {
            c1279761b.A01(threadKey, C6CW.A04);
        }
        C144996pk.A00(new VerifyOpenMessageExistsStart(string.hashCode()));
        C41331rM.A09(fbUserSession, new Gx8(new C70063Ja(fbUserSession, c8aw, c1279761b, mailboxThreadSourceKey, string, list), AbstractC272018e.A05(68036), fbUserSession, threadKey, string, 1), string);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C34251de c34251de) {
        C144316oc c144316oc;
        String str;
        if (c34251de.getContext() == null || c34251de.searchSessionId == null || !c34251de.shouldShowSearchSurvey) {
            c34251de.A06(true);
            c34251de.A1Y(new OnThreadClosed(c34251de.threadViewSurface, A01(c34251de)));
            c144316oc = c34251de.threadViewCreator;
            if (c144316oc == null) {
                c144316oc.A0J = false;
                InterfaceC76503fR interfaceC76503fR = c144316oc.A0a;
                if (interfaceC76503fR != null) {
                    interfaceC76503fR.CZa();
                }
                c34251de.ARf(OnThreadClosedEvent.A03);
                ((MessagingPerformanceLogger) c34251de.messagingPerformanceLogger$delegate.A00.get()).A0Z(A01(c34251de));
                c34251de.isThreadOpen = false;
                return;
            }
            str = "threadViewCreator";
        } else {
            C41321rL c41321rL = (C41321rL) c34251de.searchConfig$delegate.A00.get();
            FbUserSession fbUserSession = c34251de.fbUserSession;
            str = "fbUserSession";
            if (fbUserSession != null) {
                if (!c41321rL.A0E(fbUserSession)) {
                    String str2 = c34251de.searchSessionId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    C3JG c3jg = (C3JG) c34251de.searchRapidFeedbackController$delegate.A00.get();
                    if (c34251de.fbUserSession != null) {
                        Context contextRequireContext = c34251de.requireContext();
                        FbUserSession fbUserSession2 = c34251de.fbUserSession;
                        if (fbUserSession2 != null) {
                            c3jg.A00(contextRequireContext, null, str2, ((FbUserSessionImpl) fbUserSession2).A00);
                            c34251de.A06(true);
                            c34251de.A1Y(new OnThreadClosed(c34251de.threadViewSurface, A01(c34251de)));
                            c144316oc = c34251de.threadViewCreator;
                            if (c144316oc == null) {
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(final C34251de c34251de) {
        String str;
        c34251de.isThreadOpen = true;
        c34251de.A06(false);
        C478428q c478428q = new C478428q();
        EnumC28021Bz enumC28021Bz = c34251de.threadViewSource;
        if (enumC28021Bz != null) {
            c478428q.A01(EnumC28021Bz.class, enumC28021Bz);
        }
        Object objA00 = c34251de.threadInitParamsMetadata.A00(ThreadPreviewParams.A04);
        if (objA00 != null) {
            c478428q.A01(ThreadPreviewParams.class, objA00);
        }
        Object objA002 = c34251de.threadInitParamsMetadata.A00(MetaAiThreadSummaryMetadata.A02);
        if (objA002 != null) {
            c478428q.A01(MetaAiThreadSummaryMetadata.class, objA002);
        }
        HeterogeneousMap heterogeneousMap = c34251de.threadInitParamsMetadata;
        C77j c77j = MessengerCommunityCoreEventsThreadInitParamsSpec.A00;
        Object objA003 = heterogeneousMap.A00(C77j.A00);
        if (objA003 != null) {
            c478428q.A01(MessengerCommunityCoreEventsThreadInitParams.class, objA003);
        }
        Object objA004 = c34251de.threadInitParamsMetadata.A00(ThreadViewAiBotParamsMetadata.A10);
        if (objA004 != null) {
            c478428q.A01(ThreadViewAiBotParamsMetadata.class, objA004);
        }
        c34251de.A1Y(new OnThreadOpened(c34251de.threadViewSurface, A01(c34251de), c478428q.A00()));
        c34251de.ARf(new OnThreadOpenedEvent(c34251de.threadInitParamsMetadata));
        if (!((A01(c34251de).A13() && c34251de.threadViewSource == EnumC28021Bz.A29) || (A01(c34251de).A19() && c34251de.isThreadOpen)) || c34251de.getContext() == null) {
            return;
        }
        C41321rL c41321rL = (C41321rL) C273418w.A0D(c34251de.searchConfig$delegate);
        FbUserSession fbUserSession = c34251de.fbUserSession;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            if (!c41321rL.A0E(fbUserSession)) {
                return;
            }
            C5TV c5tv = c34251de.searchSessionManager;
            str = "searchSessionManager";
            if (c5tv != null) {
                if (c5tv.A04 || c5tv.A05) {
                    return;
                }
                Runnable runnable = new Runnable() { // from class: X.3Wa
                    public static final String __redex_internal_original_name = "MsysThreadViewFragment$startTimerSurveyIfNeeded$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C34251de c34251de2 = this.A00;
                        if (c34251de2.getContext() != null) {
                            C5TV c5tv2 = c34251de2.searchSessionManager;
                            if (c5tv2 != null) {
                                String strValueOf = String.valueOf(c5tv2.A0G.A02);
                                C3JG c3jg = (C3JG) AbstractC272018e.A05(98603);
                                if (c34251de2.fbUserSession != null) {
                                    Context context = c34251de2.getContext();
                                    FbUserSession fbUserSession2 = c34251de2.fbUserSession;
                                    if (fbUserSession2 != null) {
                                        c3jg.A00(context, 3, strValueOf, ((FbUserSessionImpl) fbUserSession2).A00);
                                        C5TV c5tv3 = c34251de2.searchSessionManager;
                                        if (c5tv3 != null) {
                                            c5tv3.A05 = true;
                                            return;
                                        }
                                        C24750yX.A0O("searchSessionManager");
                                    }
                                }
                                C24750yX.A0O("fbUserSession");
                            } else {
                                C24750yX.A0O("searchSessionManager");
                            }
                            throw C0RU.createAndThrow();
                        }
                    }
                };
                c34251de.surveyTimerRunnable = runnable;
                c34251de.handler.postDelayed(runnable, 2000L);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A05(Function1 function1) {
        ((C4H1) this.debugEventLogger$delegate.A00.get()).A01(A01(this), "MsysThreadViewFragment dismiss");
        A03(this);
        AbstractC1072652a.A01(this.threadViewContainerView);
        InterfaceC30161EAv interfaceC30161EAv = this.bottomSheetHostDelegate;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.CgL();
            return;
        }
        C0X0 c0x0 = this.mFragmentManager;
        InterfaceC875145m interfaceC875145m = this.contentViewManager;
        if (this.mView != null && c0x0 != null && c0x0.A0T() > 0 && c0x0.A0a("msys_thread_fragment_via_cvm") != null && interfaceC875145m != null && interfaceC875145m.Baj()) {
            interfaceC875145m.Coi("msys_thread_fragment_via_cvm", true);
            return;
        }
        InterfaceC76203ef interfaceC76203ef = this.dismissibleFragmentDelegate;
        if (interfaceC76203ef != null) {
            function1.invoke(interfaceC76203ef);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void A06(boolean z) {
        Activity activityA1Q = A1Q();
        if (activityA1Q != null) {
            this.threadKeyboardGating$delegate.A00.get();
            HeterogeneousMap heterogeneousMap = this.threadInitParamsMetadata;
            C24750yX.A0G(heterogeneousMap, 0);
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
            if (threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0G) {
                AbstractC141216j8.A00(activityA1Q, z, ((C145176q9) this.threadKeyboardGating$delegate.A00.get()).A01(activityA1Q, this.threadInitParamsMetadata));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:326:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:388:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        HeterogeneousMap heterogeneousMap;
        C140056gy c140056gyA00;
        InterfaceC164637mW c35895H6h;
        Either either;
        String strValueOf;
        ThreadKey threadKeyA01;
        ThreadKey threadKeyA012;
        Object obj;
        AbstractC1727184t abstractC1727184t;
        FbUserSession fbUserSessionA05 = ((C19p) this.fbUserSessionManager$delegate.A00.get()).A05(this);
        this.fbUserSession = fbUserSessionA05;
        String str = "fbUserSession";
        if (fbUserSessionA05 != null) {
            Context context = getContext();
            if (context == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.searchSessionManager = (C5TV) C1C7.A01(context, null, fbUserSessionA05, 49281);
            Bundle bundleRequireArguments = this.mArguments;
            if (bundleRequireArguments == null) {
                bundleRequireArguments = requireArguments();
            }
            ((C4H1) this.debugEventLogger$delegate.A00.get()).A01((ThreadKey) bundleRequireArguments.getParcelable("thread_key"), "MsysThreadViewFragment onFragmentCreate");
            try {
                heterogeneousMap = (HeterogeneousMap) bundleRequireArguments.getParcelable("thread_int_params_metadata");
                if (heterogeneousMap == null) {
                    heterogeneousMap = HeterogeneousMap.A02;
                }
            } catch (NullPointerException e) {
                ((C0NH) C272118f.A01(65727)).softReport("npe_when_get_threadInitParamsMetadata_from_parcelable_in_MsysThreadViewFragment", e);
                heterogeneousMap = HeterogeneousMap.A02;
            }
            this.threadInitParamsMetadata = heterogeneousMap;
            AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
            this.isHostedInBottomSheet = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0T : false;
            Parcelable parcelable = bundleRequireArguments.getParcelable("thread_key");
            if (parcelable == null) {
                throw new IllegalStateException("The ThreadKey is required for MsysThreadViewFragment");
            }
            this.threadKey = (ThreadKey) parcelable;
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.fbUserSession;
            if (fbUserSession != null) {
                C25W.A00(fbUserSession, contextRequireContext);
                ThreadKey threadKeyA013 = this.threadKey;
                if (threadKeyA013 == null) {
                    threadKeyA013 = A01(this);
                }
                int iHashCode = threadKeyA013.A0z().hashCode();
                ThreadKey threadKeyA014 = this.threadKey;
                if (threadKeyA014 == null) {
                    threadKeyA014 = A01(this);
                }
                ThreadViewOnFragmentCreateStart threadViewOnFragmentCreateStart = new ThreadViewOnFragmentCreateStart(threadKeyA014, this.threadInitParamsMetadata, iHashCode);
                Activity activityA1Q = A1Q();
                if (activityA1Q != null) {
                    activityA1Q.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
                    c140056gyA00 = AbstractC141026ih.A00();
                } else {
                    c140056gyA00 = null;
                }
                C25W.A01(c140056gyA00, threadViewOnFragmentCreateStart);
                Serializable serializable = bundleRequireArguments.getSerializable("match_message_ranges");
                this.matchedRanges = serializable instanceof ArrayList ? (ArrayList) serializable : null;
                this.anchoredMessageIdOrPk = (Either) bundleRequireArguments.getParcelable("anchored_message_id_or_pk");
                this.anchoredMessageSortOrder = Long.valueOf(bundleRequireArguments.getLong("anchored_message_sort_order"));
                this.searchSessionId = bundleRequireArguments.getString("search_session_id");
                this.shouldShowSearchSurvey = bundleRequireArguments.getBoolean("should_show_search_survey");
                FbUserSession fbUserSession2 = this.fbUserSession;
                if (fbUserSession2 != null) {
                    this.hotLikeFetchConfig = (C1279560z) C1C7.A01(null, null, fbUserSession2, 69021);
                    FbUserSession fbUserSession3 = this.fbUserSession;
                    if (fbUserSession3 != null) {
                        this.colorSchemeUpdateAnnouncer = (C35301fk) C1C7.A01(null, null, fbUserSession3, 68397);
                        if (this.composerContext == null) {
                            this.composerContext = new C137236bs(requireContext());
                        }
                        this.contentViewManager = new C112925Rc(this);
                        this.rootViewId = bundleRequireArguments.getInt("root_view_id");
                        Serializable serializable2 = bundleRequireArguments.getSerializable("extra_thread_view_source");
                        this.threadViewSource = serializable2 instanceof EnumC28021Bz ? (EnumC28021Bz) serializable2 : null;
                        Parcelable parcelable2 = bundleRequireArguments.getParcelable("surface_key");
                        if (parcelable2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        this.surfaceKey = (SurfaceKey) parcelable2;
                        final ThreadKey threadKeyA015 = this.threadKey;
                        if (threadKeyA015 == null) {
                            threadKeyA015 = A01(this);
                        }
                        final FbUserSession fbUserSession4 = this.fbUserSession;
                        if (fbUserSession4 != null) {
                            AbstractC272018e.A05(69029);
                            requireContext();
                            C24750yX.A0G(this.dataKey$delegate.getValue(), 3);
                            AbstractC272018e.A05(68733);
                            requireContext();
                            boolean zA15 = threadKeyA015.A15();
                            if (!zA15 && !threadKeyA015.A1E() && !threadKeyA015.A1S() && !threadKeyA015.A16() && !threadKeyA015.A1D()) {
                                throw C18P.A0r(threadKeyA015, "Send read receipt not supported for thread type:", AnonymousClass001.A0k());
                            }
                            C143596nS c143596nS = (C143596nS) C1C7.A01(null, null, fbUserSession4, 68598);
                            if (!zA15) {
                                Object c72343Ua = !((C41201r9) C272118f.A01(100097)).A07(threadKeyA015) ? new C72343Ua() : AbstractC272018e.A05(68734);
                                InterfaceC22283Aj3 interfaceC22283Aj3 = (InterfaceC22283Aj3) C272118f.A01(99910);
                                final Context contextRequireContext2 = requireContext();
                                this.mailboxBroadcastSeenStateHandler = new C143636nW(fbUserSession4, threadKeyA015, interfaceC22283Aj3, (InterfaceC163207k4) c72343Ua, c143596nS, new Runnable(contextRequireContext2, fbUserSession4, threadKeyA015) { // from class: X.6nV
                                    public static final String __redex_internal_original_name = "ClearThreadNotificationRunnable";
                                    public final C273418w A00;
                                    public final FbUserSession A01;
                                    public final ThreadKey A02;

                                    {
                                        this.A01 = fbUserSession4;
                                        this.A02 = threadKeyA015;
                                        this.A00 = C273318u.A01(contextRequireContext2, 66317);
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ((C45E) this.A00.A00.get()).AFz(this.A02, "ReadLocally");
                                    }
                                });
                                final ThreadKey threadKeyA016 = this.threadKey;
                                if (threadKeyA016 == null) {
                                    threadKeyA016 = A01(this);
                                }
                                final FbUserSession fbUserSession5 = this.fbUserSession;
                                if (fbUserSession5 != null) {
                                    if (this.screenshotNotifier == null) {
                                        if (ThreadKey.A0Y(threadKeyA016)) {
                                            AbstractC272018e.A05(68732);
                                            final Context contextRequireContext3 = requireContext();
                                            final Activity activityA1Q2 = A1Q();
                                            abstractC1727184t = new AbstractC1727184t(activityA1Q2, contextRequireContext3, fbUserSession5, threadKeyA016) { // from class: X.6nY
                                                public final C273418w A00;
                                                public final C273418w A01;
                                                public final Activity A02;
                                                public final Context A03;
                                                public final FbUserSession A04;
                                                public final ThreadKey A05;

                                                {
                                                    super(activityA1Q2, contextRequireContext3, fbUserSession5);
                                                    this.A05 = threadKeyA016;
                                                    this.A03 = contextRequireContext3;
                                                    this.A04 = fbUserSession5;
                                                    this.A02 = activityA1Q2;
                                                    this.A00 = AbstractC29061Hl.A00(contextRequireContext3, fbUserSession5, 65700);
                                                    this.A01 = C273318u.A00(66038);
                                                }

                                                @Override // p000X.AbstractC1727184t
                                                public void A05() {
                                                    String strCreateTraceIdForType;
                                                    if (C18N.A1X(C1CO.A08(), 36314927741477978L)) {
                                                        C0M4 c0m4 = this.A01.A00;
                                                        c0m4.get();
                                                        strCreateTraceIdForType = TraceLogger.createTraceIdForType(13);
                                                        if (strCreateTraceIdForType != null) {
                                                            ((C105094wT) c0m4.get()).A05(13, null, strCreateTraceIdForType);
                                                            ((C105094wT) c0m4.get()).A06(strCreateTraceIdForType, null, 13, 1002);
                                                        }
                                                    } else {
                                                        strCreateTraceIdForType = null;
                                                    }
                                                    ((C37781kC) C273418w.A0D(this.A00)).A0P(new MailboxCallback() { // from class: X.7d1
                                                        @Override // com.facebook.msys.mca.MailboxCallback
                                                        public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                                                        }
                                                    }, strCreateTraceIdForType, this.A05.A01, true);
                                                }

                                                @Override // p000X.AbstractC1727184t
                                                public void A06() {
                                                    String strCreateTraceIdForType;
                                                    if (A07()) {
                                                        if (C18N.A1X(C1CO.A08(), 36314927741477978L)) {
                                                            C0M4 c0m4 = this.A01.A00;
                                                            c0m4.get();
                                                            strCreateTraceIdForType = TraceLogger.createTraceIdForType(13);
                                                            if (strCreateTraceIdForType != null) {
                                                                ((C105094wT) c0m4.get()).A05(13, null, strCreateTraceIdForType);
                                                                ((C105094wT) c0m4.get()).A06(strCreateTraceIdForType, null, 13, 1002);
                                                            }
                                                        } else {
                                                            strCreateTraceIdForType = null;
                                                        }
                                                        ((C37781kC) C273418w.A0D(this.A00)).A0P(new MailboxCallback() { // from class: X.7d2
                                                            @Override // com.facebook.msys.mca.MailboxCallback
                                                            public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                                                            }
                                                        }, strCreateTraceIdForType, this.A05.A01, false);
                                                    }
                                                }

                                                @Override // p000X.AbstractC1727184t
                                                public boolean A07() {
                                                    C6DY c6dy;
                                                    List list = super.A03;
                                                    ImmutableList immutableListCopyOf = list != null ? ImmutableList.copyOf((Collection) list) : null;
                                                    int i = super.A01;
                                                    int i2 = super.A00;
                                                    if (immutableListCopyOf != null && !immutableListCopyOf.isEmpty() && immutableListCopyOf.size() != 2 && i2 >= 2 && i2 >= i) {
                                                        int i3 = i > 1 ? i - 2 : 0;
                                                        int i4 = i2 - 2;
                                                        int size = immutableListCopyOf.size();
                                                        if (i3 <= i4) {
                                                            while (i3 < size) {
                                                                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) immutableListCopyOf.get(i3);
                                                                if (interfaceC164647mX != null && (c6dy = (C6DY) interfaceC164647mX.B09(C68I.A00)) != null && c6dy.A00 > 0) {
                                                                    return true;
                                                                }
                                                                if (i3 == i4) {
                                                                    break;
                                                                }
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    return false;
                                                }
                                            };
                                        } else if (ThreadKey.A0X(threadKeyA016)) {
                                            AbstractC272018e.A05(147888);
                                            final Context contextRequireContext4 = requireContext();
                                            final Activity activityA1Q3 = A1Q();
                                            final String strValueOf2 = String.valueOf(threadKeyA016.A02);
                                            abstractC1727184t = new AbstractC1727184t(activityA1Q3, contextRequireContext4, fbUserSession5, strValueOf2) { // from class: X.9R1
                                                public final C273418w A00 = C273318u.A00(82349);
                                                public final FbUserSession A01;
                                                public final String A02;

                                                {
                                                    this.A01 = fbUserSession5;
                                                    this.A02 = strValueOf2;
                                                }

                                                @Override // p000X.AbstractC1727184t
                                                public void A05() {
                                                }

                                                @Override // p000X.AbstractC1727184t
                                                public void A06() {
                                                    D9J d9j = (D9J) C273418w.A0D(this.A00);
                                                    String str2 = this.A02;
                                                    C24750yX.A0G(str2, 1);
                                                    C62112rg c62112rgA0A = C18O.A0A(D9J.A00(d9j), C18M.A00(1610));
                                                    if (c62112rgA0A.isSampled()) {
                                                        c62112rgA0A.A7f("persona_id", str2);
                                                        c62112rgA0A.Beo();
                                                    }
                                                }

                                                @Override // p000X.AbstractC1727184t
                                                public boolean A07() {
                                                    return false;
                                                }
                                            };
                                        }
                                        this.screenshotNotifier = abstractC1727184t;
                                    }
                                    if (AbstractC31971Xk.A00(getContext()) && this.bottomSheetHostDelegate == null) {
                                        G8D g8d = (G8D) AbstractC272018e.A05(98363);
                                        C7Zu c7Zu = (C7Zu) this.threadSettingsResultHandler$delegate.A00.get();
                                        Context contextRequireContext5 = requireContext();
                                        C137236bs c137236bs = this.composerContext;
                                        if (c137236bs != null) {
                                            c35895H6h = new C35895H6h(contextRequireContext5, this.threadViewSurface, c7Zu, g8d, c137236bs);
                                        }
                                        str = "composerContext";
                                    } else {
                                        AbstractC272018e.A05(66185);
                                        if (this.fbUserSession != null) {
                                            if (this.threadKey == null) {
                                                A01(this);
                                            }
                                            final C34921ew c34921ew = this.threadViewSurface;
                                            c35895H6h = new InterfaceC164637mW(c34921ew) { // from class: X.6nc
                                                public final AbstractC90674Kz A00;

                                                {
                                                    this.A00 = c34921ew;
                                                }

                                                @Override // p000X.InterfaceC164637mW
                                                public void BdS(Fragment fragment, ThreadKey threadKey) {
                                                    BdT(fragment, threadKey, 0);
                                                }

                                                @Override // p000X.InterfaceC164637mW
                                                public void BdT(Fragment fragment, ThreadKey threadKey, int i) {
                                                    C24750yX.A0G(fragment, 1);
                                                    BdU(fragment, threadKey, null, i, false);
                                                }

                                                @Override // p000X.InterfaceC164637mW
                                                public void BdU(Fragment fragment, ThreadKey threadKey, String str2, int i, boolean z) {
                                                    UUID uuid;
                                                    C24750yX.A0G(fragment, 1);
                                                    if (threadKey != null) {
                                                        fragment.requireContext();
                                                        HTL htl = (HTL) AbstractC272018e.A05(634);
                                                        AbstractC93754aD.A13(fragment.requireContext());
                                                        htl.A12(threadKey).A02(threadKey, str2);
                                                        GPV.A01(threadKey, (GPV) C272118f.A01(101330), C0RG.A00);
                                                        Bundle bundle2 = fragment.mArguments;
                                                        String string = null;
                                                        Serializable serializable3 = bundle2 != null ? bundle2.getSerializable("extra_thread_view_source") : null;
                                                        AbstractC1072652a.A01(fragment.mView);
                                                        AbstractC90674Kz abstractC90674Kz = this.A00;
                                                        if (abstractC90674Kz != null && (uuid = ((C6XG) abstractC90674Kz.A00(68549)).A00) != null) {
                                                            string = uuid.toString();
                                                        }
                                                        Intent intentPutExtra = AbstractC93744aC.A04(new Intent().setAction("com.facebook.orca.notify.SECURE_VIEW"), AbstractC165597oP.A00(38)).putExtra(AbstractC165597oP.A00(19), threadKey).putExtra("start_fragment", i).putExtra(AbstractC22351AkC.A00(12), z).putExtra(AbstractC76793hO.A00(228), String.valueOf(serializable3)).putExtra(AbstractC22351AkC.A00(30), string);
                                                        C24750yX.A0C(intentPutExtra);
                                                        if (serializable3 != null && serializable3 == EnumC28021Bz.A0T) {
                                                            intentPutExtra.putExtra(C18M.A00(19), true);
                                                        }
                                                        AbstractC10200Or.A04(intentPutExtra, fragment, 101);
                                                    }
                                                }

                                                @Override // p000X.InterfaceC164637mW
                                                public /* synthetic */ void BdV(Fragment fragment, ThreadKey threadKey, String str2) {
                                                    BdU(fragment, threadKey, str2, 0, false);
                                                }

                                                @Override // p000X.InterfaceC164637mW
                                                public void BjA(Fragment fragment, FbUserSession fbUserSession6, C62082rd c62082rd, ThreadKey threadKey) {
                                                }
                                            };
                                        }
                                        str = "fbUserSession";
                                    }
                                    this.threadSettingsLauncherStrategy = c35895H6h;
                                    this.threadViewCreatorProvider$delegate.A00.get();
                                    FbUserSession fbUserSession6 = this.fbUserSession;
                                    if (fbUserSession6 != null) {
                                        C143856ns c143856ns = new C143856ns(new C143846nr(fbUserSession6, AbstractC143716ne.A00));
                                        Context contextRequireContext6 = requireContext();
                                        C143536nK c143536nK = this.recyclerLayoutFreezer;
                                        C137236bs c137236bs2 = this.composerContext;
                                        if (c137236bs2 != null) {
                                            C6BA c6ba = C6BA.A00;
                                            LifecycleOwner lifecycleOwner = this.visibilityLifecycle;
                                            FbUserSession fbUserSession7 = this.fbUserSession;
                                            if (fbUserSession7 != null) {
                                                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) this.threadInitParamsMetadata.A00(anonymousClass289);
                                                InterfaceC90084Ig interfaceC90084Ig = (threadViewAiBotParamsMetadata2 == null || !threadViewAiBotParamsMetadata2.A0P) ? this : new InterfaceC90084Ig() { // from class: X.3Ub
                                                    @Override // p000X.InterfaceC90084Ig
                                                    public C0X0 BjJ() {
                                                        C34251de c34251de = this.A00;
                                                        if (c34251de.isAdded()) {
                                                            return c34251de.getParentFragmentManager();
                                                        }
                                                        return null;
                                                    }
                                                };
                                                ThreadKey threadKeyA017 = this.threadKey;
                                                if (threadKeyA017 == null) {
                                                    threadKeyA017 = A01(this);
                                                }
                                                MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) this.dataKey$delegate.getValue();
                                                C143526nJ c143526nJ = this.composerEventQueue;
                                                InterfaceC164637mW interfaceC164637mW = this.threadSettingsLauncherStrategy;
                                                if (interfaceC164637mW == null) {
                                                    str = "threadSettingsLauncherStrategy";
                                                } else {
                                                    C143636nW c143636nW = this.mailboxBroadcastSeenStateHandler;
                                                    if (c143636nW == null) {
                                                        throw new IllegalStateException("Required value was null.");
                                                    }
                                                    C144316oc c144316oc = new C144316oc(contextRequireContext6, bundle, this.activityResultLauncher, lifecycleOwner, fbUserSession7, this, this.threadViewSurface, threadKeyA017, this.bottomSheetHostDelegate, this.screenshotNotifier, c6ba, this.threadViewSource, c143856ns, c137236bs2, c143526nJ, (InterfaceC875945w) this.eventPublisher$delegate.getValue(), this.threadInitParamsMetadata, c143536nK, interfaceC164637mW, mailboxThreadSourceKey, c143636nW, interfaceC90084Ig);
                                                    this.threadViewCreator = c144316oc;
                                                    C144576p3 c144576p3 = (C144576p3) c144316oc.A11.getValue();
                                                    if (((Boolean) c144576p3.A0H.getValue()).booleanValue()) {
                                                        c144576p3.A02 = ((HTL) AbstractC272018e.A05(115493)).A1O(null);
                                                        Context context2 = c144576p3.A05;
                                                        FE1 fe1 = new FE1();
                                                        ((C4N1) fe1).A00 = context2.getApplicationContext();
                                                        BitSet bitSet = new BitSet(2);
                                                        bitSet.clear();
                                                        fe1.A01 = c144576p3.A0E;
                                                        bitSet.set(0);
                                                        fe1.A00 = C1CL.A02(c144576p3.A07);
                                                        bitSet.set(1);
                                                        FEP.A01(bitSet, new String[]{"threadKey", "viewerContext"}, 2);
                                                        NQ2 nq2 = c144576p3.A02;
                                                        str = "surfaceHelper";
                                                        if (nq2 != null) {
                                                            nq2.A0E(c144576p3.A08, null, fe1);
                                                            NQ2 nq22 = c144576p3.A02;
                                                            if (nq22 != null) {
                                                                C46135Lrp c46135LrpA02 = nq22.A09.A02();
                                                                C24750yX.A0C(c46135LrpA02);
                                                                C144586p4 c144586p4 = c144576p3.A0F;
                                                                C24750yX.A0G(c144586p4, 1);
                                                                if (c46135LrpA02.A01 != null) {
                                                                    c46135LrpA02.A0S(new C52122Sr(new Object[]{c144586p4}, 0), "updateState:MessagesSurface.updateState");
                                                                }
                                                                A1Y(new OnThreadCreate(bundle, this.threadViewSurface));
                                                                A1Y(new OnCreateSurface(this.threadViewSurface));
                                                                either = this.anchoredMessageIdOrPk;
                                                                if (!((either == null ? either.get() : null) instanceof Long)) {
                                                                    if (either != null) {
                                                                        Preconditions.checkState(!either.A02);
                                                                        obj = either.A01;
                                                                    } else {
                                                                        obj = null;
                                                                    }
                                                                    strValueOf = String.valueOf(obj);
                                                                } else if (either != null) {
                                                                    Preconditions.checkState(either.A02);
                                                                    strValueOf = (String) either.A00;
                                                                } else {
                                                                    strValueOf = null;
                                                                }
                                                                threadKeyA01 = this.threadKey;
                                                                if (threadKeyA01 == null) {
                                                                    threadKeyA01 = A01(this);
                                                                }
                                                                ThreadViewOnFragmentCreateEnd threadViewOnFragmentCreateEnd = new ThreadViewOnFragmentCreateEnd(threadKeyA01.A0z().hashCode());
                                                                C140056gy c140056gyA002 = AbstractC141026ih.A00();
                                                                c140056gyA002.A08 = strValueOf;
                                                                C25W.A01(c140056gyA002, threadViewOnFragmentCreateEnd);
                                                                this.isThreadOpen = bundle == null ? bundle.getBoolean("is_thread_open_state", false) : false;
                                                                this.isFragmentNewlyCreated = true;
                                                                HNH hnh = this.optimisticSyncResponder;
                                                                threadKeyA012 = this.threadKey;
                                                                ThreadKey threadKeyA018 = threadKeyA012;
                                                                if (threadKeyA012 == null) {
                                                                    threadKeyA012 = A01(this);
                                                                }
                                                                if (threadKeyA012.A1U()) {
                                                                    return;
                                                                }
                                                                if (hnh == null) {
                                                                    C18960nH.A0E(__redex_internal_original_name, "OptimisticSyncResponder not set by host. Cannot update Fragment after server sync.");
                                                                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("threadview", 305215514);
                                                                    EnumC28021Bz enumC28021Bz = this.threadViewSource;
                                                                    interfaceC09250JqACl.A8c("threadview_source", enumC28021Bz != null ? enumC28021Bz.name() : null);
                                                                    interfaceC09250JqACl.report();
                                                                    return;
                                                                }
                                                                if (threadKeyA018 == null) {
                                                                    threadKeyA018 = A01(this);
                                                                }
                                                                if (!threadKeyA018.A1U()) {
                                                                    return;
                                                                }
                                                                G3G g3g = new G3G();
                                                                SurfaceKey surfaceKey = this.surfaceKey;
                                                                if (surfaceKey == null) {
                                                                    str = "surfaceKey";
                                                                } else {
                                                                    FbUserSession fbUserSession8 = this.fbUserSession;
                                                                    if (fbUserSession8 != null) {
                                                                        g3g.A00 = threadKeyA018;
                                                                        g3g.A01 = hnh;
                                                                        InterfaceC112105Nb interfaceC112105NbA00 = ((C112095Na) C1C7.A01(null, null, fbUserSession8, 68019)).A00(new MailboxThreadSourceKey(threadKeyA018, surfaceKey));
                                                                        g3g.A02 = interfaceC112105NbA00;
                                                                        if (interfaceC112105NbA00 != null) {
                                                                            interfaceC112105NbA00.A6p(g3g.A03);
                                                                        }
                                                                        this.optimisticSyncMonitor = g3g;
                                                                        return;
                                                                    }
                                                                    str = "fbUserSession";
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        A1Y(new OnThreadCreate(bundle, this.threadViewSurface));
                                                        A1Y(new OnCreateSurface(this.threadViewSurface));
                                                        either = this.anchoredMessageIdOrPk;
                                                        if (!((either == null ? either.get() : null) instanceof Long)) {
                                                        }
                                                        threadKeyA01 = this.threadKey;
                                                        if (threadKeyA01 == null) {
                                                        }
                                                        ThreadViewOnFragmentCreateEnd threadViewOnFragmentCreateEnd2 = new ThreadViewOnFragmentCreateEnd(threadKeyA01.A0z().hashCode());
                                                        C140056gy c140056gyA0022 = AbstractC141026ih.A00();
                                                        c140056gyA0022.A08 = strValueOf;
                                                        C25W.A01(c140056gyA0022, threadViewOnFragmentCreateEnd2);
                                                        this.isThreadOpen = bundle == null ? bundle.getBoolean("is_thread_open_state", false) : false;
                                                        this.isFragmentNewlyCreated = true;
                                                        HNH hnh2 = this.optimisticSyncResponder;
                                                        threadKeyA012 = this.threadKey;
                                                        ThreadKey threadKeyA0182 = threadKeyA012;
                                                        if (threadKeyA012 == null) {
                                                        }
                                                        if (threadKeyA012.A1U()) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            str = "composerContext";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1X(C137236bs c137236bs) {
        C24750yX.A0G(c137236bs, 0);
        this.composerContext = c137236bs;
        EBH ebh = (EBH) c137236bs.A01.get(EBH.class);
        if (ebh != null) {
            this.composerEventQueue = (C143526nJ) ebh;
        }
    }

    public final void A1Y(InterfaceC872644c interfaceC872644c) {
        ((InterfaceC875945w) this.eventPublisher$delegate.getValue()).Cjl(interfaceC872644c);
    }

    public boolean A1Z() {
        Fragment fragmentA0a;
        C0X0 c0x0BjJ = BjJ();
        if (c0x0BjJ == null || (fragmentA0a = c0x0BjJ.A0a("reactions_bar_fragment_tag")) == null) {
            return false;
        }
        ((C09Z) fragmentA0a).A10();
        return true;
    }

    @Override // p000X.C4H5
    public void ARf(ComposerEvent composerEvent) {
        C24750yX.A0G(composerEvent, 0);
        this.composerEventQueue.ARc(composerEvent);
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        this.analyticsDataProvider$delegate.A00.get();
        ThreadKey threadKey = this.threadKey;
        return threadKey != null ? C05A.A03(new C03R("thread_key", threadKey.toString())) : AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        this.analyticsDataProvider$delegate.A00.get();
        return AbstractC140986ic.A00(this.threadKey, null, null, null);
    }

    @Override // p000X.C44B
    public Map Ail() {
        if (!A1V()) {
            return C05A.A0E();
        }
        ThreadKey threadKeyA01 = A01(this);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("stax-threadview", AbstractC10760Rg.A0Z("\nreported-from-stax-threadview:", ThreadKey.A0V(threadKeyA01) ? "act-group" : ThreadKey.A0W(threadKeyA01) ? "act-one-to-one" : ThreadKey.A0m(threadKeyA01) ? "group" : ThreadKey.A0q(threadKeyA01) ? "one-to-one" : "error"));
        mapA0w.put("latest_thread_type", threadKeyA01.A15() ? "Armadillo" : threadKeyA01.A06.name());
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }

    @Override // p000X.C47E
    public int BEh() {
        String str;
        if (((C145176q9) C273418w.A0D(this.threadKeyboardGating$delegate)).A01(requireContext(), this.threadInitParamsMetadata)) {
            C144316oc c144316oc = this.threadViewCreator;
            if (c144316oc != null) {
                return c144316oc.A00;
            }
            str = "threadViewCreator";
        } else {
            C137236bs c137236bs = this.composerContext;
            if (c137236bs != null) {
                C1512771z c1512771z = (C1512771z) c137236bs.A01.get(C1512771z.class);
                if (c1512771z != null) {
                    return c1512771z.A00.A00;
                }
                return 0;
            }
            str = "composerContext";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass472
    public ThreadKey BIw() {
        return this.threadKey;
    }

    @Override // p000X.AnonymousClass472
    public boolean BVE() {
        return this.isAnchoredToMessage;
    }

    @Override // p000X.C47E
    public boolean BYe() {
        String str;
        if (this.isHostedInBottomSheet || !((C145176q9) C273418w.A0D(this.threadKeyboardGating$delegate)).A01(requireContext(), this.threadInitParamsMetadata)) {
            C137236bs c137236bs = this.composerContext;
            if (c137236bs != null) {
                C1512771z c1512771z = (C1512771z) c137236bs.A01.get(C1512771z.class);
                if (c1512771z != null) {
                    return c1512771z.A00.A04;
                }
                return false;
            }
            str = "composerContext";
        } else {
            C144316oc c144316oc = this.threadViewCreator;
            if (c144316oc != null) {
                return c144316oc.A0J;
            }
            str = "threadViewCreator";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC90084Ig
    public C0X0 BjJ() {
        if (isAdded()) {
            return this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0059  */
    @Override // p000X.C4AH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        String str;
        View rootView;
        C8AS c8as;
        ThreadKey threadKey = this.threadKey;
        if (threadKey != null) {
            ((C4H1) this.debugEventLogger$delegate.A00.get()).A01(threadKey, "MsysThreadViewFragment onBackPressed");
        }
        if (this.threadViewCreator == null) {
            C18960nH.A0N(__redex_internal_original_name, "Tried to handle back press with null creator.  Fragment isActive: %s, isAdded: %s, isVisible: %s", Boolean.valueOf(A1V()), Boolean.valueOf(isAdded()), Boolean.valueOf(isVisible()));
            return false;
        }
        View view = this.mView;
        if (view != null && (rootView = view.getRootView()) != null) {
            KeyEvent.Callback callbackFindViewById = rootView.findViewById(C8AS.A00);
            if ((callbackFindViewById instanceof C8AS) && (c8as = (C8AS) callbackFindViewById) != null) {
                c8as.onBackPressed();
            }
        } else if (!A1Z()) {
            if (this.fbUserSession == null) {
                str = "fbUserSession";
            } else {
                C137236bs c137236bs = this.composerContext;
                if (c137236bs == null) {
                    str = "composerContext";
                } else {
                    Object obj = c137236bs.A01.get(C1512671y.class);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C1512671y c1512671y = (C1512671y) obj;
                    c1512671y.A00 = false;
                    AbstractC167517se.A02(c137236bs, BackPressEvent.A03);
                    if (!c1512671y.A00) {
                        AbstractC1072652a.A01(this.threadViewContainerView);
                        A03(this);
                        return false;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return true;
    }

    @Override // p000X.InterfaceC89624Gb
    public void Cpe() {
        A05(new C61792r9(this, 28));
    }

    @Override // p000X.InterfaceC89624Gb
    public void dismiss() {
        A05(new C29973E3o(this, 49));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0041  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        String str;
        super.onActivityResult(i, i2, intent);
        ARf(C7VF.A00(intent, i, i2));
        C273418w.A0G(this.threadSettingsActivityResultAdapter$delegate);
        C273418w.A0G(this.threadSettingsResultHandler$delegate);
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context context = getContext();
            C137236bs c137236bs = this.composerContext;
            if (c137236bs != null) {
                View view = this.mView;
                if (AbstractC31971Xk.A00(getContext())) {
                    z = this.bottomSheetHostDelegate == null;
                }
                InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.eventPublisher$delegate.getValue();
                if (context != null && i == 101) {
                    C7Zu.A00(context, intent, view, fbUserSession, this, c137236bs, interfaceC875945w, i2, z);
                }
                if (i2 == -1 && i == 1 && intent != null && intent.hasExtra("CommsHubConstants_extra_action_id")) {
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        activity.setResult(-1, intent);
                    }
                    dismiss();
                    return;
                }
                return;
            }
            str = "composerContext";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.threadViewSurface.A00 = context;
        AbstractC12040Wu abstractC12040Wu = new AbstractC12040Wu(this) { // from class: X.6nN
            public final WeakReference A00;

            {
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.AbstractC12040Wu
            public void A02(Context context2, Fragment fragment, C0X0 c0x0) {
                C34251de c34251de;
                String str;
                C24750yX.A0G(context2, 2);
                if ((fragment instanceof C34251de) || (c34251de = (C34251de) this.A00.get()) == null) {
                    return;
                }
                InterfaceC164637mW interfaceC164637mW = c34251de.threadSettingsLauncherStrategy;
                if (interfaceC164637mW == null) {
                    str = "threadSettingsLauncherStrategy";
                } else {
                    FbUserSession fbUserSession = c34251de.fbUserSession;
                    if (fbUserSession != null) {
                        ThreadKey threadKeyA01 = c34251de.threadKey;
                        if (threadKeyA01 == null) {
                            threadKeyA01 = C34251de.A01(c34251de);
                        }
                        interfaceC164637mW.BjA(fragment, fbUserSession, c34251de, threadKeyA01);
                        return;
                    }
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        };
        this.fragmentOnAttachListener = abstractC12040Wu;
        this.mFragmentManager.A1I(abstractC12040Wu, false);
        C35441fy c35441fy = (C35441fy) this.surfaceTTRCFragmentLifecycleListener$delegate.A00.get();
        A1T(c35441fy);
        c35441fy.A00 = "msys_thread_view";
        if (A1W()) {
            this.activityResultLauncher = C09a.A00().A05().A08(new C3NI(this, 1), this, new C069708t());
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        ARf(new OnAttachFragmentEvent(fragment));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = this.configuration;
        if (configuration2 != null && configuration2.orientation != configuration.orientation) {
            ARf(DeactivateAllEvent.A03);
        }
        this.configuration = new Configuration(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((C79553mp) C1C7.A01(null, null, fbUserSession, 68591)).A00;
        if (!mobileConfigUnsafeContext.Ac4(72343239427958535L)) {
            return null;
        }
        long jAxI = mobileConfigUnsafeContext.AxI(72624714404988616L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
        alphaAnimation.setDuration(jAxI);
        return alphaAnimation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:314:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00ce A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x00e5 A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x037e A[Catch: all -> 0x08d2, TryCatch #0 {all -> 0x08d2, blocks: (B:363:0x01ea, B:365:0x024d, B:367:0x025e, B:368:0x026a, B:370:0x02c1, B:371:0x02e6, B:373:0x02fa, B:374:0x02fe, B:376:0x0340, B:378:0x0346, B:390:0x0388, B:379:0x0367, B:382:0x0370, B:383:0x0374, B:385:0x037a, B:386:0x037e), top: B:584:0x01ea, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x05f1 A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x05f8 A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:472:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0701 A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0844 A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x087d A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0885 A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x08af A[Catch: all -> 0x0974, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x08b8 A[Catch: all -> 0x0974, TRY_LEAVE, TryCatch #1 {all -> 0x0974, blocks: (B:302:0x0060, B:304:0x0092, B:305:0x0094, B:307:0x00a8, B:309:0x00b2, B:315:0x00be, B:318:0x00c8, B:320:0x00ce, B:321:0x00d0, B:323:0x00e5, B:327:0x00f7, B:329:0x0106, B:331:0x010e, B:333:0x0131, B:334:0x013a, B:336:0x0146, B:341:0x0150, B:342:0x0155, B:345:0x015b, B:346:0x0160, B:348:0x016d, B:350:0x017a, B:352:0x018e, B:354:0x0197, B:357:0x01b0, B:359:0x01c8, B:362:0x01d4, B:392:0x03ca, B:563:0x08ec, B:564:0x08f2, B:361:0x01ce, B:393:0x03e4, B:395:0x0404, B:397:0x040a, B:399:0x041b, B:401:0x0481, B:403:0x048d, B:404:0x0493, B:406:0x049d, B:407:0x049f, B:408:0x04b4, B:409:0x04c3, B:411:0x04cf, B:433:0x05b4, B:435:0x05d0, B:436:0x05e1, B:438:0x05ed, B:440:0x05f1, B:442:0x05f8, B:488:0x0695, B:489:0x0698, B:490:0x069e, B:492:0x06a5, B:494:0x06af, B:496:0x06e0, B:498:0x06e6, B:501:0x06ef, B:503:0x06f9, B:506:0x0701, B:508:0x0714, B:510:0x07c7, B:561:0x08e6, B:511:0x07ce, B:513:0x07d2, B:515:0x07d6, B:516:0x07d8, B:518:0x07dc, B:519:0x07f4, B:522:0x082c, B:524:0x0834, B:526:0x0838, B:528:0x083e, B:530:0x0844, B:532:0x084a, B:533:0x084f, B:535:0x0853, B:542:0x0873, B:544:0x087d, B:549:0x088f, B:551:0x08af, B:552:0x08b4, B:554:0x08b8, B:548:0x0885, B:537:0x085b, B:539:0x085f, B:541:0x0863, B:443:0x05fc, B:445:0x0601, B:446:0x0607, B:448:0x060b, B:468:0x0656, B:474:0x0662, B:476:0x0666, B:479:0x0672, B:484:0x0685, B:487:0x068f, B:480:0x067d, B:451:0x0610, B:453:0x061a, B:455:0x061e, B:458:0x062f, B:461:0x063f, B:463:0x0645, B:464:0x0648, B:466:0x0652, B:424:0x0533, B:426:0x0559, B:429:0x0565, B:431:0x0570, B:432:0x0575, B:428:0x055f, B:414:0x04d4, B:416:0x04e8, B:417:0x04ec, B:419:0x0527, B:422:0x052c, B:349:0x0175, B:391:0x03b8, B:559:0x08d3, B:560:0x08e5), top: B:586:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x08f3  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        boolean zA13;
        ViewGroup viewGroup2;
        String string;
        LithoView lithoViewA00;
        C74E c74e;
        float f;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        LithoView lithoViewA01;
        TCX tcx;
        LithoView lithoView;
        DraggableViewContainer draggableViewContainer;
        C35301fk c35301fk;
        String str;
        LithoView lithoView2;
        C3Iq c3Iq;
        C140056gy c140056gy;
        FrameLayout frameLayout;
        String string2;
        final UpButtonConfig upButtonConfig;
        boolean z2;
        int iA02 = C0DX.A02(-230172227);
        requireContext();
        ((C4H1) this.debugEventLogger$delegate.A00.get()).A01(A01(this), "MsysThreadViewFragment onCreateView");
        int iHashCode = A01(this).A0z().hashCode();
        ((MessagingPerformanceLogger) this.messagingPerformanceLogger$delegate.A00.get()).A0S(iHashCode, "threadview_oncreateview_start");
        TCX tcx2 = null;
        C25W.A01(null, new ThreadViewOnCreateViewStart(iHashCode));
        ARf(OnCreateViewEvent.A00);
        final C144316oc c144316oc = this.threadViewCreator;
        if (c144316oc == null) {
            str = "threadViewCreator";
        } else {
            C02M.A05("ThreadViewCreator.createView", -1980426900);
            try {
                List list = c144316oc.A0y;
                list.clear();
                C143526nJ c143526nJ = c144316oc.A0p;
                c144316oc.A0H = c143526nJ;
                Context context = c144316oc.A0L;
                FrameLayout frameLayout2 = new FrameLayout(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 80;
                frameLayout2.setLayoutParams(layoutParams);
                HeterogeneousMap heterogeneousMap = c144316oc.A0r;
                ThreadViewDisableTitleParamsMetadata threadViewDisableTitleParamsMetadata = (ThreadViewDisableTitleParamsMetadata) heterogeneousMap.A00(ThreadViewDisableTitleParamsMetadata.A01);
                boolean z3 = threadViewDisableTitleParamsMetadata != null ? threadViewDisableTitleParamsMetadata.A00 : false;
                boolean zA09 = C144316oc.A09(c144316oc);
                boolean zA01 = ((C145176q9) c144316oc.A0W.A00.get()).A01(context, heterogeneousMap);
                if (zA01) {
                    z = false;
                    AnonymousClass289 anonymousClass289 = MibThreadInitParamsMetadata.A0Q;
                    c144316oc.A0I = heterogeneousMap.A00(anonymousClass289) != null;
                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = c144316oc.A0i;
                    boolean z4 = threadViewAiBotParamsMetadata2 != null ? threadViewAiBotParamsMetadata2.A0M : false;
                    AnonymousClass289 anonymousClass2892 = ThreadViewAiBotParamsMetadata.A10;
                    heterogeneousMap.A00(anonymousClass2892);
                    final FbUserSession fbUserSession = c144316oc.A0P;
                    ThreadKey threadKey = c144316oc.A0b;
                    zA13 = threadKey.A13();
                    if (!zA13) {
                        boolean z5 = C144316oc.A02(c144316oc).A1T(C18O.A0g(threadKey));
                        if (z5) {
                            C144316oc.A02(c144316oc);
                            if (C24750yX.areEqual(C34781ei.A04(fbUserSession), C5On.A00) && heterogeneousMap.A00(SkipInlineNuxMetadata.A01) == null) {
                                C27793D4m c27793D4m = new C27793D4m(context, c144316oc.A0Q.getViewLifecycleOwner(), fbUserSession, c144316oc.A0q, c144316oc.A0u);
                                c144316oc.A0A = c27793D4m;
                                C23052Aw7 c23052Aw7A01 = c27793D4m.A01();
                                c144316oc.A04 = c23052Aw7A01;
                                if (c23052Aw7A01 != null) {
                                    c23052Aw7A01.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                                }
                            }
                        }
                        C0K4 c0k4 = c144316oc.A12;
                        AbstractC142366lK abstractC142366lK = (AbstractC142366lK) c0k4.getValue();
                        if (abstractC142366lK != null) {
                            abstractC142366lK.A03();
                        }
                        C140056gy c140056gy2 = null;
                        C28367DWm c28367DWm = zA01 ? new C28367DWm() : null;
                        c144316oc.A0G = c28367DWm;
                        if (c28367DWm == null && z) {
                            tcx2 = new TCX();
                        }
                        c144316oc.A0B = tcx2;
                        c144316oc.A0F = new InterfaceC30152EAm() { // from class: X.6qA
                            @Override // p000X.InterfaceC30152EAm
                            public void Bs2() {
                                C144316oc c144316oc2 = c144316oc;
                                int i = C144316oc.A18;
                                AbstractC142366lK abstractC142366lK2 = (AbstractC142366lK) c144316oc2.A12.getValue();
                                if (abstractC142366lK2 != null) {
                                    abstractC142366lK2.A06(true);
                                }
                            }

                            @Override // p000X.InterfaceC30152EAm
                            public void Bs3() {
                                C144316oc c144316oc2 = c144316oc;
                                int i = C144316oc.A18;
                                AbstractC142366lK abstractC142366lK2 = (AbstractC142366lK) c144316oc2.A12.getValue();
                                if (abstractC142366lK2 != null) {
                                    abstractC142366lK2.A06(false);
                                }
                            }

                            @Override // p000X.InterfaceC30152EAm
                            public void CAy() {
                                LithoView lithoView3;
                                C144316oc c144316oc2 = c144316oc;
                                C144316oc.A02(c144316oc2);
                                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339824937471066L) || (lithoView3 = c144316oc2.A06) == null) {
                                    return;
                                }
                                lithoView3.setVisibility(0);
                            }

                            @Override // p000X.InterfaceC30152EAm
                            public void CB3() {
                                LithoView lithoView3;
                                C144316oc c144316oc2 = c144316oc;
                                C144316oc.A02(c144316oc2);
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339824937471066L) && (lithoView3 = c144316oc2.A06) != null) {
                                    lithoView3.setVisibility(!lithoView3.hasFocus() ? 8 : 0);
                                }
                                C27793D4m c27793D4m2 = c144316oc2.A0A;
                                if (c27793D4m2 != null) {
                                    C27793D4m.A00(c27793D4m2, 0L);
                                }
                            }

                            @Override // p000X.InterfaceC30152EAm
                            public void CTQ() {
                                AwE awE;
                                C144316oc c144316oc2 = c144316oc;
                                int i = C144316oc.A18;
                                AbstractC142366lK abstractC142366lK2 = (AbstractC142366lK) c144316oc2.A12.getValue();
                                if (abstractC142366lK2 != null && (awE = abstractC142366lK2.A05) != null) {
                                    AwE.A03(awE, false, true, false);
                                }
                                C27793D4m c27793D4m2 = c144316oc2.A0A;
                                if (c27793D4m2 != null) {
                                    C27793D4m.A00(c27793D4m2, 500L);
                                }
                            }
                        };
                        LinearLayout c145196qB = zA01 ^ true ? new C145196qB(c144316oc.A0o) : new FbLinearLayout(context);
                        c145196qB.setOrientation(1);
                        c145196qB.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        c145196qB.setId(R.id._name_removed__res_0x7f0b0f04);
                        if (!z3) {
                            C273418w c273418wA00 = C273518x.A00(67762);
                            if (zA09) {
                                C273418w.A0G(c273418wA00);
                                boolean z6 = C24750yX.areEqual(String.valueOf(threadKey.A0x()), C34781ei.A0E(fbUserSession)) ? false : true;
                                C145206qC c145206qC = (C145206qC) c144316oc.A0X.A00.get();
                                C41681s6 c41681s6 = c144316oc.A0Z;
                                final C62082rd c62082rd = c144316oc.A0Q;
                                MailboxThreadSourceKey mailboxThreadSourceKey = c144316oc.A0u;
                                C144406om c144406om = c144316oc.A0c;
                                EnumC28021Bz enumC28021Bz = c144316oc.A0m;
                                if (enumC28021Bz == null || (string2 = enumC28021Bz.toString()) == null) {
                                    string2 = EnumC28021Bz.A1r.toString();
                                }
                                String str2 = c144316oc.A0x;
                                heterogeneousMap.A00(anonymousClass289);
                                C24750yX.A0G(c41681s6, 0);
                                C02M.A05("TitleBarCreator.createView", 1094347889);
                                try {
                                    try {
                                        C02M.A05("TitleBarCreator_DataFetchHelper#onCreate", -976868941);
                                        C25W.A01(null, new TitleBarCreateViewStart(threadKey.A0z().hashCode()));
                                        C0M4 c0m4 = c145206qC.A01.A00;
                                        C145216qE c145216qE = (C145216qE) c0m4.get();
                                        Context context2 = c41681s6.A0C;
                                        c145216qE.A03(context2, c62082rd, c41681s6, LoggingConfiguration.A00("TincanThreadView").A00(), AbstractC145226qF.A00(c62082rd.requireContext(), fbUserSession, mailboxThreadSourceKey));
                                        C02M.A00(-472040016);
                                        c145206qC.A02.A00.get();
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549195745897L) && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549196532334L)) {
                                            ((C145626r0) c145206qC.A00.A00.get()).A01 = true;
                                        }
                                        ((C145246qI) ((C145216qE) c0m4.get()).A00.get()).A07 = (C145626r0) c145206qC.A00.A00.get();
                                        C145216qE c145216qE2 = (C145216qE) c0m4.get();
                                        C24750yX.A0C(context2);
                                        C145636r1 c145636r1 = (C145636r1) AbstractC272018e.A08(context2, null, 67142);
                                        InterfaceC76673fl interfaceC76673fl = c145636r1.A00.A00.A00;
                                        C36571hz c36571hz = (C36571hz) C1C7.A01(null, interfaceC76673fl, fbUserSession, 16670);
                                        c145636r1.A03.A00.get();
                                        Context contextRequireContext = c62082rd.requireContext();
                                        if (AbstractC40721qH.A00(contextRequireContext)) {
                                            C24750yX.A0F(contextRequireContext);
                                            ((C32857FdU) C273318u.A05(contextRequireContext, 66325)).A01.A00.get();
                                            upButtonConfig = new UpButtonConfig(new CustomUpButtonConfig(), null, ECE.A00(256));
                                        } else if (z4) {
                                            upButtonConfig = AbstractC34111dN.A02;
                                        } else if (zA09) {
                                            upButtonConfig = AbstractC34111dN.A01;
                                        } else if (!AbstractC31971Xk.A00(contextRequireContext)) {
                                            upButtonConfig = AbstractC34111dN.A00;
                                        }
                                        C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 98407);
                                        C273418w c273418wA012 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 65743);
                                        C0X0 childFragmentManager = c62082rd.mHost != null ? c62082rd.mChildFragmentManager : c62082rd.getChildFragmentManager();
                                        C24750yX.A0C(childFragmentManager);
                                        C51332Ox c51332OxA0D = c36571hz.A0D();
                                        InterfaceC36401HRb interfaceC36401HRb = new InterfaceC36401HRb() { // from class: X.6r3
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // p000X.InterfaceC36401HRb
                                            public final void CcD() {
                                                Fragment fragment = c62082rd;
                                                if (AbstractC33407Fp8.A00(fragment.requireContext(), fbUserSession, upButtonConfig.A02) || !(fragment instanceof InterfaceC89624Gb)) {
                                                    return;
                                                }
                                                ((InterfaceC89624Gb) fragment).dismiss();
                                            }
                                        };
                                        C145666r4 c145666r4 = (C145666r4) c145636r1.A02.A00.get();
                                        C145676r5 c145676r5 = (C145676r5) c145636r1.A01.A00.get();
                                        C64N c64n = (C64N) c273418wA01.A00.get();
                                        C51442Pk c51442Pk = (C51442Pk) c273418wA012.A00.get();
                                        Context contextRequireContext2 = c62082rd.requireContext();
                                        if (threadKey.A15() && AbstractC40721qH.A00(contextRequireContext2)) {
                                            c36571hz.A02.get();
                                            C24750yX.A0G(c36571hz.A00, 0);
                                            z2 = true;
                                            if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36316448161672312L)) {
                                            }
                                            LithoView lithoViewA002 = c145216qE2.A00(new C145706r8(childFragmentManager, fbUserSession, threadKey, c51442Pk, c64n, c145676r5, c145666r4, upButtonConfig, interfaceC36401HRb, new C63972v5(c62082rd, 1), c51332OxA0D, (C4H5) c62082rd, c144406om, string2, str2, z2, z6, zA09, zA09, zA09));
                                            C02M.A00(-102491191);
                                            AbstractC145966rZ.A00(lithoViewA002, -2);
                                            list.add(lithoViewA002);
                                            c144316oc.A09 = lithoViewA002;
                                            lithoViewA002.setId(R.id._name_removed__res_0x7f0b0f05);
                                            c145196qB.addView(lithoViewA002);
                                        } else {
                                            z2 = false;
                                            LithoView lithoViewA0022 = c145216qE2.A00(new C145706r8(childFragmentManager, fbUserSession, threadKey, c51442Pk, c64n, c145676r5, c145666r4, upButtonConfig, interfaceC36401HRb, new C63972v5(c62082rd, 1), c51332OxA0D, (C4H5) c62082rd, c144406om, string2, str2, z2, z6, zA09, zA09, zA09));
                                            C02M.A00(-102491191);
                                            AbstractC145966rZ.A00(lithoViewA0022, -2);
                                            list.add(lithoViewA0022);
                                            c144316oc.A09 = lithoViewA0022;
                                            lithoViewA0022.setId(R.id._name_removed__res_0x7f0b0f05);
                                            c145196qB.addView(lithoViewA0022);
                                        }
                                    } catch (Throwable th) {
                                        C02M.A00(1622158102);
                                        throw th;
                                    }
                                } finally {
                                    C25W.A01(null, new TitleBarCreateViewEnd(threadKey.A0z().hashCode()));
                                }
                            }
                        }
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
                        frameLayout3.setId(R.id._name_removed__res_0x7f0b0eff);
                        if (threadKey.A12() && !AbstractC31971Xk.A00(context) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314927741281369L)) {
                            C03R c03rA06 = C144316oc.A06(c144316oc);
                            C144526oy c144526oy = (C144526oy) c03rA06.first;
                            FrameLayout frameLayout4 = (FrameLayout) c03rA06.second;
                            ViewGroup coordinatorLayout = new CoordinatorLayout(context, null);
                            coordinatorLayout.setId(R.id._name_removed__res_0x7f0b0f03);
                            AbstractC145966rZ.A00(frameLayout4, -1);
                            coordinatorLayout.addView(frameLayout4);
                            coordinatorLayout.addView(c144316oc.A03);
                            coordinatorLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
                            C0M4 c0m42 = c144316oc.A0Y.A00;
                            C18P.A11(coordinatorLayout, (MigColorScheme) c0m42.get());
                            C144346og c144346og = c144316oc.A0f;
                            MigColorScheme migColorScheme = (MigColorScheme) c0m42.get();
                            C24750yX.A0H(frameLayout4, 0, migColorScheme);
                            c144346og.A01 = threadKey;
                            c144346og.A03 = migColorScheme;
                            CoordinatorLayoutBehaviorDelegator coordinatorLayoutBehaviorDelegator = new CoordinatorLayoutBehaviorDelegator();
                            ViewGroup.LayoutParams layoutParams2 = frameLayout4.getLayoutParams();
                            C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                            C43461va c43461va = (C43461va) layoutParams2;
                            Object objA00 = C144346og.A00(c144346og);
                            if (objA00 != null) {
                                EnumC65362xd enumC65362xd = EnumC65362xd.A02;
                                Map map = coordinatorLayoutBehaviorDelegator.A01;
                                if (!map.containsKey(enumC65362xd)) {
                                    coordinatorLayoutBehaviorDelegator.A00((CoordinatorLayout.Behavior) objA00, enumC65362xd);
                                }
                                C152477Bg c152477Bg = (C152477Bg) map.get(enumC65362xd);
                                if (c152477Bg != null) {
                                    c152477Bg.A00 = true;
                                }
                                ((OverScrollActionBehavior) objA00).A0G = c144346og.A0A;
                                C144346og.A02(c144346og);
                                C144346og.A01(c144346og);
                                c43461va.A01(coordinatorLayoutBehaviorDelegator);
                                frameLayout4.setLayoutParams(c43461va);
                                frameLayout4.requestLayout();
                            }
                            c144526oy.A00 = coordinatorLayout;
                            c144316oc.A01 = coordinatorLayout;
                            coordinatorLayout.setImportantForAccessibility(1);
                            coordinatorLayout.setFocusable(true);
                            coordinatorLayout.setFocusableInTouchMode(true);
                            viewGroup2 = coordinatorLayout;
                        } else {
                            C03R c03rA062 = C144316oc.A06(c144316oc);
                            C144526oy c144526oy2 = (C144526oy) c03rA062.first;
                            ViewGroup viewGroupA02 = (FrameLayout) c03rA062.second;
                            AbstractC142366lK abstractC142366lK2 = (AbstractC142366lK) c0k4.getValue();
                            if (abstractC142366lK2 != null) {
                                viewGroupA02 = abstractC142366lK2.A02(viewGroupA02);
                            }
                            AbstractC145966rZ.A00(viewGroupA02, -1);
                            FrameLayout frameLayout5 = new FrameLayout(context);
                            frameLayout5.addView(viewGroupA02);
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            AbstractC145966rZ.A00(frameLayout5, -1);
                            linearLayout.addView(frameLayout5);
                            linearLayout.addView(c144316oc.A03);
                            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
                            c144526oy2.A00 = linearLayout;
                            linearLayout.setImportantForAccessibility(1);
                            linearLayout.setFocusable(true);
                            linearLayout.setFocusableInTouchMode(true);
                            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata3 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
                            if (threadViewAiBotParamsMetadata3 == null || !threadViewAiBotParamsMetadata3.A0P) {
                                linearLayout.requestFocus();
                                viewGroup2 = linearLayout;
                            } else {
                                viewGroup2 = linearLayout;
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup2;
                        ThreadViewDisableComposerParamsMetadata threadViewDisableComposerParamsMetadata = (ThreadViewDisableComposerParamsMetadata) heterogeneousMap.A00(ThreadViewDisableComposerParamsMetadata.A01);
                        if (threadViewDisableComposerParamsMetadata == null || !threadViewDisableComposerParamsMetadata.A00) {
                            int id = c145196qB.getId();
                            C146176s7 c146176s7 = (C146176s7) c144316oc.A0T.A00.get();
                            C137236bs c137236bs = c144316oc.A0o;
                            C6BA c6ba = c144316oc.A0l;
                            MailboxThreadSourceKey mailboxThreadSourceKey2 = c144316oc.A0u;
                            C62082rd c62082rd2 = c144316oc.A0Q;
                            AbstractC90674Kz abstractC90674Kz = c144316oc.A0R;
                            EnumC28021Bz enumC28021Bz2 = c144316oc.A0m;
                            if (enumC28021Bz2 == null || (string = enumC28021Bz2.toString()) == null) {
                                string = EnumC28021Bz.A1r.toString();
                            }
                            C144386ok c144386ok = c144316oc.A0e;
                            InterfaceC30152EAm interfaceC30152EAm = c144316oc.A0F;
                            Bundle bundle2 = c144316oc.A0M;
                            EB6 c146196s9 = c144316oc.A0G;
                            if (c146196s9 == null) {
                                c146196s9 = new C146196s9();
                            }
                            lithoViewA00 = c146176s7.A00(context, bundle2, frameLayout2, c62082rd2, fbUserSession, abstractC90674Kz, c144386ok, c6ba, null, (InterfaceC144396ol) c144316oc.A0a, null, interfaceC30152EAm, c146196s9, c137236bs, c143526nJ, heterogeneousMap, mailboxThreadSourceKey2, (C21450ANe) c144316oc.A0z.getValue(), string, id);
                            AbstractC145966rZ.A00(lithoViewA00, -2);
                            list.add(lithoViewA00);
                            c144316oc.A06 = lithoViewA00;
                            lithoViewA00.setId(R.id._name_removed__res_0x7f0b0efd);
                        } else {
                            lithoViewA00 = null;
                        }
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        linearLayout2.setClipChildren(false);
                        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                        frameLayout3.addView(linearLayout2);
                        InterfaceC76503fR interfaceC76503fR = c144316oc.A0a;
                        if (interfaceC76503fR != null) {
                            interfaceC76503fR.D6f(viewGroup3, frameLayout3, c144316oc.A04, linearLayout2, lithoViewA00);
                        }
                        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata4 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
                        if (threadViewAiBotParamsMetadata4 == null || !threadViewAiBotParamsMetadata4.A0P) {
                            Bundle bundle3 = c144316oc.A0M;
                            Serializable serializable = bundle3 != null ? bundle3.getSerializable("ai_bot_thread_view_state") : null;
                            if (!(serializable instanceof C74E) || (c74e = (C74E) serializable) == null) {
                                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata5 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
                                boolean z7 = (threadViewAiBotParamsMetadata5 == null || threadViewAiBotParamsMetadata5.A0f) ? false : true;
                                C43021uj c43021uj = (C43021uj) AbstractC29061Hl.A04(context, fbUserSession, 66035);
                                if (zA13 && C144316oc.A02(c144316oc).A1T(C18O.A0g(threadKey)) && !z7 && c43021uj.A05()) {
                                    c74e = C74E.A04;
                                } else {
                                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata6 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
                                    if (threadViewAiBotParamsMetadata6 != null) {
                                        c74e = threadViewAiBotParamsMetadata6.A00;
                                    }
                                    linearLayout2.addView(viewGroup3);
                                    frameLayout = c144316oc.A04;
                                    if (frameLayout != null) {
                                        linearLayout2.addView(frameLayout);
                                    }
                                    if (lithoViewA00 != null) {
                                        linearLayout2.addView(lithoViewA00);
                                    }
                                    linearLayout2.setId(R.id._name_removed__res_0x7f0b0f00);
                                    c145196qB.addView(frameLayout3);
                                    if (zA13 && C144316oc.A02(c144316oc).A0o()) {
                                        AbstractC90674Kz abstractC90674Kz2 = c144316oc.A0R;
                                        c144316oc.A0E = (C53898QiE) abstractC90674Kz2.A00(148469);
                                        c144316oc.A0D = (C52794PtU) abstractC90674Kz2.A00(148466);
                                        AbstractC272018e.A05(147872);
                                        c144316oc.A0C = new C3Iq(context, fbUserSession, abstractC90674Kz2, (C1731786q) c144316oc.A10.getValue());
                                    }
                                    lithoViewA01 = (zA13 || !C144316oc.A08(c144316oc)) ? null : C144316oc.A01(c144316oc);
                                    if (zA13 && C144316oc.A02(c144316oc).A0o()) {
                                        if (C144316oc.A00(c144316oc) > 0) {
                                            c140056gy = null;
                                        } else {
                                            DraggableViewContainer draggableViewContainer2 = new DraggableViewContainer(context, null, 0);
                                            draggableViewContainer2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                            C3Iq c3Iq2 = c144316oc.A0C;
                                            if (c3Iq2 != null) {
                                                C62082rd c62082rd3 = c144316oc.A0Q;
                                                MailboxThreadSourceKey mailboxThreadSourceKey3 = c144316oc.A0u;
                                                ThreadKey threadKey2 = mailboxThreadSourceKey3.A00;
                                                c3Iq2.A01 = threadKey2;
                                                C145246qI c145246qI = (C145246qI) C273418w.A0D(c3Iq2.A08);
                                                Context contextRequireContext3 = c62082rd3.requireContext();
                                                AbstractC90674Kz abstractC90674Kz3 = c3Iq2.A04;
                                                C73J c73j = new C73J();
                                                ((C4N1) c73j).A00 = contextRequireContext3.getApplicationContext();
                                                BitSet bitSet = new BitSet(2);
                                                bitSet.clear();
                                                c73j.A02 = mailboxThreadSourceKey3;
                                                bitSet.set(0);
                                                c73j.A00 = C1CL.A02(fbUserSession);
                                                bitSet.set(1);
                                                c73j.A01 = abstractC90674Kz3;
                                                AbstractC120205lZ.A00(bitSet, new String[]{"dataKey", "viewerContext"}, 2);
                                                c145246qI.A0A(c62082rd3, LoggingConfiguration.A00("AIBotEmbodimentView").A00(), c73j, false);
                                                C0K4 c0k42 = c3Iq2.A0C;
                                                ((C53898QiE) c0k42.getValue()).A01 = ((C61W) AbstractC29061Hl.A04(c3Iq2.A03, fbUserSession, 68995)).Aid(threadKey2).A01;
                                                ((C53898QiE) c0k42.getValue()).A02(((C45401z8) C273418w.A0D(c3Iq2.A06)).A0R(String.valueOf(threadKey2.A0x())));
                                                c3Iq2.A02 = new C53434QHd(fbUserSession, c3Iq2);
                                                C52794PtU c52794PtU = (C52794PtU) c3Iq2.A0D.getValue();
                                                C53434QHd c53434QHd = c3Iq2.A02;
                                                if (c53434QHd == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                c52794PtU.A03.A05.add(c53434QHd);
                                            }
                                            View view = c144316oc.A03;
                                            if (view != null && (c3Iq = c144316oc.A0C) != null) {
                                                c3Iq.A00 = view;
                                            }
                                            C53898QiE c53898QiE = c144316oc.A0E;
                                            if (c53898QiE != null) {
                                                C144366oi c144366oi = c144316oc.A0g;
                                                C24750yX.A0G(c144366oi, 0);
                                                c53898QiE.A05.add(c144366oi);
                                                c144366oi.A00(c53898QiE.A00.A00());
                                                c144366oi.A01(c53898QiE.A03);
                                            }
                                            C144316oc.A02(c144316oc);
                                            draggableViewContainer2.A0F = C18N.A1X(C1CO.A08(), 36321052365177933L);
                                            C144316oc.A02(c144316oc);
                                            draggableViewContainer2.A0E = !C1CO.A0C(36321052365177933L);
                                            draggableViewContainer2.A0L.add(new C54385R3k(fbUserSession, c144316oc.A0u.A00, c144316oc));
                                            draggableViewContainer2.A0C = new E52(c144316oc, 0);
                                            c140056gy = draggableViewContainer2;
                                        }
                                        c140056gy2 = c140056gy;
                                    }
                                    c144316oc.A05 = c140056gy2;
                                    if (!c144316oc.A0K && (lithoView2 = c144316oc.A09) != null && c144316oc.A0m == EnumC28021Bz.A1p) {
                                        lithoView2.setImportantForAccessibility(4);
                                    }
                                    if (!zA01) {
                                        c144316oc.A02 = c145196qB;
                                        EB6 eb6 = c144316oc.A0G;
                                        if (eb6 != null) {
                                            eb6.D4B(c145196qB, zA09);
                                        }
                                        EB6 eb62 = c144316oc.A0G;
                                        if (eb62 != null) {
                                            eb62.Cxa(c144316oc.A06);
                                        }
                                    } else if (z && (tcx = c144316oc.A0B) != null && (lithoView = c144316oc.A06) != null) {
                                        tcx.A01 = new WeakReference(lithoView);
                                        lithoView.getViewTreeObserver().addOnGlobalLayoutListener(tcx.A02);
                                    }
                                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata7 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
                                    boolean z8 = threadViewAiBotParamsMetadata7 == null ? threadViewAiBotParamsMetadata7.A0J : false;
                                    if (!zA01 || z8) {
                                        C6HL.A02(c144316oc.A0h);
                                        C6HL.A01(c145196qB, zA09);
                                    }
                                    FrameLayout frameLayout6 = new FrameLayout(context);
                                    frameLayout6.setId(R.id._name_removed__res_0x7f0b0efe);
                                    frameLayout6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                    frameLayout6.setClickable(true);
                                    frameLayout6.addView(c145196qB);
                                    frameLayout6.addView(frameLayout2);
                                    if (lithoViewA01 != null) {
                                        frameLayout6.addView(lithoViewA01);
                                    }
                                    draggableViewContainer = c144316oc.A05;
                                    if (draggableViewContainer != null) {
                                        frameLayout6.addView(draggableViewContainer);
                                    }
                                    C02M.A00(1744244860);
                                    this.threadViewContainerView = frameLayout6;
                                    C63982v6 c63982v6 = new C63982v6(this, 0);
                                    this.colorSchemeUpdateObserver = c63982v6;
                                    c35301fk = this.colorSchemeUpdateAnnouncer;
                                    if (c35301fk == null) {
                                        c35301fk.A00(c63982v6);
                                        ((MessagingPerformanceLogger) this.messagingPerformanceLogger$delegate.A00.get()).A0S(iHashCode, "threadview_oncreateview_end");
                                        if (viewGroup != null && viewGroup.findFocus() != null) {
                                            ViewGroup viewGroup4 = this.threadViewContainerView;
                                            if (viewGroup4 != null) {
                                                viewGroup4.setFocusableInTouchMode(true);
                                            }
                                            ViewGroup viewGroup5 = this.threadViewContainerView;
                                            if (viewGroup5 != null) {
                                                viewGroup5.requestFocus();
                                            }
                                        }
                                        C25W.A01(null, new ThreadViewLifecycleListenerOnCreateViewStart(A01(this).A0z().hashCode()));
                                        ViewGroup viewGroup6 = this.threadViewContainerView;
                                        if (viewGroup6 == null) {
                                            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                                            C0DX.A08(-1171126972, iA02);
                                            throw illegalStateExceptionA0O;
                                        }
                                        A1Y(new OnCreateView(viewGroup6));
                                        C25W.A01(null, new ThreadViewLifecycleListenerOnCreateViewEnd(A01(this).A0z().hashCode()));
                                        C25W.A01(null, new ThreadViewOnCreateViewEnd(iHashCode));
                                        ViewGroup viewGroup7 = this.threadViewContainerView;
                                        C0DX.A08(1116591855, iA02);
                                        return viewGroup7;
                                    }
                                    str = "colorSchemeUpdateAnnouncer";
                                }
                            }
                            if (c74e == null || !c74e.A02()) {
                                linearLayout2.addView(viewGroup3);
                                frameLayout = c144316oc.A04;
                                if (frameLayout != null) {
                                }
                                if (lithoViewA00 != null) {
                                }
                                linearLayout2.setId(R.id._name_removed__res_0x7f0b0f00);
                            } else if (interfaceC76503fR != null) {
                                if (c144316oc.A0I || (threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892)) == null) {
                                    f = 100.0f;
                                    interfaceC76503fR.AMG(c74e, f);
                                    interfaceC76503fR.A7x(c74e);
                                    interfaceC76503fR.DAn(bundle3 == null);
                                } else {
                                    boolean z9 = bundle3 != null ? bundle3.getBoolean(AbstractC22351AkC.A00(547)) : threadViewAiBotParamsMetadata.A0N;
                                    f = 50.0f;
                                    if (!z9) {
                                    }
                                    interfaceC76503fR.AMG(c74e, f);
                                    interfaceC76503fR.A7x(c74e);
                                    interfaceC76503fR.DAn(bundle3 == null);
                                }
                            }
                            c145196qB.addView(frameLayout3);
                            if (zA13) {
                                AbstractC90674Kz abstractC90674Kz22 = c144316oc.A0R;
                                c144316oc.A0E = (C53898QiE) abstractC90674Kz22.A00(148469);
                                c144316oc.A0D = (C52794PtU) abstractC90674Kz22.A00(148466);
                                AbstractC272018e.A05(147872);
                                c144316oc.A0C = new C3Iq(context, fbUserSession, abstractC90674Kz22, (C1731786q) c144316oc.A10.getValue());
                            }
                            if (zA13) {
                                if (zA13) {
                                    if (C144316oc.A00(c144316oc) > 0) {
                                    }
                                    c140056gy2 = c140056gy;
                                }
                                c144316oc.A05 = c140056gy2;
                                if (!c144316oc.A0K) {
                                    lithoView2.setImportantForAccessibility(4);
                                }
                                if (!zA01) {
                                }
                                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata72 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
                                if (threadViewAiBotParamsMetadata72 == null) {
                                }
                                if (!zA01) {
                                    C6HL.A02(c144316oc.A0h);
                                    C6HL.A01(c145196qB, zA09);
                                    FrameLayout frameLayout62 = new FrameLayout(context);
                                    frameLayout62.setId(R.id._name_removed__res_0x7f0b0efe);
                                    frameLayout62.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                    frameLayout62.setClickable(true);
                                    frameLayout62.addView(c145196qB);
                                    frameLayout62.addView(frameLayout2);
                                    if (lithoViewA01 != null) {
                                    }
                                    draggableViewContainer = c144316oc.A05;
                                    if (draggableViewContainer != null) {
                                    }
                                    C02M.A00(1744244860);
                                    this.threadViewContainerView = frameLayout62;
                                    C63982v6 c63982v62 = new C63982v6(this, 0);
                                    this.colorSchemeUpdateObserver = c63982v62;
                                    c35301fk = this.colorSchemeUpdateAnnouncer;
                                    if (c35301fk == null) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    MibThreadInitParamsMetadata mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) heterogeneousMap.A00(MibThreadInitParamsMetadata.A0Q);
                    z = true;
                    if (!(mibThreadInitParamsMetadata != null ? mibThreadInitParamsMetadata.A0K : false)) {
                    }
                    AnonymousClass289 anonymousClass2893 = MibThreadInitParamsMetadata.A0Q;
                    c144316oc.A0I = heterogeneousMap.A00(anonymousClass2893) != null;
                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata22 = c144316oc.A0i;
                    if (threadViewAiBotParamsMetadata22 != null) {
                    }
                    AnonymousClass289 anonymousClass28922 = ThreadViewAiBotParamsMetadata.A10;
                    heterogeneousMap.A00(anonymousClass28922);
                    final FbUserSession fbUserSession2 = c144316oc.A0P;
                    ThreadKey threadKey3 = c144316oc.A0b;
                    zA13 = threadKey3.A13();
                    if (!zA13) {
                    }
                }
            } catch (Throwable th2) {
                C02M.A00(-1708795368);
                throw th2;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1035723150);
        super.onDestroy();
        ARf(DestroyActivityEvent.A03);
        A1Y(OnDestroy.A00);
        A1Y(new OnThreadDestroyed(this.threadKey));
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.mobileConfig$delegate.A00.get())).Ac4(36322598552030355L)) {
            C17340kF c17340kF = A01;
            if (c17340kF != null) {
                if (this.fbUserSession != null) {
                    Context contextRequireContext = requireContext();
                    MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) this.dataKey$delegate.getValue();
                    FbUserSession fbUserSession = this.fbUserSession;
                    if (fbUserSession != null) {
                        c17340kF.A04(C120185lX.A00(contextRequireContext, C1CL.A02(fbUserSession), mailboxThreadSourceKey));
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            C17340kF c17340kF2 = A02;
            if (c17340kF2 != null) {
                Context contextRequireContext2 = requireContext();
                FbUserSession fbUserSession2 = this.fbUserSession;
                if (fbUserSession2 != null) {
                    c17340kF2.A04(AbstractC145226qF.A00(contextRequireContext2, fbUserSession2, (MailboxThreadSourceKey) this.dataKey$delegate.getValue()));
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            C17340kF c17340kF3 = A00;
            if (c17340kF3 != null) {
                Context contextRequireContext3 = requireContext();
                FbUserSession fbUserSession3 = this.fbUserSession;
                if (fbUserSession3 != null) {
                    c17340kF3.A04(AnonymousClass733.A00(contextRequireContext3, fbUserSession3, HeterogeneousMap.A02, (MailboxThreadSourceKey) this.dataKey$delegate.getValue()));
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
        } else if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.mobileConfig$delegate.A00.get())).Ac4(2342165607765527697L)) {
            C17340kF c17340kF4 = A02;
            if (c17340kF4 != null) {
                C17340kF.A00(c17340kF4, -1);
            }
            C17340kF c17340kF5 = A01;
            if (c17340kF5 != null) {
                C17340kF.A00(c17340kF5, -1);
            }
            C17340kF c17340kF6 = A00;
            if (c17340kF6 != null) {
                C17340kF.A00(c17340kF6, -1);
            }
        }
        this.handler.removeCallbacksAndMessages(null);
        Runnable runnable = this.surveyTimerRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.surveyTimerRunnable = null;
        }
        this.optimisticSyncResponder = null;
        G3G g3g = this.optimisticSyncMonitor;
        if (g3g != null) {
            g3g.A01 = null;
            InterfaceC112105Nb interfaceC112105Nb = g3g.A02;
            if (interfaceC112105Nb != null) {
                interfaceC112105Nb.Cp8(g3g.A03);
            }
            g3g.A02 = null;
            g3g.A00 = null;
        }
        this.optimisticSyncMonitor = null;
        A1U((AbstractC90684La) this.surfaceTTRCFragmentLifecycleListener$delegate.A00.get());
        C0DX.A08(-327033194, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0024  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroyView() {
        C144316oc c144316oc;
        String str;
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup;
        int iA02 = C0DX.A02(-1372905992);
        C4KZ c4kz = this.colorSchemeUpdateObserver;
        if (c4kz == null) {
            c144316oc = this.threadViewCreator;
            if (c144316oc == null) {
                C53898QiE c53898QiE = c144316oc.A0E;
                if (c53898QiE != null) {
                    C144366oi c144366oi = c144316oc.A0g;
                    C24750yX.A0G(c144366oi, 0);
                    c53898QiE.A05.remove(c144366oi);
                }
                C3Iq c3Iq = c144316oc.A0C;
                if (c3Iq != null) {
                    C52794PtU c52794PtU = (C52794PtU) c3Iq.A0D.getValue();
                    ViewGroup viewGroup2 = c52794PtU.A01;
                    if (viewGroup2 != null) {
                        c52794PtU.A00(viewGroup2);
                    }
                    if (c52794PtU.A08) {
                        C52789PtP c52789PtP = c52794PtU.A04;
                        C54037Qmk c54037Qmk = c52789PtP.A06;
                        if (c54037Qmk != null) {
                            FrameLayout frameLayout = c54037Qmk.A09;
                            ViewParent parent = frameLayout.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                viewGroup.removeView(frameLayout);
                            }
                        }
                        C54037Qmk c54037Qmk2 = c52789PtP.A06;
                        if (c54037Qmk2 != null) {
                            C54517R9e c54517R9e = c52789PtP.A05;
                            C24750yX.A0G(c54517R9e, 0);
                            c54037Qmk2.A0A.remove(c54517R9e);
                        }
                        C54037Qmk c54037Qmk3 = c52789PtP.A06;
                        if (c54037Qmk3 != null) {
                            c54037Qmk3.A05();
                        }
                    }
                    C53900QiG c53900QiG = c52794PtU.A03;
                    c53900QiG.A02 = null;
                    c53900QiG.A03 = new P1N(null, null, null, null, 63);
                    c52794PtU.A08 = false;
                    c52794PtU.A01 = null;
                    c52794PtU.A07 = false;
                    C53898QiE c53898QiE2 = (C53898QiE) c3Iq.A0C.getValue();
                    c53898QiE2.A00 = new C130476Cb(false, false, false, false);
                    c53898QiE2.A04 = false;
                    C53434QHd c53434QHd = c3Iq.A02;
                    if (c53434QHd != null) {
                        ((C52794PtU) c3Iq.A0D.getValue()).A03.A05.remove(c53434QHd);
                        c3Iq.A02 = null;
                    }
                }
                C1731786q c1731786q = (C1731786q) c144316oc.A10.getValue();
                if (c1731786q != null) {
                    c1731786q.A00 = new BTN((List) null, 3, 11);
                    c1731786q.A01 = null;
                }
                AbstractC142366lK abstractC142366lK = (AbstractC142366lK) c144316oc.A12.getValue();
                if (abstractC142366lK != null) {
                    C25694C4p c25694C4p = (C25694C4p) abstractC142366lK;
                    InterfaceC880948m interfaceC880948m = c25694C4p.A0J;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    c25694C4p.A0J = null;
                    C23065AwW c23065AwW = c25694C4p.A0B;
                    if (c23065AwW != null) {
                        c23065AwW.A0P();
                        if (C18N.A1X(C1CO.A08(), 36323887043597136L)) {
                            c23065AwW.A0Q();
                        }
                        c23065AwW.A0F = null;
                        C55C c55c = c23065AwW.A0E;
                        if (c55c != null) {
                            c23065AwW.A0P();
                            c55c.A00 = null;
                            if (C18N.A1X(C1CO.A08(), 36323887043662673L)) {
                                c55c.A01 = null;
                            }
                        }
                        c23065AwW.A0E = null;
                    }
                    C23064AwU c23064AwU = c25694C4p.A0A;
                    if (c23064AwU != null) {
                        c23064AwU.A07 = null;
                    }
                }
                InterfaceC76503fR interfaceC76503fR = c144316oc.A0a;
                if (interfaceC76503fR != null) {
                    interfaceC76503fR.AO0();
                }
                C27793D4m c27793D4m = c144316oc.A0A;
                if (c27793D4m != null) {
                    InterfaceC880948m interfaceC880948m2 = c27793D4m.A02;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    c27793D4m.A01 = null;
                }
                C6HL.A03(c144316oc.A0h);
                View view2 = c144316oc.A02;
                if (view2 != null) {
                    C6HL.A00(view2);
                }
                EB6 eb6 = c144316oc.A0G;
                if (eb6 != null) {
                    eb6.destroy();
                }
                TCX tcx = c144316oc.A0B;
                if (tcx != null) {
                    WeakReference weakReference = tcx.A01;
                    if (weakReference != null && (view = (View) weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener(tcx.A02);
                    }
                    tcx.A00 = 0;
                }
                List<LithoView> list = c144316oc.A0y;
                for (LithoView lithoView : list) {
                    lithoView.A0m();
                    lithoView.A0y();
                }
                list.clear();
                A1Y(OnDestroyView.A00);
                this.threadViewContainerView = null;
                if (this.anchoredMessageIdOrPk != null && this.matchedRanges != null) {
                    C8AW c8aw = (C8AW) C273418w.A0D(this.jumpToSearchedMessageHandler$delegate);
                    MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) this.dataKey$delegate.getValue();
                    FbUserSession fbUserSession = this.fbUserSession;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                    } else {
                        c8aw.A01(fbUserSession, mailboxThreadSourceKey);
                    }
                }
                super.onDestroyView();
                C0DX.A08(-110678187, iA02);
                return;
            }
            str = "threadViewCreator";
        } else {
            C35301fk c35301fk = this.colorSchemeUpdateAnnouncer;
            if (c35301fk == null) {
                str = "colorSchemeUpdateAnnouncer";
            } else {
                c35301fk.A01(c4kz);
                c144316oc = this.threadViewCreator;
                if (c144316oc == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-1556639732);
        super.onDetach();
        AbstractC12040Wu abstractC12040Wu = this.fragmentOnAttachListener;
        if (abstractC12040Wu != null) {
            this.mFragmentManager.A1H(abstractC12040Wu);
        }
        C144316oc c144316oc = this.threadViewCreator;
        if (c144316oc == null) {
            C24750yX.A0O("threadViewCreator");
            throw C0RU.createAndThrow();
        }
        C144526oy c144526oy = c144316oc.A0n;
        c144526oy.A04 = false;
        InterfaceC880948m interfaceC880948m = c144526oy.A03;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c144526oy.A03 = null;
        C0DX.A08(-1746731708, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1347343211);
        super.onPause();
        A1Y(new OnThreadBackgrounded());
        C0DX.A08(9585783, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1969943829);
        super.onResume();
        if (!this.isFragmentNewlyCreated) {
            A1Y(new OnThreadForegrounded());
        }
        this.isFragmentNewlyCreated = false;
        C0DX.A08(398449045, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        A1Y(new OnThreadSaveInstanceState(bundle, this.threadViewSurface));
        ARf(new OnSaveInstanceStateEvent(bundle));
        bundle.putBoolean("is_thread_open_state", this.isThreadOpen);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0X0 c0x0BjJ;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ((C4H1) this.debugEventLogger$delegate.A00.get()).A01(A01(this), "MsysThreadViewFragment onViewCreated");
        InterfaceC76213eg interfaceC76213eg = this.threadViewFragmentListener;
        if (interfaceC76213eg != null) {
            interfaceC76213eg.Ca4();
        }
        C144316oc c144316oc = this.threadViewCreator;
        if (c144316oc == null) {
            str = "threadViewCreator";
        } else {
            boolean zA09 = C144316oc.A09(c144316oc);
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) c144316oc.A0r.A00(ThreadViewAiBotParamsMetadata.A10);
            if (threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0J) {
                C6HL.A02(c144316oc.A0h);
                C6HL.A01(view, zA09);
            }
            A1Y(OnViewCreated.A00);
            A02(this);
            final InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.eventPublisher$delegate.getValue();
            if (interfaceC875945w == null || (c0x0BjJ = BjJ()) == null) {
                return;
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            final FbUserSession fbUserSession = this.fbUserSession;
            if (fbUserSession != null) {
                c0x0BjJ.A1M(new InterfaceC11980Wo(fbUserSession, interfaceC875945w) { // from class: X.77f
                    public final FbUserSession A00;
                    public final InterfaceC875945w A01;

                    {
                        this.A00 = fbUserSession;
                        this.A01 = interfaceC875945w;
                    }

                    @Override // p000X.InterfaceC11980Wo
                    public void C6n(String str2, Bundle bundle2) {
                        String string;
                        C24750yX.A0G(bundle2, 1);
                        if (!C24750yX.areEqual(bundle2.getString(TraceFieldType.AdhocEventName), "JUMP_TO_MESSAGE_KEY") || (string = bundle2.getString("MESSAGE_ID")) == null) {
                            return;
                        }
                        InterfaceC875945w interfaceC875945w2 = this.A01;
                        JumpToMessageEvent jumpToMessageEvent = new JumpToMessageEvent();
                        jumpToMessageEvent.A00 = string;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC875945w2.Cjl(jumpToMessageEvent);
                    }
                }, viewLifecycleOwner, "event_publisher_key");
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
