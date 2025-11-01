package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.BackStackRecordState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.MainActivityRecreate;
import com.facebook.messaging.appwidget.homescreenwidget.MetaAIAppWidgetProvider;
import com.facebook.messaging.appwidget.homescreenwidget.MetaAIAppWidgetSingleRowAllProvider;
import com.facebook.messaging.appwidget.homescreenwidget.MetaAIAppWidgetSingleRowCameraProvider;
import com.facebook.messaging.appwidget.homescreenwidget.MetaAIAppWidgetSingleRowTextProvider;
import com.facebook.messaging.appwidget.homescreenwidget.MetaAIAppWidgetSingleRowVoiceProvider;
import com.facebook.messaging.appwidget.quickwidgetsettings.metaaicamera.MetaAiCameraTileService;
import com.facebook.messaging.appwidget.quickwidgetsettings.metaaimessage.MetaAiMessageTileService;
import com.facebook.messaging.appwidget.quickwidgetsettings.metaaivoice.MetaAiVoiceTileService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1ZS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1ZS extends AnonymousClass070 implements C4CF, InterfaceC83873v4, C44B, C0KW, InterfaceC83553uI, C44J {
    public static final String __redex_internal_original_name = "M4MainActivityDelegate";
    public View A00;
    public C4EB A01;
    public C0M4 A02;
    public C41111qx A03;
    public CustomLinearLayout A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public C34011dC A09;
    public boolean A0A;
    public boolean A0B;
    public final Context A0C;
    public final FbUserSession A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;
    public final C4KZ A0S;
    public final C1ZT A0T;
    public final C0M4 A0U;
    public final C1ZU A0V;

    public C1ZS(FbUserSession fbUserSession, Context context) {
        this();
        this.A0G = new C271918d(16695);
        this.A0I = new C271818c(131670);
        this.A0P = new C271818c(66086);
        this.A0U = new C271818c(68502);
        this.A0M = new C271818c(99981);
        this.A0L = new C271918d(83179);
        this.A0N = new C271918d(100771);
        this.A0F = new C271818c(131476);
        this.A0K = new C271918d(16696);
        this.A0O = new C271818c(66918);
        this.A0Q = new C271818c(67599);
        this.A0E = new C271818c(16431);
        this.A0H = new C271818c(67028);
        this.A0R = new C271818c(67774);
        C1ZT c1zt = C1ZT.A08;
        if (c1zt == null) {
            c1zt = new C1ZT();
            C1ZT.A08 = c1zt;
        }
        this.A0T = c1zt;
        this.A08 = false;
        this.A0B = false;
        this.A0S = new C63982v6(this, 2);
        this.A0V = new C1ZU(this);
        this.A0C = context;
        this.A0J = new C271918d(16692);
        this.A0D = fbUserSession;
    }

    public static C34011dC A01(C1ZS c1zs) {
        C34011dC c34011dC = c1zs.A09;
        if (c34011dC != null) {
            return c34011dC;
        }
        AbstractC272018e.A05(67249);
        C34011dC c34011dC2 = new C34011dC(c1zs.A0U(), c1zs.BH4(), c1zs.A0D, c1zs.A0V);
        c1zs.A09 = c34011dC2;
        return c34011dC2;
    }

    private void A02() throws Exception {
        String str;
        if (this.A07 && this.A0A && this.A05) {
            Intent intentA0R = A0R();
            this.A05 = false;
            if (intentA0R.hasCategory("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(intentA0R.getAction())) {
                return;
            }
            C84033vN c84033vN = (C84033vN) C272118f.A01(32887);
            C4Di c4Di = (C4Di) AbstractC272018e.A08(this.A0C, null, 65788);
            C34011dC c34011dC = this.A09;
            Preconditions.checkNotNull(c34011dC);
            Fragment fragmentA02 = c34011dC.A0O.A02();
            if (fragmentA02 instanceof C33891cx) {
                C33891cx c33891cx = (C33891cx) fragmentA02;
                C42251tM c42251tM = c33891cx.A0B;
                if (c42251tM == null) {
                    throw AnonymousClass001.A0O();
                }
                c33891cx.A0f.A00.get();
                ((C84043vO) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_profileshortcut_ProfileShortcutHandlerInterfaceSpec", "ProfileShortcut", new Object[]{c42251tM.A02.A0A.A0C, c33891cx.A0i.getValue(), c33891cx.mFragmentManager})).A00.AOt();
            }
            C0X0 c0x0 = c34011dC.A06;
            if (c0x0.A0T() > 0 && (str = ((C0A7) c0x0.A0d(0)).A0A) != null) {
                C0X0.A0S(c0x0, str, -1, 1);
            }
            c84033vN.A03(A0U(), intentA0R, (ViewGroup) this.A00, BH4(), this.A0D, new C84083vS(c4Di, this));
        }
    }

    private void A03() {
        boolean z;
        if (this.A0A || this.A06 || !this.A07) {
            return;
        }
        C0M4 c0m4 = this.A0O;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
        if (messagingPerformanceLogger.A0b) {
            messagingPerformanceLogger.A0i("MainActivityDelegate_initTabContent_begin");
        }
        boolean zA05 = A05();
        C34011dC c34011dCA01 = A01(this);
        if (zA05) {
            z = true;
        } else {
            Fragment fragmentA02 = c34011dCA01.A0O.A02();
            if (fragmentA02 == null) {
                throw AnonymousClass001.A0O();
            }
            C34011dC.A01(c34011dCA01);
            z = false;
            C33891cx.A0C(null, (C33891cx) fragmentA02);
        }
        c34011dCA01.A04 = z;
        this.A0A = true;
        MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c0m4.get();
        if (messagingPerformanceLogger2.A0b) {
            messagingPerformanceLogger2.A0i("MainActivityDelegate_initTabContent_end");
        }
    }

    public static void A04(C1ZS c1zs) {
        Window windowA0O = c1zs.A0O();
        if (windowA0O != null) {
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(c1zs.A0C, null, 66203);
            windowA0O.setBackgroundDrawable(new ColorDrawable(migColorScheme.BHB()));
            if (A01(c1zs).A06.A0T() > 0) {
                ((C93774aF) AbstractC272018e.A05(49152)).A02(windowA0O, migColorScheme);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean z;
        long j;
        if (!this.A0B) {
            if (this.A05) {
                A0U();
                Intent intentA0R = A0R();
                if (intentA0R != null) {
                    C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 16694);
                    if (C40991qj.A00(intentA0R) != null && ((!intentA0R.getBooleanExtra("show_chat_host_invite", false) || intentA0R.getStringExtra("thread_name") == null) && !intentA0R.getBooleanExtra("edit_channel", false))) {
                        z = true;
                        if (intentA0R.getBooleanExtra("open_channel", false)) {
                        }
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        if (!z) {
                        }
                        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
                    }
                    z = false;
                    InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                    if (!z) {
                        String stringExtra = A0R().getStringExtra("extra_thread_view_source_string");
                        j = (stringExtra != null && stringExtra.contentEquals("RTC_CALL") && ((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(36325617914043042L)) ? 36321907062163886L : 36321907062098349L;
                    } else if (!A01(this).A0H()) {
                        return false;
                    }
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j);
                }
            }
        }
        return true;
    }

    @Override // p000X.C4CF
    public boolean ADe() {
        C34871er c34871er;
        C44291x3 c44291x3;
        C34011dC c34011dCA01 = A01(this);
        C34061dI c34061dI = c34011dCA01.A0O;
        if (!c34061dI.A06()) {
            return false;
        }
        Fragment fragmentA02 = c34061dI.A02();
        if (fragmentA02 == null) {
            throw AnonymousClass001.A0O();
        }
        C34011dC.A01(c34011dCA01);
        C33891cx c33891cx = (C33891cx) fragmentA02;
        if (c33891cx.A06 == null) {
            return false;
        }
        C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
        C24750yX.A0G(enumC34711ebA1X, 1);
        Fragment fragmentA0a = childFragmentManager.A0a(enumC34711ebA1X.name());
        if (fragmentA0a == null || !(fragmentA0a instanceof C34871er) || (c44291x3 = (c34871er = (C34871er) fragmentA0a).A0C) == null) {
            return false;
        }
        return c34871er.isVisible() && c34871er.A1I.A05 && c44291x3.A0T.AUL() <= (c44291x3.A0P.getItemCount() > c34871er.A00 ? c44291x3.A0P.getItemCount() - c34871er.A00 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // p000X.InterfaceC83873v4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map AYu() {
        LifecycleOwner lifecycleOwnerA00;
        C34061dI c34061dI = A01(this).A0O;
        if (c34061dI.A07()) {
            lifecycleOwnerA00 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0f06);
            if (!(lifecycleOwnerA00 instanceof InterfaceC83873v4)) {
                if (!c34061dI.A09()) {
                    return null;
                }
                lifecycleOwnerA00 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16cc);
                if (!(lifecycleOwnerA00 instanceof InterfaceC83873v4)) {
                    return null;
                }
            }
        }
        return ((InterfaceC83873v4) lifecycleOwnerA00).AYu();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String strA09 = A01(this).A09();
        return strA09 == null ? "orca_neue_main" : strA09;
    }

    @Override // p000X.C4CF
    public ThreadKey Ai0() {
        return A01(this).A08();
    }

    @Override // p000X.C44B
    public Map Ail() {
        return A01(this).Ail();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bnq(Bundle bundle) {
        boolean z;
        int i;
        C33891cx c33891cx;
        AbstractC33001b8.A00(A0U());
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.Bnq(bundle);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        quickPerformanceLogger.markerStart(5505068, 0, jUptimeMillis, TimeUnit.MILLISECONDS);
        this.A02 = new C27801Bb(A0U(), 65619);
        C0M4 c0m4 = this.A0O;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
        final FbUserSession fbUserSession = this.A0D;
        messagingPerformanceLogger.A0i("MainActivityDelegate_onCreate_begin");
        ((MessagingPerformanceLogger) c0m4.get()).A0i("MainActivityDelegate_preinflateInboxFragment_begin");
        C40961qg c40961qg = (C40961qg) this.A0J.get();
        FbFragmentActivity fbFragmentActivityA0U = A0U();
        Intent intentA0R = A0R();
        C35251fe c35251fe = (C35251fe) C1C7.A04(fbUserSession, 68122);
        c40961qg.A00.get();
        C1C7.A04(fbUserSession, 16694);
        if (bundle == null || !bundle.containsKey("EXTRA_SELECTED_THREAD")) {
            z = C40991qj.A00(intentA0R) == null;
        }
        if (!z) {
            c35251fe.A02(fbFragmentActivityA0U, (C41001qk) C272118f.A01(65931));
        }
        c35251fe.A02(fbFragmentActivityA0U, (C41001qk) C272118f.A01(65930));
        ((MessagingPerformanceLogger) c0m4.get()).A0i("MainActivityDelegate_preinflateInboxFragment_end");
        C0M4 c0m42 = this.A0Q;
        C31551Vi c31551Vi = (C31551Vi) c0m42.get();
        if (c31551Vi.A01 == C0RG.A00) {
            c31551Vi.A01 = C0RG.A01;
            c31551Vi.A0I("host_create_start");
        }
        ((C35301fk) C1C7.A04(fbUserSession, 68397)).A00(this.A0S);
        A04(this);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(A0U());
        customLinearLayout.setOrientation(1);
        if (this.A03 == null) {
            AbstractC272018e.A05(68222);
            this.A03 = new C41111qx(BH4());
        }
        FbFrameLayout fbFrameLayout = new FbFrameLayout(A0U());
        fbFrameLayout.setId(R.id._name_removed__res_0x7f0b1540);
        customLinearLayout.addView(fbFrameLayout);
        C34011dC c34011dCA01 = A01(this);
        FbFragmentActivity fbFragmentActivityA0U2 = A0U();
        C41151r4 c41151r4AJr = c34011dCA01.A0N.AJr(fbFragmentActivityA0U2);
        c34011dCA01.A02 = c41151r4AJr;
        ViewGroup viewGroup = c41151r4AJr.A06;
        C0X0 c0x0 = c34011dCA01.A06;
        c34011dCA01.A00 = C41161r5.A03(viewGroup, c0x0, null, true);
        AbstractC272018e.A05(67242);
        FbUserSession fbUserSession2 = c34011dCA01.A07;
        C41161r5 c41161r5 = c34011dCA01.A00;
        if (c41161r5 == null) {
            throw AnonymousClass001.A0O();
        }
        c34011dCA01.A01 = new C41191r8(fbFragmentActivityA0U2, fbUserSession2, c41161r5);
        c0x0.A1J(new C2tw(c34011dCA01, 1));
        C34061dI c34061dI = c34011dCA01.A0O;
        Fragment fragmentA02 = c34061dI.A02();
        if ((fragmentA02 instanceof C33891cx) && (c33891cx = (C33891cx) fragmentA02) != null && c33891cx.A1X() != EnumC34711eb.A0A && C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16eb) != null) {
            C41311rK c41311rKA00 = C34011dC.A00(c34011dCA01);
            c41311rKA00.A0C();
            c41311rKA00.A0L(true);
        }
        ThreadViewParams threadViewParams = c34011dCA01.A03;
        if (threadViewParams != null) {
            c34011dCA01.A0F(threadViewParams);
            c34011dCA01.A03 = null;
        }
        C41151r4 c41151r4 = c34011dCA01.A02;
        if (c41151r4 == null) {
            C24750yX.A0O("viewHolder");
            throw C0RU.createAndThrow();
        }
        ViewGroup viewGroup2 = c41151r4.A06;
        this.A00 = viewGroup2;
        customLinearLayout.addView(viewGroup2);
        this.A04 = customLinearLayout;
        customLinearLayout.setImportantForAutofill(8);
        Cxm(this.A04);
        this.A05 = bundle == null;
        if (!A05()) {
            C34011dC c34011dCA012 = A01(this);
            C41311rK c41311rKA002 = C34011dC.A00(c34011dCA012);
            c41311rKA002.A08();
            if (!c34011dCA012.A0H()) {
                C41311rK.A06(c41311rKA002);
                C41311rK.A07(c41311rKA002);
            }
            c41311rKA002.A0L(true);
            c34011dCA012.A0N.BTi();
        }
        C41111qx c41111qx = this.A03;
        if (c41111qx == null) {
            AbstractC272018e.A05(68222);
            c41111qx = new C41111qx(BH4());
            this.A03 = c41111qx;
        }
        C0X0 c0x02 = c41111qx.A00;
        if (c0x02.A0X(R.id._name_removed__res_0x7f0b1540) == null) {
            C0A7 c0a7 = new C0A7(c0x02);
            c0a7.A0O(new C33861cu(), R.id._name_removed__res_0x7f0b1540);
            c0a7.A06();
        }
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A02.get()));
        c1Dq.A05(new C62222rs(this, 15), "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
        C0M4 c0m43 = this.A0P;
        if (((MobileConfigUnsafeContext) C41321rL.A01((C41321rL) c0m43.get())).AcD(C1DO.A0A, 36320652933481091L)) {
            Object objA05 = AbstractC272018e.A05(68036);
            boolean zAc4 = ((MobileConfigUnsafeContext) C41321rL.A01((C41321rL) c0m43.get())).Ac4(36320652934070920L);
            boolean zAc42 = ((MobileConfigUnsafeContext) C41321rL.A01((C41321rL) c0m43.get())).Ac4(36320652934136457L);
            if (zAc4) {
                C24750yX.A0G(fbUserSession, 0);
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A01(null, null, fbUserSession, 98328);
                FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
                if (fbNetworkManager.A0P()) {
                    i = 1;
                } else {
                    i = 0;
                    if (fbNetworkManager.A0S()) {
                        i = 2;
                    }
                }
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new ED9(i, 0, mailboxFeature, mailboxFutureImpl))) {
                    mailboxFutureImpl.cancel(false);
                }
            } else if (zAc42) {
                C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                C1IT c1it = (C1IT) this.A0H.get();
                c1i7.A01 = new Runnable() { // from class: X.3hu
                    public static final String __redex_internal_original_name = "M4MainActivityDelegate$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1ZS c1zs = this.A00;
                        FbUserSession fbUserSession3 = c1zs.A0D;
                        c1zs.A0U();
                        AbstractC123785sD.A00(fbUserSession3);
                    }
                };
                c1i7.A03("MessengerSearchFTSEBIndexing");
                c1i7.A02("Background");
                c1it.A03(c1i7.A01(), "ReplaceExisting");
            }
            c1Dq.A05(new C2vI(objA05, this, 8), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        }
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A01 = c28301DrA02;
        c28301DrA02.Cm1();
        C1rN c1rN = (C1rN) this.A0G.get();
        Runnable runnable = new Runnable() { // from class: X.1rO
            public static final String __redex_internal_original_name = "M4MainActivityDelegate$2";

            @Override // java.lang.Runnable
            public void run() {
                C122295pL c122295pL = (C122295pL) this.A0N.get();
                FbUserSession fbUserSession3 = fbUserSession;
                C24750yX.A0G(fbUserSession3, 0);
                C122295pL.A00(fbUserSession3, c122295pL, new C62932t1(fbUserSession3, c122295pL, 2));
            }
        };
        Integer num = C0RG.A0C;
        Integer num2 = C0RG.A01;
        c1rN.A01.add(c1rN.A00.DDo(num, num2, runnable, "fetchTextStyles"));
        AccountSwitchPerfLogger accountSwitchPerfLogger = (AccountSwitchPerfLogger) this.A0F.get();
        if (accountSwitchPerfLogger.A06()) {
            AccountSwitchPerfLogger.A01(accountSwitchPerfLogger, "onMainActivityCreated");
            accountSwitchPerfLogger.A04.A00();
        }
        this.A0K.get();
        C41351rP.A00(false, null);
        ((MessagingPerformanceLogger) c0m4.get()).A0i("MainActivityDelegate_onCreate_end");
        C31551Vi c31551Vi2 = (C31551Vi) c0m42.get();
        if (c31551Vi2.A01 == num2) {
            c31551Vi2.A01 = num;
            c31551Vi2.A0I("host_create_end");
        }
        quickPerformanceLogger.markerEnd(5505068, (short) 2);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Bnu(Intent intent) throws Exception {
        super.Bnu(intent);
        A0V(intent);
        this.A05 = true;
        A02();
    }

    @Override // p000X.C0KW
    public void BrR() {
        this.A06 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bre(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        if (bundle != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Boolean bool = (Boolean) bundle.getSerializable("EXTRA_MAIN_CONTENT_SHOWING");
            if (bool != null && bool.booleanValue()) {
                builder2.add((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b0f06));
                builder2.add((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b16cc));
            }
            boolean z = bundle.get("EXTRA_ORCA_THREADVIEW_SHOWING") != null;
            boolean z2 = bundle.get("EXTRA_MSYS_THREADVIEW_SHOWING") != null;
            if (z || z2) {
                this.A0B = true;
                builder2.add((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b1632));
                if (z) {
                    C1C4.A03(builder2, R.id._name_removed__res_0x7f0b0f06);
                }
                if (z2) {
                    builder2.add((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b16cc));
                }
            }
            Boolean bool2 = (Boolean) bundle.getSerializable("EXTRA_HOME_DRAWER_SHOWING");
            Boolean bool3 = (Boolean) bundle.getSerializable("EXTRA_SEARCH_SHOWING");
            ImmutableList immutableListBuild = builder.build();
            ImmutableList immutableListBuild2 = builder2.build();
            if (!immutableListBuild.isEmpty() || !immutableListBuild2.isEmpty()) {
                ClassLoader classLoader = getClass().getClassLoader();
                C24750yX.A0G(classLoader, 3);
                if ((!immutableListBuild.isEmpty() || (immutableListBuild2 != null && !immutableListBuild2.isEmpty())) && (bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key")) != null && (bundle3 = bundle2.getBundle("android:support:fragments")) != null) {
                    bundle3.setClassLoader(classLoader);
                    FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
                    if (fragmentManagerState != null) {
                        C18960nH.A0F("FragmentManagerSavedStateHacks", "Updating fragmentManagerState");
                        List list = immutableListBuild2;
                        if (immutableListBuild2 == null) {
                            list = C17700kr.A00;
                        }
                        Iterator<String> it = bundle3.keySet().iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            if (next == null) {
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                            C24750yX.A0G("fragment_", 1);
                            if (next.startsWith("fragment_") && (bundle4 = bundle3.getBundle(next)) != null) {
                                bundle4.setClassLoader(classLoader);
                                FragmentState fragmentState = (FragmentState) bundle4.getParcelable("state");
                                if (fragmentState != null && (immutableListBuild.contains(fragmentState.A04) || list.contains(Integer.valueOf(fragmentState.A01)))) {
                                    fragmentManagerState.A02.remove(fragmentState.mWho);
                                    fragmentManagerState.A03.remove(fragmentState.mWho);
                                    it.remove();
                                }
                            }
                        }
                        BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.A07;
                        if (backStackRecordStateArr != null) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (BackStackRecordState backStackRecordState : backStackRecordStateArr) {
                                if (!immutableListBuild.contains(backStackRecordState.A06)) {
                                    arrayListA0t.add(backStackRecordState);
                                }
                            }
                            fragmentManagerState.A07 = (BackStackRecordState[]) arrayListA0t.toArray(new BackStackRecordState[0]);
                        }
                        bundle3.putParcelable("state", fragmentManagerState);
                    }
                }
            }
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            if (bool2 != null) {
                boolean z3 = bool2.booleanValue();
                if (bool3 != null) {
                    boolean z4 = bool3.booleanValue();
                    interfaceC875945wA00.Cjl(new MainActivityRecreate(z, z2, z3, z4));
                }
            }
        }
        super.Bre(bundle);
    }

    @Override // p000X.C0KW
    public void CVS(int i, int i2, int i3, int i4, boolean z) {
        this.A06 = false;
        ((MessagingPerformanceLogger) this.A0O.get()).A0i("MainActivityDelegate_onSplashScreenGone");
        A03();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onActivityDestroy() {
        ((C35301fk) C1C7.A04(this.A0D, 68397)).A01(this.A0S);
        super.onActivityDestroy();
        this.A01.DGl();
        C34011dC c34011dC = this.A09;
        if (c34011dC != null) {
            C41161r5 c41161r5 = c34011dC.A00;
            if (c41161r5 != null) {
                c41161r5.A06();
            }
            c34011dC.A04 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onAttachFragment(Fragment fragment) throws Throwable {
        super.onAttachFragment(fragment);
        C34011dC c34011dCA01 = A01(this);
        C34011dC.A01(c34011dCA01);
        final C4CP c4cp = c34011dCA01.A0P;
        C24750yX.A0G(c4cp, 1);
        if (fragment instanceof C33891cx) {
            ((C33891cx) fragment).A0h.A00 = c4cp;
        }
        C34221db c34221db = (C34221db) c34011dCA01.A0K.A00.get();
        final FbUserSession fbUserSession = c34011dCA01.A07;
        if (fragment instanceof C34231dc) {
            ((C34231dc) fragment).A0a = new C1277860f(fbUserSession, c4cp, c34221db);
        }
        final C34241dd c34241dd = (C34241dd) c34011dCA01.A0F.A00.get();
        if (fragment instanceof C34251de) {
            C34251de c34251de = (C34251de) fragment;
            c34251de.dismissibleFragmentDelegate = new InterfaceC76203ef() { // from class: X.83a
                @Override // p000X.InterfaceC76203ef
                public /* synthetic */ void CZd(ThreadKey threadKey) {
                    c4cp.AGg();
                }

                @Override // p000X.InterfaceC76203ef
                public void CZr(ThreadKey threadKey) {
                    c4cp.AGg();
                }
            };
            c34251de.threadViewFragmentListener = new InterfaceC76213eg() { // from class: X.3Rr
                @Override // p000X.InterfaceC76213eg
                public void AGh() {
                    C4CP c4cp2 = c4cp;
                    c4cp2.AGg();
                    Context context = c34241dd.A00;
                    C24750yX.A0C(context);
                    c4cp2.CfZ(AbstractC26426CdH.A00(context, fbUserSession), EnumC680738j.THREAD);
                }

                @Override // p000X.InterfaceC76213eg
                public void Ca4() {
                }
            };
        }
        c34011dCA01.A0I.A00.get();
        if (fragment instanceof C34271dg) {
            ((C34271dg) fragment).A0A = new C69603Gm(c4cp);
        }
        ((C34281dh) c34011dCA01.A0H.A00.get()).A00(fragment, fbUserSession, c4cp);
        c34011dCA01.A0J.A00.get();
        C34301dj.A00(fragment, c4cp);
        C34471e0 c34471e0A00 = ((C34311dk) c34011dCA01.A0A.A00.get()).A00(fbUserSession);
        if (c34471e0A00 != null && ((fragment instanceof C34491e2) || (fragment instanceof MessageRequestsHomeFragment))) {
            c34471e0A00.A01.A00 = c4cp;
        }
        if ((fragment instanceof C4EI) && ((C41121qz) c34011dCA01.A0C.A00.get()).A00()) {
            ((C4EI) fragment).Czm(c4cp);
        }
        AbstractC34501e4.A00(fragment, c34011dCA01.A08);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onBackPressed() throws InterruptedException {
        Fragment fragmentA00;
        Fragment fragmentA01;
        Fragment fragmentA002;
        C34011dC c34011dCA01 = A01(this);
        C25U c25u = (C25U) c34011dCA01.A0G.A00.get();
        FbUserSession fbUserSession = c34011dCA01.A07;
        c25u.A03.A02.A04(fbUserSession, "tap_back_button");
        C41161r5 c41161r5 = c34011dCA01.A00;
        if (c41161r5 == null || !c41161r5.A07()) {
            C34061dI c34061dI = c34011dCA01.A0O;
            if (C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0a42) != null && c34061dI.A05()) {
                C0M4 c0m4 = c34011dCA01.A0E.A00;
                c0m4.get();
                c34011dCA01.A0P.AGg();
                c0m4.get();
                return;
            }
            Fragment fragmentA003 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16cc);
            if (fragmentA003 != null && c34061dI.A09() && c34011dCA01.A0N.DEu()) {
                C0M4 c0m42 = c34011dCA01.A0K.A00;
                c0m42.get();
                if (((C34231dc) fragmentA003).A1e("back")) {
                    return;
                }
                c34011dCA01.A0P.AGg();
                c0m42.get();
                if (!r4.A0s) {
                    return;
                }
            } else {
                Fragment fragmentA004 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0f06);
                if (fragmentA004 != null && c34061dI.A07()) {
                    c34011dCA01.A0F.A00.get();
                    if (!(fragmentA004 instanceof C34251de)) {
                        c34011dCA01.A0P.AGg();
                        return;
                    }
                    C34251de c34251de = (C34251de) fragmentA004;
                    if (c34251de.Bqr()) {
                        return;
                    }
                    c34251de.Cpe();
                    return;
                }
                Fragment fragmentA005 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b13d4);
                if (fragmentA005 != null && c34061dI.A08()) {
                    C273418w.A0G(c34011dCA01.A0I);
                    C34271dg c34271dg = (C34271dg) fragmentA005;
                    ((UserFlowLogger) c34271dg.A0J.get()).flowEndCancel(c34271dg.A00, CancelReason.USER_CANCELLED);
                    Fragment fragmentA0a = c34271dg.getChildFragmentManager().A0a("edit_history_fragment_tag");
                    C0X0 childFragmentManager = c34271dg.getChildFragmentManager();
                    if (fragmentA0a != null) {
                        childFragmentManager.A0v();
                        C64492w3 c64492w3 = c34271dg.A09;
                        if (c64492w3 != null) {
                            c64492w3.A06 = TriState.YES;
                            View viewA01 = c64492w3.A0G.A01();
                            C24750yX.A0C(viewA01);
                            c64492w3.A02.showSoftInput(viewA01, 0);
                            return;
                        }
                        return;
                    }
                    Fragment fragmentA0a2 = childFragmentManager.A0a(ECE.A00(449));
                    C0X0 childFragmentManager2 = c34271dg.getChildFragmentManager();
                    if (fragmentA0a2 != null) {
                        childFragmentManager2.A0v();
                        return;
                    }
                    if (childFragmentManager2.A0a("tabbed_search_fragment_tag") != null) {
                        C64492w3 c64492w32 = c34271dg.A09;
                        if (c64492w32 != null && C18N.A1X(C1CO.A08(), 36323887042024253L)) {
                            C64492w3.A06(c64492w32, true);
                        }
                        C30229EEa c30229EEa = (C30229EEa) c34271dg.getChildFragmentManager().A0a("tabbed_search_fragment_tag");
                        C30229EEa.A0P(c30229EEa, c30229EEa.A0f, false);
                    }
                    c34011dCA01.A0N.DAJ();
                    return;
                }
                Fragment fragmentAkg = c34061dI.Akg();
                if (fragmentAkg != null && c34061dI.A04() && ((C41301rJ) C273418w.A0D(c34011dCA01.A0B)).A02.getValue() != null && C141206j6.A02(fragmentAkg, fbUserSession)) {
                    return;
                }
                if (C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b13f1) != null && (fragmentA002 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b13f1)) != null && !fragmentA002.isHidden()) {
                    c34011dCA01.A0P.AGd();
                    return;
                }
                Fragment fragmentA006 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b08c8);
                if (fragmentA006 != null && !fragmentA006.isHidden()) {
                    c34011dCA01.A0N.DAU();
                    return;
                }
                Fragment fragmentA012 = C34061dI.A01(c34061dI, new C62002rU("search_contacts_fragment", c34061dI, 1));
                if (fragmentA012 != null && (fragmentA01 = C34061dI.A01(c34061dI, new C62002rU("search_contacts_fragment", c34061dI, 1))) != null && !fragmentA01.isHidden()) {
                    C273418w.A0G(c34011dCA01.A0H);
                    if (fragmentA012 instanceof C34291di) {
                        ((C34291di) fragmentA012).A1X();
                        return;
                    }
                    return;
                }
                Fragment fragmentA02 = c34061dI.A02();
                if (fragmentA02 != null) {
                    C34011dC.A01(c34011dCA01);
                    if (((C33891cx) fragmentA02).A1g()) {
                        return;
                    }
                }
                Fragment fragmentA007 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16eb);
                if (fragmentA007 != null && (fragmentA00 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16eb)) != null && !fragmentA00.isHidden() && ((((C41301rJ) C273418w.A0D(c34011dCA01.A0B)).A02.getValue() != null && C141206j6.A02(fragmentA007, fbUserSession)) || C34011dC.A07(c34011dCA01))) {
                    return;
                } else {
                    c34011dCA01.A04 = false;
                }
            }
            C272118f.A01(16474);
            if (AbstractC28351Dx.A01 || AbstractC40721qH.A00(this.A04.getContext()) || !Bkh(true)) {
                super.onBackPressed();
            } else {
                ((C07Y) A0U().A2h()).A0X().A0d();
            }
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onPause() {
        long jAxI;
        final C120215la c120215la = (C120215la) C272118f.A01(49304);
        final FbUserSession fbUserSession = this.A0D;
        long jNow = ((InterfaceC17960lN) C272118f.A01(131160)).now();
        if (jNow >= c120215la.A00) {
            C0M4 c0m4 = c120215la.A03;
            if (((C31351Sk) c0m4.get()).A07(fbUserSession)) {
                c0m4.get();
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                jAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36603644032064418L);
            } else {
                c0m4.get();
                C24750yX.A0G(fbUserSession, 0);
                c120215la.A02.get();
                jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597244530724605L);
            }
            c120215la.A00 = jNow + jAxI;
            Executor executor = (Executor) C272118f.A01(16437);
            c120215la.A02.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315769553824019L) || ((C31351Sk) c0m4.get()).A07(fbUserSession)) {
                AbstractC272018e.A05(49306);
                C120245ld c120245ld = new C120245ld(fbUserSession, c120215la.A01);
                SettableFuture settableFuture = new SettableFuture();
                C36051h5 c36051h5 = c120245ld.A03;
                c36051h5.A01 = new C120255le(c120245ld, settableFuture);
                c36051h5.A0A();
                C1E6.A0E(new C63782um(c120215la, 0), C2AA.A02(new Function() { // from class: X.5lh
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
                    @Override // com.google.common.base.Function
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ Object apply(Object obj) {
                        boolean z;
                        List<C122045os> list = (List) obj;
                        C120215la c120215la2 = c120215la;
                        ArrayList arrayListA00 = C120215la.A00(c120215la2);
                        ArrayList arrayList = new ArrayList(list.size());
                        for (C122045os c122045os : list) {
                            if (c122045os != null) {
                                arrayListA00.remove(c122045os.A0D);
                                arrayList.add(c122045os);
                            }
                        }
                        if (!arrayListA00.isEmpty()) {
                            C118905io.A07(c120215la2.A01, arrayListA00);
                        }
                        if (!arrayList.isEmpty()) {
                            z = C118905io.A09(c120215la2.A01, arrayList);
                        }
                        return Boolean.valueOf(z);
                    }
                }, C2AA.A00(new InterfaceC878647k() { // from class: X.2wt
                    @Override // p000X.InterfaceC878647k
                    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
                        List list = (List) obj;
                        ArrayList arrayListA0r = C18O.A0r(list);
                        final C121685oA c121685oA = (C121685oA) AbstractC272018e.A08(C18P.A0H(), null, 49447);
                        for (final int i = 0; i < list.size(); i++) {
                            final FbUserSession fbUserSession3 = fbUserSession;
                            final User user = (User) list.get(i);
                            arrayListA0r.add(C2AA.A02(new Function() { // from class: X.5oF
                                @Override // com.google.common.base.Function
                                public /* bridge */ /* synthetic */ Object apply(Object obj2) {
                                    C122035or c122035or = (C122035or) C272118f.A01(49307);
                                    C121685oA c121685oA2 = c121685oA;
                                    C51S c51s = (C51S) C28231Dh.A01((Context) AbstractC272018e.A09(c121685oA2.A00, 66026), 65901);
                                    Context context = c121685oA2.A01;
                                    User user2 = user;
                                    String str = user2.A17;
                                    HashSet hashSetA0x = null;
                                    C122045os c122045os = new C122045os();
                                    c122045os.A05 = context;
                                    c122045os.A0D = str;
                                    c122045os.A0B = user2.A0a.A00();
                                    c122045os.A09 = IconCompat.A01((Bitmap) obj2);
                                    c122045os.A02 = i;
                                    Set setSingleton = Collections.singleton("com.facebook.messaging.directshare.SHARE_TARGET_SHORTCUT");
                                    C0SN c0sn = new C0SN(0);
                                    c0sn.addAll(setSingleton);
                                    c122045os.A0F = c0sn;
                                    UserKey userKey = user2.A0n;
                                    C24750yX.A0G(userKey, 0);
                                    ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
                                    threadKeyA00.getClass();
                                    c122045os.A0P = new Intent[]{c122035or.A04(threadKeyA00)};
                                    C24750yX.A0G(fbUserSession3, 0);
                                    if (!C31351Sk.A05(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322169055496817L))) {
                                        if (TextUtils.isEmpty(c122045os.A0B)) {
                                            throw AnonymousClass001.A0L("Shortcut must have a non-empty label");
                                        }
                                        Intent[] intentArr = c122045os.A0P;
                                        if (intentArr == null || intentArr.length == 0) {
                                            throw AnonymousClass001.A0L("Shortcut must have an intent");
                                        }
                                        return c122045os;
                                    }
                                    c122045os.A0N = true;
                                    if (C31351Sk.A05(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322169055562354L))) {
                                        hashSetA0x = AnonymousClass001.A0x();
                                        hashSetA0x.add("actions.intent.SEND_MESSAGE");
                                    }
                                    if (TextUtils.isEmpty(c122045os.A0B)) {
                                        throw AnonymousClass001.A0L("Shortcut must have a non-empty label");
                                    }
                                    Intent[] intentArr2 = c122045os.A0P;
                                    if (intentArr2 == null || intentArr2.length == 0) {
                                        throw AnonymousClass001.A0L("Shortcut must have an intent");
                                    }
                                    if (hashSetA0x != null) {
                                        Set setA0x = c122045os.A0F;
                                        if (setA0x == null) {
                                            setA0x = AnonymousClass001.A0x();
                                            c122045os.A0F = setA0x;
                                        }
                                        setA0x.addAll(hashSetA0x);
                                    }
                                    C118905io.A05(context, c122045os);
                                    return c122045os;
                                }
                            }, C121685oA.A00(c121685oA, user), (Executor) c121685oA.A02.get()));
                        }
                        return C1E6.A01(arrayListA0r);
                    }
                }, new C120275lg(settableFuture), executor), executor), executor);
            } else {
                c0m4.get();
                C24750yX.A0G(fbUserSession, 0);
                executor.execute(new Runnable() { // from class: X.2x9
                    public static final String __redex_internal_original_name = "DirectShareShortcutManager$4";

                    @Override // java.lang.Runnable
                    public void run() {
                        c120215la.AG0();
                    }
                });
            }
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323698064183869L) && this.A08) {
            this.A0T.A01();
        }
        super.onPause();
        C34011dC c34011dC = this.A09;
        if (c34011dC != null) {
            C25Q c25q = (C25Q) c34011dC.A0S.getValue();
            ((C1CI) c25q.A02.A00.get()).A01();
            Map map = c25q.A03;
            for (Future future : map.values()) {
                if (future != null) {
                    future.cancel(false);
                }
            }
            map.clear();
            c34011dC.A04 = false;
        }
        A0U();
        C470625d c470625d = C470625d.A01;
        C470625d.A00 = new WeakReference(null);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onResume() {
        C25V c25v;
        String str;
        C33891cx c33891cx;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        boolean zAc4;
        ScheduledExecutorService scheduledExecutorService;
        C0M4 c0m4 = this.A0O;
        ((MessagingPerformanceLogger) c0m4.get()).A0i("MainActivityDelegate_onResume_begin");
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323698064249406L) && (zAc4 = (mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323698063462971L))) {
            int iAxI = (int) mobileConfigUnsafeContext.AxI(36605173040225829L);
            int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36605173040291366L);
            boolean zAc42 = mobileConfigUnsafeContext.Ac4(36323698063856188L);
            C1ZT c1zt = this.A0T;
            if (zAc42) {
                scheduledExecutorService = (ScheduledExecutorService) this.A0E.get();
                c1zt.A06 = zAc4;
                c1zt.A00 = iAxI;
                c1zt.A01 = iAxI2;
            } else {
                c1zt.A06 = zAc4;
                c1zt.A00 = iAxI;
                c1zt.A01 = iAxI2;
                scheduledExecutorService = null;
            }
            c1zt.A04 = scheduledExecutorService;
            if (!this.A08 || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323698064183869L)) {
                this.A08 = true;
                c1zt.A00();
            }
        }
        super.onResume();
        final C34011dC c34011dCA01 = A01(this);
        if (c34011dCA01.A04) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(2);
            arrayListA0u.add(new Runnable() { // from class: X.3Wc
                public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleMainContentPreload$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C34011dC c34011dC = c34011dCA01;
                    C41311rK c41311rKA00 = C34011dC.A00(c34011dC);
                    c41311rKA00.A08();
                    if (!c34011dC.A0H()) {
                        C41311rK.A06(c41311rKA00);
                        C41311rK.A07(c41311rKA00);
                    }
                    c41311rKA00.A0L(true);
                    c34011dC.A0N.BTi();
                }
            });
            arrayListA0u.add(new Runnable() { // from class: X.3Wd
                public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleMainContentPreload$2";

                @Override // java.lang.Runnable
                public final void run() {
                    C34011dC c34011dC = c34011dCA01;
                    Fragment fragmentA02 = c34011dC.A0O.A02();
                    if (fragmentA02 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C34011dC.A01(c34011dC);
                    C33891cx.A0C(null, (C33891cx) fragmentA02);
                    c34011dC.A04 = false;
                }
            });
            C25Q c25q = (C25Q) c34011dCA01.A0S.getValue();
            Runnable[] runnableArr = (Runnable[]) arrayListA0u.toArray(new Runnable[0]);
            c25q.A01("thread", (Runnable[]) Arrays.copyOf(runnableArr, runnableArr.length));
        } else {
            C34061dI c34061dI = c34011dCA01.A0O;
            if (c34061dI.A03() == null && c34011dCA01.A06.A0T() <= 0) {
                c34011dCA01.A0B();
            }
            if (C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0f06) == null) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext2.Ac4(36323156897779681L) && !((AbstractC90794Lp) C272118f.A01(98397)).A0R()) {
                    ArrayList arrayList = new ArrayList(2);
                    arrayList.add(new Runnable() { // from class: X.3mR
                        public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleMsysThreadViewPreload$1";

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            C34871er c34871er;
                            C35521g8 c35521g8;
                            C35581gE c35581gE;
                            String str2;
                            C02M.A05("M4HomeNavigationUiController.preRenderMsysThreadViewFragment", -1277462920);
                            try {
                                C34011dC c34011dC = c34011dCA01;
                                C34061dI c34061dI2 = c34011dC.A0O;
                                Fragment fragmentA00 = C34061dI.A00(c34061dI2, R.id._name_removed__res_0x7f0b0f06);
                                Fragment fragmentA02 = c34061dI2.A02();
                                if (fragmentA02 != null && fragmentA00 == null) {
                                    C34011dC.A01(c34011dC);
                                    C33891cx c33891cx2 = (C33891cx) fragmentA02;
                                    if (c33891cx2.A06 == null) {
                                        str2 = "fragmentPresenter";
                                    } else {
                                        C0X0 childFragmentManager = c33891cx2.getChildFragmentManager();
                                        C24750yX.A0C(childFragmentManager);
                                        EnumC34711eb enumC34711ebA1X = c33891cx2.A1X();
                                        C24750yX.A0G(enumC34711ebA1X, 1);
                                        Fragment fragmentA0a = childFragmentManager.A0a(enumC34711ebA1X.name());
                                        if (!(fragmentA0a instanceof C34871er) || (c34871er = (C34871er) fragmentA0a) == null || (c35521g8 = c34871er.A0O) == null || (c35581gE = (C35581gE) c35521g8.A07.getValue()) == null) {
                                            i = -646203757;
                                        } else {
                                            ImmutableList immutableListA00 = c35581gE.A00();
                                            str2 = "fbUserSession";
                                            if (c34871er.A09 != null) {
                                                int iA08 = C18N.A08(C1CO.A08(), 36604631874608391L);
                                                for (int i2 = 0; i2 < immutableListA00.size() && i2 <= iA08; i2++) {
                                                    ThreadKey threadKey = ((ThreadSummary) immutableListA00.get(i2)).A0i;
                                                    C24750yX.A0C(threadKey);
                                                    C126565xc c126565xc = (C126565xc) C273418w.A0D(c34871er.A18);
                                                    if (c34871er.A09 != null) {
                                                        if (!threadKey.A16() && C126565xc.A00(threadKey, c126565xc)) {
                                                            C41311rK c41311rKA00 = C34011dC.A00(c34011dC);
                                                            C141006ie c141006ie = new C141006ie();
                                                            c141006ie.A08 = threadKey;
                                                            c141006ie.A02(EnumC28021Bz.A1x);
                                                            ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
                                                            List list = c41311rKA00.A0D;
                                                            if (list.isEmpty()) {
                                                                C34251de c34251deA00 = c41311rKA00.A0B.A00(c41311rKA00.A0A, threadViewParams);
                                                                C0A7 c0a7 = c41311rKA00.A06;
                                                                c0a7.A0O(c34251deA00, R.id._name_removed__res_0x7f0b0f06);
                                                                c0a7.A0K(c34251deA00);
                                                                list.add(c34251deA00);
                                                            }
                                                            c41311rKA00.A0L(true);
                                                            i = -1001893405;
                                                        }
                                                    }
                                                }
                                                i = -646203757;
                                            }
                                        }
                                    }
                                    C24750yX.A0O(str2);
                                    throw C0RU.createAndThrow();
                                }
                                i = -2092508488;
                                C02M.A00(i);
                            } catch (Throwable th) {
                                C02M.A00(580436277);
                                throw th;
                            }
                        }
                    });
                    if (mobileConfigUnsafeContext2.Ac4(36323156897976290L)) {
                        arrayList.add(new Runnable() { // from class: X.3We
                            public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleMsysThreadViewPreload$2";

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view;
                                C34251de c34251de;
                                C34011dC c34011dC = c34011dCA01;
                                C34061dI c34061dI2 = c34011dC.A0O;
                                Fragment fragmentA02 = c34061dI2.A02();
                                Fragment fragmentA00 = C34061dI.A00(c34061dI2, R.id._name_removed__res_0x7f0b0f06);
                                if (fragmentA02 == null || fragmentA00 == null || (view = fragmentA02.mView) == null || !fragmentA00.isHidden()) {
                                    return;
                                }
                                C273418w.A0G(c34011dC.A0F);
                                int width = view.getWidth();
                                int height = view.getHeight();
                                if (!(fragmentA00 instanceof C34251de) || (c34251de = (C34251de) fragmentA00) == null) {
                                    return;
                                }
                                ViewGroup viewGroup = c34251de.threadViewContainerView;
                                if (viewGroup != null) {
                                    viewGroup.measure(View.MeasureSpec.makeMeasureSpec(width, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(height, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                                }
                                ViewGroup viewGroup2 = c34251de.threadViewContainerView;
                                if (viewGroup2 != null) {
                                    viewGroup2.layout(0, 0, width, height);
                                }
                            }
                        });
                    }
                    C25Q c25q2 = (C25Q) c34011dCA01.A0S.getValue();
                    Runnable[] runnableArr2 = (Runnable[]) arrayList.toArray(new Runnable[0]);
                    c25q2.A01("msys_thread", (Runnable[]) Arrays.copyOf(runnableArr2, runnableArr2.length));
                }
            }
            if (C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16cc) == null) {
                c34011dCA01.A0L.A00.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157778040136487L)) {
                    ArrayList arrayList2 = new ArrayList(8);
                    arrayList2.add(new Runnable() { // from class: X.25K
                        public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleThreadViewPreload$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C34011dC c34011dC = c34011dCA01;
                            C41311rK c41311rKA00 = C34011dC.A00(c34011dC);
                            ThreadViewSurfaceOptions threadViewSurfaceOptionsBJL = c34011dC.A0N.BJL();
                            C24750yX.A0G(threadViewSurfaceOptionsBJL, 0);
                            if (c41311rKA00.A05 == null) {
                                C34231dc c34231dcA05 = C34231dc.A05(null, threadViewSurfaceOptionsBJL);
                                C0A7 c0a7 = c41311rKA00.A06;
                                c0a7.A0O(c34231dcA05, R.id._name_removed__res_0x7f0b16cc);
                                c0a7.A0K(c34231dcA05);
                            }
                            c41311rKA00.A0L(true);
                            C0M4 c0m42 = c34011dC.A0M.A00;
                            ((C94784cC) c0m42.get()).A01 = "preloaded";
                            ((C94784cC) c0m42.get()).A05(C0RG.A01);
                        }
                    });
                    arrayList2.add(new Runnable() { // from class: X.25L
                        public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleThreadViewPreload$2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C34011dC c34011dC = c34011dCA01;
                            Fragment fragmentA00 = C34061dI.A00(c34011dC.A0O, R.id._name_removed__res_0x7f0b16cc);
                            if (fragmentA00 != null) {
                                c34011dC.A0K.A00.get();
                                ((C34231dc) fragmentA00).A1X();
                            }
                        }
                    });
                    arrayList2.add(new Runnable() { // from class: X.25M
                        public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleThreadViewPreload$3";

                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            C34011dC c34011dC = c34011dCA01;
                            Fragment fragmentA00 = C34061dI.A00(c34011dC.A0O, R.id._name_removed__res_0x7f0b16cc);
                            if (fragmentA00 != null) {
                                c34011dC.A0K.A00.get();
                                C6SR c6sr = ((C34231dc) fragmentA00).A0b;
                                if (c6sr != null) {
                                    c6sr.A1Y();
                                }
                            }
                        }
                    });
                    arrayList2.add(new Runnable() { // from class: X.25N
                        public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleThreadViewPreload$4";

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view;
                            View view2;
                            C34011dC c34011dC = c34011dCA01;
                            C34061dI c34061dI2 = c34011dC.A0O;
                            Fragment fragmentA02 = c34061dI2.A02();
                            Fragment fragmentA00 = C34061dI.A00(c34061dI2, R.id._name_removed__res_0x7f0b16cc);
                            if (fragmentA02 == null || fragmentA00 == null || (view = fragmentA02.mView) == null || !fragmentA00.isHidden()) {
                                return;
                            }
                            C273418w.A0G(c34011dC.A0K);
                            int width = view.getWidth();
                            int height = view.getHeight();
                            C34231dc c34231dc = (C34231dc) fragmentA00;
                            c34231dc.A01 = width;
                            c34231dc.A00 = height;
                            if (c34231dc.A0b != null && c34231dc.A0H == null && (view2 = c34231dc.A04) != null && width > 0 && height > 0) {
                                view2.measure(View.MeasureSpec.makeMeasureSpec(width, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(c34231dc.A00, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                                c34231dc.A04.layout(0, 0, c34231dc.A01, c34231dc.A00);
                            }
                            C0M4 c0m42 = c34011dC.A0M.A00;
                            ((C94784cC) c0m42.get()).A01 = "prerendered";
                            ((C94784cC) c0m42.get()).A05(C0RG.A0C);
                        }
                    });
                    int i = 0;
                    do {
                        arrayList2.add(new Runnable() { // from class: X.25P
                            public static final String __redex_internal_original_name = "M4HomeNavigationUiController$scheduleThreadViewPreload$5";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C34011dC c34011dC = c34011dCA01;
                                C34221db c34221db = (C34221db) c34011dC.A0K.A00.get();
                                FbUserSession fbUserSession = c34011dC.A07;
                                Context context = c34221db.A00;
                                C138116dT c138116dT = new C138116dT(new C41681s6(context), new C77623j7());
                                C77623j7 c77623j7 = c138116dT.A01;
                                c77623j7.A02 = fbUserSession;
                                BitSet bitSet = c138116dT.A02;
                                bitSet.set(0);
                                c77623j7.A01 = null;
                                bitSet.set(1);
                                c77623j7.A05 = null;
                                bitSet.set(2);
                                c77623j7.A04 = null;
                                bitSet.set(3);
                                c77623j7.A09 = false;
                                bitSet.set(4);
                                c77623j7.A00 = null;
                                bitSet.set(5);
                                c77623j7.A03 = null;
                                bitSet.set(6);
                                c77623j7.A07 = null;
                                bitSet.set(7);
                                C77623j7 c77623j7A2O = c138116dT.A2O();
                                C24750yX.A0B(context);
                                C44131wn c44131wn = C44131wn.A00;
                                C24750yX.A0G(c44131wn, 2);
                                C2K3 c2k3A00 = C2Jy.A00(context, c77623j7A2O, c44131wn, c77623j7A2O.Chd());
                                if (c2k3A00 != null) {
                                    c2k3A00.BjV(context, c77623j7A2O);
                                }
                            }
                        });
                        i++;
                    } while (i < 2);
                    C25Q c25q3 = (C25Q) c34011dCA01.A0S.getValue();
                    Runnable[] runnableArr3 = (Runnable[]) arrayList2.toArray(new Runnable[0]);
                    c25q3.A01("thread", (Runnable[]) Arrays.copyOf(runnableArr3, runnableArr3.length));
                }
            }
            if (c34011dCA01.A0H()) {
                c25v = ((C25U) c34011dCA01.A0G.A00.get()).A03;
                str = "thread";
            } else {
                boolean zA08 = c34061dI.A08();
                C25U c25u = (C25U) c34011dCA01.A0G.A00.get();
                c25v = c25u.A03;
                str = zA08 ? "search" : c25u.A02;
            }
            C24750yX.A0G(str, 0);
            c25v.A00 = str;
            C25W.A00(c34011dCA01.A07, c34011dCA01.A05);
            Fragment fragmentA02 = c34061dI.A02();
            if ((fragmentA02 instanceof C33891cx) && (c33891cx = (C33891cx) fragmentA02) != null && c33891cx.A1X() == EnumC34711eb.A0D && C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16eb) != null) {
                C41311rK c41311rKA00 = C34011dC.A00(c34011dCA01);
                c41311rKA00.A0C();
                c41311rKA00.A0L(true);
            }
        }
        FbFragmentActivity fbFragmentActivityA0U = A0U();
        C470625d c470625d = C470625d.A01;
        C470625d.A00 = new WeakReference(fbFragmentActivityA0U);
        ((MessagingPerformanceLogger) c0m4.get()).A0i("MainActivityDelegate_onResume_end");
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        super.onSaveInstanceState(bundle);
        C34011dC c34011dCA01 = A01(this);
        if (c34011dCA01.A0H()) {
            ThreadKey threadKeyA08 = c34011dCA01.A08();
            if (threadKeyA08 != null) {
                bundle.putParcelable("EXTRA_SELECTED_THREAD", threadKeyA08);
                C34061dI c34061dI = c34011dCA01.A0O;
                if (!c34061dI.A07()) {
                    str = c34061dI.A09() ? "EXTRA_ORCA_THREADVIEW_SHOWING" : "EXTRA_MSYS_THREADVIEW_SHOWING";
                }
                bundle.putParcelable(str, threadKeyA08);
            }
        } else if (c34011dCA01.A0O.A06()) {
            bundle.putSerializable("EXTRA_MAIN_CONTENT_SHOWING", true);
        }
        C34061dI c34061dI2 = c34011dCA01.A0O;
        if (c34061dI2.Akg() != null) {
            bundle.putSerializable("EXTRA_HOME_DRAWER_SHOWING", Boolean.valueOf(c34061dI2.A04()));
        }
        if (C34061dI.A00(c34061dI2, R.id._name_removed__res_0x7f0b13d4) != null) {
            bundle.putSerializable("EXTRA_SEARCH_SHOWING", Boolean.valueOf(c34061dI2.A08()));
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onStart() throws Exception {
        C0M4 c0m4 = this.A0O;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
        if (messagingPerformanceLogger.A0b) {
            messagingPerformanceLogger.A0i("MainActivityDelegate_onStart_begin");
        }
        super.onStart();
        this.A07 = true;
        final PackageManager packageManager = this.A0C.getPackageManager();
        if (packageManager != null) {
            ((Executor) this.A0E.get()).execute(new Runnable() { // from class: X.210
                public static final String __redex_internal_original_name = "M4MainActivityDelegate$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1ZS c1zs = this;
                    PackageManager packageManager2 = packageManager;
                    c1zs.A0R.get();
                    C24750yX.A0G(c1zs.A0D, 0);
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    for (Map.Entry entry : C05A.A0D(new C03R(MetaAIAppWidgetProvider.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831934830517L))), new C03R(MetaAiVoiceTileService.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831934896054L))), new C03R(MetaAiCameraTileService.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831934961591L))), new C03R(MetaAiMessageTileService.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831935027128L))), new C03R(MetaAIAppWidgetSingleRowAllProvider.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831935092665L))), new C03R(MetaAIAppWidgetSingleRowVoiceProvider.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831935223739L))), new C03R(MetaAIAppWidgetSingleRowCameraProvider.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831935158202L))), new C03R(MetaAIAppWidgetSingleRowTextProvider.class, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(36324831935289276L)))).entrySet()) {
                        Class cls = (Class) entry.getKey();
                        boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                        Context context = c1zs.A0C;
                        if (zBooleanValue) {
                            packageManager2.setComponentEnabledSetting(new ComponentName(context, (Class<?>) cls), 1, 1);
                        } else {
                            packageManager2.setComponentEnabledSetting(new ComponentName(context, (Class<?>) cls), 2, 1);
                        }
                    }
                }
            });
        }
        A03();
        A02();
        MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c0m4.get();
        if (messagingPerformanceLogger2.A0b) {
            messagingPerformanceLogger2.A0i("MainActivityDelegate_onStart_end");
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onStop() {
        C0M4 c0m4 = this.A0O;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
        FbUserSession fbUserSession = this.A0D;
        if (messagingPerformanceLogger.A0b) {
            messagingPerformanceLogger.A0i("MainActivityDelegate_onStop_begin");
        }
        super.onStop();
        this.A07 = false;
        MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c0m4.get();
        if (messagingPerformanceLogger2.A0b) {
            messagingPerformanceLogger2.A0i("MainActivityDelegate_onStop_end");
        }
        this.A0U.get();
        if (C40701qF.A00(getContext(), fbUserSession)) {
            ((C82503sC) C272118f.A01(148438)).A05();
        }
    }

    public C1ZS() {
        this.A07 = false;
    }
}
