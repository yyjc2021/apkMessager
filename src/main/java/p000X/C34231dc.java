package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupEnd;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupStart;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.backpresshandler.impl.ThreadedRepliesBackpressHandlerImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.msys.thread.aibot.getinfo.contextmenu.AiBotGetInfoContextMenuFragment;
import com.facebook.messaging.profile.ProfilePopoverFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.businessthreadinitiator.BusinessThreadInitiatorMetadata;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnThreadClosed;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonObject;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1dc */
/* loaded from: classes2.dex */
public final class C34231dc extends C62082rd implements InterfaceC83873v4, AnonymousClass472, C4AH, C4Ib, InterfaceC880348f, C4CL {
    public static final String __redex_internal_original_name = "ThreadViewFragment";
    public int A00;
    public int A01;
    public Context A02;
    public Rect A03;
    public View A04;
    public ViewGroup A05;
    public LinearLayout A06;
    public C0X0 A07;
    public FbUserSession A08;
    public C49Y A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C35211fZ A0F;
    public C2BJ A0G;
    public ThreadKey A0H;
    public GroupThreadAssociatedFbGroup A0I;
    public C182418iB A0J;
    public MontageComposerFragmentParams A0K;
    public C45E A0L;
    public C141106is A0M;
    public C135536Wz A0N;
    public NavigationTrigger A0O;
    public NavigationTrigger A0P;
    public C60M A0Q;
    public C60O A0R;
    public MessageDeepLinkInfo A0S;
    public ThreadAndMaybeMessage A0T;
    public ThreadViewMessagesInitParams A0U;
    public ThreadViewParams A0V;
    public ThreadViewColorScheme A0W;
    public C136856bD A0Z;
    public C7BL A0a;
    public C6SR A0b;
    public C60K A0c;
    public RoundedCornersFrameLayout A0d;
    public Integer A0g;
    public String A0i;
    public Random A0j;
    public InterfaceC12750aj A0k;
    public InterfaceC12750aj A0l;
    public InterfaceC12750aj A0m;
    public InterfaceC12750aj A0n;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public C4EB A0z;
    public C4EB A10;
    public ThreadViewSurfaceOptions A11;
    public ThreadThemeInfo A12;
    public boolean A13;
    public LayoutInflater A0y = null;
    public boolean A0o = false;
    public final C0M4 A16 = new C271818c(16567);
    public final C48192Aj A1Z = (C48192Aj) C272118f.A01(67856);
    public final C0M4 A18 = new C271918d(this, 49310);
    public final C0M4 A19 = new C271818c(131140);
    public final C0M4 A1B = new C271818c(16618);
    public final C0M4 A1C = new C271818c(16658);
    public final C0M4 A1E = new C271818c(65608);
    public final C125295v3 A1a = (C125295v3) C272118f.A01(66115);
    public final C0M4 A1F = new C271918d(this, 82483);
    public final C0M4 A1W = new C271918d(this, 67586);
    public final C0M4 A1X = new C271918d(this, 67069);
    public final C0M4 A1A = new C271818c(65727);
    public final MessagingPerformanceLogger A1J = (MessagingPerformanceLogger) C272118f.A01(66918);
    public final C0M4 A17 = new C271818c(68129);
    public final C0M4 A1P = new C271818c(66919);
    public final C0M4 A1Q = new C271818c(66920);
    public final C0M4 A1R = new C271818c(66921);
    public final C0M4 A1U = new C271918d(98603);
    public final C0M4 A15 = new C271818c(131187);
    public final C0M4 A1D = new C271918d(66514);
    public final C0M4 A1M = new C271818c(67028);
    public final C0M4 A1O = new C271818c(131142);
    public final C0M4 A14 = new C271818c(82826);
    public final C0M4 A1Y = new C271818c(99991);
    public final C0M4 A1N = new C271918d(99868);
    public final C0M4 A1S = new C271918d(83179);
    public final C0M4 A1V = new C271918d(67372);
    public final C0M4 A1H = new C271818c(67346);
    public final C0M4 A1L = new C271818c(65750);
    public final C0M4 A1I = new C271918d(66216);
    public final C0M4 A1G = new C271918d(67747);
    public final C0M4 A1K = new C271918d(this, 98446);
    public final C0M4 A1T = new C271818c(66086);
    public C60G A0Y = C60G.A01;
    public EnumC28021Bz A0X = EnumC28021Bz.A1r;
    public int A0w = -1;
    public Capabilities A0e = C5TE.A06;
    public Boolean A0f = false;
    public long A0x = 0;
    public Runnable A0h = null;

    private int A01() {
        Random random;
        int i = this.A0w;
        if (i != -1 || (random = this.A0j) == null) {
            return i;
        }
        int iNextInt = random.nextInt(Integer.MAX_VALUE);
        this.A0w = iNextInt;
        return iNextInt;
    }

    private ThreadKey A02(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return this.A0H;
        }
        if (C2TH.A08(threadSummary)) {
            return ThreadKey.A0P(C2M9.A0S, threadSummary.A0i.A04);
        }
        if (C2TH.A07(threadSummary)) {
            return ThreadKey.A07(threadSummary.A0i.A04);
        }
        boolean zA0A = C2P5.A0A(threadSummary);
        ThreadKey threadKey = threadSummary.A0i;
        if (!zA0A) {
            return threadKey;
        }
        return new ThreadKey(C2M9.A0I, threadKey.A04, threadKey.A02, threadKey.A05, -1L, -1L, false);
    }

    public static C60U A03(C34231dc c34231dc) {
        C60O c60o = c34231dc.A0R;
        Preconditions.checkNotNull(c60o);
        return c60o.A08();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0016, code lost:
    
        if (r1 != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ThreadViewSurfaceOptions A04(C34231dc c34231dc) {
        ThreadViewSurfaceOptions threadViewSurfaceOptions = c34231dc.A11;
        ThreadViewSurfaceOptions threadViewSurfaceOptions2 = threadViewSurfaceOptions;
        if (threadViewSurfaceOptions == null) {
            Bundle bundle = c34231dc.mArguments;
            String str = "ThreadViewFragment must be created with its newInstance() method";
            ThreadViewSurfaceOptions threadViewSurfaceOptions3 = bundle;
            if (bundle != 0) {
                ThreadViewSurfaceOptions threadViewSurfaceOptions4 = (ThreadViewSurfaceOptions) bundle.getParcelable("args_surface_options");
                c34231dc.A11 = threadViewSurfaceOptions4;
                str = "ThreadViewFragment must be created with its newInstance() method and ThreadViewSurfaceOptions must be provided";
                threadViewSurfaceOptions3 = threadViewSurfaceOptions4;
                threadViewSurfaceOptions2 = threadViewSurfaceOptions4;
            }
            Preconditions.checkNotNull(threadViewSurfaceOptions3, str);
            throw C0RU.createAndThrow();
        }
        return threadViewSurfaceOptions2;
    }

    public static C34231dc A05(ThreadViewParams threadViewParams, ThreadViewSurfaceOptions threadViewSurfaceOptions) {
        C02M.A05("ThreadViewFragment.newInstance", -1685167670);
        try {
            C34231dc c34231dc = new C34231dc();
            Bundle bundle = new Bundle();
            bundle.putParcelable("args_surface_options", threadViewSurfaceOptions);
            if (threadViewParams != null) {
                bundle.putParcelable("args_thread_params", new OpaqueParcelable(threadViewParams));
            }
            c34231dc.setArguments(bundle);
            C02M.A00(-755734535);
            return c34231dc;
        } catch (Throwable th) {
            C02M.A00(-743113346);
            throw th;
        }
    }

    private void A06() {
        if (this.A0b == null || this.A06 != null || this.A02 == null) {
            return;
        }
        this.A06 = (LinearLayout) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b1736);
        this.A19.get();
        LinearLayout linearLayout = this.A06;
        LithoView lithoView = (LithoView) LayoutInflater.from(this.A02).inflate(C01932._name_removed__res_0x7f1e0390, (ViewGroup) linearLayout, false);
        lithoView.setClipChildren(false);
        linearLayout.addView(lithoView);
        AbstractC272018e.A05(67262);
        C6SR c6sr = this.A0b;
        C0X0 childFragmentManager = c6sr.mHost != null ? c6sr.mChildFragmentManager : c6sr.getChildFragmentManager();
        Preconditions.checkNotNull(childFragmentManager);
        C136446aX c136446aX = new InterfaceC36401HRb() { // from class: X.6aX
            public C136446aX() {
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x0043  */
            @Override // p000X.InterfaceC36401HRb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CcD() {
                C34231dc c34231dc = this.A00;
                c34231dc.A1J.A0Z(c34231dc.A0H);
                c34231dc.A0b.A0a.A1d();
                if (AbstractC33407Fp8.A00(c34231dc.requireContext(), c34231dc.A08, C34231dc.A04(c34231dc).A02.A02) || C34231dc.A0R(c34231dc)) {
                    return;
                }
                if (c34231dc.A0s) {
                    Context context = c34231dc.getContext();
                    if (context instanceof Activity) {
                        ((Activity) context).finish();
                        return;
                    }
                    if (!AbstractC31971Xk.A00(context)) {
                        C2BJ c2bjA00 = c34231dc.A0G;
                        if (c2bjA00 == null) {
                            AbstractC272018e.A05(67335);
                            c2bjA00 = C2B3.A00(c34231dc.requireContext(), c34231dc.A08, C2B8.A0M);
                            c34231dc.A0G = c2bjA00;
                        }
                        C60O c60o = c34231dc.A0R;
                        c2bjA00.A08(c60o != null ? c60o.A08().A03 : null, C34231dc.A0Q(c34231dc));
                        ((C40371pX) c34231dc.A15.get()).A00("Click on back_to_home button", C0RG.A15);
                    }
                }
                c34231dc.A0a.A00();
            }
        };
        ThreadViewColorScheme threadViewColorScheme = this.A0W;
        C134296Sd c134296Sd = this.A0b.A3Y;
        Preconditions.checkNotNull(c134296Sd);
        C6TQ c6tq = this.A0b.A0q;
        Preconditions.checkNotNull(c6tq);
        C136456aY c136456aY = new C136456aY(childFragmentManager, this.A08, this.A0b.A29, lithoView, c6tq, threadViewColorScheme, A04(this), c136446aX, c134296Sd);
        this.A0Y = c136456aY;
        if (!c136456aY.A0F) {
            c136456aY.A0F = true;
            C136456aY.A03(c136456aY, false, false);
        }
    }

    private void A07() {
        C60O c60o;
        C6SR c6sr;
        if (this.A13 || (c60o = this.A0R) == null || (c6sr = this.A0b) == null) {
            return;
        }
        this.A13 = true;
        C134266Sa c134266Sa = c6sr.A0k;
        C63522uB c63522uB = new C63522uB(this, 2);
        C24750yX.A0G(c134266Sa, 0);
        c60o.A00 = c134266Sa;
        C60S c60s = c60o.A0U.A00;
        c60s.removeObservers(c134266Sa);
        c60s.observe(c134266Sa, new C135526Wy(new C186618qK(new C135516Wx(c63522uB, c60o), 32)));
    }

    @NeverInline
    public static void A08(Intent intent, C34231dc c34231dc) {
        Parcelable parcelableExtra = intent.getParcelableExtra("server_thread_key");
        Preconditions.checkNotNull(parcelableExtra);
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00((ThreadKey) parcelableExtra);
        c141006ie.A02(EnumC28021Bz.A1r);
        c34231dc.A1b(new ThreadViewParams(c141006ie));
    }

    public static void A09(ServiceException serviceException, C34231dc c34231dc, boolean z) throws Resources.NotFoundException {
        View viewA0U;
        int i;
        if (!C18P.A1Y(c34231dc.A0l) || ((C4F2) c34231dc.A0A.get()).isConnected()) {
            final C136856bD c136856bD = c34231dc.A0Z;
            if (c136856bD == null) {
                c136856bD = (C136856bD) c34231dc.A0k.get();
                c34231dc.A0Z = c136856bD;
            }
            c136856bD.A03 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
            c136856bD.A08 = true;
            if (z) {
                viewA0U = c34231dc.A0b.A0a.mView;
                i = 48;
            } else {
                viewA0U = C62082rd.A0U(c34231dc, R.id._name_removed__res_0x7f0b16e3);
                c136856bD = c34231dc.A0Z;
                i = 80;
            }
            c136856bD.A00 = i;
            String strA00 = ((C125875wA) c34231dc.A18.get()).A00(serviceException, false, true);
            C24750yX.A0G(viewA0U, 0);
            C24750yX.A0G(strA00, 1);
            Context context = c136856bD.A09;
            View viewInflate = c136856bD.A0A.inflate(C01932._name_removed__res_0x7f1e05a3, (ViewGroup) new FrameLayout(context), false);
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0106);
            C24750yX.A0K(viewFindViewById, AbstractC36434HSp.A00(0));
            ((TextView) viewFindViewById).setText(strA00);
            c136856bD.A00();
            if (viewA0U.getWindowToken() == null) {
                C18960nH.A03(C136856bD.class, "show called with null window token -- ignoring");
                return;
            }
            c136856bD.A04 = viewA0U;
            int[] iArr = new int[2];
            viewA0U.getLocationInWindow(iArr);
            Drawable drawable = context.getResources().getDrawable(C01903.orca_anchorable_toast_background);
            PopupWindow popupWindow = new PopupWindow(context);
            c136856bD.A06 = popupWindow;
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackgroundDrawable(drawable);
            frameLayout.addView(viewInflate);
            int width = viewA0U.getWidth();
            c136856bD.A02 = width;
            if (c136856bD.A08) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(0, 0));
                c136856bD.A01 = frameLayout.getMeasuredHeight();
            }
            popupWindow.setContentView(frameLayout);
            popupWindow.setWidth(c136856bD.A02);
            popupWindow.setHeight(c136856bD.A01);
            popupWindow.setBackgroundDrawable(null);
            if (c136856bD.A03 > 0) {
                popupWindow.setAnimationStyle(android.R.style.Animation.Toast);
            } else {
                popupWindow.setAnimationStyle(0);
            }
            int i2 = c136856bD.A00;
            if (i2 == 48) {
                popupWindow.showAtLocation(viewA0U, 51, iArr[0], iArr[1] - c136856bD.A01);
            } else if (i2 == 80) {
                popupWindow.showAtLocation(viewA0U, 51, iArr[0], iArr[1] + viewA0U.getHeight());
            }
            if (c136856bD.A03 > 0) {
                Runnable runnable = new Runnable() { // from class: X.3Wr
                    public static final String __redex_internal_original_name = "AnchorableToast$show$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c136856bD.A00();
                    }
                };
                RunnableC72733Vz runnableC72733Vz = new RunnableC72733Vz();
                runnableC72733Vz.A00 = runnable;
                c136856bD.A07 = runnableC72733Vz;
                viewA0U.postDelayed(runnableC72733Vz, c136856bD.A03);
            }
            c136856bD.A05 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.3NF
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    View view;
                    C136856bD c136856bD2 = c136856bD;
                    PopupWindow popupWindow2 = c136856bD2.A06;
                    if (popupWindow2 == null || (view = c136856bD2.A04) == null) {
                        return;
                    }
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    int i3 = c136856bD2.A00;
                    int i4 = iArr2[0];
                    if (i3 != 48) {
                        popupWindow2.update(i4, iArr2[1] + view.getHeight(), c136856bD2.A02, c136856bD2.A01);
                        return;
                    }
                    int i5 = iArr2[1];
                    int i6 = c136856bD2.A01;
                    popupWindow2.update(i4, i5 - i6, c136856bD2.A02, i6);
                }
            };
            viewA0U.getViewTreeObserver().addOnGlobalLayoutListener(c136856bD.A05);
        }
    }

    public static void A0A(ThreadKey threadKey, ThreadKey threadKey2, C34231dc c34231dc, String str) {
        String str2;
        if (ThreadKey.A0q(threadKey) && ThreadKey.A0q(threadKey2)) {
            str2 = threadKey.A02 != threadKey2.A02 ? "thread_view_fragment_threadkey_mismatch_other_user_id" : "thread_view_fragment_threadkey_mismatch_viewer_user_id";
        } else {
            if (threadKey.A1J() || threadKey2.A1J()) {
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) c34231dc.A1I.get()).ACl("thread_view_fragment_thread_key_mismatch", 817894169);
                interfaceC09250JqACl.A8c("fragment_key", threadKey.toString());
                interfaceC09250JqACl.A8c(AbstractC22351AkC.A00(188), threadKey2.toString());
                interfaceC09250JqACl.A8c("result_type", str);
                interfaceC09250JqACl.report();
                return;
            }
            str2 = "thread_view_fragment_threadkey_mismatch";
        }
        C18N.A0I(c34231dc.A1A).DBI(str2, AbstractC10760Rg.A13("Fragment key: ", threadKey.toString(), " Result key: ", threadKey2.toString(), " Result type: ", str));
    }

    public static void A0B(C60U c60u, final C34231dc c34231dc) {
        if (C60U.A0A == c60u || !C2TH.A07(c60u.A03)) {
            return;
        }
        if (((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) C272118f.A01(68618))).Ac4(36318990784609081L)) {
            if (((C0Js) c34231dc.A1L.get()).now() - c34231dc.A0x > 3000) {
                c34231dc.A0Y.D51(true);
                View view = c34231dc.A04;
                if (view != null) {
                    view.removeCallbacks(c34231dc.A0h);
                }
                c34231dc.A0h = null;
                return;
            }
            if (c34231dc.A0h != null || c34231dc.A04 == null) {
                return;
            }
            c34231dc.A0Y.D51(false);
            Runnable runnable = new Runnable() { // from class: X.2xQ
                public static final String __redex_internal_original_name = "ThreadViewFragment$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C34231dc c34231dc2 = this.A00;
                    C60G c60g = c34231dc2.A0Y;
                    if (c60g != null) {
                        c60g.D51(true);
                        c34231dc2.A0h = null;
                    }
                }
            };
            c34231dc.A0h = runnable;
            c34231dc.A04.postDelayed(runnable, 3000L);
        }
    }

    private void A0C(ThreadViewMessagesInitParams threadViewMessagesInitParams) {
        C6SR c6sr = this.A0b;
        if (threadViewMessagesInitParams != null) {
            c6sr.A12 = threadViewMessagesInitParams;
            c6sr.A3S.C8C(threadViewMessagesInitParams);
            if (c6sr.A09 != null) {
                c6sr.A1c();
                c6sr.A0a.A1p(threadViewMessagesInitParams.A06);
            } else {
                c6sr.A0c = threadViewMessagesInitParams.A06;
            }
            C65282xV c65282xV = (C65282xV) c6sr.A3C.get();
            FbUserSession fbUserSession = c6sr.A0F;
            AnonymousClass066.A00(fbUserSession);
            Context context = c6sr.getContext();
            MigColorScheme migColorSchemeB0P = ((InterfaceC187048r6) c6sr.A3E.get()).B0P();
            C4IE c4ie = threadViewMessagesInitParams.A09;
            if (c4ie != null) {
                C27330Cso c27330Cso = (C27330Cso) c65282xV.A00.get();
                C24750yX.A0I(fbUserSession, context);
                C24750yX.A0G(migColorSchemeB0P, 3);
                if (c4ie == C4IE.A04) {
                    c27330Cso.A02.get();
                    C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeB0P);
                    c23061AwO.A0M(2132032854);
                    c23061AwO.A05(2132032855);
                    c23061AwO.A0D(new DBS(context, c27330Cso), 2132033563);
                    c23061AwO.A0B(new DialogInterface.OnClickListener() { // from class: X.3Mw
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            C24750yX.A0G(dialogInterface, 0);
                            dialogInterface.dismiss();
                        }
                    }, 2132019766);
                    c23061AwO.A03();
                }
            }
            Intent intent = threadViewMessagesInitParams.A00;
            if (intent != null) {
                AbstractC10200Or.A09(c6sr.getContext(), intent);
            }
            PlatformRefParams platformRefParams = threadViewMessagesInitParams.A04;
            if (platformRefParams != null && platformRefParams.A00()) {
                C0M4 c0m4 = c6sr.A2J;
                ((C6HS) c0m4.get()).A07(platformRefParams);
                if (C6SR.A03(c6sr).A02 != null) {
                    C6HS c6hs = (C6HS) c0m4.get();
                    FbUserSession fbUserSession2 = c6sr.A0F;
                    AnonymousClass066.A00(fbUserSession2);
                    c6hs.A06(fbUserSession2, c6sr.A0q.A0I.A04, null);
                }
                c6sr.A1G.A00 = platformRefParams;
            }
            CallToAction callToAction = threadViewMessagesInitParams.A03;
            if (callToAction != null) {
                GJL gjl = new GJL(threadViewMessagesInitParams.A02);
                gjl.A01 = c6sr.mFragmentManager;
                gjl.A06 = c6sr.A0g;
                CallToActionContextParams callToActionContextParams = new CallToActionContextParams(gjl);
                C34411GQb c34411GQb = (C34411GQb) c6sr.A2K.get();
                FbUserSession fbUserSession3 = c6sr.A0F;
                AnonymousClass066.A00(fbUserSession3);
                c34411GQb.A03(fbUserSession3, callToActionContextParams, callToAction);
            }
        }
        this.A0g = threadViewMessagesInitParams != null ? threadViewMessagesInitParams.A0B : null;
        this.A0I = threadViewMessagesInitParams != null ? threadViewMessagesInitParams.A08 : null;
    }

    private void A0D(ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        int iBHB;
        if (this.A0a == null || !isVisible()) {
            return;
        }
        C0M4 c0m4 = this.A1V;
        c0m4.get();
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        int iA00 = C84583wT.A00(migColorScheme, threadThemeInfo);
        c0m4.get();
        C24750yX.A0G(migColorScheme, 1);
        if (threadThemeInfo == null || (iBHB = threadThemeInfo.A00) == 0) {
            iBHB = migColorScheme.BHB();
        }
        this.A0a.A02(iA00, iBHB);
    }

    public static void A0E(C34231dc c34231dc) {
        C6SR c6sr;
        ThreadSummary threadSummary = A03(c34231dc).A03;
        User user = c34231dc.A0R.A08().A05;
        if (threadSummary == null || !threadSummary.A29) {
            return;
        }
        C5S5 c5s5 = C5S5.A00;
        c34231dc.requireContext();
        if (c5s5.A01(threadSummary, user) || (c6sr = c34231dc.A0b) == null) {
            return;
        }
        c6sr.A1c();
        c34231dc.A0b.A0a.A1h();
    }

    public static void A0F(C34231dc c34231dc) {
        ThreadKey threadKey;
        Context context = c34231dc.getContext();
        if (context instanceof Activity) {
            if (c34231dc.A0a == null) {
                ((Activity) context).finish();
            } else if (C0A8.A01(c34231dc.A07)) {
                while (true) {
                    C0X0 c0x0 = c34231dc.A07;
                    if (c0x0.A0T() <= 0) {
                        break;
                    } else {
                        c0x0.A1T();
                    }
                }
                C7BL c7bl = c34231dc.A0a;
                if (c7bl != null) {
                    c7bl.A00();
                }
            }
        }
        C6SR c6sr = c34231dc.A0b;
        if (c6sr != null && (threadKey = c6sr.A0g) != null) {
            c6sr.A3S.CZj(threadKey);
            if (c6sr.A1c && c6sr.A0g != null) {
                c6sr.A2S.get();
            }
        }
        ((C3BS) c34231dc.A0E.get()).A02 = null;
    }

    public static void A0G(C34231dc c34231dc) {
        Window window;
        if (c34231dc.A0v && c34231dc.A0t) {
            c34231dc.A0t = false;
            AbstractC11930Wj abstractC11930Wj = c34231dc.mHost;
            C24750yX.A0B(abstractC11930Wj);
            Object objA04 = abstractC11930Wj.A04();
            if ((objA04 instanceof Activity) && (window = ((Activity) objA04).getWindow()) != null) {
                window.setSoftInputMode(4);
            }
            A0E(c34231dc);
        }
    }

    public static void A0H(C34231dc c34231dc) {
        if (c34231dc.mUserVisibleHint && c34231dc.isVisible()) {
            C81163pn c81163pn = c34231dc.A0F.A03.A00;
            if (c81163pn != null) {
                c81163pn.A03("thread");
            }
            C60O c60o = c34231dc.A0R;
            if (c60o != null) {
                c34231dc.A0F.A07("data_fetch_disposition", c60o.A08().A00);
            }
        }
    }

    public static void A0I(C34231dc c34231dc) {
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str;
        ThreadSummary threadSummary = A03(c34231dc).A03;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A01) == null || (str = ((UserKey) c34231dc.A0n.get()).f3830id) == null || !str.equals(marketplaceThreadUserData.A08)) {
            A0F(c34231dc);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0J(C34231dc c34231dc) {
        ThreadThemeInfo threadThemeInfo;
        ThreadViewColorScheme threadViewColorScheme;
        C6SR c6sr;
        C60G c60g;
        C60O c60o = c34231dc.A0R;
        if (c60o != null) {
            threadThemeInfo = (ThreadThemeInfo) c60o.A08().A06.A02(null, ThreadThemeInfo.class);
            threadViewColorScheme = (ThreadViewColorScheme) c34231dc.A0R.A08().A06.A02(null, ThreadViewColorScheme.class);
            if (threadViewColorScheme == null) {
            }
            c34231dc.A0D(threadViewColorScheme, threadThemeInfo);
            if (Objects.equal(c34231dc.A0W, threadViewColorScheme) || !Objects.equal(c34231dc.A12, threadThemeInfo)) {
                c34231dc.A0W = threadViewColorScheme;
                c34231dc.A12 = threadThemeInfo;
                c6sr = c34231dc.A0b;
                if (c6sr != null) {
                    c6sr.A1i(threadViewColorScheme);
                }
                c60g = c34231dc.A0Y;
                if (c60g != null) {
                    c60g.CxR(c34231dc.A0W, c34231dc.A12);
                }
                A0L(c34231dc, threadThemeInfo);
            }
            return;
        }
        threadThemeInfo = null;
        threadViewColorScheme = (ThreadViewColorScheme) c34231dc.A0m.get();
        c34231dc.A0D(threadViewColorScheme, threadThemeInfo);
        if (Objects.equal(c34231dc.A0W, threadViewColorScheme)) {
        }
        c34231dc.A0W = threadViewColorScheme;
        c34231dc.A12 = threadThemeInfo;
        c6sr = c34231dc.A0b;
        if (c6sr != null) {
        }
        c60g = c34231dc.A0Y;
        if (c60g != null) {
        }
        A0L(c34231dc, threadThemeInfo);
    }

    public static void A0K(C34231dc c34231dc, int i) {
        GC4 gc4 = (GC4) AbstractC272018e.A05(82967);
        FbUserSession fbUserSession = c34231dc.A08;
        Preconditions.checkNotNull(fbUserSession);
        Context context = c34231dc.getContext();
        View view = c34231dc.mView;
        Preconditions.checkNotNull(view);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        C6SR c6sr = c34231dc.A0b;
        C134296Sd c134296Sd = c6sr.A3Y;
        gc4.A00(context, fbUserSession, interfaceC875145mA00, c34231dc.A0H, A03(c34231dc), c6sr.A0q, c134296Sd, i, false);
    }

    public static void A0L(C34231dc c34231dc, ThreadThemeInfo threadThemeInfo) {
        C6SR c6sr = c34231dc.A0b;
        if (c6sr != null) {
            C136596am c136596am = (C136596am) c34231dc.A1X.get();
            ThreadKey threadKey = c34231dc.A0H;
            ThreadViewColorScheme threadViewColorScheme = c34231dc.A0W;
            C24750yX.A0G(threadViewColorScheme, 2);
            C181768gz c181768gz = new C181768gz((C84583wT) c136596am.A00.A00.get(), threadKey, (C126735xu) c136596am.A01.A00.get(), threadViewColorScheme, threadThemeInfo);
            C136646ar c136646ar = c6sr.A0a;
            if (c136646ar != null) {
                c136646ar.A1v(c181768gz);
            } else {
                c6sr.A16 = c181768gz;
            }
        }
    }

    public static void A0M(C34231dc c34231dc, String str) {
        MessagesCollection messagesCollection;
        Long l;
        C60O c60o = c34231dc.A0R;
        Preconditions.checkNotNull(c60o);
        C60U c60uA08 = c60o.A08();
        ThreadSummary threadSummary = c60uA08.A03;
        FbUserSession fbUserSession = c34231dc.A08;
        Preconditions.checkNotNull(fbUserSession);
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320421003411784L) && c34231dc.getContext() != null && str.equals("thread_load_new_result") && threadSummary != null && (l = threadSummary.A1e) != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                ThreadKey threadKeyA0N = ThreadKey.A0N(jLongValue, Long.parseLong(((UserKey) c34231dc.A0n.get()).f3830id));
                C141006ie c141006ie = new C141006ie();
                c141006ie.A00(threadKeyA0N);
                c141006ie.A02(EnumC28021Bz.A1r);
                c34231dc.A1b(new ThreadViewParams(c141006ie));
                return;
            }
        }
        C60O c60o2 = c34231dc.A0R;
        Preconditions.checkNotNull(c60o2);
        c34231dc.A0e = c60o2.A0A;
        if (!Boolean.TRUE.equals(Boolean.valueOf(c60uA08.A09)) || (messagesCollection = c60uA08.A01) == null || messagesCollection.A01.size() <= 1) {
            c34231dc.A0Y.D5Q(c34231dc.A0H, c34231dc.A0P, c60uA08, c34231dc.A0e, c34231dc.A0i, c34231dc.A0f.booleanValue());
            A0B(c60uA08, c34231dc);
            C33901cz c33901cz = c60uA08.A06;
            A0L(c34231dc, (ThreadThemeInfo) c33901cz.A02(null, ThreadThemeInfo.class));
            A0J(c34231dc);
            C6SR c6sr = c34231dc.A0b;
            if (c6sr != null) {
                c6sr.A1h(c34231dc.A0V, c34231dc.A0e, str);
            }
            C182418iB c182418iB = (C182418iB) c33901cz.A02(null, C182418iB.class);
            if (Objects.equal(c34231dc.A0J, c182418iB)) {
                return;
            }
            C182418iB c182418iB2 = c34231dc.A0J;
            boolean z = c182418iB2 == null ? c182418iB2 != c182418iB : !(c182418iB != null && AbstractC54002ao.A01(c182418iB2.A03, c182418iB.A03) && AbstractC54002ao.A01(c182418iB2.A00, c182418iB.A00) && AbstractC54002ao.A01(Boolean.valueOf(c182418iB2.A05), Boolean.valueOf(c182418iB.A05)) && AbstractC54002ao.A01(c182418iB2.A01(), c182418iB.A01()));
            c34231dc.A0J = c182418iB;
            c34231dc.A0P(z);
        }
    }

    private void A0N(String str) {
        Context context = getContext();
        if (this.A0L == null || this.A0H == null || context == null) {
            return;
        }
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        c1i7.A01 = new Runnable() { // from class: X.8eK
            public static final String __redex_internal_original_name = "ThreadViewFragment$19";
            public final /* synthetic */ String A01;

            public RunnableC180518eK(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                C34231dc c34231dc = this.A00;
                c34231dc.A0L.AFz(c34231dc.A0H, str);
                UserKey userKeyA0R = ThreadKey.A0R(c34231dc.A0H);
                if (userKeyA0R != null) {
                    C45E c45e = c34231dc.A0L;
                    FbUserSession fbUserSession = c34231dc.A08;
                    if (fbUserSession != null) {
                        c45e.AFY(fbUserSession, userKeyA0R.f3830id);
                    } else {
                        Preconditions.checkNotNull(fbUserSession);
                        throw C0RU.createAndThrow();
                    }
                }
            }
        };
        c1i7.A03("ClearNotification");
        c1i7.A02("ForUiThread");
        c1i7.A04 = this.A0H.toString();
        ((C1IT) this.A1M.get()).A03(c1i7.A01(), "KeepExisting");
    }

    /* JADX WARN: Removed duplicated region for block: B:423:0x014d A[Catch: all -> 0x02e2, TRY_LEAVE, TryCatch #1 {all -> 0x02e2, blocks: (B:342:0x0028, B:344:0x002c, B:346:0x003a, B:347:0x0041, B:353:0x0053, B:354:0x0059, B:358:0x0061, B:360:0x0065, B:361:0x0067, B:364:0x0075, B:366:0x007d, B:368:0x0081, B:370:0x0085, B:372:0x008b, B:374:0x0093, B:376:0x009f, B:378:0x00ab, B:379:0x00b5, B:399:0x00e6, B:479:0x02e1, B:400:0x00ec, B:402:0x00f0, B:423:0x014d, B:463:0x0290, B:478:0x02db, B:350:0x0047, B:352:0x004e, B:403:0x00fc, B:405:0x0100, B:406:0x0106, B:408:0x010a, B:409:0x010d, B:411:0x0114, B:413:0x011a, B:414:0x011d, B:416:0x0125, B:418:0x0129, B:420:0x0131, B:422:0x0135, B:464:0x0298, B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:494:0x0028, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x01b9 A[Catch: all -> 0x02da, TryCatch #4 {all -> 0x02da, blocks: (B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:495:0x0159, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x01e7 A[Catch: all -> 0x02da, TryCatch #4 {all -> 0x02da, blocks: (B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:495:0x0159, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0236 A[Catch: all -> 0x02da, TryCatch #4 {all -> 0x02da, blocks: (B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:495:0x0159, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x023d A[Catch: all -> 0x02da, TryCatch #4 {all -> 0x02da, blocks: (B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:495:0x0159, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0256 A[Catch: all -> 0x02da, TryCatch #4 {all -> 0x02da, blocks: (B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:495:0x0159, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x02d2 A[Catch: all -> 0x02da, TRY_ENTER, TryCatch #4 {all -> 0x02da, blocks: (B:424:0x0159, B:426:0x015d, B:428:0x0163, B:431:0x017b, B:435:0x01ae, B:436:0x01b2, B:438:0x01b9, B:439:0x01bd, B:441:0x01e7, B:442:0x01f1, B:445:0x01f9, B:447:0x01fe, B:449:0x0202, B:451:0x0208, B:452:0x0222, B:454:0x0236, B:455:0x0239, B:457:0x023d, B:458:0x0240, B:460:0x0256, B:462:0x0288, B:475:0x02d2, B:476:0x02d9), top: B:495:0x0159, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0O(String str) {
        C6SR c6sr;
        boolean z;
        boolean z2;
        ThreadKey threadKey;
        EmptyListViewItem emptyListViewItem;
        ThreadKey threadKey2;
        C6ZI c6zi;
        ThreadKey threadKey3;
        boolean z3;
        int size;
        ThreadViewMessagesInitParams threadViewMessagesInitParams;
        C02M.A05("setupThreadViewFragment", -1769507164);
        ThreadKey threadKey4 = this.A0H;
        if (threadKey4 != null) {
            C25W.A01(null, new ThreadViewOnSetupStart(threadKey4.A0z().hashCode()));
        }
        MessagingPerformanceLogger messagingPerformanceLogger = this.A1J;
        messagingPerformanceLogger.A0a(this.A0H, "setup_thread_view_fragment_start");
        try {
            c6sr = this.A0b;
        } finally {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        if (c6sr != null) {
            ThreadKey threadKey5 = this.A0H;
            EnumC28021Bz enumC28021Bz = this.A0X;
            MessageDeepLinkInfo messageDeepLinkInfo = this.A0S;
            ThreadViewParams threadViewParams = this.A0V;
            c6sr.A14 = enumC28021Bz;
            View view = c6sr.A08;
            if (view != null) {
                view.setVisibility(4);
                c6sr.A1X = false;
            }
            c6sr.A11 = messageDeepLinkInfo;
            if (messageDeepLinkInfo != null) {
                c6sr.A1D = C6SR.A09(messageDeepLinkInfo, c6sr, -1);
            } else {
                c6sr.A1D = null;
                C135506Ww c135506Ww = c6sr.A1E;
                if (c135506Ww != null) {
                    c135506Ww.A00.A0S = null;
                }
            }
            c6sr.A1a = false;
            c6sr.A1P = (threadViewParams == null || (threadViewMessagesInitParams = threadViewParams.A0C) == null) ? null : threadViewMessagesInitParams.A0J;
            c6sr.A1e = false;
            if (Objects.equal(threadKey5, c6sr.A0g)) {
                if (threadKey5 != null && (c6zi = c6sr.A0z.A00) != C6ZH.A04 && c6zi.A01 != null && (threadKey3 = c6zi.A02) != null && threadKey3.equals(threadKey5) && ((C6SR.A03(c6sr).A06 == null || C6SR.A03(c6sr).A06.isEmpty()) && !((C136376aO) c6sr.A3F.get()).A01)) {
                    C5QQ c5qq = (C5QQ) c6sr.A0X.get();
                    synchronized (c5qq.A15) {
                        try {
                            Iterator itA0u = C18O.A0u(c5qq.A0s.A00);
                            int i = 0;
                            while (itA0u.hasNext()) {
                                C2UC c2uc = (C2UC) itA0u.next();
                                synchronized (c2uc) {
                                    size = c2uc.A06.size();
                                }
                                i += size;
                            }
                            z3 = !AnonymousClass001.A1O(i);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (!z3) {
                        C6SR.A0s(c6sr, false);
                        C6SR.A0f(c6sr);
                    }
                }
                if (c6sr.A1d) {
                }
                this.A0b.A1e(this.A0O);
                this.A0b.A1a();
            } else {
                AnonymousClass066.A00(threadKey5);
                C02M.A05("ThreadViewMessagesFragment.setThread", 1869430195);
                try {
                    try {
                        threadKey2 = c6sr.A0g;
                    } catch (Throwable th2) {
                        C02M.A00(-639573575);
                        throw th2;
                    }
                } catch (C79293mL unused) {
                }
                if (threadKey2 == null || !threadKey2.A1V()) {
                    z = false;
                    C0M4 c0m4 = c6sr.A0Z;
                    AnonymousClass066.A00(c0m4);
                    C179828co c179828co = (C179828co) c0m4.get();
                    ThreadKey threadKey6 = c6sr.A0g;
                    int iHashCode = c6sr.hashCode();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("event", "threadViewMessagesFragment.setThread");
                    jsonObject.addProperty("reason", str);
                    jsonObject.addProperty("id", Integer.valueOf(iHashCode));
                    jsonObject.addProperty("old_thread_key", threadKey6 == null ? threadKey6.toString() : null);
                    jsonObject.addProperty("thread_key", threadKey5 != null ? threadKey5.toString() : null);
                    jsonObject.addProperty("timestampMS", Long.valueOf(((InterfaceC17960lN) c179828co.A00.A00.get()).now()));
                    String string = jsonObject.toString();
                    C24750yX.A0C(string);
                    C179828co.A00(c179828co, string);
                    z2 = c6sr.A1f;
                    if (z2) {
                        c6sr.A3S.BrO(c6sr.A0g, threadKey5);
                        c6sr.A1b();
                    }
                    c6sr.A1l(!z, enumC28021Bz != EnumC28021Bz.A1p, true);
                    if (!z && (emptyListViewItem = c6sr.A1L) != null && emptyListViewItem.getVisibility() == 0) {
                        C94784cC c94784cC = (C94784cC) c6sr.A3G.get();
                        FbUserSession fbUserSession = c6sr.A0F;
                        AnonymousClass066.A00(fbUserSession);
                        c94784cC.A04(fbUserSession, "loading_view_start", threadKey5.A0z().hashCode());
                    }
                    c6sr.A0p = C60U.A0A;
                    c6sr.A0g = threadKey5;
                    c6sr.A3S.CZi(threadKey5);
                    c6sr.A0k.A03(c6sr.A0g);
                    if (z2) {
                        c6sr.A1g(threadViewParams);
                    }
                    c6sr.A1S = true;
                    if (messageDeepLinkInfo != null) {
                        C6SR.A0P(messageDeepLinkInfo, c6sr, false);
                    }
                    c6sr.A1Y();
                    C6SR.A0p(c6sr, str);
                    C6SR.A0t(c6sr, true);
                    c6sr.A1F.A05(EnumC135216Vr.THREAD_VIEW_OPTIONS, true);
                    C135206Vq c135206Vq = c6sr.A1F;
                    threadKey = c6sr.A0g;
                    if (threadKey != null) {
                        Preconditions.checkNotNull(threadKey);
                        throw C0RU.createAndThrow();
                    }
                    C135206Vq.A00(threadKey, c135206Vq);
                    C6SR.A0j(c6sr);
                    Intent intent = new Intent("com.facebook.orca.ACTION_THREAD_KEY_SET");
                    intent.putExtra("thread_key", threadKey5);
                    c6sr.A0G.Cur(intent);
                    C6XK c6xk = c6sr.A1G;
                    ThreadKey threadKey7 = c6sr.A0g;
                    User user = C6SR.A03(c6sr).A04;
                    NavigationTrigger navigationTrigger = c6sr.A0j;
                    String str2 = c6sr.A1P;
                    c6xk.A01 = threadKey7;
                    c6xk.A04 = user;
                    c6xk.A02 = navigationTrigger;
                    c6xk.A05 = str2;
                    C6SR.A0b(c6sr);
                    C6ZJ c6zj = c6sr.A17;
                    if (c6zj != null) {
                        c6zj.A01 = C6SR.A03(c6sr).A02;
                    }
                    C02M.A00(-950191589);
                    this.A0b.A1e(this.A0O);
                    this.A0b.A1a();
                } else {
                    GKE.A01(c6sr.A0g, (GKE) c6sr.A0V.get());
                    z = true;
                    if (!threadKey5.equals(null)) {
                    }
                    C0M4 c0m42 = c6sr.A0Z;
                    AnonymousClass066.A00(c0m42);
                    C179828co c179828co2 = (C179828co) c0m42.get();
                    ThreadKey threadKey62 = c6sr.A0g;
                    int iHashCode2 = c6sr.hashCode();
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("event", "threadViewMessagesFragment.setThread");
                    jsonObject2.addProperty("reason", str);
                    jsonObject2.addProperty("id", Integer.valueOf(iHashCode2));
                    jsonObject2.addProperty("old_thread_key", threadKey62 == null ? threadKey62.toString() : null);
                    jsonObject2.addProperty("thread_key", threadKey5 != null ? threadKey5.toString() : null);
                    jsonObject2.addProperty("timestampMS", Long.valueOf(((InterfaceC17960lN) c179828co2.A00.A00.get()).now()));
                    String string2 = jsonObject2.toString();
                    C24750yX.A0C(string2);
                    C179828co.A00(c179828co2, string2);
                    z2 = c6sr.A1f;
                    if (z2) {
                    }
                    c6sr.A1l(!z, enumC28021Bz != EnumC28021Bz.A1p, true);
                    if (!z) {
                        C94784cC c94784cC2 = (C94784cC) c6sr.A3G.get();
                        FbUserSession fbUserSession2 = c6sr.A0F;
                        AnonymousClass066.A00(fbUserSession2);
                        c94784cC2.A04(fbUserSession2, "loading_view_start", threadKey5.A0z().hashCode());
                    }
                    c6sr.A0p = C60U.A0A;
                    c6sr.A0g = threadKey5;
                    c6sr.A3S.CZi(threadKey5);
                    c6sr.A0k.A03(c6sr.A0g);
                    if (z2) {
                    }
                    c6sr.A1S = true;
                    if (messageDeepLinkInfo != null) {
                    }
                    c6sr.A1Y();
                    C6SR.A0p(c6sr, str);
                    C6SR.A0t(c6sr, true);
                    c6sr.A1F.A05(EnumC135216Vr.THREAD_VIEW_OPTIONS, true);
                    C135206Vq c135206Vq2 = c6sr.A1F;
                    threadKey = c6sr.A0g;
                    if (threadKey != null) {
                    }
                }
            }
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        ThreadViewMessagesInitParams threadViewMessagesInitParams2 = this.A0U;
        if (threadViewMessagesInitParams2 != null) {
            A0C(threadViewMessagesInitParams2);
            this.A0U = null;
        }
        if (this.A0v) {
            A0G(this);
        }
        A0J(this);
        if (this.A0H != null) {
            if (this.mUserVisibleHint) {
                A0N("ThreadViewFragmentSetup");
            }
            if (this.A0Y.isInitialized()) {
                C60O c60o = this.A0R;
                if (c60o == null) {
                    Preconditions.checkNotNull(c60o);
                    throw C0RU.createAndThrow();
                }
                C60U c60uA08 = c60o.A08();
                if (c60uA08.A03 != null || c60uA08.A05 != null) {
                    this.A0Y.D5Q(this.A0H, this.A0P, c60uA08, this.A0e, this.A0i, this.A0f.booleanValue());
                    A0B(c60uA08, this);
                }
            }
        }
        C02M.A00(-1529362133);
        FbUserSession fbUserSession3 = this.A08;
        if (fbUserSession3 != null) {
            messagingPerformanceLogger.A0V(fbUserSession3, this.A0H, this.mUserVisibleHint);
            ThreadKey threadKey8 = this.A0H;
            if (threadKey8 != null) {
                C140056gy c140056gyA00 = AbstractC141026ih.A00();
                MessageDeepLinkInfo messageDeepLinkInfo2 = this.A0S;
                if (messageDeepLinkInfo2 != null) {
                    c140056gyA00.A08 = messageDeepLinkInfo2.A04;
                }
                C25W.A01(c140056gyA00, new ThreadViewOnSetupEnd(threadKey8.A0z().hashCode()));
                return;
            }
            return;
        }
        Preconditions.checkNotNull(fbUserSession3);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0051, code lost:
    
        if (r6 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0053, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0054, code lost:
    
        r1 = r4.A01;
        r4 = (p000X.C3Au) r1.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x005c, code lost:
    
        if (r4 != null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x005e, code lost:
    
        r0 = p000X.C18P.A0i();
        r4 = new p000X.C3Au();
        r4.A01 = r0;
        r4.A00 = r2;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0071, code lost:
    
        r3 = p000X.C18O.A0A(p000X.AbstractC187008qz.A00(), "messenger_co_presence_event");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x007f, code lost:
    
        if (r3.isSampled() == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0081, code lost:
    
        r3.A6X("copresence_state", p000X.C18N.A0l(r4.A00));
        r3.A0J("copresence_ui_state");
        r2 = "NULL";
        r3.A7f("thread_id", p000X.C18O.A0g(r5));
        r0 = r5.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x009e, code lost:
    
        if (r0 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00a0, code lost:
    
        r0 = r0.name();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00a4, code lost:
    
        if (r0 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00a6, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a7, code lost:
    
        r3.A7f("thread_type", r2);
        r3.A7f("presence_session_id", r4.A01);
        r3.Beo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00b6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x00b7, code lost:
    
        r4.A00 = r2;
        r1.remove(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x003f, code lost:
    
        if ((!r6) != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x004d, code lost:
    
        if ((r6 ? 2 : 0) == r0.A00) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0050, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0P(boolean z) {
        String strA0g;
        ThreadKey threadKey = this.A0H;
        if (threadKey != null) {
            boolean z2 = this.A1a.A05(C18O.A0g(threadKey));
        }
        C6SR c6sr = this.A0b;
        C6SR.A0v(c6sr, ((C136086Zo) c6sr.A3A.get()).A06(), z);
        C52446PnW c52446PnW = (C52446PnW) this.A0C.get();
        ThreadKey threadKey2 = this.A0H;
        if (threadKey2 != null) {
            strA0g = C18O.A0g(threadKey2);
            C3Au c3Au = (C3Au) c52446PnW.A01.get(strA0g);
            if (c3Au == null) {
            }
        } else {
            strA0g = null;
        }
        c52446PnW.A01.get(strA0g);
    }

    public static boolean A0Q(C34231dc c34231dc) {
        C60O c60o = c34231dc.A0R;
        if (c60o == null || c60o.A08() == null || c34231dc.A0R.A08().A03 == null) {
            return false;
        }
        return C2P5.A09(c34231dc.A0R.A08().A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0135 A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #2 {all -> 0x01b2, blocks: (B:214:0x0082, B:216:0x0086, B:251:0x012c, B:248:0x011f, B:281:0x01ae, B:282:0x01b1, B:252:0x012f, B:254:0x0135, B:271:0x0195, B:274:0x019c, B:278:0x01a3, B:255:0x013d, B:257:0x014a, B:269:0x018b, B:260:0x0150, B:262:0x0154, B:263:0x0169, B:266:0x017d, B:276:0x01a1, B:217:0x0092, B:219:0x0096, B:221:0x009c, B:237:0x00de, B:238:0x010e, B:236:0x00db, B:222:0x00a1, B:224:0x00a7, B:226:0x00ab, B:227:0x00b0, B:233:0x00d2, B:230:0x00b6, B:232:0x00cf, B:242:0x0114, B:243:0x0117, B:245:0x0119, B:246:0x011d), top: B:292:0x0082, inners: #1, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0R(C34231dc c34231dc) {
        long j;
        int i;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean z;
        ThreadViewParams threadViewParams;
        if (c34231dc.getContext() != null && (threadViewParams = c34231dc.A0V) != null && threadViewParams.A0j && !((C41321rL) c34231dc.A1T.get()).A0E(c34231dc.A08)) {
            C3JG c3jg = (C3JG) c34231dc.A1U.get();
            Preconditions.checkNotNull(c34231dc.A08);
            Context contextRequireContext = c34231dc.requireContext();
            String strValueOf = String.valueOf(c34231dc.A0V.A0S);
            FbUserSession fbUserSession = c34231dc.A08;
            Preconditions.checkNotNull(fbUserSession);
            c3jg.A00(contextRequireContext, null, strValueOf, ((FbUserSessionImpl) fbUserSession).A00);
        }
        Context context = c34231dc.getContext();
        if (context == null) {
            return false;
        }
        IBinder windowToken = c34231dc.A04.getWindowToken();
        FbUserSession fbUserSession2 = c34231dc.A08;
        Preconditions.checkNotNull(fbUserSession2);
        C3GD c3gd = (C3GD) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_backpresshandler_ThreadViewBackpressHandlerInterfaceSpec", "All", new Object[]{fbUserSession2, context, c34231dc.A0H});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = c34231dc.A0i;
        ThreadAndMaybeMessage threadAndMaybeMessage = c34231dc.A0T;
        C0Kf c0Kf = C2TA.A02;
        C3C0 c3c0 = c3gd.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = c3c0.A05;
        c1ye2.A05("messaging.threadview.backpresshandler.ThreadViewBackpressHandlerInterfaceSpec", "onBackpressed");
        try {
            if (c3c0.A06 != null) {
                if (c3c0.A06 != C1Y5.A03) {
                }
                return false;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye = c3c0.A05;
                c1ye.A02("messaging.communitymessaging.threadedreplies.backpresshandler.impl.ThreadedRepliesBackpressHandlerImplementation");
                try {
                    C4H2 c4h2 = c3c0.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.backpresshandler.CommunitymessagingThreadedrepliesBackpresshandlerKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        int i3 = C3AB.A00;
                        if (i3 != i2 || (bool = C3AB.A01) == null) {
                            if (C3AB.A01 == null || i3 != i2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.threadedreplies.backpresshandler.CommunitymessagingThreadedrepliesBackpresshandlerKillSwitch");
                                try {
                                    try {
                                        C3AB.A01 = C18P.A0b(C1CO.A08(), 36320794665698122L);
                                        C3AB.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C3AB.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession3 = c3c0.A01;
                        Context context2 = c3c0.A00;
                        ThreadKey threadKey = c3c0.A04;
                        C24750yX.A0G(fbUserSession3, 1);
                        C24750yX.A0G(context2, 2);
                        ThreadedRepliesBackpressHandlerImplementation threadedRepliesBackpressHandlerImplementation = new ThreadedRepliesBackpressHandlerImplementation();
                        threadedRepliesBackpressHandlerImplementation.A01 = fbUserSession3;
                        threadedRepliesBackpressHandlerImplementation.A00 = context2;
                        threadedRepliesBackpressHandlerImplementation.A04 = threadKey;
                        threadedRepliesBackpressHandlerImplementation.A03 = C27791Ba.A00(context2, 68269);
                        threadedRepliesBackpressHandlerImplementation.A02 = C27791Ba.A00(context2, 131209);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3c0.A03 = threadedRepliesBackpressHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c3c0.A06 = obj;
                    C18P.A17(c1ye);
                    if (c3c0.A06 != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye2.A04("messaging.communitymessaging.threadedreplies.backpresshandler.impl.ThreadedRepliesBackpressHandlerImplementation", "onBackpressed");
                        try {
                            try {
                                ThreadedRepliesBackpressHandlerImplementation threadedRepliesBackpressHandlerImplementation2 = c3c0.A03;
                                EnumC28021Bz enumC28021BzA01 = AbstractC136606an.A01(EnumC28021Bz.A1r, str);
                                if ((enumC28021BzA01 == EnumC28021Bz.A0f || enumC28021BzA01 == EnumC28021Bz.A1o) && threadAndMaybeMessage != null) {
                                    String str2 = threadAndMaybeMessage.A01;
                                    ((C1289265n) C273418w.A0D(threadedRepliesBackpressHandlerImplementation2.A03)).A05(threadAndMaybeMessage.A00, str2 != null ? new MessageDeepLinkInfo(null, null, str2, "", AnonymousClass001.A0x(), 1L, -1L, false) : null, null, "reply thread backpress to previous thread");
                                    if (windowToken != null) {
                                        ((InputMethodManager) C273418w.A0D(threadedRepliesBackpressHandlerImplementation2.A02)).hideSoftInputFromWindow(windowToken, 0);
                                    }
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (c0Kf.test(Boolean.valueOf(z))) {
                                    C18P.A18(c1ye2);
                                    return z;
                                }
                                C18P.A18(c1ye2);
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye2.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    return false;
                } catch (Exception e3) {
                    c3c0.A06 = C1Y5.A03;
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
            c1ye2.A00();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1I() {
        C6SR c6sr;
        super.A1I();
        if (!this.A0p || this.A0H == null || (c6sr = this.A0b) == null || c6sr.A1f) {
            return;
        }
        c6sr.A1g(this.A0V);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        super.A1N(bundle, layoutInflater, view, viewGroup);
        this.A0y = null;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (C1278460l.A00 == null) {
            synchronized (C1278460l.class) {
                if (C1278460l.A00 == null) {
                    C1278460l.A00 = new C1278460l();
                }
            }
        }
        C1278460l c1278460l = C1278460l.A00;
        Preconditions.checkNotNull(c1278460l);
        ContextThemeWrapper contextThemeWrapperDM0 = c1278460l.DM0(getContext());
        this.A02 = contextThemeWrapperDM0;
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapperDM0);
        this.A0y = layoutInflaterCloneInContext;
        super.A1O(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        A0H(this);
        if (z && this.mUserVisibleHint) {
            A0N("ThreadViewFragmentSetUserVisibleHint");
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        boolean zAcD;
        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup;
        ThreadAndMaybeMessage threadAndMaybeMessage;
        if (bundle != null) {
            this.A0p = bundle.getBoolean("is_opened", false);
        }
        C02M.A05("ThreadViewFragment.onFragmentCreate", -280930805);
        try {
            Bundle bundle2 = this.mArguments;
            Preconditions.checkNotNull(bundle2, "ThreadViewFragment must be created with its newInstance() method");
            if (this.A0H == null) {
                if (bundle != null) {
                    if (bundle.containsKey("saved_thread_params")) {
                        ThreadViewParams threadViewParams = (ThreadViewParams) AbstractC08260Ek.A01(ThreadViewParams.CREATOR, bundle.getParcelable("saved_thread_params"), ThreadViewParams.class);
                        if (threadViewParams != null) {
                            this.A0H = threadViewParams.A08;
                            this.A0X = threadViewParams.A0E;
                            this.A0U = threadViewParams.A0C;
                            threadAndMaybeMessage = threadViewParams.A0B;
                        } else {
                            threadAndMaybeMessage = null;
                        }
                        this.A0T = threadAndMaybeMessage;
                    }
                } else if (bundle2.containsKey("args_thread_params")) {
                    ThreadViewParams threadViewParams2 = (ThreadViewParams) AbstractC08260Ek.A01(ThreadViewParams.CREATOR, bundle2.getParcelable("args_thread_params"), ThreadViewParams.class);
                    if (threadViewParams2 != null && threadViewParams2.A08 != null) {
                        A1b(threadViewParams2);
                    }
                }
            }
            C1Dq c1Dq = new C1Dq((C4DX) this.A09);
            c1Dq.A05(new C63632uO(this, 7), "com.facebook.orca.ACTION_OPTIMISTIC_GROUP_SYNC_SUCCEEDED");
            c1Dq.A05(new C62222rs(this, 16), "com.facebook.orca.ACTION_BLUR_IMAGES_TAB_DATA_UPDATED");
            if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) AbstractC1277960g.A00.A00.get())).Ac4(36323539150197030L)) {
                c1Dq.A05(new C1278060h(this.A08, this.A0O), "MONTAGE_MESSAGE_SENT_RESPONSE_GET");
            }
            C1278160i c1278160i = new C1278160i(getContext());
            C24750yX.A0G(this.A08, 0);
            C4A5 c4a5A03 = C1CO.A03();
            C1DO c1do = C1DO.A0A;
            if (((MobileConfigUnsafeContext) c4a5A03).AcD(c1do, 72340842837579736L)) {
                Object systemService = c1278160i.A00.getSystemService("audio");
                C24750yX.A0K(systemService, AbstractC93724aA.A00(45));
                int ringerMode = ((AudioManager) systemService).getRingerMode();
                zAcD = true;
                if (ringerMode != 0 && ringerMode != 1) {
                    zAcD = false;
                }
            } else {
                zAcD = ((MobileConfigUnsafeContext) C1CO.A03()).AcD(c1do, 72340842837514199L);
            }
            c1278160i.A00(zAcD);
            if (((Boolean) this.A1O.get()).booleanValue()) {
                if (this.A0q) {
                    groupThreadAssociatedFbGroup = this.A0I;
                } else {
                    ThreadViewMessagesInitParams threadViewMessagesInitParams = this.A0U;
                    if (threadViewMessagesInitParams != null) {
                        groupThreadAssociatedFbGroup = threadViewMessagesInitParams.A08;
                    }
                }
                if (groupThreadAssociatedFbGroup != null) {
                    c1Dq.A05(new C63632uO(this, 6), "com.facebook.orca.ACTION_SERVER_KEY_CREATED_FOR_PENDING_THREAD");
                    c1Dq.A05(new C63632uO(this, 5), ECE.A00(458));
                }
            }
            C28301Dr c28301DrA02 = c1Dq.A02();
            this.A10 = c28301DrA02;
            c28301DrA02.Cm1();
            C1Dq c1Dq2 = new C1Dq((C4DX) this.A09);
            c1Dq2.A05(new InterfaceC09450Kv() { // from class: X.60j
                public C1278260j() {
                }

                @Override // p000X.InterfaceC09450Kv
                public void CO9(Context context, Intent intent, C0NL c0nl) {
                    C185018n1 c185018n1;
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
                    int iA00 = C0D8.A00(1080354150);
                    C34231dc c34231dc = this.A00;
                    if (c34231dc.A07 != null && (dialogInterfaceC37358Hog = (c185018n1 = (C185018n1) c34231dc.A1D.get()).A01) != null) {
                        dialogInterfaceC37358Hog.dismiss();
                        c185018n1.A01 = null;
                        c185018n1.A04 = null;
                    }
                    C0D8.A01(1834256681, iA00);
                }
            }, "com.facebook.rtc.fbwebrtc.INCOMING_CALL_UI_DISPLAYED");
            C28301Dr c28301DrA022 = c1Dq2.A02();
            this.A0z = c28301DrA022;
            c28301DrA022.Cm1();
            this.A19.get();
            ((C40461pg) C272118f.A01(65982)).A01(this, new C4GZ() { // from class: X.60k
                public C1278360k() {
                }

                @Override // p000X.C4GZ
                public void Cpo() {
                    C34231dc.A0J(this.A00);
                }
            });
            this.A1J.A0R(5505047, A01(), (short) 44);
            C02M.A00(1490918028);
        } catch (Throwable th) {
            this.A1J.A0R(5505047, A01(), (short) 44);
            C02M.A00(-425346403);
            throw th;
        }
    }

    public void A1X() {
        if (this.A0b != null || getContext() == null) {
            return;
        }
        C0A7 c0a7 = new C0A7(this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager());
        c0a7.A0O(new C6SR(), R.id._name_removed__res_0x7f0b16e6);
        c0a7.A09();
        A06();
    }

    public void A1Y() {
        if (this.A0p) {
            this.A0p = false;
            AbstractC141216j8.A00(A1Q(), true, false);
            if (this.A0f.booleanValue()) {
                this.A0f = false;
                C6SR c6sr = this.A0b;
                if (c6sr != null) {
                    c6sr.A1d = false;
                    c6sr.A1k = false;
                    c6sr.A1L.setVisibility(8);
                }
            }
            this.A0Y.CZe();
            C6SR c6sr2 = this.A0b;
            if (c6sr2 != null) {
                c6sr2.A1b();
            }
            if (this.A0H != null) {
                MessagingPerformanceLogger messagingPerformanceLogger = this.A1J;
                FbUserSession fbUserSession = this.A08;
                Preconditions.checkNotNull(fbUserSession);
                messagingPerformanceLogger.A0X(fbUserSession, this.A0H.A0z());
                C25W.A01(null, new ThreadViewOnThreadClosed(C18O.A03(this.A0H)));
            }
            ((C3BS) this.A0E.get()).A02 = null;
        }
    }

    public void A1Z() {
        C6SR c6sr;
        if (this.A0p) {
            return;
        }
        this.A0p = true;
        AbstractC141216j8.A00(A1Q(), false, false);
        if (this.A0Y.isInitialized()) {
            C02M.A05("ThreadViewTitleBarController.onThreadOpened", -1114227564);
            this.A0Y.CZn();
            C02M.A00(-1120225790);
        }
        if (this.A0q && (c6sr = this.A0b) != null && this.A0H != null) {
            c6sr.A1g(this.A0V);
        }
        A0N("ThreadViewFragmentOnThreadOpened");
    }

    public void A1a() {
        C6HV c6hv;
        MontageComposerFragmentParams.Builder builder;
        if (this.A0b != null) {
            C60O c60o = this.A0R;
            ThreadSummary threadSummary = c60o != null ? c60o.A08().A03 : null;
            MontageComposerFragmentParams montageComposerFragmentParams = this.A0K;
            if (montageComposerFragmentParams != null) {
                c6hv = montageComposerFragmentParams.A0E;
                builder = new MontageComposerFragmentParams.Builder();
                builder.A01(this.A0K);
            } else {
                c6hv = C6HV.A0v;
                builder = new MontageComposerFragmentParams.Builder();
                C0M4 c0m4 = this.A1S;
                builder.A04(AbstractC147896v0.A07((C81463qK) c0m4.get()));
                builder.A03(AbstractC147896v0.A04(this.A08, threadSummary, (C81463qK) c0m4.get(), c6hv));
            }
            this.A0b.A1d(this.A0H, c6hv, builder, NavigationTrigger.A03(AbstractC93724aA.A00(1380)));
        }
    }

    public void A1b(ThreadViewParams threadViewParams) {
        C02M.A05("ThreadViewFragment.setThread", 756963581);
        try {
            ThreadKey threadKey = threadViewParams.A08;
            Preconditions.checkNotNull(threadKey);
            Context context = getContext();
            this.A0x = ((C0Js) this.A1L.get()).now();
            if (context != null && !AbstractC31971Xk.A00(context)) {
                A1X();
                A06();
            }
            if (threadViewParams.A0D != null) {
                this.A0f = true;
                C6SR c6sr = this.A0b;
                if (c6sr != null) {
                    c6sr.A1d = true;
                    c6sr.A1k = true;
                }
                ThreadPreviewParams threadPreviewParams = threadViewParams.A0F;
                if (threadPreviewParams != null && !threadPreviewParams.A03) {
                    ((C179708cY) this.A17.get()).A09(this.A0V, "load_thread_preview_started");
                }
            }
            this.A0Y.A3U();
            this.A0V = threadViewParams;
            try {
                EnumC28021Bz enumC28021Bz = threadViewParams.A0E;
                if (this.A0X != enumC28021Bz) {
                    this.A0X = enumC28021Bz;
                    C7BL c7bl = this.A0a;
                    if (c7bl != null) {
                        c7bl.A04(enumC28021Bz);
                    }
                }
                this.A0H = threadKey;
                this.A0i = enumC28021Bz.name();
                this.A0S = threadViewParams.A0A;
                this.A0T = threadViewParams.A0B;
                this.A0U = null;
                this.A0J = null;
                C60M c60m = this.A0Q;
                if (c60m != null && this.A0R == null && context != null) {
                    FbUserSession fbUserSession = this.A08;
                    Preconditions.checkNotNull(fbUserSession);
                    this.A0R = c60m.A00(context, fbUserSession);
                }
                A07();
                ProfilePopoverFragment profilePopoverFragment = (ProfilePopoverFragment) this.mFragmentManager.A0a("ProfileFragmentTag");
                if (profilePopoverFragment != null) {
                    ContextualProfileLoggingData contextualProfileLoggingData = profilePopoverFragment.A02;
                    if (!threadKey.equals(contextualProfileLoggingData != null ? contextualProfileLoggingData.A00 : null)) {
                        C0A7 c0a7 = new C0A7(this.mFragmentManager);
                        c0a7.A0L(profilePopoverFragment);
                        c0a7.A06();
                    }
                }
                if (AbstractC31971Xk.A00(getContext()) && this.A0N != null) {
                    C6SR c6sr2 = this.A0b;
                    if (c6sr2 != null) {
                        c6sr2.A1Z();
                    }
                    C7BL c7bl2 = this.A0a;
                    if (c7bl2 != null) {
                        c7bl2.A05(false);
                    }
                    this.A0N = null;
                }
                ThreadViewMessagesInitParams threadViewMessagesInitParams = threadViewParams.A0C;
                if (threadViewMessagesInitParams != null) {
                    this.A0s = threadViewMessagesInitParams.A0L;
                    C0M4 c0m4 = this.A1Y;
                    if (c0m4 != null && c0m4.get() != null) {
                        C51U c51u = (C51U) c0m4.get();
                        String str = threadViewMessagesInitParams.A0K;
                        int iHashCode = hashCode();
                        if (str != null) {
                            c51u.A02 = true;
                            c51u.A01 = str;
                            c51u.A00 = iHashCode;
                        }
                        if (this.A08 != null) {
                            ((C51U) c0m4.get()).A00(this.A08, this.A0H);
                        }
                    }
                } else {
                    this.A0s = false;
                }
                NavigationTrigger navigationTrigger = threadViewParams.A09;
                this.A0O = navigationTrigger;
                this.A0P = navigationTrigger;
                C6SR c6sr3 = this.A0b;
                if (c6sr3 != null) {
                    c6sr3.A1e(navigationTrigger);
                }
                C60G c60g = this.A0Y;
                if (c60g.isInitialized()) {
                    C60U c60u = C60U.A0A;
                    c60g.D5Q(null, this.A0P, c60u, this.A0e, this.A0i, this.A0f.booleanValue());
                    A0B(c60u, this);
                    this.A0Y.D1S(null);
                }
                if (this.A0q) {
                    A0O(this.A0X.toString());
                }
                if (this.A0q) {
                    A0C(threadViewMessagesInitParams);
                } else {
                    this.A0U = threadViewMessagesInitParams;
                }
                int i = threadViewParams.A02;
                if (i != 0) {
                    A0K(this, i);
                }
                if (threadViewParams.A0f && this.A0H != null && getContext() != null) {
                    GQC gqc = (GQC) this.A1N.get();
                    FbUserSession fbUserSession2 = this.A08;
                    Preconditions.checkNotNull(fbUserSession2);
                    gqc.A01(getContext(), null, fbUserSession2, this.A0H, GQC.A03);
                }
                C02M.A00(414436157);
            } finally {
                this.A0Y.A3V();
            }
        } catch (Throwable th) {
            C02M.A00(-825207842);
            throw th;
        }
    }

    public void A1c(boolean z) {
        this.A0t = true;
        this.A0Y.Crr();
        if (z) {
            A0G(this);
        } else if (A03(this).A03 == null) {
            this.A0r = true;
        }
    }

    public boolean A1d() {
        ThreadKey threadKey = this.A0H;
        if ((threadKey == null || (!(ThreadKey.A0m(threadKey) || threadKey.A1P()) || A03(this).A03 == null)) && A03(this).A05 == null) {
            return false;
        }
        C60O c60o = this.A0R;
        if (c60o != null && c60o.A08().A03 != null && C2P5.A0G(this.A0R.A08().A03)) {
            return false;
        }
        GC4 gc4 = (GC4) AbstractC272018e.A05(82967);
        FbUserSession fbUserSession = this.A08;
        Preconditions.checkNotNull(fbUserSession);
        Context context = getContext();
        View view = this.mView;
        Preconditions.checkNotNull(view);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        C6SR c6sr = this.A0b;
        C134296Sd c134296Sd = c6sr.A3Y;
        gc4.A01(context, fbUserSession, interfaceC875145mA00, this.A0H, A03(this), c6sr.A0q, c134296Sd, null);
        return true;
    }

    public boolean A1e(String str) {
        C3JC c3jc;
        ThreadKey threadKey;
        ThreadPreviewParams threadPreviewParams;
        C0X0 c0x0 = this.A07;
        if (c0x0 != null && C0A8.A01(c0x0)) {
            this.A1J.A0Z(this.A0H);
            C179708cY c179708cY = (C179708cY) this.A17.get();
            ThreadViewParams threadViewParams = this.A0V;
            if (C179708cY.A00(c179708cY).isMarkerOn(947008942) && threadViewParams != null && (threadKey = threadViewParams.A08) != null && threadKey.A18() && ((threadPreviewParams = threadViewParams.A0F) == null || !threadPreviewParams.A03)) {
                C179708cY.A00(c179708cY).markerAnnotate(947008942, "user_action", "navigate_back");
                C179708cY.A00(c179708cY).markerEnd(947008942, (short) 4);
            }
            C2BJ c2bj = this.A0G;
            if (c2bj == null) {
                AbstractC272018e.A05(67335);
                c2bj = new C2BJ(requireContext(), this.A08, C2B8.A0M);
                this.A0G = c2bj;
            }
            C60O c60o = this.A0R;
            c2bj.A08(c60o == null ? null : c60o.A08().A03, A0Q(this));
            C6SR c6sr = this.A0b;
            if (c6sr == null || !c6sr.A1m()) {
                C135536Wz c135536Wz = this.A0N;
                if (c135536Wz != null && (c3jc = c135536Wz.A0D) != null) {
                    c3jc.A00();
                    C6VE c6ve = c135536Wz.A07;
                    if (c6ve != null) {
                        FbUserSession fbUserSession = c135536Wz.A04;
                        if (fbUserSession == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (c6ve.A00 != null) {
                            C6VE.A00(fbUserSession, C39M.A05);
                            c6ve.A00 = null;
                            c6ve.A01 = false;
                        }
                    }
                    if (c135536Wz.A06 != null) {
                        C41321rL c41321rL = c135536Wz.A0Q;
                        FbUserSession fbUserSession2 = c135536Wz.A04;
                        if (fbUserSession2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        boolean zA0C = c41321rL.A0C(fbUserSession2);
                        C6VF c6vf = c135536Wz.A06;
                        if (zA0C) {
                            if (c6vf == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c6vf.A02();
                            return true;
                        }
                        if (c6vf == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c6vf.A08(C0RG.A00);
                        return true;
                    }
                } else if (!A0R(this)) {
                    C0X0 c0x02 = this.A07;
                    if (C0A8.A01(c0x02)) {
                        if (c0x02.A1T()) {
                            if (str != null) {
                                ((C1SJ) this.A1B.get()).A0C(this.A08, str);
                                ((C35221fa) this.A1C.get()).A07("click_point", str);
                            }
                            this.A0F.A01(A1Q(), this.A08, "thread", "thread", null);
                            A0M(this, AbstractC44809L6o.A00(335));
                            return true;
                        }
                    } else if (c0x02.A0T() > 0) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        C6SR c6sr = this.A0b;
        C6SR c6sr2 = (c6sr == null || !c6sr.isVisible()) ? null : this.A0b;
        return (c6sr2 instanceof C4Ib) && c6sr2.ADi(motionEvent);
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        HashMap map = new HashMap();
        C60O c60o = this.A0R;
        ThreadKey threadKeyA02 = (c60o == null || c60o.A08() == null || c60o.A08().A03 == null) ? this.A0H : A02(c60o.A08().A03);
        map.put("thread_key", threadKeyA02);
        if (threadKeyA02 != null && threadKeyA02.A1I()) {
            map.put("is_subthread", ConstantsKt.CAMERA_ID_BACK);
        }
        return map;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        C60O c60o = this.A0R;
        if (c60o == null || c60o.A08() == null || c60o.A08().A03 == null) {
            return "thread";
        }
        ThreadSummary threadSummary = c60o.A08().A03;
        return AbstractC140986ic.A00(A02(threadSummary), Boolean.valueOf(threadSummary.A2W), null, null);
    }

    @Override // p000X.InterfaceC880348f
    public CustomKeyboardLayout AiH() {
        return (CustomKeyboardLayout) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b061b);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0173 A[EDGE_INSN: B:191:0x0173->B:178:0x011d BREAK  A[LOOP:0: B:194:0x017d->B:209:?]] */
    @Override // p000X.C44B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map Ail() {
        ThreadParticipant threadParticipantA02;
        BusinessThreadInitiatorMetadata businessThreadInitiatorMetadata;
        HashMap mapA0w = AnonymousClass001.A0w();
        C6SR c6sr = this.A0b;
        if (c6sr instanceof C4CL) {
            mapA0w.putAll(c6sr.Ail());
        }
        C69693Gy c69693Gy = (C69693Gy) this.A1W.get();
        Preconditions.checkNotNull(this.A08);
        ThreadKey threadKey = this.A0H;
        C60U c60uA03 = A03(this);
        ServiceException serviceException = this.A0R.A01;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        if (threadKey != null) {
            builder.put("thread.threadKey", threadKey.toString());
        }
        if (c60uA03 != null) {
            User user = c60uA03.A05;
            builder.put("thread.isForUser", Boolean.toString(AnonymousClass001.A1S(user)));
            ThreadSummary threadSummary = c60uA03.A03;
            if (threadSummary != null) {
                builder.put("thread.canReplyTo", Boolean.toString(threadSummary.A29));
                builder.put("thread.cannotReplyReason", threadSummary.Adv().toString());
                builder.put("thread.isSubscribed", Boolean.toString(threadSummary.A2W));
                builder.put("thread.hasFailedMessageSend", Boolean.toString(threadSummary.A2B));
                C40321pS c40321pS = c69693Gy.A00;
                ThreadKey threadKey2 = threadSummary.A0i;
                Integer numA01 = c40321pS.A02(threadKey2).A01();
                builder.put("thread.notif_muted", Boolean.toString(C18O.A1W(numA01, C0RG.A0C)));
                builder.put("thread.notif_disabled", Boolean.toString(numA01 == C0RG.A01));
                if (threadSummary.A1B != null) {
                    builder.put("thread.numParticipants", Long.toString(r0.size()));
                }
                if (threadSummary.A17 != null) {
                    builder.put("thread.numBotParticipants", Long.toString(r0.size()));
                }
                builder.put("thread.thread_channel_type_info", C2TH.A08(threadSummary) ? "\nreported-from-social-channel:yes" : C2TH.A07(threadSummary) ? "\nreported-from-broadcast-channel:yes" : (threadKey == null || threadKey.A06 != C2M9.A09) ? "not_a_channel" : "\nreported-from-community-channel:yes");
                ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
                if (ThreadKey.A0q(threadKey2) && (threadParticipantA02 = C2P5.A02(threadSummary)) != null && (((businessThreadInitiatorMetadata = (BusinessThreadInitiatorMetadata) threadSummary.B06().A00(BusinessThreadInitiatorMetadata.A01)) != null && businessThreadInitiatorMetadata.A00 != null) || AbstractC69413Fq.A01.contains(threadParticipantA02.A01()))) {
                    builder2.put("thread.one_to_one_subtype", "creator_messaging");
                }
                ImmutableMap immutableMapBuild = builder2.build();
                C24750yX.A0C(immutableMapBuild);
                builder.putAll(immutableMapBuild);
            }
            String str = "\nreported-from-interop:no";
            if (user != null || threadSummary != null) {
                if (user != null) {
                    if (user.A0X == C1CR.A05) {
                        str = "\nreported-from-interop:yes";
                        break;
                    }
                } else if (threadSummary != null) {
                    C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
                    while (c4ggA0e.hasNext()) {
                        if (((ThreadParticipant) c4ggA0e.next()).A05.A08 == C1CR.A05) {
                            str = "\nreported-from-interop:yes";
                            break;
                        }
                    }
                }
            }
            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "interop", (Object) str);
            C24750yX.A0C(immutableMapM424of);
            builder.putAll(immutableMapM424of);
            MessagesCollection messagesCollection = c60uA03.A01;
            if (messagesCollection != null) {
                ImmutableList immutableList = messagesCollection.A01;
                if (!immutableList.isEmpty()) {
                    builder.put("thread.latest_message_id", ((Message) C18N.A0p(immutableList)).A1f);
                }
            }
        }
        if (serviceException != null) {
            builder.put("threadViewLoader.serviceException.errorCode", serviceException.errorCode.name());
            builder.put("threadViewLoader.serviceException.throwableMessage", serviceException.getMessage());
            builder.put("threadViewLoader.serviceException.stackTrace", AbstractC059703u.A00(serviceException));
        }
        mapA0w.putAll(builder.build());
        return mapA0w;
    }

    @Override // p000X.AnonymousClass472
    public ThreadKey BIw() {
        return this.A0H;
    }

    @Override // p000X.AnonymousClass472
    public boolean BVE() {
        return this.A0S != null;
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C6SR c6sr = this.A0b;
        if (c6sr != null && c6sr.A1m()) {
            return true;
        }
        if (!this.A0s) {
            return false;
        }
        Context context = getContext();
        if (context instanceof Activity) {
            ((Activity) context).finish();
            return true;
        }
        if (!AbstractC31971Xk.A00(context)) {
            return false;
        }
        this.A0a.A00();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(1070328428);
        super.onActivityCreated(bundle);
        if (this.A0H == null) {
            C18960nH.A0E(__redex_internal_original_name, "thread wasn't set before fragment was attached to activity!");
        }
        if (this.A0u) {
            this.A0u = false;
            A1a();
        }
        A06();
        this.A0c.A01 = new InterfaceC36395HQu() { // from class: X.60q
            public C1278760q() {
            }

            @Override // p000X.InterfaceC36395HQu
            public void CF1(C32767FbE c32767FbE) throws Resources.NotFoundException {
                C34231dc c34231dc = this.A00;
                C6SR c6sr = c34231dc.A0b;
                String str = c32767FbE.A04;
                String str2 = c32767FbE.A02;
                c6sr.A1j(str, str2);
                AbstractC272018e.A05(67860);
                ThreadKey threadKey = c32767FbE.A01;
                if (c32767FbE.A00 == 3370026 || ThreadKey.A0a(threadKey)) {
                    return;
                }
                C27330Cso c27330Cso = (C27330Cso) c34231dc.A1F.get();
                Context context = c34231dc.getContext();
                FbUserSession fbUserSession = c34231dc.A08;
                MigColorScheme migColorScheme = c34231dc.A0W.A0E;
                String str3 = c32767FbE.A03;
                int i = c32767FbE.A00;
                ThreadKey threadKey2 = c32767FbE.A01;
                boolean zA0V = C24750yX.A0V(context, fbUserSession);
                C24750yX.A0G(str3, 3);
                C24750yX.A0G(threadKey2, 6);
                c27330Cso.A02.get();
                C24750yX.A0F(migColorScheme);
                C24750yX.A0I(context, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                C27290Cs4 c27290Cs4 = c27330Cso.A03;
                Resources resources = c27330Cso.A00;
                String strA0k = AbstractC93744aC.A0k(resources, 2132032875);
                if (i == 1404080 || i == 1404132) {
                    strA0k = AbstractC93744aC.A0k(c27290Cs4.A00, 2132032876);
                }
                c23061AwO.A0P(strA0k);
                c23061AwO.A0A(new DialogInterface.OnClickListener() { // from class: X.7bF
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        C24750yX.A0G(dialogInterface, 0);
                        dialogInterface.dismiss();
                    }
                });
                c23061AwO.A0E(new GTU(fbUserSession, threadKey2, c27330Cso, str3), resources.getQuantityString(R.plurals._name_removed__res_0x7f120074, zA0V ? 1 : 0));
                if (str2 == null || str2.length() == 0) {
                    c23061AwO.A05(2132029147);
                } else {
                    c23061AwO.A0J(str2);
                }
                if ((i == 1404080 || i == 1404132) && "https://www.facebook.com/help/messenger-app/254699034734362?ref=block".length() != 0) {
                    c23061AwO.A0C(new DBT(context, c27330Cso, zA0V ? 1 : 0), 2132032853);
                }
                c23061AwO.A03();
                AbstractC65232xP abstractC65232xP = (AbstractC65232xP) c34231dc.A14.get();
                AbstractC65232xP.A00(abstractC65232xP, new C22480AmK(abstractC65232xP, "error_message", i, zA0V ? 1 : 0));
                AbstractC65232xP.A00(abstractC65232xP, new C22377Akd(abstractC65232xP, 0));
            }

            @Override // p000X.InterfaceC36395HQu
            public void CF2(String str) {
                this.A00.A0b.A1j(str, null);
            }

            @Override // p000X.InterfaceC36395HQu
            public void CFG(String str) {
                C6SR c6sr = this.A00.A0b;
                if (AbstractC93734aB.A0k(c6sr) != null) {
                    c6sr.A3b.add(str);
                    C6SR.A0c(c6sr);
                }
            }

            @Override // p000X.InterfaceC36395HQu
            public void CNg() {
                C6SR c6sr = this.A00.A0b;
                ThreadKey threadKey = c6sr.A0g;
                if (threadKey != null) {
                    c6sr.A3S.CNh(threadKey);
                }
            }

            @Override // p000X.InterfaceC36395HQu
            public void COK() {
                C34231dc.A0I(this.A00);
            }
        };
        this.A0q = true;
        A0O("initial_setup");
        this.A1J.A0R(5505047, A01(), (short) 46);
        C0DX.A08(-207470730, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        this.A0b.A3S.onActivityResult(i, i2, intent);
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 1 && intent != null && intent.hasExtra("CommsHubConstants_extra_action_id")) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.setResult(-1, intent);
            fragmentActivityRequireActivity.finish();
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        C02M.A05("ThreadViewFragment.onAttach", 1801250326);
        try {
            if (!this.A0o) {
                synchronized (this) {
                    try {
                        C02M.A05("ThreadViewFragment.injectMe", -2024978086);
                        try {
                            this.A08 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552));
                            this.A0k = new C63922v0(context, this, 1);
                            this.A0l = new InterfaceC12750aj() { // from class: X.60J
                                public C60J() {
                                }

                                @Override // p000X.InterfaceC12750aj
                                public /* bridge */ /* synthetic */ Object get() {
                                    return AbstractC272018e.A05(69328);
                                }
                            };
                            this.A0L = (C45E) AbstractC272018e.A08(context, null, 66317);
                            this.A0F = (C35211fZ) AbstractC272018e.A05(67794);
                            this.A0c = (C60K) AbstractC272018e.A08(context, null, 100193);
                            this.A0Q = (C60M) AbstractC272018e.A05(67508);
                            this.A0j = (Random) AbstractC272018e.A05(131137);
                            this.A09 = (C49Y) C28231Dh.A01(context, 65619);
                            this.A0n = new C63922v0(context, this, 2);
                            this.A0m = new C63922v0(context, this, 3);
                            FbUserSession fbUserSession = this.A08;
                            Integer num = C1C7.A00;
                            this.A0B = new C29931Lm(fbUserSession, 16671);
                            this.A0C = new C29931Lm(fbUserSession, 147586);
                            this.A0D = new C29931Lm(fbUserSession, 99856);
                            this.A0E = new C29931Lm(fbUserSession, 66935);
                            this.A0A = new C271818c(66247);
                            C02M.A00(1584306767);
                            this.A0o = true;
                        } catch (Throwable th) {
                            C02M.A00(-96835028);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AbstractC272018e.A05(65850);
            C35441fy c35441fy = (C35441fy) this.A1G.get();
            A1T(c35441fy);
            c35441fy.A00 = "thread_view";
            MessagingPerformanceLogger messagingPerformanceLogger = this.A1J;
            messagingPerformanceLogger.A0Q(5505047, A01(), "onAttach");
            if (this.A0R == null) {
                this.A0R = this.A0Q.A00(context, this.A08);
            }
            A07();
            C60O c60o = this.A0R;
            if (c60o == null) {
                Preconditions.checkNotNull(c60o);
                throw C0RU.createAndThrow();
            }
            c60o.A08 = new C1277760e(this);
            this.A07 = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
            this.A0W = (ThreadViewColorScheme) this.A0m.get();
            messagingPerformanceLogger.A0R(5505047, A01(), (short) 43);
            C02M.A00(-1561116973);
        } catch (Throwable th3) {
            MessagingPerformanceLogger messagingPerformanceLogger2 = this.A1J;
            if (messagingPerformanceLogger2 != null) {
                messagingPerformanceLogger2.A0R(5505047, A01(), (short) 43);
            }
            C02M.A00(-1521980067);
            throw th3;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof C6SR) {
            C6SR c6sr = (C6SR) fragment;
            this.A0b = c6sr;
            c6sr.A1i(this.A0W);
            this.A0b.A1e(this.A0O);
            C6SR c6sr2 = this.A0b;
            C60M c60m = this.A0Q;
            if (c6sr2.A0n == null) {
                Context contextRequireContext = c6sr2.requireContext();
                FbUserSession fbUserSession = c6sr2.A0F;
                if (fbUserSession == null) {
                    AnonymousClass066.A00(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                C60O c60oA00 = c60m.A00(contextRequireContext, fbUserSession);
                c6sr2.A0n = c60oA00;
                C134286Sc c134286Sc = c6sr2.A3X;
                C24750yX.A0G(c134286Sc, 0);
                c60oA00.A06 = c134286Sc;
                C60O c60oA02 = c6sr2.A0n;
                if (c60oA02 == null) {
                    c60oA02 = C6SR.A02(c6sr2);
                }
                c60oA02.A09 = new C135496Wv(c6sr2);
                C134266Sa c134266Sa = c6sr2.A0k;
                C63522uB c63522uB = new C63522uB(c6sr2, 3);
                C24750yX.A0G(c134266Sa, 0);
                c60oA02.A0F.observe(c134266Sa, c63522uB);
            }
            this.A0b.A15 = A04(this);
            C6SR c6sr3 = this.A0b;
            C141106is c141106is = this.A0M;
            c6sr3.A0i = c141106is;
            C136646ar c136646ar = c6sr3.A0a;
            if (c136646ar != null) {
                C137246bx c137246bx = c136646ar.A09;
                if (c137246bx == null) {
                    c137246bx = new C137246bx();
                    c136646ar.A09 = c137246bx;
                }
                c137246bx.A00 = c141106is;
            }
            c6sr3.A1E = new C135506Ww(this);
            A07();
        }
        if (fragment instanceof C135536Wz) {
            C135536Wz c135536Wz = (C135536Wz) fragment;
            this.A0N = c135536Wz;
            c135536Wz.A0D = new C3JC(this);
            C7BL c7bl = this.A0a;
            if (c7bl != null) {
                c7bl.A05(true);
            }
        }
        if ((fragment instanceof AiBotGetInfoContextMenuFragment) && C18N.A1X(C1CO.A08(), 36323766783922805L)) {
            ((AbstractC48312Ay) fragment).A1K(new AbstractC159237dJ() { // from class: X.35n
                @Override // p000X.AbstractC159237dJ, p000X.C4H4
                public void C0a(AbstractC48312Ay abstractC48312Ay) {
                    C6SR c6sr4 = this.A00.A0b;
                    if (c6sr4 != null) {
                        c6sr4.A0q.DCX(false);
                    }
                }

                @Override // p000X.AbstractC159237dJ, p000X.C4H4
                public void C0d(AbstractC48312Ay abstractC48312Ay) {
                    C6SR c6sr4 = this.A00.A0b;
                    if (c6sr4 != null) {
                        c6sr4.A0q.DCX(true);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        if (i2 != 0) {
            return AnimationUtils.loadAnimation(getContext(), i2);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1669101759);
        C02M.A05("ThreadViewFragment.onCreateView", 766569221);
        try {
            if (this.A0y == null) {
                this.A0y = layoutInflater;
            }
            MessagingPerformanceLogger messagingPerformanceLogger = this.A1J;
            messagingPerformanceLogger.A0Q(5505047, A01(), "onCreateView");
            this.A04 = this.A0y.inflate(C01932._name_removed__res_0x7f1e07a7, viewGroup, false);
            messagingPerformanceLogger.A0R(5505047, A01(), (short) 45);
            View view = this.A04;
            C02M.A00(-2101526436);
            C0DX.A08(-1766537504, iA02);
            return view;
        } catch (Throwable th) {
            C02M.A00(-782362950);
            C0DX.A08(-2082369115, iA02);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-295468241);
        super.onDestroy();
        if (this.A04 != null) {
            Preconditions.checkNotNull(this.A08);
            C6HL.A00(this.A04);
        }
        C60O c60o = this.A0R;
        Preconditions.checkNotNull(c60o);
        LifecycleOwner lifecycleOwner = c60o.A00;
        if (lifecycleOwner != null) {
            c60o.A0U.A00.removeObservers(lifecycleOwner);
            c60o.A00 = null;
        }
        c60o.A08 = null;
        ((C6HM) C273418w.A0D(c60o.A0N)).A06(c60o.A0G);
        this.A10.DGl();
        this.A0z.DGl();
        C136856bD c136856bD = this.A0Z;
        if (c136856bD != null) {
            c136856bD.A00();
        }
        A1U((C4GK) this.A1G.get());
        ((C5LB) C273418w.A0D(((C6HS) this.A1K.get()).A06)).A02();
        if (this.A0G == null) {
            AbstractC272018e.A05(67335);
            C2B8 c2b8 = C2B8.A0M;
            FbUserSession fbUserSession = this.A08;
            Preconditions.checkNotNull(fbUserSession);
            this.A0G = new C2BJ(requireContext(), fbUserSession, c2b8);
        }
        C0DX.A08(1419357035, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(244928036);
        super.onDestroyView();
        C0M4 c0m4 = this.A1Y;
        if (c0m4 != null && c0m4.get() != null) {
            C51U c51u = (C51U) c0m4.get();
            if (c51u.A00 == hashCode()) {
                c51u.A02 = false;
            }
        }
        C0DX.A08(-1348216509, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        C6SR c6sr = this.A0b;
        if (c6sr != null) {
            c6sr.setUserVisibleHint(!z);
            C6SR c6sr2 = this.A0b;
            if (c6sr2.isResumed()) {
                if (z) {
                    C6T5 c6t5 = c6sr2.A0r;
                    String str = c6t5.A01;
                    if (str != null) {
                        C6T5.A03(c6t5, str);
                    }
                    c6sr2.A0a.A1i();
                    C6XK c6xk = c6sr2.A1G;
                    c6xk.A00 = null;
                    c6xk.A05 = null;
                    C6HS c6hs = (C6HS) c6sr2.A2J.get();
                    c6hs.A02 = false;
                    c6hs.A00 = null;
                    C138246dg c138246dg = (C138246dg) c6sr2.A3K.get();
                    c138246dg.A01.clear();
                    c138246dg.A00 = null;
                    C6SR.A0Y(c6sr2);
                } else {
                    c6sr2.A0a.A1j();
                }
                Iterator it = ((C136416aU) c6sr2.A3P.get()).A00.keySet().iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (z && AbstractC31971Xk.A00(getContext())) {
                    this.A0b.A1X();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(119577108);
        super.onPause();
        C136856bD c136856bD = this.A0Z;
        if (c136856bD != null) {
            c136856bD.A00();
        }
        synchronized (this) {
            try {
                this.A0Y.onPause();
            } catch (Throwable th) {
                C0DX.A08(19876821, iA02);
                throw th;
            }
        }
        if (this.A0H != null && isVisible()) {
            MessagingPerformanceLogger messagingPerformanceLogger = this.A1J;
            FbUserSession fbUserSession = this.A08;
            Preconditions.checkNotNull(fbUserSession);
            messagingPerformanceLogger.A0X(fbUserSession, this.A0H.A0z());
            Object obj = this.A1P.get();
            String strA0z = this.A0H.A0z();
            synchronized (obj) {
                C24750yX.A0G(strA0z, 0);
            }
            Object obj2 = this.A1Q.get();
            FbUserSession fbUserSession2 = this.A08;
            Preconditions.checkNotNull(fbUserSession2);
            String strA0z2 = this.A0H.A0z();
            synchronized (obj2) {
                C24750yX.A0G(fbUserSession2, 0);
                C24750yX.A0G(strA0z2, 1);
            }
            Object obj3 = this.A1R.get();
            FbUserSession fbUserSession3 = this.A08;
            Preconditions.checkNotNull(fbUserSession3);
            String strA0z3 = this.A0H.A0z();
            synchronized (obj3) {
                C24750yX.A0G(fbUserSession3, 0);
                C24750yX.A0G(strA0z3, 1);
            }
            C25W.A01(null, new ThreadViewOnPause(this.A0H.A0z().hashCode()));
        }
        FbUserSession fbUserSession4 = this.A08;
        Preconditions.checkNotNull(fbUserSession4);
        ((C35251fe) C1C7.A04(fbUserSession4, 68122)).A01();
        C5TV c5tv = (C5TV) C1C7.A04(this.A08, 49281);
        if (c5tv.A0P()) {
            c5tv.A02();
        }
        C0DX.A08(-295448321, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        Runnable runnable;
        int iA02 = C0DX.A02(1366326257);
        super.onResume();
        this.A0Y.onResume();
        getContext();
        A0H(this);
        if (this.A0H == null) {
            MessagingPerformanceLogger.A09(this.A1J).markerEnd(5505047, A01(), (short) 42);
            i = -1543096058;
        } else {
            C48192Aj c48192Aj = this.A1Z;
            if (C48192Aj.A03(c48192Aj) && (runnable = c48192Aj.A00) != null) {
                runnable.run();
            }
            c48192Aj.A00 = null;
            C60O c60o = this.A0R;
            Preconditions.checkNotNull(c60o);
            if (c60o.A08().A03 != null) {
                C45E c45e = this.A0L;
                ThreadSummary threadSummary = this.A0R.A08().A03;
                Preconditions.checkNotNull(threadSummary);
                c45e.AFz(threadSummary.A0i, "ThreadViewFragmentOnResume");
            }
            UserKey userKeyA0R = ThreadKey.A0R(this.A0H);
            if (userKeyA0R != null) {
                C45E c45e2 = this.A0L;
                FbUserSession fbUserSession = this.A08;
                Preconditions.checkNotNull(fbUserSession);
                c45e2.AFY(fbUserSession, userKeyA0R.f3830id);
            }
            MessagingPerformanceLogger.A09(this.A1J).markerEnd(5505047, A01(), (short) 42);
            C60O c60o2 = this.A0R;
            A0D(this.A0W, c60o2 != null ? (ThreadThemeInfo) c60o2.A08().A06.A02(null, ThreadThemeInfo.class) : null);
            C24750yX.A0G(this.A08, 0);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325441820252642L)) {
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                C28061Ce c28061Ce = C1DM.A5G;
                String str = ((FbUserSessionImpl) this.A08).A00;
                C28081Cg c28081Cg = C28061Ce.A01;
                if (fbSharedPreferences.Atr(c28081Cg.A03(c28061Ce, str), -1) == 39) {
                    new C77u().A00(this.A08, requireContext());
                    C48c c48cEdit = ((FbSharedPreferences) C272118f.A01(65663)).edit();
                    c48cEdit.Co4(c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) this.A08).A00));
                    c48cEdit.commit();
                }
            }
            i = -1511139387;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (this.A0H != null) {
            bundle.putBoolean("is_opened", this.A0p);
            C141006ie c141006ie = new C141006ie();
            c141006ie.A00(this.A0H);
            c141006ie.A02(this.A0X);
            c141006ie.A0C = this.A0U;
            bundle.putParcelable("saved_thread_params", new OpaqueParcelable(new ThreadViewParams(c141006ie)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-88119393);
        MessagingPerformanceLogger messagingPerformanceLogger = this.A1J;
        messagingPerformanceLogger.A0Q(5505047, A01(), "onStart");
        super.onStart();
        messagingPerformanceLogger.A0R(5505047, A01(), (short) 47);
        C0DX.A08(-1559637058, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b16e8);
        this.A05 = viewGroup;
        Rect rect = this.A03;
        if (rect != null) {
            if (viewGroup != null) {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), rect.top, this.A05.getPaddingRight(), this.A05.getPaddingBottom());
                rect = null;
            }
            this.A03 = rect;
        }
        if (bundle == null && (this.A0V != null || AbstractC31971Xk.A00(requireContext()))) {
            A1X();
        }
        this.A0d = (RoundedCornersFrameLayout) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b16e6);
    }
}
